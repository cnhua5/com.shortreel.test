package p286oOoooOoo;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p225o0oOOo0oOO.oOoOoOoO;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;

/* renamed from: oOooɪoOooӒɪ.OoO0ƊOoO0јƊ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6558OoO0OoO0 implements oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Set f18359O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Set f18360O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final oOOoooOOoo f18361O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Set f18362oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Set f18363oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Set f18364oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Set f18365oOooooOooo;

    /* renamed from: oOooɪoOooӒɪ.OoO0ƊOoO0јƊ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Set f18366oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final oOoOoOoO f18367oOooooOooo;

        public oOooOoOooO(Set set, oOoOoOoO oooooooo) {
            this.f18366oOooOoOooO = set;
            this.f18367oOooooOooo = oooooooo;
        }
    }

    public C6558OoO0OoO0(C6559oOoOoOoO c6559oOoOoOoO, oOOoooOOoo oooooooooo) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (C6553O0oo0O0oo0 c6553O0oo0O0oo0 : c6559oOoOoOoO.m18306O0O0oO0O0o()) {
            if (c6553O0oo0O0oo0.m18266O000oO000o()) {
                if (c6553O0oo0O0oo0.m18268O0O0oO0O0o()) {
                    hashSet4.add(c6553O0oo0O0oo0.m18270oOoOoOoO());
                } else {
                    hashSet.add(c6553O0oo0O0oo0.m18270oOoOoOoO());
                }
            } else if (c6553O0oo0O0oo0.m18269oOOoooOOoo()) {
                hashSet3.add(c6553O0oo0O0oo0.m18270oOoOoOoO());
            } else if (c6553O0oo0O0oo0.m18268O0O0oO0O0o()) {
                hashSet5.add(c6553O0oo0O0oo0.m18270oOoOoOoO());
            } else {
                hashSet2.add(c6553O0oo0O0oo0.m18270oOoOoOoO());
            }
        }
        if (!c6559oOoOoOoO.m18310O0o00O0o00().isEmpty()) {
            hashSet.add(C6557Oo0oOOo0oO.m18290oOooooOooo(oOoOoOoO.class));
        }
        this.f18364oOooOoOooO = Collections.unmodifiableSet(hashSet);
        this.f18365oOooooOooo = Collections.unmodifiableSet(hashSet2);
        this.f18363oOoOoOoO = Collections.unmodifiableSet(hashSet3);
        this.f18362oOOoooOOoo = Collections.unmodifiableSet(hashSet4);
        this.f18359O000oO000o = Collections.unmodifiableSet(hashSet5);
        this.f18360O00ooO00oo = c6559oOoOoOoO.m18310O0o00O0o00();
        this.f18361O0O0oO0O0o = oooooooooo;
    }

    @Override // p286oOoooOoo.oOOoooOOoo
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Object mo18291O000oO000o(C6557Oo0oOOo0oO c6557Oo0oOOo0oO) {
        if (this.f18364oOooOoOooO.contains(c6557Oo0oOOo0oO)) {
            return this.f18361O0O0oO0O0o.mo18291O000oO000o(c6557Oo0oOOo0oO);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", c6557Oo0oOOo0oO));
    }

    @Override // p286oOoooOoo.oOOoooOOoo
    /* renamed from: O00ooťO00ooӂť */
    public InterfaceC6468oOooooOooo mo18231O00ooO00oo(C6557Oo0oOOo0oO c6557Oo0oOOo0oO) {
        if (this.f18365oOooooOooo.contains(c6557Oo0oOOo0oO)) {
            return this.f18361O0O0oO0O0o.mo18231O00ooO00oo(c6557Oo0oOOo0oO);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", c6557Oo0oOOo0oO));
    }

    @Override // p286oOoooOoo.oOOoooOOoo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public InterfaceC6468oOooooOooo mo18232O0O0oO0O0o(C6557Oo0oOOo0oO c6557Oo0oOOo0oO) {
        if (this.f18359O000oO000o.contains(c6557Oo0oOOo0oO)) {
            return this.f18361O0O0oO0O0o.mo18232O0O0oO0O0o(c6557Oo0oOOo0oO);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", c6557Oo0oOOo0oO));
    }

    @Override // p286oOoooOoo.oOOoooOOoo
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public Set mo18292O0OOoO0OOo(C6557Oo0oOOo0oO c6557Oo0oOOo0oO) {
        if (this.f18362oOOoooOOoo.contains(c6557Oo0oOOo0oO)) {
            return this.f18361O0O0oO0O0o.mo18292O0OOoO0OOo(c6557Oo0oOOo0oO);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", c6557Oo0oOOo0oO));
    }

    @Override // p286oOoooOoo.oOOoooOOoo
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public p233o0ooo0oo.oOooOoOooO mo18293O0Oo0O0Oo0(Class cls) {
        return mo18240oOoOoOoO(C6557Oo0oOOo0oO.m18290oOooooOooo(cls));
    }

    @Override // p286oOoooOoo.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public InterfaceC6468oOooooOooo mo18294oOOoooOOoo(Class cls) {
        return mo18231O00ooO00oo(C6557Oo0oOOo0oO.m18290oOooooOooo(cls));
    }

    @Override // p286oOoooOoo.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public p233o0ooo0oo.oOooOoOooO mo18240oOoOoOoO(C6557Oo0oOOo0oO c6557Oo0oOOo0oO) {
        if (this.f18363oOoOoOoO.contains(c6557Oo0oOOo0oO)) {
            return this.f18361O0O0oO0O0o.mo18240oOoOoOoO(c6557Oo0oOOo0oO);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", c6557Oo0oOOo0oO));
    }

    @Override // p286oOoooOoo.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Object mo18295oOooOoOooO(Class cls) {
        if (!this.f18364oOooOoOooO.contains(C6557Oo0oOOo0oO.m18290oOooooOooo(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objMo18295oOooOoOooO = this.f18361O0O0oO0O0o.mo18295oOooOoOooO(cls);
        return !cls.equals(oOoOoOoO.class) ? objMo18295oOooOoOooO : new oOooOoOooO(this.f18360O00ooO00oo, (oOoOoOoO) objMo18295oOooOoOooO);
    }
}
