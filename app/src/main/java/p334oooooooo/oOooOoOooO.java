package p334oooooooo;

import com.bytedance.crash.Ensure;

/* renamed from: oooo͖ooooŏ͖.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean f19822oOooOoOooO = false;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m19708oOooOoOooO() {
        if (f19822oOooOoOooO) {
            return;
        }
        try {
            Ensure.getInstance();
            f19822oOooOoOooO = true;
        } catch (Throwable unused) {
            f19822oOooOoOooO = false;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m19709oOooooOooo(Throwable th, String str) {
        if (f19822oOooOoOooO) {
            Ensure.ensureNotReachHere(th, str);
        }
    }
}
