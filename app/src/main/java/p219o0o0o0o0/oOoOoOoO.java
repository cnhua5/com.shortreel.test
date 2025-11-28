package p219o0o0o0o0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Locale;

/* renamed from: o0o0ʬo0o0ڇʬ.oOoOŞoOoO๓Ş */
/* loaded from: classes4.dex */
public abstract class oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş */
    public static volatile Locale f17372oOoOoOoO = null;

    /* renamed from: oOooOęoOooOၑę */
    public static String f17373oOooOoOooO = "language_setting";

    /* renamed from: oOoooĚoOoooюĚ */
    public static volatile Locale f17374oOooooOooo;

    /* renamed from: O000oŠO000o͗Š */
    public static void m17100O000oO000o(Context context, Locale locale) {
        f17374oOooooOooo = locale;
        m17105oOooooOooo(context).edit().putString("key_language", locale.getLanguage()).putString("key_country", locale.getCountry()).apply();
    }

    /* renamed from: O00ooťO00ooӂť */
    public static void m17101O00ooO00oo(Locale locale) {
        if (f17374oOooooOooo != null) {
            throw new IllegalStateException("Please set this before application initialization");
        }
        f17372oOoOoOoO = locale;
    }

    /* renamed from: oOOooşoOOooವş */
    public static Locale m17102oOOoooOOoo(Context context) {
        if (f17374oOooooOooo != null) {
            return f17374oOooooOooo;
        }
        String string = m17105oOooooOooo(context).getString("key_language", "");
        String string2 = m17105oOooooOooo(context).getString("key_country", "");
        if (!TextUtils.isEmpty(string)) {
            f17374oOooooOooo = new Locale(string, string2);
            return f17374oOooooOooo;
        }
        if (f17372oOoOoOoO != null) {
            f17374oOooooOooo = f17372oOoOoOoO;
            return f17374oOooooOooo;
        }
        f17374oOooooOooo = oOOoooOOoo.m17099oOooooOooo(context);
        return f17374oOooooOooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static boolean m17103oOoOoOoO(Context context) {
        if (f17372oOoOoOoO != null) {
            return false;
        }
        return TextUtils.isEmpty(m17105oOooooOooo(context).getString("key_language", ""));
    }

    /* renamed from: oOooOęoOooOၑę */
    public static void m17104oOooOoOooO(Context context) {
        f17374oOooooOooo = O0O0oO0O0o.m17080O00ooO00oo(context);
        m17105oOooooOooo(context).edit().remove("key_language").remove("key_country").apply();
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static SharedPreferences m17105oOooooOooo(Context context) {
        return context.getSharedPreferences(f17373oOooOoOooO, 0);
    }
}
