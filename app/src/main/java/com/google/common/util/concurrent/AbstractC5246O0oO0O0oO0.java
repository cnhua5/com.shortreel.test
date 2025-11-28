package com.google.common.util.concurrent;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.util.concurrent.Executor;

/* renamed from: com.google.common.util.concurrent.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5246O0oO0O0oO0 extends AbstractFutureC5245O0o0oO0o0o implements Oo00oOo00o {

    /* renamed from: com.google.common.util.concurrent.O0oO0űO0oO0ƙű$oOooOęoOooOၑę, reason: invalid class name */
    public static abstract class oOooOoOooO extends AbstractC5246O0oO0O0oO0 {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Oo00oOo00o f12606oOOoooOOoo;

        public oOooOoOooO(Oo00oOo00o oo00oOo00o) {
            this.f12606oOOoooOOoo = (Oo00oOo00o) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(oo00oOo00o);
        }

        @Override // com.google.common.util.concurrent.AbstractFutureC5245O0o0oO0o0o
        /* renamed from: oOoooĚoOoooюĚ, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final Oo00oOo00o mo11235oOooOoOooO() {
            return this.f12606oOOoooOOoo;
        }
    }

    @Override // com.google.common.util.concurrent.Oo00oOo00o
    public void addListener(Runnable runnable, Executor executor) {
        delegate().addListener(runnable, executor);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public abstract Oo00oOo00o delegate();
}
