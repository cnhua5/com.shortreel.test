package com.google.common.util.concurrent;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.util.concurrent.AbstractC5261oOooOoOooO;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* renamed from: com.google.common.util.concurrent.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes5.dex */
public class OOOoOOOo implements Oo00oOo00o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Oo00oOo00o f12613O000oO000o = new OOOoOOOo(null);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final C5253OOoOOOoO f12614O00ooO00oo = new C5253OOoOOOoO(OOOoOOOo.class);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Object f12615oOOoooOOoo;

    /* renamed from: com.google.common.util.concurrent.OOOoźOOOoօź$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AbstractC5261oOooOoOooO.O00ooO00oo {
        public oOooOoOooO(Throwable th) {
            mo11261Ooo0OOoo0O(th);
        }
    }

    public OOOoOOOo(Object obj) {
        this.f12615oOOoooOOoo = obj;
    }

    @Override // com.google.common.util.concurrent.Oo00oOo00o
    public void addListener(Runnable runnable, Executor executor) {
        AbstractC5159O0oOOO0oOO.m10692O0o00O0o00(runnable, "Runnable was null.");
        AbstractC5159O0oOOO0oOO.m10692O0o00O0o00(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f12614O00ooO00oo.m11249oOooOoOooO().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f12615oOOoooOOoo;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f12615oOOoooOOoo + "]]";
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(timeUnit);
        return get();
    }
}
