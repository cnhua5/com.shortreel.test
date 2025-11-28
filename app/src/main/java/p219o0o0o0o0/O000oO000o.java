package p219o0o0o0o0;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* renamed from: o0o0ʬo0o0ڇʬ.O000oŠO000o͗Š */
/* loaded from: classes4.dex */
public final class O000oO000o extends BroadcastReceiver {

    /* renamed from: oOoooĚoOoooюĚ */
    public static volatile Locale f17365oOooooOooo;

    /* renamed from: oOooOęoOooOၑę */
    public final Application f17366oOooOoOooO;

    public O000oO000o(Application application) {
        this.f17366oOooOoOooO = application;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static void m17074oOooooOooo(Application application) {
        f17365oOooooOooo = oOOoooOOoo.m17096oOOoooOOoo(application);
        application.registerReceiver(new O000oO000o(application), new IntentFilter("android.intent.action.LOCALE_CHANGED"));
    }

    /* renamed from: oOooOęoOooOၑę */
    public void m17075oOooOoOooO(Locale locale, Locale locale2) {
        f17365oOooooOooo = locale2;
        if (oOoOoOoO.m17103oOoOoOoO(this.f17366oOooOoOooO)) {
            oOoOoOoO.m17104oOooOoOooO(this.f17366oOooOoOooO);
        }
        O0O0oO0O0o.m17079O000oO000o();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null || !"android.intent.action.LOCALE_CHANGED".equals(action) || f17365oOooooOooo == null) {
            return;
        }
        Locale localeM17080O00ooO00oo = O0O0oO0O0o.m17080O00ooO00oo(this.f17366oOooOoOooO);
        if (O0O0oO0O0o.m17091oOooooOooo(localeM17080O00ooO00oo, f17365oOooooOooo)) {
            return;
        }
        m17075oOooOoOooO(f17365oOooooOooo, localeM17080O00ooO00oo);
    }
}
