package com.ss.ttvideoengine.selector;

import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.ss.ttvideoengine.model.IVideoInfo;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;

/* loaded from: classes7.dex */
public class SelectedInfo {
    public static final int DOUBLE_CALC_BITRATE = 0;
    private double calcBitRate;
    private final Error err;
    private Map<String, Object> gearResult;
    private final IVideoInfo selected;

    public SelectedInfo(IVideoInfo iVideoInfo) {
        this.calcBitRate = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.selected = iVideoInfo;
        this.err = null;
    }

    public double getDoubleValue(int i, double d) {
        return i == 0 ? this.calcBitRate : d;
    }

    @Nullable
    public Error getError() {
        return this.err;
    }

    public Map<String, Object> getGearResult() {
        return this.gearResult;
    }

    @Deprecated
    public IVideoInfo getSelected() {
        return this.selected;
    }

    @Nullable
    public IVideoInfo getVideoInfo() {
        return this.selected;
    }

    public boolean hasError() {
        return this.err != null;
    }

    public void setDoubleValue(int i, double d) {
        if (i == 0) {
            this.calcBitRate = d;
        }
    }

    public void setGearResult(Map<String, Object> map) {
        this.gearResult = map;
    }

    public SelectedInfo(Error error) {
        this.calcBitRate = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.selected = null;
        this.err = error;
    }

    public SelectedInfo(IVideoInfo iVideoInfo, Error error) {
        this.calcBitRate = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.selected = iVideoInfo;
        this.err = error;
    }
}
