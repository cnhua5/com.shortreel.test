package com.google.android.exoplayer2.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.mediacodec.O00ooO00oo;
import androidx.media3.exoplayer.mediacodec.O0O0oO0O0o;
import androidx.media3.exoplayer.mediacodec.O0OOoO0OOo;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.ss.texturerender.TextureRenderKeys;
import java.util.List;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.OOo0OOo0;

/* renamed from: com.google.android.exoplayer2.mediacodec.oOOooşoOOooವş */
/* loaded from: classes4.dex */
public final class oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š */
    public final boolean f10545O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final boolean f10546O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final boolean f10547O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final boolean f10548O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final boolean f10549O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final boolean f10550O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final boolean f10551O0o00O0o00;

    /* renamed from: oOOooşoOOooವş */
    public final MediaCodecInfo.CodecCapabilities f10552oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final String f10553oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final String f10554oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final String f10555oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.mediacodec.oOOooşoOOooವş$oOooOęoOooOၑę */
    public static final class oOooOoOooO {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę */
        public static int m8858oOooOoOooO(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
            List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty() || oOOoooOOoo.m8837OoO0oOoO0o()) {
                return 0;
            }
            O0O0oO0O0o.m5359oOooOoOooO();
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointM5358oOooOoOooO = O00ooO00oo.m5358oOooOoOooO(i, i2, (int) d);
            for (int i3 = 0; i3 < supportedPerformancePoints.size(); i3++) {
                if (O0OOoO0OOo.m5360oOooOoOooO(supportedPerformancePoints.get(i3)).covers(performancePointM5358oOooOoOooO)) {
                    return 2;
                }
            }
            return 1;
        }
    }

    public oOOoooOOoo(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f10554oOooOoOooO = (String) AbstractC6466oOooOoOooO.m17693O000oO000o(str);
        this.f10555oOooooOooo = str2;
        this.f10553oOoOoOoO = str3;
        this.f10552oOOoooOOoo = codecCapabilities;
        this.f10548O0OOoO0OOo = z;
        this.f10549O0Oo0O0Oo0 = z2;
        this.f10550O0OooO0Ooo = z3;
        this.f10545O000oO000o = z4;
        this.f10546O00ooO00oo = z5;
        this.f10547O0O0oO0O0o = z6;
        this.f10551O0o00O0o00 = OOo0OOo0.m17431O0o00O0o00(str2);
    }

    /* renamed from: O000oŠO000o͗Š */
    public static boolean m8826O000oO000o(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point pointM8841oOOoooOOoo = m8841oOOoooOOoo(videoCapabilities, i, i2);
        int i3 = pointM8841oOOoooOOoo.x;
        int i4 = pointM8841oOOoooOOoo.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static MediaCodecInfo.CodecProfileLevel[] m8827O0O0oO0O0o(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        int i = iIntValue >= 180000000 ? 1024 : iIntValue >= 120000000 ? 512 : iIntValue >= 60000000 ? 256 : iIntValue >= 30000000 ? 128 : iIntValue >= 18000000 ? 64 : iIntValue >= 12000000 ? 32 : iIntValue >= 7200000 ? 16 : iIntValue >= 3600000 ? 8 : iIntValue >= 1800000 ? 4 : iIntValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static boolean m8828O0Oo0O0Oo0(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 19 && m8829O0OooO0Ooo(codecCapabilities);
    }

    /* renamed from: O0OooūO0Oooېū */
    public static boolean m8829O0OooO0Ooo(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static boolean m8830O0oooO0ooo(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 && m8831OOOoOOOo(codecCapabilities);
    }

    /* renamed from: OOOoźOOOoօź */
    public static boolean m8831OOOoOOOo(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static boolean m8832OOo0OOo0(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 && m8833OOoOOOoO(codecCapabilities);
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static boolean m8833OOoOOOoO(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public static boolean m8834Oo0o0Oo0o0(String str) {
        return "audio/opus".equals(str);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public static boolean m8835Oo0oOOo0oO(String str) {
        return AbstractC6462OooOoOooOo.f17700oOOoooOOoo.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public static boolean m8836OoO0OOoO0O(String str, int i) {
        if (!"video/hevc".equals(str) || 2 != i) {
            return false;
        }
        String str2 = AbstractC6462OooOoOooOo.f17703oOooooOooo;
        return "sailfish".equals(str2) || "marlin".equals(str2);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public static boolean m8837OoO0oOoO0o() {
        String str = AbstractC6462OooOoOooOo.f17703oOooooOooo;
        if (str.equals("sabrina") || str.equals("boreal")) {
            return true;
        }
        String str2 = AbstractC6462OooOoOooOo.f17700oOOoooOOoo;
        return str2.startsWith("Lenovo TB-X605") || str2.startsWith("Lenovo TB-X606") || str2.startsWith("Lenovo TB-X616");
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public static boolean m8838OoO0OoO0(String str) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO > 22) {
            return false;
        }
        String str2 = AbstractC6462OooOoOooOo.f17700oOOoooOOoo;
        if ("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) {
            return "OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str);
        }
        return false;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public static boolean m8839OoOO0OoOO0(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(AbstractC6462OooOoOooOo.f17703oOooooOooo)) ? false : true;
    }

    /* renamed from: OoOoƒOoOoतƒ */
    public static oOOoooOOoo m8840OoOoOoOo(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        String str4;
        String str5;
        MediaCodecInfo.CodecCapabilities codecCapabilities2;
        boolean z7;
        boolean z8;
        boolean z9;
        String str6;
        boolean z10 = (z4 || codecCapabilities == null || !m8828O0Oo0O0Oo0(codecCapabilities) || m8838OoO0OoO0(str)) ? false : true;
        boolean z11 = codecCapabilities != null && m8832OOo0OOo0(codecCapabilities);
        if (z5 || (codecCapabilities != null && m8830O0oooO0ooo(codecCapabilities))) {
            z6 = true;
            str4 = str;
            str5 = str3;
            codecCapabilities2 = codecCapabilities;
            z7 = z;
            z8 = z2;
            z9 = z3;
            str6 = str2;
        } else {
            z6 = false;
            str6 = str2;
            str5 = str3;
            codecCapabilities2 = codecCapabilities;
            z7 = z;
            z8 = z2;
            z9 = z3;
            str4 = str;
        }
        return new oOOoooOOoo(str4, str6, str5, codecCapabilities2, z7, z8, z9, z10, z11, z6);
    }

    /* renamed from: oOOooşoOOooವş */
    public static Point m8841oOOoooOOoo(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(AbstractC6462OooOoOooOo.m17591O0o0OO0o0O(i, widthAlignment) * widthAlignment, AbstractC6462OooOoOooOo.m17591O0o0OO0o0O(i2, heightAlignment) * heightAlignment);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static int m8843oOooooOooo(String str, String str2, int i) {
        if (i > 1 || ((AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 26 && i > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i;
        }
        int i2 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + "]");
        return i2;
    }

    /* renamed from: O00ooťO00ooӂť */
    public p039O0ooOO0ooO.O0O0oO0O0o m8844O00ooO00oo(C4857o0o0o0o0 c4857o0o0o0o0, C4857o0o0o0o0 c4857o0o0o0o02) {
        C4857o0o0o0o0 c4857o0o0o0o03;
        C4857o0o0o0o0 c4857o0o0o0o04;
        int i = !AbstractC6462OooOoOooOo.m17674oOoOoOoO(c4857o0o0o0o0.f10920O0oOOO0oOO, c4857o0o0o0o02.f10920O0oOOO0oOO) ? 8 : 0;
        if (this.f10551O0o00O0o00) {
            if (c4857o0o0o0o0.f10928Oo00oOo00o != c4857o0o0o0o02.f10928Oo00oOo00o) {
                i |= 1024;
            }
            if (!this.f10545O000oO000o && (c4857o0o0o0o0.f10925OOOoOOOo != c4857o0o0o0o02.f10925OOOoOOOo || c4857o0o0o0o0.f10926OOo0OOo0 != c4857o0o0o0o02.f10926OOo0OOo0)) {
                i |= 512;
            }
            if (!AbstractC6462OooOoOooOo.m17674oOoOoOoO(c4857o0o0o0o0.f10932Oo0oOOo0oO, c4857o0o0o0o02.f10932Oo0oOOo0oO)) {
                i |= 2048;
            }
            if (m8835Oo0oOOo0oO(this.f10554oOooOoOooO) && !c4857o0o0o0o0.m9206O0O0oO0O0o(c4857o0o0o0o02)) {
                i |= 2;
            }
            if (i == 0) {
                return new p039O0ooOO0ooO.O0O0oO0O0o(this.f10554oOooOoOooO, c4857o0o0o0o0, c4857o0o0o0o02, c4857o0o0o0o0.m9206O0O0oO0O0o(c4857o0o0o0o02) ? 3 : 2, 0);
            }
            c4857o0o0o0o03 = c4857o0o0o0o0;
            c4857o0o0o0o04 = c4857o0o0o0o02;
        } else {
            c4857o0o0o0o03 = c4857o0o0o0o0;
            c4857o0o0o0o04 = c4857o0o0o0o02;
            if (c4857o0o0o0o03.f10935OoO0OoO0 != c4857o0o0o0o04.f10935OoO0OoO0) {
                i |= 4096;
            }
            if (c4857o0o0o0o03.f10934OoO0oOoO0o != c4857o0o0o0o04.f10934OoO0oOoO0o) {
                i |= 8192;
            }
            if (c4857o0o0o0o03.f10933OoO0OOoO0O != c4857o0o0o0o04.f10933OoO0OOoO0O) {
                i |= 16384;
            }
            if (i == 0 && "audio/mp4a-latm".equals(this.f10555oOooooOooo)) {
                Pair pairM8792O0oo0O0oo0 = MediaCodecUtil.m8792O0oo0O0oo0(c4857o0o0o0o03);
                Pair pairM8792O0oo0O0oo02 = MediaCodecUtil.m8792O0oo0O0oo0(c4857o0o0o0o04);
                if (pairM8792O0oo0O0oo0 != null && pairM8792O0oo0O0oo02 != null) {
                    int iIntValue = ((Integer) pairM8792O0oo0O0oo0.first).intValue();
                    int iIntValue2 = ((Integer) pairM8792O0oo0O0oo02.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new p039O0ooOO0ooO.O0O0oO0O0o(this.f10554oOooOoOooO, c4857o0o0o0o03, c4857o0o0o0o04, 3, 0);
                    }
                }
            }
            if (!c4857o0o0o0o03.m9206O0O0oO0O0o(c4857o0o0o0o04)) {
                i |= 32;
            }
            if (m8834Oo0o0Oo0o0(this.f10555oOooooOooo)) {
                i |= 2;
            }
            if (i == 0) {
                return new p039O0ooOO0ooO.O0O0oO0O0o(this.f10554oOooOoOooO, c4857o0o0o0o03, c4857o0o0o0o04, 1, 0);
            }
        }
        return new p039O0ooOO0ooO.O0O0oO0O0o(this.f10554oOooOoOooO, c4857o0o0o0o03, c4857o0o0o0o04, 0, i);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public MediaCodecInfo.CodecProfileLevel[] m8845O0OOoO0OOo() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10552oOOoooOOoo;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public boolean m8846O0o00O0o00(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10552oOOoooOOoo;
        if (codecCapabilities == null) {
            m8856Oo0OoOo0Oo("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m8856Oo0OoOo0Oo("channelCount.aCaps");
            return false;
        }
        if (m8843oOooooOooo(this.f10554oOooOoOooO, this.f10555oOooooOooo, audioCapabilities.getMaxInputChannelCount()) >= i) {
            return true;
        }
        m8856Oo0OoOo0Oo("channelCount.support, " + i);
        return false;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public boolean m8847O0o0OO0o0O(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10552oOOoooOOoo;
        if (codecCapabilities == null) {
            m8856Oo0OoOo0Oo("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m8856Oo0OoOo0Oo("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        }
        m8856Oo0OoOo0Oo("sampleRate.support, " + i);
        return false;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public final boolean m8848O0o0oO0o0o(C4857o0o0o0o0 c4857o0o0o0o0, boolean z) {
        Pair pairM8792O0oo0O0oo0 = MediaCodecUtil.m8792O0oo0O0oo0(c4857o0o0o0o0);
        if (pairM8792O0oo0O0oo0 == null) {
            return true;
        }
        int iIntValue = ((Integer) pairM8792O0oo0O0oo0.first).intValue();
        int iIntValue2 = ((Integer) pairM8792O0oo0O0oo0.second).intValue();
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(c4857o0o0o0o0.f10920O0oOOO0oOO)) {
            if (!"video/avc".equals(this.f10555oOooooOooo)) {
                iIntValue = "video/hevc".equals(this.f10555oOooooOooo) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.f10551O0o00O0o00 && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM8845O0OOoO0OOo = m8845O0OOoO0OOo();
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO <= 23 && "video/x-vnd.on2.vp9".equals(this.f10555oOooooOooo) && codecProfileLevelArrM8845O0OOoO0OOo.length == 0) {
            codecProfileLevelArrM8845O0OOoO0OOo = m8827O0O0oO0O0o(this.f10552oOOoooOOoo);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrM8845O0OOoO0OOo) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z) && !m8836OoO0OOoO0O(this.f10555oOooooOooo, iIntValue))) {
                return true;
            }
        }
        m8856Oo0OoOo0Oo("codec.profileLevel, " + c4857o0o0o0o0.f10917O0o0OO0o0O + ", " + this.f10553oOoOoOoO);
        return false;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public boolean m8849O0oO0O0oO0(C4857o0o0o0o0 c4857o0o0o0o0) {
        return m8852O0oo0O0oo0(c4857o0o0o0o0) && m8848O0o0oO0o0o(c4857o0o0o0o0, false);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public boolean m8850O0oOOO0oOO(C4857o0o0o0o0 c4857o0o0o0o0) {
        int i;
        int i2;
        int i3;
        if (!m8852O0oo0O0oo0(c4857o0o0o0o0) || !m8848O0o0oO0o0o(c4857o0o0o0o0, true)) {
            return false;
        }
        if (!this.f10551O0o00O0o00) {
            return AbstractC6462OooOoOooOo.f17702oOooOoOooO < 21 || (((i = c4857o0o0o0o0.f10934OoO0oOoO0o) == -1 || m8847O0o0OO0o0O(i)) && ((i2 = c4857o0o0o0o0.f10935OoO0OoO0) == -1 || m8846O0o00O0o00(i2)));
        }
        int i4 = c4857o0o0o0o0.f10925OOOoOOOo;
        if (i4 <= 0 || (i3 = c4857o0o0o0o0.f10926OOo0OOo0) <= 0) {
            return true;
        }
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21) {
            return m8854Oo00oOo00o(i4, i3, c4857o0o0o0o0.f10927OOoOOOoO);
        }
        boolean z = i4 * i3 <= MediaCodecUtil.m8811Ooo0OOoo0O();
        if (!z) {
            m8856Oo0OoOo0Oo("legacyFrameSize, " + c4857o0o0o0o0.f10925OOOoOOOo + TextureRenderKeys.KEY_IS_X + c4857o0o0o0o0.f10926OOo0OOo0);
        }
        return z;
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public boolean m8851O0oOoO0oOo() {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 29 && "video/x-vnd.on2.vp9".equals(this.f10555oOooooOooo)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m8845O0OOoO0OOo()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final boolean m8852O0oo0O0oo0(C4857o0o0o0o0 c4857o0o0o0o0) {
        return this.f10555oOooooOooo.equals(c4857o0o0o0o0.f10920O0oOOO0oOO) || this.f10555oOooooOooo.equals(MediaCodecUtil.m8788O0o0oO0o0o(c4857o0o0o0o0));
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public boolean m8853O0ooO0oo(C4857o0o0o0o0 c4857o0o0o0o0) {
        if (this.f10551O0o00O0o00) {
            return this.f10545O000oO000o;
        }
        Pair pairM8792O0oo0O0oo0 = MediaCodecUtil.m8792O0oo0O0oo0(c4857o0o0o0o0);
        return pairM8792O0oo0O0oo0 != null && ((Integer) pairM8792O0oo0O0oo0.first).intValue() == 42;
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public boolean m8854Oo00oOo00o(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10552oOOoooOOoo;
        if (codecCapabilities == null) {
            m8856Oo0OoOo0Oo("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m8856Oo0OoOo0Oo("sizeAndRate.vCaps");
            return false;
        }
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 29) {
            int iM8858oOooOoOooO = oOooOoOooO.m8858oOooOoOooO(videoCapabilities, i, i2, d);
            if (iM8858oOooOoOooO == 2) {
                return true;
            }
            if (iM8858oOooOoOooO == 1) {
                m8856Oo0OoOo0Oo("sizeAndRate.cover, " + i + TextureRenderKeys.KEY_IS_X + i2 + "@" + d);
                return false;
            }
        }
        if (!m8826O000oO000o(videoCapabilities, i, i2, d)) {
            if (i >= i2 || !m8839OoOO0OoOO0(this.f10554oOooOoOooO) || !m8826O000oO000o(videoCapabilities, i2, i, d)) {
                m8856Oo0OoOo0Oo("sizeAndRate.support, " + i + TextureRenderKeys.KEY_IS_X + i2 + "@" + d);
                return false;
            }
            m8855Oo0OOOo0OO("sizeAndRate.rotated, " + i + TextureRenderKeys.KEY_IS_X + i2 + "@" + d);
        }
        return true;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public final void m8855Oo0OOOo0OO(String str) {
        AbstractC6447O0oo0O0oo0.m17415oOooooOooo("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f10554oOooOoOooO + ", " + this.f10555oOooooOooo + "] [" + AbstractC6462OooOoOooOo.f17689O000oO000o + "]");
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public final void m8856Oo0OoOo0Oo(String str) {
        AbstractC6447O0oo0O0oo0.m17415oOooooOooo("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f10554oOooOoOooO + ", " + this.f10555oOooooOooo + "] [" + AbstractC6462OooOoOooOo.f17689O000oO000o + "]");
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public Point m8857oOoOoOoO(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10552oOOoooOOoo;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m8841oOOoooOOoo(videoCapabilities, i, i2);
    }

    public String toString() {
        return this.f10554oOooOoOooO;
    }
}
