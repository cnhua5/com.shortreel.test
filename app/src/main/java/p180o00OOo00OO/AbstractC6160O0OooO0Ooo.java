package p180o00OOo00OO;

import android.text.TextUtils;
import java.util.Collection;

/* renamed from: o00OOƧo00OOਹƧ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6160O0OooO0Ooo {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Object m16100O000oO000o(Object obj) {
        return m16101O00ooO00oo(obj, "Argument must not be null");
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static Object m16101O00ooO00oo(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Collection m16102oOOoooOOoo(Collection collection) {
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        return collection;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m16103oOoOoOoO(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        return str;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m16104oOooOoOooO(boolean z) {
        m16105oOooooOooo(z, "");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m16105oOooooOooo(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }
}
