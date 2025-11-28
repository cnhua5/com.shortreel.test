package com.ss.ttvideoengine.superresolution;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class SRStrategyConfig {
    public static final int KEY_EFFECT = 1;
    private Integer mCurrentDuration;
    private Float mCurrentFps;
    private Integer mCurrentHeight;
    private Integer mCurrentPower;
    private Integer mCurrentScene;
    private Integer mCurrentVideoFormatType;
    private Integer mCurrentWidth;
    private Bundle mEffectBuddle;
    private Boolean mEnableHdr;
    private Boolean mEnableSR;
    private Boolean mEnableSpeed;
    private String mExtraConfig;
    private Map<String, String> mExtraInfo = new HashMap();
    private Boolean mIsCharging;
    private Boolean mIsHdr;
    private Boolean mIsSpeed;
    private Long mMaxDuration;
    private Float mMaxFps;
    private Integer mMaxHeight;
    private Integer mMaxWidth;
    private Long mMinDuration;
    private Integer mMinPower;
    private Boolean mResolutionChanged;
    private Integer mSRPercent;
    private Integer mScreenWidth;
    private Integer mSrBackend;
    ISRStatusListener mStatusListener;
    ISRStrategyListener mStrategyListener;
    private Integer mStrategyType;
    private Integer mSupportScene;
    private Integer mVideoFormatType;

    public SRStrategyConfig() {
        resetAll();
    }

    public static SRStrategyConfig newConfig() {
        return new SRStrategyConfig();
    }

    public SRStrategyConfig enableSR(boolean z) {
        this.mEnableSR = Boolean.valueOf(z);
        return this;
    }

    public SRStrategyConfig enableSpeed(boolean z) {
        this.mEnableSpeed = Boolean.valueOf(z);
        return this;
    }

    public Integer getCurrentDuration() {
        return this.mCurrentDuration;
    }

    public Float getCurrentFps() {
        return this.mCurrentFps;
    }

    public Integer getCurrentHeight() {
        return this.mCurrentHeight;
    }

    public Integer getCurrentPower() {
        return this.mCurrentPower;
    }

    public Integer getCurrentScene() {
        return this.mCurrentScene;
    }

    public Integer getCurrentVideoFormatType() {
        return this.mCurrentVideoFormatType;
    }

    public Integer getCurrentWidth() {
        return this.mCurrentWidth;
    }

    public Boolean getEnableHdr() {
        return this.mEnableHdr;
    }

    public Boolean getEnableSR() {
        return this.mEnableSR;
    }

    public Boolean getEnableSpeed() {
        return this.mEnableSpeed;
    }

    public String getExtraConfig() {
        return this.mExtraConfig;
    }

    public Map<String, String> getExtraInfo() {
        return this.mExtraInfo;
    }

    public Boolean getIsCharging() {
        return this.mIsCharging;
    }

    public Boolean getIsHdr() {
        return this.mIsHdr;
    }

    public Boolean getIsSpeed() {
        return this.mIsSpeed;
    }

    public JSONObject getJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean bool = this.mEnableSR;
            if (bool != null) {
                jSONObject.put("e", bool.booleanValue() ? 1 : 0);
            }
            Integer num = this.mSrBackend;
            if (num != null) {
                jSONObject.put("sb", num);
            }
            Integer num2 = this.mStrategyType;
            if (num2 != null) {
                jSONObject.put("st", num2);
            }
            Integer num3 = this.mMaxWidth;
            if (num3 != null) {
                jSONObject.put("mw", num3);
            }
            Integer num4 = this.mMaxHeight;
            if (num4 != null) {
                jSONObject.put("mh", num4);
            }
            Integer num5 = this.mScreenWidth;
            if (num5 != null) {
                jSONObject.put("sw", num5);
            }
            Integer num6 = this.mCurrentWidth;
            if (num6 != null) {
                jSONObject.put("cw", num6);
            }
            Integer num7 = this.mCurrentHeight;
            if (num7 != null) {
                jSONObject.put("ch", num7);
            }
            Integer num8 = this.mVideoFormatType;
            if (num8 != null) {
                jSONObject.put("ft", num8);
            }
            Integer num9 = this.mCurrentVideoFormatType;
            if (num9 != null) {
                jSONObject.put("cft", num9);
            }
            Long l = this.mMinDuration;
            if (l != null) {
                jSONObject.put("mid", l);
            }
            Long l2 = this.mMaxDuration;
            if (l2 != null) {
                jSONObject.put("mad", l2);
            }
            Integer num10 = this.mCurrentDuration;
            if (num10 != null) {
                jSONObject.put("cd", num10);
            }
            Integer num11 = this.mSupportScene;
            if (num11 != null) {
                jSONObject.put("ss", num11);
            }
            Integer num12 = this.mCurrentScene;
            if (num12 != null) {
                jSONObject.put(SRStrategy.MEDIAINFO_KEY_CACHE_SIZE, num12);
            }
            Boolean bool2 = this.mEnableSpeed;
            if (bool2 != null) {
                jSONObject.put("es", bool2.booleanValue() ? 1 : 0);
            }
            Boolean bool3 = this.mIsSpeed;
            if (bool3 != null) {
                jSONObject.put("is", bool3.booleanValue() ? 1 : 0);
            }
            Float f = this.mMaxFps;
            if (f != null) {
                jSONObject.put("mf", f);
            }
            Float f2 = this.mCurrentFps;
            if (f2 != null) {
                jSONObject.put("cf", f2);
            }
            Boolean bool4 = this.mEnableHdr;
            if (bool4 != null) {
                jSONObject.put("eh", bool4.booleanValue() ? 1 : 0);
            }
            Boolean bool5 = this.mIsHdr;
            if (bool5 != null) {
                jSONObject.put("ih", bool5.booleanValue() ? 1 : 0);
            }
            if (this.mExtraInfo != null) {
                jSONObject.put("ei", new JSONObject(this.mExtraInfo));
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public ISRStatusListener getListener() {
        return this.mStatusListener;
    }

    public Long getMaxDuration() {
        return this.mMaxDuration;
    }

    public Float getMaxFps() {
        return this.mMaxFps;
    }

    public Integer getMaxHeight() {
        return this.mMaxHeight;
    }

    public Integer getMaxWidth() {
        return this.mMaxWidth;
    }

    public Long getMinDuration() {
        return this.mMinDuration;
    }

    public Integer getMinPower() {
        return this.mMinPower;
    }

    public Boolean getResolutionChanged() {
        return this.mResolutionChanged;
    }

    public Integer getSRPercent() {
        return this.mSRPercent;
    }

    public Integer getScreenWidth() {
        return this.mScreenWidth;
    }

    public Integer getSrBackend() {
        return this.mSrBackend;
    }

    public ISRStrategyListener getStrategyListener() {
        return this.mStrategyListener;
    }

    public Integer getStrategyType() {
        return this.mStrategyType;
    }

    public Integer getSupportScene() {
        return this.mSupportScene;
    }

    @Nullable
    public Object getValue(int i, Object obj) {
        return i != 1 ? obj : this.mEffectBuddle;
    }

    public Integer getVideoFormatType() {
        return this.mVideoFormatType;
    }

    public void resetAll() {
        this.mEnableSR = null;
        this.mSrBackend = null;
        this.mVideoFormatType = null;
        this.mMinDuration = null;
        this.mMaxDuration = null;
        this.mMinPower = null;
        this.mSupportScene = null;
        this.mEnableSpeed = null;
        this.mSRPercent = null;
        this.mMaxWidth = null;
        this.mMaxHeight = null;
        this.mMaxFps = null;
        this.mEnableHdr = null;
        this.mCurrentVideoFormatType = null;
        this.mCurrentDuration = null;
        this.mCurrentPower = null;
        this.mIsCharging = null;
        this.mCurrentScene = null;
        this.mIsSpeed = null;
        this.mCurrentWidth = null;
        this.mCurrentHeight = null;
        this.mCurrentFps = null;
        this.mIsHdr = null;
        this.mExtraConfig = null;
        this.mExtraInfo.clear();
        this.mStatusListener = null;
        this.mResolutionChanged = null;
        this.mStrategyType = null;
        this.mScreenWidth = null;
        this.mStrategyListener = null;
        this.mEffectBuddle = null;
    }

    public void resetStream() {
        this.mMaxFps = null;
        this.mCurrentVideoFormatType = null;
        this.mCurrentDuration = null;
        this.mCurrentWidth = null;
        this.mCurrentHeight = null;
        this.mCurrentFps = null;
        this.mIsHdr = null;
        this.mResolutionChanged = null;
        this.mIsSpeed = null;
        this.mStrategyType = null;
    }

    public SRStrategyConfig resolutionChanged(boolean z) {
        this.mResolutionChanged = Boolean.valueOf(z);
        return this;
    }

    public void setCurrentDuration(int i) {
        this.mCurrentDuration = Integer.valueOf(i);
    }

    public SRStrategyConfig setCurrentFps(float f) {
        this.mCurrentFps = Float.valueOf(f);
        return this;
    }

    public SRStrategyConfig setCurrentHeight(int i) {
        this.mCurrentHeight = Integer.valueOf(i);
        return this;
    }

    public SRStrategyConfig setCurrentPower(int i) {
        this.mCurrentPower = Integer.valueOf(i);
        return this;
    }

    public SRStrategyConfig setCurrentScene(int i) {
        this.mCurrentScene = Integer.valueOf(i);
        return this;
    }

    public void setCurrentVideoFormatType(int i) {
        this.mCurrentVideoFormatType = Integer.valueOf(i);
    }

    public SRStrategyConfig setCurrentWidth(int i) {
        this.mCurrentWidth = Integer.valueOf(i);
        return this;
    }

    public SRStrategyConfig setDurationRangeSecond(long j, long j2) {
        this.mMinDuration = Long.valueOf(j);
        this.mMaxDuration = Long.valueOf(j2);
        return this;
    }

    public SRStrategyConfig setEnableHdr(boolean z) {
        this.mEnableHdr = Boolean.valueOf(z);
        return this;
    }

    public SRStrategyConfig setExtraConfig(String str) {
        this.mExtraConfig = str;
        return this;
    }

    public SRStrategyConfig setExtraInfo(Map<String, String> map) {
        this.mExtraInfo = map;
        return this;
    }

    public SRStrategyConfig setIsCharging(boolean z) {
        this.mIsCharging = Boolean.valueOf(z);
        return this;
    }

    public SRStrategyConfig setIsHdr(boolean z) {
        this.mIsHdr = Boolean.valueOf(z);
        return this;
    }

    public SRStrategyConfig setIsSpeed(boolean z) {
        this.mIsSpeed = Boolean.valueOf(z);
        return this;
    }

    public SRStrategyConfig setListener(ISRStatusListener iSRStatusListener) {
        this.mStatusListener = iSRStatusListener;
        return this;
    }

    public SRStrategyConfig setMaxFps(float f) {
        this.mMaxFps = Float.valueOf(f);
        return this;
    }

    public SRStrategyConfig setMaxHeight(int i) {
        this.mMaxHeight = Integer.valueOf(i);
        return this;
    }

    public SRStrategyConfig setMaxWidth(int i) {
        this.mMaxWidth = Integer.valueOf(i);
        return this;
    }

    public SRStrategyConfig setMinPower(int i) {
        this.mMinPower = Integer.valueOf(i);
        return this;
    }

    public SRStrategyConfig setSRPercent(int i) {
        this.mSRPercent = Integer.valueOf(i);
        return this;
    }

    public SRStrategyConfig setScreenWidth(int i) {
        this.mScreenWidth = Integer.valueOf(i);
        return this;
    }

    public SRStrategyConfig setSrBackend(Integer num) {
        this.mSrBackend = num;
        return this;
    }

    public SRStrategyConfig setStrategyListener(ISRStrategyListener iSRStrategyListener) {
        this.mStrategyListener = iSRStrategyListener;
        return this;
    }

    public SRStrategyConfig setStrategyType(int i) {
        this.mStrategyType = Integer.valueOf(i);
        return this;
    }

    public SRStrategyConfig setSupportScene(int i) {
        this.mSupportScene = Integer.valueOf(i);
        return this;
    }

    public SRStrategyConfig setValue(int i, Object obj) {
        if (i != 1) {
            return this;
        }
        this.mEffectBuddle = (Bundle) obj;
        return this;
    }

    public SRStrategyConfig setVideoFormatType(int i) {
        this.mVideoFormatType = Integer.valueOf(i);
        return this;
    }

    public String toString() {
        return getJson().toString();
    }

    public void updateFrom(SRStrategyConfig sRStrategyConfig) {
        if (sRStrategyConfig == null) {
            return;
        }
        Boolean resolutionChanged = sRStrategyConfig.getResolutionChanged();
        if (resolutionChanged != null) {
            this.mResolutionChanged = resolutionChanged;
        }
        Boolean enableSR = sRStrategyConfig.getEnableSR();
        if (enableSR != null) {
            this.mEnableSR = enableSR;
        }
        Integer srBackend = sRStrategyConfig.getSrBackend();
        if (srBackend != null) {
            this.mSrBackend = srBackend;
        }
        Integer videoFormatType = sRStrategyConfig.getVideoFormatType();
        if (videoFormatType != null) {
            this.mVideoFormatType = videoFormatType;
        }
        Long minDuration = sRStrategyConfig.getMinDuration();
        if (minDuration != null) {
            this.mMinDuration = minDuration;
        }
        Long maxDuration = sRStrategyConfig.getMaxDuration();
        if (maxDuration != null) {
            this.mMaxDuration = maxDuration;
        }
        Integer minPower = sRStrategyConfig.getMinPower();
        if (minPower != null) {
            this.mMinPower = minPower;
        }
        Integer supportScene = sRStrategyConfig.getSupportScene();
        if (supportScene != null) {
            this.mSupportScene = supportScene;
        }
        Boolean enableSpeed = sRStrategyConfig.getEnableSpeed();
        if (enableSpeed != null) {
            this.mEnableSpeed = enableSpeed;
        }
        Integer sRPercent = sRStrategyConfig.getSRPercent();
        if (sRPercent != null) {
            this.mSRPercent = sRPercent;
        }
        Integer maxWidth = sRStrategyConfig.getMaxWidth();
        if (maxWidth != null) {
            this.mMaxWidth = maxWidth;
        }
        Integer maxHeight = sRStrategyConfig.getMaxHeight();
        if (maxHeight != null) {
            this.mMaxHeight = maxHeight;
        }
        Float maxFps = sRStrategyConfig.getMaxFps();
        if (maxFps != null) {
            this.mMaxFps = maxFps;
        }
        Boolean enableHdr = sRStrategyConfig.getEnableHdr();
        if (enableHdr != null) {
            this.mEnableHdr = enableHdr;
        }
        Integer currentVideoFormatType = sRStrategyConfig.getCurrentVideoFormatType();
        if (currentVideoFormatType != null) {
            this.mCurrentVideoFormatType = currentVideoFormatType;
        }
        Integer currentDuration = sRStrategyConfig.getCurrentDuration();
        if (currentDuration != null) {
            this.mCurrentDuration = currentDuration;
        }
        Integer currentPower = sRStrategyConfig.getCurrentPower();
        if (currentPower != null) {
            this.mCurrentPower = currentPower;
        }
        Boolean isCharging = sRStrategyConfig.getIsCharging();
        if (isCharging != null) {
            this.mIsCharging = isCharging;
        }
        Integer currentScene = sRStrategyConfig.getCurrentScene();
        if (currentScene != null) {
            this.mCurrentScene = currentScene;
        }
        Boolean isSpeed = sRStrategyConfig.getIsSpeed();
        if (isSpeed != null) {
            this.mIsSpeed = isSpeed;
        }
        Integer currentWidth = sRStrategyConfig.getCurrentWidth();
        if (currentWidth != null) {
            this.mCurrentWidth = currentWidth;
        }
        Integer currentHeight = sRStrategyConfig.getCurrentHeight();
        if (currentHeight != null) {
            this.mCurrentHeight = currentHeight;
        }
        Float currentFps = sRStrategyConfig.getCurrentFps();
        if (currentFps != null) {
            this.mCurrentFps = currentFps;
        }
        Boolean isHdr = sRStrategyConfig.getIsHdr();
        if (isHdr != null) {
            this.mIsHdr = isHdr;
        }
        ISRStatusListener listener = sRStrategyConfig.getListener();
        if (listener != null) {
            this.mStatusListener = listener;
        }
        ISRStrategyListener strategyListener = sRStrategyConfig.getStrategyListener();
        if (strategyListener != null) {
            this.mStrategyListener = strategyListener;
        }
        Integer strategyType = sRStrategyConfig.getStrategyType();
        if (strategyType != null) {
            this.mStrategyType = strategyType;
        }
        Integer screenWidth = sRStrategyConfig.getScreenWidth();
        if (screenWidth != null) {
            this.mScreenWidth = screenWidth;
        }
        Map<String, String> extraInfo = sRStrategyConfig.getExtraInfo();
        if (extraInfo != null) {
            this.mExtraInfo.putAll(extraInfo);
        }
        Object value = sRStrategyConfig.getValue(1, null);
        if (value != null) {
            this.mEffectBuddle = (Bundle) value;
        }
    }
}
