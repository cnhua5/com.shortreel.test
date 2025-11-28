package io.reactivex.rxjava3.internal.util;

import java.util.concurrent.atomic.AtomicInteger;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.util.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class O000oO000o {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m13932oOoOoOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, Object obj, AtomicInteger atomicInteger, C5933oOooooOooo c5933oOooooOooo) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            interfaceC1197oOooooOooo.onNext(obj);
            if (atomicInteger.decrementAndGet() == 0) {
                return true;
            }
            c5933oOooooOooo.m13959O000oO000o(interfaceC1197oOooooOooo);
        }
        return false;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m13933oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, AtomicInteger atomicInteger, C5933oOooooOooo c5933oOooooOooo) {
        if (atomicInteger.getAndIncrement() == 0) {
            c5933oOooooOooo.m13959O000oO000o(interfaceC1197oOooooOooo);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m13934oOooooOooo(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, Throwable th, AtomicInteger atomicInteger, C5933oOooooOooo c5933oOooooOooo) {
        if (c5933oOooooOooo.m13962oOoOoOoO(th) && atomicInteger.getAndIncrement() == 0) {
            c5933oOooooOooo.m13959O000oO000o(interfaceC1197oOooooOooo);
        }
    }
}
