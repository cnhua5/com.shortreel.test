package com.ss.ttvideoengine.selector.strategy;

import com.ss.ttvideoengine.model.IVideoInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.strategrycenter.StrategyHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Map;

/* loaded from: classes7.dex */
public class GearStrategySC {
    public static final int GEAR_STRATEGY_SELECT_TYPE_PLAY = 1;
    public static final int GEAR_STRATEGY_SELECT_TYPE_PRELOAD = 2;
    public static final String TAG = "TTVideoEngine.GearStrategySC";

    private static IVideoInfo findLowestBitrate(IVideoModel iVideoModel) {
        VideoInfo videoInfo = null;
        for (VideoInfo videoInfo2 : iVideoModel.getVideoInfoList()) {
            if (videoInfo2 != null && videoInfo2.getMediatype() == VideoRef.TYPE_VIDEO && (videoInfo == null || videoInfo.getValueInt(3) >= videoInfo2.getValueInt(3))) {
                videoInfo = videoInfo2;
            }
        }
        return videoInfo;
    }

    private static IVideoInfo parseSelectResult(IVideoModel iVideoModel, Map<String, String> map) {
        int i = 0;
        try {
            i = Integer.parseInt(String.valueOf(map.get(GearStrategy.GEAR_STRATEGY_KEY_VIDEO_BITRATE)));
            Integer.parseInt(String.valueOf(map.get(GearStrategy.GEAR_STRATEGY_KEY_AUDIO_BITRATE)));
            Integer.parseInt(String.valueOf(map.get(GearStrategy.GEAR_STRATEGY_KEY_VIDEO_BITRATE_BEFORE_CACHE)));
        } catch (Throwable th) {
            TTVideoEngineLog.i(TAG, "[GearStrategy]GearStrategy parse result failed" + th.toString());
        }
        VideoInfo videoInfo = null;
        for (VideoInfo videoInfo2 : iVideoModel.getVideoInfoList()) {
            if (videoInfo2 != null) {
                if (videoInfo2.getValueInt(3) == i) {
                    return videoInfo2;
                }
                if (videoInfo == null) {
                    videoInfo = videoInfo2;
                }
            }
        }
        return videoInfo;
    }

    public static IVideoInfo selectBitrate(IVideoModel iVideoModel, int i, Map<String, Object> map, Map<String, String> map2) {
        if (iVideoModel == null) {
            TTVideoEngineLog.w(TAG, "[GearStrategy] select bitrate but videomodel is null!!");
            return null;
        }
        TTVideoEngineLog.i(TAG, "[GearStrategy]GearStrategy.selectBitrate select start type: " + i + ", videoId:" + iVideoModel.getVideoRefStr(2));
        Map<String, String> mapSelectResolutionStringMapV2 = StrategyHelper.helper().selectResolutionStringMapV2(iVideoModel, i, map);
        if (mapSelectResolutionStringMapV2 == null) {
            return findLowestBitrate(iVideoModel);
        }
        TTVideoEngineLog.d(TAG, "[GearStrategy]GearStrategy select result: " + mapSelectResolutionStringMapV2);
        if (map2 != null) {
            map2.putAll(mapSelectResolutionStringMapV2);
        }
        return parseSelectResult(iVideoModel, mapSelectResolutionStringMapV2);
    }
}
