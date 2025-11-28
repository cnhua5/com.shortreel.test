package com.ss.ttvideoengine.strategrycenter;

import androidx.camera.video.AudioStats;
import java.util.Map;

/* loaded from: classes7.dex */
public class BaseStrategyStateSupplier implements IStrategyStateSupplier {
    @Override // com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier
    public double getNetworkSpeed() {
        return AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    @Override // com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier
    public Map<String, Object> mediaInfo(String str) {
        return null;
    }

    @Override // com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier
    public Map<String, Integer> selectBitrate(StrategyMediaParam strategyMediaParam) {
        return null;
    }

    @Override // com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier
    public Map<String, Integer> selectBitrate(String str, int i) {
        return null;
    }
}
