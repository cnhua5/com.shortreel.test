package com.google.common.util.concurrent;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.collect.AbstractC5184OOoOOOoO;
import com.google.common.util.concurrent.O0O0oO0O0o;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: com.google.common.util.concurrent.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5242O0OooO0Ooo extends O0O0oO0O0o {

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public AbstractC5243oOooooOooo f12603O0oooO0ooo;

    /* renamed from: com.google.common.util.concurrent.O0OooūO0Oooېū$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO extends AbstractC5243oOooooOooo {
        private final Callable<Object> callable;

        public oOooOoOooO(Callable callable, Executor executor) {
            super(executor);
            this.callable = (Callable) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(callable);
        }

        @Override // com.google.common.util.concurrent.OOo0OOo0
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public Object mo11227O000oO000o() {
            return this.callable.call();
        }

        @Override // com.google.common.util.concurrent.OOo0OOo0
        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public String mo11228O00ooO00oo() {
            return this.callable.toString();
        }

        @Override // com.google.common.util.concurrent.C5242O0OooO0Ooo.AbstractC5243oOooooOooo
        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public void mo11229O0Oo0O0Oo0(Object obj) {
            C5242O0OooO0Ooo.this.mo11260Ooo00Ooo00(obj);
        }
    }

    /* renamed from: com.google.common.util.concurrent.O0OooūO0Oooېū$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public abstract class AbstractC5243oOooooOooo extends OOo0OOo0 {
        private final Executor listenerExecutor;

        public AbstractC5243oOooooOooo(Executor executor) {
            this.listenerExecutor = (Executor) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(executor);
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final void m11230O0OOoO0OOo() {
            try {
                this.listenerExecutor.execute(this);
            } catch (RejectedExecutionException e) {
                C5242O0OooO0Ooo.this.mo11261Ooo0OOoo0O(e);
            }
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public abstract void mo11229O0Oo0O0Oo0(Object obj);

        @Override // com.google.common.util.concurrent.OOo0OOo0
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final boolean mo11231oOOoooOOoo() {
            return C5242O0OooO0Ooo.this.isDone();
        }

        @Override // com.google.common.util.concurrent.OOo0OOo0
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final void mo11232oOooOoOooO(Throwable th) {
            C5242O0OooO0Ooo.this.f12603O0oooO0ooo = null;
            if (th instanceof ExecutionException) {
                C5242O0OooO0Ooo.this.mo11261Ooo0OOoo0O(((ExecutionException) th).getCause());
            } else if (th instanceof CancellationException) {
                C5242O0OooO0Ooo.this.cancel(false);
            } else {
                C5242O0OooO0Ooo.this.mo11261Ooo0OOoo0O(th);
            }
        }

        @Override // com.google.common.util.concurrent.OOo0OOo0
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final void mo11233oOooooOooo(Object obj) {
            C5242O0OooO0Ooo.this.f12603O0oooO0ooo = null;
            mo11229O0Oo0O0Oo0(obj);
        }
    }

    public C5242O0OooO0Ooo(AbstractC5184OOoOOOoO abstractC5184OOoOOOoO, boolean z, Executor executor, Callable callable) {
        super(abstractC5184OOoOOOoO, z, false);
        this.f12603O0oooO0ooo = new oOooOoOooO(callable, executor);
        m11215o00o0o00o0();
    }

    @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO
    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public void mo11226OoOoOoOo() {
        AbstractC5243oOooooOooo abstractC5243oOooooOooo = this.f12603O0oooO0ooo;
        if (abstractC5243oOooooOooo != null) {
            abstractC5243oOooooOooo.m11246oOoOoOoO();
        }
    }

    @Override // com.google.common.util.concurrent.O0O0oO0O0o
    /* renamed from: o000oƣo000o০ƣ */
    public void mo11210o000oo000o(int i, Object obj) {
    }

    @Override // com.google.common.util.concurrent.O0O0oO0O0o
    /* renamed from: o00OOƧo00OOਹƧ */
    public void mo11212o00OOo00OO() {
        AbstractC5243oOooooOooo abstractC5243oOooooOooo = this.f12603O0oooO0ooo;
        if (abstractC5243oOooooOooo != null) {
            abstractC5243oOooooOooo.m11230O0OOoO0OOo();
        }
    }

    @Override // com.google.common.util.concurrent.O0O0oO0O0o
    /* renamed from: o0O0oƲo0O0oၜƲ */
    public void mo11217o0O0oo0O0o(O0O0oO0O0o.oOooOoOooO oooooooooo) {
        super.mo11217o0O0oo0O0o(oooooooooo);
        if (oooooooooo == O0O0oO0O0o.oOooOoOooO.OUTPUT_FUTURE_DONE) {
            this.f12603O0oooO0ooo = null;
        }
    }
}
