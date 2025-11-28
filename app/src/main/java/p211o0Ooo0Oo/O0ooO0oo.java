package p211o0Ooo0Oo;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o0Ooəo0Ooٷə.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0ooO0oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Pattern f17214oOooOoOooO = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Pattern f17215oOooooOooo = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static long m16940oOoOoOoO(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f17215oOooooOooo.matcher(str);
        if (matcher.matches()) {
            return Long.parseLong((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1)));
        }
        return -1L;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m16941oOooOoOooO(long j, long j2) {
        if (j == 0 && j2 == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("bytes=");
        sb.append(j);
        sb.append("-");
        if (j2 != -1) {
            sb.append((j + j2) - 1);
        }
        return sb.toString();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static long m16942oOooooOooo(String str, String str2) throws NumberFormatException {
        long j;
        if (TextUtils.isEmpty(str)) {
            j = -1;
        } else {
            try {
                j = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("HttpUtil", "Unexpected Content-Length [" + str + "]");
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j;
        }
        Matcher matcher = f17214oOooOoOooO.matcher(str2);
        if (!matcher.matches()) {
            return j;
        }
        try {
            long j2 = (Long.parseLong((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(2))) - Long.parseLong((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1)))) + 1;
            if (j < 0) {
                return j2;
            }
            if (j == j2) {
                return j;
            }
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + "]");
            return Math.max(j, j2);
        } catch (NumberFormatException unused2) {
            AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("HttpUtil", "Unexpected Content-Range [" + str2 + "]");
            return j;
        }
    }
}
