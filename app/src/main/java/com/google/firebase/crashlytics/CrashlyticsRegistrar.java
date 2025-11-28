package com.google.firebase.crashlytics;

import android.content.res.Resources;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.api.SessionSubscriber;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import p134OoOOOoOO.O0O0oO0O0o;
import p245oO0OoO0O.oOooOoOooO;
import p256oOO0oOO0.O000oO000o;
import p268oOOooOOo.InterfaceC6524oOooOoOooO;
import p280oOoOoOoO.InterfaceC6538oOooOoOooO;
import p280oOoOoOoO.InterfaceC6539oOooooOooo;
import p280oOoOoOoO.oOoOoOoO;
import p286oOoooOoo.C6553O0oo0O0oo0;
import p286oOoooOoo.C6557Oo0oOOo0oO;
import p286oOoooOoo.C6559oOoOoOoO;
import p286oOoooOoo.oOOoooOOoo;
import p298oo0Ooo0O.O0OOoO0OOo;
import p303oo0ooo0o.InterfaceC6598oOooOoOooO;
import p303oo0ooo0o.O00ooO00oo;

/* loaded from: classes5.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6557Oo0oOOo0oO f12689oOooOoOooO = C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6538oOooOoOooO.class, ExecutorService.class);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6557Oo0oOOo0oO f12690oOooooOooo = C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6539oOooooOooo.class, ExecutorService.class);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C6557Oo0oOOo0oO f12688oOoOoOoO = C6557Oo0oOOo0oO.m18289oOooOoOooO(oOoOoOoO.class, ExecutorService.class);

    static {
        FirebaseSessionsDependencies.m11617oOooOoOooO(SessionSubscriber.Name.f12888oOOoooOOoo);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(C6559oOoOoOoO.m18303oOoOoOoO(O0OOoO0OOo.class).m18318O0O0oO0O0o("fire-cls").m18323oOooooOooo(C6553O0oo0O0oo0.m18259O0Oo0O0Oo0(O000oO000o.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18259O0Oo0O0Oo0(O0O0oO0O0o.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(this.f12689oOooOoOooO)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(this.f12690oOooooOooo)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(this.f12688oOoOoOoO)).m18323oOooooOooo(C6553O0oo0O0oo0.m18264oOooOoOooO(InterfaceC6598oOooOoOooO.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18264oOooOoOooO(InterfaceC6524oOooOoOooO.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18264oOooOoOooO(oOooOoOooO.class)).m18316O000oO000o(new p286oOoooOoo.O0O0oO0O0o() { // from class: oo0Oɭoo0Oϵɭ.O00ooťO00ooӂť
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOooOęoOooOၑę */
            public final Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                return this.f18569oOooOoOooO.m11351oOooooOooo(oooooooooo);
            }
        }).m18321oOOoooOOoo().m18322oOoOoOoO(), p011O00oO00o.O0OOoO0OOo.m88oOooooOooo("fire-cls", "20.0.0"));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0OOoO0OOo m11351oOooooOooo(oOOoooOOoo oooooooooo) throws Resources.NotFoundException {
        CrashlyticsWorkers.m11362O00ooO00oo(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        O0OOoO0OOo o0OOoO0OOoM18572oOoOoOoO = O0OOoO0OOo.m18572oOoOoOoO((O000oO000o) oooooooooo.mo18295oOooOoOooO(O000oO000o.class), (O0O0oO0O0o) oooooooooo.mo18295oOooOoOooO(O0O0oO0O0o.class), oooooooooo.mo18293O0Oo0O0Oo0(InterfaceC6598oOooOoOooO.class), oooooooooo.mo18293O0Oo0O0Oo0(InterfaceC6524oOooOoOooO.class), oooooooooo.mo18293O0Oo0O0Oo0(oOooOoOooO.class), (ExecutorService) oooooooooo.mo18291O000oO000o(this.f12689oOooOoOooO), (ExecutorService) oooooooooo.mo18291O000oO000o(this.f12690oOooooOooo), (ExecutorService) oooooooooo.mo18291O000oO000o(this.f12688oOoOoOoO));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms");
        }
        return o0OOoO0OOoM18572oOoOoOoO;
    }
}
