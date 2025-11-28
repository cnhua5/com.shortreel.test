package com.ss.ttvideoengine;

import android.os.Bundle;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* loaded from: classes7.dex */
public class TextureRenderStrategySharpen implements TextureRenderStrategyInterface {
    private boolean mIsInitSharpen = false;
    private boolean mOpensharpen = false;
    private boolean mPlaybackUseSharpen = false;
    private boolean mAsyncInit = false;
    private Bundle mInitBundle = null;

    private void openSharpen(boolean z, VideoSurface videoSurface, boolean z2) {
        this.mOpensharpen = z;
        if (videoSurface == null || !z2) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("action", 19);
            bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 1);
            bundle.putInt(TextureRenderKeys.KEY_IS_INT_VALUE, this.mOpensharpen ? 1 : 0);
            videoSurface.setEffect(bundle);
        } catch (Exception e) {
            TTVideoEngineLog.i("[SALog]", "[SALog]doOpenSharpen catch exception e=" + e);
        }
    }

    @Override // com.ss.ttvideoengine.TextureRenderStrategyInterface
    public void didInitTextureRender(VideoSurface videoSurface) {
        this.mInitBundle.putInt(TextureRenderKeys.KEY_IS_ENABLE_BMF, EngineGlobalConfig.getInstance().getEnableBmf());
        this.mInitBundle.putString(TextureRenderKeys.KEY_MODULE_NAME, FeatureManager.getModuleName());
        videoSurface.setEffect(this.mInitBundle);
    }

    @Override // com.ss.ttvideoengine.TextureRenderStrategyInterface
    public boolean isInitEffect() {
        return this.mIsInitSharpen;
    }

    @Override // com.ss.ttvideoengine.TextureRenderStrategyInterface
    public boolean isNeedAsyncEffect(EffectConfig effectConfig) {
        this.mPlaybackUseSharpen = this.mIsInitSharpen;
        if (this.mAsyncInit) {
            effectConfig.setEffectOpen(1, 1);
        }
        return this.mAsyncInit;
    }

    @Override // com.ss.ttvideoengine.TextureRenderStrategyInterface
    public boolean isPlaybackUse() {
        return this.mPlaybackUseSharpen;
    }

    @Override // com.ss.ttvideoengine.TextureRenderStrategyInterface
    public void onRenderStart(float f, VideoSurface videoSurface, boolean z) {
        boolean z2 = this.mOpensharpen;
        if (f >= 31.0f || f <= 0.0f) {
            z2 = false;
        }
        this.mOpensharpen = z2;
        openSharpen(z2, videoSurface, z);
    }

    @Override // com.ss.ttvideoengine.TextureRenderStrategyInterface
    public void reset(VideoSurface videoSurface, boolean z) {
        openSharpen(false, videoSurface, z);
        this.mIsInitSharpen = false;
        this.mOpensharpen = false;
        this.mPlaybackUseSharpen = false;
        this.mAsyncInit = false;
        this.mInitBundle = null;
    }

    @Override // com.ss.ttvideoengine.TextureRenderStrategyInterface
    public void setEffect(Bundle bundle, VideoSurface videoSurface) {
        if (bundle.getInt("action") == 21) {
            this.mIsInitSharpen = true;
            this.mOpensharpen = bundle.getBoolean(TextureRenderKeys.KEY_IS_USE_EFFECT);
            this.mAsyncInit = bundle.getBoolean(TextureRenderStrategyInterface.KEY_TRERENDERCONFIG_ASYNCINIT);
            this.mInitBundle = bundle;
            return;
        }
        if (bundle.getInt("action") == 19) {
            this.mOpensharpen = bundle.getBoolean(TextureRenderKeys.KEY_IS_USE_EFFECT);
            openSharpen(this.mOpensharpen, videoSurface, bundle.getBoolean(TextureRenderStrategyInterface.KEY_STRATEGY_HAS_FIRST_FRAME_SHOW));
        }
    }

    @Override // com.ss.ttvideoengine.TextureRenderStrategyInterface
    public void setIsInitEffect(boolean z) {
        this.mIsInitSharpen = z;
    }
}
