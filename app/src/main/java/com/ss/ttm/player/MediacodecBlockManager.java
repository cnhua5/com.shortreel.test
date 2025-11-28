package com.ss.ttm.player;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.ss.ttm.utils.AVLogger;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public class MediacodecBlockManager {
    private static final String TAG = "JAJMediaCodec_" + MediacodecBlockManager.class.getSimpleName();
    private static final ArrayList<MediaCodecInfo> mCodecs = new ArrayList<>();
    private static final Object mCodecCachedLock = new Object();
    private static boolean mCodecCached = false;
    private static CodecGetter sCodecGetterInstance = null;

    public static class CodecGetter {
        public CodecGetter() {
            AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.MediacodecBlockManager.CodecGetter.1
                @Override // java.lang.Runnable
                public void run() {
                    MediacodecBlockManager.getCodecsMayBlock();
                }
            });
        }
    }

    public static class MediacodecCall implements Callable<MediaCodec> {
        private static final List<MediacodecCall> mediacodecCallList = new ArrayList();
        private String mCodecName;
        private boolean mSyncRelease;
        private boolean needRelease = false;
        private final Object resultLock = new Object();
        private MediaCodec mediaCodecResult = null;

        public MediacodecCall(String str, boolean z) {
            this.mCodecName = str;
            this.mSyncRelease = z;
            mediacodecCallList.add(this);
        }

        public void releaseResult(boolean z) {
            synchronized (this.resultLock) {
                try {
                    this.needRelease = z;
                    if (z) {
                        MediacodecBlockManager.releaseMediaCodec(this.mediaCodecResult, this.mSyncRelease);
                        this.mediaCodecResult = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public MediaCodec call() throws Exception {
            MediaCodec mediaCodec;
            MediaCodec mediaCodecCreateByCodecNameMayBlock = MediacodecBlockManager.createByCodecNameMayBlock(this.mCodecName);
            synchronized (this.resultLock) {
                try {
                    this.mediaCodecResult = mediaCodecCreateByCodecNameMayBlock;
                    if (this.needRelease) {
                        MediacodecBlockManager.releaseMediaCodec(mediaCodecCreateByCodecNameMayBlock, this.mSyncRelease);
                        this.mediaCodecResult = null;
                    }
                    mediacodecCallList.remove(this);
                    mediaCodec = this.mediaCodecResult;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return mediaCodec;
        }
    }

    public static MediaCodec createByCodecName(String str, long j, boolean z) {
        AVLogger.d(TAG, "createByCodecName timeoutMs : " + j + " , syncRelease " + z);
        if (j <= 0) {
            return createByCodecNameMayBlock(str);
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        MediacodecCall mediacodecCall = new MediacodecCall(str, z);
        try {
            try {
                return (MediaCodec) executorServiceNewSingleThreadExecutor.submit(mediacodecCall).get(j, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                AVLogger.w(TAG, e.toString());
                mediacodecCall.releaseResult(true);
                executorServiceNewSingleThreadExecutor.shutdown();
                return null;
            }
        } finally {
            mediacodecCall.releaseResult(false);
            executorServiceNewSingleThreadExecutor.shutdown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MediaCodec createByCodecNameMayBlock(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            return MediaCodec.createByCodecName(str);
        } catch (Exception e) {
            AVLogger.w(TAG, e.toString());
            return null;
        }
    }

    public static ArrayList<MediaCodecInfo> getCodecs(boolean z) {
        AVLogger.d(TAG, "getCodecs async : " + z);
        if (!z) {
            return getCodecsMayBlock();
        }
        if (sCodecGetterInstance == null) {
            synchronized (CodecGetter.class) {
                try {
                    if (sCodecGetterInstance == null) {
                        sCodecGetterInstance = new CodecGetter();
                    }
                } finally {
                }
            }
        }
        synchronized (mCodecCachedLock) {
            try {
                if (!mCodecCached) {
                    return null;
                }
                return mCodecs;
            } finally {
            }
        }
    }

    public static synchronized ArrayList<MediaCodecInfo> getCodecsMayBlock() {
        ArrayList<MediaCodecInfo> arrayList;
        try {
            synchronized (mCodecCachedLock) {
                String str = TAG;
                StringBuilder sb = new StringBuilder();
                sb.append("mCodecCached : ");
                sb.append(mCodecCached);
                sb.append(" , mCodecs size:");
                ArrayList<MediaCodecInfo> arrayList2 = mCodecs;
                sb.append(arrayList2.size());
                AVLogger.d(str, sb.toString());
                if (mCodecCached) {
                    return arrayList2;
                }
                try {
                    int codecCount = MediaCodecList.getCodecCount();
                    ArrayList arrayList3 = new ArrayList();
                    for (int i = 0; i < codecCount; i++) {
                        arrayList3.add(MediaCodecList.getCodecInfoAt(i));
                    }
                    synchronized (mCodecCachedLock) {
                        arrayList = mCodecs;
                        arrayList.addAll(arrayList3);
                        mCodecCached = true;
                    }
                    AVLogger.d(TAG, "cache complete, mCodecCached : " + mCodecCached + " , mCodecs size:" + arrayList.size());
                    return arrayList;
                } catch (Exception unused) {
                    AVLogger.w(TAG, "mediaserver died");
                    return null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void releaseCodecSync(MediaCodec mediaCodec) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (mediaCodec != null) {
            try {
                mediaCodec.release();
            } catch (Exception e) {
                AVLogger.w(TAG, mediaCodec + " release failed : " + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void releaseMediaCodec(final MediaCodec mediaCodec, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (z) {
            releaseCodecSync(mediaCodec);
            return;
        }
        try {
            AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.MediacodecBlockManager.1
                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    AVLogger.d(MediacodecBlockManager.TAG, "start releaseCodec task");
                    MediacodecBlockManager.releaseCodecSync(mediaCodec);
                }
            });
        } catch (Throwable unused) {
            AVLogger.w(TAG, "new thread failed");
            releaseCodecSync(mediaCodec);
        }
    }
}
