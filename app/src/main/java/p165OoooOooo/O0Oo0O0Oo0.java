package p165OoooOooo;

import com.google.android.exoplayer2.ParserException;
import java.util.regex.Pattern;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OoooɖOoooෞɖ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0Oo0O0Oo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Pattern f4750oOooOoOooO = Pattern.compile("^NOTE([ \t].*)?$");

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m4132oOOoooOOoo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) throws ParserException {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        if (m4134oOooOoOooO(c6454Oo0oOOo0oO)) {
            return;
        }
        c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
        throw ParserException.m8356oOooOoOooO("Expected WEBVTT. Got " + c6454Oo0oOOo0oO.m17499O0oooO0ooo(), null);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static long m4133oOoOoOoO(String str) {
        String[] strArrM17663oOO0oOO0 = AbstractC6462OooOoOooOo.m17663oOO0oOO0(str, "\\.");
        long j = 0;
        for (String str2 : AbstractC6462OooOoOooOo.m17661oOO00oOO00(strArrM17663oOO0oOO0[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrM17663oOO0oOO0.length == 2) {
            j2 += Long.parseLong(strArrM17663oOO0oOO0[1]);
        }
        return j2 * 1000;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m4134oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        String strM17499O0oooO0ooo = c6454Oo0oOOo0oO.m17499O0oooO0ooo();
        return strM17499O0oooO0ooo != null && strM17499O0oooO0ooo.startsWith("WEBVTT");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static float m4135oOooooOooo(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }
}
