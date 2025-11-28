package p186o00o0o00o0;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: o00o0Ʃo00o0శƩ.Ooo0oƘOoo0oฑƘ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6234Ooo0oOoo0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final OoO0OOoO0O f16647oOooOoOooO = new OoO0OOoO0O();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Map f16648oOooooOooo = new ConcurrentHashMap();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m16510oOooOoOooO(String str) {
        Map map = f16648oOooooOooo;
        String str2 = (String) map.get(str);
        if (str2 != null) {
            return str2;
        }
        String strM16500oOooooOooo = f16647oOooOoOooO.m16500oOooooOooo(str);
        if (strM16500oOooooOooo != null) {
            map.put(str, strM16500oOooooOooo);
        }
        return strM16500oOooooOooo;
    }
}
