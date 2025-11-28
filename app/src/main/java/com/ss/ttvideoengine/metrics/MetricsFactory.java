package com.ss.ttvideoengine.metrics;

import androidx.annotation.Nullable;
import com.ss.ttvideoengine.log.VideoEventOnePlay;

/* loaded from: classes7.dex */
public final class MetricsFactory {
    private MetricsFactory() {
    }

    @Nullable
    public static IMediaMetrics createMetrics(int i, VideoEventOnePlay videoEventOnePlay) {
        FirstFrameMetrics firstFrameMetrics = i != 0 ? null : new FirstFrameMetrics(i);
        if (firstFrameMetrics != null) {
            firstFrameMetrics.logMetric(videoEventOnePlay);
        }
        return firstFrameMetrics;
    }
}
