package com.ss.ttm.player;

import android.annotation.TargetApi;
import android.hardware.HardwareBuffer;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.video.AudioStats;
import com.google.android.gms.common.Scopes;
import com.kuaishou.security.kste.logic.util.RomUtils;
import com.ss.ttm.utils.AVLogger;
import com.ss.ttm.utils.Util;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

@TargetApi(16)
@Keep
/* loaded from: classes7.dex */
class AJMediaCodec {
    private static final int AV_TRC_ARIB_STD_B67 = 18;
    private static final int AV_TRC_SMPTE2084 = 16;
    private static final int CODEC_ERROR = -10000;
    private static final int CODEC_EXCEPTION_ERROR = -10001;
    private static final int CODEC_ILLEGAL_ARGUMENT = -10003;
    private static final int CODEC_ILLEGAL_STATE = -10002;
    private static final int CODEC_TIME_OUT = 3000;
    private static final double FIX_VERSION = 0.18041d;
    private static final long INPUT_TIMEOUT_US = 30000;
    private static final String KEY_CROP_BOTTOM = "crop-bottom";
    private static final String KEY_CROP_LEFT = "crop-left";
    private static final String KEY_CROP_RIGHT = "crop-right";
    private static final String KEY_CROP_TOP = "crop-top";
    private static final int NO_VALUE = -1;
    private static final int PIXEL_FORMAT_NV12 = 3;
    private static final int PIXEL_FORMAT_YUV420P = 0;
    private static final String TAG = "JAJMediaCodec";
    private static final String VENDOR_OPPO_PROPERTY = "persist.sys.aweme.hdsupport";
    private static final String VERSION_PROPERTY = "ro.config.hw_codec_support";
    private static final Condition mSingleCodecCond;
    private static final ReentrantLock mSingleCodecLock;
    private Handler mAsyncHandler;
    private HandlerThread mAsyncThread;
    private MediaCodec.BufferInfo mBufferInfo;
    private DummySurface mDummySurface;
    private String mExceptionInfo;
    private ByteBuffer[] mInputBuffers;
    private MediaCodec mMediaCodec;
    private AJMediaCodecDrmHelper mMediaCodecDrmHelper;
    private ByteBuffer[] mOutputBuffers;
    private static final ArrayList<MediaCodecInfo> mVideoHWDecoderCodecs = new ArrayList<>();
    private static final ArrayList<MediaCodecInfo> mVideoSWDecoderCodecs = new ArrayList<>();
    private static final ArrayList<MediaCodecInfo> mAudioSWDecoderCodecs = new ArrayList<>();
    private static final Object mCodecListLock = new Object();
    private static boolean mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround = false;
    private static boolean mDeviceNeedsSetOutputSurfaceWorkaround = false;
    private static boolean mIsInitDetected = false;
    private static boolean mIsByteVC1Blocklist = false;
    private static boolean mNeedByteVC1WorkAround = false;
    private static int mIsByteVC1BlocklistEnable = 1;
    private static int mEnableMediaCodecSyncClose = 0;
    private static final Object mAsyncLock = new Object();
    private static int mCodecInstanceNums = 0;
    private boolean mInputBuffersValid = false;
    private android.media.MediaFormat mOutputMediaFormat = null;
    private final AJMediaFormat mAJMediaFormat = new AJMediaFormat();
    private int mMcMode = 0;
    private long mHandler = 0;
    private int mPendingFlushCount = 0;
    private final Object mAsyncLock2 = new Object();
    private boolean mCodecIsClosed = false;
    private MediaCodecInfo mCodecInfo = null;
    private String mCodecType = null;
    private int mSupportAdaptivePlayBack = -1;
    private int mFixedMemcpyCrash = 0;
    private int mEnableSingleCodec = 0;
    private int mDowngradeSw = 0;
    private int mHandleOutputBuffersChanged = 0;
    private int mEnableBlockMode = 0;
    private int mEnableUseCodec2 = 0;
    private ConcurrentHashMap<Integer, MediaCodec.LinearBlock> mBlockHashMap = new ConcurrentHashMap<>();
    private int mMCOperatingRateMode = 0;
    private int mMCPriority = 0;
    private int mEnableMCVppLevel = 0;
    private int mMCVppLevel = 0;
    private int mEnableMCVppDebug = 0;
    private int mEnableHisiFrequence = 0;
    private int mHisiFrequenceValue = 0;
    private int mEnableQcomOrder = 0;
    private int mEnableQcomSliceDelivery = 0;
    private int mEnableQcomTimestampReorder = 0;
    private int mEnableQcomCpuAffinityMask = 0;
    private int mQcomCpuAffinityMaskValue = 0;
    private int mEnableQcomEarlyNotify = 0;
    private int mQcomEarlyNotifyValue = 0;
    private int mEnableLowLatency = 0;
    private int mEnableHisiLowLatency = 0;
    private int mCreateCodecTimeoutMs = 0;
    private boolean mEnableCacheCodecAsync = false;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        mSingleCodecLock = reentrantLock;
        mSingleCodecCond = reentrantLock.newCondition();
    }

    @CalledByNative
    public AJMediaCodec() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z = false;
        this.mMediaCodecDrmHelper = null;
        if (!mIsInitDetected) {
            if (Util.HARDWARE.toLowerCase(Locale.US).startsWith("mt") && Util.SDK_INT < 26) {
                z = true;
            }
            mNeedByteVC1WorkAround = z;
            if (isHisiByteVC1BlockList() || isMtkByteVC1BlockList()) {
                mIsByteVC1Blocklist = true;
            }
        }
        codecNeedsSetOutputSurfaceWorkaround();
        mIsInitDetected = true;
        this.mMediaCodecDrmHelper = new AJMediaCodecDrmHelper();
        AVLogger.InfoTrackLife(TAG, this, "JAJMediaCodec#^workaround:" + mDeviceNeedsSetOutputSurfaceWorkaround);
    }

    private static native void _clearBufferIndex(long j);

    private static native void _clearBufferIndex2(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void _onClosed2(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void _onEmptyBuffer(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void _onEmptyBuffer2(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void _onError(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void _onError2(long j, int i, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void _onFilledBuffer(long j, int i, int i2, int i3, long j2, int i4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void _onFilledBuffer2(long j, int i, int i2, int i3, long j2, int i4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void _onFormatChanged(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void _onFormatChanged2(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9);

    private static native void _setSurfaceCompleted(long j);

    private static native void _setSurfaceCompleted2(long j);

    public static int ceilDivide(int i, int i2) {
        return ((i + i2) - 1) / i2;
    }

    private static boolean codecNeedsFlushWorkaround(String str) {
        int i = Util.SDK_INT;
        if (i < 18) {
            return true;
        }
        if (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) {
            return true;
        }
        if (i == 19 && Util.MODEL.startsWith("SM-G800")) {
            return "OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:10:0x0018, B:42:0x0076, B:15:0x0020, B:31:0x0052, B:36:0x0063, B:41:0x0074, B:39:0x006c, B:22:0x0036, B:30:0x0050, B:25:0x003f, B:28:0x0048, B:43:0x0078), top: B:48:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean codecNeedsSetOutputSurfaceWorkaround() {
        /*
            java.lang.Class<com.ss.ttm.player.AJMediaCodec> r0 = com.ss.ttm.player.AJMediaCodec.class
            monitor-enter(r0)
            boolean r1 = com.ss.ttm.player.AJMediaCodec.mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L78
            int r1 = com.ss.ttm.utils.Util.SDK_INT     // Catch: java.lang.Throwable -> L1b
            r2 = 27
            r3 = 1
            if (r1 > r2) goto L1d
            java.lang.String r4 = "dangal"
            java.lang.String r5 = com.ss.ttm.utils.Util.DEVICE     // Catch: java.lang.Throwable -> L1b
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L1b
            if (r4 == 0) goto L1d
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L1b
            goto L76
        L1b:
            r1 = move-exception
            goto L7c
        L1d:
            if (r1 < r2) goto L20
            goto L76
        L20:
            java.lang.String r1 = com.ss.ttm.utils.Util.DEVICE     // Catch: java.lang.Throwable -> L1b
            int r2 = r1.hashCode()     // Catch: java.lang.Throwable -> L1b
            r4 = 99329(0x18401, float:1.3919E-40)
            if (r2 == r4) goto L48
            r4 = 3351335(0x332327, float:4.69622E-39)
            if (r2 == r4) goto L3f
            r4 = 1865889110(0x6f373556, float:5.6700236E28)
            if (r2 == r4) goto L36
            goto L52
        L36:
            java.lang.String r2 = "santoni"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L52
            goto L50
        L3f:
            java.lang.String r2 = "mido"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L52
            goto L50
        L48:
            java.lang.String r2 = "deb"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L52
        L50:
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L1b
        L52:
            java.lang.String r1 = com.ss.ttm.utils.Util.MODEL     // Catch: java.lang.Throwable -> L1b
            int r2 = r1.hashCode()     // Catch: java.lang.Throwable -> L1b
            r4 = 2006354(0x1e9d52, float:2.811501E-39)
            if (r2 == r4) goto L6c
            r4 = 2006367(0x1e9d5f, float:2.811519E-39)
            if (r2 == r4) goto L63
            goto L76
        L63:
            java.lang.String r2 = "AFTN"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L76
            goto L74
        L6c:
            java.lang.String r2 = "AFTA"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L76
        L74:
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L1b
        L76:
            com.ss.ttm.player.AJMediaCodec.mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L1b
        L78:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            boolean r0 = com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround
            return r0
        L7c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaCodec.codecNeedsSetOutputSurfaceWorkaround():boolean");
    }

    private void createDummySurface(boolean z) {
        AVLogger.Debug(TAG, this, "create dummy surface");
        this.mDummySurface = DummySurface.newInstanceV17(z);
    }

    private String getBestCodecNameForSecure(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String[] supportedTypes;
        if (Util.SDK_INT < 21) {
            AVLogger.Debug(TAG, this, "API < 21");
            return null;
        }
        MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
        if (codecInfos == null) {
            return null;
        }
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            String name = mediaCodecInfo.getName();
            AVLogger.Debug(TAG, this, "found secure codec name : " + name);
            if (!mediaCodecInfo.isEncoder() && (supportedTypes = mediaCodecInfo.getSupportedTypes()) != null) {
                for (String str2 : supportedTypes) {
                    if (!TextUtils.isEmpty(str2) && str2.equalsIgnoreCase(str) && mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("secure-playback")) {
                        AVLogger.Warn(TAG, this, "getBestCodecNameForSecure:" + name);
                        return name;
                    }
                }
            }
        }
        return null;
    }

    private static int getMaxInputSize(String str, int i, int i2) {
        int iCeilDivide;
        int i3;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        if (str.equals("video/3gpp") || str.equals("video/mp4v-es")) {
            iCeilDivide = i * i2;
            i3 = 2;
        } else if (!str.equals("video/avc")) {
            if (!str.equals("video/x-vnd.on2.vp8")) {
                if (!str.equals("video/hevc") && !str.equals("video/x-vnd.on2.vp9")) {
                    return -1;
                }
                iCeilDivide = i * i2;
                i3 = 4;
            }
            iCeilDivide = i * i2;
            i3 = 2;
        } else {
            if ("BRAVIA 4K 2015".equals(Util.MODEL)) {
                return -1;
            }
            iCeilDivide = ceilDivide(i, 16) * ceilDivide(i2, 16) * 256;
            i3 = 2;
        }
        return (iCeilDivide * 3) / (i3 * 2);
    }

    public static String getProperty(String str, String str2) {
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
            } catch (Exception e) {
                e.printStackTrace();
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    @TargetApi(19)
    private boolean isAdaptivePlaybackV19() {
        String str;
        MediaCodecInfo mediaCodecInfo = this.mCodecInfo;
        if (mediaCodecInfo != null && (str = this.mCodecType) != null) {
            try {
                return mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("adaptive-playback");
            } catch (Exception unused) {
            }
        }
        return true;
    }

    private boolean isHisiByteVC1BlockList() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        double d;
        String property = getProperty("ro.board.platform", null);
        if (Util.SDK_INT != 26 || property == null) {
            return false;
        }
        if (!property.startsWith("kirin960") && !property.startsWith("hi3660")) {
            return false;
        }
        try {
            d = Double.parseDouble(getProperty(VERSION_PROPERTY, GLUtils.VERSION_UNKNOWN));
        } catch (NumberFormatException unused) {
            AVLogger.Warn(TAG, this, "vendor property abnormal");
            d = AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        return d < FIX_VERSION;
    }

    @TargetApi(30)
    private int isLowLatencyDecode() {
        MediaCodecInfo mediaCodecInfo;
        String str;
        if (Build.VERSION.SDK_INT >= 30 && (mediaCodecInfo = this.mCodecInfo) != null && (str = this.mCodecType) != null) {
            try {
                return mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("low-latency") ? 1 : 0;
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    private boolean isMtkByteVC1BlockList() {
        String lowerCase = Util.HARDWARE.toLowerCase(Locale.US);
        return lowerCase.startsWith("mt6763") || lowerCase.startsWith("mt6757") || lowerCase.startsWith("mt6739") || lowerCase.startsWith("mt6750");
    }

    private static void maybeSetCsdBuffers(android.media.MediaFormat mediaFormat, ByteBuffer byteBuffer, int i) {
        if (byteBuffer == null) {
            return;
        }
        mediaFormat.setByteBuffer("csd-" + i, byteBuffer);
    }

    private static void maybeSetInteger(android.media.MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFlushCompleted(Runnable runnable) {
        AVLogger.Debug(TAG, this, "onFlushCompleted, closed = " + this.mCodecIsClosed);
        synchronized ((this.mMcMode == 2 ? this.mAsyncLock2 : mAsyncLock)) {
            try {
                if (this.mCodecIsClosed) {
                    return;
                }
                int i = this.mPendingFlushCount - 1;
                this.mPendingFlushCount = i;
                if (i > 0) {
                    return;
                }
                if (i < 0) {
                    return;
                }
                if (this.mMcMode == 2) {
                    _clearBufferIndex2(this.mHandler);
                } else {
                    _clearBufferIndex(this.mHandler);
                }
                try {
                    runnable.run();
                } catch (Exception e) {
                    if (!(e instanceof IllegalStateException)) {
                        AVLogger.Error(TAG, this, e.toString());
                    } else if (this.mMcMode == 2) {
                        _onError2(this.mHandler, -10002, "onFlushCompleted exception");
                    } else {
                        _onError(this.mHandler);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSetSurfaceCompleted() {
        AVLogger.Debug(TAG, this, "onSetSurfaceCompleted, closed = " + this.mCodecIsClosed);
        synchronized ((this.mMcMode == 2 ? this.mAsyncLock2 : mAsyncLock)) {
            try {
                if (this.mCodecIsClosed) {
                    return;
                }
                if (this.mMcMode == 2) {
                    _setSurfaceCompleted2(this.mHandler);
                } else {
                    _setSurfaceCompleted(this.mHandler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @CalledByNative
    @RequiresApi(api = 18)
    private int openDrm(String str, String str2, boolean z) {
        return this.mMediaCodecDrmHelper.openDrm(str, str2, z);
    }

    @CalledByNative
    @RequiresApi(api = 18)
    private int openDrmV2(boolean z) {
        return this.mMediaCodecDrmHelper.openDrmV2(z);
    }

    private void releaseBlockHashMap() {
        ConcurrentHashMap<Integer, MediaCodec.LinearBlock> concurrentHashMap = this.mBlockHashMap;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return;
        }
        for (Map.Entry<Integer, MediaCodec.LinearBlock> entry : this.mBlockHashMap.entrySet()) {
            if (Build.VERSION.SDK_INT >= 30) {
                oOooOoOooO.m13184oOooOoOooO(entry.getValue()).recycle();
            }
        }
        this.mBlockHashMap.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    public void releaseCodec(MediaCodec mediaCodec) {
        ReentrantLock reentrantLock;
        ReentrantLock reentrantLock2;
        String str;
        Condition condition;
        String str2 = "release dummy surface:";
        if (mediaCodec == null) {
            return;
        }
        try {
            try {
                mediaCodec.release();
                condition = str2;
                if (this.mDummySurface != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("release dummy surface:");
                    DummySurface dummySurface = this.mDummySurface;
                    sb.append(dummySurface);
                    AVLogger.Debug(TAG, this, sb.toString());
                    this.mDummySurface.release();
                    this.mDummySurface = null;
                    condition = dummySurface;
                }
                str2 = condition;
            } catch (Exception e) {
                AVLogger.Warn(TAG, this, "release failed, exception = " + e);
                Condition condition2 = str2;
                if (this.mDummySurface != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("release dummy surface:");
                    DummySurface dummySurface2 = this.mDummySurface;
                    sb2.append(dummySurface2);
                    AVLogger.Debug(TAG, this, sb2.toString());
                    this.mDummySurface.release();
                    this.mDummySurface = null;
                    condition2 = dummySurface2;
                }
                str2 = condition2;
                if (this.mEnableSingleCodec == 1) {
                    try {
                        reentrantLock = mSingleCodecLock;
                        reentrantLock.lock();
                        mCodecInstanceNums--;
                        condition2 = mSingleCodecCond;
                        condition2.signal();
                        str = condition2;
                    } catch (Exception unused) {
                        reentrantLock = mSingleCodecLock;
                        str = condition2;
                    } catch (Throwable th) {
                        mSingleCodecLock.unlock();
                        throw th;
                    }
                }
            }
            if (this.mEnableSingleCodec == 1) {
                try {
                    reentrantLock = mSingleCodecLock;
                    reentrantLock.lock();
                    mCodecInstanceNums--;
                    condition = mSingleCodecCond;
                    condition.signal();
                    str = condition;
                } catch (Exception unused2) {
                    reentrantLock = mSingleCodecLock;
                    str = condition;
                } catch (Throwable th2) {
                    mSingleCodecLock.unlock();
                    throw th2;
                }
                reentrantLock.unlock();
                str2 = str;
            }
            releaseBlockHashMap();
            AVLogger.Debug(TAG, this, "codec release end");
        } catch (Throwable th3) {
            if (this.mDummySurface != null) {
                AVLogger.Debug(TAG, this, str2 + this.mDummySurface);
                this.mDummySurface.release();
                this.mDummySurface = null;
            }
            if (this.mEnableSingleCodec == 1) {
                try {
                    reentrantLock2 = mSingleCodecLock;
                    reentrantLock2.lock();
                    mCodecInstanceNums--;
                    mSingleCodecCond.signal();
                } catch (Exception unused3) {
                    reentrantLock2 = mSingleCodecLock;
                } catch (Throwable th4) {
                    mSingleCodecLock.unlock();
                    throw th4;
                }
                reentrantLock2.unlock();
            }
            releaseBlockHashMap();
            AVLogger.Debug(TAG, this, "codec release end");
            throw th3;
        }
    }

    @TargetApi(21)
    private int renderOutputBufferV21(int i, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.mMediaCodec.releaseOutputBuffer(i, j);
            return 0;
        } catch (Exception e) {
            AVLogger.Error(TAG, this, "releaseOutputBufferV21 failed, exception = " + e);
            return -10000;
        }
    }

    @TargetApi(23)
    private int setOutputSurfaceV23(MediaCodec mediaCodec, Surface surface) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            mediaCodec.setOutputSurface(surface);
            if (this.mMcMode == 1 && this.mFixedMemcpyCrash == 1) {
                synchronized (mAsyncLock) {
                    this.mAsyncHandler.post(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.6
                        @Override // java.lang.Runnable
                        public void run() {
                            AJMediaCodec.this.onSetSurfaceCompleted();
                        }
                    });
                }
            }
            if (this.mMcMode != 2 || this.mFixedMemcpyCrash != 1) {
                return 0;
            }
            this.mAsyncHandler.post(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.7
                @Override // java.lang.Runnable
                public void run() {
                    AJMediaCodec.this.onSetSurfaceCompleted();
                }
            });
            return 0;
        } catch (Exception e) {
            AVLogger.Error(TAG, this, "setOutputSurface failed, exception = " + e);
            handleCodecException(e);
            DummySurface dummySurface = this.mDummySurface;
            if (dummySurface != null) {
                dummySurface.addEvent(surface == dummySurface ? 1 : 2);
            }
            return e instanceof IllegalArgumentException ? -10003 : -1;
        }
    }

    @CalledByNative
    private boolean supportSetSurface() {
        return !mDeviceNeedsSetOutputSurfaceWorkaround;
    }

    public boolean MTKByteVC1NeedWorkAround() {
        return mNeedByteVC1WorkAround;
    }

    @CalledByNative
    public void close() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AVLogger.Debug(TAG, this, "~JAJMediaCodec#{");
        if (this.mMediaCodec != null) {
            stop();
            final MediaCodec mediaCodec = this.mMediaCodec;
            this.mInputBuffers = null;
            this.mOutputBuffers = null;
            int i = this.mMcMode;
            if (i == 1 && Util.SDK_INT >= 23) {
                synchronized (mAsyncLock) {
                    try {
                        HandlerThread handlerThread = this.mAsyncThread;
                        if (handlerThread != null) {
                            handlerThread.quit();
                        }
                        _clearBufferIndex(this.mHandler);
                        this.mCodecIsClosed = true;
                        this.mMediaCodec = null;
                    } finally {
                    }
                }
            } else if (i != 2 || Util.SDK_INT < 23) {
                this.mMediaCodec = null;
            } else {
                HandlerThread handlerThread2 = this.mAsyncThread;
                if (handlerThread2 != null) {
                    handlerThread2.quit();
                }
                this.mCodecIsClosed = true;
                this.mMediaCodec = null;
                try {
                    AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.2
                        @Override // java.lang.Runnable
                        public void run() {
                            synchronized (AJMediaCodec.this.mAsyncLock2) {
                                AVLogger.Debug(AJMediaCodec.TAG, this, "onClosed");
                                AJMediaCodec._onClosed2(AJMediaCodec.this.mHandler);
                            }
                        }
                    });
                } catch (Throwable unused) {
                    AVLogger.Warn(TAG, this, "onClosed in current thread");
                    _onClosed2(this.mHandler);
                }
            }
            if (mEnableMediaCodecSyncClose > 0) {
                AVLogger.Debug(TAG, this, "sync releaseCodec");
                releaseCodec(mediaCodec);
            } else {
                try {
                    AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.3
                        @Override // java.lang.Runnable
                        public void run() {
                            AVLogger.Debug(AJMediaCodec.TAG, this, "start releaseCodec task");
                            AJMediaCodec.this.releaseCodec(mediaCodec);
                        }
                    });
                } catch (Throwable unused2) {
                    AVLogger.Warn(TAG, this, "new thread failed");
                    releaseCodec(mediaCodec);
                }
            }
        }
        AVLogger.InfoTrackLife(TAG, this, "~JAJMediaCodec#}");
    }

    @CalledByNative
    @TargetApi(21)
    public void closeDrm() {
        this.mMediaCodecDrmHelper.closeDrm();
    }

    @CalledByNative
    public int configure(int i, int i2, int i3, int i4, int i5, String str, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, Surface surface, boolean z, boolean z2, int i6, int i7, boolean z3, int i8, boolean z4, boolean z5, int i9, int i10, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Surface surface2 = surface;
        int i12 = i6;
        int i13 = i7;
        AVLogger.Debug(TAG, this, "ttmn: configure surface = " + surface2 + ", surfaceConfigure = " + z);
        int i14 = Util.SDK_INT;
        if (i14 >= 21 && setCallback(this.mMcMode) == -1) {
            return -1;
        }
        android.media.MediaFormat mediaFormat = new android.media.MediaFormat();
        mediaFormat.setString("mime", str);
        maybeSetInteger(mediaFormat, "width", i);
        maybeSetInteger(mediaFormat, "height", i2);
        if (i12 != -1 && i13 != -1) {
            if (i12 <= i) {
                i12 = i;
            }
            maybeSetInteger(mediaFormat, "max-width", i12);
            if (i13 <= i2) {
                i13 = i2;
            }
            maybeSetInteger(mediaFormat, "max-height", i13);
        }
        maybeSetInteger(mediaFormat, MediaFormat.KEY_SAMPLE_RATE, i4);
        maybeSetInteger(mediaFormat, MediaFormat.KEY_CHANNEL_COUNT, i5);
        int maxInputSize = getMaxInputSize(str, i, i2);
        AVLogger.Debug(TAG, this, "max input = " + maxInputSize);
        maybeSetInteger(mediaFormat, "max-input-size", maxInputSize);
        maybeSetCsdBuffers(mediaFormat, byteBuffer, 0);
        maybeSetCsdBuffers(mediaFormat, byteBuffer2, 1);
        maybeSetCsdBuffers(mediaFormat, byteBuffer3, 2);
        if (z) {
            if (i14 >= 21) {
                maybeSetInteger(mediaFormat, "rotation-degrees", i3);
            }
            if ((surface2 == null || !surface2.isValid()) && i14 >= 23 && !mDeviceNeedsSetOutputSurfaceWorkaround) {
                if (this.mDummySurface == null) {
                    AVLogger.Debug(TAG, this, "create dummy surface");
                    createDummySurface(this.mMediaCodecDrmHelper.getMediaCrypto() != null);
                }
                AVLogger.Debug(TAG, this, "use dummy surface = " + this.mDummySurface);
                surface2 = this.mDummySurface;
            }
            if (surface2 == null) {
                this.mExceptionInfo = "Error: configure with null surface";
                AVLogger.Error(TAG, this, "Error: configure with null surface");
                return -10003;
            }
        }
        if (this.mMCOperatingRateMode == 2) {
            MediaCodecHelper.setMaxOperatingRate(mediaFormat);
        }
        MediaCodecHelper.setPriority(mediaFormat, this.mMCPriority);
        if (this.mEnableMCVppLevel > 0) {
            MediaCodecHelper.setupVpp(mediaFormat, this.mMCVppLevel, this.mCodecInfo.getName());
        }
        if (this.mEnableMCVppDebug > 0) {
            MediaCodecHelper.debugEffect(mediaFormat, this.mCodecInfo.getName());
        }
        if (this.mEnableHisiFrequence > 0) {
            MediaCodecHelper.setHisiFrequence(mediaFormat, this.mHisiFrequenceValue, this.mCodecInfo.getName());
        }
        if (this.mEnableQcomOrder > 0) {
            MediaCodecHelper.setQcomOrder(mediaFormat, this.mCodecInfo.getName());
        }
        if (this.mEnableQcomSliceDelivery > 0) {
            MediaCodecHelper.setQcomSliceDeliveryMode(mediaFormat, this.mCodecInfo.getName());
        }
        if (this.mEnableQcomTimestampReorder > 0) {
            MediaCodecHelper.setQcomTimestampReorder(mediaFormat, this.mCodecInfo.getName());
        }
        if (this.mEnableQcomCpuAffinityMask > 0) {
            MediaCodecHelper.setQcomCpuAffinityMask(mediaFormat, this.mQcomCpuAffinityMaskValue, this.mCodecInfo.getName());
        }
        if (this.mEnableQcomEarlyNotify > 0) {
            MediaCodecHelper.setQcomEarlyNotifyValue(mediaFormat, this.mQcomEarlyNotifyValue, this.mCodecInfo.getName());
        }
        if (this.mEnableLowLatency > 0) {
            MediaCodecHelper.setLowLatency(mediaFormat, this.mCodecInfo);
        }
        if (this.mEnableHisiLowLatency > 0) {
            MediaCodecHelper.setHisiLowLatency(mediaFormat, this.mCodecInfo.getName());
        }
        if (z3) {
            VendorQTI.setupVpp(mediaFormat, i8);
        }
        if (z4) {
            VendorQTI.debugEffect(mediaFormat);
        }
        if (z5) {
            VendorQTI.enableLowLatency(mediaFormat);
        }
        if (i11 > 0 && isLowLatencyDecode() > 0) {
            AVLogger.Debug(TAG, this, "low latency works.");
            maybeSetInteger(mediaFormat, "low-latency", 1);
        }
        if (i10 > 0 && i9 >= 0) {
            String dolbyCodecs = MediaCodecUtil.getDolbyCodecs(i9, i10);
            AVLogger.Debug(TAG, this, "dv codecs = " + dolbyCodecs);
            Pair<Integer, Integer> dolbyVisionProfileAndLevel = MediaCodecUtil.getDolbyVisionProfileAndLevel(dolbyCodecs, dolbyCodecs != null ? dolbyCodecs.split("\\.") : null);
            if (dolbyVisionProfileAndLevel != null) {
                AVLogger.Debug(TAG, this, "dv profile & level  = " + dolbyVisionProfileAndLevel.toString());
                maybeSetInteger(mediaFormat, Scopes.PROFILE, ((Integer) dolbyVisionProfileAndLevel.first).intValue());
            }
        }
        AVLogger.Debug(TAG, this, "format = " + mediaFormat);
        try {
            this.mMediaCodec.configure(mediaFormat, surface2, this.mMediaCodecDrmHelper.getMediaCrypto(), 0);
            return 0;
        } catch (Exception e) {
            handleCodecException(e);
            AVLogger.Error(TAG, this, "configure failed, codec = " + this.mMediaCodec + ", exception = " + e);
            return e instanceof IllegalArgumentException ? -10003 : -1;
        }
    }

    @CalledByNative
    public int createByCodecName(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AVLogger.Debug(TAG, this, "createByCodecName = " + str);
        try {
            boolean z = true;
            if (this.mEnableSingleCodec == 1) {
                try {
                    ReentrantLock reentrantLock = mSingleCodecLock;
                    reentrantLock.lock();
                    if (mCodecInstanceNums > 0) {
                        mSingleCodecCond.await(3000L, TimeUnit.MILLISECONDS);
                    }
                    if (mCodecInstanceNums > 0) {
                        AVLogger.Warn(TAG, this, "already create a media codec");
                        reentrantLock.unlock();
                        return -1;
                    }
                    MediaCodec mediaCodecCreateByCodecName = MediacodecBlockManager.createByCodecName(str, this.mCreateCodecTimeoutMs, mEnableMediaCodecSyncClose > 0);
                    this.mMediaCodec = mediaCodecCreateByCodecName;
                    if (mediaCodecCreateByCodecName != null) {
                        mCodecInstanceNums++;
                    }
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    mSingleCodecLock.unlock();
                    throw th;
                }
            } else {
                long j = this.mCreateCodecTimeoutMs;
                if (mEnableMediaCodecSyncClose <= 0) {
                    z = false;
                }
                this.mMediaCodec = MediacodecBlockManager.createByCodecName(str, j, z);
            }
            return this.mMediaCodec == null ? -1 : 0;
        } catch (Exception e) {
            handleCodecException(e);
            AVLogger.Error(TAG, this, "createByCodecName failed, exception = " + e);
            return -1;
        }
    }

    @CalledByNative
    @TargetApi(23)
    public void decodeFRC(int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.mMediaCodec == null || !this.mInputBuffersValid || Util.SDK_INT < 23) {
            return;
        }
        AVLogger.Debug(TAG, this, "frc level = " + i);
        Bundle bundle = new Bundle();
        bundle.putInt("vivo.video-dec.dynamic-frc", i);
        try {
            this.mMediaCodec.setParameters(bundle);
        } catch (Exception e) {
            AVLogger.Warn(TAG, this, "setParameters failed ret = " + e);
        }
    }

    @CalledByNative
    public int dequeueInputBuffer(long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            return this.mMediaCodec.dequeueInputBuffer(j);
        } catch (Exception e) {
            AVLogger.Error(TAG, this, "dequeueInputBuffer failed, exception: " + e);
            return handleCodecException(e);
        }
    }

    @CalledByNative
    public boolean drmNeedSecureDecoder(String str) {
        return this.mMediaCodecDrmHelper.drmNeedSecureDecoder(str);
    }

    @CalledByNative
    public boolean drmSupportSecureDecoder() {
        return this.mMediaCodecDrmHelper.drmSupportSecureDecoder();
    }

    @CalledByNative
    @RequiresApi(24)
    public void fillMediaCodecCryptoInfo(byte[] bArr, byte[] bArr2, int i, int i2, int[] iArr, int[] iArr2, int i3, int i4) {
        this.mMediaCodecDrmHelper.fillMediaCodecCryptoInfo(bArr, bArr2, i, i2, iArr, iArr2, i3, i4);
    }

    @CalledByNative
    public int flush() {
        AVLogger.Debug(TAG, this, "flush");
        try {
            this.mMediaCodec.flush();
            releaseBlockHashMap();
            int i = this.mMcMode;
            if (i == 1) {
                synchronized (mAsyncLock) {
                    this.mPendingFlushCount++;
                    this.mAsyncHandler.post(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.4
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (AJMediaCodec.this.mMediaCodec != null) {
                                    AJMediaCodec.this.onFlushCompleted(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.4.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (AJMediaCodec.this.mMediaCodec != null) {
                                                AJMediaCodec.this.mMediaCodec.start();
                                            }
                                        }
                                    });
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            } else if (i == 2) {
                this.mPendingFlushCount++;
                this.mAsyncHandler.post(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.5
                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        try {
                            if (AJMediaCodec.this.mMediaCodec != null) {
                                AJMediaCodec.this.onFlushCompleted(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.5.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (AJMediaCodec.this.mMediaCodec != null) {
                                            AJMediaCodec.this.mMediaCodec.start();
                                        }
                                    }
                                });
                            }
                        } catch (Exception e) {
                            AVLogger.Error(AJMediaCodec.TAG, this, e.toString());
                        }
                    }
                });
            }
            AVLogger.Debug(TAG, this, "flush done");
            return 0;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x013f A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:24:0x007f, B:26:0x0087, B:28:0x008b, B:33:0x0098, B:35:0x00a1, B:37:0x00a5, B:40:0x00ae, B:42:0x00b6, B:45:0x00bf, B:47:0x00c5, B:50:0x00cf, B:53:0x00d9, B:55:0x00e0, B:139:0x0263, B:58:0x010c, B:60:0x0114, B:63:0x011d, B:65:0x0125, B:67:0x012d, B:75:0x013f, B:78:0x0146, B:80:0x014a, B:138:0x025a, B:83:0x0158, B:85:0x015e, B:87:0x0166, B:89:0x016e, B:91:0x0172, B:92:0x0178, B:93:0x017d, B:95:0x0183, B:97:0x018b, B:99:0x0193, B:100:0x0198, B:103:0x019f, B:105:0x01bf, B:107:0x01c7, B:109:0x01cf, B:111:0x01d7, B:113:0x01df, B:115:0x01e7, B:118:0x01f0, B:120:0x01f8, B:123:0x01ff, B:126:0x0206, B:129:0x0211, B:131:0x023d, B:133:0x0243, B:136:0x024f, B:137:0x0257, B:70:0x0132, B:72:0x013a, B:140:0x026c, B:142:0x0274, B:144:0x0276, B:145:0x0281, B:147:0x0287, B:150:0x0295, B:151:0x02a1, B:153:0x02a3), top: B:157:0x007f }] */
    @com.ss.ttm.player.CalledByNative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getBestCodecName(java.lang.String r20, boolean r21) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 679
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaCodec.getBestCodecName(java.lang.String, boolean):java.lang.String");
    }

    @CalledByNative
    public int getChannelCount() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public int getColorFormat() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                int integer = mediaFormat.getInteger("color-format");
                return (integer == 21 || integer == 2130706688 || integer == 2141391872) ? 3 : 0;
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public int getColorTransfer() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                int integer = mediaFormat.getInteger("color-transfer");
                if (integer != 6) {
                    return integer != 7 ? 0 : 18;
                }
                return 16;
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public String getErrorInfo() {
        return this.mExceptionInfo;
    }

    @CalledByNative
    public int getFormatHeight() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return (mediaFormat.containsKey(KEY_CROP_RIGHT) && this.mOutputMediaFormat.containsKey(KEY_CROP_LEFT) && this.mOutputMediaFormat.containsKey(KEY_CROP_BOTTOM) && this.mOutputMediaFormat.containsKey(KEY_CROP_TOP)) ? (this.mOutputMediaFormat.getInteger(KEY_CROP_BOTTOM) - this.mOutputMediaFormat.getInteger(KEY_CROP_TOP)) + 1 : this.mOutputMediaFormat.getInteger("height");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public int getFormatWidth() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return (mediaFormat.containsKey(KEY_CROP_RIGHT) && this.mOutputMediaFormat.containsKey(KEY_CROP_LEFT) && this.mOutputMediaFormat.containsKey(KEY_CROP_BOTTOM) && this.mOutputMediaFormat.containsKey(KEY_CROP_TOP)) ? (this.mOutputMediaFormat.getInteger(KEY_CROP_RIGHT) - this.mOutputMediaFormat.getInteger(KEY_CROP_LEFT)) + 1 : this.mOutputMediaFormat.getInteger("width");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    @TargetApi(21)
    public ByteBuffer getInputBuffer(int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.mInputBuffersValid) {
            try {
                return this.mMediaCodec.getInputBuffer(i);
            } catch (Exception e) {
                AVLogger.Error(TAG, this, "getInputBuffer failed, exception = " + e);
            }
        }
        return null;
    }

    @CalledByNative
    public ByteBuffer getInputBufferByQueueRequest(int i) {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        if (this.mBlockHashMap.get(Integer.valueOf(i)) != null && oOooOoOooO.m13184oOooOoOooO(this.mBlockHashMap.get(Integer.valueOf(i))).isMappable()) {
            return oOooOoOooO.m13184oOooOoOooO(this.mBlockHashMap.get(Integer.valueOf(i))).map();
        }
        MediaCodec.LinearBlock linearBlockObtain = MediaCodec.LinearBlock.obtain(1048576, new String[]{this.mMediaCodec.getName()});
        this.mBlockHashMap.put(Integer.valueOf(i), linearBlockObtain);
        return linearBlockObtain.map();
    }

    @CalledByNative
    public ByteBuffer[] getInputBuffers() {
        if (this.mInputBuffersValid) {
            return this.mInputBuffers;
        }
        return null;
    }

    @CalledByNative
    public int getOSVerion() {
        return Util.SDK_INT;
    }

    @CalledByNative
    public ByteBuffer[] getOutputBuffers() {
        if (this.mInputBuffersValid) {
            return this.mOutputBuffers;
        }
        return null;
    }

    @CalledByNative
    public int getOutputFrameByQueueRequest(int i, int i2, int i3, int i4, RenderTrait renderTrait) {
        HardwareBuffer hardwareBuffer = (Build.VERSION.SDK_INT < 30 || renderTrait == null) ? null : this.mMediaCodec.getOutputFrame(i).getHardwareBuffer();
        if (renderTrait != null && hardwareBuffer != null) {
            android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
            int integer = mediaFormat != null ? mediaFormat.getInteger("color-standard") : -1;
            AJMediaFormat aJMediaFormat = this.mAJMediaFormat;
            renderTrait.onDrawFrame(new AJCodecHardwareBuffer(hardwareBuffer, new int[]{0, 0, aJMediaFormat.width, aJMediaFormat.height}, 0, integer));
        }
        return 0;
    }

    @CalledByNative
    public int getSampleRate() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public int getSliceHeight() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger("slice-height");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public int getStride() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger("stride");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public int handleCodecException(Exception exc) {
        this.mExceptionInfo = exc.toString();
        return Util.SDK_INT >= 21 ? handleCodecExceptionV21(exc) : exc instanceof IllegalStateException ? -10002 : -10000;
    }

    @TargetApi(21)
    public int handleCodecExceptionV21(Exception exc) {
        if (exc instanceof MediaCodec.CodecException) {
            MediaCodec.CodecException codecException = (MediaCodec.CodecException) exc;
            if (Util.SDK_INT >= 23) {
                AVLogger.Debug(TAG, this, "exception codecExc isRecoverable: " + codecException.isRecoverable() + ", errorcode: " + codecException.getErrorCode());
                if (!codecException.isRecoverable() && codecException.getErrorCode() != 1100 && codecException.getErrorCode() != 1101) {
                    return -10001;
                }
            } else {
                AVLogger.Debug(TAG, this, "exception codecExc isRecoverable: " + codecException.isRecoverable());
                if (!codecException.isRecoverable()) {
                    return -10001;
                }
            }
        }
        return exc instanceof IllegalStateException ? -10002 : -10000;
    }

    @CalledByNative
    public int isAdaptivePlayback() {
        int i = this.mSupportAdaptivePlayBack;
        if (i != -1) {
            return i;
        }
        this.mSupportAdaptivePlayBack = isAdaptivePlaybackV19() ? 1 : 0;
        if ("Q7-G1".equals(Build.MODEL) && "kunlun".equals(Build.HARDWARE)) {
            "GK6323V100C".equals(Build.BOARD);
        }
        return this.mSupportAdaptivePlayBack;
    }

    @CalledByNative
    public int queueInputBuffer(int i, int i2, int i3, long j, int i4, boolean z) throws IllegalAccessException, MediaCodec.CryptoException, IllegalArgumentException, InvocationTargetException {
        try {
            if (z) {
                this.mMediaCodec.queueSecureInputBuffer(i, i2, this.mMediaCodecDrmHelper.getCryptoInfo(), j, i4);
                return 0;
            }
            this.mMediaCodec.queueInputBuffer(i, i2, i3, j, i4);
            return 0;
        } catch (Exception e) {
            AVLogger.Error(TAG, this, "queueInputBuffer failed, exception = " + e);
            return handleCodecException(e);
        }
    }

    @CalledByNative
    public int queueInputBufferByQueueRequest(int i, int i2, int i3, long j, int i4) {
        MediaCodec.LinearBlock linearBlockM13184oOooOoOooO;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                MediaCodec.QueueRequest queueRequest = this.mMediaCodec.getQueueRequest(i);
                ConcurrentHashMap<Integer, MediaCodec.LinearBlock> concurrentHashMap = this.mBlockHashMap;
                if (concurrentHashMap != null && (linearBlockM13184oOooOoOooO = oOooOoOooO.m13184oOooOoOooO(concurrentHashMap.get(Integer.valueOf(i)))) != null) {
                    queueRequest.setLinearBlock(linearBlockM13184oOooOoOooO, 0, i3);
                }
                queueRequest.setFlags(i4);
                queueRequest.setPresentationTimeUs(j);
                queueRequest.queue();
            }
            return 0;
        } catch (Exception e) {
            AVLogger.Debug(TAG, this, "queueInputBuffer failed, exception: " + e);
            return handleCodecException(e);
        }
    }

    @CalledByNative
    public int read(AJMediaCodecFrame aJMediaCodecFrame, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        do {
            try {
                int iDequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(this.mBufferInfo, j);
                if (iDequeueOutputBuffer >= 0) {
                    aJMediaCodecFrame.data = this.mOutputBuffers[iDequeueOutputBuffer];
                    MediaCodec.BufferInfo bufferInfo = this.mBufferInfo;
                    aJMediaCodecFrame.pts = bufferInfo.presentationTimeUs;
                    aJMediaCodecFrame.index = iDequeueOutputBuffer;
                    aJMediaCodecFrame.size = bufferInfo.size;
                    aJMediaCodecFrame.flags = bufferInfo.flags;
                    return 0;
                }
                if (iDequeueOutputBuffer != -3) {
                    if (iDequeueOutputBuffer != -2) {
                        if (iDequeueOutputBuffer != -1) {
                            AVLogger.Error(TAG, this, "error, idx = " + iDequeueOutputBuffer);
                        }
                        return -1;
                    }
                    AVLogger.Debug(TAG, this, "INFO_OUTPUT_FORMAT_CHANGED");
                    try {
                        this.mOutputMediaFormat = this.mMediaCodec.getOutputFormat();
                        AVLogger.Debug(TAG, this, "getOutputFormat = " + this.mOutputMediaFormat);
                        if (this.mOutputBuffers != null) {
                            return iDequeueOutputBuffer;
                        }
                        try {
                            this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                            return iDequeueOutputBuffer;
                        } catch (Exception e) {
                            AVLogger.Error(TAG, this, "getOutputBuffers failed, exception = " + e);
                            return handleCodecException(e);
                        }
                    } catch (Exception e2) {
                        AVLogger.Error(TAG, this, "getOutputFormat failed, exception =" + e2);
                        return handleCodecException(e2);
                    }
                }
                AVLogger.Debug(TAG, this, "INFO_OUTPUT_BUFFERS_CHANGED");
                try {
                    this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                } catch (Exception e3) {
                    AVLogger.Error(TAG, this, "getOutputBuffers failed, exception = " + e3);
                    return handleCodecException(e3);
                }
            } catch (Exception e4) {
                AVLogger.Error(TAG, this, "dequeueOutputBuffer failed, exception = " + e4);
                return handleCodecException(e4);
            }
        } while (this.mHandleOutputBuffersChanged != 1);
        return -3;
    }

    @CalledByNative
    public int releaseBuffer(int i, boolean z, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Util.SDK_INT >= 21 && z) {
            return renderOutputBufferV21(i, j);
        }
        try {
            this.mMediaCodec.releaseOutputBuffer(i, z);
            return 0;
        } catch (Exception e) {
            AVLogger.Error(TAG, this, "releaseOutputBuffer failed, exception = " + e);
            return handleCodecException(e);
        }
    }

    @CalledByNative
    public void setBlockMode(int i) {
        AVLogger.Debug(TAG, this, "ttmn: EnableBlockModel " + i);
        this.mEnableBlockMode = i;
    }

    @TargetApi(21)
    public int setCallback(int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AVLogger.Debug(TAG, this, "ttmn: set callback func.");
        if (i == 0) {
            return 0;
        }
        try {
            MediaCodec.Callback callback = new MediaCodec.Callback() { // from class: com.ss.ttm.player.AJMediaCodec.1
                @Override // android.media.MediaCodec.Callback
                public void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    AVLogger.Error(AJMediaCodec.TAG, this, "ttmn: " + codecException + " closed = " + AJMediaCodec.this.mCodecIsClosed);
                    synchronized ((AJMediaCodec.this.mMcMode == 2 ? AJMediaCodec.this.mAsyncLock2 : AJMediaCodec.mAsyncLock)) {
                        try {
                            if (AJMediaCodec.this.mCodecIsClosed) {
                                return;
                            }
                            if (AJMediaCodec.this.mMcMode == 2) {
                                AJMediaCodec._onError2(AJMediaCodec.this.mHandler, AJMediaCodec.this.handleCodecException(codecException), AJMediaCodec.this.mExceptionInfo);
                            } else {
                                AJMediaCodec._onError(AJMediaCodec.this.mHandler);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onInputBufferAvailable(@NonNull MediaCodec mediaCodec, int i2) {
                    if (mediaCodec == AJMediaCodec.this.mMediaCodec) {
                        synchronized ((AJMediaCodec.this.mMcMode == 2 ? AJMediaCodec.this.mAsyncLock2 : AJMediaCodec.mAsyncLock)) {
                            try {
                                if (AJMediaCodec.this.mCodecIsClosed) {
                                    return;
                                }
                                if (AJMediaCodec.this.mMcMode == 2) {
                                    AJMediaCodec._onEmptyBuffer2(AJMediaCodec.this.mHandler, i2);
                                } else {
                                    AJMediaCodec._onEmptyBuffer(AJMediaCodec.this.mHandler, i2);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i2, @NonNull MediaCodec.BufferInfo bufferInfo) {
                    if (mediaCodec == AJMediaCodec.this.mMediaCodec) {
                        synchronized ((AJMediaCodec.this.mMcMode == 2 ? AJMediaCodec.this.mAsyncLock2 : AJMediaCodec.mAsyncLock)) {
                            try {
                                if (AJMediaCodec.this.mCodecIsClosed) {
                                    return;
                                }
                                if (AJMediaCodec.this.mMcMode == 2) {
                                    AJMediaCodec._onFilledBuffer2(AJMediaCodec.this.mHandler, i2, bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                                } else {
                                    AJMediaCodec._onFilledBuffer(AJMediaCodec.this.mHandler, i2, bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull android.media.MediaFormat mediaFormat) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    int i2;
                    int i3;
                    AVLogger.Debug(AJMediaCodec.TAG, this, "onOutputFormatChanged = " + mediaFormat);
                    AJMediaCodec.this.mOutputMediaFormat = mediaFormat;
                    if (mediaFormat != null) {
                        try {
                            String string = mediaFormat.getString("mime");
                            if (string.startsWith("video")) {
                                boolean z = mediaFormat.containsKey(AJMediaCodec.KEY_CROP_RIGHT) && mediaFormat.containsKey(AJMediaCodec.KEY_CROP_LEFT) && mediaFormat.containsKey(AJMediaCodec.KEY_CROP_BOTTOM) && mediaFormat.containsKey(AJMediaCodec.KEY_CROP_TOP);
                                AJMediaCodec.this.mAJMediaFormat.width = z ? (mediaFormat.getInteger(AJMediaCodec.KEY_CROP_RIGHT) - mediaFormat.getInteger(AJMediaCodec.KEY_CROP_LEFT)) + 1 : mediaFormat.getInteger("width");
                                AJMediaCodec.this.mAJMediaFormat.height = z ? (mediaFormat.getInteger(AJMediaCodec.KEY_CROP_BOTTOM) - mediaFormat.getInteger(AJMediaCodec.KEY_CROP_TOP)) + 1 : mediaFormat.getInteger("height");
                                int integer = mediaFormat.containsKey("color-format") ? mediaFormat.getInteger("color-format") : 0;
                                if (integer == 21 || integer == 2130706688 || integer == 2141391872) {
                                    AJMediaCodec.this.mAJMediaFormat.colorFormat = 3;
                                } else {
                                    AJMediaCodec.this.mAJMediaFormat.colorFormat = 0;
                                }
                                int integer2 = mediaFormat.containsKey("color-transfer") ? mediaFormat.getInteger("color-transfer") : 0;
                                if (integer2 == 6) {
                                    i3 = 0;
                                    AJMediaCodec.this.mAJMediaFormat.colorTrans = 16;
                                } else if (integer2 != 7) {
                                    i3 = 0;
                                    AJMediaCodec.this.mAJMediaFormat.colorTrans = 0;
                                } else {
                                    i3 = 0;
                                    AJMediaCodec.this.mAJMediaFormat.colorTrans = 18;
                                }
                                AJMediaCodec.this.mAJMediaFormat.sliceHeight = mediaFormat.containsKey("slice-height") ? mediaFormat.getInteger("slice-height") : i3;
                                AJMediaCodec.this.mAJMediaFormat.stride = mediaFormat.containsKey("stride") ? mediaFormat.getInteger("stride") : i3;
                            } else {
                                i3 = 0;
                            }
                            if (string.startsWith("audio")) {
                                AJMediaCodec.this.mAJMediaFormat.sampleRate = mediaFormat.containsKey(MediaFormat.KEY_SAMPLE_RATE) ? mediaFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE) : i3;
                                AJMediaCodec.this.mAJMediaFormat.channelCount = mediaFormat.containsKey(MediaFormat.KEY_CHANNEL_COUNT) ? mediaFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT) : i3;
                            }
                        } catch (Exception e) {
                            AVLogger.Error(AJMediaCodec.TAG, this, e.toString());
                            AJMediaCodec.this.mAJMediaFormat.reset();
                            if (AJMediaCodec.this.mMcMode == 2) {
                                AJMediaCodec._onFormatChanged2(AJMediaCodec.this.mHandler, -1, 0, 0, 0, 0, 0, 0, 0, 0);
                            } else {
                                AJMediaCodec._onFormatChanged(AJMediaCodec.this.mHandler, -1, 0, 0, 0, 0, 0, 0, 0, 0);
                            }
                            i2 = -1;
                        }
                    } else {
                        i3 = 0;
                    }
                    i2 = i3;
                    if (AJMediaCodec.this.mMcMode == 2) {
                        AJMediaCodec._onFormatChanged2(AJMediaCodec.this.mHandler, i2, AJMediaCodec.this.mAJMediaFormat.width, AJMediaCodec.this.mAJMediaFormat.height, AJMediaCodec.this.mAJMediaFormat.sampleRate, AJMediaCodec.this.mAJMediaFormat.channelCount, AJMediaCodec.this.mAJMediaFormat.colorFormat, AJMediaCodec.this.mAJMediaFormat.colorTrans, AJMediaCodec.this.mAJMediaFormat.sliceHeight, AJMediaCodec.this.mAJMediaFormat.stride);
                    } else {
                        AJMediaCodec._onFormatChanged(AJMediaCodec.this.mHandler, i2, AJMediaCodec.this.mAJMediaFormat.width, AJMediaCodec.this.mAJMediaFormat.height, AJMediaCodec.this.mAJMediaFormat.sampleRate, AJMediaCodec.this.mAJMediaFormat.channelCount, AJMediaCodec.this.mAJMediaFormat.colorFormat, AJMediaCodec.this.mAJMediaFormat.colorTrans, AJMediaCodec.this.mAJMediaFormat.sliceHeight, AJMediaCodec.this.mAJMediaFormat.stride);
                    }
                }
            };
            if (Util.SDK_INT < 23) {
                this.mMediaCodec.setCallback(callback);
                this.mAsyncHandler = new Handler(Looper.getMainLooper());
            } else {
                AVLogger.d("ttmn", "create async thread");
                HandlerThread handlerThread = new HandlerThread("mc_async");
                this.mAsyncThread = handlerThread;
                handlerThread.start();
                Handler handler = new Handler(this.mAsyncThread.getLooper());
                this.mAsyncHandler = handler;
                this.mMediaCodec.setCallback(callback, handler);
            }
            AVLogger.Debug(TAG, this, "ttmn: success to set callback = " + callback);
            return 0;
        } catch (Exception e) {
            AVLogger.Error(TAG, this, "ttmn: failed to set callback, exception = " + e);
            return -1;
        }
    }

    @CalledByNative
    public void setCreateCodecTimeoutMs(int i) {
        this.mCreateCodecTimeoutMs = i;
    }

    @CalledByNative
    public void setDowngradeSw(int i) {
        AVLogger.Debug(TAG, this, "ttmn: downgradeSw " + i);
        this.mDowngradeSw = i;
    }

    @CalledByNative
    public void setEnableCacheCodecAsync(int i) {
        this.mEnableCacheCodecAsync = i != 0;
    }

    @CalledByNative
    public void setEnableMediaCodecSyncClose(int i) {
        mEnableMediaCodecSyncClose = i;
    }

    @CalledByNative
    public void setEnableVC1BlockList(int i) {
        mIsByteVC1BlocklistEnable = i;
    }

    @CalledByNative
    public void setHandleOutputBuffersChanged(int i) {
        AVLogger.Debug(TAG, this, "ttmn: handleOutputBuffersChanged " + i);
        this.mHandleOutputBuffersChanged = i;
    }

    @CalledByNative
    public void setHandler(long j) {
        AVLogger.Debug(TAG, this, "ttmn: setHandler " + j);
        this.mHandler = j;
    }

    public void setIntOption(int i, int i2) {
        switch (i) {
            case 1:
                this.mMCOperatingRateMode = i2;
                break;
            case 2:
                this.mMCPriority = i2;
                break;
            case 3:
                this.mEnableMCVppLevel = i2;
                break;
            case 4:
                this.mMCVppLevel = i2;
                break;
            case 5:
                this.mEnableMCVppDebug = i2;
                break;
            case 6:
                this.mEnableHisiFrequence = i2;
                break;
            case 7:
                this.mHisiFrequenceValue = i2;
                break;
            case 8:
                this.mEnableQcomOrder = i2;
                break;
            case 9:
                this.mEnableQcomSliceDelivery = i2;
                break;
            case 10:
                this.mEnableQcomTimestampReorder = i2;
                break;
            case 11:
                this.mEnableQcomCpuAffinityMask = i2;
                break;
            case 12:
                this.mQcomCpuAffinityMaskValue = i2;
                break;
            case 13:
                this.mEnableQcomEarlyNotify = i2;
                break;
            case 14:
                this.mQcomEarlyNotifyValue = i2;
                break;
            case 15:
                this.mEnableLowLatency = i2;
                break;
            case 16:
                this.mEnableHisiLowLatency = i2;
                break;
        }
    }

    @CalledByNative
    public void setMode(int i, int i2) {
        AVLogger.Debug(TAG, this, "ttmn: mode " + i + ", memcpyCrash " + i2);
        this.mMcMode = i;
        this.mFixedMemcpyCrash = i2;
    }

    @CalledByNative
    public int setOutputSurface(Surface surface) {
        AVLogger.Debug(TAG, this, "ttmn: setOutputSurface surface = " + surface);
        if (mDeviceNeedsSetOutputSurfaceWorkaround || !this.mInputBuffersValid) {
            return -1;
        }
        if (surface == null) {
            if (this.mDummySurface == null) {
                createDummySurface(this.mMediaCodecDrmHelper.getMediaCrypto() != null);
            }
            AVLogger.Debug(TAG, this, "use dummy surface = " + this.mDummySurface);
            surface = this.mDummySurface;
        }
        return setOutputSurfaceV23(this.mMediaCodec, surface);
    }

    @CalledByNative
    public void setSingleCodec(int i) {
        AVLogger.Debug(TAG, this, "ttmn: EnableSingleCodec " + i);
        this.mEnableSingleCodec = i;
    }

    @CalledByNative
    public void setUseCodec2(int i) {
        AVLogger.Debug(TAG, this, "ttmn: EnableUseCodec2 " + i);
        this.mEnableUseCodec2 = i;
    }

    @CalledByNative
    @TargetApi(23)
    public void speedEnhance(float f) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.mMediaCodec == null || !this.mInputBuffersValid || Util.SDK_INT < 23 || f <= 30.0f) {
            return;
        }
        AVLogger.Debug(TAG, this, "rate " + f);
        Bundle bundle = new Bundle();
        bundle.putFloat("operating-rate", f);
        try {
            this.mMediaCodec.setParameters(bundle);
        } catch (Exception e) {
            AVLogger.Warn(TAG, this, "setParameters failed ret = " + e);
        }
    }

    @CalledByNative
    public int start() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AVLogger.Debug(TAG, this, "start");
        try {
            this.mMediaCodec.start();
            if (this.mMcMode == 0) {
                this.mInputBuffers = this.mMediaCodec.getInputBuffers();
                if (Util.SDK_INT >= 21) {
                    this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                }
            } else {
                this.mInputBuffers = null;
                this.mOutputBuffers = null;
            }
            this.mInputBuffersValid = true;
            this.mBufferInfo = new MediaCodec.BufferInfo();
            AVLogger.Debug(TAG, this, "start end");
            return 0;
        } catch (Exception e) {
            AVLogger.Error(TAG, this, "start failed, exception = " + e);
            handleCodecException(e);
            return -1;
        }
    }

    @CalledByNative
    public int stop() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.mInputBuffersValid) {
            AVLogger.Debug(TAG, this, "stop");
            try {
                this.mInputBuffersValid = false;
                this.mMediaCodec.stop();
            } catch (Exception e) {
                AVLogger.Error(TAG, this, "stop failed, exception = " + e);
                return -1;
            }
        }
        return 0;
    }

    @CalledByNative
    public int vendorOppoHWEnable() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!Util.BARND.equals(RomUtils.ROM_OPPO)) {
            return 1;
        }
        String property = getProperty(VENDOR_OPPO_PROPERTY, "1");
        AVLogger.Debug(TAG, this, "oppo property = " + property);
        try {
            return Integer.parseInt(property);
        } catch (NumberFormatException unused) {
            AVLogger.Warn(TAG, this, "vendor oppo property abnormal");
            return 1;
        }
    }

    @CalledByNative
    public int write(AJMediaCodecFrame aJMediaCodecFrame) throws IllegalAccessException, MediaCodec.CryptoException, IllegalArgumentException, InvocationTargetException {
        if (aJMediaCodecFrame == null || aJMediaCodecFrame.data == null) {
            AVLogger.Debug(TAG, this, "buffer is nullpoint");
            return -1;
        }
        try {
            int iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(30000L);
            if (iDequeueInputBuffer < 0) {
                return iDequeueInputBuffer == -1 ? 4 : -1;
            }
            this.mInputBuffers[iDequeueInputBuffer].put(aJMediaCodecFrame.data);
            this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, aJMediaCodecFrame.size, aJMediaCodecFrame.pts, 0);
            return 0;
        } catch (Exception e) {
            AVLogger.Error(TAG, this, "write meet exception =" + e);
            return -1;
        }
    }
}
