package com.google.common.util.concurrent;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.common.util.concurrent.OoO0oƋOoO0oǯƋ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5257OoO0oOoO0o {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m11263O000oO000o(Throwable th) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(th);
        if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
            throw ((Error) th);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m11264oOOoooOOoo(Throwable th) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(th);
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m11265oOoOoOoO() {
        Thread.currentThread().interrupt();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Object m11266oOooOoOooO(AbstractC5261oOooOoOooO abstractC5261oOooOoOooO) {
        return abstractC5261oOooOoOooO.m11304oOOoooOOoo();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Object m11267oOooooOooo(AbstractC5261oOooOoOooO abstractC5261oOooOoOooO, long j, TimeUnit timeUnit) {
        return abstractC5261oOooOoOooO.m11295O000oO000o(j, timeUnit);
    }
}
