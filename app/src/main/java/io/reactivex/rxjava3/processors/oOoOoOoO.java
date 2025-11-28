package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.internal.util.oOOoooOOoo;
import io.reactivex.rxjava3.operators.O0OOoO0OOo;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p114Oo0OOo0O.EnumC1187oOooooOooo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;

/* renamed from: io.reactivex.rxjava3.processors.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOoOoOoO extends io.reactivex.rxjava3.processors.oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final O0OOoO0OOo f15690O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final AtomicReference f15691O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean f15692O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public volatile boolean f15693O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Throwable f15694O0Oo0O0Oo0;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public volatile boolean f15696O0o00O0o00;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean f15700O0oOOO0oOO;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final AtomicReference f15695O0OooO0Ooo = new AtomicReference();

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final AtomicBoolean f15697O0o0OO0o0O = new AtomicBoolean();

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final p114Oo0OOo0O.oOooOoOooO f15698O0o0oO0o0o = new oOooOoOooO();

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final AtomicLong f15699O0oO0O0oO0 = new AtomicLong();

    /* renamed from: io.reactivex.rxjava3.processors.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO extends p114Oo0OOo0O.oOooOoOooO {
        private static final long serialVersionUID = -4896760517184205454L;

        public oOooOoOooO() {
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void cancel() {
            if (oOoOoOoO.this.f15696O0o00O0o00) {
                return;
            }
            oOoOoOoO.this.f15696O0o00O0o00 = true;
            oOoOoOoO.this.m13990OoO0oOoO0o();
            oOoOoOoO.this.f15695O0OooO0Ooo.lazySet(null);
            if (oOoOoOoO.this.f15698O0o0oO0o0o.getAndIncrement() == 0) {
                oOoOoOoO.this.f15695O0OooO0Ooo.lazySet(null);
                oOoOoOoO oooooooo = oOoOoOoO.this;
                if (oooooooo.f15700O0oOOO0oOO) {
                    return;
                }
                oooooooo.f15690O000oO000o.clear();
            }
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public void clear() {
            oOoOoOoO.this.f15690O000oO000o.clear();
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public boolean isEmpty() {
            return oOoOoOoO.this.f15690O000oO000o.isEmpty();
        }

        @Override // io.reactivex.rxjava3.operators.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public int mo1892oOooOoOooO(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            oOoOoOoO.this.f15700O0oOOO0oOO = true;
            return 2;
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public Object poll() {
            return oOoOoOoO.this.f15690O000oO000o.poll();
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void request(long j) {
            if (p114Oo0OOo0O.oOoOoOoO.m2540O00ooO00oo(j)) {
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13954oOooOoOooO(oOoOoOoO.this.f15699O0oO0O0oO0, j);
                oOoOoOoO.this.m13989OoO0OOoO0O();
            }
        }
    }

    public oOoOoOoO(int i, Runnable runnable, boolean z) {
        this.f15690O000oO000o = new O0OOoO0OOo(i);
        this.f15691O00ooO00oo = new AtomicReference(runnable);
        this.f15692O0O0oO0O0o = z;
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public static oOoOoOoO m13987OoO0OoO0() {
        return new oOoOoOoO(io.reactivex.rxjava3.core.O0OOoO0OOo.m13779oOooOoOooO(), null, true);
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        if (this.f15697O0o0OO0o0O.get() || !this.f15697O0o0OO0o0O.compareAndSet(false, true)) {
            EnumC1187oOooooOooo.m2546oOoOoOoO(new IllegalStateException("This processor allows only a single Subscriber"), interfaceC1197oOooooOooo);
            return;
        }
        interfaceC1197oOooooOooo.onSubscribe(this.f15698O0o0oO0o0o);
        this.f15695O0OooO0Ooo.set(interfaceC1197oOooooOooo);
        if (this.f15696O0o00O0o00) {
            this.f15695O0OooO0Ooo.lazySet(null);
        } else {
            m13989OoO0OOoO0O();
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public boolean m13988Oo0oOOo0oO(boolean z, boolean z2, boolean z3, InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, O0OOoO0OOo o0OOoO0OOo) {
        if (this.f15696O0o00O0o00) {
            o0OOoO0OOo.clear();
            this.f15695O0OooO0Ooo.lazySet(null);
            return true;
        }
        if (!z2) {
            return false;
        }
        if (z && this.f15694O0Oo0O0Oo0 != null) {
            o0OOoO0OOo.clear();
            this.f15695O0OooO0Ooo.lazySet(null);
            interfaceC1197oOooooOooo.onError(this.f15694O0Oo0O0Oo0);
            return true;
        }
        if (!z3) {
            return false;
        }
        Throwable th = this.f15694O0Oo0O0Oo0;
        this.f15695O0OooO0Ooo.lazySet(null);
        if (th != null) {
            interfaceC1197oOooooOooo.onError(th);
        } else {
            interfaceC1197oOooooOooo.onComplete();
        }
        return true;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public void m13989OoO0OOoO0O() {
        if (this.f15698O0o0oO0o0o.getAndIncrement() != 0) {
            return;
        }
        InterfaceC1197oOooooOooo interfaceC1197oOooooOooo = (InterfaceC1197oOooooOooo) this.f15695O0OooO0Ooo.get();
        int iAddAndGet = 1;
        while (interfaceC1197oOooooOooo == null) {
            iAddAndGet = this.f15698O0o0oO0o0o.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                interfaceC1197oOooooOooo = (InterfaceC1197oOooooOooo) this.f15695O0OooO0Ooo.get();
            }
        }
        if (this.f15700O0oOOO0oOO) {
            m13991OoOO0OoOO0(interfaceC1197oOooooOooo);
        } else {
            m13992OoOoOoOo(interfaceC1197oOooooOooo);
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public void m13990OoO0oOoO0o() {
        Runnable runnable = (Runnable) this.f15691O00ooO00oo.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public void m13991OoOO0OoOO0(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        O0OOoO0OOo o0OOoO0OOo = this.f15690O000oO000o;
        boolean z = this.f15692O0O0oO0O0o;
        int iAddAndGet = 1;
        while (!this.f15696O0o00O0o00) {
            boolean z2 = this.f15693O0OOoO0OOo;
            if (!z && z2 && this.f15694O0Oo0O0Oo0 != null) {
                o0OOoO0OOo.clear();
                this.f15695O0OooO0Ooo.lazySet(null);
                interfaceC1197oOooooOooo.onError(this.f15694O0Oo0O0Oo0);
                return;
            }
            interfaceC1197oOooooOooo.onNext(null);
            if (z2) {
                this.f15695O0OooO0Ooo.lazySet(null);
                Throwable th = this.f15694O0Oo0O0Oo0;
                if (th != null) {
                    interfaceC1197oOooooOooo.onError(th);
                    return;
                } else {
                    interfaceC1197oOooooOooo.onComplete();
                    return;
                }
            }
            iAddAndGet = this.f15698O0o0oO0o0o.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        this.f15695O0OooO0Ooo.lazySet(null);
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public void m13992OoOoOoOo(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        O0OOoO0OOo o0OOoO0OOo = this.f15690O000oO000o;
        boolean z = !this.f15692O0O0oO0O0o;
        int iAddAndGet = 1;
        do {
            long j = this.f15699O0oO0O0oO0.get();
            long j2 = 0;
            while (j != j2) {
                boolean z2 = this.f15693O0OOoO0OOo;
                Object objPoll = o0OOoO0OOo.poll();
                boolean z3 = objPoll == null;
                if (m13988Oo0oOOo0oO(z, z2, z3, interfaceC1197oOooooOooo, o0OOoO0OOo)) {
                    return;
                }
                if (z3) {
                    break;
                }
                interfaceC1197oOooooOooo.onNext(objPoll);
                j2++;
            }
            if (j == j2 && m13988Oo0oOOo0oO(z, this.f15693O0OOoO0OOo, o0OOoO0OOo.isEmpty(), interfaceC1197oOooooOooo, o0OOoO0OOo)) {
                return;
            }
            if (j2 != 0 && j != Long.MAX_VALUE) {
                this.f15699O0oO0O0oO0.addAndGet(-j2);
            }
            iAddAndGet = this.f15698O0o0oO0o0o.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onComplete() {
        if (this.f15693O0OOoO0OOo || this.f15696O0o00O0o00) {
            return;
        }
        this.f15693O0OOoO0OOo = true;
        m13990OoO0oOoO0o();
        m13989OoO0OOoO0O();
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onError(Throwable th) {
        oOOoooOOoo.m13950oOoOoOoO(th, "onError called with a null Throwable.");
        if (this.f15693O0OOoO0OOo || this.f15696O0o00O0o00) {
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            return;
        }
        this.f15694O0Oo0O0Oo0 = th;
        this.f15693O0OOoO0OOo = true;
        m13990OoO0oOoO0o();
        m13989OoO0OOoO0O();
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onNext(Object obj) {
        oOOoooOOoo.m13950oOoOoOoO(obj, "onNext called with a null value.");
        if (this.f15693O0OOoO0OOo || this.f15696O0o00O0o00) {
            return;
        }
        this.f15690O000oO000o.offer(obj);
        m13989OoO0OOoO0O();
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onSubscribe(p119Oo0oOOo0oO.oOoOoOoO oooooooo) {
        if (this.f15693O0OOoO0OOo || this.f15696O0o00O0o00) {
            oooooooo.cancel();
        } else {
            oooooooo.request(Long.MAX_VALUE);
        }
    }
}
