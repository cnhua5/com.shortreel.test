package com.ss.texturerender;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.hardware.HardwareBuffer;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.Surface;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.base.EGLRuntime;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.EffectTextureManager;
import com.ss.texturerender.effect.PureColorDetector;
import com.ss.texturerender.math.Quaternion;
import com.ss.texturerender.overlay.FrameTimeQueue;
import com.ss.texturerender.producer.IFrameProducer;
import com.ss.texturerender.producer.ImageReaderProducer;
import com.ss.texturerender.touch.TouchHelper;
import com.ss.texturerender.vsync.IVsyncCallback;
import com.ss.texturerender.vsync.IVsyncHelper;
import com.ss.texturerender.vsync.VsyncHelperFactory;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;

@Keep
@TargetApi(17)
/* loaded from: classes3.dex */
public class VideoSurfaceTexture extends SurfaceTexture implements Serializable, TextureRenderer.OnTextureFocusLossListener, IVsyncCallback {

    @Deprecated
    public static final int ERROR_SR_EXE_FAIL = 2;

    @Deprecated
    public static final int ERROR_SR_INIT_FAIL = 1;
    private static final long FORCE_EXIPRE_TIME_MS = 120000;
    public static final String KEY_QUATERNION_W = "quaternion_w";
    public static final String KEY_QUATERNION_X = "quaternion_x";
    public static final String KEY_QUATERNION_Y = "quaternion_y";
    public static final String KEY_QUATERNION_Z = "quaternion_z";
    public static final String KEY_SURFACE = "surface";
    public static final String KEY_TEXTURE = "texture";
    public static final String KEY_TIME = "timeStamp";
    private static final int MAX_DROP_COUNT = 5;
    protected static final int SUPER_RES_CLOSE = 0;
    protected static final int SUPER_RES_OPEN = 1;
    protected static final long TIME_UNSET = -9223372036854775807L;
    public static final int checkGeomeMaxCount = 10;
    private final String TAG;
    protected double mAccumulatedPlayingTime;
    private int mBitDepth;
    private int mCheckGeomeCount;
    protected EffectConfig mConfig;
    private Looper mCreateLooper;
    private int mCurrentEffectProcessDepth;
    private double mCurrentEffectStartTime;
    private int mDataSpace;
    private int mDoMirrorFirst;
    protected int mDropCount;
    private EGLRuntime mEGLRuntime;
    private double mEffectChainAccumulatedTime;
    private float mEffectChainAverageTime;
    private int mEffectChainFrameCount;
    private double mEffectChainStartTime;
    protected EffectTexture mEffectTexture;
    private EGLConfig mEglConfig;
    private EGLContext mEglContext;
    private EGLDisplay mEglDisplay;
    private volatile EGLSurface mEglSurface;
    private int mEnableExtraSurfaceRenderCallback;
    public int mEnableGlBlitToScreen;
    private int mEnableNativeWindow;
    private int mEnableResetCropParamsInRender;
    private int mEnableUseEglDummySurface;
    private final TextureRenderEventLogger mEventLogger;
    private ConcurrentHashMap<Surface, Bundle> mExtraRenderCropParamsBundleMap;
    private HashMap<Surface, EGLSurface> mExtraSurfaceMap;
    protected float mFPS;
    private boolean mFirstFrameRendered;
    private int mForbidReuseVideoSurfaceTexture;
    private VideoSurface.SaveFrameCallback mFrameCallback;
    private Bundle mFrameCallbackBundle;
    private int mFrameCallbackInRenderThread;
    private int mFrameCount;
    private int mFrameCountReceived;
    private List<FrameMetaData> mFrameMetaData;
    private IFrameProducer mFrameProducer;
    public boolean mFrameReady;
    private int mFreezeDirector;
    private int mHDRType;
    private HardwareBuffer mHardwareBuffer;
    private final Object mHardwareBufferObject;
    private EffectTexture mHardwareBufferTexture;
    Quaternion mHeadPose;
    public int mHeadposeCallbackIntegral;
    protected long mIdleTimeStamp;
    private boolean mIgnoreSRResCheck;
    private boolean mIsMakeCurrent;
    public volatile int mIsMirrorHorizontal;
    public volatile int mIsMirrorVertical;
    private boolean mIsPaused;
    private boolean mIsPreRender;
    protected volatile boolean mIsRelease;
    private volatile int mLastComeFrameType;
    protected double mLastFrameTime;
    public volatile int mLayoutMode;
    public volatile float mLayoutRatio;
    private ReentrantLock mLock;
    private Bundle mMainRenderCropParamsBundle;
    private NativeWindow mNativeWindow;
    public boolean mNeedCheckGeome;
    private int mNotKeepLastParams;
    private long mObjectId;
    protected volatile VideoSurface mOffScreenSurface;
    private MyOnFrameAvailableListener mOnFrameAvailableListener;
    private int mOpenVQScore;
    private CopyOnWriteArrayList<Bundle> mParamList;
    private HashMap<Integer, Double> mPerEffectAccumulatedTime;
    private HashMap<Integer, Float> mPerEffectAverageTime;
    private HashMap<Integer, Integer> mPerEffectFrameCount;
    private PureColorDetector.Params mPureColorDetectorParams;
    private int mRGBBitsFromEGLConfig;
    private int[] mRect;
    public volatile boolean mReleaseOffScreenSurfaceFinish;
    private Handler mRenderHandler;
    private Bundle mRenderMsgBundle;
    private Surface mRenderSurface;
    public volatile int mRenderWhenSizeChange;
    private Bundle mRoiSRParamsBundle;
    public volatile int mRotationType;
    private float mSRProcessAverageCostTime;
    private Bundle mSRProcessParamter;
    private int mSRProcessScaleType;
    private volatile float mSRProcessSuccessRate;
    private Bundle mSaveFrameBundle;
    private int mSaveFrameCount;
    private int mSerial;
    private float mSharpenCostTime;
    private float mSharpenSuccessRate;
    private int mSkipFiliterCallGlClear;
    private int mSkipFilterCallGlFinish;
    private long mStartPlayTimeNanos;
    private int mState;
    private List<Integer> mStaticMetadata;
    private volatile int mSuperOpen;
    private Message mSyncMsg;
    private int mSyncSetVsync;
    private int mSyncUpdateSurface;
    private int mTexHeight;
    protected int mTexType;
    private int mTexWidth;
    private ITexture mTextureId;
    private LinkedList<EffectTexture> mTextureQueue;
    protected TextureRenderer mTextureRenderer;
    private long mTid;
    private TouchHelper mTouchHelper;
    private HashMap<Integer, Integer> mTrackingErrorCode;
    private HashMap<Integer, String> mTrackingErrorMsg;
    private Surface mUpdateSurface;
    private long mUpdateSurfaceTime;
    private HashMap<Integer, Integer> mUsingEffect;
    private Bundle mVQScoreBundle;
    private float mVQScoreProcessAverageCostTime;
    private float mVQScoreProcessSuccessRate;
    private int mViewportHeight;
    private int mViewportWidth;
    protected IVsyncHelper mVsyncHelper;
    private static int[] resWdithTab = {480, 540, 544, 576, 576, 576};
    private static int[] resHeightTab = {TTVideoEngineInterface.PLAYER_OPTION_HW_DYNAMIC_FRAME_DROPPING_CHECK_COUNT, 960, 960, 1024, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_SEI_ONCE, 1016};

    public static class FrameMetaData {
        private Map<Integer, String> mFrameMetaData;
        private long mMasterClockDiff;
        private long mPts;
        private long mReleaseNanoTime;

        public FrameMetaData(long j, long j2, long j3, Map<Integer, String> map) {
            this.mPts = j;
            this.mReleaseNanoTime = j2;
            this.mMasterClockDiff = j3;
            this.mFrameMetaData = map;
        }

        public long getReleaseNanoTime() {
            return this.mReleaseNanoTime;
        }

        public String getStringifiedTileInfo() {
            Map<Integer, String> map = this.mFrameMetaData;
            if (map == null) {
                return null;
            }
            return map.get(74);
        }
    }

    public static class MyOnFrameAvailableListener implements SurfaceTexture.OnFrameAvailableListener, IFrameAvailableListener {
        private final String TAG;
        private boolean mIsEnable;
        private final WeakReference<VideoSurfaceTexture> mRef;

        public MyOnFrameAvailableListener(VideoSurfaceTexture videoSurfaceTexture) {
            this.mIsEnable = true;
            this.TAG = videoSurfaceTexture.TAG;
            this.mRef = new WeakReference<>(videoSurfaceTexture);
            this.mIsEnable = true;
        }

        public void disable() {
            this.mIsEnable = false;
        }

        public void onAvailable(int i) {
            VideoSurfaceTexture videoSurfaceTexture = this.mRef.get();
            if (videoSurfaceTexture == null) {
                return;
            }
            videoSurfaceTexture.onFrameAvailable(this.mIsEnable, i);
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            onAvailable(1);
        }

        @Override // com.ss.texturerender.IFrameAvailableListener
        public void onFrameAvailable() {
            onAvailable(2);
        }
    }

    public interface TextureDrawCallback {
        void onTextureUpdate(int i, float f, float f2, float f3, float f4);

        void onTextureUpdate(int i, long j);

        void onTextureUpdate(int i, Surface surface, long j);
    }

    public interface TextureErrorCallback {
        void onTextureRenderError(int i, int i2, String str);
    }

    public VideoSurfaceTexture(ITexture iTexture, Handler handler, TextureRenderer textureRenderer) {
        super(iTexture.lock());
        this.mIsRelease = false;
        this.mIsPaused = false;
        this.mIsMakeCurrent = false;
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        this.mViewportWidth = 0;
        this.mViewportHeight = 0;
        this.mRenderSurface = null;
        this.mUpdateSurface = null;
        this.mOffScreenSurface = null;
        this.mReleaseOffScreenSurfaceFinish = false;
        this.mSerial = 0;
        this.mIsPreRender = false;
        this.mIgnoreSRResCheck = false;
        this.mStartPlayTimeNanos = -1L;
        this.mDropCount = 0;
        this.mSyncMsg = new Message();
        this.mTexType = -1;
        this.mSyncUpdateSurface = 0;
        this.mConfig = new EffectConfig(-1);
        this.mTextureQueue = new LinkedList<>();
        this.mUsingEffect = new HashMap<>();
        this.mSaveFrameCount = 0;
        this.mSaveFrameBundle = new Bundle();
        this.mState = 3;
        this.mFrameMetaData = new ArrayList();
        this.mFrameReady = false;
        this.mFrameCount = 0;
        this.mAccumulatedPlayingTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mLastFrameTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mFPS = 0.0f;
        this.mCurrentEffectStartTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mCurrentEffectProcessDepth = 0;
        this.mPerEffectFrameCount = new HashMap<>();
        this.mPerEffectAccumulatedTime = new HashMap<>();
        this.mPerEffectAverageTime = new HashMap<>();
        this.mEffectChainStartTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mEffectChainAccumulatedTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mEffectChainFrameCount = 0;
        this.mEffectChainAverageTime = 0.0f;
        this.mTrackingErrorCode = new HashMap<>();
        this.mTrackingErrorMsg = new HashMap<>();
        this.mSRProcessSuccessRate = Float.MIN_VALUE;
        this.mSRProcessAverageCostTime = Float.MIN_VALUE;
        this.mSharpenCostTime = Float.MIN_VALUE;
        this.mSharpenSuccessRate = Float.MIN_VALUE;
        this.mStaticMetadata = null;
        this.mFreezeDirector = 0;
        this.mEnableExtraSurfaceRenderCallback = 0;
        this.mFrameCallback = null;
        this.mFrameCallbackBundle = null;
        this.mEnableUseEglDummySurface = 0;
        this.mNotKeepLastParams = 0;
        this.mDoMirrorFirst = 0;
        this.mNativeWindow = null;
        this.mEnableNativeWindow = 0;
        this.mSRProcessScaleType = -1;
        this.mLayoutMode = 1;
        this.mLayoutRatio = 0.5f;
        this.mRotationType = 0;
        this.mIsMirrorHorizontal = 0;
        this.mIsMirrorVertical = 0;
        this.mRenderWhenSizeChange = 0;
        this.mExtraRenderCropParamsBundleMap = null;
        this.mMainRenderCropParamsBundle = null;
        this.mSyncSetVsync = 0;
        this.mForbidReuseVideoSurfaceTexture = 0;
        this.mHDRType = 0;
        this.mBitDepth = 8;
        this.mRoiSRParamsBundle = null;
        this.mHeadposeCallbackIntegral = 1;
        this.mFrameCallbackInRenderThread = 0;
        this.mVQScoreProcessSuccessRate = -1.0f;
        this.mVQScoreProcessAverageCostTime = -1.0f;
        this.mOpenVQScore = 0;
        this.mVQScoreBundle = null;
        this.mEffectTexture = null;
        this.mFrameProducer = null;
        this.mHardwareBufferObject = new Object();
        this.mHardwareBuffer = null;
        this.mHardwareBufferTexture = null;
        this.mRect = null;
        this.mLastComeFrameType = 0;
        this.mDataSpace = -1;
        this.mSRProcessParamter = null;
        this.mEnableResetCropParamsInRender = 0;
        this.mCheckGeomeCount = 0;
        this.mNeedCheckGeome = false;
        this.mEnableGlBlitToScreen = 0;
        this.mFrameCountReceived = 0;
        this.mFirstFrameRendered = false;
        this.mSkipFilterCallGlFinish = 0;
        this.mSkipFiliterCallGlClear = 0;
        String logTag = TextureRenderLog.getLogTag(this);
        this.TAG = logTag;
        this.mEventLogger = new TextureRenderEventLogger(logTag);
        iTexture.addRef();
        this.mTextureId = iTexture;
        iTexture.unlock();
        internalConstruct(handler);
        this.mExtraSurfaceMap = new HashMap<>();
        this.mTextureRenderer = textureRenderer;
    }

    private void _trySetupHDR2SDRFilter(int i) {
        EGLRuntime eGLRuntime;
        boolean z = i == 2 || (i == 1 && (eGLRuntime = this.mEGLRuntime) != null && eGLRuntime.isSupportBt2020PQ() <= 0);
        Bundle bundle = new Bundle();
        bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 4);
        if (z) {
            bundle.putInt("action", 21);
            bundle.putInt(TextureRenderKeys.KEY_IS_HDR_TYPE, i);
            bundle.putInt(TextureRenderKeys.KEY_IS_USE_EFFECT, 1);
        } else {
            bundle.putInt("action", 19);
            bundle.putInt(TextureRenderKeys.KEY_IS_INT_VALUE, 0);
        }
        TextureRenderLog.d(this.mTexType, this.TAG, "tryHDR2SDR,need:" + z + ",type:" + i);
        setEffect(bundle);
    }

    private void _tryUpdateEGLSurface(int i) {
        Handler handler = this.mRenderHandler;
        if (handler == null || this.mRenderMsgBundle == null) {
            return;
        }
        try {
            Message messageObtainMessage = handler.obtainMessage(4);
            this.mRenderMsgBundle.putSerializable(KEY_TEXTURE, this);
            messageObtainMessage.setData(this.mRenderMsgBundle);
            messageObtainMessage.arg1 = i;
            this.mRenderHandler.sendMessage(messageObtainMessage);
        } catch (Exception unused) {
        }
    }

    private boolean checkRecreateEGLSurface(int i) {
        int i2;
        if (i == 7 && this.mEglSurface != EGL14.EGL_NO_SURFACE) {
            int[] iArr = new int[1];
            boolean zEglQuerySurface = EGL14.eglQuerySurface(this.mEglDisplay, this.mEglSurface, 12445, iArr, 0);
            TextureRenderLog.d(this.mTexType, this.TAG, "colorspace:" + iArr[0] + ",mHDRType:" + this.mHDRType + ",ret:" + zEglQuerySurface);
            if (zEglQuerySurface && (((i2 = iArr[0]) == 13120 && this.mHDRType != 1) || (i2 != 13120 && this.mHDRType == 1))) {
                if (i2 == 13120) {
                    return true;
                }
                EGLRuntime eGLRuntime = this.mEGLRuntime;
                return eGLRuntime != null && eGLRuntime.isSupportBt2020PQ() > 0;
            }
        }
        return false;
    }

    private String getBundleString(Bundle bundle, String str) {
        try {
            return bundle.toString();
        } catch (Exception e) {
            TextureRenderLog.e(this.mTexType, this.TAG, str + e.toString());
            return "bundle modified";
        }
    }

    private void internalConstruct(Handler handler) {
        this.mObjectId = new Random().nextLong();
        this.mRenderHandler = handler;
        this.mLock = new ReentrantLock();
        this.mCreateLooper = Looper.myLooper();
        this.mRenderMsgBundle = new Bundle();
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        this.mSuperOpen = 0;
        MyOnFrameAvailableListener myOnFrameAvailableListener = new MyOnFrameAvailableListener(this);
        this.mOnFrameAvailableListener = myOnFrameAvailableListener;
        if (this.mFrameCallbackInRenderThread == 1) {
            setOnFrameAvailableListener(myOnFrameAvailableListener, this.mRenderHandler);
        } else {
            setOnFrameAvailableListener(myOnFrameAvailableListener);
        }
        IFrameProducer iFrameProducer = this.mFrameProducer;
        if (iFrameProducer != null) {
            iFrameProducer.setOnFrameAvailableListener(this.mOnFrameAvailableListener, this.mRenderHandler);
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "gen a texture :" + this.mObjectId + ", thread id " + Thread.currentThread().getId() + ", looper = " + looperToString(this.mCreateLooper));
    }

    private String looperToString(Looper looper) {
        if (looper == null) {
            return null;
        }
        Thread thread = looper.getThread();
        if (thread == null) {
            return "Looper {" + Integer.toHexString(System.identityHashCode(looper)) + "}";
        }
        return "Looper (" + thread.getName() + ", tid " + thread.getId() + ") {" + Integer.toHexString(System.identityHashCode(looper)) + "}";
    }

    private void removeParamBundle(int i, int i2) {
        Iterator<Bundle> it = this.mParamList.iterator();
        while (it.hasNext()) {
            Bundle next = it.next();
            if (next.getInt("action") == i && next.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE) == i2) {
                this.mParamList.remove(next);
                return;
            }
        }
    }

    public void bindEGLEnv(EGLRuntime eGLRuntime) {
        if (eGLRuntime == null) {
            throw new RuntimeException(this.TAG + " no egl env for texture bind");
        }
        this.mEGLRuntime = eGLRuntime;
        this.mEglContext = eGLRuntime.eglContext;
        EGLDisplay eGLDisplay = eGLRuntime.eglDisplay;
        this.mEglDisplay = eGLDisplay;
        EGLConfig eGLConfig = eGLRuntime.eglConfig;
        this.mEglConfig = eGLConfig;
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        int[] iArr3 = new int[1];
        EGL14.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12324, iArr, 0);
        EGL14.eglGetConfigAttrib(this.mEglDisplay, this.mEglConfig, 12323, iArr2, 0);
        EGL14.eglGetConfigAttrib(this.mEglDisplay, this.mEglConfig, 12322, iArr3, 0);
        this.mRGBBitsFromEGLConfig = iArr[0] + iArr2[0] + iArr3[0];
        TextureRenderLog.d(this.mTexType, this.TAG, "bindEGLEnv rgbbits = " + this.mRGBBitsFromEGLConfig + " runtime = " + eGLRuntime);
    }

    public boolean canReuse(Looper looper) {
        int i;
        String str;
        StringBuilder sb;
        boolean z = false;
        try {
            if (looper == this.mCreateLooper) {
                if (this.mForbidReuseVideoSurfaceTexture <= 0) {
                    z = true;
                }
            }
            i = this.mTexType;
            str = this.TAG;
            sb = new StringBuilder();
        } catch (Exception unused) {
            i = this.mTexType;
            str = this.TAG;
            sb = new StringBuilder();
        } catch (Throwable unused2) {
            i = this.mTexType;
            str = this.TAG;
            sb = new StringBuilder();
        }
        sb.append("canReuse ret = ");
        sb.append(z);
        sb.append(" looper =");
        sb.append(looperToString(looper));
        sb.append(", mlooper = ");
        sb.append(looperToString(this.mCreateLooper));
        sb.append(", mForbidReuseVideoSurfaceTexture = ");
        sb.append(this.mForbidReuseVideoSurfaceTexture);
        TextureRenderLog.i(i, str, sb.toString());
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void checkGeometry() {
        /*
            Method dump skipped, instructions count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoSurfaceTexture.checkGeometry():void");
    }

    public boolean couldForceRelease() {
        return SystemClock.elapsedRealtime() - this.mIdleTimeStamp > 120000;
    }

    public boolean createEGLWindowSurface(boolean z) {
        int i;
        int i2;
        EGLRuntime eGLRuntime = this.mEGLRuntime;
        if (eGLRuntime == null) {
            return false;
        }
        EGLSurface eGLSurface = eGLRuntime.eglDummySurface;
        if (this.mEglSurface != EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.i(this.mTexType, this.TAG, "destory previous surface = " + this.mEglSurface);
            if (z) {
                TextureRenderLog.i(this.mTexType, this.TAG, "make current to dummy surface");
                EGL14.eglMakeCurrent(this.mEglDisplay, eGLSurface, eGLSurface, this.mEglContext);
                this.mEGLRuntime.setDrawingObjectId(0L);
            }
            EGL14.eglDestroySurface(this.mEglDisplay, this.mEglSurface);
            this.mEglSurface = EGL14.EGL_NO_SURFACE;
            this.mIsMakeCurrent = false;
            NativeWindow nativeWindow = this.mNativeWindow;
            if (nativeWindow != null) {
                nativeWindow.releaseWindow();
                this.mNativeWindow = null;
            }
            TextureRenderLog.i(this.mTexType, this.TAG, "destory previous surface done = " + this.mEglSurface);
        }
        if (this.mEnableUseEglDummySurface == 1 && z && eGLSurface != EGL14.EGL_NO_SURFACE && this.mRenderSurface == null) {
            this.mEglSurface = eGLSurface;
        } else {
            this.mEglSurface = createEGLWindowSurface(this.mRenderSurface);
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "createEGLWindowSurface eglSurface = " + this.mEglSurface);
        if (this.mEglSurface == EGL14.EGL_NO_SURFACE) {
            return false;
        }
        try {
            makeCurrent();
            if (this.mEnableNativeWindow > 0 && this.mRenderSurface != null) {
                NativeWindow nativeWindow2 = this.mNativeWindow;
                if (nativeWindow2 != null) {
                    nativeWindow2.releaseWindow();
                }
                this.mNativeWindow = new NativeWindow(this.mTexType, this.mRenderSurface);
                int viewportWidth = getViewportWidth();
                int viewportHeight = getViewportHeight();
                VideoSurface videoSurface = this.mOffScreenSurface;
                if (videoSurface != null) {
                    i2 = videoSurface.mSurfaceWidth;
                    i = videoSurface.mSurfaceHeight;
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (this.mFrameCountReceived <= 0 && i2 > 0 && i > 0) {
                    viewportHeight = i;
                    viewportWidth = i2;
                }
                if (viewportWidth > 0 && viewportHeight > 0) {
                    this.mNativeWindow.setBuffersGeometry(viewportWidth, viewportHeight, 1);
                    this.mEventLogger.setSurfaceHWC(1);
                    this.mEventLogger.setSurfaceSize(viewportWidth, viewportHeight);
                }
            }
            this.mUpdateSurfaceTime = System.nanoTime();
            return true;
        } catch (Exception unused) {
            TextureRenderLog.e(this.mTexType, this.TAG, "makeCurrent exception failed");
            return false;
        }
    }

    public void currentEffectProcessBegin(int i) {
        if (this.mCurrentEffectProcessDepth == 0) {
            this.mCurrentEffectStartTime = SystemClock.elapsedRealtime();
        }
        this.mCurrentEffectProcessDepth++;
    }

    public void currentEffectProcessEnd(int i) {
        int i2 = this.mCurrentEffectProcessDepth - 1;
        this.mCurrentEffectProcessDepth = i2;
        if (i2 != 0 || this.mCurrentEffectStartTime == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return;
        }
        double dElapsedRealtime = SystemClock.elapsedRealtime() - this.mCurrentEffectStartTime;
        HashMap<Integer, Double> map = this.mPerEffectAccumulatedTime;
        if (map == null || this.mPerEffectFrameCount == null || this.mPerEffectAverageTime == null) {
            return;
        }
        if (!map.containsKey(Integer.valueOf(i))) {
            this.mPerEffectAccumulatedTime.put(Integer.valueOf(i), Double.valueOf(dElapsedRealtime));
            this.mPerEffectFrameCount.put(Integer.valueOf(i), 1);
            this.mPerEffectAverageTime.put(Integer.valueOf(i), Float.valueOf((float) dElapsedRealtime));
            return;
        }
        Double d = this.mPerEffectAccumulatedTime.get(Integer.valueOf(i));
        Integer num = this.mPerEffectFrameCount.get(Integer.valueOf(i));
        if (d == null || num == null) {
            return;
        }
        double dDoubleValue = d.doubleValue() + dElapsedRealtime;
        int iIntValue = num.intValue() + 1;
        this.mPerEffectAccumulatedTime.put(Integer.valueOf(i), Double.valueOf(dDoubleValue));
        this.mPerEffectFrameCount.put(Integer.valueOf(i), Integer.valueOf(iIntValue));
        if (iIntValue > 0) {
            this.mPerEffectAverageTime.put(Integer.valueOf(i), Float.valueOf((float) (dDoubleValue / iIntValue)));
        }
    }

    public void effectChainBegin() {
        this.mEffectChainStartTime = SystemClock.elapsedRealtime();
        this.mCurrentEffectProcessDepth = 0;
    }

    public void effectChainEnd() {
        double dElapsedRealtime = SystemClock.elapsedRealtime() - this.mEffectChainStartTime;
        if (this.mCurrentEffectStartTime == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return;
        }
        double d = this.mEffectChainAccumulatedTime + dElapsedRealtime;
        this.mEffectChainAccumulatedTime = d;
        int i = this.mEffectChainFrameCount + 1;
        this.mEffectChainFrameCount = i;
        if (i > 0) {
            this.mEffectChainAverageTime = (float) (d / i);
        }
    }

    public boolean eglSwapBuffer(EGLSurface eGLSurface, boolean z) {
        int viewportHeight = getViewportHeight();
        int viewportWidth = getViewportWidth();
        if (EGL14.eglSwapBuffers(this.mEglDisplay, eGLSurface)) {
            if (this.mRenderWhenSizeChange > 0 && this.mLayoutMode != 1 && (viewportWidth != getViewportWidth() || viewportHeight != getViewportHeight())) {
                TextureRenderLog.e(this.mTexType, this.TAG, "re render size change after eglSwapBuffer");
                sendRenderMsg(1, false);
            }
            return true;
        }
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12301 && z) {
            createEGLWindowSurface(true);
        }
        notifyError(iEglGetError, 0, "");
        TextureRenderLog.e(this.mTexType, this.TAG, "swap buffer failed:" + GLUtils.getEGLErrorString(iEglGetError));
        return false;
    }

    @Override // android.graphics.SurfaceTexture
    public void finalize() throws Throwable {
        TextureRenderLog.i(this.mTexType, this.TAG, "finalize");
        releaseInternal();
        super.finalize();
    }

    public void frameMetaCallback(long j, long j2, Map<Integer, String> map) {
        long j3;
        long j4;
        Map<Integer, String> map2;
        Message message;
        int i;
        TextureRenderLog.i(this.mTexType, this.TAG, "frameMetaCallback this:" + this + " pts:" + j + " mRenderHandler:" + this.mRenderHandler);
        if (this.mRenderHandler == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (getIntOption(19, 18) == 1) {
            TextureRenderLog.i(this.mTexType, this.TAG, "frameMetaCallback tile info: " + map.get(74));
            j3 = j;
            j4 = j2;
            map2 = map;
            this.mFrameMetaData.add(new FrameMetaData(j3, j4, jElapsedRealtime, map2));
        } else {
            j3 = j;
            j4 = j2;
            map2 = map;
        }
        if ((this.mTexType & 4) == 0) {
            return;
        }
        if (this.mOffScreenSurface == null) {
            TextureRenderLog.i(this.mTexType, this.TAG, "mOffScreenSurface null,return this:" + this);
            return;
        }
        try {
            Message messageObtainMessage = this.mRenderHandler.obtainMessage(32);
            Bundle bundle = new Bundle();
            bundle.putSerializable(TextureRenderKeys.OVERLAY_UPDATE_FRAME_TIME, new FrameTimeQueue.FrameTime(j3, j4));
            bundle.putString(TextureRenderKeys.OVERLAY_MASTER_CLOCK, map2 != null ? map2.get(46) : null);
            bundle.putString(TextureRenderKeys.FOV_TILE_INFO, map2 != null ? map2.get(74) : null);
            bundle.putLong(TextureRenderKeys.OVERLAY_MASTER_CLOCK_DIFF, jElapsedRealtime);
            bundle.putSerializable(KEY_TEXTURE, this);
            messageObtainMessage.setData(bundle);
            Message message2 = this.mSyncMsg;
            messageObtainMessage.obj = message2;
            synchronized (message2) {
                messageObtainMessage.sendToTarget();
                try {
                    this.mSyncMsg.wait();
                    message = this.mSyncMsg;
                    i = message.arg1;
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (i != Integer.MIN_VALUE && i != j3) {
                    message.wait();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public Map<String, Object> getAllEvents() {
        return this.mEventLogger.getAllEvents(this.mTexType);
    }

    public Bundle getBundleOption(int i) {
        if (i != 170) {
            return null;
        }
        return this.mSRProcessParamter;
    }

    public int getConsumerHeight(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEglDisplay, eGLSurface, 12374, iArr, 0);
        return iArr[0];
    }

    public int getConsumerWidth(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEglDisplay, eGLSurface, 12375, iArr, 0);
        return iArr[0];
    }

    public Bundle getCropParamsBundle(boolean z, Surface surface) {
        if (!z) {
            return this.mMainRenderCropParamsBundle;
        }
        ConcurrentHashMap<Surface, Bundle> concurrentHashMap = this.mExtraRenderCropParamsBundleMap;
        if (concurrentHashMap == null || surface == null) {
            return null;
        }
        return concurrentHashMap.get(surface);
    }

    public EffectConfig getEffectConfig() {
        return this.mConfig;
    }

    public EffectTexture getEffectTexture() {
        if (this.mIsRelease) {
            return null;
        }
        if (this.mLastComeFrameType == 1) {
            EffectTexture effectTexture = this.mEffectTexture;
            if (effectTexture == null || this.mTexHeight != effectTexture.getHeight() || this.mTexWidth != this.mEffectTexture.getWidth()) {
                this.mEffectTexture = new EffectTexture((EffectTextureManager) null, this.mTextureId.lock(), this.mTexWidth, this.mTexHeight, 36197, (Bundle) null);
                this.mTextureId.unlock();
            }
            return this.mEffectTexture;
        }
        if (this.mLastComeFrameType == 2) {
            IFrameProducer iFrameProducer = this.mFrameProducer;
            if (iFrameProducer != null) {
                return iFrameProducer.getEffectTexture();
            }
        } else if (this.mLastComeFrameType == 3) {
            HardwareBuffer hardwareBuffer = this.mHardwareBuffer;
            if (hardwareBuffer != null && Build.VERSION.SDK_INT >= 29) {
                try {
                    return new EffectTexture((EffectTextureManager) null, hardwareBuffer, hardwareBuffer.getWidth(), this.mHardwareBuffer.getHeight(), this.mHardwareBuffer.getFormat(), 3);
                } catch (IllegalStateException e) {
                    TextureRenderLog.e(this.mTexType, this.TAG, "getEffectTexture exp = " + e);
                }
            }
        } else if (this.mLastComeFrameType == 4) {
            return this.mHardwareBufferTexture;
        }
        return null;
    }

    public int getEnableUseEglDummySurface() {
        return this.mEnableUseEglDummySurface;
    }

    public TextureRenderEventLogger getEventLogger() {
        return this.mEventLogger;
    }

    public HashMap<Surface, EGLSurface> getExtraRealSurfaces() {
        return this.mExtraSurfaceMap;
    }

    public VideoSurfaceTexture getExtraVideoSurfaceTexture() {
        TextureRenderer textureRenderer = this.mTextureRenderer;
        if (textureRenderer != null) {
            return textureRenderer.getExtraVideoSurfaceTexture();
        }
        return null;
    }

    public float getFloatOption(int i) {
        return getFloatOption(i, -1);
    }

    public Bundle getFrameCallbackBundle() {
        return this.mFrameCallbackBundle;
    }

    public LinkedList<FrameMetaData> getFrameMetaData(long j, long j2) {
        LinkedList<FrameMetaData> linkedList = new LinkedList<>();
        if (this.mFrameMetaData == null) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.mFrameMetaData.size(); i2++) {
            if (Math.abs(this.mFrameMetaData.get(i2).getReleaseNanoTime() - j) <= j2) {
                linkedList.addLast(this.mFrameMetaData.get(i2));
            }
        }
        if (this.mFrameMetaData.size() > 10) {
            while (i < this.mFrameMetaData.size()) {
                if (Math.abs(this.mFrameMetaData.get(i).getReleaseNanoTime() - j) > j2) {
                    TextureRenderLog.i(this.mTexType, this.TAG, "FrameMetaData size large than 10, remove: " + i);
                    this.mFrameMetaData.remove(i);
                } else {
                    i++;
                }
            }
        }
        if (linkedList.isEmpty()) {
            TextureRenderLog.i(this.mTexType, this.TAG, "getFrameMetaData failed for cached metadate out of sync releaseNanoTime " + j);
        }
        return linkedList;
    }

    public IFrameProducer getFrameProducer() {
        if (this.mFrameProducer == null && Build.VERSION.SDK_INT >= 28) {
            ImageReaderProducer imageReaderProducer = new ImageReaderProducer(this.mTexType);
            this.mFrameProducer = imageReaderProducer;
            imageReaderProducer.setOnFrameAvailableListener(this.mOnFrameAvailableListener, this.mRenderHandler);
        }
        return this.mFrameProducer;
    }

    public int getIntOption(int i) {
        return i != 121 ? i != 130 ? i != 137 ? i != 141 ? i != 144 ? i != 152 ? i != 171 ? i != 176 ? i != 146 ? i != 147 ? i != 178 ? i != 179 ? getIntOption(i, -1) : this.mSkipFiliterCallGlClear : this.mSkipFilterCallGlFinish : this.mSRProcessScaleType : this.mDoMirrorFirst : this.mEnableGlBlitToScreen : this.mEnableResetCropParamsInRender : this.mOpenVQScore : this.mNotKeepLastParams : this.mEnableExtraSurfaceRenderCallback : this.mFreezeDirector : this.mBitDepth : this.mFrameCount;
    }

    public int getLastComeFrameType() {
        return this.mLastComeFrameType;
    }

    public long getLongOption(int i, int i2) {
        if (i != 162) {
            return -1L;
        }
        return getTimestamp();
    }

    public synchronized VideoSurface getOffScreenSurface() {
        try {
            if (this.mIsRelease) {
                return null;
            }
            if (this.mOffScreenSurface == null) {
                this.mOffScreenSurface = new VideoSurface(this);
            }
            this.mIdleTimeStamp = -9223372036854775807L;
            return this.mOffScreenSurface;
        } catch (Throwable th) {
            throw th;
        }
    }

    public long getOjbectId() {
        return this.mObjectId;
    }

    public Bundle getOption(int i) {
        if (i == 130) {
            return this.mRoiSRParamsBundle;
        }
        if (i != 153) {
            return null;
        }
        return this.mVQScoreBundle;
    }

    public CopyOnWriteArrayList<Bundle> getParamList() {
        return this.mParamList;
    }

    public PureColorDetector.Params getPureColorDetectorParams() {
        return this.mPureColorDetectorParams;
    }

    public int[] getRect() {
        if (this.mLastComeFrameType == 3) {
            return this.mRect;
        }
        return null;
    }

    public Handler getRenderHandler() {
        return this.mRenderHandler;
    }

    public Surface getRenderSurface() {
        return this.mRenderSurface;
    }

    @TargetApi(29)
    public Bundle getSaveFrameBundle() {
        Bundle bundleDeepCopy;
        synchronized (this.mSaveFrameBundle) {
            try {
                if (this.mSaveFrameBundle.isEmpty()) {
                    bundleDeepCopy = null;
                } else {
                    bundleDeepCopy = this.mSaveFrameBundle.deepCopy();
                    this.mSaveFrameBundle = new Bundle();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundleDeepCopy;
    }

    public int getSerial() {
        return this.mSerial;
    }

    public int getState() {
        return this.mState;
    }

    public String getStringOption(int i) {
        return getStringOption(i, -1);
    }

    public long getSurfaceUpdateTime() {
        return this.mUpdateSurfaceTime;
    }

    public int getTexHeight() {
        return this.mTexHeight;
    }

    public ITexture getTexId() {
        return this.mTextureId;
    }

    public int getTexWidth() {
        return this.mTexWidth;
    }

    public TextureRenderer getTextureRender() {
        return this.mTextureRenderer;
    }

    @Override // android.graphics.SurfaceTexture
    public long getTimestamp() {
        if (this.mLastComeFrameType == 3) {
            return System.nanoTime();
        }
        if (this.mLastComeFrameType == 4) {
            return System.nanoTime();
        }
        IFrameProducer iFrameProducer = this.mFrameProducer;
        return (iFrameProducer == null || this.mLastComeFrameType != 2) ? super.getTimestamp() : iFrameProducer.getTimestamp();
    }

    @Override // android.graphics.SurfaceTexture
    public void getTransformMatrix(float[] fArr) {
        if (this.mLastComeFrameType == 3) {
            Matrix.setIdentityM(fArr, 0);
            fArr[5] = -1.0f;
            fArr[13] = 1.0f;
        } else if (this.mLastComeFrameType == 4) {
            Matrix.setIdentityM(fArr, 0);
            fArr[5] = -1.0f;
            fArr[13] = 1.0f;
        } else {
            IFrameProducer iFrameProducer = this.mFrameProducer;
            if (iFrameProducer == null || this.mLastComeFrameType != 2) {
                super.getTransformMatrix(fArr);
            } else {
                iFrameProducer.getTransformMatrix(fArr);
            }
        }
    }

    public Surface getUpdateSurface() {
        return this.mUpdateSurface;
    }

    public int getUseSr() {
        return this.mSuperOpen;
    }

    public int getViewportHeight() {
        int consumerHeight = getConsumerHeight(this.mEglSurface);
        if (this.mViewportHeight != consumerHeight) {
            this.mViewportHeight = consumerHeight;
        }
        return this.mViewportHeight;
    }

    public int getViewportWidth() {
        int consumerWidth = getConsumerWidth(this.mEglSurface);
        if (this.mViewportWidth != consumerWidth) {
            this.mViewportWidth = consumerWidth;
        }
        return this.mViewportWidth;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ss.texturerender.math.ColorConversion getYUV2RGBMatrix(com.ss.texturerender.effect.EffectTexture r12) {
        /*
            r11 = this;
            boolean r0 = r11.isRelease()
            r1 = 0
            if (r0 != 0) goto L6b
            if (r12 == 0) goto L6b
            int r0 = r12.getTexTarget()
            r2 = 36197(0x8d65, float:5.0723E-41)
            if (r0 != r2) goto L6b
            int r0 = r11.mDataSpace
            if (r0 >= 0) goto L17
            goto L6b
        L17:
            int r12 = r12.getFormat()
            r0 = 0
            r2 = 842094169(0x32315659, float:1.0322389E-8)
            r3 = 17
            r4 = 40
            r5 = 39
            r6 = 35
            r7 = 1
            if (r12 <= 0) goto L36
            if (r12 == r6) goto L34
            if (r12 == r5) goto L34
            if (r12 == r4) goto L34
            if (r12 == r3) goto L34
            if (r12 != r2) goto L60
        L34:
            r0 = r7
            goto L60
        L36:
            com.ss.texturerender.VideoSurface r12 = r11.mOffScreenSurface
            r8 = -1
            if (r12 == 0) goto L42
            r9 = 133(0x85, float:1.86E-43)
            int r9 = r12.getIntOption(r9)
            goto L43
        L42:
            r9 = r8
        L43:
            r10 = 4
            if (r9 != r10) goto L47
            goto L34
        L47:
            if (r12 == 0) goto L4d
            int r8 = com.ss.texturerender.NativeWindow.getFormat(r12)
        L4d:
            if (r8 == r6) goto L34
            if (r8 == r5) goto L34
            if (r8 == r4) goto L34
            r12 = 16
            if (r8 == r12) goto L34
            if (r8 == r3) goto L34
            r12 = 20
            if (r8 == r12) goto L34
            if (r8 != r2) goto L60
            goto L34
        L60:
            if (r0 == 0) goto L6b
            int r12 = r11.mDataSpace
            int r0 = r11.mBitDepth
            com.ss.texturerender.math.ColorConversion r12 = com.ss.texturerender.math.ColorConversion.getFromDataspace(r12, r0)
            return r12
        L6b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoSurfaceTexture.getYUV2RGBMatrix(com.ss.texturerender.effect.EffectTexture):com.ss.texturerender.math.ColorConversion");
    }

    public boolean handleSurfaceChange(Message message) {
        if (this.mEGLRuntime == null) {
            return false;
        }
        int i = message.arg1;
        this.mLock.lock();
        if (i != 7) {
            Surface surface = this.mRenderSurface;
            Surface surface2 = this.mUpdateSurface;
            if (surface == surface2 && surface2 != null && surface2.toString().contains("SurfaceTexture")) {
                TextureRenderLog.i(this.mTexType, this.TAG, "surface change the same surface hashcode");
                ReentrantLock reentrantLock = this.mLock;
                if (reentrantLock != null) {
                    reentrantLock.unlock();
                }
                return false;
            }
        } else if (!checkRecreateEGLSurface(i)) {
            TextureRenderLog.d(this.mTexType, this.TAG, "don't recreateEGLSurface for HDR");
            ReentrantLock reentrantLock2 = this.mLock;
            if (reentrantLock2 != null) {
                reentrantLock2.unlock();
            }
            return false;
        }
        this.mRenderSurface = this.mUpdateSurface;
        this.mOnFrameAvailableListener.disable();
        MyOnFrameAvailableListener myOnFrameAvailableListener = new MyOnFrameAvailableListener(this);
        this.mOnFrameAvailableListener = myOnFrameAvailableListener;
        if (this.mFrameCallbackInRenderThread == 1) {
            setOnFrameAvailableListener(myOnFrameAvailableListener, this.mRenderHandler);
        } else {
            setOnFrameAvailableListener(myOnFrameAvailableListener);
        }
        IFrameProducer iFrameProducer = this.mFrameProducer;
        if (iFrameProducer != null) {
            iFrameProducer.setOnFrameAvailableListener(this.mOnFrameAvailableListener, this.mRenderHandler);
        }
        this.mLock.unlock();
        boolean zCreateEGLWindowSurface = createEGLWindowSurface(this.mEGLRuntime.getDrawingObjectId() != 0 && this.mEGLRuntime.isCurrentObject(this.mObjectId));
        if (!zCreateEGLWindowSurface) {
            return zCreateEGLWindowSurface;
        }
        this.mSerial++;
        TextureRenderLog.i(this.mTexType, this.TAG, "update surface done serial = " + this.mSerial + ", update time = " + this.mUpdateSurfaceTime);
        return this.mEglSurface != EGL14.EGL_NO_SURFACE;
    }

    public void handleUpdateVideoState(int i) {
        int i2 = this.mState;
        this.mState = i;
        if (i == 1) {
            this.mLastFrameTime = SystemClock.elapsedRealtime();
            if (this.mStartPlayTimeNanos <= 0) {
                this.mStartPlayTimeNanos = System.nanoTime();
            }
            IVsyncHelper iVsyncHelper = this.mVsyncHelper;
            if (iVsyncHelper != null) {
                iVsyncHelper.addObserver(this);
            }
            if (i2 != 1 && i2 != 2) {
                this.mLastComeFrameType = 0;
            }
            TextureRenderLog.i(this.mTexType, this.TAG, "TEXTURE_STATE_PLAYING startPlayTime = " + this.mStartPlayTimeNanos + " oldState = " + i2);
            return;
        }
        if (i == 2) {
            TextureRenderLog.i(this.mTexType, this.TAG, "TEXTURE_STATE_PAUSING startPlayTime = " + this.mStartPlayTimeNanos + " oldState = " + i2);
            return;
        }
        if (i != 3) {
            return;
        }
        handleUpdateVideoStateForStop();
        this.mDropCount = 0;
        TextureRenderLog.i(this.mTexType, this.TAG, "TEXTURE_STATE_STOP startPlayTime = " + this.mStartPlayTimeNanos + " oldState = " + i2);
    }

    public void handleUpdateVideoStateForStop() {
        this.mDropCount = 0;
        IVsyncHelper iVsyncHelper = this.mVsyncHelper;
        if (iVsyncHelper != null) {
            iVsyncHelper.removeObserver(this);
        }
        this.mFreezeDirector = 0;
    }

    public void ignoreSRResolutionCheck(boolean z) {
        this.mIgnoreSRResCheck = z;
        TextureRenderLog.i(this.mTexType, this.TAG, "ignoreSRResolutionCheck:" + z);
    }

    public void initExtraSurface(Surface surface) {
        TextureRenderLog.i(this.mTexType, this.TAG, "initExtraSurface begin sf:" + this + ", surface:" + surface + ", mExtraSurfaceMap size:" + this.mExtraSurfaceMap.size());
        if (surface == null || this.mExtraSurfaceMap.containsKey(surface)) {
            return;
        }
        EGLSurface eGLSurfaceCreateEGLWindowSurface = createEGLWindowSurface(surface);
        this.mExtraSurfaceMap.put(surface, eGLSurfaceCreateEGLWindowSurface);
        TextureRenderLog.i(this.mTexType, this.TAG, "initExtraSurface end sf:" + this + ", eglSurface:" + eGLSurfaceCreateEGLWindowSurface + ", mExtraSurfaceMap size:" + this.mExtraSurfaceMap.size());
    }

    public boolean isAlive() {
        int i;
        TextureRenderLog.i(this.mTexType, this.TAG, "is alive = " + this.mOffScreenSurface + ", eglsur = " + this.mEglSurface + ", updateSurface = " + this.mUpdateSurface + "mReleaseOffScreenFinish = " + this.mReleaseOffScreenSurfaceFinish);
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && manager.isAsyncRelaseSurfaceTexture() && (i = this.mTexType) == 0) {
            TextureRenderLog.i(i, this.TAG, "new alive");
            return (this.mOffScreenSurface == null && this.mEglSurface == EGL14.EGL_NO_SURFACE && this.mUpdateSurface == null && this.mReleaseOffScreenSurfaceFinish) ? false : true;
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "old alive");
        return (this.mOffScreenSurface == null && this.mEglSurface == EGL14.EGL_NO_SURFACE) ? false : true;
    }

    public boolean isCurrentObject() {
        EGLRuntime eGLRuntime = this.mEGLRuntime;
        return eGLRuntime != null && eGLRuntime.isCurrentObject(this.mObjectId);
    }

    public boolean isMakeCurrent() {
        return this.mIsMakeCurrent && this.mEglSurface != EGL14.EGL_NO_SURFACE;
    }

    public boolean isPreRender() {
        return this.mIsPreRender;
    }

    public boolean isRelease() {
        return this.mIsRelease;
    }

    public boolean isUpdateFrame() {
        return this.mFrameReady;
    }

    public void lock() {
        this.mLock.lock();
    }

    public boolean makeCurrent() {
        if (!makeCurrent(this.mEglSurface)) {
            return false;
        }
        this.mIsMakeCurrent = true;
        EGLRuntime eGLRuntime = this.mEGLRuntime;
        if (eGLRuntime != null) {
            eGLRuntime.setDrawingObjectId(this.mObjectId);
            this.mEventLogger.setUseGL3(this.mEGLRuntime.getGLMajorVersion() >= 3 ? 1 : 0);
            this.mEventLogger.setEGLContextBitDepth(this.mRGBBitsFromEGLConfig);
        }
        return true;
    }

    public boolean needDrop() {
        int i;
        long j = this.mStartPlayTimeNanos;
        if (j <= 0 || j <= getTimestamp() || (i = this.mDropCount) >= 5) {
            if (!this.mIsPaused) {
                return false;
            }
            TextureRenderLog.i(this.mTexType, this.TAG, "is paused");
            return true;
        }
        this.mDropCount = i + 1;
        TextureRenderLog.i(this.mTexType, this.TAG, "previous play period,drop count:" + this.mDropCount);
        return true;
    }

    public void notifyError(int i, int i2, String str) {
        Integer num;
        try {
            HashMap<Integer, Integer> map = this.mTrackingErrorCode;
            if (map != null && this.mTrackingErrorMsg != null && ((num = map.get(Integer.valueOf(i2))) == null || num.intValue() == 0)) {
                this.mTrackingErrorCode.put(Integer.valueOf(i2), Integer.valueOf(i));
                this.mTrackingErrorMsg.put(Integer.valueOf(i2), str);
            }
            this.mOffScreenSurface.onTextureRenderError(i, i2, str);
            if (i2 == 0) {
                this.mEventLogger.setErrorCode(i);
            } else {
                this.mEventLogger.setEffectProcessError(i2, i);
            }
        } catch (Exception unused) {
        }
    }

    public void notifyExtraSurfaceRender(Surface surface) {
        try {
            if (this.mOffScreenSurface != null) {
                this.mOffScreenSurface.onTextureUpdate(this.mSerial, surface, getTimestamp());
            }
        } catch (Exception unused) {
        }
    }

    public void notifyInitError(int i, int i2, String str) {
        Integer num;
        try {
            HashMap<Integer, Integer> map = this.mTrackingErrorCode;
            if (map != null && this.mTrackingErrorMsg != null && ((num = map.get(Integer.valueOf(i2))) == null || num.intValue() == 0)) {
                this.mTrackingErrorCode.put(Integer.valueOf(i2), Integer.valueOf(i));
                this.mTrackingErrorMsg.put(Integer.valueOf(i2), str);
            }
            this.mOffScreenSurface.onTextureRenderError(i, i2, str);
            this.mEventLogger.setEffectInitError(i2, i);
        } catch (Exception unused) {
        }
    }

    public void notifyRenderFrame(int i) {
        if (i != this.mSerial) {
            return;
        }
        try {
            if (this.mOffScreenSurface != null) {
                this.mOffScreenSurface.onTextureUpdate(i, getTimestamp());
                if (this.mHeadPose != null) {
                    this.mOffScreenSurface.onTextureUpdate(i, (float) this.mHeadPose.getX0(), (float) this.mHeadPose.getX1(), (float) this.mHeadPose.getX2(), (float) this.mHeadPose.getX3());
                }
                if (this.mFirstFrameRendered) {
                    return;
                }
                TextureRenderLog.i(this.mTexType, this.TAG, "first frame rendered");
                this.mFirstFrameRendered = true;
                this.mEventLogger.setFirstFrameRendered(1);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ss.texturerender.vsync.IVsyncCallback
    public void notifyVsync() {
        boolean z = false;
        if (this.mLastComeFrameType == 0) {
            sendRenderMsg(0, false);
            return;
        }
        if (this.mSyncSetVsync == 1 && DeviceManager.isVRDevice()) {
            z = true;
        }
        sendRenderMsg(1, z);
    }

    @Override // com.ss.texturerender.TextureRenderer.OnTextureFocusLossListener
    public void onFocusLoss() {
        this.mIsMakeCurrent = false;
    }

    @TargetApi(29)
    public void onFrameAvailable(HardwareBuffer hardwareBuffer, int[] iArr) {
        synchronized (this.mHardwareBufferObject) {
            try {
                if (this.mState == 3) {
                    TextureRenderLog.i(this.mTexType, this.TAG, "skip HardwareBufferAvailable");
                    return;
                }
                this.mLastComeFrameType = 3;
                this.mHardwareBuffer = hardwareBuffer;
                if (iArr == null || iArr.length <= 0) {
                    this.mRect = null;
                } else {
                    int[] iArr2 = this.mRect;
                    if (iArr2 == null || iArr2.length != iArr.length) {
                        this.mRect = new int[iArr.length];
                    }
                    System.arraycopy(iArr, 0, this.mRect, 0, iArr.length);
                }
                this.mFrameReady = true;
                this.mFrameCountReceived++;
                this.mEventLogger.setHardwareBufferRect(this.mRect);
                this.mEventLogger.setSourceType(this.mLastComeFrameType);
                this.mEventLogger.setOnFrameReceived(this.mFrameCountReceived);
                if (this.mFrameCountReceived % 10 == 1) {
                    TextureRenderLog.i(this.mTexType, this.TAG, "handleHardwareBufferAvailable count = " + this.mFrameCountReceived);
                }
                TextureRenderer textureRenderer = this.mTextureRenderer;
                if (textureRenderer != null) {
                    textureRenderer.handleHardwareBufferAvailable(this);
                } else {
                    TextureRenderLog.e(this.mTexType, this.TAG, "handleHardwareBufferAvailable failed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onHeadposeChanged(Quaternion quaternion) {
        VideoSurface offScreenSurface = getOffScreenSurface();
        if (offScreenSurface != null) {
            offScreenSurface.onHeadposeChanged(this.mSerial, (float) quaternion.getX0(), (float) quaternion.getX1(), (float) quaternion.getX2(), (float) quaternion.getX3());
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        TouchHelper touchHelper = this.mTouchHelper;
        if (touchHelper != null) {
            return touchHelper.onTouchEvent(motionEvent);
        }
        return false;
    }

    public synchronized void pause(boolean z, boolean z2) {
        if (z2 && !z) {
            try {
                if (this.mRenderHandler != null && (this.mIsPaused || this.mIsPreRender)) {
                    TextureRenderLog.i(this.mTexType, this.TAG, "need active , post a resume msg");
                    Message messageObtainMessage = this.mRenderHandler.obtainMessage(10);
                    messageObtainMessage.obj = this;
                    this.mIsPreRender = false;
                    this.mRenderHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mIsPaused = z;
        TextureRenderLog.i(this.mTexType, this.TAG, "paused = " + this.mIsPaused);
    }

    public void playerRenderStart() {
        IVsyncHelper iVsyncHelper;
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager == null || !manager.isAsyncRelaseSurfaceTexture() || this.mTexType != 0 || (iVsyncHelper = this.mVsyncHelper) == null) {
            return;
        }
        iVsyncHelper.addObserver(this);
    }

    public void preRender() {
        this.mIsPreRender = true;
    }

    public void registerTouchListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        if (this.mTouchHelper == null) {
            this.mTouchHelper = new TouchHelper(TextureRenderManager.getManager().getContext());
        }
        this.mTouchHelper.register(simpleOnGestureListener);
    }

    public void release(boolean z) {
        TextureRenderLog.i(this.mTexType, this.TAG, "release glthread = " + z);
        releaseOffScreenSurface(z);
        release();
    }

    public void releaseAllExtraSurface() {
        Iterator<Map.Entry<Surface, EGLSurface>> it = this.mExtraSurfaceMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Surface, EGLSurface> next = it.next();
            if (next.getValue() != EGL14.EGL_NO_SURFACE && next.getValue() != null) {
                EGL14.eglDestroySurface(this.mEglDisplay, next.getValue());
                TextureRenderLog.i(this.mTexType, this.TAG, "releaseAllExtraSurface sf:" + this + ", eglSurface:" + next.getValue());
            }
            it.remove();
        }
    }

    public synchronized void releaseAllExtraSurface_l() {
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(25);
            messageObtainMessage.arg1 = 3;
            Bundle bundle = new Bundle();
            bundle.putSerializable(KEY_TEXTURE, this);
            messageObtainMessage.setData(bundle);
            this.mRenderHandler.sendMessage(messageObtainMessage);
        }
    }

    public void releaseExtraSurface(Surface surface) {
        TextureRenderLog.i(this.mTexType, this.TAG, "releaseExtraSurface begin sf:" + this + ", surface:" + surface + ", mExtraSurfaceMap size:" + this.mExtraSurfaceMap.size());
        EGLSurface eGLSurface = this.mExtraSurfaceMap.get(surface);
        if (eGLSurface != null) {
            if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.mEglDisplay, eGLSurface);
            }
            this.mExtraSurfaceMap.remove(surface);
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "releaseExtraSurface end sf:" + this + ", eglSurface:" + eGLSurface + ", mExtraSurfaceMap size:" + this.mExtraSurfaceMap.size());
    }

    public synchronized void releaseInternal() {
        try {
            if (!this.mIsRelease) {
                try {
                    lock();
                    TextureRenderLog.i(this.mTexType, this.TAG, "release internal");
                    this.mIsRelease = true;
                    this.mTextureId.decRef();
                    this.mEffectTexture = null;
                    IFrameProducer iFrameProducer = this.mFrameProducer;
                    if (iFrameProducer != null) {
                        iFrameProducer.release();
                        this.mFrameProducer = null;
                    }
                    this.mRenderHandler = null;
                    this.mCreateLooper = null;
                    EffectTextureManager effectTextureManager = this.mTextureRenderer.getEffectTextureManager();
                    while (this.mTextureQueue.size() > 0) {
                        EffectTexture effectTexturePoll = this.mTextureQueue.poll();
                        if (effectTextureManager != null) {
                            effectTextureManager.onTextureReturn(effectTexturePoll);
                        } else {
                            TexGLUtils.deleteTexture(effectTexturePoll.getTexID());
                        }
                        TextureRenderLog.i(this.mTexType, this.TAG, "return fbotex:" + effectTexturePoll.getTexID());
                    }
                    try {
                        this.mTextureRenderer.onTextureReleased(this);
                    } catch (Exception unused) {
                    }
                    TextureRenderLog.i(this.mTexType, this.TAG, "release internal done");
                    unlock();
                } catch (Throwable th) {
                    unlock();
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void releaseOffScreenSurface(boolean z) {
        IVsyncHelper iVsyncHelper;
        this.mOffScreenSurface = null;
        IFrameProducer iFrameProducer = this.mFrameProducer;
        if (iFrameProducer != null) {
            iFrameProducer.release();
        }
        this.mFrameProducer = null;
        if (z) {
            this.mLock.lock();
            this.mUpdateSurface = null;
            this.mLock.unlock();
            if (this.mEglSurface != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.mEglDisplay, this.mEglSurface);
                this.mEglSurface = EGL14.EGL_NO_SURFACE;
                this.mIsMakeCurrent = false;
                NativeWindow nativeWindow = this.mNativeWindow;
                if (nativeWindow != null) {
                    nativeWindow.releaseWindow();
                    this.mNativeWindow = null;
                }
            }
            releaseAllExtraSurface();
        } else {
            updateSurface(null);
            releaseAllExtraSurface_l();
        }
        if ((this.mTexType & 4) > 0) {
            synchronized (this.mSyncMsg) {
                Message message = this.mSyncMsg;
                message.arg1 = Integer.MIN_VALUE;
                message.notify();
                TextureRenderLog.i(this.mTexType, this.TAG, "releaseOffScreenSurface mSyncMsg.notify");
            }
        }
        this.mIdleTimeStamp = SystemClock.elapsedRealtime();
        if (this.mLastComeFrameType == 3 || this.mLastComeFrameType == 4) {
            synchronized (this.mHardwareBufferObject) {
                this.mState = 3;
                this.mHardwareBuffer = null;
                this.mHardwareBufferTexture = null;
            }
            this.mLastComeFrameType = 0;
        } else {
            this.mState = 3;
        }
        IVsyncHelper iVsyncHelper2 = this.mVsyncHelper;
        if (iVsyncHelper2 != null) {
            iVsyncHelper2.setEnable(false);
        }
        CopyOnWriteArrayList<Bundle> copyOnWriteArrayList = this.mParamList;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
            this.mParamList = null;
        }
        ConcurrentHashMap<Surface, Bundle> concurrentHashMap = this.mExtraRenderCropParamsBundleMap;
        if (concurrentHashMap != null || this.mMainRenderCropParamsBundle != null) {
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
                this.mExtraRenderCropParamsBundleMap = null;
                TextureRenderLog.i(this.mTexType, this.TAG, "clear extra render crop params bundle map");
            }
            this.mMainRenderCropParamsBundle = null;
            Handler handler = this.mRenderHandler;
            if (handler != null) {
                try {
                    Message messageObtainMessage = handler.obtainMessage(40);
                    messageObtainMessage.obj = this;
                    this.mRenderHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
                } catch (Exception unused) {
                }
            } else {
                Message message2 = new Message();
                message2.what = 40;
                message2.obj = this;
                this.mTextureRenderer.handleTextureRenderMsg(message2);
            }
        }
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && manager.isAsyncRelaseSurfaceTexture() && this.mTexType == 0) {
            Handler handler2 = this.mRenderHandler;
            if (handler2 != null) {
                try {
                    Message messageObtainMessage2 = handler2.obtainMessage(43);
                    messageObtainMessage2.obj = this;
                    this.mRenderHandler.sendMessageAtFrontOfQueue(messageObtainMessage2);
                } catch (Exception unused2) {
                }
            } else {
                Message message3 = new Message();
                message3.what = 43;
                message3.obj = this;
                this.mTextureRenderer.handleTextureRenderMsg(message3);
            }
        }
        if (this.mLastComeFrameType != 0) {
            sendRenderMsg(0, false);
            this.mLastComeFrameType = 0;
        }
        this.mFrameCount = 0;
        this.mAccumulatedPlayingTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mLastFrameTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mFPS = 0.0f;
        this.mCurrentEffectStartTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mCurrentEffectProcessDepth = 0;
        HashMap<Integer, Integer> map = this.mPerEffectFrameCount;
        if (map != null) {
            map.clear();
        }
        HashMap<Integer, Double> map2 = this.mPerEffectAccumulatedTime;
        if (map2 != null) {
            map2.clear();
        }
        HashMap<Integer, Float> map3 = this.mPerEffectAverageTime;
        if (map3 != null) {
            map3.clear();
        }
        this.mEffectChainStartTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mEffectChainAccumulatedTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mEffectChainFrameCount = 0;
        this.mEffectChainAverageTime = 0.0f;
        HashMap<Integer, Integer> map4 = this.mTrackingErrorCode;
        if (map4 != null) {
            map4.clear();
        }
        HashMap<Integer, String> map5 = this.mTrackingErrorMsg;
        if (map5 != null) {
            map5.clear();
        }
        releaseOther();
        this.mConfig.reset();
        this.mIgnoreSRResCheck = false;
        this.mRoiSRParamsBundle = null;
        this.mStaticMetadata = null;
        this.mFreezeDirector = 0;
        this.mOpenVQScore = 0;
        this.mVQScoreBundle = null;
        this.mEnableResetCropParamsInRender = 0;
        this.mEnableNativeWindow = 0;
        this.mNeedCheckGeome = false;
        this.mCheckGeomeCount = 0;
        this.mSharpenSuccessRate = Float.MIN_VALUE;
        this.mSharpenCostTime = Float.MIN_VALUE;
        this.mSRProcessSuccessRate = Float.MIN_VALUE;
        this.mSRProcessAverageCostTime = Float.MIN_VALUE;
        this.mEnableGlBlitToScreen = 0;
        this.mSkipFiliterCallGlClear = 0;
        this.mSkipFilterCallGlFinish = 0;
        resetFlag();
        if (manager != null && manager.isAsyncRelaseSurfaceTexture() && this.mTexType == 0 && (iVsyncHelper = this.mVsyncHelper) != null) {
            iVsyncHelper.removeObserver(this);
            this.mVsyncHelper.setEnable(false);
            this.mVsyncHelper = null;
        }
        this.mReleaseOffScreenSurfaceFinish = true;
        this.mFrameCountReceived = 0;
        this.mSaveFrameCount = 0;
        this.mFirstFrameRendered = false;
        this.mEventLogger.resetAllEvents();
        TextureRenderLog.i(this.mTexType, this.TAG, "release offscreen surface done = " + this.mIdleTimeStamp);
    }

    public void releaseOther() {
    }

    public boolean render() {
        HashMap<Surface, EGLSurface> extraRealSurfaces = getExtraRealSurfaces();
        if (extraRealSurfaces.size() > 0) {
            makeCurrent();
        }
        if (!eglSwapBuffer(this.mEglSurface, true)) {
            return false;
        }
        notifyRenderFrame(this.mSerial);
        Iterator<Map.Entry<Surface, EGLSurface>> it = extraRealSurfaces.entrySet().iterator();
        while (it.hasNext()) {
            EGLSurface value = it.next().getValue();
            makeCurrent(value);
            eglSwapBuffer(value, false);
        }
        return true;
    }

    public void resetFlag() {
        this.mUsingEffect.clear();
    }

    public void resetSurface(Surface surface) {
        TextureRenderLog.i(this.mTexType, this.TAG, "resetSurface = " + surface);
        if (surface == null) {
            return;
        }
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(44);
            messageObtainMessage.arg1 = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable(KEY_TEXTURE, this);
            bundle.putParcelable("surface", surface);
            messageObtainMessage.setData(bundle);
            this.mRenderHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "resetSurface end");
    }

    public Bitmap saveFrame(Bundle bundle, VideoSurface.SaveFrameCallback saveFrameCallback) {
        Handler handler = this.mRenderHandler;
        if (handler == null) {
            return null;
        }
        if (saveFrameCallback != null) {
            synchronized (this.mSaveFrameBundle) {
                try {
                    if (!this.mSaveFrameBundle.isEmpty()) {
                        this.mSaveFrameBundle.clear();
                    }
                    this.mSaveFrameBundle.putAll(bundle);
                    this.mSaveFrameBundle.putSerializable(TextureRenderKeys.KEY_IS_CALLBACK, saveFrameCallback);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.mState != 1) {
                sendRenderMsg(1, false);
                int i = this.mSaveFrameCount + 1;
                this.mSaveFrameCount = i;
                this.mEventLogger.setSaveFrameCount(i);
            }
            return null;
        }
        Message messageObtainMessage = handler.obtainMessage(14);
        this.mRenderMsgBundle.putSerializable(KEY_TEXTURE, this);
        messageObtainMessage.setData(this.mRenderMsgBundle);
        Message message = new Message();
        messageObtainMessage.obj = message;
        try {
            synchronized (message) {
                this.mRenderHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
                message.wait(500L);
                int i2 = this.mSaveFrameCount + 1;
                this.mSaveFrameCount = i2;
                this.mEventLogger.setSaveFrameCount(i2);
            }
            if (message.obj == null && this.mRenderHandler.hasMessages(14)) {
                TextureRenderLog.i(this.mTexType, this.TAG, "render thread is busy");
            }
            TextureRenderLog.i(this.mTexType, this.TAG, "save frame done = " + message.obj);
            return (Bitmap) message.obj;
        } catch (InterruptedException unused) {
            return null;
        }
    }

    public int sendMsg(Message message, boolean z, boolean z2, long j) {
        Handler handler = this.mRenderHandler;
        if (handler == null) {
            return -1;
        }
        try {
            if (!z2) {
                if (z) {
                    handler.sendMessageAtFrontOfQueue(message);
                    return 0;
                }
                handler.sendMessage(message);
                return 0;
            }
            synchronized (this) {
                try {
                    if (z) {
                        this.mRenderHandler.sendMessageAtFrontOfQueue(message);
                    } else {
                        this.mRenderHandler.sendMessage(message);
                    }
                    TextureRenderLog.i(this.mTexType, this.TAG, "sendMsg, msg:" + message);
                    wait(j);
                } finally {
                }
            }
            return 0;
        } catch (Exception unused) {
            return -1;
        }
    }

    public void sendRenderMsg(int i, boolean z) {
        Handler handler;
        VideoSurfaceTexture videoSurfaceTexture;
        Exception exc;
        if (this.mLastComeFrameType == 3 || this.mLastComeFrameType == 4 || (handler = this.mRenderHandler) == null) {
            return;
        }
        try {
            Message messageObtainMessage = handler.obtainMessage(2);
            messageObtainMessage.obj = this;
            messageObtainMessage.arg1 = i;
            messageObtainMessage.arg2 = z ? 1 : 0;
            if (!this.mSaveFrameBundle.isEmpty()) {
                try {
                    synchronized (this.mSaveFrameBundle) {
                        messageObtainMessage.setData(this.mSaveFrameBundle);
                        this.mSaveFrameBundle = new Bundle();
                    }
                } catch (Exception e) {
                    exc = e;
                    videoSurfaceTexture = this;
                    TextureRenderLog.i(videoSurfaceTexture.mTexType, videoSurfaceTexture.TAG, exc.toString());
                }
            }
            videoSurfaceTexture = this;
            try {
                videoSurfaceTexture.sendMsg(messageObtainMessage, false, z, 100L);
            } catch (Exception e2) {
                e = e2;
                exc = e;
                TextureRenderLog.i(videoSurfaceTexture.mTexType, videoSurfaceTexture.TAG, exc.toString());
            }
        } catch (Exception e3) {
            e = e3;
            videoSurfaceTexture = this;
        }
    }

    public void sendSetOptionMsg(int i, int i2) {
        Handler handler = this.mRenderHandler;
        if (handler == null) {
            return;
        }
        try {
            Message messageObtainMessage = handler.obtainMessage(34);
            messageObtainMessage.obj = this;
            messageObtainMessage.arg1 = i;
            messageObtainMessage.arg2 = i2;
            if (i != 128 && i != 139 && i != 129) {
                messageObtainMessage.sendToTarget();
                return;
            }
            this.mRenderHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x010d A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:115:0x0005, B:136:0x005c, B:138:0x0061, B:140:0x006d, B:142:0x0071, B:179:0x0135, B:181:0x0142, B:189:0x0158, B:191:0x015c, B:192:0x0163, B:194:0x0167, B:196:0x0170, B:197:0x017c, B:199:0x018b, B:201:0x01af, B:203:0x01b9, B:205:0x01bd, B:206:0x01c4, B:207:0x01c9, B:145:0x0078, B:147:0x0084, B:149:0x0088, B:150:0x008c, B:151:0x0096, B:152:0x00a0, B:154:0x00a8, B:156:0x00ae, B:157:0x00b2, B:159:0x00b6, B:161:0x00ce, B:162:0x00d7, B:164:0x00e1, B:166:0x00e6, B:167:0x00e9, B:172:0x010d, B:174:0x0111, B:176:0x0120, B:168:0x00f3, B:169:0x00f6, B:170:0x0101), top: B:213:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0111 A[Catch: all -> 0x0075, Exception -> 0x0131, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:115:0x0005, B:136:0x005c, B:138:0x0061, B:140:0x006d, B:142:0x0071, B:179:0x0135, B:181:0x0142, B:189:0x0158, B:191:0x015c, B:192:0x0163, B:194:0x0167, B:196:0x0170, B:197:0x017c, B:199:0x018b, B:201:0x01af, B:203:0x01b9, B:205:0x01bd, B:206:0x01c4, B:207:0x01c9, B:145:0x0078, B:147:0x0084, B:149:0x0088, B:150:0x008c, B:151:0x0096, B:152:0x00a0, B:154:0x00a8, B:156:0x00ae, B:157:0x00b2, B:159:0x00b6, B:161:0x00ce, B:162:0x00d7, B:164:0x00e1, B:166:0x00e6, B:167:0x00e9, B:172:0x010d, B:174:0x0111, B:176:0x0120, B:168:0x00f3, B:169:0x00f6, B:170:0x0101), top: B:213:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0120 A[Catch: all -> 0x0075, TRY_ENTER, TryCatch #0 {all -> 0x0075, blocks: (B:115:0x0005, B:136:0x005c, B:138:0x0061, B:140:0x006d, B:142:0x0071, B:179:0x0135, B:181:0x0142, B:189:0x0158, B:191:0x015c, B:192:0x0163, B:194:0x0167, B:196:0x0170, B:197:0x017c, B:199:0x018b, B:201:0x01af, B:203:0x01b9, B:205:0x01bd, B:206:0x01c4, B:207:0x01c9, B:145:0x0078, B:147:0x0084, B:149:0x0088, B:150:0x008c, B:151:0x0096, B:152:0x00a0, B:154:0x00a8, B:156:0x00ae, B:157:0x00b2, B:159:0x00b6, B:161:0x00ce, B:162:0x00d7, B:164:0x00e1, B:166:0x00e6, B:167:0x00e9, B:172:0x010d, B:174:0x0111, B:176:0x0120, B:168:0x00f3, B:169:0x00f6, B:170:0x0101), top: B:213:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void setEffect(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoSurfaceTexture.setEffect(android.os.Bundle):void");
    }

    public void setEffectOpen(int i, int i2, Bundle bundle) {
        this.mConfig.setEffectOpen(i, i2);
        if (i == 8 || i == 12) {
            if (i2 != 1) {
                IVsyncHelper iVsyncHelper = this.mVsyncHelper;
                if (iVsyncHelper != null) {
                    iVsyncHelper.removeObserver(this);
                    return;
                }
                return;
            }
            if (this.mVsyncHelper == null) {
                this.mVsyncHelper = VsyncHelperFactory.createVsyncHelper(TextureRenderManager.getManager().getContext(), this.mTexType, bundle);
            }
            TextureRenderManager manager = TextureRenderManager.getManager();
            if (manager != null && manager.isAsyncRelaseSurfaceTexture() && this.mTexType == 0) {
                this.mVsyncHelper.removeObserver(this);
            } else {
                this.mVsyncHelper.addObserver(this);
            }
            this.mVsyncHelper.setEnable(true);
        }
    }

    public synchronized void setExtraSurface(Surface surface, int i) {
        try {
            TextureRenderLog.i(this.mTexType, this.TAG, "setExtraSurface = " + surface + ", opera:" + i);
            Handler handler = this.mRenderHandler;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(25);
                messageObtainMessage.arg1 = i;
                Bundle bundle = new Bundle();
                bundle.putSerializable(KEY_TEXTURE, this);
                bundle.putParcelable("surface", surface);
                messageObtainMessage.setData(bundle);
                this.mRenderHandler.sendMessage(messageObtainMessage);
            }
            TextureRenderLog.i(this.mTexType, this.TAG, "setExtraSurface end");
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setFrameRenderChecker(RenderCheckDispatcher renderCheckDispatcher) {
        if (this.mOffScreenSurface != null) {
            this.mOffScreenSurface.setFrameRenderChecker(renderCheckDispatcher);
        }
    }

    public int setHeadPose(Quaternion quaternion) {
        this.mHeadPose = quaternion;
        return 1;
    }

    public synchronized void setOption(int i, int i2) {
        if (i == 2) {
            if (i2 != 1) {
                return;
            }
            Handler handler = this.mRenderHandler;
            if (handler == null) {
                return;
            }
            try {
                Message messageObtainMessage = handler.obtainMessage(33);
                messageObtainMessage.obj = this;
                this.mRenderHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
            } catch (Exception unused) {
            }
        } else if (i == 3) {
            TextureRenderLog.i(this.mTexType, this.TAG, "set TEXTURE_OPTION_SET_OVERLAY_SYNC");
            Handler handler2 = this.mRenderHandler;
            if (handler2 != null) {
                Message messageObtainMessage2 = handler2.obtainMessage(31);
                messageObtainMessage2.obj = this;
                messageObtainMessage2.arg1 = i2;
                messageObtainMessage2.sendToTarget();
            }
        } else if (i == 5) {
            this.mTexType = i2;
            this.mConfig.setTexType(i2);
        } else if (i == 6) {
            this.mUsingEffect.put(5, Integer.valueOf(i2));
        } else if (i == 8) {
            this.mHDRType = i2;
            _tryUpdateEGLSurface(7);
            _trySetupHDR2SDRFilter(i2);
        } else if (i == 9) {
            this.mSyncUpdateSurface = i2;
        } else if (i == 15) {
            this.mUsingEffect.put(1, Integer.valueOf(i2));
        } else if (i == 16) {
            setEffectOpen(1, i2, null);
        } else if (i == 25) {
            for (int i3 = 0; i3 < i2; i3++) {
                sendRenderMsg(1, false);
            }
        } else if (i != 26) {
            if (i == 106) {
                IVsyncHelper iVsyncHelper = this.mVsyncHelper;
                if (iVsyncHelper != null) {
                    if (i2 == 1) {
                        iVsyncHelper.removeObserver(this);
                    } else {
                        iVsyncHelper.addObserver(this);
                    }
                }
            } else if (i == 107) {
                IVsyncHelper iVsyncHelper2 = this.mVsyncHelper;
                if (iVsyncHelper2 != null) {
                    iVsyncHelper2.update();
                } else {
                    TextureRenderLog.d(this.mTexType, this.TAG, "vsyncHelper is null");
                }
            } else if (i == 116) {
                this.mForbidReuseVideoSurfaceTexture = i2;
            } else if (i != 117) {
                switch (i) {
                    case 29:
                        this.mRotationType = i2;
                        break;
                    case 30:
                        this.mIsMirrorHorizontal = i2;
                        break;
                    case 31:
                        this.mIsMirrorVertical = i2;
                        break;
                    default:
                        switch (i) {
                            case 110:
                                this.mSyncSetVsync = i2;
                                break;
                            case 121:
                                this.mFrameCount = i2;
                                break;
                            case 130:
                                this.mBitDepth = i2;
                                break;
                            case 135:
                                this.mHeadposeCallbackIntegral = i2;
                                break;
                            case 137:
                                this.mFreezeDirector = i2;
                                break;
                            case 141:
                                this.mEnableExtraSurfaceRenderCallback = i2;
                                break;
                            case 144:
                                this.mNotKeepLastParams = i2;
                                break;
                            case 145:
                                TextureRenderLog.i(this.mTexType, this.TAG, " set TEXTURE_OPTION_INT_RESET_ROTATION_MIRROR_PARAMS: " + i2);
                                Handler handler3 = this.mRenderHandler;
                                if (handler3 != null && i2 == 1) {
                                    try {
                                        Message messageObtainMessage3 = handler3.obtainMessage(42);
                                        messageObtainMessage3.obj = this;
                                        this.mRenderHandler.sendMessage(messageObtainMessage3);
                                    } catch (Exception unused2) {
                                    }
                                    this.mRotationType = 0;
                                    this.mIsMirrorHorizontal = 0;
                                    this.mIsMirrorVertical = 0;
                                    this.mLayoutMode = 1;
                                    this.mFrameCallbackBundle = null;
                                    break;
                                }
                                break;
                            case 146:
                                this.mDoMirrorFirst = i2;
                                break;
                            case 147:
                                this.mSRProcessScaleType = i2;
                                TextureRenderLog.i(this.mTexType, this.TAG, "set process scale type " + this.mSRProcessScaleType);
                                break;
                            case 169:
                                TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_DATASPACE:" + i2);
                                this.mDataSpace = i2;
                                this.mEventLogger.setSurfaceTextureDataSpace(i2);
                                return;
                            case 171:
                                TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_RESET_CROP_PARAMS:" + i2);
                                this.mEnableResetCropParamsInRender = i2;
                                return;
                            case 176:
                                TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_ENABLE_GLBLIT:" + i2);
                                this.mEnableGlBlitToScreen = i2;
                                return;
                            case 178:
                                TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_SKIP_CALL_GLFINISH:" + i2);
                                this.mSkipFilterCallGlFinish = i2;
                                return;
                            case 179:
                                TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_SKIP_CALL_GLCLEAR:" + i2);
                                this.mSkipFiliterCallGlClear = i2;
                                return;
                            case 200:
                                this.mRenderWhenSizeChange = i2;
                                return;
                            default:
                                switch (i) {
                                    case 149:
                                        this.mFrameCallbackInRenderThread = i2;
                                        return;
                                    case 150:
                                        this.mEnableNativeWindow = i2;
                                        return;
                                    case 151:
                                        if (this.mRenderHandler != null && i2 == -1) {
                                            try {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("action", 151);
                                                Message messageObtainMessage4 = this.mRenderHandler.obtainMessage(36);
                                                messageObtainMessage4.obj = this;
                                                messageObtainMessage4.setData(bundle);
                                                this.mRenderHandler.sendMessage(messageObtainMessage4);
                                            } catch (Exception unused3) {
                                            }
                                        }
                                        return;
                                    case 152:
                                        this.mOpenVQScore = i2;
                                        return;
                                }
                        }
                }
            } else {
                TextureRenderLog.i(this.mTexType, this.TAG, "set TEXTURE_OPTION_INT_FORBID_REUSE_TEXTURE: " + i2);
                lock();
                ITexture iTexture = this.mTextureId;
                if (iTexture != null) {
                    ((Texture) iTexture).setForbidTextureReuse(i2);
                }
                unlock();
            }
            sendSetOptionMsg(i, i2);
        } else {
            this.mLayoutMode = i2;
        }
    }

    public synchronized void setSuperResolutionConfig(int i, String str, String str2, String str3, int i2, int i3, String str4) {
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(12);
            messageObtainMessage.obj = this;
            Bundle bundle = new Bundle();
            bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 5);
            bundle.putInt("action", 21);
            bundle.putInt(TextureRenderKeys.KEY_SR_ALG_TYPE, i);
            bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_WIDTH, i2);
            bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_HEIGHT, i3);
            bundle.putString(TextureRenderKeys.KEY_KERNEL_BIN_PATH, str);
            bundle.putString(TextureRenderKeys.KEY_OCL_MODLE_NAME, str2);
            bundle.putString(TextureRenderKeys.KEY_DSP_MODLE_NAME, str3);
            bundle.putString(TextureRenderKeys.KEY_MODULE_NAME, str4);
            messageObtainMessage.setData(bundle);
            this.mRenderHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
        }
    }

    public synchronized void setSuperResolutionMode(int i) {
        TextureRenderLog.i(this.mTexType, this.TAG, "set sr = " + i);
        this.mSuperOpen = i;
        setEffectOpen(5, i, null);
    }

    public boolean supportProcessResolution(int i, int i2) {
        if (this.mIgnoreSRResCheck) {
            return true;
        }
        int i3 = 0;
        while (true) {
            int[] iArr = resWdithTab;
            if (i3 >= iArr.length) {
                TextureRenderLog.e(this.mTexType, this.TAG, "sr not support resolution width:" + i + ",height:" + i2);
                return false;
            }
            if (iArr[i3] == i && resHeightTab[i3] == i2) {
                return true;
            }
            i3++;
        }
    }

    public int texType() {
        return this.mTexType;
    }

    public String toString() {
        return this.TAG;
    }

    public void unRegisterTouchListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        TouchHelper touchHelper = this.mTouchHelper;
        if (touchHelper != null) {
            touchHelper.unregister(simpleOnGestureListener);
        }
    }

    public void unlock() {
        this.mLock.unlock();
    }

    @TargetApi(29)
    public int updateHardwareBuffer(HardwareBuffer hardwareBuffer, int[] iArr) {
        synchronized (this.mHardwareBufferObject) {
            try {
                if (this.mState == 3) {
                    TextureRenderLog.i(this.mTexType, this.TAG, "skip HardwareBuffer");
                    return -1;
                }
                this.mLastComeFrameType = 3;
                this.mHardwareBuffer = hardwareBuffer;
                if (iArr == null || iArr.length <= 0) {
                    this.mRect = null;
                } else {
                    int[] iArr2 = this.mRect;
                    if (iArr2 == null || iArr2.length != iArr.length) {
                        this.mRect = new int[iArr.length];
                    }
                    System.arraycopy(iArr, 0, this.mRect, 0, iArr.length);
                }
                this.mFrameReady = true;
                this.mFrameCountReceived++;
                this.mEventLogger.setHardwareBufferRect(this.mRect);
                this.mEventLogger.setSourceType(this.mLastComeFrameType);
                this.mEventLogger.setOnFrameReceived(this.mFrameCountReceived);
                if (this.mFrameCountReceived % 10 == 1) {
                    TextureRenderLog.i(this.mTexType, this.TAG, "updateHardwareBuffer count = " + this.mFrameCountReceived);
                }
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @TargetApi(29)
    public void updateHardwareBufferTexture(EffectTexture effectTexture) {
        synchronized (this.mHardwareBufferObject) {
            try {
                if (this.mState == 3) {
                    TextureRenderLog.i(this.mTexType, this.TAG, "skip updateHardwareBufferTexture");
                    return;
                }
                this.mHardwareBufferTexture = effectTexture;
                this.mLastComeFrameType = 4;
                this.mFrameReady = true;
                this.mFrameCountReceived++;
                this.mEventLogger.setHardwareBufferRect(null);
                this.mEventLogger.setSourceType(this.mLastComeFrameType);
                this.mEventLogger.setOnFrameReceived(this.mFrameCountReceived);
                if (this.mFrameCountReceived % 10 == 1) {
                    TextureRenderLog.i(this.mTexType, this.TAG, "updateHardwareBufferTexture count = " + this.mFrameCountReceived);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void updateSurface(Surface surface) {
        TextureRenderLog.i(this.mTexType, this.TAG, "update Surface = " + surface + ", " + this.mUpdateSurface);
        if (surface == this.mUpdateSurface && surface != null && surface.toString().contains("SurfaceTexture")) {
            TextureRenderLog.i(this.mTexType, this.TAG, "prevent the same surface???");
            return;
        }
        this.mLock.lock();
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && manager.isAsyncRelaseSurfaceTexture() && this.mTexType == 0 && this.mUpdateSurface == null && surface == null) {
            this.mLock.unlock();
            return;
        }
        this.mUpdateSurface = surface;
        this.mLock.unlock();
        int updateSurfaceWaitTimeOut = (manager == null || this.mTexType != 0) ? 100 : manager.getUpdateSurfaceWaitTimeOut();
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(4);
            this.mRenderMsgBundle.putSerializable(KEY_TEXTURE, this);
            messageObtainMessage.setData(this.mRenderMsgBundle);
            if (this.mSyncUpdateSurface != 1) {
                this.mRenderHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
            } else {
                Object obj = new Object();
                messageObtainMessage.obj = obj;
                synchronized (obj) {
                    this.mRenderHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
                    try {
                        TextureRenderLog.i(this.mTexType, this.TAG, "update surface wait");
                        obj.wait(updateSurfaceWaitTimeOut);
                    } catch (Exception unused) {
                    }
                }
            }
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "update Surface end");
    }

    public void updateTexDimension(int i, int i2) {
        TextureRenderLog.i(this.mTexType, this.TAG, "update tex dimension : " + i + ", " + i2);
        super.setDefaultBufferSize(i, i2);
        IFrameProducer iFrameProducer = this.mFrameProducer;
        if (iFrameProducer != null) {
            iFrameProducer.updateTexDimension(i, i2);
        }
        this.mTexWidth = i;
        this.mTexHeight = i2;
        this.mEventLogger.setSurfaceTextureSize(i, i2);
    }

    @Override // android.graphics.SurfaceTexture
    public void updateTexImage() {
        if (this.mLastComeFrameType == 3 || this.mLastComeFrameType == 4) {
            return;
        }
        IFrameProducer iFrameProducer = this.mFrameProducer;
        if (iFrameProducer == null || this.mLastComeFrameType != 2) {
            super.updateTexImage();
        } else {
            iFrameProducer.updateImage();
        }
    }

    public synchronized void updateVideoState(int i) {
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(26);
            messageObtainMessage.obj = this;
            messageObtainMessage.arg1 = i;
            this.mRenderHandler.sendMessage(messageObtainMessage);
        }
    }

    public float getFloatOption(int i, int i2) {
        double d;
        Float f;
        if (i == 120) {
            return this.mFPS;
        }
        if (i == 131) {
            return this.mSRProcessSuccessRate;
        }
        if (i == 132) {
            return this.mSRProcessAverageCostTime;
        }
        if (i == 154) {
            return this.mVQScoreProcessSuccessRate;
        }
        if (i == 155) {
            return this.mVQScoreProcessAverageCostTime;
        }
        if (i == 172) {
            return this.mSharpenSuccessRate;
        }
        if (i == 173) {
            return this.mSharpenCostTime;
        }
        switch (i) {
            case 122:
                d = this.mAccumulatedPlayingTime;
                break;
            case 123:
                d = this.mLastFrameTime;
                break;
            case 124:
                HashMap<Integer, Float> map = this.mPerEffectAverageTime;
                if (map == null || (f = map.get(Integer.valueOf(i2))) == null) {
                    return 0.0f;
                }
                return f.floatValue();
            case 125:
                return this.mEffectChainAverageTime;
            default:
                return 0.0f;
        }
        return (float) d;
    }

    public String getStringOption(int i, int i2) {
        HashMap<Integer, String> map;
        String str;
        return (i != 127 || (map = this.mTrackingErrorMsg) == null || (str = map.get(Integer.valueOf(i2))) == null) ? "" : str;
    }

    public Object getOption(Bundle bundle) {
        TextureRenderer textureRenderer = this.mTextureRenderer;
        if (textureRenderer != null) {
            return textureRenderer.getOption(bundle);
        }
        return null;
    }

    public void unRegisterTouchListener(ScaleGestureDetector.OnScaleGestureListener onScaleGestureListener) {
        TouchHelper touchHelper = this.mTouchHelper;
        if (touchHelper != null) {
            touchHelper.unregister(onScaleGestureListener);
        }
    }

    public void registerTouchListener(ScaleGestureDetector.OnScaleGestureListener onScaleGestureListener) {
        if (this.mTouchHelper == null) {
            this.mTouchHelper = new TouchHelper(TextureRenderManager.getManager().getContext());
        }
        this.mTouchHelper.register(onScaleGestureListener);
    }

    @Override // android.graphics.SurfaceTexture
    public void release() {
        TextureRenderLog.i(this.mTexType, this.TAG, "release");
        releaseInternal();
        super.release();
    }

    public boolean makeCurrent(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.e(this.mTexType, this.TAG, "no surface for make current");
            return false;
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "make current again");
        GLES20.glFinish();
        if (!EGL14.eglMakeCurrent(this.mEglDisplay, eGLSurface, eGLSurface, this.mEglContext)) {
            int iEglGetError = EGL14.eglGetError();
            notifyError(iEglGetError, 0, "");
            TextureRenderLog.e(this.mTexType, this.TAG, "make current failed:" + eGLSurface + " error = " + GLUtils.getEGLErrorString(iEglGetError));
            return false;
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "make current done = " + this.mOffScreenSurface + " eglSurface = " + eGLSurface);
        return true;
    }

    public int getIntOption(int i, int i2) {
        Integer num;
        if (i != 6) {
            if (i == 8) {
                return this.mHDRType;
            }
            if (i == 10) {
                TextureRenderer textureRenderer = this.mTextureRenderer;
                return (textureRenderer == null || !textureRenderer.getEffectConfig().isOpenSR()) ? 0 : 1;
            }
            if (i == 23) {
                TextureRenderer textureRenderer2 = this.mTextureRenderer;
                return (textureRenderer2 == null || !textureRenderer2.getEffectConfig().getEffectOpen(i2)) ? 0 : 1;
            }
            if (i == 37) {
                EGLRuntime eGLRuntime = this.mEGLRuntime;
                return (eGLRuntime == null || eGLRuntime.getGLMajorVersion() < 3) ? 0 : 1;
            }
            if (i == 126) {
                HashMap<Integer, Integer> map = this.mTrackingErrorCode;
                if (map == null || (num = map.get(Integer.valueOf(i2))) == null) {
                    return -1;
                }
                return num.intValue();
            }
            if (i == 135) {
                return this.mHeadposeCallbackIntegral;
            }
            if (i == 137) {
                return this.mFreezeDirector;
            }
            if (i == 163) {
                return this.mConfig.getEffectOpen(21) ? 1 : 0;
            }
            if (i != 15) {
                if (i == 16) {
                    return this.mConfig.getEffectOpen(1) ? 1 : 0;
                }
                if (i == 18) {
                    TextureRenderer textureRenderer3 = this.mTextureRenderer;
                    return (textureRenderer3 == null || !textureRenderer3.getEffectConfig().isOpenSharpen()) ? 0 : 1;
                }
                if (i != 19) {
                    return -1;
                }
            }
        }
        if (i == 6) {
            i2 = 5;
        } else if (i == 15) {
            i2 = 1;
        }
        Integer num2 = this.mUsingEffect.get(Integer.valueOf(i2));
        if (num2 != null) {
            return num2.intValue();
        }
        return 0;
    }

    public void onFrameAvailable(boolean z, int i) {
        this.mLastComeFrameType = i;
        this.mFrameReady = true;
        this.mFrameCountReceived++;
        this.mEventLogger.setSourceType(this.mLastComeFrameType);
        this.mEventLogger.setOnFrameReceived(this.mFrameCountReceived);
        if (z) {
            IVsyncHelper iVsyncHelper = this.mVsyncHelper;
            if (iVsyncHelper != null && iVsyncHelper.isWorking() && this.mConfig.getEffectOpen(8)) {
                return;
            }
            sendRenderMsg(1, false);
            return;
        }
        sendRenderMsg(0, false);
    }

    public EGLSurface createEGLWindowSurface(Surface surface) {
        int[] iArr;
        boolean z;
        EGLRuntime eGLRuntime;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        if (surface == null || !surface.isValid()) {
            return eGLSurface;
        }
        this.mEventLogger.setSurfaceValid(1);
        String strEglQueryString = EGL14.eglQueryString(this.mEglDisplay, 12373);
        if (this.mHDRType == 1 && (eGLRuntime = this.mEGLRuntime) != null && eGLRuntime.isSupportBt2020PQ() > 0) {
            iArr = new int[]{12445, TextureRenderKeys.EGL_GL_COLORSPACE_BT2020_PQ_EXT, 12344};
            z = true;
        } else {
            iArr = new int[]{12344};
            z = false;
        }
        try {
            TextureRenderLog.i(this.mTexType, this.TAG, "create window surface from " + surface + ",attr:" + Arrays.toString(iArr));
            EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.mEglDisplay, this.mEglConfig, surface, iArr, 0);
            if (eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
                int iEglGetError = EGL14.eglGetError();
                notifyError(iEglGetError, 0, "");
                TextureRenderLog.e(this.mTexType, this.TAG, "create window surface failed:" + GLUtils.getEGLErrorString(iEglGetError));
                this.mEventLogger.setEGLSurfaceError(iEglGetError);
                return eGLSurfaceEglCreateWindowSurface;
            }
            List<Integer> list = this.mStaticMetadata;
            if (list != null && list.size() >= 10 && z && !TextUtils.isEmpty(strEglQueryString) && strEglQueryString.contains("EGL_EXT_surface_SMPTE2086_metadata")) {
                EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, TextureRenderKeys.EGL_SMPTE2086_DISPLAY_PRIMARY_RX_EXT, this.mStaticMetadata.get(0).intValue());
                EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, TextureRenderKeys.EGL_SMPTE2086_DISPLAY_PRIMARY_RY_EXT, this.mStaticMetadata.get(1).intValue());
                EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, TextureRenderKeys.EGL_SMPTE2086_DISPLAY_PRIMARY_GX_EXT, this.mStaticMetadata.get(2).intValue());
                EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, TextureRenderKeys.EGL_SMPTE2086_DISPLAY_PRIMARY_GY_EXT, this.mStaticMetadata.get(3).intValue());
                EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, TextureRenderKeys.EGL_SMPTE2086_DISPLAY_PRIMARY_BX_EXT, this.mStaticMetadata.get(4).intValue());
                EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, TextureRenderKeys.EGL_SMPTE2086_DISPLAY_PRIMARY_BY_EXT, this.mStaticMetadata.get(5).intValue());
                EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, TextureRenderKeys.EGL_SMPTE2086_WHITE_POINT_X_EXT, this.mStaticMetadata.get(6).intValue());
                EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, TextureRenderKeys.EGL_SMPTE2086_WHITE_POINT_Y_EXT, this.mStaticMetadata.get(7).intValue());
                EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, TextureRenderKeys.EGL_SMPTE2086_MAX_LUMINANCE_EXT, this.mStaticMetadata.get(8).intValue());
                EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, TextureRenderKeys.EGL_SMPTE2086_MIN_LUMINANCE_EXT, this.mStaticMetadata.get(9).intValue());
            }
            this.mEventLogger.setEGLSurfaceError(0);
            return eGLSurfaceEglCreateWindowSurface;
        } catch (Exception unused) {
            notifyError(5, 0, "");
            TextureRenderLog.e(this.mTexType, this.TAG, "createEGLWindowSurface exception failed");
            return EGL14.EGL_NO_SURFACE;
        }
    }

    public synchronized void setOption(int i, float f) {
        if (i != 4) {
            if (i == 27) {
                this.mLayoutRatio = f;
            } else if (i == 120) {
                this.mFPS = f;
            } else if (i == 122) {
                this.mAccumulatedPlayingTime = f;
            } else if (i == 123) {
                this.mLastFrameTime = f;
            } else if (i == 131) {
                this.mSRProcessSuccessRate = f;
            } else if (i == 132) {
                this.mSRProcessAverageCostTime = f;
            } else if (i == 154) {
                this.mVQScoreProcessSuccessRate = f;
            } else if (i == 155) {
                this.mVQScoreProcessAverageCostTime = f;
            } else if (i == 172) {
                this.mSharpenSuccessRate = f;
            } else if (i != 173) {
                Handler handler = this.mRenderHandler;
                if (handler == null) {
                    return;
                }
                Message messageObtainMessage = handler.obtainMessage(35);
                messageObtainMessage.obj = this;
                messageObtainMessage.arg1 = i;
                Bundle bundle = new Bundle();
                bundle.putFloat(TextureRenderKeys.KEY_IS_FLOAT_VALUE, f);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            } else {
                this.mSharpenCostTime = f;
            }
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "set TEXTURE_OPTION_SET_OVERLAY_RATIO ratio:" + f);
        Message messageObtainMessage2 = this.mRenderHandler.obtainMessage(27);
        messageObtainMessage2.obj = this;
        Bundle bundle2 = new Bundle();
        bundle2.putFloat(TextureRenderKeys.OVERLAY_RATIO, f);
        messageObtainMessage2.setData(bundle2);
        messageObtainMessage2.sendToTarget();
    }

    @TargetApi(19)
    public VideoSurfaceTexture(ITexture iTexture, boolean z, Handler handler, TextureRenderer textureRenderer) {
        super(iTexture.lock(), z);
        this.mIsRelease = false;
        this.mIsPaused = false;
        this.mIsMakeCurrent = false;
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        this.mViewportWidth = 0;
        this.mViewportHeight = 0;
        this.mRenderSurface = null;
        this.mUpdateSurface = null;
        this.mOffScreenSurface = null;
        this.mReleaseOffScreenSurfaceFinish = false;
        this.mSerial = 0;
        this.mIsPreRender = false;
        this.mIgnoreSRResCheck = false;
        this.mStartPlayTimeNanos = -1L;
        this.mDropCount = 0;
        this.mSyncMsg = new Message();
        this.mTexType = -1;
        this.mSyncUpdateSurface = 0;
        this.mConfig = new EffectConfig(-1);
        this.mTextureQueue = new LinkedList<>();
        this.mUsingEffect = new HashMap<>();
        this.mSaveFrameCount = 0;
        this.mSaveFrameBundle = new Bundle();
        this.mState = 3;
        this.mFrameMetaData = new ArrayList();
        this.mFrameReady = false;
        this.mFrameCount = 0;
        this.mAccumulatedPlayingTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mLastFrameTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mFPS = 0.0f;
        this.mCurrentEffectStartTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mCurrentEffectProcessDepth = 0;
        this.mPerEffectFrameCount = new HashMap<>();
        this.mPerEffectAccumulatedTime = new HashMap<>();
        this.mPerEffectAverageTime = new HashMap<>();
        this.mEffectChainStartTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mEffectChainAccumulatedTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mEffectChainFrameCount = 0;
        this.mEffectChainAverageTime = 0.0f;
        this.mTrackingErrorCode = new HashMap<>();
        this.mTrackingErrorMsg = new HashMap<>();
        this.mSRProcessSuccessRate = Float.MIN_VALUE;
        this.mSRProcessAverageCostTime = Float.MIN_VALUE;
        this.mSharpenCostTime = Float.MIN_VALUE;
        this.mSharpenSuccessRate = Float.MIN_VALUE;
        this.mStaticMetadata = null;
        this.mFreezeDirector = 0;
        this.mEnableExtraSurfaceRenderCallback = 0;
        this.mFrameCallback = null;
        this.mFrameCallbackBundle = null;
        this.mEnableUseEglDummySurface = 0;
        this.mNotKeepLastParams = 0;
        this.mDoMirrorFirst = 0;
        this.mNativeWindow = null;
        this.mEnableNativeWindow = 0;
        this.mSRProcessScaleType = -1;
        this.mLayoutMode = 1;
        this.mLayoutRatio = 0.5f;
        this.mRotationType = 0;
        this.mIsMirrorHorizontal = 0;
        this.mIsMirrorVertical = 0;
        this.mRenderWhenSizeChange = 0;
        this.mExtraRenderCropParamsBundleMap = null;
        this.mMainRenderCropParamsBundle = null;
        this.mSyncSetVsync = 0;
        this.mForbidReuseVideoSurfaceTexture = 0;
        this.mHDRType = 0;
        this.mBitDepth = 8;
        this.mRoiSRParamsBundle = null;
        this.mHeadposeCallbackIntegral = 1;
        this.mFrameCallbackInRenderThread = 0;
        this.mVQScoreProcessSuccessRate = -1.0f;
        this.mVQScoreProcessAverageCostTime = -1.0f;
        this.mOpenVQScore = 0;
        this.mVQScoreBundle = null;
        this.mEffectTexture = null;
        this.mFrameProducer = null;
        this.mHardwareBufferObject = new Object();
        this.mHardwareBuffer = null;
        this.mHardwareBufferTexture = null;
        this.mRect = null;
        this.mLastComeFrameType = 0;
        this.mDataSpace = -1;
        this.mSRProcessParamter = null;
        this.mEnableResetCropParamsInRender = 0;
        this.mCheckGeomeCount = 0;
        this.mNeedCheckGeome = false;
        this.mEnableGlBlitToScreen = 0;
        this.mFrameCountReceived = 0;
        this.mFirstFrameRendered = false;
        this.mSkipFilterCallGlFinish = 0;
        this.mSkipFiliterCallGlClear = 0;
        String logTag = TextureRenderLog.getLogTag(this);
        this.TAG = logTag;
        this.mEventLogger = new TextureRenderEventLogger(logTag);
        iTexture.addRef();
        this.mTextureId = iTexture;
        iTexture.unlock();
        internalConstruct(handler);
        this.mExtraSurfaceMap = new HashMap<>();
        this.mTextureRenderer = textureRenderer;
    }

    public void setOption(int i, Object obj) {
        if (i != 118) {
            if (i != 136) {
                return;
            }
            this.mStaticMetadata = (List) obj;
            return;
        }
        if (this.mRenderHandler == null) {
            return;
        }
        try {
            Object obj2 = new Object();
            ArrayList arrayList = new ArrayList();
            arrayList.add(obj2);
            arrayList.add(obj);
            Message messageObtainMessage = this.mRenderHandler.obtainMessage(41);
            messageObtainMessage.obj = arrayList;
            messageObtainMessage.arg1 = 118;
            synchronized (obj2) {
                try {
                    this.mRenderHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
                    try {
                        obj2.wait(1000L);
                        TextureRenderLog.i(this.mTexType, this.TAG, "update background texture OK");
                    } catch (InterruptedException unused) {
                        throw new RuntimeException(this.TAG + " update background texture timeout");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused2) {
        }
    }

    public void setOption(int i, int i2, int i3) {
        HashMap<Integer, Integer> map;
        if (i == 19) {
            if (i2 < 0) {
                return;
            }
            this.mUsingEffect.put(Integer.valueOf(i2), Integer.valueOf(i3));
        } else if (i == 126 && (map = this.mTrackingErrorCode) != null) {
            map.put(Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    public void setOption(int i, int i2, String str) {
        HashMap<Integer, String> map;
        if (i == 127 && (map = this.mTrackingErrorMsg) != null) {
            map.put(Integer.valueOf(i2), str);
        }
    }
}
