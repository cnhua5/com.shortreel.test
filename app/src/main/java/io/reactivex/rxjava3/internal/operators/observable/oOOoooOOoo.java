package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0;
import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.OOo0OOo0;
import io.reactivex.rxjava3.internal.schedulers.C5923O0oOoO0oOo;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.oOoOoOoO;
import p091OOoOOOoO.EnumC1125oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.observable.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOOoooOOoo extends AbstractC5886O0oo0O0oo0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final TimeUnit f15546oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f15547oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AbstractC5888OOoOOOoO f15548oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f15549oOooooOooo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.observable.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AtomicReference implements oOoOoOoO, Runnable {
        private static final long serialVersionUID = 346773832286157679L;
        long count;
        final OOo0OOo0 downstream;

        public oOooOoOooO(OOo0OOo0 oOo0OOo0) {
            this.downstream = oOo0OOo0;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            EnumC1125oOooooOooo.m1898oOooOoOooO(this);
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return get() == EnumC1125oOooooOooo.DISPOSED;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m13880oOooOoOooO(oOoOoOoO oooooooo) {
            EnumC1125oOooooOooo.m1895O0Oo0O0Oo0(this, oooooooo);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != EnumC1125oOooooOooo.DISPOSED) {
                OOo0OOo0 oOo0OOo0 = this.downstream;
                long j = this.count;
                this.count = 1 + j;
                oOo0OOo0.onNext(Long.valueOf(j));
            }
        }
    }

    public oOOoooOOoo(long j, long j2, TimeUnit timeUnit, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        this.f15549oOooooOooo = j;
        this.f15547oOoOoOoO = j2;
        this.f15546oOOoooOOoo = timeUnit;
        this.f15548oOooOoOooO = abstractC5888OOoOOOoO;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo13815O0o0OO0o0O(OOo0OOo0 oOo0OOo0) {
        oOooOoOooO oooooooooo = new oOooOoOooO(oOo0OOo0);
        oOo0OOo0.onSubscribe(oooooooooo);
        AbstractC5888OOoOOOoO abstractC5888OOoOOOoO = this.f15548oOooOoOooO;
        if (!(abstractC5888OOoOOOoO instanceof C5923O0oOoO0oOo)) {
            oooooooooo.m13880oOooOoOooO(abstractC5888OOoOOOoO.schedulePeriodicallyDirect(oooooooooo, this.f15549oOooooOooo, this.f15547oOoOoOoO, this.f15546oOOoooOOoo));
            return;
        }
        AbstractC5888OOoOOOoO.oOoOoOoO ooooooooCreateWorker = abstractC5888OOoOOOoO.createWorker();
        oooooooooo.m13880oOooOoOooO(ooooooooCreateWorker);
        ooooooooCreateWorker.schedulePeriodically(oooooooooo, this.f15549oOooooOooo, this.f15547oOoOoOoO, this.f15546oOOoooOOoo);
    }
}
