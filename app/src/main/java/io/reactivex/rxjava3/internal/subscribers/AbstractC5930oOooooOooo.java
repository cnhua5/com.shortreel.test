package io.reactivex.rxjava3.internal.subscribers;

import io.reactivex.rxjava3.core.O0o00O0o00;
import io.reactivex.rxjava3.operators.oOOoooOOoo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;
import p322ooOoooOo.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.subscribers.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC5930oOooooOooo implements O0o00O0o00, oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public oOoOoOoO f15662O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public oOOoooOOoo f15663O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f15664O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f15665O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC1197oOooooOooo f15666oOOoooOOoo;

    public AbstractC5930oOooooOooo(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.f15666oOOoooOOoo = interfaceC1197oOooooOooo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m13928O000oO000o(Throwable th) {
        oOooOoOooO.m19025oOooooOooo(th);
        this.f15662O000oO000o.cancel();
        onError(th);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int m13929O00ooO00oo(int i) {
        oOOoooOOoo oooooooooo = this.f15663O00ooO00oo;
        if (oooooooooo == null || (i & 4) != 0) {
            return 0;
        }
        int iMo1892oOooOoOooO = oooooooooo.mo1892oOooOoOooO(i);
        if (iMo1892oOooOoOooO != 0) {
            this.f15665O0OOoO0OOo = iMo1892oOooOoOooO;
        }
        return iMo1892oOooOoOooO;
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void cancel() {
        this.f15662O000oO000o.cancel();
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public void clear() {
        this.f15663O00ooO00oo.clear();
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public boolean isEmpty() {
        return this.f15663O00ooO00oo.isEmpty();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m13930oOOoooOOoo() {
        return true;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m13931oOoOoOoO() {
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onComplete() {
        if (this.f15664O0O0oO0O0o) {
            return;
        }
        this.f15664O0O0oO0O0o = true;
        this.f15666oOOoooOOoo.onComplete();
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onError(Throwable th) {
        if (this.f15664O0O0oO0O0o) {
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
        } else {
            this.f15664O0O0oO0O0o = true;
            this.f15666oOOoooOOoo.onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public final void onSubscribe(oOoOoOoO oooooooo) {
        if (p114Oo0OOo0O.oOoOoOoO.m2541O0O0oO0O0o(this.f15662O000oO000o, oooooooo)) {
            this.f15662O000oO000o = oooooooo;
            if (oooooooo instanceof oOOoooOOoo) {
                this.f15663O00ooO00oo = (oOOoooOOoo) oooooooo;
            }
            if (m13930oOOoooOOoo()) {
                this.f15666oOOoooOOoo.onSubscribe(this);
                m13931oOoOoOoO();
            }
        }
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void request(long j) {
        this.f15662O000oO000o.request(j);
    }
}
