package io.reactivex.rxjava3.internal.subscribers;

import io.reactivex.rxjava3.core.O0o00O0o00;
import io.reactivex.rxjava3.internal.util.C5933oOooooOooo;
import io.reactivex.rxjava3.internal.util.O000oO000o;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.subscribers.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes8.dex */
public class oOOoooOOoo extends AtomicInteger implements O0o00O0o00, oOoOoOoO {
    private static final long serialVersionUID = -4945028590049415624L;
    volatile boolean done;
    final InterfaceC1197oOooooOooo downstream;
    final C5933oOooooOooo error = new C5933oOooooOooo();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<oOoOoOoO> upstream = new AtomicReference<>();
    final AtomicBoolean once = new AtomicBoolean();

    public oOOoooOOoo(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.downstream = interfaceC1197oOooooOooo;
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void cancel() {
        if (this.done) {
            return;
        }
        p114Oo0OOo0O.oOoOoOoO.m2544oOooOoOooO(this.upstream);
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onComplete() {
        this.done = true;
        O000oO000o.m13933oOooOoOooO(this.downstream, this, this.error);
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onError(Throwable th) {
        this.done = true;
        O000oO000o.m13934oOooooOooo(this.downstream, th, this, this.error);
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onNext(Object obj) {
        O000oO000o.m13932oOoOoOoO(this.downstream, obj, this, this.error);
    }

    @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onSubscribe(oOoOoOoO oooooooo) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            p114Oo0OOo0O.oOoOoOoO.m2543oOoOoOoO(this.upstream, this.requested, oooooooo);
        } else {
            oooooooo.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void request(long j) {
        if (j > 0) {
            p114Oo0OOo0O.oOoOoOoO.m2545oOooooOooo(this.upstream, this.requested, j);
            return;
        }
        cancel();
        onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j));
    }
}
