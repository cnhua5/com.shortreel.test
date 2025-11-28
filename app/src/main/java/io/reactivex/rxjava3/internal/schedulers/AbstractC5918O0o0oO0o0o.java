package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import p079OOOoOOOo.O000oO000o;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC5918O0o0oO0o0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final boolean f15589oOooOoOooO = m13907oOooooOooo(true, "rx3.purge-enabled", true, true, new oOooOoOooO());

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0o0oůO0o0oͻů$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements O000oO000o {
        @Override // p079OOOoOOOo.O000oO000o
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public String apply(String str) {
            return System.getProperty(str);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ScheduledExecutorService m13906oOooOoOooO(ThreadFactory threadFactory) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactory);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(f15589oOooOoOooO);
        return scheduledThreadPoolExecutor;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m13907oOooooOooo(boolean z, String str, boolean z2, boolean z3, O000oO000o o000oO000o) {
        if (!z) {
            return z3;
        }
        try {
            String str2 = (String) o000oO000o.apply(str);
            return str2 == null ? z2 : "true".equals(str2);
        } catch (Throwable th) {
            p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
            return z2;
        }
    }
}
