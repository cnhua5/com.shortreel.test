package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.O0OOoO0OOo;
import io.reactivex.rxjava3.internal.subscribers.AbstractC5929oOooOoOooO;
import io.reactivex.rxjava3.internal.subscribers.AbstractC5930oOooooOooo;
import io.reactivex.rxjava3.operators.InterfaceC5934oOooOoOooO;
import java.util.Objects;
import p079OOOoOOOo.O000oO000o;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0o00ŬO0o00̹Ŭ */
/* loaded from: classes8.dex */
public final class O0o00O0o00 extends AbstractC5910oOooooOooo {

    /* renamed from: O00ooťO00ooӂť */
    public final O000oO000o f15498O00ooO00oo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends AbstractC5929oOooOoOooO {

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final O000oO000o f15499O0Oo0O0Oo0;

        public oOooOoOooO(InterfaceC5934oOooOoOooO interfaceC5934oOooOoOooO, O000oO000o o000oO000o) {
            super(interfaceC5934oOooOoOooO);
            this.f15499O0Oo0O0Oo0 = o000oO000o;
        }

        @Override // io.reactivex.rxjava3.operators.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public int mo1892oOooOoOooO(int i) {
            return m13925O00ooO00oo(i);
        }

        @Override // io.reactivex.rxjava3.operators.InterfaceC5934oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public boolean mo13854oOooooOooo(Object obj) {
            if (this.f15659O0O0oO0O0o) {
                return true;
            }
            if (this.f15660O0OOoO0OOo != 0) {
                this.f15661oOOoooOOoo.mo13854oOooooOooo(null);
                return true;
            }
            try {
                Object objApply = this.f15499O0Oo0O0Oo0.apply(obj);
                Objects.requireNonNull(objApply, "The mapper function returned a null value.");
                return this.f15661oOOoooOOoo.mo13854oOooooOooo(objApply);
            } catch (Throwable th) {
                m13924O000oO000o(th);
                return true;
            }
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onNext(Object obj) {
            if (this.f15659O0O0oO0O0o) {
                return;
            }
            if (this.f15660O0OOoO0OOo != 0) {
                this.f15661oOOoooOOoo.onNext(null);
                return;
            }
            try {
                Object objApply = this.f15499O0Oo0O0Oo0.apply(obj);
                Objects.requireNonNull(objApply, "The mapper function returned a null value.");
                this.f15661oOOoooOOoo.onNext(objApply);
            } catch (Throwable th) {
                m13924O000oO000o(th);
            }
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public Object poll() {
            Object objPoll = this.f15658O00ooO00oo.poll();
            if (objPoll == null) {
                return null;
            }
            Object objApply = this.f15499O0Oo0O0Oo0.apply(objPoll);
            Objects.requireNonNull(objApply, "The mapper function returned a null value.");
            return objApply;
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0o00ŬO0o00̹Ŭ$oOoooĚoOoooюĚ */
    public static final class C5899oOooooOooo extends AbstractC5930oOooooOooo {

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final O000oO000o f15500O0Oo0O0Oo0;

        public C5899oOooooOooo(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, O000oO000o o000oO000o) {
            super(interfaceC1197oOooooOooo);
            this.f15500O0Oo0O0Oo0 = o000oO000o;
        }

        @Override // io.reactivex.rxjava3.operators.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public int mo1892oOooOoOooO(int i) {
            return m13929O00ooO00oo(i);
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onNext(Object obj) {
            if (this.f15664O0O0oO0O0o) {
                return;
            }
            if (this.f15665O0OOoO0OOo != 0) {
                this.f15666oOOoooOOoo.onNext(null);
                return;
            }
            try {
                Object objApply = this.f15500O0Oo0O0Oo0.apply(obj);
                Objects.requireNonNull(objApply, "The mapper function returned a null value.");
                this.f15666oOOoooOOoo.onNext(objApply);
            } catch (Throwable th) {
                m13928O000oO000o(th);
            }
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public Object poll() {
            Object objPoll = this.f15663O00ooO00oo.poll();
            if (objPoll == null) {
                return null;
            }
            Object objApply = this.f15500O0Oo0O0Oo0.apply(objPoll);
            Objects.requireNonNull(objApply, "The mapper function returned a null value.");
            return objApply;
        }
    }

    public O0o00O0o00(O0OOoO0OOo o0OOoO0OOo, O000oO000o o000oO000o) {
        super(o0OOoO0OOo);
        this.f15498O00ooO00oo = o000oO000o;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        if (interfaceC1197oOooooOooo instanceof InterfaceC5934oOooOoOooO) {
            this.f15535O000oO000o.m13792OOo0OOo0(new oOooOoOooO((InterfaceC5934oOooOoOooO) interfaceC1197oOooooOooo, this.f15498O00ooO00oo));
        } else {
            this.f15535O000oO000o.m13792OOo0OOo0(new C5899oOooooOooo(interfaceC1197oOooooOooo, this.f15498O00ooO00oo));
        }
    }
}
