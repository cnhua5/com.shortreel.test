package p175o000o000;

import java.util.ArrayList;
import java.util.List;
import p118Oo0oOOo0oO.oOOoooOOoo;

/* renamed from: o000ơo000ࠦơ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6145oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f16138oOooOoOooO = new ArrayList();

    /* renamed from: o000ơo000ࠦơ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static final class C0680oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Class f16139oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final oOOoooOOoo f16140oOooooOooo;

        public C0680oOooOoOooO(Class cls, oOOoooOOoo oooooooooo) {
            this.f16139oOooOoOooO = cls;
            this.f16140oOooooOooo = oooooooooo;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean m16021oOooOoOooO(Class cls) {
            return this.f16139oOooOoOooO.isAssignableFrom(cls);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void m16019oOooOoOooO(Class cls, oOOoooOOoo oooooooooo) {
        this.f16138oOooOoOooO.add(new C0680oOooOoOooO(cls, oooooooooo));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized oOOoooOOoo m16020oOooooOooo(Class cls) {
        for (C0680oOooOoOooO c0680oOooOoOooO : this.f16138oOooOoOooO) {
            if (c0680oOooOoOooO.m16021oOooOoOooO(cls)) {
                return c0680oOooOoOooO.f16140oOooooOooo;
            }
        }
        return null;
    }
}
