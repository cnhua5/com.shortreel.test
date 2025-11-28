package p131OoO0OoO0;

import io.reactivex.rxjava3.core.O0o00O0o00;
import io.reactivex.rxjava3.internal.util.C5932oOooOoOooO;
import io.reactivex.rxjava3.internal.util.O00ooO00oo;
import io.reactivex.rxjava3.internal.util.oOOoooOOoo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: OoO0ΕOoO0ˌΕ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOooOoOooO implements O0o00O0o00, oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean f3698O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public oOoOoOoO f3699O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f3700O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public C5932oOooOoOooO f3701O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public volatile boolean f3702O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC1197oOooooOooo f3703oOOoooOOoo;

    public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this(interfaceC1197oOooooOooo, false);
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void cancel() {
        this.f3699O00ooO00oo.cancel();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m3083oOooOoOooO() {
        C5932oOooOoOooO c5932oOooOoOooO;
        do {
            synchronized (this) {
                try {
                    c5932oOooOoOooO = this.f3701O0OOoO0OOo;
                    if (c5932oOooOoOooO == null) {
                        this.f3700O0O0oO0O0o = false;
                        return;
                    }
                    this.f3701O0OOoO0OOo = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (!c5932oOooOoOooO.m13957oOooOoOooO(this.f3703oOOoooOOoo));
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onComplete() {
        if (this.f3702O0Oo0O0Oo0) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f3702O0Oo0O0Oo0) {
                    return;
                }
                if (!this.f3700O0O0oO0O0o) {
                    this.f3702O0Oo0O0Oo0 = true;
                    this.f3700O0O0oO0O0o = true;
                    this.f3703oOOoooOOoo.onComplete();
                } else {
                    C5932oOooOoOooO c5932oOooOoOooO = this.f3701O0OOoO0OOo;
                    if (c5932oOooOoOooO == null) {
                        c5932oOooOoOooO = new C5932oOooOoOooO(4);
                        this.f3701O0OOoO0OOo = c5932oOooOoOooO;
                    }
                    c5932oOooOoOooO.m13958oOooooOooo(O00ooO00oo.m13939oOooooOooo());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onError(Throwable th) {
        if (this.f3702O0Oo0O0Oo0) {
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.f3702O0Oo0O0Oo0) {
                    if (this.f3700O0O0oO0O0o) {
                        this.f3702O0Oo0O0Oo0 = true;
                        C5932oOooOoOooO c5932oOooOoOooO = this.f3701O0OOoO0OOo;
                        if (c5932oOooOoOooO == null) {
                            c5932oOooOoOooO = new C5932oOooOoOooO(4);
                            this.f3701O0OOoO0OOo = c5932oOooOoOooO;
                        }
                        Object objM13937oOoOoOoO = O00ooO00oo.m13937oOoOoOoO(th);
                        if (this.f3698O000oO000o) {
                            c5932oOooOoOooO.m13958oOooooOooo(objM13937oOoOoOoO);
                        } else {
                            c5932oOooOoOooO.m13956oOoOoOoO(objM13937oOoOoOoO);
                        }
                        return;
                    }
                    this.f3702O0Oo0O0Oo0 = true;
                    this.f3700O0O0oO0O0o = true;
                    z = false;
                }
                if (z) {
                    p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
                } else {
                    this.f3703oOOoooOOoo.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onNext(Object obj) {
        if (this.f3702O0Oo0O0Oo0) {
            return;
        }
        if (obj == null) {
            this.f3699O00ooO00oo.cancel();
            onError(oOOoooOOoo.m13952oOooooOooo("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f3702O0Oo0O0Oo0) {
                    return;
                }
                if (!this.f3700O0O0oO0O0o) {
                    this.f3700O0O0oO0O0o = true;
                    this.f3703oOOoooOOoo.onNext(obj);
                    m3083oOooOoOooO();
                } else {
                    C5932oOooOoOooO c5932oOooOoOooO = this.f3701O0OOoO0OOo;
                    if (c5932oOooOoOooO == null) {
                        c5932oOooOoOooO = new C5932oOooOoOooO(4);
                        this.f3701O0OOoO0OOo = c5932oOooOoOooO;
                    }
                    c5932oOooOoOooO.m13958oOooooOooo(O00ooO00oo.m13936oOOoooOOoo(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onSubscribe(oOoOoOoO oooooooo) {
        if (p114Oo0OOo0O.oOoOoOoO.m2541O0O0oO0O0o(this.f3699O00ooO00oo, oooooooo)) {
            this.f3699O00ooO00oo = oooooooo;
            this.f3703oOOoooOOoo.onSubscribe(this);
        }
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void request(long j) {
        this.f3699O00ooO00oo.request(j);
    }

    public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, boolean z) {
        this.f3703oOOoooOOoo = interfaceC1197oOooooOooo;
        this.f3698O000oO000o = z;
    }
}
