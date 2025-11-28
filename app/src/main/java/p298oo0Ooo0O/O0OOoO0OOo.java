package p298oo0Ooo0O;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import java.util.List;
import java.util.concurrent.ExecutorService;
import p134OoOOOoOO.O0O0oO0O0o;
import p153OooOOOooOO.C1388O0o0oO0o0o;
import p153OooOOOooOO.C1397Oo0OoOo0Oo;
import p153OooOOOooOO.C1415oOooOoOooO;
import p153OooOOOooOO.OoOO0OoOO0;
import p153OooOOOooOO.Ooo00Ooo00;
import p191o00o00.C6330oOooooOooo;
import p233o0ooo0oo.oOooOoOooO;
import p256oOO0oOO0.O000oO000o;
import p303oo0ooo0o.O00ooO00oo;
import p303oo0ooo0o.O0Oo0O0Oo0;
import p303oo0ooo0o.oOOoooOOoo;

/* renamed from: oo0Oɭoo0Oϵɭ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes5.dex */
public class O0OOoO0OOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C1397Oo0OoOo0Oo f18570oOooOoOooO;

    public O0OOoO0OOo(C1397Oo0OoOo0Oo c1397Oo0OoOo0Oo) {
        this.f18570oOooOoOooO = c1397Oo0OoOo0Oo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static O0OOoO0OOo m18572oOoOoOoO(O000oO000o o000oO000o, O0O0oO0O0o o0O0oO0O0o, oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3) throws Resources.NotFoundException {
        Context contextM18028O0o0OO0o0O = o000oO000o.m18028O0o0OO0o0O();
        String packageName = contextM18028O0o0OO0o0O.getPackageName();
        O00ooO00oo.m18593O00ooO00oo().m18595O0O0oO0O0o("Initializing Firebase Crashlytics " + C1397Oo0OoOo0Oo.m3835O0o0oO0o0o() + " for " + packageName);
        CrashlyticsWorkers crashlyticsWorkers = new CrashlyticsWorkers(executorService, executorService2);
        p185o00Oo00O.O0O0oO0O0o o0O0oO0O0o2 = new p185o00Oo00O.O0O0oO0O0o(contextM18028O0o0OO0o0O);
        OoOO0OoOO0 ooOO0OoOO0 = new OoOO0OoOO0(o000oO000o);
        Ooo00Ooo00 ooo00Ooo00 = new Ooo00Ooo00(contextM18028O0o0OO0o0O, packageName, o0O0oO0O0o, ooOO0OoOO0);
        oOOoooOOoo oooooooooo4 = new oOOoooOOoo(oooooooooo);
        oOOoooOOoo oooooooooo5 = new oOOoooOOoo(oooooooooo2);
        C1388O0o0oO0o0o c1388O0o0oO0o0o = new C1388O0o0oO0o0o(ooOO0OoOO0, o0O0oO0O0o2);
        FirebaseSessionsDependencies.m11616O000oO000o(c1388O0o0oO0o0o);
        C1397Oo0OoOo0Oo c1397Oo0OoOo0Oo = new C1397Oo0OoOo0Oo(o000oO000o, ooo00Ooo00, oooooooooo4, ooOO0OoOO0, oooooooooo5.m18581O000oO000o(), oooooooooo5.m18583oOOoooOOoo(), o0O0oO0O0o2, c1388O0o0oO0o0o, new O0Oo0O0Oo0(oooooooooo3), crashlyticsWorkers);
        String strM18044oOoOoOoO = o000oO000o.m18030O0oOoO0oOo().m18044oOoOoOoO();
        String strM3740O0o0oO0o0o = p153OooOOOooOO.O0Oo0O0Oo0.m3740O0o0oO0o0o(contextM18028O0o0OO0o0O);
        List<p153OooOOOooOO.O00ooO00oo> listM3737O0OooO0Ooo = p153OooOOOooOO.O0Oo0O0Oo0.m3737O0OooO0Ooo(contextM18028O0o0OO0o0O);
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Mapping file ID is: " + strM3740O0o0oO0o0o);
        for (p153OooOOOooOO.O00ooO00oo o00ooO00oo : listM3737O0OooO0Ooo) {
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo(String.format("Build id for %s on %s: %s", o00ooO00oo.m3719oOoOoOoO(), o00ooO00oo.m3720oOooOoOooO(), o00ooO00oo.m3721oOooooOooo()));
        }
        try {
            C1415oOooOoOooO c1415oOooOoOooOM3964oOooOoOooO = C1415oOooOoOooO.m3964oOooOoOooO(contextM18028O0o0OO0o0O, ooo00Ooo00, strM18044oOoOoOoO, strM3740O0o0oO0o0o, listM3737O0OooO0Ooo, new p303oo0ooo0o.O000oO000o(contextM18028O0o0OO0o0O));
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Installer package name is: " + c1415oOooOoOooOM3964oOooOoOooO.f4598oOOoooOOoo);
            p196o0O0o0O0.O0O0oO0O0o o0O0oO0O0oM16831O0o0OO0o0O = p196o0O0o0O0.O0O0oO0O0o.m16831O0o0OO0o0O(contextM18028O0o0OO0o0O, strM18044oOoOoOoO, ooo00Ooo00, new C6330oOooooOooo(), c1415oOooOoOooOM3964oOooOoOooO.f4595O00ooO00oo, c1415oOooOoOooOM3964oOooOoOooO.f4596O0O0oO0O0o, o0O0oO0O0o2, ooOO0OoOO0);
            o0O0oO0O0oM16831O0o0OO0o0O.m16837O0oOOO0oOO(crashlyticsWorkers).addOnFailureListener(executorService3, new OnFailureListener() { // from class: oo0Oɭoo0Oϵɭ.O0O0oŦO0O0oࢼŦ
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Error fetching settings.", exc);
                }
            });
            if (c1397Oo0OoOo0Oo.m3849O0oooO0ooo(c1415oOooOoOooOM3964oOooOoOooO, o0O0oO0O0oM16831O0o0OO0o0O)) {
                c1397Oo0OoOo0Oo.m3844O0o00O0o00(o0O0oO0O0oM16831O0o0OO0o0O);
            }
            return new O0OOoO0OOo(c1397Oo0OoOo0Oo);
        } catch (PackageManager.NameNotFoundException e) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Error retrieving app package info.", e);
            return null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static O0OOoO0OOo m18574oOooooOooo() {
        O0OOoO0OOo o0OOoO0OOo = (O0OOoO0OOo) O000oO000o.m18014O0o0oO0o0o().m18027O0OooO0Ooo(O0OOoO0OOo.class);
        if (o0OOoO0OOo != null) {
            return o0OOoO0OOo;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m18575O000oO000o(com.google.firebase.crashlytics.oOooOoOooO oooooooooo) {
        this.f18570oOooOoOooO.m3851OOOoOOOo(oooooooooo.f12704oOooOoOooO);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m18576oOOoooOOoo(Throwable th, com.google.firebase.crashlytics.oOooOoOooO oooooooooo) {
        if (th == null) {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("A null value was passed to recordException. Ignoring.");
        } else {
            this.f18570oOooOoOooO.m3847O0oOoO0oOo(th, oooooooooo.f12704oOooOoOooO);
        }
    }
}
