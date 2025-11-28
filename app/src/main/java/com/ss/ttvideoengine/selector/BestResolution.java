package com.ss.ttvideoengine.selector;

import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.log.PortraitNetworkScore;
import com.ss.ttvideoengine.model.IVideoInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.selector.shift.SpeedShiftConfig;
import com.ss.ttvideoengine.selector.shift.SpeedShiftSelector;
import java.util.List;

/* loaded from: classes7.dex */
public class BestResolution {
    public static Resolution findAwemeShiftResolution(IVideoModel iVideoModel, Resolution resolution, double d, SpeedShiftConfig speedShiftConfig) {
        IVideoInfo videoInfo;
        return (iVideoModel == null || resolution == null || speedShiftConfig == null || (videoInfo = new SpeedShiftSelector(speedShiftConfig).select(iVideoModel, new SpeedShiftSelector.Params().speed(d).build()).getVideoInfo()) == null) ? resolution : videoInfo.getResolution();
    }

    @NonNull
    public static Resolution findByNetLevel(IVideoModel iVideoModel, Resolution resolution) {
        if (iVideoModel == null || resolution == null) {
            return Resolution.Standard;
        }
        if (iVideoModel instanceof VideoModel) {
            ((VideoModel) iVideoModel).setVideoRefStr(245, "{\"select_resolution\":[\"net_target_bitrate\"]}");
        }
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() != 0) {
            double lastTargetBitrate = PortraitNetworkScore.getInstance().getLastTargetBitrate();
            if (lastTargetBitrate > AudioStats.AUDIO_AMPLITUDE_NONE) {
                double d = 3.4028234663852886E38d;
                for (VideoInfo videoInfo : videoInfoList) {
                    if (videoInfo != null) {
                        int i = videoInfo.mBitrate;
                        if (i <= lastTargetBitrate && lastTargetBitrate - i < d) {
                            d = lastTargetBitrate - i;
                            resolution = videoInfo.getResolution();
                        }
                    }
                }
            }
        }
        return resolution;
    }

    public static Resolution findDefaultResolution(IVideoModel iVideoModel, Resolution resolution) {
        int iAbs;
        if (iVideoModel == null || resolution == null) {
            return Resolution.Standard;
        }
        int length = Resolution.getAllResolutions().length;
        Resolution[] supportResolutions = iVideoModel.getSupportResolutions();
        if (supportResolutions == null || supportResolutions.length == 0) {
            return resolution;
        }
        Resolution resolution2 = resolution;
        for (Resolution resolution3 : supportResolutions) {
            if (resolution3 != null && (iAbs = Math.abs(resolution3.ordinal() - resolution.ordinal())) < length) {
                if (iAbs == 0) {
                    return resolution3;
                }
                resolution2 = resolution3;
                length = iAbs;
            }
        }
        return resolution2;
    }

    public static VideoInfo findMaxCacheInfo(IVideoModel iVideoModel, int i) {
        VideoInfo videoInfo = null;
        if (iVideoModel == null) {
            return null;
        }
        boolean z = i == VideoRef.TYPE_VIDEO || i == VideoRef.TYPE_AUDIO;
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (videoInfoList != null && !videoInfoList.isEmpty()) {
            long j = 0;
            for (VideoInfo videoInfo2 : videoInfoList) {
                if (!z || videoInfo2.getMediatype() == i) {
                    long cacheFileSize = DataLoaderHelper.getDataLoader().getCacheFileSize(videoInfo2.getValueStr(15));
                    if (cacheFileSize > j) {
                        videoInfo = videoInfo2;
                        j = cacheFileSize;
                    }
                }
            }
        }
        return videoInfo;
    }

    public static Resolution findMaxCacheResolution(IVideoModel iVideoModel, Resolution resolution) {
        if (iVideoModel == null || resolution == null) {
            return Resolution.Standard;
        }
        Resolution[] supportResolutions = iVideoModel.getSupportResolutions();
        if (supportResolutions != null && supportResolutions.length != 0) {
            long j = 0;
            for (Resolution resolution2 : supportResolutions) {
                long cacheFileSize = TTVideoEngine.getCacheFileSize(iVideoModel, resolution2);
                if (cacheFileSize > j) {
                    resolution = resolution2;
                    j = cacheFileSize;
                }
            }
        }
        return resolution;
    }

    public static Resolution findMaxQualityResolution(IVideoModel iVideoModel, Resolution resolution) {
        if (iVideoModel == null || resolution == null) {
            return Resolution.Standard;
        }
        Resolution[] supportResolutions = iVideoModel.getSupportResolutions();
        if (supportResolutions != null && supportResolutions.length != 0) {
            for (Resolution resolution2 : supportResolutions) {
                if (TTVideoEngine.getCacheFileSize(iVideoModel, resolution2) > 0 && resolution2.ordinal() > resolution.ordinal()) {
                    resolution = resolution2;
                }
            }
        }
        return resolution;
    }
}
