package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractC5261oOooOoOooO;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.common.util.concurrent.O0o0OŮO0o0OࢎŮ */
/* loaded from: classes5.dex */
public abstract class AbstractC5244O0o0OO0o0O extends O0ooO0oo {

    /* renamed from: com.google.common.util.concurrent.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę */
    public static abstract class oOooOoOooO extends AbstractC5244O0o0OO0o0O implements AbstractC5261oOooOoOooO.O000oO000o {
        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, com.google.common.util.concurrent.Oo00oOo00o
        public final void addListener(Runnable runnable, Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            return super.cancel(z);
        }

        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, java.util.concurrent.Future
        public final Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, java.util.concurrent.Future
        public final Object get(long j, TimeUnit timeUnit) {
            return super.get(j, timeUnit);
        }
    }
}
