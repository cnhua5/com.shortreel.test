package p298oo0Ooo0O;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p156OooOOooO.InterfaceC1421oOooooOooo;
import p156OooOOooO.oOoOoOoO;
import p169OooOoo.InterfaceC1452oOooOoOooO;
import p169OooOoo.O000oO000o;
import p169OooOoo.O00ooO00oo;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;
import p233o0ooo0oo.oOooOoOooO;
import p268oOOooOOo.InterfaceC6524oOooOoOooO;

/* renamed from: oo0Oɭoo0Oϵɭ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOOoooOOoo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final List f18571oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public volatile InterfaceC1421oOooooOooo f18572oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f18573oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public volatile InterfaceC1452oOooOoOooO f18574oOooooOooo;

    public oOOoooOOoo(oOooOoOooO oooooooooo) {
        this(oooooooooo, new oOoOoOoO(), new O00ooO00oo());
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static InterfaceC6524oOooOoOooO.InterfaceC0704oOooOoOooO m18577O0O0oO0O0o(InterfaceC6524oOooOoOooO interfaceC6524oOooOoOooO, O000oO000o o000oO000o) {
        InterfaceC6524oOooOoOooO.InterfaceC0704oOooOoOooO interfaceC0704oOooOoOooOMo18090oOooooOooo = interfaceC6524oOooOoOooO.mo18090oOooooOooo("clx", o000oO000o);
        if (interfaceC0704oOooOoOooOMo18090oOooooOooo != null) {
            return interfaceC0704oOooOoOooOMo18090oOooooOooo;
        }
        p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        InterfaceC6524oOooOoOooO.InterfaceC0704oOooOoOooO interfaceC0704oOooOoOooOMo18090oOooooOooo2 = interfaceC6524oOooOoOooO.mo18090oOooooOooo("crash", o000oO000o);
        if (interfaceC0704oOooOoOooOMo18090oOooooOooo2 != null) {
            p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return interfaceC0704oOooOoOooOMo18090oOooooOooo2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ void m18578oOoOoOoO(oOOoooOOoo oooooooooo, p156OooOOooO.oOooOoOooO oooooooooo2) {
        synchronized (oooooooooo) {
            try {
                if (oooooooooo.f18572oOoOoOoO instanceof oOoOoOoO) {
                    oooooooooo.f18571oOOoooOOoo.add(oooooooooo2);
                }
                oooooooooo.f18572oOoOoOoO.mo4004oOooOoOooO(oooooooooo2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m18579oOooOoOooO(oOOoooOOoo oooooooooo, InterfaceC6468oOooooOooo interfaceC6468oOooooOooo) {
        oooooooooo.getClass();
        p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("AnalyticsConnector now available.");
        InterfaceC6524oOooOoOooO interfaceC6524oOooOoOooO = (InterfaceC6524oOooOoOooO) interfaceC6468oOooooOooo.get();
        O000oO000o o000oO000o = new O000oO000o(interfaceC6524oOooOoOooO);
        O000oO000o o000oO000o2 = new O000oO000o();
        if (m18577O0O0oO0O0o(interfaceC6524oOooOoOooO, o000oO000o2) == null) {
            p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Registered Firebase Analytics listener.");
        p169OooOoo.oOOoooOOoo oooooooooo2 = new p169OooOoo.oOOoooOOoo();
        p169OooOoo.oOoOoOoO oooooooo = new p169OooOoo.oOoOoOoO(o000oO000o, 500, TimeUnit.MILLISECONDS);
        synchronized (oooooooooo) {
            try {
                Iterator it = oooooooooo.f18571oOOoooOOoo.iterator();
                while (it.hasNext()) {
                    oooooooooo2.mo4004oOooOoOooO((p156OooOOooO.oOooOoOooO) it.next());
                }
                o000oO000o2.m18570oOOoooOOoo(oooooooooo2);
                o000oO000o2.m18569O000oO000o(oooooooo);
                oooooooooo.f18572oOoOoOoO = oooooooooo2;
                oooooooooo.f18574oOooooOooo = oooooooo;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public InterfaceC1421oOooooOooo m18581O000oO000o() {
        return new InterfaceC1421oOooooOooo() { // from class: oo0Oɭoo0Oϵɭ.oOooOęoOooOၑę
            @Override // p156OooOOooO.InterfaceC1421oOooooOooo
            /* renamed from: oOooOęoOooOၑę */
            public final void mo4004oOooOoOooO(p156OooOOooO.oOooOoOooO oooooooooo) {
                oOOoooOOoo.m18578oOoOoOoO(this.f18576oOooOoOooO, oooooooooo);
            }
        };
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m18582O00ooO00oo() {
        this.f18573oOooOoOooO.mo17709oOooOoOooO(new oOooOoOooO.InterfaceC0697oOooOoOooO() { // from class: oo0Oɭoo0Oϵɭ.oOoOŞoOoO๓Ş
            @Override // p233o0ooo0oo.oOooOoOooO.InterfaceC0697oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final void mo17710oOooOoOooO(InterfaceC6468oOooooOooo interfaceC6468oOooooOooo) {
                oOOoooOOoo.m18579oOooOoOooO(this.f18575oOooOoOooO, interfaceC6468oOooooOooo);
            }
        });
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public InterfaceC1452oOooOoOooO m18583oOOoooOOoo() {
        return new InterfaceC1452oOooOoOooO() { // from class: oo0Oɭoo0Oϵɭ.oOoooĚoOoooюĚ
            @Override // p169OooOoo.InterfaceC1452oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final void mo4203oOooOoOooO(String str, Bundle bundle) {
                this.f18577oOooOoOooO.f18574oOooooOooo.mo4203oOooOoOooO(str, bundle);
            }
        };
    }

    public oOOoooOOoo(oOooOoOooO oooooooooo, InterfaceC1421oOooooOooo interfaceC1421oOooooOooo, InterfaceC1452oOooOoOooO interfaceC1452oOooOoOooO) {
        this.f18573oOooOoOooO = oooooooooo;
        this.f18572oOoOoOoO = interfaceC1421oOooooOooo;
        this.f18571oOOoooOOoo = new ArrayList();
        this.f18574oOooooOooo = interfaceC1452oOooOoOooO;
        m18582O00ooO00oo();
    }
}
