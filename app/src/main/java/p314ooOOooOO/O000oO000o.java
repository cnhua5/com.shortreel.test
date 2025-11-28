package p314ooOOooOO;

/* renamed from: ooOOȀooOOǖȀ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O000oO000o {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m18870oOooOoOooO(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }
}
