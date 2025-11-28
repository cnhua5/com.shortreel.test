package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.O0OOoO0OOo;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.schedulers.C5923O0oOoO0oOo;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p091OOoOOOoO.EnumC1125oOooooOooo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0OooūO0Oooېū */
/* loaded from: classes8.dex */
public final class C5898O0OooO0Ooo extends O0OOoO0OOo {

    /* renamed from: O000oŠO000o͗Š */
    public final AbstractC5888OOoOOOoO f15492O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final long f15493O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final long f15494O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final long f15495O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final long f15496O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final TimeUnit f15497O0OooO0Ooo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0OooūO0Oooېū$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends AtomicLong implements oOoOoOoO, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        long count;
        final InterfaceC1197oOooooOooo downstream;
        final long end;
        final AtomicReference<p070OOOOoOOOOo.oOoOoOoO> resource = new AtomicReference<>();

        public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, long j, long j2) {
            this.downstream = interfaceC1197oOooooOooo;
            this.count = j;
            this.end = j2;
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void cancel() {
            EnumC1125oOooooOooo.m1898oOooOoOooO(this.resource);
        }

        /* renamed from: oOooOęoOooOၑę */
        public void m13853oOooOoOooO(p070OOOOoOOOOo.oOoOoOoO oooooooo) {
            EnumC1125oOooooOooo.m1895O0Oo0O0Oo0(this.resource, oooooooo);
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void request(long j) {
            if (p114Oo0OOo0O.oOoOoOoO.m2540O00ooO00oo(j)) {
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13954oOooOoOooO(this, j);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            p070OOOOoOOOOo.oOoOoOoO oooooooo = this.resource.get();
            EnumC1125oOooooOooo enumC1125oOooooOooo = EnumC1125oOooooOooo.DISPOSED;
            if (oooooooo != enumC1125oOooooOooo) {
                long j = get();
                if (j == 0) {
                    this.downstream.onError(new MissingBackpressureException("Could not emit value " + this.count + " due to lack of requests"));
                    EnumC1125oOooooOooo.m1898oOooOoOooO(this.resource);
                    return;
                }
                long j2 = this.count;
                this.downstream.onNext(Long.valueOf(j2));
                if (j2 == this.end) {
                    if (this.resource.get() != enumC1125oOooooOooo) {
                        this.downstream.onComplete();
                    }
                    EnumC1125oOooooOooo.m1898oOooOoOooO(this.resource);
                } else {
                    this.count = j2 + 1;
                    if (j != Long.MAX_VALUE) {
                        decrementAndGet();
                    }
                }
            }
        }
    }

    public C5898O0OooO0Ooo(long j, long j2, long j3, long j4, TimeUnit timeUnit, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        this.f15495O0OOoO0OOo = j3;
        this.f15496O0Oo0O0Oo0 = j4;
        this.f15497O0OooO0Ooo = timeUnit;
        this.f15492O000oO000o = abstractC5888OOoOOOoO;
        this.f15493O00ooO00oo = j;
        this.f15494O0O0oO0O0o = j2;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        oOooOoOooO oooooooooo = new oOooOoOooO(interfaceC1197oOooooOooo, this.f15493O00ooO00oo, this.f15494O0O0oO0O0o);
        interfaceC1197oOooooOooo.onSubscribe(oooooooooo);
        AbstractC5888OOoOOOoO abstractC5888OOoOOOoO = this.f15492O000oO000o;
        if (!(abstractC5888OOoOOOoO instanceof C5923O0oOoO0oOo)) {
            oooooooooo.m13853oOooOoOooO(abstractC5888OOoOOOoO.schedulePeriodicallyDirect(oooooooooo, this.f15495O0OOoO0OOo, this.f15496O0Oo0O0Oo0, this.f15497O0OooO0Ooo));
            return;
        }
        AbstractC5888OOoOOOoO.oOoOoOoO ooooooooCreateWorker = abstractC5888OOoOOOoO.createWorker();
        oooooooooo.m13853oOooOoOooO(ooooooooCreateWorker);
        ooooooooCreateWorker.schedulePeriodically(oooooooooo, this.f15495O0OOoO0OOo, this.f15496O0Oo0O0Oo0, this.f15497O0OooO0Ooo);
    }
}
