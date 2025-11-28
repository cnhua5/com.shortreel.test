package p126OoO0OOoO0O;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OoO0OƌOoO0Oҏƌ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0Oo0O0Oo0 implements InterfaceC1233oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f3425O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f3426O00ooO00oo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0O0oO0O0o f3429oOooOoOooO = new O0O0oO0O0o();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C1224oOooooOooo f3430oOooooOooo = new C1224oOooooOooo();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Map f3428oOoOoOoO = new HashMap();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Map f3427oOOoooOOoo = new HashMap();

    /* renamed from: OoO0OƌOoO0Oҏƌ.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements InterfaceC1228O0o0oO0o0o {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public Class f3431oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final C1224oOooooOooo f3432oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f3433oOooooOooo;

        public oOooOoOooO(C1224oOooooOooo c1224oOooooOooo) {
            this.f3432oOooOoOooO = c1224oOooooOooo;
        }

        public boolean equals(Object obj) {
            if (obj instanceof oOooOoOooO) {
                oOooOoOooO oooooooooo = (oOooOoOooO) obj;
                if (this.f3433oOooooOooo == oooooooooo.f3433oOooooOooo && this.f3431oOoOoOoO == oooooooooo.f3431oOoOoOoO) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = this.f3433oOooooOooo * 31;
            Class cls = this.f3431oOoOoOoO;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        @Override // p126OoO0OOoO0O.InterfaceC1228O0o0oO0o0o
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo2867oOooOoOooO() {
            this.f3432oOooOoOooO.m2901oOoOoOoO(this);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m2868oOooooOooo(int i, Class cls) {
            this.f3433oOooooOooo = i;
            this.f3431oOoOoOoO = cls;
        }

        public String toString() {
            return "Key{size=" + this.f3433oOooooOooo + "array=" + this.f3431oOoOoOoO + AbstractJsonLexerKt.END_OBJ;
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1224oOooooOooo extends oOoOoOoO {
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public oOooOoOooO m2869O000oO000o(int i, Class cls) {
            oOooOoOooO oooooooooo = (oOooOoOooO) m2902oOooooOooo();
            oooooooooo.m2868oOooooOooo(i, cls);
            return oooooooooo;
        }

        @Override // p126OoO0OOoO0O.oOoOoOoO
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public oOooOoOooO mo2871oOooOoOooO() {
            return new oOooOoOooO(this);
        }
    }

    public O0Oo0O0Oo0(int i) {
        this.f3425O000oO000o = i;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m2852O000oO000o(int i, Class cls) {
        NavigableMap navigableMapM2859O0o0OO0o0O = m2859O0o0OO0o0O(cls);
        Integer num = (Integer) navigableMapM2859O0o0OO0o0O.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM2859O0o0OO0o0O.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapM2859O0o0OO0o0O.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m2853O00ooO00oo() {
        m2854O0O0oO0O0o(this.f3425O000oO000o);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m2854O0O0oO0O0o(int i) {
        while (this.f3426O00ooO00oo > i) {
            Object objM2842O00ooO00oo = this.f3429oOooOoOooO.m2842O00ooO00oo();
            AbstractC6160O0OooO0Ooo.m16100O000oO000o(objM2842O00ooO00oo);
            InterfaceC1232oOooOoOooO interfaceC1232oOooOoOooOM2855O0OOoO0OOo = m2855O0OOoO0OOo(objM2842O00ooO00oo);
            this.f3426O00ooO00oo -= interfaceC1232oOooOoOooOM2855O0OOoO0OOo.mo2838oOooOoOooO(objM2842O00ooO00oo) * interfaceC1232oOooOoOooOM2855O0OOoO0OOo.mo2839oOooooOooo();
            m2852O000oO000o(interfaceC1232oOooOoOooOM2855O0OOoO0OOo.mo2838oOooOoOooO(objM2842O00ooO00oo), objM2842O00ooO00oo.getClass());
            if (Log.isLoggable(interfaceC1232oOooOoOooOM2855O0OOoO0OOo.getTag(), 2)) {
                Log.v(interfaceC1232oOooOoOooOM2855O0OOoO0OOo.getTag(), "evicted: " + interfaceC1232oOooOoOooOM2855O0OOoO0OOo.mo2838oOooOoOooO(objM2842O00ooO00oo));
            }
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final InterfaceC1232oOooOoOooO m2855O0OOoO0OOo(Object obj) {
        return m2856O0Oo0O0Oo0(obj.getClass());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final InterfaceC1232oOooOoOooO m2856O0Oo0O0Oo0(Class cls) {
        InterfaceC1232oOooOoOooO o00ooO00oo;
        InterfaceC1232oOooOoOooO interfaceC1232oOooOoOooO = (InterfaceC1232oOooOoOooO) this.f3427oOOoooOOoo.get(cls);
        if (interfaceC1232oOooOoOooO != null) {
            return interfaceC1232oOooOoOooO;
        }
        if (cls.equals(int[].class)) {
            o00ooO00oo = new O0OOoO0OOo();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            o00ooO00oo = new O00ooO00oo();
        }
        this.f3427oOOoooOOoo.put(cls, o00ooO00oo);
        return o00ooO00oo;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final Object m2857O0OooO0Ooo(oOooOoOooO oooooooooo) {
        return this.f3429oOooOoOooO.m2845oOooOoOooO(oooooooooo);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final Object m2858O0o00O0o00(oOooOoOooO oooooooooo, Class cls) {
        InterfaceC1232oOooOoOooO interfaceC1232oOooOoOooOM2856O0Oo0O0Oo0 = m2856O0Oo0O0Oo0(cls);
        Object objM2857O0OooO0Ooo = m2857O0OooO0Ooo(oooooooooo);
        if (objM2857O0OooO0Ooo != null) {
            this.f3426O00ooO00oo -= interfaceC1232oOooOoOooOM2856O0Oo0O0Oo0.mo2838oOooOoOooO(objM2857O0OooO0Ooo) * interfaceC1232oOooOoOooOM2856O0Oo0O0Oo0.mo2839oOooooOooo();
            m2852O000oO000o(interfaceC1232oOooOoOooOM2856O0Oo0O0Oo0.mo2838oOooOoOooO(objM2857O0OooO0Ooo), cls);
        }
        if (objM2857O0OooO0Ooo != null) {
            return objM2857O0OooO0Ooo;
        }
        if (Log.isLoggable(interfaceC1232oOooOoOooOM2856O0Oo0O0Oo0.getTag(), 2)) {
            Log.v(interfaceC1232oOooOoOooOM2856O0Oo0O0Oo0.getTag(), "Allocated " + oooooooooo.f3433oOooooOooo + " bytes");
        }
        return interfaceC1232oOooOoOooOM2856O0Oo0O0Oo0.newArray(oooooooooo.f3433oOooooOooo);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final NavigableMap m2859O0o0OO0o0O(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.f3428oOoOoOoO.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f3428oOoOoOoO.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final boolean m2860O0o0oO0o0o() {
        int i = this.f3426O00ooO00oo;
        return i == 0 || this.f3425O000oO000o / i >= 2;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final boolean m2861O0oO0O0oO0(int i) {
        return i <= this.f3425O000oO000o / 2;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final boolean m2862O0oOOO0oOO(int i, Integer num) {
        if (num != null) {
            return m2860O0o0oO0o0o() || num.intValue() <= i * 8;
        }
        return false;
    }

    @Override // p126OoO0OOoO0O.InterfaceC1233oOooooOooo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized Object mo2863oOOoooOOoo(int i, Class cls) {
        return m2858O0o00O0o00(this.f3430oOooooOooo.m2869O000oO000o(i, cls), cls);
    }

    @Override // p126OoO0OOoO0O.InterfaceC1233oOooooOooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized Object mo2864oOoOoOoO(int i, Class cls) {
        Integer num;
        try {
            num = (Integer) m2859O0o0OO0o0O(cls).ceilingKey(Integer.valueOf(i));
        } catch (Throwable th) {
            throw th;
        }
        return m2858O0o00O0o00(m2862O0oOOO0oOO(i, num) ? this.f3430oOooooOooo.m2869O000oO000o(num.intValue(), cls) : this.f3430oOooooOooo.m2869O000oO000o(i, cls), cls);
    }

    @Override // p126OoO0OOoO0O.InterfaceC1233oOooooOooo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void mo2865oOooOoOooO(int i) {
        try {
            if (i >= 40) {
                mo2866oOooooOooo();
            } else if (i >= 20 || i == 15) {
                m2854O0O0oO0O0o(this.f3425O000oO000o / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p126OoO0OOoO0O.InterfaceC1233oOooooOooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized void mo2866oOooooOooo() {
        m2854O0O0oO0O0o(0);
    }

    @Override // p126OoO0OOoO0O.InterfaceC1233oOooooOooo
    public synchronized void put(Object obj) {
        Class<?> cls = obj.getClass();
        InterfaceC1232oOooOoOooO interfaceC1232oOooOoOooOM2856O0Oo0O0Oo0 = m2856O0Oo0O0Oo0(cls);
        int iMo2838oOooOoOooO = interfaceC1232oOooOoOooOM2856O0Oo0O0Oo0.mo2838oOooOoOooO(obj);
        int iMo2839oOooooOooo = interfaceC1232oOooOoOooOM2856O0Oo0O0Oo0.mo2839oOooooOooo() * iMo2838oOooOoOooO;
        if (m2861O0oO0O0oO0(iMo2839oOooooOooo)) {
            oOooOoOooO ooooooooooM2869O000oO000o = this.f3430oOooooOooo.m2869O000oO000o(iMo2838oOooOoOooO, cls);
            this.f3429oOooOoOooO.m2843oOOoooOOoo(ooooooooooM2869O000oO000o, obj);
            NavigableMap navigableMapM2859O0o0OO0o0O = m2859O0o0OO0o0O(cls);
            Integer num = (Integer) navigableMapM2859O0o0OO0o0O.get(Integer.valueOf(ooooooooooM2869O000oO000o.f3433oOooooOooo));
            Integer numValueOf = Integer.valueOf(ooooooooooM2869O000oO000o.f3433oOooooOooo);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM2859O0o0OO0o0O.put(numValueOf, Integer.valueOf(iIntValue));
            this.f3426O00ooO00oo += iMo2839oOooooOooo;
            m2853O00ooO00oo();
        }
    }
}
