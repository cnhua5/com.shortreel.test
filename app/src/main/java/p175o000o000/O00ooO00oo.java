package p175o000o000;

import java.util.ArrayList;
import java.util.List;
import p118Oo0oOOo0oO.O0o00O0o00;

/* renamed from: o000ơo000ࠦơ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public class O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f16130oOooOoOooO = new ArrayList();

    /* renamed from: o000ơo000ࠦơ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Class f16131oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final O0o00O0o00 f16132oOooooOooo;

        public oOooOoOooO(Class cls, O0o00O0o00 o0o00O0o00) {
            this.f16131oOooOoOooO = cls;
            this.f16132oOooooOooo = o0o00O0o00;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean m16012oOooOoOooO(Class cls) {
            return this.f16131oOooOoOooO.isAssignableFrom(cls);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void m16010oOooOoOooO(Class cls, O0o00O0o00 o0o00O0o00) {
        this.f16130oOooOoOooO.add(new oOooOoOooO(cls, o0o00O0o00));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized O0o00O0o00 m16011oOooooOooo(Class cls) {
        int size = this.f16130oOooOoOooO.size();
        for (int i = 0; i < size; i++) {
            oOooOoOooO oooooooooo = (oOooOoOooO) this.f16130oOooOoOooO.get(i);
            if (oooooooooo.m16012oOooOoOooO(cls)) {
                return oooooooooo.f16132oOooooOooo;
            }
        }
        return null;
    }
}
