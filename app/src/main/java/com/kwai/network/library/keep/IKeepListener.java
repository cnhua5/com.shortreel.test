package com.kwai.network.library.keep;

import android.annotation.SuppressLint;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroupArray;
import androidx.media3.common.TrackSelectionArray;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.TracksInfo;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.UnstableApi;
import java.util.List;

@SuppressLint({"UnsafeOptInUsageError"})
/* loaded from: classes6.dex */
public interface IKeepListener extends Player.Listener {
    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onAudioAttributesChanged(AudioAttributes audioAttributes) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    @UnstableApi
    default void onAudioSessionIdChanged(int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onAvailableCommandsChanged(Player.Commands commands) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onCues(List<Cue> list) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onDeviceInfoChanged(DeviceInfo deviceInfo) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onDeviceVolumeChanged(int i, boolean z) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onEvents(Player player, Player.Events events) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onIsLoadingChanged(boolean z) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onIsPlayingChanged(boolean z) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    @Deprecated
    default void onLoadingChanged(boolean z) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onMaxSeekToPreviousPositionChanged(long j) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onMediaItemTransition(@Nullable MediaItem mediaItem, int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    @UnstableApi
    default void onMetadata(Metadata metadata) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onPlayWhenReadyChanged(boolean z, int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onPlaybackStateChanged(int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onPlaybackSuppressionReasonChanged(int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onPlayerError(PlaybackException playbackException) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    @Deprecated
    default void onPlayerStateChanged(boolean z, int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    @Deprecated
    default void onPositionDiscontinuity(int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onRenderedFirstFrame() {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onRepeatModeChanged(int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onSeekBackIncrementChanged(long j) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onSeekForwardIncrementChanged(long j) {
    }

    @Keep
    @Deprecated
    default void onSeekProcessed() {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onSkipSilenceEnabledChanged(boolean z) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onSurfaceSizeChanged(int i, int i2) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onTimelineChanged(Timeline timeline, int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
    }

    @Keep
    @UnstableApi
    @Deprecated
    default void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
    }

    @Keep
    default void onTracksInfoChanged(TracksInfo tracksInfo) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onVideoSizeChanged(VideoSize videoSize) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onVolumeChanged(float f) {
    }

    @Override // androidx.media3.common.Player.Listener
    @Keep
    default void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
    }
}
