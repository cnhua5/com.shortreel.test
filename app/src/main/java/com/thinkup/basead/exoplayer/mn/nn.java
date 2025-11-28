package com.thinkup.basead.exoplayer.mn;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class nn {
    public static final String m = "audio";
    public static final String m0 = "video/avc";
    public static final String m00 = "audio/vnd.dts.hd;profile=lbr";
    public static final String m0m = "audio/opus";
    public static final String m0n = "audio/3gpp";
    public static final String m0o = "audio/vorbis";
    public static final String mm = "video/x-vnd.on2.vp8";
    public static final String mm0 = "audio/x-unknown";
    public static final String mmm = "text/x-ssa";
    public static final String mmn = "application/mp4";
    public static final String mmo = "text/vtt";
    public static final String mn = "video/x-vnd.on2.vp9";
    public static final String mn0 = "application/webm";
    public static final String mnm = "application/x-mpegURL";
    public static final String mnn = "application/vnd.ms-sstr+xml";
    public static final String mno = "application/dash+xml";
    public static final String mo = "video/hevc";
    public static final String mo0 = "audio/amr-wb";
    public static final String mom = "audio/alac";
    public static final String mon = "audio/gsm";
    public static final String moo = "audio/flac";
    public static final String n = "text";
    public static final String n0 = "video/mp4v-es";
    public static final String n00 = "application/id3";
    public static final String n0m = "application/cea-708";
    public static final String n0n = "application/x-subrip";
    public static final String n0o = "application/cea-608";
    public static final String nm = "video/mpeg2";
    public static final String nm0 = "application/x-rawcc";
    public static final String nmm = "application/pgs";
    public static final String nmn = "application/x-scte35";
    public static final String nmo = "application/vobsub";
    public static final String nn = "video/wvc1";
    public static final String nn0 = "application/x-camera-motion";
    public static final String nnm = "application/dvbsubs";
    public static final String nnn = "application/x-exif";
    public static final String nno = "application/x-emsg";
    public static final String no = "video/mpeg";
    public static final String no0 = "application/ttml+xml";
    public static final String nom = "application/x-mp4-vtt";
    public static final String non = "application/x-mp4-cea-608";
    public static final String noo = "application/x-quicktime-tx3g";
    public static final String o = "video";
    public static final String o0 = "application";
    public static final String o00 = "video/x-unknown";
    private static final ArrayList<o> o000 = new ArrayList<>();
    public static final String o0m = "audio/mp4a-latm";
    public static final String o0n = "audio/webm";
    public static final String o0o = "audio/mp4";
    public static final String om = "video/webm";
    public static final String om0 = "audio/g711-alaw";
    public static final String omm = "audio/ac3";
    public static final String omn = "audio/eac3";
    public static final String omo = "audio/g711-mlaw";
    public static final String on = "video/3gpp";
    public static final String on0 = "audio/eac3-joc";
    public static final String onm = "audio/vnd.dts";
    public static final String onn = "audio/vnd.dts.hd";
    public static final String ono = "audio/true-hd";
    public static final String oo = "video/mp4";
    public static final String oo0 = "audio/mpeg";
    public static final String oom = "audio/mpeg-L2";
    public static final String oon = "audio/raw";
    public static final String ooo = "audio/mpeg-L1";

    public static final class o {
        public final String m;
        public final int n;
        public final String o;

        public o(String str, String str2, int i) {
            this.o = str;
            this.m = str2;
            this.n = i;
        }
    }

    private nn() {
    }

    public static boolean m(String str) {
        return "video".equals(mn(str));
    }

    private static boolean m0(String str) {
        return "application".equals(mn(str));
    }

    @Nullable
    private static String mm(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : m00.o(str, ",")) {
            String strN = n(str2);
            if (strN != null && o(strN)) {
                return strN;
            }
        }
        return null;
    }

    @Nullable
    private static String mn(@Nullable String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(47);
        if (iIndexOf != -1) {
            return str.substring(0, iIndexOf);
        }
        throw new IllegalArgumentException("Invalid mime type: ".concat(str));
    }

    @Nullable
    private static String mo(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : m00.o(str, ",")) {
            String strN = n(str2);
            if (strN != null && m(strN)) {
                return strN;
            }
        }
        return null;
    }

    @Nullable
    public static String n(@Nullable String str) {
        String strO = null;
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("avc1") || strTrim.startsWith("avc3")) {
            return "video/avc";
        }
        if (strTrim.startsWith("hev1") || strTrim.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strTrim.startsWith("vp9") || strTrim.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strTrim.startsWith("vp8") || strTrim.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (strTrim.startsWith("mp4a")) {
            if (strTrim.startsWith("mp4a.")) {
                String strSubstring = strTrim.substring(5);
                if (strSubstring.length() >= 2) {
                    try {
                        strO = o(Integer.parseInt(m00.oo(strSubstring.substring(0, 2)), 16));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
            return strO == null ? "audio/mp4a-latm" : strO;
        }
        if (strTrim.startsWith("ac-3") || strTrim.startsWith("dac3")) {
            return "audio/ac3";
        }
        if (strTrim.startsWith("ec-3") || strTrim.startsWith("dec3")) {
            return "audio/eac3";
        }
        if (strTrim.startsWith(MimeTypes.CODEC_E_AC3_JOC)) {
            return "audio/eac3-joc";
        }
        if (strTrim.startsWith("dtsc") || strTrim.startsWith("dtse")) {
            return "audio/vnd.dts";
        }
        if (strTrim.startsWith("dtsh") || strTrim.startsWith("dtsl")) {
            return "audio/vnd.dts.hd";
        }
        if (strTrim.startsWith("opus")) {
            return "audio/opus";
        }
        if (strTrim.startsWith("vorbis")) {
            return "audio/vorbis";
        }
        int size = o000.size();
        for (int i = 0; i < size; i++) {
            o oVar = o000.get(i);
            if (strTrim.startsWith(oVar.m)) {
                return oVar.o;
            }
        }
        return null;
    }

    @Nullable
    private static String n0(String str) {
        int size = o000.size();
        for (int i = 0; i < size; i++) {
            o oVar = o000.get(i);
            if (str.startsWith(oVar.m)) {
                return oVar.o;
            }
        }
        return null;
    }

    private static int no(String str) {
        int size = o000.size();
        for (int i = 0; i < size; i++) {
            o oVar = o000.get(i);
            if (str.equals(oVar.o)) {
                return oVar.n;
            }
        }
        return -1;
    }

    private static void o(String str, String str2, int i) {
        o oVar = new o(str, str2, i);
        int size = o000.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            ArrayList<o> arrayList = o000;
            if (str.equals(arrayList.get(i2).o)) {
                arrayList.remove(i2);
                break;
            }
            i2++;
        }
        o000.add(oVar);
    }

    public static int o0(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (o(str)) {
            return 1;
        }
        if (m(str)) {
            return 2;
        }
        if ("text".equals(mn(str)) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str)) {
            return 3;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-camera-motion".equals(str)) {
            return 4;
        }
        int size = o000.size();
        for (int i = 0; i < size; i++) {
            o oVar = o000.get(i);
            if (str.equals(oVar.o)) {
                return oVar.n;
            }
        }
        return -1;
    }

    public static int om(String str) {
        return o0(n(str));
    }

    private static boolean on(String str) {
        return "text".equals(mn(str));
    }

    public static int oo(String str) {
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/eac3":
                return 6;
            case "audio/vnd.dts":
                return 7;
            case "audio/ac3":
                return 5;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static boolean o(String str) {
        return "audio".equals(mn(str));
    }

    @Nullable
    public static String o(int i) {
        if (i == 32) {
            return "video/mp4v-es";
        }
        if (i == 33) {
            return "video/avc";
        }
        if (i == 35) {
            return "video/hevc";
        }
        if (i == 64) {
            return "audio/mp4a-latm";
        }
        if (i == 163) {
            return "video/wvc1";
        }
        if (i == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i == 165) {
            return "audio/ac3";
        }
        if (i != 166) {
            switch (i) {
                case 96:
                case 97:
                case 98:
                case 99:
                case 100:
                case 101:
                    return "video/mpeg2";
                case 102:
                case 103:
                case 104:
                    return "audio/mp4a-latm";
                case 105:
                case 107:
                    return "audio/mpeg";
                case 106:
                    return "video/mpeg";
                default:
                    switch (i) {
                        case 169:
                        case 172:
                            return "audio/vnd.dts";
                        case 170:
                        case 171:
                            return "audio/vnd.dts.hd";
                        case 173:
                            return "audio/opus";
                        default:
                            return null;
                    }
            }
        }
        return "audio/eac3";
    }
}
