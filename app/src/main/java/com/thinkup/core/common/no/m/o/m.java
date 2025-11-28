package com.thinkup.core.common.no.m.o;

/* loaded from: classes7.dex */
public abstract class m implements Runnable {
    protected final String n;

    public m(String str, Object... objArr) {
        this.n = n.o(str, objArr);
    }

    public abstract void n();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.n);
        try {
            n();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
