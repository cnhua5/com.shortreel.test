package p090OOoOOOoO;

import android.content.res.Resources;
import android.util.Log;

/* renamed from: OOoOͻOOoOӜͻ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean f2441oOooOoOooO = false;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m1883O000oO000o(String str) {
        if (m1885oOOoooOOoo()) {
            m1884O00ooO00oo("BVP", str);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m1884O00ooO00oo(String str, String str2) {
        if (m1885oOOoooOOoo()) {
            Log.e(str, str2);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m1885oOOoooOOoo() {
        return f2441oOooOoOooO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m1886oOoOoOoO(int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        return (i + i2) % i2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m1887oOooOoOooO(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m1888oOooooOooo(int i) {
        return 500 - (500 % i);
    }
}
