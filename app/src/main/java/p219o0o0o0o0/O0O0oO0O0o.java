package p219o0o0o0o0;

import android.app.Application;
import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.C4972oOooooOooo;
import java.util.Locale;

/* renamed from: o0o0ʬo0o0ڇʬ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0O0oO0O0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Application f17370oOooOoOooO;

    /* renamed from: o0o0ʬo0o0ڇʬ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements MessageQueue.IdleHandler {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Application f17371oOooOoOooO;

        public oOooOoOooO(Application application) {
            this.f17371oOooOoOooO = application;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            ComponentCallbacksC6400oOooooOooo.m17109oOooOoOooO(this.f17371oOooOoOooO);
            O000oO000o.m17074oOooooOooo(this.f17371oOooOoOooO);
            return false;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static O0OOoO0OOo m17079O000oO000o() {
        return null;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static Locale m17080O00ooO00oo(Context context) {
        return oOOoooOOoo.m17096oOOoooOOoo(context);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m17081O0O0oO0O0o(Application application) {
        m17082O0OOoO0OOo(application, true);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static void m17082O0OOoO0OOo(Application application, boolean z) {
        LocaleManager localeManagerM10401oOooOoOooO;
        if (f17370oOooOoOooO != null) {
            return;
        }
        f17370oOooOoOooO = application;
        oOOoooOOoo.m17092O000oO000o(application);
        if (z) {
            C6399oOooOoOooO.m17106oOooOoOooO(application);
        }
        if (Build.VERSION.SDK_INT >= 33 && (localeManagerM10401oOooOoOooO = C4972oOooooOooo.m10401oOooOoOooO(application.getSystemService(com.google.android.gms.ads.internal.util.oOooOoOooO.m10400oOooOoOooO()))) != null) {
            if (m17083O0Oo0O0Oo0(application)) {
                localeManagerM10401oOooOoOooO.setApplicationLocales(LocaleList.getEmptyLocaleList());
            } else {
                localeManagerM10401oOooOoOooO.setApplicationLocales(new LocaleList(m17088oOOoooOOoo(application)));
            }
        }
        Looper.myQueue().addIdleHandler(new oOooOoOooO(application));
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m17083O0Oo0O0Oo0(Context context) {
        return oOoOoOoO.m17103oOoOoOoO(context);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static boolean m17084O0OooO0Ooo(Context context, Locale locale) {
        oOoOoOoO.m17100O000oO000o(context, locale);
        if (oOOoooOOoo.m17099oOooooOooo(context).equals(locale)) {
            return false;
        }
        oOOoooOOoo.m17099oOooooOooo(context);
        oOOoooOOoo.m17095O0OOoO0OOo(context.getResources(), locale);
        Application application = f17370oOooOoOooO;
        if (context != application) {
            oOOoooOOoo.m17095O0OOoO0OOo(application.getResources(), locale);
        }
        oOOoooOOoo.m17092O000oO000o(context);
        return true;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static void m17085O0o00O0o00(Locale locale) {
        oOoOoOoO.m17101O00ooO00oo(locale);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static void m17086O0o0OO0o0O(Context context) {
        m17087O0o0oO0o0o(context, context.getResources());
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static void m17087O0o0oO0o0o(Context context, Resources resources) {
        if (resources == null || oOOoooOOoo.m17097oOoOoOoO(resources.getConfiguration()).equals(m17088oOOoooOOoo(context))) {
            return;
        }
        oOOoooOOoo.m17095O0OOoO0OOo(resources, m17088oOOoooOOoo(context));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Locale m17088oOOoooOOoo(Context context) {
        return m17083O0Oo0O0Oo0(context) ? m17080O00ooO00oo(context) : oOoOoOoO.m17102oOOoooOOoo(context);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m17089oOoOoOoO(Locale locale, Locale locale2) {
        return TextUtils.equals(locale.getLanguage(), locale2.getLanguage());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Context m17090oOooOoOooO(Context context) {
        Locale localeM17088oOOoooOOoo = m17088oOOoooOOoo(context);
        return oOOoooOOoo.m17099oOooooOooo(context).equals(localeM17088oOOoooOOoo) ? context : oOOoooOOoo.m17098oOooOoOooO(context, localeM17088oOOoooOOoo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m17091oOooooOooo(Locale locale, Locale locale2) {
        return m17089oOoOoOoO(locale, locale2) && TextUtils.equals(locale.getCountry(), locale2.getCountry());
    }
}
