package com.ss.mediakit.fetcher;

import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.Locale;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes6.dex */
public class AVMDLURLFetcherBridge implements AVMDLURLFetcherListener {
    private static final String TAG = "AVMDLURLFetcherBridge";
    private static AVMDLFetcherMakerInterface fetcherMaker = null;
    private static AVMDLNewFetcherMakerInterface newFetcherMaker = null;
    private static int sJniVersion = 2;
    private AVMDLURLFetcherInterface fetcherInstance;
    public String rawKey = null;
    public String fileKey = null;
    public String oldURL = null;
    String newURL = null;
    public String engineId = null;
    boolean isFinish = false;
    private Lock lock = new ReentrantLock();
    private long handle = 0;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static /* synthetic */ String m13036O0Oo0O0Oo0(AVMDLURLFetcherBridge aVMDLURLFetcherBridge) {
        aVMDLURLFetcherBridge.getClass();
        return String.format(Locale.US, "remove fetcher rawkey:%s, fileKey:%s", aVMDLURLFetcherBridge.rawKey, aVMDLURLFetcherBridge.fileKey);
    }

    private static native void _notifyFetcherResult(long j, String str, String str2, String str3);

    private static native void _notifyFetcherResult(long j, String str, String str2, String str3, int i);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ String m13038oOOoooOOoo(AVMDLURLFetcherBridge aVMDLURLFetcherBridge) {
        aVMDLURLFetcherBridge.getClass();
        return String.format(Locale.US, "----start release fetcher:%s", aVMDLURLFetcherBridge);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ String m13039oOoOoOoO(AVMDLURLFetcherBridge aVMDLURLFetcherBridge, int i) {
        aVMDLURLFetcherBridge.getClass();
        return String.format(Locale.US, "receive completion code:%d result:%s", Integer.valueOf(i), aVMDLURLFetcherBridge.newURL);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ String m13040oOooOoOooO(AVMDLURLFetcherBridge aVMDLURLFetcherBridge, int i) {
        aVMDLURLFetcherBridge.getClass();
        return String.format(Locale.US, "has fetch finished not need cur completion code:%d result:%s", Integer.valueOf(i), aVMDLURLFetcherBridge.newURL);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ String m13041oOooooOooo(AVMDLURLFetcherBridge aVMDLURLFetcherBridge) {
        aVMDLURLFetcherBridge.getClass();
        return String.format(Locale.US, "****end call release:%s", aVMDLURLFetcherBridge);
    }

    public static void setFetcherMaker(AVMDLFetcherMakerInterface aVMDLFetcherMakerInterface) {
        if (aVMDLFetcherMakerInterface != null) {
            fetcherMaker = aVMDLFetcherMakerInterface;
        }
    }

    public static void setNewFetcherMaker(AVMDLNewFetcherMakerInterface aVMDLNewFetcherMakerInterface) {
        if (aVMDLNewFetcherMakerInterface != null) {
            newFetcherMaker = aVMDLNewFetcherMakerInterface;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getNewUrl(com.ss.mediakit.fetcher.AVMDLURLFetcherInterface r11, java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        /*
            r10 = this;
            r10.rawKey = r12
            r10.fileKey = r13
            r10.oldURL = r14
            int r14 = r11.start(r12, r13, r14, r10)
            r0 = 0
            if (r14 <= 0) goto L5d
            java.lang.String[] r11 = r11.getURLs()
            java.lang.String r1 = "AVMDLURLFetcherBridge"
            if (r11 == 0) goto L53
            int r2 = r11.length
            if (r2 != 0) goto L19
            goto L53
        L19:
            long r2 = r10.handle
            r4 = 0
            int r14 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r14 == 0) goto L5d
            r14 = r11[r0]
            r10.newURL = r14
            java.lang.String r14 = "start notify result"
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r14)
            int r14 = com.ss.mediakit.fetcher.AVMDLURLFetcherBridge.sJniVersion
            r2 = 2
            r3 = 1
            r9 = 1
            if (r14 != r2) goto L40
            long r4 = r10.handle     // Catch: java.lang.UnsatisfiedLinkError -> L3b
            r8 = r11[r0]     // Catch: java.lang.UnsatisfiedLinkError -> L3b
            r6 = r12
            r7 = r13
            _notifyFetcherResult(r4, r6, r7, r8, r9)     // Catch: java.lang.UnsatisfiedLinkError -> L3d
            goto L42
        L3b:
            r6 = r12
            r7 = r13
        L3d:
            com.ss.mediakit.fetcher.AVMDLURLFetcherBridge.sJniVersion = r3
            goto L42
        L40:
            r6 = r12
            r7 = r13
        L42:
            int r12 = com.ss.mediakit.fetcher.AVMDLURLFetcherBridge.sJniVersion
            if (r12 != r3) goto L4d
            long r12 = r10.handle
            r11 = r11[r0]
            _notifyFetcherResult(r12, r6, r7, r11)
        L4d:
            java.lang.String r11 = "end notify result"
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r11)
            return r9
        L53:
            com.ss.mediakit.fetcher.O0OooūO0Oooېū r11 = new com.ss.mediakit.fetcher.O0OooūO0Oooېū
            r11.<init>()
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r11)
            r11 = -2
            return r11
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.fetcher.AVMDLURLFetcherBridge.getNewUrl(com.ss.mediakit.fetcher.AVMDLURLFetcherInterface, java.lang.String, java.lang.String, java.lang.String):int");
    }

    public String getResult() {
        this.lock.lock();
        try {
            String str = this.newURL;
            this.lock.unlock();
            AVMDLLog.d(TAG, "****get result:" + str);
            return str;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public boolean isFinish() {
        return this.isFinish;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:3:0x0005, B:7:0x000d, B:9:0x0010, B:12:0x0019, B:14:0x002c, B:17:0x0036, B:19:0x003d, B:24:0x0048, B:26:0x004c, B:27:0x0053, B:22:0x0043, B:28:0x0059), top: B:36:0x0005 }] */
    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCompletion(final int r10, java.lang.String r11, java.lang.String r12, java.lang.String[] r13) {
        /*
            r9 = this;
            java.util.concurrent.locks.Lock r0 = r9.lock
            r0.lock()
            boolean r0 = r9.isFinish     // Catch: java.lang.Throwable -> L16
            java.lang.String r1 = "AVMDLURLFetcherBridge"
            if (r0 != 0) goto L59
            if (r13 == 0) goto L19
            int r0 = r13.length     // Catch: java.lang.Throwable -> L16
            if (r0 <= 0) goto L19
            r0 = 0
            r13 = r13[r0]     // Catch: java.lang.Throwable -> L16
            r9.newURL = r13     // Catch: java.lang.Throwable -> L16
            goto L19
        L16:
            r0 = move-exception
            r10 = r0
            goto L68
        L19:
            com.ss.mediakit.fetcher.oOoOŞoOoO๓Ş r13 = new com.ss.mediakit.fetcher.oOoOŞoOoO๓Ş     // Catch: java.lang.Throwable -> L16
            r13.<init>()     // Catch: java.lang.Throwable -> L16
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r13)     // Catch: java.lang.Throwable -> L16
            r13 = 1
            r9.isFinish = r13     // Catch: java.lang.Throwable -> L16
            long r2 = r9.handle     // Catch: java.lang.Throwable -> L16
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L62
            java.lang.String r0 = "start notify result"
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r0)     // Catch: java.lang.Throwable -> L16
            int r0 = com.ss.mediakit.fetcher.AVMDLURLFetcherBridge.sJniVersion     // Catch: java.lang.Throwable -> L16
            r2 = 2
            if (r0 != r2) goto L46
            long r3 = r9.handle     // Catch: java.lang.Throwable -> L16 java.lang.UnsatisfiedLinkError -> L41
            java.lang.String r7 = r9.newURL     // Catch: java.lang.Throwable -> L16 java.lang.UnsatisfiedLinkError -> L41
            r8 = r10
            r5 = r11
            r6 = r12
            _notifyFetcherResult(r3, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L16 java.lang.UnsatisfiedLinkError -> L43
            goto L48
        L41:
            r5 = r11
            r6 = r12
        L43:
            com.ss.mediakit.fetcher.AVMDLURLFetcherBridge.sJniVersion = r13     // Catch: java.lang.Throwable -> L16
            goto L48
        L46:
            r5 = r11
            r6 = r12
        L48:
            int r10 = com.ss.mediakit.fetcher.AVMDLURLFetcherBridge.sJniVersion     // Catch: java.lang.Throwable -> L16
            if (r10 != r13) goto L53
            long r10 = r9.handle     // Catch: java.lang.Throwable -> L16
            java.lang.String r12 = r9.newURL     // Catch: java.lang.Throwable -> L16
            _notifyFetcherResult(r10, r5, r6, r12)     // Catch: java.lang.Throwable -> L16
        L53:
            java.lang.String r10 = "end notify result"
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r10)     // Catch: java.lang.Throwable -> L16
            goto L62
        L59:
            r8 = r10
            com.ss.mediakit.fetcher.oOOooşoOOooವş r10 = new com.ss.mediakit.fetcher.oOOooşoOOooವş     // Catch: java.lang.Throwable -> L16
            r10.<init>()     // Catch: java.lang.Throwable -> L16
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r10)     // Catch: java.lang.Throwable -> L16
        L62:
            java.util.concurrent.locks.Lock r10 = r9.lock
            r10.unlock()
            return
        L68:
            java.util.concurrent.locks.Lock r11 = r9.lock
            r11.unlock()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.fetcher.AVMDLURLFetcherBridge.onCompletion(int, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    public void release() {
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.fetcher.O0O0oŦO0O0oࢼŦ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLURLFetcherBridge.m13038oOOoooOOoo(this.f14777oOooOoOooO);
            }
        });
        this.lock.lock();
        try {
            this.handle = 0L;
            this.lock.unlock();
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.fetcher.O0OOoŨO0OOoચŨ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLURLFetcherBridge.m13036O0Oo0O0Oo0(this.f14778oOooOoOooO);
                }
            });
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.fetcher.O0Oo0ũO0Oo0ಒũ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLURLFetcherBridge.m13041oOooooOooo(this.f14779oOooOoOooO);
                }
            });
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public int start(long j, String str, String str2, String str3) {
        final int newUrl;
        AVMDLURLFetcherInterface fetcher;
        AVMDLLog.d(TAG, "----old api fallback retry Jni");
        AVMDLLog.d(TAG, "----start fetch rawkey:" + str);
        if (fetcherMaker == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            AVMDLLog.d(TAG, "****end fetch fail,fetcherMaker is null or rawky or filekey or originurl is null");
            return -1;
        }
        AVMDLLog.d(TAG, "----old api fallback retry engine");
        this.lock.lock();
        this.handle = j;
        try {
            try {
                fetcher = fetcherMaker.getFetcher(str, str2, str3);
                this.fetcherInstance = fetcher;
            } catch (Exception e) {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.fetcher.O000oŠO000o͗Š
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "****call start failed, get exception: %s", e.toString());
                    }
                });
                this.lock.unlock();
                newUrl = -999;
            }
            if (fetcher == null) {
                AVMDLLog.d(TAG, "****fail, get fetcher is null");
                return -1;
            }
            newUrl = getNewUrl(fetcher, str, str2, str3);
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.fetcher.O00ooťO00ooӂť
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "****call start end, result:%d", Integer.valueOf(newUrl));
                }
            });
            return newUrl;
        } finally {
            this.lock.unlock();
        }
    }

    public int start(long j, String str, String str2, String str3, String str4) {
        final int newUrl;
        AVMDLURLFetcherInterface fetcher;
        AVMDLLog.d(TAG, "----new api fallback retry Jni");
        AVMDLLog.d(TAG, "----start fetch rawkey:" + str);
        AVMDLLog.d(TAG, "----start fetch engineID is:" + str4);
        if (newFetcherMaker != null) {
            AVMDLLog.d(TAG, "----new api fallback retry engine");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                this.lock.lock();
                this.handle = j;
                try {
                    try {
                        this.engineId = str4;
                        fetcher = newFetcherMaker.getFetcher(str, str2, str3, str4);
                        this.fetcherInstance = fetcher;
                    } catch (Exception e) {
                        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.fetcher.oOooOęoOooOၑę
                            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                            public final String get() {
                                return String.format(Locale.US, "****call start failed, get exception: %s", e.toString());
                            }
                        });
                        this.lock.unlock();
                        newUrl = -999;
                    }
                    if (fetcher == null) {
                        AVMDLLog.d(TAG, "****fail, get fetcher is null");
                        this.lock.unlock();
                        return -1;
                    }
                    newUrl = getNewUrl(fetcher, str, str2, str3);
                    this.lock.unlock();
                    AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.fetcher.oOoooĚoOoooюĚ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return String.format(Locale.US, "****call start end, result:%d", Integer.valueOf(newUrl));
                        }
                    });
                    return newUrl;
                } catch (Throwable th) {
                    this.lock.unlock();
                    throw th;
                }
            }
            AVMDLLog.d(TAG, "****end fetch fail,fetcherMaker is null or rawky or filekey or originurl or engineId is null");
            return -1;
        }
        AVMDLLog.d(TAG, "----old api fallback retry engine");
        return start(j, str, str2, str3);
    }
}
