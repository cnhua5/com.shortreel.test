package p219o0o0o0o0;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import com.google.android.gms.ads.internal.util.C4972oOooooOooo;
import com.google.android.gms.ads.internal.util.oOooOoOooO;
import java.util.Locale;

/* renamed from: o0o0ʬo0o0ڇʬ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOOoooOOoo {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m17092O000oO000o(Context context) {
        LocaleList.setDefault(context.getResources().getConfiguration().getLocales());
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m17093O00ooO00oo(Configuration configuration, Locale locale) {
        configuration.setLocales(new LocaleList(locale));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m17094O0O0oO0O0o(Context context, Configuration configuration, Locale locale) {
        Configuration configuration2 = new Configuration(configuration);
        m17093O00ooO00oo(configuration2, locale);
        Resources resources = context.getResources();
        resources.updateConfiguration(configuration2, resources.getDisplayMetrics());
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static void m17095O0OOoO0OOo(Resources resources, Locale locale) {
        Configuration configuration = resources.getConfiguration();
        m17093O00ooO00oo(configuration, locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Locale m17096oOOoooOOoo(Context context) {
        LocaleManager localeManagerM10401oOooOoOooO;
        return (Build.VERSION.SDK_INT < 33 || (localeManagerM10401oOooOoOooO = C4972oOooooOooo.m10401oOooOoOooO(context.getSystemService(oOooOoOooO.m10400oOooOoOooO()))) == null) ? m17097oOoOoOoO(Resources.getSystem().getConfiguration()) : localeManagerM10401oOooOoOooO.getSystemLocales().get(0);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Locale m17097oOoOoOoO(Configuration configuration) {
        return configuration.getLocales().get(0);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Context m17098oOooOoOooO(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = new Configuration(resources.getConfiguration());
        m17093O00ooO00oo(configuration, locale);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return contextCreateConfigurationContext;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Locale m17099oOooooOooo(Context context) {
        return m17097oOoOoOoO(context.getResources().getConfiguration());
    }
}
