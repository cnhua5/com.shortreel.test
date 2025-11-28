package p127OoO0oOoO0o;

import android.util.Log;
import androidx.core.util.Pools;
import java.util.Map;
import java.util.concurrent.Executor;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p118Oo0oOOo0oO.O000oO000o;
import p127OoO0oOoO0o.C1247O0oOoO0oOo;
import p127OoO0oOoO0o.O0OOoO0OOo;
import p132OoOO0OoOO0.C1263oOooooOooo;
import p132OoOO0OoOO0.InterfaceC1262oOooOoOooO;
import p132OoOO0OoOO0.O0OOoO0OOo;
import p173o000Oo000O.O0O0oO0O0o;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;
import p180o00OOo00OO.O00ooO00oo;
import p181o00Ooo00Oo.oOooOoOooO;

/* renamed from: OoO0oƋOoO0oǯƋ.O0o00ŬO0o00̹Ŭ */
/* loaded from: classes3.dex */
public class O0o00O0o00 implements InterfaceC1244O0o0oO0o0o, O0OOoO0OOo.oOooOoOooO, C1247O0oOoO0oOo.oOooOoOooO {

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final boolean f3546O0Oo0O0Oo0 = Log.isLoggable("Engine", 2);

    /* renamed from: O000oŠO000o͗Š */
    public final Oo0OOOo0OO f3547O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final oOoOoOoO f3548O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final C1239oOooOoOooO f3549O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final C1253oOooOoOooO f3550O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş */
    public final C1240oOooooOooo f3551oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final O0OOoO0OOo f3552oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final O0ooO0oo f3553oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final C1246O0oOOO0oOO f3554oOooooOooo;

    /* renamed from: OoO0oƋOoO0oǯƋ.O0o00ŬO0o00̹Ŭ$oOOooşoOOooವş */
    public class oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę */
        public final C1241O0o0OO0o0O f3556oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final O0O0oO0O0o f3557oOooooOooo;

        public oOOoooOOoo(O0O0oO0O0o o0O0oO0O0o, C1241O0o0OO0o0O c1241O0o0OO0o0O) {
            this.f3557oOooooOooo = o0O0oO0O0o;
            this.f3556oOooOoOooO = c1241O0o0OO0o0O;
        }

        /* renamed from: oOooOęoOooOၑę */
        public void m2995oOooOoOooO() {
            synchronized (O0o00O0o00.this) {
                this.f3556oOooOoOooO.m3014O0ooO0oo(this.f3557oOooooOooo);
            }
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ.O0o00ŬO0o00̹Ŭ$oOoOŞoOoO๓Ş */
    public static class oOoOoOoO implements O0OOoO0OOo.O000oO000o {

        /* renamed from: oOooOęoOooOၑę */
        public final InterfaceC1262oOooOoOooO.InterfaceC0041oOooOoOooO f3558oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public volatile InterfaceC1262oOooOoOooO f3559oOooooOooo;

        public oOoOoOoO(InterfaceC1262oOooOoOooO.InterfaceC0041oOooOoOooO interfaceC0041oOooOoOooO) {
            this.f3558oOooOoOooO = interfaceC0041oOooOoOooO;
        }

        @Override // p127OoO0oOoO0o.O0OOoO0OOo.O000oO000o
        /* renamed from: oOooOęoOooOၑę */
        public InterfaceC1262oOooOoOooO mo2960oOooOoOooO() {
            if (this.f3559oOooooOooo == null) {
                synchronized (this) {
                    try {
                        if (this.f3559oOooooOooo == null) {
                            this.f3559oOooooOooo = this.f3558oOooOoOooO.build();
                        }
                        if (this.f3559oOooooOooo == null) {
                            this.f3559oOooooOooo = new C1263oOooooOooo();
                        }
                    } finally {
                    }
                }
            }
            return this.f3559oOooooOooo;
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę */
    public static class C1239oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş */
        public int f3560oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final O0OOoO0OOo.O000oO000o f3561oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final Pools.Pool f3562oOooooOooo = oOooOoOooO.m16150oOOoooOOoo(150, new C0036oOooOoOooO());

        /* renamed from: OoO0oƋOoO0oǯƋ.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę$oOooOęoOooOၑę */
        public class C0036oOooOoOooO implements oOooOoOooO.oOOoooOOoo {
            public C0036oOooOoOooO() {
            }

            @Override // p181o00Ooo00Oo.oOooOoOooO.oOOoooOOoo
            /* renamed from: oOoooĚoOoooюĚ */
            public O0OOoO0OOo mo2997oOooOoOooO() {
                C1239oOooOoOooO c1239oOooOoOooO = C1239oOooOoOooO.this;
                return new O0OOoO0OOo(c1239oOooOoOooO.f3561oOooOoOooO, c1239oOooOoOooO.f3562oOooooOooo);
            }
        }

        public C1239oOooOoOooO(O0OOoO0OOo.O000oO000o o000oO000o) {
            this.f3561oOooOoOooO = o000oO000o;
        }

        /* renamed from: oOooOęoOooOၑę */
        public O0OOoO0OOo m2996oOooOoOooO(com.bumptech.glide.oOOoooOOoo oooooooooo, Object obj, C1245O0oO0O0oO0 c1245O0oO0O0oO0, O000oO000o o000oO000o, int i, int i2, Class cls, Class cls2, com.bumptech.glide.O0O0oO0O0o o0O0oO0O0o, AbstractC1236O0OooO0Ooo abstractC1236O0OooO0Ooo, Map map, boolean z, boolean z2, boolean z3, p118Oo0oOOo0oO.O0OOoO0OOo o0OOoO0OOo, O0OOoO0OOo.InterfaceC1235oOooooOooo interfaceC1235oOooooOooo) {
            O0OOoO0OOo o0OOoO0OOo2 = (O0OOoO0OOo) AbstractC6160O0OooO0Ooo.m16100O000oO000o((O0OOoO0OOo) this.f3562oOooooOooo.acquire());
            int i3 = this.f3560oOoOoOoO;
            this.f3560oOoOoOoO = i3 + 1;
            return o0OOoO0OOo2.m2941O0oO0O0oO0(oooooooooo, obj, c1245O0oO0O0oO0, o000oO000o, i, i2, cls, cls2, o0O0oO0O0o, abstractC1236O0OooO0Ooo, map, z, z2, z3, o0OOoO0OOo, interfaceC1235oOooooOooo, i3);
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ.O0o00ŬO0o00̹Ŭ$oOoooĚoOoooюĚ */
    public static class C1240oOooooOooo {

        /* renamed from: O000oŠO000o͗Š */
        public final InterfaceC1244O0o0oO0o0o f3564O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final C1247O0oOoO0oOo.oOooOoOooO f3565O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final Pools.Pool f3566O0O0oO0O0o = p181o00Ooo00Oo.oOooOoOooO.m16150oOOoooOOoo(150, new oOooOoOooO());

        /* renamed from: oOOooşoOOooವş */
        public final p139OoOoOoOo.oOooOoOooO f3567oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final p139OoOoOoOo.oOooOoOooO f3568oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final p139OoOoOoOo.oOooOoOooO f3569oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final p139OoOoOoOo.oOooOoOooO f3570oOooooOooo;

        /* renamed from: OoO0oƋOoO0oǯƋ.O0o00ŬO0o00̹Ŭ$oOoooĚoOoooюĚ$oOooOęoOooOၑę */
        public class oOooOoOooO implements oOooOoOooO.oOOoooOOoo {
            public oOooOoOooO() {
            }

            @Override // p181o00Ooo00Oo.oOooOoOooO.oOOoooOOoo
            /* renamed from: oOoooĚoOoooюĚ */
            public C1241O0o0OO0o0O mo2997oOooOoOooO() {
                C1240oOooooOooo c1240oOooooOooo = C1240oOooooOooo.this;
                return new C1241O0o0OO0o0O(c1240oOooooOooo.f3569oOooOoOooO, c1240oOooooOooo.f3570oOooooOooo, c1240oOooooOooo.f3568oOoOoOoO, c1240oOooooOooo.f3567oOOoooOOoo, c1240oOooooOooo.f3564O000oO000o, c1240oOooooOooo.f3565O00ooO00oo, c1240oOooooOooo.f3566O0O0oO0O0o);
            }
        }

        public C1240oOooooOooo(p139OoOoOoOo.oOooOoOooO oooooooooo, p139OoOoOoOo.oOooOoOooO oooooooooo2, p139OoOoOoOo.oOooOoOooO oooooooooo3, p139OoOoOoOo.oOooOoOooO oooooooooo4, InterfaceC1244O0o0oO0o0o interfaceC1244O0o0oO0o0o, C1247O0oOoO0oOo.oOooOoOooO oooooooooo5) {
            this.f3569oOooOoOooO = oooooooooo;
            this.f3570oOooooOooo = oooooooooo2;
            this.f3568oOoOoOoO = oooooooooo3;
            this.f3567oOOoooOOoo = oooooooooo4;
            this.f3564O000oO000o = interfaceC1244O0o0oO0o0o;
            this.f3565O00ooO00oo = oooooooooo5;
        }

        /* renamed from: oOooOęoOooOၑę */
        public C1241O0o0OO0o0O m2999oOooOoOooO(O000oO000o o000oO000o, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((C1241O0o0OO0o0O) AbstractC6160O0OooO0Ooo.m16100O000oO000o((C1241O0o0OO0o0O) this.f3566O0O0oO0O0o.acquire())).m3008O0o0OO0o0O(o000oO000o, z, z2, z3, z4);
        }
    }

    public O0o00O0o00(p132OoOO0OoOO0.O0OOoO0OOo o0OOoO0OOo, InterfaceC1262oOooOoOooO.InterfaceC0041oOooOoOooO interfaceC0041oOooOoOooO, p139OoOoOoOo.oOooOoOooO oooooooooo, p139OoOoOoOo.oOooOoOooO oooooooooo2, p139OoOoOoOo.oOooOoOooO oooooooooo3, p139OoOoOoOo.oOooOoOooO oooooooooo4, boolean z) {
        this(o0OOoO0OOo, interfaceC0041oOooOoOooO, oooooooooo, oooooooooo2, oooooooooo3, oooooooooo4, null, null, null, null, null, null, z);
    }

    /* renamed from: O0OooūO0Oooېū */
    public static void m2983O0OooO0Ooo(String str, long j, O000oO000o o000oO000o) {
        Log.v("Engine", str + " in " + O00ooO00oo.m16088oOooOoOooO(j) + "ms, key: " + o000oO000o);
    }

    /* renamed from: O000oŠO000o͗Š */
    public final C1247O0oOoO0oOo m2984O000oO000o(O000oO000o o000oO000o) {
        OOo0OOo0 oOo0OOo0Mo3095oOoOoOoO = this.f3552oOoOoOoO.mo3095oOoOoOoO(o000oO000o);
        if (oOo0OOo0Mo3095oOoOoOoO == null) {
            return null;
        }
        return oOo0OOo0Mo3095oOoOoOoO instanceof C1247O0oOoO0oOo ? (C1247O0oOoO0oOo) oOo0OOo0Mo3095oOoOoOoO : new C1247O0oOoO0oOo(oOo0OOo0Mo3095oOoOoOoO, true, true, o000oO000o, this);
    }

    /* renamed from: O00ooťO00ooӂť */
    public oOOoooOOoo m2985O00ooO00oo(com.bumptech.glide.oOOoooOOoo oooooooooo, Object obj, O000oO000o o000oO000o, int i, int i2, Class cls, Class cls2, com.bumptech.glide.O0O0oO0O0o o0O0oO0O0o, AbstractC1236O0OooO0Ooo abstractC1236O0OooO0Ooo, Map map, boolean z, boolean z2, p118Oo0oOOo0oO.O0OOoO0OOo o0OOoO0OOo, boolean z3, boolean z4, boolean z5, boolean z6, O0O0oO0O0o o0O0oO0O0o2, Executor executor) {
        long jM16089oOooooOooo = f3546O0Oo0O0Oo0 ? O00ooO00oo.m16089oOooooOooo() : 0L;
        C1245O0oO0O0oO0 c1245O0oO0O0oO0M3022oOooOoOooO = this.f3554oOooooOooo.m3022oOooOoOooO(obj, o000oO000o, i, i2, map, cls, cls2, o0OOoO0OOo);
        synchronized (this) {
            try {
                C1247O0oOoO0oOo c1247O0oOoO0oOoM2988O0Oo0O0Oo0 = m2988O0Oo0O0Oo0(c1245O0oO0O0oO0M3022oOooOoOooO, z3, jM16089oOooooOooo);
                if (c1247O0oOoO0oOoM2988O0Oo0O0Oo0 == null) {
                    return m2990O0o0OO0o0O(oooooooooo, obj, o000oO000o, i, i2, cls, cls2, o0O0oO0O0o, abstractC1236O0OooO0Ooo, map, z, z2, o0OOoO0OOo, z3, z4, z5, z6, o0O0oO0O0o2, executor, c1245O0oO0O0oO0M3022oOooOoOooO, jM16089oOooooOooo);
                }
                o0O0oO0O0o2.mo15876oOooooOooo(c1247O0oOoO0oOoM2988O0Oo0O0Oo0, EnumC1195oOooOoOooO.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final C1247O0oOoO0oOo m2986O0O0oO0O0o(O000oO000o o000oO000o) {
        C1247O0oOoO0oOo c1247O0oOoO0oOoM3051O000oO000o = this.f3550O0OOoO0OOo.m3051O000oO000o(o000oO000o);
        if (c1247O0oOoO0oOoM3051O000oO000o != null) {
            c1247O0oOoO0oOoM3051O000oO000o.m3027oOooooOooo();
        }
        return c1247O0oOoO0oOoM3051O000oO000o;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final C1247O0oOoO0oOo m2987O0OOoO0OOo(O000oO000o o000oO000o) {
        C1247O0oOoO0oOo c1247O0oOoO0oOoM2984O000oO000o = m2984O000oO000o(o000oO000o);
        if (c1247O0oOoO0oOoM2984O000oO000o != null) {
            c1247O0oOoO0oOoM2984O000oO000o.m3027oOooooOooo();
            this.f3550O0OOoO0OOo.m3055oOooOoOooO(o000oO000o, c1247O0oOoO0oOoM2984O000oO000o);
        }
        return c1247O0oOoO0oOoM2984O000oO000o;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final C1247O0oOoO0oOo m2988O0Oo0O0Oo0(C1245O0oO0O0oO0 c1245O0oO0O0oO0, boolean z, long j) {
        if (!z) {
            return null;
        }
        C1247O0oOoO0oOo c1247O0oOoO0oOoM2986O0O0oO0O0o = m2986O0O0oO0O0o(c1245O0oO0O0oO0);
        if (c1247O0oOoO0oOoM2986O0O0oO0O0o != null) {
            if (f3546O0Oo0O0Oo0) {
                m2983O0OooO0Ooo("Loaded resource from active resources", j, c1245O0oO0O0oO0);
            }
            return c1247O0oOoO0oOoM2986O0O0oO0O0o;
        }
        C1247O0oOoO0oOo c1247O0oOoO0oOoM2987O0OOoO0OOo = m2987O0OOoO0OOo(c1245O0oO0O0oO0);
        if (c1247O0oOoO0oOoM2987O0OOoO0OOo == null) {
            return null;
        }
        if (f3546O0Oo0O0Oo0) {
            m2983O0OooO0Ooo("Loaded resource from cache", j, c1245O0oO0O0oO0);
        }
        return c1247O0oOoO0oOoM2987O0OOoO0OOo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void m2989O0o00O0o00(OOo0OOo0 oOo0OOo0) {
        if (!(oOo0OOo0 instanceof C1247O0oOoO0oOo)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((C1247O0oOoO0oOo) oOo0OOo0).m3023O000oO000o();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final oOOoooOOoo m2990O0o0OO0o0O(com.bumptech.glide.oOOoooOOoo oooooooooo, Object obj, O000oO000o o000oO000o, int i, int i2, Class cls, Class cls2, com.bumptech.glide.O0O0oO0O0o o0O0oO0O0o, AbstractC1236O0OooO0Ooo abstractC1236O0OooO0Ooo, Map map, boolean z, boolean z2, p118Oo0oOOo0oO.O0OOoO0OOo o0OOoO0OOo, boolean z3, boolean z4, boolean z5, boolean z6, O0O0oO0O0o o0O0oO0O0o2, Executor executor, C1245O0oO0O0oO0 c1245O0oO0O0oO0, long j) {
        C1241O0o0OO0o0O c1241O0o0OO0o0OM3032oOooOoOooO = this.f3553oOooOoOooO.m3032oOooOoOooO(c1245O0oO0O0oO0, z6);
        if (c1241O0o0OO0o0OM3032oOooOoOooO != null) {
            c1241O0o0OO0o0OM3032oOooOoOooO.m3015oOooOoOooO(o0O0oO0O0o2, executor);
            if (f3546O0Oo0O0Oo0) {
                m2983O0OooO0Ooo("Added to existing load", j, c1245O0oO0O0oO0);
            }
            return new oOOoooOOoo(o0O0oO0O0o2, c1241O0o0OO0o0OM3032oOooOoOooO);
        }
        C1241O0o0OO0o0O c1241O0o0OO0o0OM2999oOooOoOooO = this.f3551oOOoooOOoo.m2999oOooOoOooO(c1245O0oO0O0oO0, z3, z4, z5, z6);
        O0OOoO0OOo o0OOoO0OOoM2996oOooOoOooO = this.f3549O0O0oO0O0o.m2996oOooOoOooO(oooooooooo, obj, c1245O0oO0O0oO0, o000oO000o, i, i2, cls, cls2, o0O0oO0O0o, abstractC1236O0OooO0Ooo, map, z, z2, z6, o0OOoO0OOo, c1241O0o0OO0o0OM2999oOooOoOooO);
        this.f3553oOooOoOooO.m3031oOoOoOoO(c1245O0oO0O0oO0, c1241O0o0OO0o0OM2999oOooOoOooO);
        c1241O0o0OO0o0OM2999oOooOoOooO.m3015oOooOoOooO(o0O0oO0O0o2, executor);
        c1241O0o0OO0o0OM2999oOooOoOooO.m3013O0oooO0ooo(o0OOoO0OOoM2996oOooOoOooO);
        if (f3546O0Oo0O0Oo0) {
            m2983O0OooO0Ooo("Started new load", j, c1245O0oO0O0oO0);
        }
        return new oOOoooOOoo(o0O0oO0O0o2, c1241O0o0OO0o0OM2999oOooOoOooO);
    }

    @Override // p127OoO0oOoO0o.InterfaceC1244O0o0oO0o0o
    /* renamed from: oOOooşoOOooವş */
    public synchronized void mo2991oOOoooOOoo(C1241O0o0OO0o0O c1241O0o0OO0o0O, O000oO000o o000oO000o, C1247O0oOoO0oOo c1247O0oOoO0oOo) {
        if (c1247O0oOoO0oOo != null) {
            try {
                if (c1247O0oOoO0oOo.m3024oOOoooOOoo()) {
                    this.f3550O0OOoO0OOo.m3055oOooOoOooO(o000oO000o, c1247O0oOoO0oOo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3553oOooOoOooO.m3030oOOoooOOoo(o000oO000o, c1241O0o0OO0o0O);
    }

    @Override // p132OoOO0OoOO0.O0OOoO0OOo.oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo2992oOoOoOoO(OOo0OOo0 oOo0OOo0) {
        this.f3547O000oO000o.m3043oOooOoOooO(oOo0OOo0, true);
    }

    @Override // p127OoO0oOoO0o.InterfaceC1244O0o0oO0o0o
    /* renamed from: oOooOęoOooOၑę */
    public synchronized void mo2993oOooOoOooO(C1241O0o0OO0o0O c1241O0o0OO0o0O, O000oO000o o000oO000o) {
        this.f3553oOooOoOooO.m3030oOOoooOOoo(o000oO000o, c1241O0o0OO0o0O);
    }

    @Override // p127OoO0oOoO0o.C1247O0oOoO0oOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo2994oOooooOooo(O000oO000o o000oO000o, C1247O0oOoO0oOo c1247O0oOoO0oOo) {
        this.f3550O0OOoO0OOo.m3053oOOoooOOoo(o000oO000o);
        if (c1247O0oOoO0oOo.m3024oOOoooOOoo()) {
            this.f3552oOoOoOoO.mo3094oOOoooOOoo(o000oO000o, c1247O0oOoO0oOo);
        } else {
            this.f3547O000oO000o.m3043oOooOoOooO(c1247O0oOoO0oOo, false);
        }
    }

    public O0o00O0o00(p132OoOO0OoOO0.O0OOoO0OOo o0OOoO0OOo, InterfaceC1262oOooOoOooO.InterfaceC0041oOooOoOooO interfaceC0041oOooOoOooO, p139OoOoOoOo.oOooOoOooO oooooooooo, p139OoOoOoOo.oOooOoOooO oooooooooo2, p139OoOoOoOo.oOooOoOooO oooooooooo3, p139OoOoOoOo.oOooOoOooO oooooooooo4, O0ooO0oo o0ooO0oo, C1246O0oOOO0oOO c1246O0oOOO0oOO, C1253oOooOoOooO c1253oOooOoOooO, C1240oOooooOooo c1240oOooooOooo, C1239oOooOoOooO c1239oOooOoOooO, Oo0OOOo0OO oo0OOOo0OO, boolean z) {
        this.f3552oOoOoOoO = o0OOoO0OOo;
        oOoOoOoO oooooooo = new oOoOoOoO(interfaceC0041oOooOoOooO);
        this.f3548O00ooO00oo = oooooooo;
        C1253oOooOoOooO c1253oOooOoOooO2 = c1253oOooOoOooO == null ? new C1253oOooOoOooO(z) : c1253oOooOoOooO;
        this.f3550O0OOoO0OOo = c1253oOooOoOooO2;
        c1253oOooOoOooO2.m3052O00ooO00oo(this);
        this.f3554oOooooOooo = c1246O0oOOO0oOO == null ? new C1246O0oOOO0oOO() : c1246O0oOOO0oOO;
        this.f3553oOooOoOooO = o0ooO0oo == null ? new O0ooO0oo() : o0ooO0oo;
        this.f3551oOOoooOOoo = c1240oOooooOooo == null ? new C1240oOooooOooo(oooooooooo, oooooooooo2, oooooooooo3, oooooooooo4, this, this) : c1240oOooooOooo;
        this.f3549O0O0oO0O0o = c1239oOooOoOooO == null ? new C1239oOooOoOooO(oooooooo) : c1239oOooOoOooO;
        this.f3547O000oO000o = oo0OOOo0OO == null ? new Oo0OOOo0OO() : oo0OOOo0OO;
        o0OOoO0OOo.mo3089O000oO000o(this);
    }
}
