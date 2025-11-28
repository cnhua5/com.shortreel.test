package com.ss.texturerender.effect;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.os.Bundle;
import com.ss.texturerender.DeviceManager;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoOCLSRBaseWrapper;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.base.EGLRuntime;
import java.lang.ref.WeakReference;

@TargetApi(18)
/* loaded from: classes3.dex */
public class VideoOCLSREffect extends AbsEffect {
    private static int useShareEglContextAsyncInitSRStatusInitFail = -3;
    private static int useShareEglContextAsyncInitSRStatusInitSuccess = 0;
    private static int useShareEglContextAsyncInitSRStatusIniting = -2;
    private static int useShareEglContextAsyncInitSRStatusUnknow = -1;
    private EGLRuntime eglRuntime;
    private boolean mAsyncInit;
    private int mBackend;
    private int mDisableReInit;
    private boolean mEnableBmf;
    private boolean mIsMaliSync;
    private String mLibPath;
    private int mMaxHeight;
    private int mMaxWidth;
    private VideoOCLSRBaseWrapper mOclSr;
    private int mPoolSize;
    private float mProcessAverageCostTime;
    private int mProcessSuccess;
    private float mProcessSuccessFrame;
    private float mProcessSumCostTime;
    private float mProcessSumFrame;
    private int mReleaseMaxTryCount;
    private float[] mSTMatrix;
    private int mScaleType;
    private volatile EGLConfig mSharedEglConfig;
    private volatile EGLContext mSharedEglContext;
    private Bundle mSrProParamter;
    private int mSuperAlgType;
    private boolean mUseShareEglContextAsyncInitSR;
    private volatile int mUseShareEglContextAsyncInitSRStatus;
    private boolean useGLSr;

    public VideoOCLSREffect(int i) {
        this(i, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0345 A[PHI: r7
  0x0345: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v8 java.lang.String) binds: [B:133:0x027e, B:172:0x0344] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int _init(android.os.Bundle r31) {
        /*
            Method dump skipped, instructions count: 1119
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.VideoOCLSREffect._init(android.os.Bundle):int");
    }

    private EffectTexture originTex(EffectTexture effectTexture) {
        this.mSurfaceTexture.setOption(6, 0);
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public Object getOption(Bundle bundle) {
        Float fValueOf = Float.valueOf(2.0f);
        int i = bundle.getInt("action");
        if (i == 175) {
            int i2 = this.mScaleType;
            return i2 == 0 ? fValueOf : i2 == 1 ? Float.valueOf(1.5f) : i2 == 2 ? fValueOf : i2 == 4 ? Float.valueOf(1.1f) : i2 == 8 ? Float.valueOf(1.2f) : i2 == 16 ? Float.valueOf(1.3f) : i2 == 32 ? Float.valueOf(1.4f) : Float.valueOf(1.0f);
        }
        if (i != 178) {
            return null;
        }
        return Integer.valueOf(this.mSuperAlgType);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(final Bundle bundle) {
        super.init(bundle);
        if (this.mUseShareEglContextAsyncInitSR && this.mUseShareEglContextAsyncInitSRStatus != useShareEglContextAsyncInitSRStatusIniting) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.getEventLogger().setSRAsyncInitWithSharedContext(1);
            }
            int i = bundle.getInt(TextureRenderKeys.KEY_SR_ALG_TYPE);
            int i2 = bundle.getInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE);
            boolean z = bundle.getBoolean(TextureRenderKeys.KEY_SR_IS_MALI_SYNC, true);
            boolean z2 = bundle.getInt(TextureRenderKeys.KEY_IS_ENABLE_BMF) != 0;
            int i3 = bundle.getInt(TextureRenderKeys.KEY_SR_BMF_BACKEND);
            int i4 = bundle.getInt(TextureRenderKeys.KEY_BMF_SCALE_TYPE);
            int i5 = bundle.getInt("pool_size");
            boolean z3 = (i == 18 || i == 21 || i == 23 || i == 26) && (bundle.getInt(TextureRenderKeys.KEY_IS_USE_BMF_COMPONENT) != 0);
            if (this.mOclSr == null || this.mSuperAlgType != i || this.mInTextureTarget != i2 || this.mIsMaliSync != z || z2 != this.mEnableBmf || this.mBackend != i3 || this.mScaleType != i4 || this.mPoolSize != i5 || this.mAsyncInit != z3) {
                this.mUseShareEglContextAsyncInitSRStatus = useShareEglContextAsyncInitSRStatusIniting;
                if (this.eglRuntime == null) {
                    this.eglRuntime = new EGLRuntime(this.mTexType, null, this.mSharedEglContext, this.mSharedEglConfig);
                }
                final WeakReference weakReference = new WeakReference(this);
                new Thread(new Runnable() { // from class: com.ss.texturerender.effect.VideoOCLSREffect.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoOCLSREffect videoOCLSREffect = (VideoOCLSREffect) weakReference.get();
                        if (videoOCLSREffect == null) {
                            return;
                        }
                        int iInitEGL = videoOCLSREffect.eglRuntime.initEGL();
                        if (iInitEGL == 0) {
                            iInitEGL = videoOCLSREffect._init(bundle);
                        }
                        if (videoOCLSREffect.eglRuntime != null) {
                            videoOCLSREffect.eglRuntime.deinitEGL();
                            videoOCLSREffect.eglRuntime = null;
                        }
                        if (iInitEGL == 0) {
                            videoOCLSREffect.mUseShareEglContextAsyncInitSRStatus = VideoOCLSREffect.useShareEglContextAsyncInitSRStatusInitSuccess;
                            return;
                        }
                        if (videoOCLSREffect.mOclSr != null) {
                            videoOCLSREffect.mOclSr.ReleaseVideoOclSr();
                            videoOCLSREffect.mOclSr = null;
                        }
                        videoOCLSREffect.mUseShareEglContextAsyncInitSRStatus = VideoOCLSREffect.useShareEglContextAsyncInitSRStatusInitFail;
                    }
                }).start();
            }
        } else if (!this.mUseShareEglContextAsyncInitSR) {
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.getEventLogger().setSRAsyncInitWithSharedContext(0);
            }
            return _init(bundle);
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e7  */
    @Override // com.ss.texturerender.effect.AbsEffect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ss.texturerender.effect.EffectTexture process(com.ss.texturerender.effect.EffectTexture r27, com.ss.texturerender.effect.FrameBuffer r28) {
        /*
            Method dump skipped, instructions count: 1005
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.VideoOCLSREffect.process(com.ss.texturerender.effect.EffectTexture, com.ss.texturerender.effect.FrameBuffer):com.ss.texturerender.effect.EffectTexture");
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() throws InterruptedException {
        if (this.mUseShareEglContextAsyncInitSR && this.mUseShareEglContextAsyncInitSRStatus == useShareEglContextAsyncInitSRStatusIniting) {
            int i = 0;
            while (true) {
                if (i >= this.mReleaseMaxTryCount) {
                    break;
                }
                if (this.mUseShareEglContextAsyncInitSRStatus == useShareEglContextAsyncInitSRStatusIniting) {
                    try {
                        Thread.sleep(1L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "fatal bmf sr release");
                    }
                    i++;
                } else if (this.mOclSr != null) {
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release video sr");
                    this.mOclSr.ReleaseVideoOclSr();
                    this.mOclSr = null;
                }
            }
        } else if (this.mOclSr != null) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release video sr");
            this.mOclSr.ReleaseVideoOclSr();
            this.mOclSr = null;
        }
        return super.release();
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setEGLShareContext(EGLContext eGLContext) {
        this.mSharedEglContext = eGLContext;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setShareEGLShareConfig(EGLConfig eGLConfig) {
        this.mSharedEglConfig = eGLConfig;
    }

    public boolean supportProcessResolution(int i, int i2) {
        int[] rect;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return false;
        }
        if (this.mDoClip && (rect = videoSurfaceTexture.getRect()) != null && rect.length == 4) {
            i = rect[2];
            i2 = rect[3];
        }
        if (this.mMaxWidth > 0 && this.mMaxHeight > 0) {
            int iMax = Math.max(i, i2);
            int iMin = Math.min(i, i2);
            int iMax2 = Math.max(this.mMaxWidth, this.mMaxHeight);
            int iMin2 = Math.min(this.mMaxWidth, this.mMaxHeight);
            if (iMax > iMax2 || iMin > iMin2) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "width:" + i + " height:" + i2 + " out of range:[" + this.mMaxWidth + "," + this.mMaxHeight + "]");
                return false;
            }
        }
        return this.mSurfaceTexture.supportProcessResolution(i, i2);
    }

    public VideoOCLSREffect(int i, boolean z) {
        super(i, 5);
        this.mSuperAlgType = -1;
        this.mIsMaliSync = true;
        this.mSTMatrix = new float[16];
        this.mProcessSuccess = Integer.MIN_VALUE;
        this.mEnableBmf = false;
        this.useGLSr = false;
        this.mBackend = 0;
        this.mScaleType = 0;
        this.mPoolSize = 0;
        this.mLibPath = "";
        this.mProcessAverageCostTime = 0.0f;
        this.mProcessSumCostTime = 0.0f;
        this.mProcessSumFrame = 0.0f;
        this.mProcessSuccessFrame = 0.0f;
        this.mSrProParamter = null;
        this.mAsyncInit = false;
        this.mDisableReInit = 0;
        this.mSharedEglContext = EGL14.EGL_NO_CONTEXT;
        this.mSharedEglConfig = null;
        this.mUseShareEglContextAsyncInitSR = false;
        this.eglRuntime = null;
        this.mUseShareEglContextAsyncInitSRStatus = useShareEglContextAsyncInitSRStatusUnknow;
        this.mReleaseMaxTryCount = 10;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new VideoOCLSREffect asyncInit:" + z);
        if (DeviceManager.isVRDevice()) {
            this.useGLSr = true;
        }
        this.mOrder = 5;
        this.mIsSupportOes = 1;
        this.mUseShareEglContextAsyncInitSR = z;
    }
}
