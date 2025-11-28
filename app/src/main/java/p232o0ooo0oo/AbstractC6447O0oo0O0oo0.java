package p232o0ooo0oo;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* renamed from: o0ooɜo0ooșɜ.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6447O0oo0O0oo0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean f17593oOoOoOoO = true;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int f17595oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Object f17594oOooOoOooO = new Object();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOooOoOooO f17592oOOoooOOoo = oOooOoOooO.f17596oOooOoOooO;

    /* renamed from: o0ooɜo0ooșɜ.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final oOooOoOooO f17596oOooOoOooO = new C0696oOooOoOooO();

        /* renamed from: o0ooɜo0ooșɜ.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public class C0696oOooOoOooO implements oOooOoOooO {
            @Override // p232o0ooo0oo.AbstractC6447O0oo0O0oo0.oOooOoOooO
            public void d(String str, String str2) {
                Log.d(str, str2);
            }

            @Override // p232o0ooo0oo.AbstractC6447O0oo0O0oo0.oOooOoOooO
            public void e(String str, String str2) {
                Log.e(str, str2);
            }

            @Override // p232o0ooo0oo.AbstractC6447O0oo0O0oo0.oOooOoOooO
            public void i(String str, String str2) {
                Log.i(str, str2);
            }

            @Override // p232o0ooo0oo.AbstractC6447O0oo0O0oo0.oOooOoOooO
            public void w(String str, String str2) {
                Log.w(str, str2);
            }
        }

        void d(String str, String str2);

        void e(String str, String str2);

        void i(String str, String str2);

        void w(String str, String str2);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static String m17406O000oO000o(Throwable th) {
        synchronized (f17594oOooOoOooO) {
            try {
                if (th == null) {
                    return null;
                }
                if (m17409O0OOoO0OOo(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f17593oOoOoOoO) {
                    return Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m17407O00ooO00oo(String str, String str2) {
        synchronized (f17594oOooOoOooO) {
            try {
                if (f17595oOooooOooo <= 1) {
                    f17592oOOoooOOoo.i(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m17408O0O0oO0O0o(String str, String str2, Throwable th) {
        m17407O00ooO00oo(str, m17414oOooOoOooO(str2, th));
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m17409O0OOoO0OOo(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static void m17410O0Oo0O0Oo0(String str, String str2) {
        synchronized (f17594oOooOoOooO) {
            try {
                if (f17595oOooooOooo <= 2) {
                    f17592oOOoooOOoo.w(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static void m17411O0OooO0Ooo(String str, String str2, Throwable th) {
        m17410O0Oo0O0Oo0(str, m17414oOooOoOooO(str2, th));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m17412oOOoooOOoo(String str, String str2, Throwable th) {
        m17413oOoOoOoO(str, m17414oOooOoOooO(str2, th));
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m17413oOoOoOoO(String str, String str2) {
        synchronized (f17594oOooOoOooO) {
            try {
                if (f17595oOooooOooo <= 3) {
                    f17592oOOoooOOoo.e(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m17414oOooOoOooO(String str, Throwable th) {
        String strM17406O000oO000o = m17406O000oO000o(th);
        if (TextUtils.isEmpty(strM17406O000oO000o)) {
            return str;
        }
        return str + "\n  " + strM17406O000oO000o.replace("\n", "\n  ") + '\n';
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m17415oOooooOooo(String str, String str2) {
        synchronized (f17594oOooOoOooO) {
            try {
                if (f17595oOooooOooo == 0) {
                    f17592oOOoooOOoo.d(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
