package p070OOOOoOOOOo;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.util.O0O0oO0O0o;
import io.reactivex.rxjava3.internal.util.oOOoooOOoo;
import java.util.ArrayList;
import java.util.Objects;
import p322ooOoooOo.oOooOoOooO;

/* renamed from: OOOOoΊOOOOoඋΊ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C1086oOooooOooo implements oOoOoOoO, oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public volatile boolean f2084O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public O0O0oO0O0o f2085oOOoooOOoo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m1525O0O0oO0O0o(O0O0oO0O0o o0O0oO0O0o) {
        if (o0O0oO0O0o == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : o0O0oO0O0o.m13945oOooooOooo()) {
            if (obj instanceof oOoOoOoO) {
                try {
                    ((oOoOoOoO) obj).dispose();
                } catch (Throwable th) {
                    oOooOoOooO.m19025oOooooOooo(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw oOOoooOOoo.m13948O00ooO00oo((Throwable) arrayList.get(0));
        }
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
        if (this.f2084O000oO000o) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f2084O000oO000o) {
                    return;
                }
                this.f2084O000oO000o = true;
                O0O0oO0O0o o0O0oO0O0o = this.f2085oOOoooOOoo;
                this.f2085oOOoooOOoo = null;
                m1525O0O0oO0O0o(o0O0oO0O0o);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        return this.f2084O000oO000o;
    }

    @Override // p070OOOOoOOOOo.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo1518oOoOoOoO(oOoOoOoO oooooooo) {
        Objects.requireNonNull(oooooooo, "disposable is null");
        if (!this.f2084O000oO000o) {
            synchronized (this) {
                try {
                    if (!this.f2084O000oO000o) {
                        O0O0oO0O0o o0O0oO0O0o = this.f2085oOOoooOOoo;
                        if (o0O0oO0O0o == null) {
                            o0O0oO0O0o = new O0O0oO0O0o();
                            this.f2085oOOoooOOoo = o0O0oO0O0o;
                        }
                        o0O0oO0O0o.m13944oOooOoOooO(oooooooo);
                        return true;
                    }
                } finally {
                }
            }
        }
        oooooooo.dispose();
        return false;
    }

    @Override // p070OOOOoOOOOo.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo1519oOooOoOooO(oOoOoOoO oooooooo) {
        if (!mo1520oOooooOooo(oooooooo)) {
            return false;
        }
        oooooooo.dispose();
        return true;
    }

    @Override // p070OOOOoOOOOo.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo1520oOooooOooo(oOoOoOoO oooooooo) {
        Objects.requireNonNull(oooooooo, "disposable is null");
        if (this.f2084O000oO000o) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f2084O000oO000o) {
                    return false;
                }
                O0O0oO0O0o o0O0oO0O0o = this.f2085oOOoooOOoo;
                if (o0O0oO0O0o != null && o0O0oO0O0o.m13941O000oO000o(oooooooo)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }
}
