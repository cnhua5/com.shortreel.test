package p232o0ooo0oo;

import android.text.TextUtils;
import androidx.media3.common.MimeTypes;
import com.airbnb.lottie.O0ooO0oo;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: o0ooɜo0ooșɜ.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class OOo0OOo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final ArrayList f17599oOooOoOooO = new ArrayList();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Pattern f17600oOooooOooo = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* renamed from: o0ooɜo0ooșɜ.OOo0ŻOOo0૭Ż$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f17601oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f17602oOooooOooo;

        public oOooOoOooO(int i, int i2) {
            this.f17601oOooOoOooO = i;
            this.f17602oOooooOooo = i2;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int m17437oOooOoOooO() {
            int i = this.f17602oOooooOooo;
            if (i == 2) {
                return 10;
            }
            if (i == 5) {
                return 11;
            }
            if (i == 29) {
                return 12;
            }
            if (i == 42) {
                return 16;
            }
            if (i != 22) {
                return i != 23 ? 0 : 15;
            }
            return 1073741824;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static String m17425O000oO000o(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m17426O00ooO00oo(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m17428O0OOoO0OOo(str)) {
            return 1;
        }
        if (m17431O0o00O0o00(str)) {
            return 2;
        }
        if (m17430O0OooO0Ooo(str)) {
            return 3;
        }
        if (m17429O0Oo0O0Oo0(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        return m17427O0O0oO0O0o(str);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m17427O0O0oO0O0o(String str) {
        ArrayList arrayList = f17599oOooOoOooO;
        if (arrayList.size() <= 0) {
            return -1;
        }
        O0ooO0oo.m6003oOooOoOooO(arrayList.get(0));
        throw null;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m17428O0OOoO0OOo(String str) {
        return "audio".equals(m17425O000oO000o(str));
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m17429O0Oo0O0Oo0(String str) {
        return "image".equals(m17425O000oO000o(str));
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static boolean m17430O0OooO0Ooo(String str) {
        return "text".equals(m17425O000oO000o(str)) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static boolean m17431O0o00O0o00(String str) {
        return "video".equals(m17425O000oO000o(str));
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static String m17432O0o0OO0o0O(String str) {
        str.getClass();
        switch (str) {
            case "audio/x-flac":
                return "audio/flac";
            case "audio/x-wav":
                return MimeTypes.AUDIO_WAV;
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return str;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOooOoOooO m17433oOOoooOOoo(String str) {
        Matcher matcher = f17600oOooooOooo.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new oOooOoOooO(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m17434oOoOoOoO(int i) {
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
        if (i == 166) {
            return "audio/eac3";
        }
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
                    case 174:
                        return MimeTypes.AUDIO_AC4;
                    default:
                        return null;
                }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m17435oOooOoOooO(String str, String str2) {
        oOooOoOooO ooooooooooM17433oOOoooOOoo;
        int iM17437oOooOoOooO;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/mp4a-latm":
                if (str2 != null && (ooooooooooM17433oOOoooOOoo = m17433oOOoooOOoo(str2)) != null && (iM17437oOooOoOooO = ooooooooooM17433oOOoooOOoo.m17437oOooOoOooO()) != 0 && iM17437oOooOoOooO != 16) {
                }
                break;
        }
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m17436oOooooOooo(String str, String str2) {
        oOooOoOooO ooooooooooM17433oOOoooOOoo;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (ooooooooooM17433oOOoooOOoo = m17433oOOoooOOoo(str2)) == null) {
                    return 0;
                }
                return ooooooooooM17433oOOoooOOoo.m17437oOooOoOooO();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }
}
