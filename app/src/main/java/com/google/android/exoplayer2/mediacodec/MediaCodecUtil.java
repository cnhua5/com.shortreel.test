package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.MimeTypes;
import com.adjust.sdk.Constants;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.oOOoooOOoo;
import com.google.common.base.AbstractC5168oOoOoOoO;
import com.google.common.collect.Oo00oOo00o;
import com.thinkup.expressad.foundation.on.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p184o00Oo00O.C6181oOoOoOoO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.OOo0OOo0;

/* loaded from: classes4.dex */
public abstract class MediaCodecUtil {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Pattern f10534oOooOoOooO = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final HashMap f10535oOooooOooo = new HashMap();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int f10533oOoOoOoO = -1;

    public static class DecoderQueryException extends Exception {
        public DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o implements oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f10536oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public MediaCodecInfo[] f10537oOooooOooo;

        public O000oO000o(boolean z, boolean z2) {
            this.f10536oOooOoOooO = (z || z2) ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.oOoOoOoO
        public int getCodecCount() {
            m8820oOooOoOooO();
            return this.f10537oOooooOooo.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.oOoOoOoO
        public MediaCodecInfo getCodecInfoAt(int i) {
            m8820oOooOoOooO();
            return this.f10537oOooooOooo[i];
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.oOoOoOoO
        public boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.oOoOoOoO
        public boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final void m8820oOooOoOooO() {
            if (this.f10537oOooooOooo == null) {
                this.f10537oOooooOooo = new MediaCodecList(this.f10536oOooOoOooO).getCodecInfos();
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.oOoOoOoO
        public boolean secureDecodersExplicit() {
            return true;
        }
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$O00ooťO00ooӂť, reason: invalid class name */
    public interface O00ooO00oo {
        int getScore(Object obj);
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo implements oOoOoOoO {
        public oOOoooOOoo() {
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.oOoOoOoO
        public int getCodecCount() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.oOoOoOoO
        public MediaCodecInfo getCodecInfoAt(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.oOoOoOoO
        public boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.oOoOoOoO
        public boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.oOoOoOoO
        public boolean secureDecodersExplicit() {
            return false;
        }
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        int getCodecCount();

        MediaCodecInfo getCodecInfoAt(int i);

        boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean secureDecodersExplicit();
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4827oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final boolean f10538oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f10539oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean f10540oOooooOooo;

        public C4827oOooooOooo(String str, boolean z, boolean z2) {
            this.f10539oOooOoOooO = str;
            this.f10540oOooooOooo = z;
            this.f10538oOoOoOoO = z2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == C4827oOooooOooo.class) {
                C4827oOooooOooo c4827oOooooOooo = (C4827oOooooOooo) obj;
                if (TextUtils.equals(this.f10539oOooOoOooO, c4827oOooooOooo.f10539oOooOoOooO) && this.f10540oOooooOooo == c4827oOooooOooo.f10540oOooooOooo && this.f10538oOoOoOoO == c4827oOooooOooo.f10538oOoOoOoO) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f10539oOooOoOooO.hashCode() + 31) * 31) + (this.f10540oOooooOooo ? 1231 : 1237)) * 31) + (this.f10538oOoOoOoO ? 1231 : 1237);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m8780O000oO000o(String str, List list) {
        if ("audio/raw".equals(str)) {
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 26 && AbstractC6462OooOoOooOo.f17703oOooooOooo.equals("R9") && list.size() == 1 && ((com.google.android.exoplayer2.mediacodec.oOOoooOOoo) list.get(0)).f10554oOooOoOooO.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(com.google.android.exoplayer2.mediacodec.oOOoooOOoo.m8840OoOoOoOo("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            m8813OooOoOooOo(list, new O00ooO00oo() { // from class: OO0oȽOO0oݨȽ.O0o00ŬO0o00̹Ŭ
                @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.O00ooO00oo
                public final int getScore(Object obj) {
                    return MediaCodecUtil.m8819oOooooOooo((oOOoooOOoo) obj);
                }
            });
        }
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i < 21 && list.size() > 1) {
            String str2 = ((com.google.android.exoplayer2.mediacodec.oOOoooOOoo) list.get(0)).f10554oOooOoOooO;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m8813OooOoOooOo(list, new O00ooO00oo() { // from class: OO0oȽOO0oݨȽ.O0o0OŮO0o0OࢎŮ
                    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.O00ooO00oo
                    public final int getScore(Object obj) {
                        return MediaCodecUtil.m8817oOoOoOoO((oOOoooOOoo) obj);
                    }
                });
            }
        }
        if (i >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((com.google.android.exoplayer2.mediacodec.oOOoooOOoo) list.get(0)).f10554oOooOoOooO)) {
            return;
        }
        list.add((com.google.android.exoplayer2.mediacodec.oOOoooOOoo) list.remove(0));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m8781O00ooO00oo(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m8782O0O0oO0O0o(int i) {
        switch (i) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static int m8783O0OOoO0OOo(int i) {
        if (i == 1 || i == 2) {
            return 25344;
        }
        switch (i) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static int m8784O0Oo0O0Oo0(int i) {
        if (i == 66) {
            return 1;
        }
        if (i == 77) {
            return 2;
        }
        if (i == 88) {
            return 4;
        }
        if (i == 100) {
            return 8;
        }
        if (i == 110) {
            return 16;
        }
        if (i != 122) {
            return i != 244 ? -1 : 64;
        }
        return 32;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static Integer m8785O0OooO0Ooo(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static Integer m8786O0o00O0o00(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static Pair m8787O0o0OO0o0O(String str, String[] strArr) {
        int iM8812Ooo0oOoo0o;
        if (strArr.length != 3) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(OOo0OOo0.m17434oOoOoOoO(Integer.parseInt(strArr[1], 16))) && (iM8812Ooo0oOoo0o = m8812Ooo0oOoo0o(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair(Integer.valueOf(iM8812Ooo0oOoo0o), 0);
            }
        } catch (NumberFormatException unused) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static String m8788O0o0oO0o0o(C4857o0o0o0o0 c4857o0o0o0o0) {
        Pair pairM8792O0oo0O0oo0;
        if ("audio/eac3-joc".equals(c4857o0o0o0o0.f10920O0oOOO0oOO)) {
            return "audio/eac3";
        }
        if (!MimeTypes.VIDEO_DOLBY_VISION.equals(c4857o0o0o0o0.f10920O0oOOO0oOO) || (pairM8792O0oo0O0oo0 = m8792O0oo0O0oo0(c4857o0o0o0o0)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairM8792O0oo0O0oo0.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        return null;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static Pair m8789O0oO0O0oO0(String str, String[] strArr, C6181oOoOoOoO c6181oOoOoOoO) throws NumberFormatException {
        int i;
        if (strArr.length < 4) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        try {
            int i2 = Integer.parseInt(strArr[1]);
            int i3 = Integer.parseInt(strArr[2].substring(0, 2));
            int i4 = Integer.parseInt(strArr[3]);
            if (i2 != 0) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Unknown AV1 profile: " + i2);
                return null;
            }
            if (i4 != 8 && i4 != 10) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Unknown AV1 bit depth: " + i4);
                return null;
            }
            int i5 = i4 != 8 ? (c6181oOoOoOoO == null || !(c6181oOoOoOoO.f16373O0O0oO0O0o != null || (i = c6181oOoOoOoO.f16372O00ooO00oo) == 7 || i == 6)) ? 2 : 4096 : 1;
            int iM8781O00ooO00oo = m8781O00ooO00oo(i3);
            if (iM8781O00ooO00oo != -1) {
                return new Pair(Integer.valueOf(i5), Integer.valueOf(iM8781O00ooO00oo));
            }
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Unknown AV1 level: " + i3);
            return null;
        } catch (NumberFormatException unused) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static Pair m8790O0oOOO0oOO(String str, String[] strArr) throws NumberFormatException {
        int i;
        int i2;
        if (strArr.length < 2) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i2 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i3 = Integer.parseInt(strArr[1]);
                i = Integer.parseInt(strArr[2]);
                i2 = i3;
            }
            int iM8784O0Oo0O0Oo0 = m8784O0Oo0O0Oo0(i2);
            if (iM8784O0Oo0O0Oo0 == -1) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Unknown AVC profile: " + i2);
                return null;
            }
            int iM8782O0O0oO0O0o = m8782O0O0oO0O0o(i);
            if (iM8782O0O0oO0O0o != -1) {
                return new Pair(Integer.valueOf(iM8784O0Oo0O0Oo0), Integer.valueOf(iM8782O0O0oO0O0o));
            }
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Unknown AVC level: " + i);
            return null;
        } catch (NumberFormatException unused) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static String m8791O0oOoO0oOo(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals(MimeTypes.VIDEO_DOLBY_VISION)) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair m8792O0oo0O0oo0(com.google.android.exoplayer2.C4857o0o0o0o0 r6) {
        /*
            java.lang.String r0 = r6.f10917O0o0OO0o0O
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.String r2 = "\\."
            java.lang.String[] r0 = r0.split(r2)
            java.lang.String r2 = "video/dolby-vision"
            java.lang.String r3 = r6.f10920O0oOOO0oOO
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L1d
            java.lang.String r6 = r6.f10917O0o0OO0o0O
            android.util.Pair r6 = m8798Oo00oOo00o(r6, r0)
            return r6
        L1d:
            r2 = 0
            r3 = r0[r2]
            r3.getClass()
            int r4 = r3.hashCode()
            r5 = -1
            switch(r4) {
                case 3004662: goto L6f;
                case 3006243: goto L64;
                case 3006244: goto L59;
                case 3199032: goto L4e;
                case 3214780: goto L43;
                case 3356560: goto L38;
                case 3624515: goto L2d;
                default: goto L2b;
            }
        L2b:
            r2 = r5
            goto L78
        L2d:
            java.lang.String r2 = "vp09"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L36
            goto L2b
        L36:
            r2 = 6
            goto L78
        L38:
            java.lang.String r2 = "mp4a"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L41
            goto L2b
        L41:
            r2 = 5
            goto L78
        L43:
            java.lang.String r2 = "hvc1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L4c
            goto L2b
        L4c:
            r2 = 4
            goto L78
        L4e:
            java.lang.String r2 = "hev1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L57
            goto L2b
        L57:
            r2 = 3
            goto L78
        L59:
            java.lang.String r2 = "avc2"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L62
            goto L2b
        L62:
            r2 = 2
            goto L78
        L64:
            java.lang.String r2 = "avc1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L6d
            goto L2b
        L6d:
            r2 = 1
            goto L78
        L6f:
            java.lang.String r4 = "av01"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L78
            goto L2b
        L78:
            switch(r2) {
                case 0: goto L9a;
                case 1: goto L93;
                case 2: goto L93;
                case 3: goto L8a;
                case 4: goto L8a;
                case 5: goto L83;
                case 6: goto L7c;
                default: goto L7b;
            }
        L7b:
            return r1
        L7c:
            java.lang.String r6 = r6.f10917O0o0OO0o0O
            android.util.Pair r6 = m8800Oo0OoOo0Oo(r6, r0)
            return r6
        L83:
            java.lang.String r6 = r6.f10917O0o0OO0o0O
            android.util.Pair r6 = m8787O0o0OO0o0O(r6, r0)
            return r6
        L8a:
            java.lang.String r1 = r6.f10917O0o0OO0o0O
            o00Oɝo00Oඉɝ.oOoOŞoOoO๓Ş r6 = r6.f10932Oo0oOOo0oO
            android.util.Pair r6 = m8799Oo0OOOo0OO(r1, r0, r6)
            return r6
        L93:
            java.lang.String r6 = r6.f10917O0o0OO0o0O
            android.util.Pair r6 = m8790O0oOOO0oOO(r6, r0)
            return r6
        L9a:
            java.lang.String r1 = r6.f10917O0o0OO0o0O
            o00Oɝo00Oඉɝ.oOoOŞoOoO๓Ş r6 = r6.f10932Oo0oOOo0oO
            android.util.Pair r6 = m8789O0oO0O0oO0(r1, r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.m8792O0oo0O0oo0(com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ):android.util.Pair");
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static synchronized List m8793O0oooO0ooo(String str, boolean z, boolean z2) {
        try {
            C4827oOooooOooo c4827oOooooOooo = new C4827oOooooOooo(str, z, z2);
            HashMap map = f10535oOooooOooo;
            List list = (List) map.get(c4827oOooooOooo);
            if (list != null) {
                return list;
            }
            int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
            ArrayList arrayListM8795OOOoOOOo = m8795OOOoOOOo(c4827oOooooOooo, i >= 21 ? new O000oO000o(z, z2) : new oOOoooOOoo());
            if (z && arrayListM8795OOOoOOOo.isEmpty() && 21 <= i && i <= 23) {
                arrayListM8795OOOoOOOo = m8795OOOoOOOo(c4827oOooooOooo, new oOOoooOOoo());
                if (!arrayListM8795OOOoOOOo.isEmpty()) {
                    AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((com.google.android.exoplayer2.mediacodec.oOOoooOOoo) arrayListM8795OOOoOOOo.get(0)).f10554oOooOoOooO);
                }
            }
            m8780O000oO000o(str, arrayListM8795OOOoOOOo);
            Oo00oOo00o oo00oOo00oM10879O0oO0O0oO0 = Oo00oOo00o.m10879O0oO0O0oO0(arrayListM8795OOOoOOOo);
            map.put(c4827oOooooOooo, oo00oOo00oM10879O0oO0O0oO0);
            return oo00oOo00oM10879O0oO0O0oO0;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static com.google.android.exoplayer2.mediacodec.oOOoooOOoo m8794O0ooO0oo(String str, boolean z, boolean z2) {
        List listM8793O0oooO0ooo = m8793O0oooO0ooo(str, z, z2);
        if (listM8793O0oooO0ooo.isEmpty()) {
            return null;
        }
        return (com.google.android.exoplayer2.mediacodec.oOOoooOOoo) listM8793O0oooO0ooo.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b A[PHI: r16
  0x008b: PHI (r16v9 boolean) = (r16v5 boolean), (r16v11 boolean) binds: [B:41:0x009b, B:33:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fa A[Catch: Exception -> 0x0144, TRY_ENTER, TryCatch #4 {Exception -> 0x0144, blocks: (B:3:0x0008, B:5:0x001b, B:68:0x0119, B:8:0x002b, B:11:0x0036, B:62:0x00f2, B:65:0x00fa, B:67:0x0100, B:69:0x0121, B:70:0x0142), top: B:83:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0121 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList m8795OOOoOOOo(com.google.android.exoplayer2.mediacodec.MediaCodecUtil.C4827oOooooOooo r19, com.google.android.exoplayer2.mediacodec.MediaCodecUtil.oOoOoOoO r20) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.m8795OOOoOOOo(com.google.android.exoplayer2.mediacodec.MediaCodecUtil$oOoooĚoOoooюĚ, com.google.android.exoplayer2.mediacodec.MediaCodecUtil$oOoOŞoOoO๓Ş):java.util.ArrayList");
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static List m8796OOo0OOo0(List list, final C4857o0o0o0o0 c4857o0o0o0o0) {
        ArrayList arrayList = new ArrayList(list);
        m8813OooOoOooOo(arrayList, new O00ooO00oo() { // from class: OO0oȽOO0oݨȽ.O0o0oůO0o0oͻů
            @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.O00ooO00oo
            public final int getScore(Object obj) {
                return MediaCodecUtil.m8816oOOoooOOoo(c4857o0o0o0o0, (oOOoooOOoo) obj);
            }
        });
        return arrayList;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static com.google.android.exoplayer2.mediacodec.oOOoooOOoo m8797OOoOOOoO() {
        return m8794O0ooO0oo("audio/raw", false, false);
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static Pair m8798Oo00oOo00o(String str, String[] strArr) {
        if (strArr.length < 3) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f10534oOooOoOooO.matcher(strArr[1]);
        if (!matcher.matches()) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numM8786O0o00O0o00 = m8786O0o00O0o00(strGroup);
        if (numM8786O0o00O0o00 == null) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numM8785O0OooO0Ooo = m8785O0OooO0Ooo(str2);
        if (numM8785O0OooO0Ooo != null) {
            return new Pair(numM8786O0o00O0o00, numM8785O0OooO0Ooo);
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static Pair m8799Oo0OOOo0OO(String str, String[] strArr, C6181oOoOoOoO c6181oOoOoOoO) {
        if (strArr.length < 4) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i = 1;
        Matcher matcher = f10534oOooOoOooO.matcher(strArr[1]);
        if (!matcher.matches()) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i = (c6181oOoOoOoO == null || c6181oOoOoOoO.f16372O00ooO00oo != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        Integer numM8801Oo0o0Oo0o0 = m8801Oo0o0Oo0o0(str2);
        if (numM8801Oo0o0Oo0o0 != null) {
            return new Pair(Integer.valueOf(i), numM8801Oo0o0Oo0o0);
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Unknown HEVC level string: " + str2);
        return null;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static Pair m8800Oo0OoOo0Oo(String str, String[] strArr) throws NumberFormatException {
        if (strArr.length < 3) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i = Integer.parseInt(strArr[1]);
            int i2 = Integer.parseInt(strArr[2]);
            int iM8815OoooOooo = m8815OoooOooo(i);
            if (iM8815OoooOooo == -1) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Unknown VP9 profile: " + i);
                return null;
            }
            int iM8814Oooo0Oooo0 = m8814Oooo0Oooo0(i2);
            if (iM8814Oooo0Oooo0 != -1) {
                return new Pair(Integer.valueOf(iM8815OoooOooo), Integer.valueOf(iM8814Oooo0Oooo0));
            }
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Unknown VP9 level: " + i2);
            return null;
        } catch (NumberFormatException unused) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public static Integer m8801Oo0o0Oo0o0(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static boolean m8802Oo0oOOo0oO(MediaCodecInfo mediaCodecInfo) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 29 && m8805OoO0OoO0(mediaCodecInfo);
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public static boolean m8803OoO0OOoO0O(MediaCodecInfo mediaCodecInfo, String str) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 29 ? m8806OoOO0OoOO0(mediaCodecInfo) : !m8809OoOoOoOo(mediaCodecInfo, str);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public static boolean m8804OoO0oOoO0o(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = AbstractC6462OooOoOooOo.f17703oOooooOooo;
            if ("a70".equals(str3) || ("Xiaomi".equals(AbstractC6462OooOoOooOo.f17701oOoOoOoO) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = AbstractC6462OooOoOooOo.f17703oOooooOooo;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = AbstractC6462OooOoOooOo.f17703oOooooOooo;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && Constants.REFERRER_API_SAMSUNG.equals(AbstractC6462OooOoOooOo.f17701oOoOoOoO))) {
            String str6 = AbstractC6462OooOoOooOo.f17703oOooooOooo;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i <= 19 && "OMX.SEC.vp8.dec".equals(str) && Constants.REFERRER_API_SAMSUNG.equals(AbstractC6462OooOoOooOo.f17701oOoOoOoO)) {
            String str7 = AbstractC6462OooOoOooOo.f17703oOooooOooo;
            if (str7.startsWith(o.mno) || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i <= 19 && AbstractC6462OooOoOooOo.f17703oOooooOooo.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public static boolean m8805OoO0OoO0(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public static boolean m8806OoOO0OoOO0(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public static boolean m8807OoOoOOoOoO(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public static boolean m8808OoOooOoOoo(MediaCodecInfo mediaCodecInfo) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 29) {
            return m8810Ooo00Ooo00(mediaCodecInfo);
        }
        String strM10735O000oO000o = AbstractC5168oOoOoOoO.m10735O000oO000o(mediaCodecInfo.getName());
        return (strM10735O000oO000o.startsWith("omx.google.") || strM10735O000oO000o.startsWith("c2.android.") || strM10735O000oO000o.startsWith("c2.google.")) ? false : true;
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public static boolean m8809OoOoOoOo(MediaCodecInfo mediaCodecInfo, String str) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 29) {
            return m8807OoOoOOoOoO(mediaCodecInfo);
        }
        if (OOo0OOo0.m17428O0OOoO0OOo(str)) {
            return true;
        }
        String strM10735O000oO000o = AbstractC5168oOoOoOoO.m10735O000oO000o(mediaCodecInfo.getName());
        if (strM10735O000oO000o.startsWith("arc.")) {
            return false;
        }
        return strM10735O000oO000o.startsWith("omx.google.") || strM10735O000oO000o.startsWith("omx.ffmpeg.") || (strM10735O000oO000o.startsWith("omx.sec.") && strM10735O000oO000o.contains(".sw.")) || strM10735O000oO000o.equals("omx.qcom.video.decoder.hevcswvdec") || strM10735O000oO000o.startsWith("c2.android.") || strM10735O000oO000o.startsWith("c2.google.") || !(strM10735O000oO000o.startsWith("omx.") || strM10735O000oO000o.startsWith("c2."));
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public static boolean m8810Ooo00Ooo00(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public static int m8811Ooo0OOoo0O() {
        if (f10533oOoOoOoO == -1) {
            int iMax = 0;
            com.google.android.exoplayer2.mediacodec.oOOoooOOoo ooooooooooM8794O0ooO0oo = m8794O0ooO0oo("video/avc", false, false);
            if (ooooooooooM8794O0ooO0oo != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM8845O0OOoO0OOo = ooooooooooM8794O0ooO0oo.m8845O0OOoO0OOo();
                int length = codecProfileLevelArrM8845O0OOoO0OOo.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(m8783O0OOoO0OOo(codecProfileLevelArrM8845O0OOoO0OOo[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 ? 345600 : 172800);
            }
            f10533oOoOoOoO = iMax;
        }
        return f10533oOoOoOoO;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public static int m8812Ooo0oOoo0o(int i) {
        int i2 = 17;
        if (i != 17) {
            i2 = 20;
            if (i != 20) {
                i2 = 23;
                if (i != 23) {
                    i2 = 29;
                    if (i != 29) {
                        i2 = 39;
                        if (i != 39) {
                            i2 = 42;
                            if (i != 42) {
                                switch (i) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i2;
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public static void m8813OooOoOooOo(List list, final O00ooO00oo o00ooO00oo) {
        Collections.sort(list, new Comparator() { // from class: OO0oȽOO0oݨȽ.O0oO0űO0oO0ƙű
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MediaCodecUtil.m8818oOooOoOooO(o00ooO00oo, obj, obj2);
            }
        });
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public static int m8814Oooo0Oooo0(int i) {
        if (i == 10) {
            return 1;
        }
        if (i == 11) {
            return 2;
        }
        if (i == 20) {
            return 4;
        }
        if (i == 21) {
            return 8;
        }
        if (i == 30) {
            return 16;
        }
        if (i == 31) {
            return 32;
        }
        if (i == 40) {
            return 64;
        }
        if (i == 41) {
            return 128;
        }
        if (i == 50) {
            return 256;
        }
        if (i == 51) {
            return 512;
        }
        switch (i) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public static int m8815OoooOooo(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? -1 : 8;
        }
        return 4;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ int m8816oOOoooOOoo(C4857o0o0o0o0 c4857o0o0o0o0, com.google.android.exoplayer2.mediacodec.oOOoooOOoo oooooooooo) {
        return oooooooooo.m8849O0oO0O0oO0(c4857o0o0o0o0) ? 1 : 0;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ int m8817oOoOoOoO(com.google.android.exoplayer2.mediacodec.oOOoooOOoo oooooooooo) {
        return oooooooooo.f10554oOooOoOooO.startsWith("OMX.google") ? 1 : 0;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ int m8818oOooOoOooO(O00ooO00oo o00ooO00oo, Object obj, Object obj2) {
        return o00ooO00oo.getScore(obj2) - o00ooO00oo.getScore(obj);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ int m8819oOooooOooo(com.google.android.exoplayer2.mediacodec.oOOoooOOoo oooooooooo) {
        String str = oooooooooo.f10554oOooOoOooO;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }
}
