package com.ss.ttvideoengine;

import android.view.Surface;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.utils.Error;

@Deprecated
/* loaded from: classes7.dex */
public interface VideoEngineListener {
    @Deprecated
    void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i);

    @Deprecated
    void onCompletion(TTVideoEngine tTVideoEngine);

    @Deprecated
    void onError(Error error);

    @Deprecated
    default void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
    }

    @Deprecated
    void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i);

    @Deprecated
    void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i);

    @Deprecated
    void onPrepare(TTVideoEngine tTVideoEngine);

    @Deprecated
    void onPrepared(TTVideoEngine tTVideoEngine);

    @Deprecated
    default void onRefreshSurface(TTVideoEngine tTVideoEngine) {
    }

    @Deprecated
    void onRenderStart(TTVideoEngine tTVideoEngine);

    @Deprecated
    default int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return 0;
    }

    @Deprecated
    void onStreamChanged(TTVideoEngine tTVideoEngine, int i);

    @Deprecated
    default void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
    }

    @Deprecated
    void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2);

    @Deprecated
    void onVideoStatusException(int i);
}
