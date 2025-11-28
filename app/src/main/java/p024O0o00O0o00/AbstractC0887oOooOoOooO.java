package p024O0o00O0o00;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import p085OOoOOOoO.C1117oOooOoOooO;

/* renamed from: O0o00ŬO0o00̹Ŭ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0887oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public p085OOoOOOoO.oOoOoOoO f374O000oO000o;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOOoooOOoo f379oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f380oOooOoOooO = new ArrayList(1);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f381oOooooOooo = false;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public float f378oOOoooOOoo = 0.0f;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Object f375O00ooO00oo = null;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f376O0O0oO0O0o = -1.0f;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float f377O0OOoO0OOo = -1.0f;

    /* renamed from: O0o00ŬO0o00̹Ŭ.oOooOęoOooOၑę$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o implements oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final List f384oOooOoOooO;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public C1117oOooOoOooO f383oOoOoOoO = null;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public float f382oOOoooOOoo = -1.0f;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public C1117oOooOoOooO f385oOooooOooo = m270O00ooO00oo(0.0f);

        public O000oO000o(List list) {
            this.f384oOooOoOooO = list;
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public float mo269O000oO000o() {
            return ((C1117oOooOoOooO) this.f384oOooOoOooO.get(r0.size() - 1)).m1818oOoOoOoO();
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final C1117oOooOoOooO m270O00ooO00oo(float f) {
            List list = this.f384oOooOoOooO;
            C1117oOooOoOooO c1117oOooOoOooO = (C1117oOooOoOooO) list.get(list.size() - 1);
            if (f >= c1117oOooOoOooO.m1813O00ooO00oo()) {
                return c1117oOooOoOooO;
            }
            for (int size = this.f384oOooOoOooO.size() - 2; size >= 1; size--) {
                C1117oOooOoOooO c1117oOooOoOooO2 = (C1117oOooOoOooO) this.f384oOooOoOooO.get(size);
                if (this.f385oOooooOooo != c1117oOooOoOooO2 && c1117oOooOoOooO2.m1819oOooOoOooO(f)) {
                    return c1117oOooOoOooO2;
                }
            }
            return (C1117oOooOoOooO) this.f384oOooOoOooO.get(0);
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        public boolean isEmpty() {
            return false;
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean mo271oOOoooOOoo(float f) {
            if (this.f385oOooooOooo.m1819oOooOoOooO(f)) {
                return !this.f385oOooooOooo.m1816O0Oo0O0Oo0();
            }
            this.f385oOooooOooo = m270O00ooO00oo(f);
            return true;
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public boolean mo272oOoOoOoO(float f) {
            C1117oOooOoOooO c1117oOooOoOooO = this.f383oOoOoOoO;
            C1117oOooOoOooO c1117oOooOoOooO2 = this.f385oOooooOooo;
            if (c1117oOooOoOooO == c1117oOooOoOooO2 && this.f382oOOoooOOoo == f) {
                return true;
            }
            this.f383oOoOoOoO = c1117oOooOoOooO2;
            this.f382oOOoooOOoo = f;
            return false;
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public C1117oOooOoOooO mo273oOooOoOooO() {
            return this.f385oOooooOooo;
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public float mo274oOooooOooo() {
            return ((C1117oOooOoOooO) this.f384oOooOoOooO.get(0)).m1813O00ooO00oo();
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ.oOooOęoOooOၑę$O00ooťO00ooӂť, reason: invalid class name */
    public static final class O00ooO00oo implements oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final C1117oOooOoOooO f386oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public float f387oOooooOooo = -1.0f;

        public O00ooO00oo(List list) {
            this.f386oOooOoOooO = (C1117oOooOoOooO) list.get(0);
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: O000oŠO000o͗Š */
        public float mo269O000oO000o() {
            return this.f386oOooOoOooO.m1818oOoOoOoO();
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        public boolean isEmpty() {
            return false;
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOOooşoOOooವş */
        public boolean mo271oOOoooOOoo(float f) {
            return !this.f386oOooOoOooO.m1816O0Oo0O0Oo0();
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean mo272oOoOoOoO(float f) {
            if (this.f387oOooooOooo == f) {
                return true;
            }
            this.f387oOooooOooo = f;
            return false;
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public C1117oOooOoOooO mo273oOooOoOooO() {
            return this.f386oOooOoOooO;
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ */
        public float mo274oOooooOooo() {
            return this.f386oOooOoOooO.m1813O00ooO00oo();
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ.oOooOęoOooOၑę$oOOooşoOOooವş, reason: invalid class name */
    public interface oOOoooOOoo {
        /* renamed from: O000oŠO000o͗Š */
        float mo269O000oO000o();

        boolean isEmpty();

        /* renamed from: oOOooşoOOooವş */
        boolean mo271oOOoooOOoo(float f);

        /* renamed from: oOoOŞoOoO๓Ş */
        boolean mo272oOoOoOoO(float f);

        /* renamed from: oOooOęoOooOၑę */
        C1117oOooOoOooO mo273oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        float mo274oOooooOooo();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements oOOoooOOoo {
        public oOoOoOoO() {
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: O000oŠO000o͗Š */
        public float mo269O000oO000o() {
            return 1.0f;
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        public boolean isEmpty() {
            return true;
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOOooşoOOooವş */
        public boolean mo271oOOoooOOoo(float f) {
            return false;
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean mo272oOoOoOoO(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public C1117oOooOoOooO mo273oOooOoOooO() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ */
        public float mo274oOooooOooo() {
            return 0.0f;
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC0888oOooooOooo {
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        void mo137O0O0oO0O0o();
    }

    public AbstractC0887oOooOoOooO(List list) {
        this.f379oOoOoOoO = m259O0oo0O0oo0(list);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static oOOoooOOoo m259O0oo0O0oo0(List list) {
        return list.isEmpty() ? new oOoOoOoO() : list.size() == 1 ? new O00ooO00oo(list) : new O000oO000o(list);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float m260O000oO000o() {
        if (this.f381oOooooOooo) {
            return 0.0f;
        }
        C1117oOooOoOooO c1117oOooOoOooOM268oOooooOooo = m268oOooooOooo();
        if (c1117oOooOoOooOM268oOooooOooo.m1816O0Oo0O0Oo0()) {
            return 0.0f;
        }
        return (this.f378oOOoooOOoo - c1117oOooOoOooOM268oOooooOooo.m1813O00ooO00oo()) / (c1117oOooOoOooOM268oOooooOooo.m1818oOoOoOoO() - c1117oOooOoOooOM268oOooooOooo.m1813O00ooO00oo());
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float m261O00ooO00oo() {
        return this.f378oOOoooOOoo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final float m262O0O0oO0O0o() {
        if (this.f376O0O0oO0O0o == -1.0f) {
            this.f376O0O0oO0O0o = this.f379oOoOoOoO.mo274oOooooOooo();
        }
        return this.f376O0O0oO0O0o;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public Object mo227O0OOoO0OOo() {
        float fM260O000oO000o = m260O000oO000o();
        if (this.f374O000oO000o == null && this.f379oOoOoOoO.mo272oOoOoOoO(fM260O000oO000o) && !mo224O0oOoO0oOo()) {
            return this.f375O00ooO00oo;
        }
        C1117oOooOoOooO c1117oOooOoOooOM268oOooooOooo = m268oOooooOooo();
        Interpolator interpolator = c1117oOooOoOooOM268oOooooOooo.f2348O000oO000o;
        Object objMo210O0Oo0O0Oo0 = (interpolator == null || c1117oOooOoOooOM268oOooooOooo.f2349O00ooO00oo == null) ? mo210O0Oo0O0Oo0(c1117oOooOoOooOM268oOooooOooo, m266oOOoooOOoo()) : mo220O0OooO0Ooo(c1117oOooOoOooOM268oOooooOooo, fM260O000oO000o, interpolator.getInterpolation(fM260O000oO000o), c1117oOooOoOooOM268oOooooOooo.f2349O00ooO00oo.getInterpolation(fM260O000oO000o));
        this.f375O00ooO00oo = objMo210O0Oo0O0Oo0;
        return objMo210O0Oo0O0Oo0;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public abstract Object mo210O0Oo0O0Oo0(C1117oOooOoOooO c1117oOooOoOooO, float f);

    /* renamed from: O0OooūO0Oooېū */
    public Object mo220O0OooO0Ooo(C1117oOooOoOooO c1117oOooOoOooO, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean m263O0o00O0o00() {
        return this.f374O000oO000o != null;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo247O0o0OO0o0O() {
        if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
            com.airbnb.lottie.O000oO000o.m5944oOooooOooo("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i = 0; i < this.f380oOooOoOooO.size(); i++) {
            ((InterfaceC0888oOooooOooo) this.f380oOooOoOooO.get(i)).mo137O0O0oO0O0o();
        }
        if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
            com.airbnb.lottie.O000oO000o.m5942oOoOoOoO("BaseKeyframeAnimation#notifyListeners");
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m264O0o0oO0o0o() {
        this.f381oOooooOooo = true;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public void mo228O0oO0O0oO0(float f) {
        if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
            com.airbnb.lottie.O000oO000o.m5944oOooooOooo("BaseKeyframeAnimation#setProgress");
        }
        if (this.f379oOoOoOoO.isEmpty()) {
            if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
                com.airbnb.lottie.O000oO000o.m5942oOoOoOoO("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f < m262O0O0oO0O0o()) {
            f = m262O0O0oO0O0o();
        } else if (f > mo248oOoOoOoO()) {
            f = mo248oOoOoOoO();
        }
        if (f == this.f378oOOoooOOoo) {
            if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
                com.airbnb.lottie.O000oO000o.m5942oOoOoOoO("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.f378oOOoooOOoo = f;
            if (this.f379oOoOoOoO.mo271oOOoooOOoo(f)) {
                mo247O0o0OO0o0O();
            }
            if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
                com.airbnb.lottie.O000oO000o.m5942oOoOoOoO("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m265O0oOOO0oOO(p085OOoOOOoO.oOoOoOoO oooooooo) {
        p085OOoOOOoO.oOoOoOoO oooooooo2 = this.f374O000oO000o;
        if (oooooooo2 != null) {
            oooooooo2.m1810oOoOoOoO(null);
        }
        this.f374O000oO000o = oooooooo;
        if (oooooooo != null) {
            oooooooo.m1810oOoOoOoO(this);
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public boolean mo224O0oOoO0oOo() {
        return false;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public float m266oOOoooOOoo() {
        Interpolator interpolator;
        C1117oOooOoOooO c1117oOooOoOooOM268oOooooOooo = m268oOooooOooo();
        if (c1117oOooOoOooOM268oOooooOooo == null || c1117oOooOoOooOM268oOooooOooo.m1816O0Oo0O0Oo0() || (interpolator = c1117oOooOoOooOM268oOooooOooo.f2360oOOoooOOoo) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(m260O000oO000o());
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public float mo248oOoOoOoO() {
        if (this.f377O0OOoO0OOo == -1.0f) {
            this.f377O0OOoO0OOo = this.f379oOoOoOoO.mo269O000oO000o();
        }
        return this.f377O0OOoO0OOo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m267oOooOoOooO(InterfaceC0888oOooooOooo interfaceC0888oOooooOooo) {
        this.f380oOooOoOooO.add(interfaceC0888oOooooOooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public C1117oOooOoOooO m268oOooooOooo() {
        if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
            com.airbnb.lottie.O000oO000o.m5944oOooooOooo("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        C1117oOooOoOooO c1117oOooOoOooOMo273oOooOoOooO = this.f379oOoOoOoO.mo273oOooOoOooO();
        if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
            com.airbnb.lottie.O000oO000o.m5942oOoOoOoO("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return c1117oOooOoOooOMo273oOooOoOooO;
    }
}
