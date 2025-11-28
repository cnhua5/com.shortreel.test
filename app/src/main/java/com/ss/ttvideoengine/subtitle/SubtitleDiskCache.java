package com.ss.ttvideoengine.subtitle;

import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class SubtitleDiskCache {
    private static final int MAX_CACHE_COUNT = 500;
    private static final String TAG = "SubtitleDiskCache";
    private static SubtitleDiskCache sInstance;
    private final File mDirectory;
    private final int mMaxCount;

    public static class DiskCacheItem {

        @NonNull
        public final String result;
        public final long time;

        public DiskCacheItem(@NonNull String str, long j) {
            this.result = str;
            this.time = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public static DiskCacheItem create(JSONObject jSONObject) throws JSONException {
            return new DiskCacheItem(jSONObject.getString("json"), jSONObject.getLong("time"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public static String toJson(DiskCacheItem diskCacheItem) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("json", diskCacheItem.result);
                jSONObject.put("time", diskCacheItem.time);
            } catch (JSONException e) {
                TTVideoEngineLog.d(e);
            }
            return jSONObject.toString();
        }
    }

    public static class FileEntry {
        final long lstModified;
        final File mFile;

        public FileEntry(File file) {
            this.lstModified = file.lastModified();
            this.mFile = file;
        }
    }

    private SubtitleDiskCache(File file, int i) {
        this.mDirectory = file;
        this.mMaxCount = i;
    }

    private static long calLength(File file) {
        if (file == null) {
            return -1L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long jCalLength = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                jCalLength += calLength(file2);
            }
        }
        return jCalLength;
    }

    private void clearByMaxCount() {
        LinkedList linkedList;
        if (this.mDirectory.length() <= this.mMaxCount) {
            return;
        }
        File[] fileArrListFiles = this.mDirectory.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            linkedList = null;
        } else {
            linkedList = new LinkedList();
            for (File file : fileArrListFiles) {
                linkedList.add(new FileEntry(file));
            }
            Collections.sort(linkedList, new Comparator<FileEntry>() { // from class: com.ss.ttvideoengine.subtitle.SubtitleDiskCache.1
                @Override // java.util.Comparator
                public int compare(FileEntry fileEntry, FileEntry fileEntry2) {
                    return Long.compare(fileEntry.lstModified, fileEntry2.lstModified);
                }
            });
        }
        int i = this.mMaxCount / 2;
        while (linkedList != null && !linkedList.isEmpty() && linkedList.size() > i) {
            FileEntry fileEntry = (FileEntry) linkedList.removeFirst();
            if (fileEntry != null) {
                delete(fileEntry.mFile);
            }
        }
    }

    @NonNull
    private File createFile(String str) {
        return new File(this.mDirectory, str);
    }

    private static void delete(File file) {
        File[] fileArrListFiles;
        if (file == null) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                delete(file2);
            }
        }
        file.delete();
    }

    public static SubtitleDiskCache diskCache(Context context) {
        SubtitleDiskCache subtitleDiskCache = sInstance;
        if (subtitleDiskCache != null) {
            return subtitleDiskCache;
        }
        synchronized (SubtitleDiskCache.class) {
            try {
                if (sInstance == null) {
                    sInstance = new SubtitleDiskCache(new File(context.getCacheDir(), "vod_subtitle_cache"), 500);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sInstance;
    }

    @Nullable
    private static DiskCacheItem read(File file) throws JSONException, IOException {
        if (!file.exists() || file.length() <= 0) {
            return null;
        }
        file.setLastModified(System.currentTimeMillis());
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                bufferedInputStream.read(bArr);
                DiskCacheItem diskCacheItemCreate = DiskCacheItem.create(new JSONObject(new String(bArr)));
                bufferedInputStream.close();
                fileInputStream.close();
                return diskCacheItemCreate;
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    private static void write(File file, DiskCacheItem diskCacheItem) throws JSONException, IOException {
        String json = DiskCacheItem.toJson(diskCacheItem);
        if (file.exists()) {
            delete(file);
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (file.createNewFile()) {
            file.setLastModified(System.currentTimeMillis());
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    bufferedOutputStream.write(json.getBytes());
                    bufferedOutputStream.close();
                    fileOutputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            delete(file);
            throw e;
        }
    }

    @AnyThread
    public synchronized void clear() {
        TTVideoEngineLog.d(TAG, "[subtitle][cache] clear");
        delete(this.mDirectory);
    }

    @Nullable
    @AnyThread
    public synchronized DiskCacheItem get(@NonNull String str) {
        DiskCacheItem diskCacheItem;
        String strGenerateKey = SubtitleMemoryCache.generateKey(str);
        try {
            diskCacheItem = read(createFile(strGenerateKey));
        } catch (IOException | JSONException e) {
            TTVideoEngineLog.d(e);
            diskCacheItem = null;
        }
        if (TTVideoEngineLog.d()) {
            TTVideoEngineLog.d(TAG, "[subtitle][cache] get " + strGenerateKey + " " + diskCacheItem);
        }
        return diskCacheItem;
    }

    @WorkerThread
    public synchronized boolean put(@NonNull String str, DiskCacheItem diskCacheItem) {
        clearByMaxCount();
        String strGenerateKey = SubtitleMemoryCache.generateKey(str);
        try {
            write(createFile(strGenerateKey), diskCacheItem);
            TTVideoEngineLog.d(TAG, "[subtitle][cache] put " + strGenerateKey);
        } catch (IOException e) {
            TTVideoEngineLog.d(e);
            return false;
        }
        return true;
    }

    @AnyThread
    public synchronized void remove(@NonNull String str) {
        try {
            String strGenerateKey = SubtitleMemoryCache.generateKey(str);
            File fileCreateFile = createFile(strGenerateKey);
            if (TTVideoEngineLog.d()) {
                TTVideoEngineLog.d(TAG, "[subtitle][cache] remove " + strGenerateKey);
            }
            delete(fileCreateFile);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long size() {
        long jCalLength;
        jCalLength = calLength(this.mDirectory);
        TTVideoEngineLog.d(TAG, "[subtitle][cache] size " + jCalLength);
        return jCalLength;
    }
}
