package com.ss.ttvideoengine.abr;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.model.IVideoInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConfig;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* loaded from: classes7.dex */
public class TTVideoABRStrategy {
    public static String TAG = "TTVideoABRStrategy";

    public static void init() {
        StrategyManager.instance().startSpeedPredictor();
        StrategyManager.instance().initGearGlobalConfig();
        GearStrategyConfig globalConfig = GearStrategy.getGlobalConfig();
        globalConfig.setIntValue(52, 2);
        GearStrategy.setGlobalConfig(globalConfig);
    }

    public static void initEngine(TTVideoEngine tTVideoEngine, TTVideoABRConfig tTVideoABRConfig) {
        if (tTVideoEngine == null) {
            return;
        }
        tTVideoEngine.setIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR_OPT, 1);
        tTVideoEngine.setIntOption(33, 1);
        tTVideoEngine.setIntOption(671, 1);
        tTVideoEngine.setIntOption(258, 1);
        tTVideoEngine.setIntOption(682, 1);
        tTVideoEngine.setIntOption(583, 0);
        tTVideoEngine.setIntOption(521, 0);
        tTVideoEngine.setIntOption(753, 0);
        setABRConfig(tTVideoEngine, tTVideoABRConfig);
    }

    private static void log(IVideoModel iVideoModel, TTVideoABRConfig tTVideoABRConfig, Resolution resolution) {
        if (TTVideoEngineLog.d()) {
            StringBuilder sb = new StringBuilder();
            for (Resolution resolution2 : iVideoModel.getSupportResolutions()) {
                VideoInfo videoInfo = iVideoModel.getVideoInfo(resolution2);
                if (videoInfo != null) {
                    sb.append(resolution2);
                    sb.append("[");
                    sb.append(videoInfo.getValueInt(3));
                    sb.append(" ");
                    sb.append(TTVideoEngine.getCacheFileSize(videoInfo.getValueStr(15)));
                    sb.append("]");
                    sb.append(",");
                }
            }
            TTVideoEngineLog.d(TAG, "[GearStrategy][preload] vid = " + iVideoModel.getVideoRefStr(2) + " selected = " + resolution + " all = " + ((Object) sb));
        }
    }

    @Nullable
    public static Resolution preloadSelect(IVideoModel iVideoModel, TTVideoABRConfig tTVideoABRConfig) {
        GearStrategyConfig gearStrategyConfig = new GearStrategyConfig();
        gearStrategyConfig.setIntValue(24, tTVideoABRConfig.screenWidth);
        gearStrategyConfig.setIntValue(25, tTVideoABRConfig.screenHeight);
        gearStrategyConfig.setIntValue(26, tTVideoABRConfig.displayWidth);
        gearStrategyConfig.setIntValue(27, tTVideoABRConfig.displayHeight);
        gearStrategyConfig.setIntValue(23, 0);
        gearStrategyConfig.setIntValue(12, 0);
        gearStrategyConfig.setIntValue(19, tTVideoABRConfig.mobileMaxResolution.getIndex());
        gearStrategyConfig.setIntValue(17, tTVideoABRConfig.defaultResolution.getIndex());
        gearStrategyConfig.setIntValue(21, tTVideoABRConfig.wifiMaxResolution.getIndex());
        Resolution resolutionSelect = select(iVideoModel, gearStrategyConfig);
        if (resolutionSelect == null) {
            resolutionSelect = tTVideoABRConfig.defaultResolution;
        }
        log(iVideoModel, tTVideoABRConfig, resolutionSelect);
        return resolutionSelect;
    }

    @Nullable
    private static Resolution select(IVideoModel iVideoModel, GearStrategyConfig gearStrategyConfig) {
        String str = GearStrategy.select(iVideoModel, 2, gearStrategyConfig).get(GearStrategy.GEAR_STRATEGY_KEY_VIDEO_BITRATE);
        IVideoInfo videoInfoByBitrate = GearStrategy.getVideoInfoByBitrate(iVideoModel, TextUtils.isEmpty(str) ? 0 : TTHelper.parseInt(str), 0);
        if (videoInfoByBitrate == null) {
            return null;
        }
        return videoInfoByBitrate.getResolution();
    }

    public static void setABRConfig(TTVideoEngine tTVideoEngine, TTVideoABRConfig tTVideoABRConfig) {
        if (tTVideoEngine == null || tTVideoABRConfig == null) {
            return;
        }
        tTVideoEngine.setIntOption(334, tTVideoABRConfig.screenWidth);
        tTVideoEngine.setIntOption(335, tTVideoABRConfig.screenHeight);
        tTVideoEngine.setIntOption(341, tTVideoABRConfig.displayWidth);
        tTVideoEngine.setIntOption(342, tTVideoABRConfig.displayHeight);
        tTVideoEngine.setIntOption(536, tTVideoABRConfig.defaultResolution.getIndex());
        tTVideoEngine.setIntOption(502, tTVideoABRConfig.mobileMaxResolution.getIndex());
        tTVideoEngine.setIntOption(537, tTVideoABRConfig.wifiMaxResolution.getIndex());
    }
}
