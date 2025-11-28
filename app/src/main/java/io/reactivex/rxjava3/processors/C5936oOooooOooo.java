package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.internal.util.C5932oOooOoOooO;
import io.reactivex.rxjava3.internal.util.O00ooO00oo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.processors.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C5936oOooooOooo extends oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOooOoOooO f15701O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f15702O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public C5932oOooOoOooO f15703O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public volatile boolean f15704O0OOoO0OOo;

    public C5936oOooooOooo(oOooOoOooO oooooooooo) {
        this.f15701O000oO000o = oooooooooo;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.f15701O000oO000o.subscribe(interfaceC1197oOooooOooo);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public void m13994Oo0oOOo0oO() {
        C5932oOooOoOooO c5932oOooOoOooO;
        while (true) {
            synchronized (this) {
                try {
                    c5932oOooOoOooO = this.f15703O0O0oO0O0o;
                    if (c5932oOooOoOooO == null) {
                        this.f15702O00ooO00oo = false;
                        return;
                    }
                    this.f15703O0O0oO0O0o = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c5932oOooOoOooO.m13957oOooOoOooO(this.f15701O000oO000o);
        }
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onComplete() {
        if (this.f15704O0OOoO0OOo) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f15704O0OOoO0OOo) {
                    return;
                }
                this.f15704O0OOoO0OOo = true;
                if (!this.f15702O00ooO00oo) {
                    this.f15702O00ooO00oo = true;
                    this.f15701O000oO000o.onComplete();
                    return;
                }
                C5932oOooOoOooO c5932oOooOoOooO = this.f15703O0O0oO0O0o;
                if (c5932oOooOoOooO == null) {
                    c5932oOooOoOooO = new C5932oOooOoOooO(4);
                    this.f15703O0O0oO0O0o = c5932oOooOoOooO;
                }
                c5932oOooOoOooO.m13958oOooooOooo(O00ooO00oo.m13939oOooooOooo());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onError(Throwable th) {
        if (this.f15704O0OOoO0OOo) {
            oOooOoOooO.m2817O0oOoO0oOo(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.f15704O0OOoO0OOo) {
                    this.f15704O0OOoO0OOo = true;
                    if (this.f15702O00ooO00oo) {
                        C5932oOooOoOooO c5932oOooOoOooO = this.f15703O0O0oO0O0o;
                        if (c5932oOooOoOooO == null) {
                            c5932oOooOoOooO = new C5932oOooOoOooO(4);
                            this.f15703O0O0oO0O0o = c5932oOooOoOooO;
                        }
                        c5932oOooOoOooO.m13956oOoOoOoO(O00ooO00oo.m13937oOoOoOoO(th));
                        return;
                    }
                    this.f15702O00ooO00oo = true;
                    z = false;
                }
                if (z) {
                    oOooOoOooO.m2817O0oOoO0oOo(th);
                } else {
                    this.f15701O000oO000o.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onNext(Object obj) {
        if (this.f15704O0OOoO0OOo) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f15704O0OOoO0OOo) {
                    return;
                }
                if (!this.f15702O00ooO00oo) {
                    this.f15702O00ooO00oo = true;
                    this.f15701O000oO000o.onNext(obj);
                    m13994Oo0oOOo0oO();
                } else {
                    C5932oOooOoOooO c5932oOooOoOooO = this.f15703O0O0oO0O0o;
                    if (c5932oOooOoOooO == null) {
                        c5932oOooOoOooO = new C5932oOooOoOooO(4);
                        this.f15703O0O0oO0O0o = c5932oOooOoOooO;
                    }
                    c5932oOooOoOooO.m13958oOooooOooo(O00ooO00oo.m13936oOOoooOOoo(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onSubscribe(oOoOoOoO oooooooo) {
        boolean z = true;
        if (!this.f15704O0OOoO0OOo) {
            synchronized (this) {
                try {
                    if (!this.f15704O0OOoO0OOo) {
                        if (this.f15702O00ooO00oo) {
                            C5932oOooOoOooO c5932oOooOoOooO = this.f15703O0O0oO0O0o;
                            if (c5932oOooOoOooO == null) {
                                c5932oOooOoOooO = new C5932oOooOoOooO(4);
                                this.f15703O0O0oO0O0o = c5932oOooOoOooO;
                            }
                            c5932oOooOoOooO.m13958oOooooOooo(O00ooO00oo.m13935O000oO000o(oooooooo));
                            return;
                        }
                        this.f15702O00ooO00oo = true;
                        z = false;
                    }
                } finally {
                }
            }
        }
        if (z) {
            oooooooo.cancel();
        } else {
            this.f15701O000oO000o.onSubscribe(oooooooo);
            m13994Oo0oOOo0oO();
        }
    }
}
