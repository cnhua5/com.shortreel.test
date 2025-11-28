package com.ss.texturerender.effect;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.os.Bundle;
import android.os.SystemClock;
import com.ss.texturerender.SharpenBaseWrapper;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.base.EGLRuntime;
import com.ss.texturerender.math.ColorConversion;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;

@TargetApi(18)
/* loaded from: classes3.dex */
public class AdaptiveSharpenEffect extends AbsEffect {
    private static int useShareEglContextAsyncInitSharpenStatusInitFail = -3;
    private static int useShareEglContextAsyncInitSharpenStatusInitSuccess = 0;
    private static int useShareEglContextAsyncInitSharpenStatusIniting = -2;
    private static int useShareEglContextAsyncInitSharpenStatusUnknow = -1;
    private EGLRuntime eglRuntime;
    private boolean mAdaptive;
    private int mAlgType;
    private float mAmount;
    private float[] mCm;
    private float[] mCo;
    private int mDiffImgSmoothEnable;
    private boolean mDynamicAdjustSharpenParam;
    private float mEdgeWeightGamma;
    private boolean mEnableBMF;
    private float mG0;
    private boolean mInitSharpenError;
    boolean mIsUseBmfComponent;
    private float mLcWtThr;
    private int mMaxHeight;
    private int mMaxWidth;
    private float mOverRatio;
    private float mOvrt;
    private int mPowerLevel;
    private float mProcessAverageCostTime;
    private int mProcessSuccess;
    private float mProcessSuccessFrame;
    private float mProcessSumCostTime;
    private float mProcessSumFrame;
    private int mReleaseMaxTryCount;
    private float[] mSTMatrix;
    private int mSceneMode;
    private volatile EGLConfig mSharedEglConfig;
    private volatile EGLContext mSharedEglContext;
    private float mThr;
    private boolean mUseShareEglContextAsyncInit;
    private volatile int mUseShareEglContextAsyncInitStatus;
    private SharpenBaseWrapper mWrapper;
    private float mWt;

    public AdaptiveSharpenEffect(int i) {
        super(i, 1);
        this.mMaxWidth = 1920;
        this.mMaxHeight = MediaPlayer.MEDIA_PLAYER_OPTION_CERT_VERIFY_DETAIL;
        this.mPowerLevel = 0;
        this.mSceneMode = 0;
        this.mAmount = -1.0f;
        this.mOverRatio = -1.0f;
        this.mEdgeWeightGamma = -1.0f;
        this.mDiffImgSmoothEnable = -1;
        this.mProcessSuccess = Integer.MIN_VALUE;
        this.mEnableBMF = false;
        this.mCm = new float[0];
        this.mCo = new float[0];
        this.mAlgType = 0;
        this.mIsUseBmfComponent = false;
        this.mWt = 0.0f;
        this.mThr = 0.0f;
        this.mOvrt = 0.0f;
        this.mAdaptive = false;
        this.mG0 = 0.0f;
        this.mLcWtThr = 0.0f;
        this.mDynamicAdjustSharpenParam = false;
        this.mProcessSumFrame = 0.0f;
        this.mProcessSuccessFrame = 0.0f;
        this.mProcessSumCostTime = 0.0f;
        this.mProcessAverageCostTime = 0.0f;
        this.mSharedEglContext = EGL14.EGL_NO_CONTEXT;
        this.mSharedEglConfig = null;
        this.mUseShareEglContextAsyncInit = false;
        this.eglRuntime = null;
        this.mUseShareEglContextAsyncInitStatus = useShareEglContextAsyncInitSharpenStatusUnknow;
        this.mReleaseMaxTryCount = 10;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new AdaptiveSharpenEffect");
        this.mOrder = 10;
        this.mIsSupportOes = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int _init(Bundle bundle) {
        int i;
        boolean z = bundle.getInt(TextureRenderKeys.KEY_IS_ENABLE_BMF) == 1;
        int i2 = bundle.getInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE);
        int i3 = bundle.getInt(TextureRenderKeys.KEY_IS_BMF_SHARPEN_ALG_TYPE, 0);
        boolean z2 = bundle.getInt(TextureRenderKeys.KEY_IS_USE_BMF_COMPONENT) != 0;
        float f = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_WEIGHT_THRESHOLD);
        float f2 = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_GLOBAL_THRESHOLD);
        float f3 = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_OVERFLOW_RATIO);
        boolean z3 = bundle.getInt(TextureRenderKeys.KEY_IS_BMF_SHARPEN_ENABLE_ADAPTIVE) == 1;
        float f4 = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_INITIAL_WEIGHT);
        float f5 = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_LOW_WEIGHT_THRESHOLD);
        this.mDynamicAdjustSharpenParam = bundle.getInt(TextureRenderKeys.KEY_IS_DYNAMIC_ADJUST_SHARPEN_PARAM) == 1;
        if ((this.mPowerLevel != bundle.getInt(TextureRenderKeys.KEY_IS_POWER_LEVEL) || this.mInTextureTarget != i2 || this.mEnableBMF != z || i3 != this.mAlgType || this.mIsUseBmfComponent != z2) && this.mWrapper != null) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release prev sharpen instance");
            this.mWrapper.ReleaseAdaptiveSharpen();
            this.mWrapper = null;
        }
        this.mEnableBMF = z;
        this.mAlgType = i3;
        this.mIsUseBmfComponent = z2;
        this.mWt = f;
        this.mThr = f2;
        this.mOvrt = f3;
        this.mAdaptive = z3;
        this.mG0 = f4;
        this.mLcWtThr = f5;
        this.mProcessSumCostTime = 0.0f;
        this.mProcessAverageCostTime = 0.0f;
        this.mProcessSumFrame = 0.0f;
        this.mProcessSuccessFrame = 0.0f;
        if (this.mWrapper == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.mEnableBMF) {
                this.mInTextureTarget = i2;
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init sharpen mInTextureTarget: " + this.mInTextureTarget);
                if (this.mInTextureTarget == 36197 && this.mSTMatrix == null) {
                    this.mSTMatrix = new float[16];
                }
                this.mMaxWidth = bundle.getInt(TextureRenderKeys.KEY_IS_MAX_WIDTH);
                this.mMaxHeight = bundle.getInt(TextureRenderKeys.KEY_IS_MAX_HEIGHT);
                int i4 = bundle.getInt(TextureRenderKeys.KEY_IS_BMF_SHARPEN_ALG_TYPE);
                int i5 = bundle.getInt("pool_size");
                String string = bundle.getString(TextureRenderKeys.KEY_IS_BMF_SHARPEN_PROGRAME_CACHE_DIR, "");
                if (this.mIsUseBmfComponent) {
                    this.mWrapper = new BMFAdaptiveSharpenDirectInvokeWrapper(this.mTexType);
                } else {
                    this.mWrapper = new BMFAdaptiveSharpenWrapper(this.mTexType);
                }
                int iInitAdaptiveSharpen = this.mWrapper.InitAdaptiveSharpen(i4, this.mMaxWidth, this.mMaxHeight, i5, string, f, f2, f3, z3, f4, f5);
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init sharpen, algType: " + i4);
                i = iInitAdaptiveSharpen;
            } else {
                this.mInTextureTarget = i2;
                if (i2 == 36197 && this.mSTMatrix == null) {
                    this.mSTMatrix = new float[16];
                }
                this.mMaxWidth = bundle.getInt(TextureRenderKeys.KEY_IS_MAX_WIDTH);
                this.mMaxHeight = bundle.getInt(TextureRenderKeys.KEY_IS_MAX_HEIGHT);
                this.mPowerLevel = bundle.getInt(TextureRenderKeys.KEY_IS_POWER_LEVEL);
                AdaptiveSharpenWrapper adaptiveSharpenWrapper = new AdaptiveSharpenWrapper(this.mTexType);
                this.mWrapper = adaptiveSharpenWrapper;
                i = adaptiveSharpenWrapper.InitAdaptiveSharpen(this.mInTextureTarget == 36197, this.mMaxWidth, this.mMaxHeight, this.mPowerLevel) ? 0 : -1;
            }
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init sharpen, ret:" + i + ",cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        } else {
            i = 0;
        }
        if (i != 0) {
            this.mInitSharpenError = true;
            this.mWrapper.ReleaseAdaptiveSharpen();
            this.mWrapper = null;
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.notifyInitError(3, this.mEffectType, "init sharpen fail, release");
            }
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init sharpen fail, release");
        }
        return i;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int getIntOption(int i) {
        switch (i) {
            case 10001:
                return this.mMaxWidth;
            case 10002:
                return this.mMaxHeight;
            case 10003:
                return this.mPowerLevel;
            case 10004:
                return this.mInTextureTarget;
            default:
                return super.getIntOption(i);
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(final Bundle bundle) {
        super.init(bundle);
        if (this.mUseShareEglContextAsyncInit && this.mUseShareEglContextAsyncInitStatus != useShareEglContextAsyncInitSharpenStatusIniting) {
            boolean z = bundle.getInt(TextureRenderKeys.KEY_IS_ENABLE_BMF) == 1;
            int i = bundle.getInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE);
            int i2 = bundle.getInt(TextureRenderKeys.KEY_IS_BMF_SHARPEN_ALG_TYPE, 0);
            boolean z2 = bundle.getInt(TextureRenderKeys.KEY_IS_USE_BMF_COMPONENT) != 0;
            this.mDynamicAdjustSharpenParam = bundle.getInt(TextureRenderKeys.KEY_IS_DYNAMIC_ADJUST_SHARPEN_PARAM) == 1;
            if (this.mWrapper == null || this.mPowerLevel != bundle.getInt(TextureRenderKeys.KEY_IS_POWER_LEVEL) || this.mInTextureTarget != i || this.mEnableBMF != z || i2 != this.mAlgType || this.mIsUseBmfComponent != z2) {
                this.mUseShareEglContextAsyncInitStatus = useShareEglContextAsyncInitSharpenStatusIniting;
                if (this.eglRuntime == null) {
                    this.eglRuntime = new EGLRuntime(this.mTexType, null, this.mSharedEglContext, this.mSharedEglConfig);
                }
                final WeakReference weakReference = new WeakReference(this);
                new Thread(new Runnable() { // from class: com.ss.texturerender.effect.AdaptiveSharpenEffect.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AdaptiveSharpenEffect adaptiveSharpenEffect = (AdaptiveSharpenEffect) weakReference.get();
                        if (adaptiveSharpenEffect == null) {
                            return;
                        }
                        int iInitEGL = adaptiveSharpenEffect.eglRuntime.initEGL();
                        if (iInitEGL == 0) {
                            iInitEGL = adaptiveSharpenEffect._init(bundle);
                        }
                        if (adaptiveSharpenEffect.eglRuntime != null) {
                            adaptiveSharpenEffect.eglRuntime.deinitEGL();
                            adaptiveSharpenEffect.eglRuntime = null;
                        }
                        if (iInitEGL == 0) {
                            adaptiveSharpenEffect.mUseShareEglContextAsyncInitStatus = AdaptiveSharpenEffect.useShareEglContextAsyncInitSharpenStatusInitSuccess;
                            return;
                        }
                        adaptiveSharpenEffect.mUseShareEglContextAsyncInitStatus = AdaptiveSharpenEffect.useShareEglContextAsyncInitSharpenStatusInitFail;
                        if (adaptiveSharpenEffect.mWrapper != null) {
                            adaptiveSharpenEffect.mWrapper.ReleaseAdaptiveSharpen();
                            adaptiveSharpenEffect.mWrapper = null;
                        }
                    }
                }).start();
            }
        } else if (!this.mUseShareEglContextAsyncInit) {
            return _init(bundle);
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        VideoSurfaceTexture videoSurfaceTexture;
        int iAdaptiveSharpenProcess;
        int iAdaptiveSharpenOesProcess;
        if ((this.mUseShareEglContextAsyncInit && this.mUseShareEglContextAsyncInitStatus != useShareEglContextAsyncInitSharpenStatusInitSuccess) || (videoSurfaceTexture = this.mSurfaceTexture) == null) {
            return effectTexture;
        }
        if (this.mWrapper == null) {
            if (this.mInitSharpenError) {
                if (videoSurfaceTexture != null) {
                    videoSurfaceTexture.notifyError(4, this.mEffectType, "");
                }
                this.mInitSharpenError = false;
            }
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "sharpen empty");
            this.mSurfaceTexture.setOption(15, 0);
            return effectTexture;
        }
        int width = effectTexture.getWidth();
        int height = effectTexture.getHeight();
        if (!supportProcessResolution(width, height)) {
            return effectTexture;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mSurfaceTexture.currentEffectProcessBegin(this.mEffectType);
        if (this.mSurfaceTexture.getIntOption(16, -1) == 1) {
            if (this.mEnableBMF) {
                if (this.mInTextureTarget == 36197) {
                    this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
                    ColorConversion yUV2RGBMatrix = this.mSurfaceTexture.getYUV2RGBMatrix(effectTexture);
                    boolean z = yUV2RGBMatrix != null;
                    if (this.mIsUseBmfComponent && this.mDynamicAdjustSharpenParam && this.mAlgType >= 3) {
                        iAdaptiveSharpenOesProcess = this.mWrapper.AdaptiveSharpenOesProcess(effectTexture.getTexID(), width, height, z ? yUV2RGBMatrix.matrix : this.mCm, z ? yUV2RGBMatrix.offset : this.mCo, this.mSTMatrix, z, this.mWt, this.mThr, this.mOvrt, this.mAdaptive, this.mG0, this.mLcWtThr);
                    } else {
                        iAdaptiveSharpenOesProcess = this.mWrapper.AdaptiveSharpenOesProcess(effectTexture.getTexID(), width, height, z ? yUV2RGBMatrix.matrix : this.mCm, z ? yUV2RGBMatrix.offset : this.mCo, this.mSTMatrix, z);
                    }
                    iAdaptiveSharpenProcess = iAdaptiveSharpenOesProcess;
                } else {
                    iAdaptiveSharpenProcess = (this.mIsUseBmfComponent && this.mDynamicAdjustSharpenParam && this.mAlgType >= 3) ? this.mWrapper.AdaptiveSharpenProcess(effectTexture.getTexID(), width, height, this.mWt, this.mThr, this.mOvrt, this.mAdaptive, this.mG0, this.mLcWtThr) : this.mWrapper.AdaptiveSharpenProcess(effectTexture.getTexID(), width, height);
                }
            } else if (this.mInTextureTarget == 36197) {
                this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
                iAdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenOesProcess(effectTexture.getTexID(), width, height, this.mSTMatrix, true, this.mSceneMode, this.mAmount, this.mOverRatio, this.mEdgeWeightGamma, this.mDiffImgSmoothEnable);
            } else {
                iAdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenProcess(effectTexture.getTexID(), width, height, true, this.mSceneMode, this.mAmount, this.mOverRatio, this.mEdgeWeightGamma, this.mDiffImgSmoothEnable);
            }
            if (iAdaptiveSharpenProcess == 0) {
                int iGetAdaptiveSharpenOutput = this.mWrapper.GetAdaptiveSharpenOutput();
                if (this.mProcessSuccess != 0) {
                    TextureRenderLog.d(this.mTexType, this.LOG_TAG, "process success,texid:" + iGetAdaptiveSharpenOutput + ",width:" + width + ",height:" + height + ",texTarget:" + this.mInTextureTarget);
                    this.mProcessSuccess = 0;
                }
                this.mSurfaceTexture.setOption(15, 1);
                effectTexture.giveBack();
                this.mSurfaceTexture.currentEffectProcessEnd(this.mEffectType);
                float fElapsedRealtime = this.mProcessSumCostTime + (SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.mProcessSumCostTime = fElapsedRealtime;
                float f = this.mProcessSuccessFrame + 1.0f;
                this.mProcessSuccessFrame = f;
                float f2 = this.mProcessSumFrame + 1.0f;
                this.mProcessSumFrame = f2;
                this.mProcessAverageCostTime = fElapsedRealtime / f;
                this.mSurfaceTexture.setOption(172, f / f2);
                this.mSurfaceTexture.setOption(173, this.mProcessAverageCostTime);
                return new EffectTexture((EffectTextureManager) null, iGetAdaptiveSharpenOutput, width, height, 3553, effectTexture.getRect());
            }
            if (this.mProcessSuccess != -1) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "process error,ret:" + iAdaptiveSharpenProcess + ",width:" + width + ",height:" + height + ",texTarget:" + this.mInTextureTarget);
                this.mProcessSuccess = -1;
            }
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.notifyError(4, this.mEffectType, "");
            }
        }
        float fElapsedRealtime2 = this.mProcessSumCostTime + (SystemClock.elapsedRealtime() - jElapsedRealtime);
        this.mProcessSumCostTime = fElapsedRealtime2;
        float f3 = this.mProcessSumFrame + 1.0f;
        this.mProcessSumFrame = f3;
        float f4 = this.mProcessSuccessFrame;
        this.mProcessAverageCostTime = f4 != 0.0f ? fElapsedRealtime2 / f4 : 0.0f;
        this.mSurfaceTexture.setOption(172, f4 / f3);
        this.mSurfaceTexture.setOption(173, this.mProcessAverageCostTime);
        this.mSurfaceTexture.setOption(15, 0);
        this.mSurfaceTexture.currentEffectProcessEnd(this.mEffectType);
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() throws InterruptedException {
        if (this.mUseShareEglContextAsyncInit && this.mUseShareEglContextAsyncInitStatus == useShareEglContextAsyncInitSharpenStatusIniting) {
            int i = 0;
            while (true) {
                if (i >= this.mReleaseMaxTryCount) {
                    break;
                }
                if (this.mUseShareEglContextAsyncInitStatus == useShareEglContextAsyncInitSharpenStatusIniting) {
                    try {
                        Thread.sleep(1L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "fatal bmf sharpen release");
                    }
                    i++;
                } else if (this.mWrapper != null) {
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release video sharpen");
                    this.mWrapper.ReleaseAdaptiveSharpen();
                    this.mWrapper = null;
                }
            }
        } else {
            SharpenBaseWrapper sharpenBaseWrapper = this.mWrapper;
            if (sharpenBaseWrapper != null) {
                sharpenBaseWrapper.ReleaseAdaptiveSharpen();
                this.mWrapper = null;
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "sharpen released");
            }
        }
        return super.release();
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setEGLShareContext(EGLContext eGLContext) {
        this.mSharedEglContext = eGLContext;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, int i2) {
        if (i == 14) {
            this.mDiffImgSmoothEnable = i2;
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "set DiffImgSmoothEnable:" + i2);
            return;
        }
        if (i != 17) {
            super.setOption(i, i2);
            return;
        }
        this.mSceneMode = i2;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "set SceneMode:" + i2);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setShareEGLShareConfig(EGLConfig eGLConfig) {
        this.mSharedEglConfig = eGLConfig;
    }

    public boolean supportProcessResolution(int i, int i2) {
        if (this.mMaxWidth <= 0 || this.mMaxHeight <= 0) {
            return true;
        }
        int iMax = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        int iMax2 = Math.max(this.mMaxWidth, this.mMaxHeight);
        int iMin2 = Math.min(this.mMaxWidth, this.mMaxHeight);
        if (iMax <= iMax2 && iMin <= iMin2) {
            return true;
        }
        TextureRenderLog.e(this.mTexType, this.LOG_TAG, "width/height out of range");
        return false;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f) {
        switch (i) {
            case 11:
                this.mAmount = f;
                break;
            case 12:
                this.mOverRatio = f;
                break;
            case 13:
                this.mEdgeWeightGamma = f;
                break;
            default:
                super.setOption(i, f);
                break;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "setOption float, key:" + i + ",value:" + f);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle != null && bundle.getInt("action", -1) == 38) {
            this.mWt = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_WEIGHT_THRESHOLD);
            this.mThr = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_GLOBAL_THRESHOLD);
            this.mOvrt = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_OVERFLOW_RATIO);
            this.mAdaptive = bundle.getInt(TextureRenderKeys.KEY_IS_BMF_SHARPEN_ENABLE_ADAPTIVE) == 1;
            this.mG0 = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_INITIAL_WEIGHT);
            this.mLcWtThr = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_LOW_WEIGHT_THRESHOLD);
        }
    }

    public AdaptiveSharpenEffect(int i, boolean z) {
        super(i, 1);
        this.mMaxWidth = 1920;
        this.mMaxHeight = MediaPlayer.MEDIA_PLAYER_OPTION_CERT_VERIFY_DETAIL;
        this.mPowerLevel = 0;
        this.mSceneMode = 0;
        this.mAmount = -1.0f;
        this.mOverRatio = -1.0f;
        this.mEdgeWeightGamma = -1.0f;
        this.mDiffImgSmoothEnable = -1;
        this.mProcessSuccess = Integer.MIN_VALUE;
        this.mEnableBMF = false;
        this.mCm = new float[0];
        this.mCo = new float[0];
        this.mAlgType = 0;
        this.mIsUseBmfComponent = false;
        this.mWt = 0.0f;
        this.mThr = 0.0f;
        this.mOvrt = 0.0f;
        this.mAdaptive = false;
        this.mG0 = 0.0f;
        this.mLcWtThr = 0.0f;
        this.mDynamicAdjustSharpenParam = false;
        this.mProcessSumFrame = 0.0f;
        this.mProcessSuccessFrame = 0.0f;
        this.mProcessSumCostTime = 0.0f;
        this.mProcessAverageCostTime = 0.0f;
        this.mSharedEglContext = EGL14.EGL_NO_CONTEXT;
        this.mSharedEglConfig = null;
        this.mUseShareEglContextAsyncInit = false;
        this.eglRuntime = null;
        this.mUseShareEglContextAsyncInitStatus = useShareEglContextAsyncInitSharpenStatusUnknow;
        this.mReleaseMaxTryCount = 10;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new AdaptiveSharpenEffect asyncInit:" + z);
        this.mOrder = 10;
        this.mIsSupportOes = 1;
        this.mUseShareEglContextAsyncInit = false;
    }
}
