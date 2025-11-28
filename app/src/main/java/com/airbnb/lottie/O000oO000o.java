package com.airbnb.lottie;

import android.content.Context;
import java.io.File;
import p025O0o0OO0o0O.InterfaceC0890oOooooOooo;
import p025O0o0OO0o0O.oOoOoOoO;
import p043O0ooO0oo.C1010oOooooOooo;
import p043O0ooO0oo.O00ooO00oo;
import p043O0ooO0oo.O0O0oO0O0o;
import p043O0ooO0oo.O0OOoO0OOo;

/* renamed from: com.airbnb.lottie.O000oŠO000o͗Š */
/* loaded from: classes3.dex */
public abstract class O000oO000o {

    /* renamed from: O00ooťO00ooӂť */
    public static O00ooO00oo f6981O00ooO00oo = null;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static p043O0ooO0oo.O000oO000o f6982O0O0oO0O0o = null;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static volatile O0OOoO0OOo f6983O0OOoO0OOo = null;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static volatile O0O0oO0O0o f6984O0Oo0O0Oo0 = null;

    /* renamed from: O0OooūO0Oooېū */
    public static ThreadLocal f6985O0OooO0Ooo = null;

    /* renamed from: oOOooşoOOooವş */
    public static boolean f6987oOOoooOOoo = false;

    /* renamed from: oOoOŞoOoO๓Ş */
    public static boolean f6988oOoOoOoO = true;

    /* renamed from: oOooOęoOooOၑę */
    public static boolean f6989oOooOoOooO = false;

    /* renamed from: oOoooĚoOoooюĚ */
    public static boolean f6990oOooooOooo = false;

    /* renamed from: O000oŠO000o͗Š */
    public static EnumC2456oOooOoOooO f6980O000oO000o = EnumC2456oOooOoOooO.AUTOMATIC;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static InterfaceC0890oOooooOooo f6986O0o00O0o00 = new oOoOoOoO();

    /* renamed from: O000oŠO000o͗Š */
    public static boolean m5935O000oO000o() {
        return f6987oOOoooOOoo;
    }

    /* renamed from: O00ooťO00ooӂť */
    public static InterfaceC0890oOooooOooo m5936O00ooO00oo() {
        return f6986O0o00O0o00;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static p081OOo0OOo0.O0O0oO0O0o m5937O0O0oO0O0o() {
        p081OOo0OOo0.O0O0oO0O0o o0O0oO0O0o = (p081OOo0OOo0.O0O0oO0O0o) f6985O0OooO0Ooo.get();
        if (o0O0oO0O0o != null) {
            return o0O0oO0O0o;
        }
        p081OOo0OOo0.O0O0oO0O0o o0O0oO0O0o2 = new p081OOo0OOo0.O0O0oO0O0o();
        f6985O0OooO0Ooo.set(o0O0oO0O0o2);
        return o0O0oO0O0o2;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static boolean m5938O0OOoO0OOo() {
        return f6990oOooooOooo;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static O0O0oO0O0o m5939O0Oo0O0Oo0(Context context) {
        O0O0oO0O0o o0O0oO0O0o;
        if (!f6988oOoOoOoO) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        O0O0oO0O0o o0O0oO0O0o2 = f6984O0Oo0O0Oo0;
        if (o0O0oO0O0o2 != null) {
            return o0O0oO0O0o2;
        }
        synchronized (O0O0oO0O0o.class) {
            try {
                o0O0oO0O0o = f6984O0Oo0O0Oo0;
                if (o0O0oO0O0o == null) {
                    p043O0ooO0oo.O000oO000o o000oO000o = f6982O0O0oO0O0o;
                    if (o000oO000o == null) {
                        o000oO000o = new p043O0ooO0oo.O000oO000o() { // from class: com.airbnb.lottie.oOOooşoOOooವş
                            @Override // p043O0ooO0oo.O000oO000o
                            public final File getCacheDir() {
                                return O000oO000o.m5943oOooOoOooO(applicationContext);
                            }
                        };
                    }
                    o0O0oO0O0o = new O0O0oO0O0o(o000oO000o);
                    f6984O0Oo0O0Oo0 = o0O0oO0O0o;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0O0oO0O0o;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static O0OOoO0OOo m5940O0OooO0Ooo(Context context) {
        O0OOoO0OOo o0OOoO0OOo;
        O0OOoO0OOo o0OOoO0OOo2 = f6983O0OOoO0OOo;
        if (o0OOoO0OOo2 != null) {
            return o0OOoO0OOo2;
        }
        synchronized (O0OOoO0OOo.class) {
            try {
                o0OOoO0OOo = f6983O0OOoO0OOo;
                if (o0OOoO0OOo == null) {
                    O0O0oO0O0o o0O0oO0O0oM5939O0Oo0O0Oo0 = m5939O0Oo0O0Oo0(context);
                    O00ooO00oo c1010oOooooOooo = f6981O00ooO00oo;
                    if (c1010oOooooOooo == null) {
                        c1010oOooooOooo = new C1010oOooooOooo();
                    }
                    o0OOoO0OOo = new O0OOoO0OOo(o0O0oO0O0oM5939O0Oo0O0Oo0, c1010oOooooOooo);
                    f6983O0OOoO0OOo = o0OOoO0OOo;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0OOoO0OOo;
    }

    /* renamed from: oOOooşoOOooವş */
    public static EnumC2456oOooOoOooO m5941oOOoooOOoo() {
        return f6980O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static float m5942oOoOoOoO(String str) {
        if (f6990oOooooOooo) {
            return m5937O0O0oO0O0o().m1630oOooooOooo(str);
        }
        return 0.0f;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ File m5943oOooOoOooO(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static void m5944oOooooOooo(String str) {
        if (f6990oOooooOooo) {
            m5937O0O0oO0O0o().m1629oOooOoOooO(str);
        }
    }
}
