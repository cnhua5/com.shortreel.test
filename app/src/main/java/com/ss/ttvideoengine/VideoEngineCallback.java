package com.ss.ttvideoengine;

import android.view.Surface;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;

/* loaded from: classes7.dex */
public interface VideoEngineCallback {
    public static final int AFTER_FIRST_FRAME = 1;
    public static final int BEFORE_FIRST_FRAME = 0;
    public static final int BUFFERING_TYPE_DECODER = 1;
    public static final int BUFFERING_TYPE_NET = 0;
    public static final int BUFFER_START_ACTION_CHANG_RESOLUTION = 2;
    public static final int BUFFER_START_ACTION_NONE = 0;
    public static final int BUFFER_START_ACTION_SEEK = 1;

    default String getEncryptedLocalTime() {
        return null;
    }

    default void onABRPredictBitrate(int i, int i2) {
    }

    default void onAVBadInterlaced(Map map) {
    }

    default void onBufferEnd(int i) {
    }

    default void onBufferStart(int i, int i2, int i3) {
    }

    default void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
    }

    default void onCompletion(TTVideoEngine tTVideoEngine) {
    }

    default void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
    }

    default void onError(Error error) {
    }

    default void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
    }

    default void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map<Integer, String> map) {
    }

    default void onFrameDraw(int i, Map map) {
    }

    default void onInfoIdChanged(int i) {
    }

    default void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    default void onPlayUrlChanged(int i, String str, String str2) {
    }

    default void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    default void onPrepare(TTVideoEngine tTVideoEngine) {
    }

    default void onPrepared(TTVideoEngine tTVideoEngine) {
    }

    default void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
    }

    default void onRefreshSurface(TTVideoEngine tTVideoEngine) {
    }

    default void onRenderStart(TTVideoEngine tTVideoEngine) {
    }

    default void onSARChanged(int i, int i2) {
    }

    default int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return 0;
    }

    default void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    default void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
    }

    default void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
    }

    default void onVideoStatusException(int i) {
    }

    default void onVideoStreamBitrateChanged(Resolution resolution, int i) {
    }

    default void onVideoURLRouteFailed(Error error, String str) {
    }
}
