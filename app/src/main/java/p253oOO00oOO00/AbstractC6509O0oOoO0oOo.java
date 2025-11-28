package p253oOO00oOO00;

import android.app.Application;
import p002O00O0O00O0.oOooOoOooO;
import p257oOO0oOO0.InterfaceC6519oOooooOooo;
import p257oOO0oOO0.oOOoooOOoo;
import p257oOO0oOO0.oOoOoOoO;

/* renamed from: oOO00ʮoOO00ࢣʮ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6509O0oOoO0oOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Boolean f18070O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static InterfaceC6519oOooooOooo f18071oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static oOOoooOOoo f18072oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Application f18073oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static oOoOoOoO f18074oOooooOooo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m17985O000oO000o() {
        if (f18070O000oO000o == null) {
            m17993oOooOoOooO();
            f18070O000oO000o = Boolean.valueOf((f18073oOooOoOooO.getApplicationInfo().flags & 2) != 0);
        }
        return f18070O000oO000o.booleanValue();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m17986O00ooO00oo() {
        return (f18073oOooOoOooO == null || f18074oOooooOooo == null || f18072oOoOoOoO == null) ? false : true;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m17987O0O0oO0O0o(oOoOoOoO oooooooo) {
        if (oooooooo == null) {
            return;
        }
        f18074oOooooOooo = oooooooo;
        oooooooo.mo17983oOooOoOooO(f18073oOooOoOooO);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static void m17988O0OOoO0OOo(oOOoooOOoo oooooooooo) {
        if (oooooooooo == null) {
            return;
        }
        f18072oOoOoOoO = oooooooooo;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static void m17989O0Oo0O0Oo0(CharSequence charSequence) {
        C6506O0oO0O0oO0 c6506O0oO0O0oO0 = new C6506O0oO0O0oO0();
        c6506O0oO0O0oO0.f18058oOooOoOooO = charSequence;
        m17990O0OooO0Ooo(c6506O0oO0O0oO0);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static void m17990O0OooO0Ooo(C6506O0oO0O0oO0 c6506O0oO0O0oO0) {
        m17993oOooOoOooO();
        CharSequence charSequence = c6506O0oO0O0oO0.f18058oOooOoOooO;
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        if (c6506O0oO0O0oO0.f18054O00ooO00oo == null) {
            c6506O0oO0O0oO0.f18054O00ooO00oo = f18074oOooooOooo;
        }
        if (c6506O0oO0O0oO0.f18055O0O0oO0O0o == null) {
            if (f18071oOOoooOOoo == null) {
                f18071oOOoooOOoo = new C6505O0o0oO0o0o();
            }
            c6506O0oO0O0oO0.f18055O0O0oO0O0o = f18071oOOoooOOoo;
        }
        if (c6506O0oO0O0oO0.f18053O000oO000o == null) {
            c6506O0oO0O0oO0.f18053O000oO000o = f18072oOoOoOoO;
        }
        if (c6506O0oO0O0oO0.f18055O0O0oO0O0o.mo17968oOooOoOooO(c6506O0oO0O0oO0)) {
            return;
        }
        if (c6506O0oO0O0oO0.f18059oOooooOooo == -1) {
            c6506O0oO0O0oO0.f18059oOooooOooo = c6506O0oO0O0oO0.f18054O00ooO00oo.mo17984oOooooOooo(c6506O0oO0O0oO0.f18058oOooOoOooO);
        }
        c6506O0oO0O0oO0.f18054O00ooO00oo.mo17982oOoOoOoO(c6506O0oO0O0oO0);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m17991oOOoooOOoo(Application application, oOOoooOOoo oooooooooo) {
        m17992oOoOoOoO(application, null, oooooooooo);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m17992oOoOoOoO(Application application, oOoOoOoO oooooooo, oOOoooOOoo oooooooooo) {
        if (m17986O00ooO00oo()) {
            return;
        }
        f18073oOooOoOooO = application;
        C6511oOooOoOooO.m18008oOooooOooo().m18009oOoOoOoO(application);
        if (oooooooo == null) {
            oooooooo = new C6507O0oOOO0oOO();
        }
        m17987O0O0oO0O0o(oooooooo);
        if (oooooooooo == null) {
            oooooooooo = new oOooOoOooO();
        }
        m17988O0OOoO0OOo(oooooooooo);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m17993oOooOoOooO() {
        if (f18073oOooOoOooO == null) {
            throw new IllegalStateException("Toaster has not been initialized");
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m17994oOooooOooo(Application application) {
        m17991oOOoooOOoo(application, f18072oOoOoOoO);
    }
}
