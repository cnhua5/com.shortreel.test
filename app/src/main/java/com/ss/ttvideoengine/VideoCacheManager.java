package com.ss.ttvideoengine;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.Data;
import com.ss.ttvideoengine.model.VideoCacheInfo;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.UByte;

/* loaded from: classes7.dex */
public class VideoCacheManager {
    public static final int CLEAN_IFNECESSARY = 2;
    public static final int CLEAR_CACHE = 1;
    public static final int INIT_CACHE = 0;
    public static final int KEY_NUMBER = 4;
    public static final int KEY_NUMBER_ENCRYPTED = 5;
    private static String TAG = "VideoCacheManager";
    private static volatile File dir;
    private final LinkedHashMap<String, File> cache;
    private volatile float cleanFactor;
    private ClearTask clearTask;
    private volatile boolean isInited;
    private final LinkedHashMap<String, VideoCacheInfo> keyCache;
    private final ReentrantReadWriteLock lock;
    private volatile long maxSize;
    private final ProtectKeyManager protectKeyManager;
    private final ReentrantReadWriteLock.ReadLock readLock;
    private final ReentrantReadWriteLock.WriteLock writeLock;

    public static class ClearTask {
        private Handler mHandler;
        private HandlerThread mHandlerThread;

        public ClearTask() {
            try {
                HandlerThread handlerThread = new HandlerThread("clearCacheThread");
                this.mHandlerThread = handlerThread;
                handlerThread.start();
                this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.ss.ttvideoengine.VideoCacheManager.ClearTask.1
                    @Override // android.os.Handler
                    public void handleMessage(@NonNull Message message) {
                        try {
                            VideoCacheManager videoCacheManager = (VideoCacheManager) message.obj;
                            int i = message.what;
                            if (i == 0) {
                                videoCacheManager.init();
                            } else if (i == 1) {
                                videoCacheManager.clear();
                            } else {
                                if (i != 2) {
                                    return;
                                }
                                videoCacheManager.cleanIfNecessary();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                };
            } catch (Throwable unused) {
                this.mHandlerThread.quit();
                this.mHandlerThread = null;
                this.mHandler = null;
            }
        }

        public void postMessage(VideoCacheManager videoCacheManager, int i) {
            if (this.mHandler == null || this.mHandlerThread == null) {
                return;
            }
            Message message = new Message();
            message.what = i;
            message.obj = videoCacheManager;
            this.mHandler.sendMessage(message);
        }
    }

    public static final class ProtectKeyManager {
        private final Map<String, Integer> protectKeys;

        private ProtectKeyManager() {
            this.protectKeys = new HashMap();
        }

        public synchronized void addProtectKey(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    Integer num = this.protectKeys.get(str);
                    if (num == null) {
                        this.protectKeys.put(str, 1);
                    } else {
                        this.protectKeys.put(str, Integer.valueOf(num.intValue() + 1));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized boolean containsKey(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.protectKeys.containsKey(str);
        }

        public synchronized void removeProtectKey(String str) {
            Integer num;
            try {
                if (!TextUtils.isEmpty(str) && (num = this.protectKeys.get(str)) != null) {
                    if (num.intValue() == 1) {
                        this.protectKeys.remove(str);
                    } else {
                        this.protectKeys.put(str, Integer.valueOf(num.intValue() - 1));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static class VideoCacheManagerSingletonHolder {
        private static final VideoCacheManager instance = new VideoCacheManager();

        private VideoCacheManagerSingletonHolder() {
        }
    }

    public static boolean checkCacheFileIntegrity(String str, String str2, long j) throws Throwable {
        File file = new File(str);
        if (!file.exists() || !file.isFile() || file.length() < j) {
            return false;
        }
        int i = Data.MAX_DATA_BYTES;
        if (j < Data.MAX_DATA_BYTES) {
            i = (int) j;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[i];
                    boolean z = false;
                    while (!z) {
                        int i2 = fileInputStream2.read(bArr, 0, j < ((long) i) ? (int) j : i);
                        messageDigest.update(bArr, 0, i2);
                        long j2 = i2;
                        if (j <= j2) {
                            z = true;
                        } else {
                            j -= j2;
                        }
                    }
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb = new StringBuilder("");
                    for (byte b : bArrDigest) {
                        String hexString = Integer.toHexString(b & UByte.MAX_VALUE);
                        if (hexString.length() < 2) {
                            sb.append(0);
                        }
                        sb.append(hexString);
                    }
                    String string = sb.toString();
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th) {
                        TTVideoEngineLog.d(th);
                    }
                    if (string != null) {
                        return string.equals(str2);
                    }
                    return false;
                } catch (Exception e) {
                    e = e;
                    fileInputStream = fileInputStream2;
                    TTVideoEngineLog.d(e);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            TTVideoEngineLog.d(th2);
                        }
                    }
                    return false;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th4) {
                            TTVideoEngineLog.d(th4);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private String[] extractKeys(File file) {
        String name = file.getName();
        if (name == null) {
            return null;
        }
        return extractKeys(name);
    }

    public static VideoCacheManager getInstance() {
        return VideoCacheManagerSingletonHolder.instance;
    }

    private String getKey(File file) {
        return file.getName();
    }

    public static void setDir(File file) {
        if (file != null) {
            dir = file;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void trimSize(long r14) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.VideoCacheManager.trimSize(long):void");
    }

    public void addCacheInfo(String str, String str2) {
        if (this.writeLock.tryLock()) {
            try {
                String[] strArrExtractKeys = extractKeys(str);
                if (isValidKeys(strArrExtractKeys)) {
                    String str3 = String.format("%s_%s", strArrExtractKeys[0], strArrExtractKeys[1]);
                    String str4 = String.format("%s_%s_%s_%s", strArrExtractKeys[0], strArrExtractKeys[1], strArrExtractKeys[2], strArrExtractKeys[3]);
                    VideoCacheInfo videoCacheInfo = new VideoCacheInfo(str2, str4, str4, strArrExtractKeys.length == 5 ? strArrExtractKeys[4] : null);
                    if (!this.keyCache.containsKey(str3)) {
                        this.keyCache.put(str3, videoCacheInfo);
                    }
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public void addProtectKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TTVideoEngineLog.i(TAG, String.format("start add protect key:%s", str));
        this.protectKeyManager.addProtectKey(str);
        TTVideoEngineLog.d(TAG, String.format("end add protect key:%s", str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        com.ss.ttvideoengine.utils.TTVideoEngineLog.e(com.ss.ttvideoengine.VideoCacheManager.TAG, java.lang.String.format("read data err:%s", r12));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean checkMD5(java.lang.String r12, java.lang.String r13, long r14) throws java.io.IOException {
        /*
            r11 = this;
            r0 = 0
            if (r12 == 0) goto Lc2
            if (r13 == 0) goto Lc2
            r1 = 0
            int r3 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r3 > 0) goto Ld
            goto Lc2
        Ld:
            java.io.File r3 = new java.io.File
            r3.<init>(r12)
            boolean r4 = r3.exists()
            if (r4 == 0) goto La7
            long r4 = r3.length()
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r4 >= 0) goto L22
            goto La7
        L22:
            r4 = 16384(0x4000, float:2.2959E-41)
            byte[] r4 = new byte[r4]
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L8e
            r5.<init>(r3)     // Catch: java.lang.Exception -> L8e
            java.lang.String r3 = "MD5"
            java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r3)     // Catch: java.lang.Throwable -> L90
        L31:
            long r6 = r14 - r1
            r8 = 16384(0x4000, double:8.095E-320)
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 <= 0) goto L3a
            r6 = r8
        L3a:
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L90
            if (r6 != 0) goto L3e
            goto L53
        L3e:
            int r6 = r5.read(r4, r0, r6)     // Catch: java.lang.Throwable -> L90
            if (r6 >= 0) goto L92
            java.lang.String r14 = com.ss.ttvideoengine.VideoCacheManager.TAG     // Catch: java.lang.Throwable -> L90
            java.lang.String r15 = "read data err:%s"
            java.lang.Object[] r12 = new java.lang.Object[]{r12}     // Catch: java.lang.Throwable -> L90
            java.lang.String r12 = java.lang.String.format(r15, r12)     // Catch: java.lang.Throwable -> L90
            com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r14, r12)     // Catch: java.lang.Throwable -> L90
        L53:
            r5.close()     // Catch: java.lang.Exception -> L8e
            java.math.BigInteger r12 = new java.math.BigInteger
            byte[] r14 = r3.digest()
            r15 = 1
            r12.<init>(r15, r14)
            java.lang.String r14 = "%032x"
            java.lang.Object[] r1 = new java.lang.Object[]{r12}
            java.lang.String r14 = java.lang.String.format(r14, r1)
            java.lang.String r1 = com.ss.ttvideoengine.VideoCacheManager.TAG
            r2 = 16
            java.lang.String r12 = r12.toString(r2)
            java.lang.Object[] r12 = new java.lang.Object[]{r13, r12}
            java.lang.String r2 = "cache md5:%s compute md5:%s"
            java.lang.String r12 = java.lang.String.format(r2, r12)
            com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r1, r12)
            boolean r12 = r13.equals(r14)
            if (r12 == 0) goto L8d
            java.lang.String r12 = com.ss.ttvideoengine.VideoCacheManager.TAG
            java.lang.String r13 = "md5 match right"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r12, r13)
            return r15
        L8d:
            return r0
        L8e:
            r12 = move-exception
            goto La3
        L90:
            r12 = move-exception
            goto L98
        L92:
            long r7 = (long) r6
            long r1 = r1 + r7
            r3.update(r4, r0, r6)     // Catch: java.lang.Throwable -> L90
            goto L31
        L98:
            throw r12     // Catch: java.lang.Throwable -> L99
        L99:
            r13 = move-exception
            r5.close()     // Catch: java.lang.Throwable -> L9e
            goto La2
        L9e:
            r14 = move-exception
            r12.addSuppressed(r14)     // Catch: java.lang.Exception -> L8e
        La2:
            throw r13     // Catch: java.lang.Exception -> L8e
        La3:
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r12)
            return r0
        La7:
            java.lang.String r13 = com.ss.ttvideoengine.VideoCacheManager.TAG
            long r1 = r3.length()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Long r14 = java.lang.Long.valueOf(r14)
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r1, r14}
            java.lang.String r14 = "file not exist or filesize not engough:%s length:%d filesize:%d"
            java.lang.String r12 = java.lang.String.format(r14, r12)
            com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r13, r12)
        Lc2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.VideoCacheManager.checkMD5(java.lang.String, java.lang.String, long):boolean");
    }

    public void cleanIfNecessary() {
        TTVideoEngineLog.d(TAG, "start clean file maxSize: " + this.maxSize);
        trimSize(this.maxSize);
        TTVideoEngineLog.d(TAG, "end clean file maxSize: " + this.maxSize);
    }

    public void clear() {
        TTVideoEngineLog.d(TAG, "start clear all cache");
        trimSize(0L);
        TTVideoEngineLog.d(TAG, "end clear all cache");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ss.ttvideoengine.model.VideoCacheInfo getCacheInfo(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r7.readLock
            boolean r1 = r1.tryLock()
            if (r1 == 0) goto L63
            java.util.LinkedHashMap<java.lang.String, com.ss.ttvideoengine.model.VideoCacheInfo> r1 = r7.keyCache     // Catch: java.lang.Throwable -> L57
            java.lang.Object r1 = r1.get(r8)     // Catch: java.lang.Throwable -> L57
            com.ss.ttvideoengine.model.VideoCacheInfo r1 = (com.ss.ttvideoengine.model.VideoCacheInfo) r1     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto L50
            java.lang.String r2 = r1.spadeaKey     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = com.ss.ttvideoengine.utils.TTHelper.customBase64Decode(r2)     // Catch: java.lang.Throwable -> L3d
            r1.spadeaKey = r2     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = r1.fileName     // Catch: java.lang.Throwable -> L3d
            java.lang.String[] r2 = r7.extractKeys(r2)     // Catch: java.lang.Throwable -> L3d
            boolean r3 = r7.isValidKeys(r2)     // Catch: java.lang.Throwable -> L3d
            if (r3 == 0) goto L40
            java.lang.String r3 = r1.filePath     // Catch: java.lang.Throwable -> L3d
            r4 = 2
            r4 = r2[r4]     // Catch: java.lang.Throwable -> L3d
            r5 = 3
            r2 = r2[r5]     // Catch: java.lang.Throwable -> L3d
            long r5 = java.lang.Long.parseLong(r2)     // Catch: java.lang.Throwable -> L3d
            boolean r2 = r7.checkMD5(r3, r4, r5)     // Catch: java.lang.Throwable -> L3d
            if (r2 != 0) goto L50
            goto L40
        L3d:
            r8 = move-exception
            r0 = r1
            goto L58
        L40:
            java.lang.String r2 = com.ss.ttvideoengine.VideoCacheManager.TAG     // Catch: java.lang.Throwable -> L3d
            java.lang.String r3 = "get info err"
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.lang.Throwable -> L3d
            java.lang.String r8 = java.lang.String.format(r3, r8)     // Catch: java.lang.Throwable -> L3d
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r2, r8)     // Catch: java.lang.Throwable -> L3d
            goto L51
        L50:
            r0 = r1
        L51:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r8 = r7.readLock
            r8.unlock()
            return r0
        L57:
            r8 = move-exception
        L58:
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r8)     // Catch: java.lang.Throwable -> L5c
            goto L51
        L5c:
            r8 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r7.readLock
            r0.unlock()
            throw r8
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.VideoCacheManager.getCacheInfo(java.lang.String):com.ss.ttvideoengine.model.VideoCacheInfo");
    }

    public void init() {
        String strCustomBase64Encode;
        TTVideoEngineLog.i(TAG, "start init videocachemanager");
        this.writeLock.lock();
        try {
            if (!this.isInited && isValidDir(dir)) {
                File[] fileArrListFiles = dir.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    final HashMap map = new HashMap(fileArrListFiles.length);
                    ArrayList arrayList = new ArrayList(fileArrListFiles.length);
                    for (File file : fileArrListFiles) {
                        if (file.isFile()) {
                            arrayList.add(file);
                            map.put(file, Long.valueOf(file.lastModified()));
                        }
                    }
                    Collections.sort(arrayList, new Comparator<File>() { // from class: com.ss.ttvideoengine.VideoCacheManager.1
                        @Override // java.util.Comparator
                        public int compare(File file2, File file3) {
                            return Long.valueOf(TTHelper.safelyUnbox((Long) map.get(file2))).compareTo(Long.valueOf(TTHelper.safelyUnbox((Long) map.get(file3))));
                        }
                    });
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        File file2 = (File) it.next();
                        TTVideoEngineLog.i(TAG, String.format("add file:%s", file2.getName()));
                        this.cache.put(getKey(file2), file2);
                        String[] strArrExtractKeys = extractKeys(file2);
                        if (isValidKeys(strArrExtractKeys)) {
                            String str = String.format("%s_%s", strArrExtractKeys[0], strArrExtractKeys[1]);
                            String str2 = String.format("%s_%s_%s_%s", strArrExtractKeys[0], strArrExtractKeys[1], strArrExtractKeys[2], strArrExtractKeys[3]);
                            String str3 = strArrExtractKeys.length == 5 ? strArrExtractKeys[4] : null;
                            String canonicalPath = file2.getCanonicalPath();
                            if (str3 != null && str3.length() > 0 && (strCustomBase64Encode = TTHelper.customBase64Encode(str3)) != null && !strCustomBase64Encode.equals(str3)) {
                                canonicalPath = canonicalPath.replace(str3, strCustomBase64Encode);
                                file2.renameTo(new File(canonicalPath));
                                str3 = strCustomBase64Encode;
                            }
                            this.keyCache.put(str, new VideoCacheInfo(canonicalPath, str2, str2, str3));
                        }
                    }
                }
                this.isInited = true;
            }
        } finally {
            try {
                TTVideoEngineLog.d(TAG, "end init videocachemanager");
            } finally {
            }
        }
        TTVideoEngineLog.d(TAG, "end init videocachemanager");
    }

    public boolean isCacheInfoExist(String str) {
        if (!TextUtils.isEmpty(str) && this.readLock.tryLock()) {
            try {
                return this.keyCache.containsKey(str);
            } catch (Throwable th) {
                try {
                    TTVideoEngineLog.d(th);
                } finally {
                    this.readLock.unlock();
                }
            }
        }
        return false;
    }

    public boolean isValidDir(File file) {
        return file != null && file.exists() && file.isDirectory() && file.canRead() && file.canWrite();
    }

    public boolean isValidKeys(String[] strArr) {
        if (strArr == null || !(strArr.length == 4 || strArr.length == 5)) {
            return false;
        }
        for (String str : strArr) {
            if (str == null) {
                return false;
            }
        }
        return true;
    }

    public void removeProtectKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TTVideoEngineLog.i(TAG, String.format("start remove protect key:%s", str));
        this.protectKeyManager.removeProtectKey(str);
        TTVideoEngineLog.d(TAG, String.format("end remove protect key:%s", str));
    }

    public void setMaxSize(long j) {
        this.maxSize = j;
    }

    public void start() {
        this.clearTask.postMessage(this, 0);
    }

    private VideoCacheManager() {
        this.cache = new LinkedHashMap<>(0, 0.75f, true);
        this.keyCache = new LinkedHashMap<>(0, 0.75f, true);
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.lock = reentrantReadWriteLock;
        this.readLock = reentrantReadWriteLock.readLock();
        this.writeLock = reentrantReadWriteLock.writeLock();
        this.maxSize = 209715200L;
        this.cleanFactor = 0.3f;
        this.isInited = false;
        this.protectKeyManager = new ProtectKeyManager();
        this.clearTask = new ClearTask();
    }

    private String[] extractKeys(String str) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split("\\.")) == null || strArrSplit.length <= 0) {
            return null;
        }
        return strArrSplit[0].split("_");
    }
}
