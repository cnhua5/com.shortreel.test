package com.thinkup.basead.exoplayer.om;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.nn;

@TargetApi(16)
/* loaded from: classes7.dex */
public final class o {
    public static final int m = -1;
    public static final String o = "MediaCodecInfo";
    public final boolean m0;
    public final boolean mo;
    public final String n;

    @Nullable
    public final String o0;
    public final boolean om;
    public final boolean on;

    @Nullable
    public final MediaCodecInfo.CodecCapabilities oo;

    private o(String str, @Nullable String str2, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        this.n = (String) com.thinkup.basead.exoplayer.mn.o.o(str);
        this.o0 = str2;
        this.oo = codecCapabilities;
        this.mo = z;
        boolean z4 = false;
        this.om = !z2 && codecCapabilities != null && m00.o >= 19 && codecCapabilities.isFeatureSupported("adaptive-playback");
        this.on = codecCapabilities != null && m00.o >= 21 && codecCapabilities.isFeatureSupported("tunneled-playback");
        if (z3 || (codecCapabilities != null && m00.o >= 21 && codecCapabilities.isFeatureSupported("secure-playback"))) {
            z4 = true;
        }
        this.m0 = z4;
    }

    private int m() {
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        if (m00.o < 23 || (codecCapabilities = this.oo) == null) {
            return -1;
        }
        return codecCapabilities.getMaxSupportedInstances();
    }

    private void n(String str) {
        Log.d("MediaCodecInfo", "NoSupport [" + str + "] [" + this.n + ", " + this.o0 + "] [" + m00.oo + "]");
    }

    public static o o(String str) {
        return new o(str, null, null, true, false, false);
    }

    private void o0(String str) {
        Log.d("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.n + ", " + this.o0 + "] [" + m00.oo + "]");
    }

    @TargetApi(21)
    private static boolean om(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    @TargetApi(23)
    private static int on(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.getMaxSupportedInstances();
    }

    private static boolean oo(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return m00.o >= 21 && codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean n(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return m00.o >= 21 && codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private static o o(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return new o(str, str2, codecCapabilities, false, false, false);
    }

    @TargetApi(21)
    private static boolean o0(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    public static o o(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        return new o(str, str2, codecCapabilities, false, z, z2);
    }

    public final boolean m(String str) {
        String strN;
        if (str == null || this.o0 == null || (strN = nn.n(str)) == null) {
            return true;
        }
        if (!this.o0.equals(strN)) {
            n("codec.mime " + str + ", " + strN);
            return false;
        }
        Pair<Integer, Integer> pairO = o0.o(str);
        if (pairO == null) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : o()) {
            if (codecProfileLevel.profile == ((Integer) pairO.first).intValue() && codecProfileLevel.level >= ((Integer) pairO.second).intValue()) {
                return true;
            }
        }
        n("codec.profileLevel, " + str + ", " + strN);
        return false;
    }

    public final MediaCodecInfo.CodecProfileLevel[] o() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.oo;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    @TargetApi(21)
    public final boolean o(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.oo;
        if (codecCapabilities == null) {
            n("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            n("sizeAndRate.vCaps");
            return false;
        }
        if (o(videoCapabilities, i, i2, d)) {
            return true;
        }
        if (i < i2 && o(videoCapabilities, i2, i, d)) {
            Log.d("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i + TextureRenderKeys.KEY_IS_X + i2 + TextureRenderKeys.KEY_IS_X + d) + "] [" + this.n + ", " + this.o0 + "] [" + m00.oo + "]");
            return true;
        }
        n("sizeAndRate.support, " + i + TextureRenderKeys.KEY_IS_X + i2 + TextureRenderKeys.KEY_IS_X + d);
        return false;
    }

    @TargetApi(21)
    public final boolean m(int i) {
        int i2;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.oo;
        if (codecCapabilities == null) {
            n("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            n("channelCount.aCaps");
            return false;
        }
        String str = this.n;
        String str2 = this.o0;
        int maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
        if (maxInputChannelCount <= 1 && ((m00.o < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
            if ("audio/ac3".equals(str2)) {
                i2 = 6;
            } else {
                i2 = "audio/eac3".equals(str2) ? 16 : 30;
            }
            Log.w("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i2 + "]");
            maxInputChannelCount = i2;
        }
        if (maxInputChannelCount >= i) {
            return true;
        }
        n("channelCount.support, ".concat(String.valueOf(i)));
        return false;
    }

    @TargetApi(21)
    public final Point o(int i, int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.oo;
        if (codecCapabilities == null) {
            n("align.caps");
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            n("align.vCaps");
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(m00.o(i, widthAlignment) * widthAlignment, m00.o(i2, heightAlignment) * heightAlignment);
    }

    @TargetApi(21)
    public final boolean o(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.oo;
        if (codecCapabilities == null) {
            n("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            n("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        }
        n("sampleRate.support, ".concat(String.valueOf(i)));
        return false;
    }

    private static int o(String str, String str2, int i) {
        int i2;
        if (i > 1 || ((m00.o >= 26 && i > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i;
        }
        if ("audio/ac3".equals(str2)) {
            i2 = 6;
        } else {
            i2 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        Log.w("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + "]");
        return i2;
    }

    @TargetApi(19)
    private static boolean m(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private static boolean o(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return m00.o >= 19 && codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    @TargetApi(21)
    private static boolean o(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        if (d != -1.0d && d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            return videoCapabilities.areSizeAndRateSupported(i, i2, d);
        }
        return videoCapabilities.isSizeSupported(i, i2);
    }
}
