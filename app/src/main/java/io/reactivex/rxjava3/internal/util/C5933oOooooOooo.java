package io.reactivex.rxjava3.internal.util;

import io.reactivex.rxjava3.core.OOo0OOo0;
import java.util.concurrent.atomic.AtomicReference;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.util.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C5933oOooooOooo extends AtomicReference {
    private static final long serialVersionUID = 3949248817947090603L;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m13959O000oO000o(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        Throwable thM13963oOooOoOooO = m13963oOooOoOooO();
        if (thM13963oOooOoOooO == null) {
            interfaceC1197oOooooOooo.onComplete();
        } else if (thM13963oOooOoOooO != oOOoooOOoo.f15674oOooOoOooO) {
            interfaceC1197oOooooOooo.onError(thM13963oOooOoOooO);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m13960O00ooO00oo(OOo0OOo0 oOo0OOo0) {
        Throwable thM13963oOooOoOooO = m13963oOooOoOooO();
        if (thM13963oOooOoOooO == null) {
            oOo0OOo0.onComplete();
        } else if (thM13963oOooOoOooO != oOOoooOOoo.f15674oOooOoOooO) {
            oOo0OOo0.onError(thM13963oOooOoOooO);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m13961oOOoooOOoo() {
        Throwable thM13963oOooOoOooO = m13963oOooOoOooO();
        if (thM13963oOooOoOooO == null || thM13963oOooOoOooO == oOOoooOOoo.f15674oOooOoOooO) {
            return;
        }
        oOooOoOooO.m2817O0oOoO0oOo(thM13963oOooOoOooO);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m13962oOoOoOoO(Throwable th) {
        if (m13964oOooooOooo(th)) {
            return true;
        }
        oOooOoOooO.m2817O0oOoO0oOo(th);
        return false;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Throwable m13963oOooOoOooO() {
        return oOOoooOOoo.m13947O000oO000o(this);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m13964oOooooOooo(Throwable th) {
        return oOOoooOOoo.m13951oOooOoOooO(this, th);
    }
}
