package com.ss.texturerender.effect;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bmf_mods_lite_api.AesBoostApi;
import com.bytedance.bmf_mods_lite_api.bean.AesBoostConfig;
import com.bytedance.bmf_mods_lite_api.callback.AesBoostInitCallback;
import com.bytedance.bmf_mods_lite_api.exception.BmfException;
import com.ss.texturerender.TextureRenderHelper;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.effect.EffectTexture;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class GLAesBoostFilter extends AbsEffect {
    private static final String AES_BOOST_CLASS_NAME = "com.bytedance.bmf_mods_lite.AesBoost";
    private final int STATUS_ERROR;
    private final int STATUS_INITIALIZED;
    private final int STATUS_RELEASED;
    private final int STATUS_RUNNING;
    private AesBoostConfig mAesBoostConfig;
    private AesBoostApi mAesBoostObject;
    private int mAlgType;
    private float mAlpha;
    private int mFadeInThreshold;
    private int mFrameCount;
    private int mGroupId;
    private int mInterval;
    private int mMaxHeight;
    private int mMaxWidth;
    private boolean mNewVideo;
    private int mPoolSize;
    private float[] mSTMatrix;
    private final AtomicInteger mStatus;

    public static class MyAesBoostInitCallback implements AesBoostInitCallback {
        private final String TAG;
        private final WeakReference<GLAesBoostFilter> mFilterRef;
        private final int mTexType;

        public MyAesBoostInitCallback(String str, int i, GLAesBoostFilter gLAesBoostFilter) {
            this.TAG = str;
            this.mTexType = i;
            this.mFilterRef = new WeakReference<>(gLAesBoostFilter);
        }

        public void onInitResult(int i) {
            TextureRenderLog.i(this.mTexType, this.TAG, "onInit status = " + i);
            GLAesBoostFilter gLAesBoostFilter = this.mFilterRef.get();
            if (gLAesBoostFilter == null) {
                TextureRenderLog.w(this.mTexType, this.TAG, "onInit but no instance");
                return;
            }
            if (i == 0) {
                gLAesBoostFilter.mStatus.compareAndSet(1, 2);
                return;
            }
            gLAesBoostFilter.mStatus.compareAndSet(1, -1);
            VideoSurfaceTexture videoSurfaceTexture = gLAesBoostFilter.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.notifyInitError(6, gLAesBoostFilter.mEffectType, "onInit failed = " + i);
            }
        }
    }

    public GLAesBoostFilter(int i) {
        super(i, 28);
        this.mSTMatrix = new float[16];
        this.mNewVideo = true;
        this.mInterval = -1;
        this.mGroupId = -1;
        this.mAlpha = 1.0f;
        this.STATUS_ERROR = -1;
        this.STATUS_RELEASED = 0;
        this.STATUS_INITIALIZED = 1;
        this.STATUS_RUNNING = 2;
        this.mStatus = new AtomicInteger(0);
    }

    private boolean checkNeedReInit(Bundle bundle) {
        if (bundle == null) {
            return true;
        }
        int i = bundle.getInt(TextureRenderKeys.KEY_IS_AES_BOOST_ALG_TYPE, 0);
        int i2 = bundle.getInt(TextureRenderKeys.KEY_IS_AES_BOOST_MAX_WIDTH, 0);
        int i3 = bundle.getInt(TextureRenderKeys.KEY_IS_AES_BOOST_MAX_HEIGHT, 0);
        int i4 = bundle.getInt(TextureRenderKeys.KEY_IS_AES_BOOST_POOL_SIZE, 2);
        if (this.mAlgType != i || this.mMaxWidth != i2 || this.mMaxHeight != i3 || this.mPoolSize != i4) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "params changed");
            return true;
        }
        if (this.mAesBoostConfig == null) {
            return true;
        }
        if (!bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_MODEL_NAME_PREFIX, "").equals(this.mAesBoostConfig.getModelNamePrefix())) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "modelNamePrefix changed");
            return true;
        }
        if (Arrays.equals(this.mAesBoostConfig.getGroupIds(), bundle.getIntArray(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_GROUP_IDS))) {
            return false;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "groupIds changed");
        return true;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        if (!this.mStatus.compareAndSet(0, 1)) {
            if (this.mStatus.get() != -1 && !checkNeedReInit(bundle)) {
                setOption(bundle);
                return 0;
            }
            release();
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "reInit");
            this.mStatus.set(1);
        }
        try {
            this.mAesBoostObject = (AesBoostApi) TextureRenderHelper.getClzUsingPluginLoader(1, AES_BOOST_CLASS_NAME).getConstructor(Context.class).newInstance(TextureRenderManager.getManager().getContext());
            this.mAlgType = bundle.getInt(TextureRenderKeys.KEY_IS_AES_BOOST_ALG_TYPE, 0);
            this.mMaxWidth = bundle.getInt(TextureRenderKeys.KEY_IS_AES_BOOST_MAX_WIDTH, 0);
            this.mMaxHeight = bundle.getInt(TextureRenderKeys.KEY_IS_AES_BOOST_MAX_HEIGHT, 0);
            this.mPoolSize = bundle.getInt(TextureRenderKeys.KEY_IS_AES_BOOST_POOL_SIZE, 2);
            String string = bundle.getString(TextureRenderKeys.KEY_IS_AES_BOOST_LICENSE_MODULE_NAME, "");
            String string2 = bundle.getString(TextureRenderKeys.KEY_IS_AES_BOOST_PROGRAM_CACHE_DIR, "");
            try {
                AesBoostConfig.Builder builder = new AesBoostConfig.Builder();
                String string3 = bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_HOST, "");
                String string4 = bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_ACCESSKEY, "");
                if (!TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
                    builder.setHostAndAccessKey(string3, string4);
                }
                String string5 = bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_MODEL_NAME_PREFIX, "");
                if (!TextUtils.isEmpty(string5)) {
                    builder.setModelNamePrefix(string5);
                }
                int[] intArray = bundle.getIntArray(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_GROUP_IDS);
                if (intArray != null && intArray.length >= 1) {
                    builder.setGroupIds(intArray);
                }
                String string6 = bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_APP_ID, "");
                if (!TextUtils.isEmpty(string6)) {
                    builder.setAppId(string6);
                }
                String string7 = bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_DEVIECEID, "");
                if (!TextUtils.isEmpty(string7)) {
                    builder.setDeviceId(string7);
                }
                String string8 = bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_APP_VERSION, "");
                if (!TextUtils.isEmpty(string8)) {
                    builder.setAppVersion(string8);
                }
                String string9 = bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_PLATFORMSDK_VERSION, "");
                if (!TextUtils.isEmpty(string9)) {
                    builder.setPlatformSdkVersion(string9);
                }
                this.mAesBoostConfig = builder.build();
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "algType = " + this.mAlgType + ", maxWidth = " + this.mMaxWidth + ", maxHeight = " + this.mMaxHeight + ", poolSize = " + this.mPoolSize + ", config = " + this.mAesBoostConfig);
                int iInit = this.mAesBoostObject.Init(this.mAlgType, this.mMaxWidth, this.mMaxHeight, this.mPoolSize, string, string2, this.mAesBoostConfig, new MyAesBoostInitCallback(this.LOG_TAG, this.mTexType, this));
                if (iInit >= 0) {
                    setOption(bundle);
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init success = " + iInit);
                    return 0;
                }
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "init failed = " + iInit);
                VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                if (videoSurfaceTexture != null) {
                    videoSurfaceTexture.notifyInitError(6, this.mEffectType, "init failed");
                }
                this.mStatus.set(-1);
                return -1;
            } catch (BmfException e) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "build config exp = " + e);
                VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
                if (videoSurfaceTexture2 != null) {
                    videoSurfaceTexture2.notifyInitError(6, this.mEffectType, "build config failed");
                }
                this.mStatus.set(-1);
                return -1;
            }
        } catch (Exception e2) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "newInstance exp = " + e2);
            VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
            if (videoSurfaceTexture3 != null) {
                videoSurfaceTexture3.notifyInitError(10, this.mEffectType, "new instance failed");
            }
            this.mAesBoostObject = null;
            this.mStatus.set(-1);
            return -1;
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int iProcessTextureMix;
        if (this.mStatus.get() != 2) {
            return effectTexture;
        }
        if (this.mInterval < 0 || this.mGroupId < 0) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "invalid interval = " + this.mInterval + ", groupId = " + this.mGroupId);
            return effectTexture;
        }
        int width = effectTexture.getWidth();
        int height = effectTexture.getHeight();
        int texID = effectTexture.getTexID();
        int texTarget = effectTexture.getTexTarget();
        if (texTarget == 36197) {
            this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
            iProcessTextureMix = this.mAesBoostObject.ProcessOesTextureMix(texID, width, height, this.mSTMatrix, this.mNewVideo, this.mInterval, this.mGroupId);
        } else {
            iProcessTextureMix = this.mAesBoostObject.ProcessTextureMix(texID, width, height, this.mNewVideo, this.mInterval, this.mGroupId);
        }
        if (iProcessTextureMix < 0) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "process textureMix failed = " + iProcessTextureMix + ", texId = " + texID + ", texTarget = " + texTarget + ", width = " + width + ", height = " + height + ", maxWidth = " + this.mMaxWidth + ", maxHeight = " + this.mMaxHeight);
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.notifyError(7, this.mTexType, "process textureMix failed");
                return effectTexture;
            }
        } else {
            int iGetResultTextureMix = this.mAesBoostObject.GetResultTextureMix();
            if (iGetResultTextureMix > 0) {
                EffectTexture effectTexture2 = new EffectTexture((EffectTextureManager) null, iGetResultTextureMix, 1, 1, 32879, (Bundle) null);
                effectTexture2.setUsage(EffectTexture.TextureUsage.LUT_3D);
                int i = this.mFadeInThreshold;
                if (i > 0) {
                    this.mAlpha = Math.min((1.0f / i) * this.mFrameCount, 1.0f);
                } else {
                    this.mAlpha = 1.0f;
                }
                effectTexture2.setAlpha(this.mAlpha);
                if (this.mFrameCount % 100 == 0) {
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "process success texId = " + iGetResultTextureMix + ", newVideo = " + this.mNewVideo + ", interval = " + this.mInterval + ", groupId = " + this.mGroupId);
                }
                this.mFrameCount++;
                this.mNewVideo = false;
                return effectTexture2;
            }
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "get resultMix failed = " + iGetResultTextureMix);
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.notifyError(7, this.mTexType, "get resultMix failed");
            }
        }
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        if (!this.mStatus.compareAndSet(1, 0) && !this.mStatus.compareAndSet(2, 0) && !this.mStatus.compareAndSet(-1, 0)) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "released");
            return super.release();
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release");
        AesBoostApi aesBoostApi = this.mAesBoostObject;
        if (aesBoostApi != null) {
            aesBoostApi.Free();
            this.mAesBoostObject = null;
        }
        return super.release();
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.mInterval = bundle.getInt(TextureRenderKeys.KEY_IS_AES_BOOST_INTERVAL, -1);
        this.mGroupId = bundle.getInt(TextureRenderKeys.KEY_IS_AES_BOOST_GROUP_ID, -1);
        this.mFadeInThreshold = bundle.getInt(TextureRenderKeys.KEY_IS_AES_BOOST_FADE_IN_THRESHOLD, 0);
        this.mNewVideo = true;
        this.mFrameCount = 0;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "set interval = " + this.mInterval + ", groupId = " + this.mGroupId + ", fadeInThreshold = " + this.mFadeInThreshold);
    }
}
