package com.kwai.network.a;

import com.ss.ttm.player.MediaPlayer;

/* loaded from: classes6.dex */
public class rr {
    public static rr b = new rr(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RMS_MONITOR_ENABLE, "视频prepared失败");
    public static rr c = new rr(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_DB_VALUE, "视频播放失败");
    public static rr d;
    public final int a;

    static {
        new rr(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LOUDNESS_STRATEGY_3_NOISE_GATE_COMPRESSRATIO, "path is null or empty string");
        d = new rr(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LOUDNESS_STRATEGY_3_SHORTTERM_LOUDNESS, "manifest解析失败");
    }

    public rr(int i, String str) {
        this.a = i;
    }
}
