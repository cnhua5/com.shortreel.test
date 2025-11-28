package com.thinkup.expressad.foundation.on.om;

/* loaded from: classes7.dex */
public final class n0<T> {
    public com.thinkup.expressad.foundation.on.om.o.o m;
    public com.thinkup.expressad.foundation.on.om.om.n n;
    public T o;

    private n0(T t, com.thinkup.expressad.foundation.on.om.om.n nVar) {
        this.m = null;
        this.o = t;
        this.n = nVar;
    }

    private boolean o() {
        return this.m == null;
    }

    public static <T> n0<T> o(T t, com.thinkup.expressad.foundation.on.om.om.n nVar) {
        return new n0<>(t, nVar);
    }

    public static <T> n0<T> o(com.thinkup.expressad.foundation.on.om.o.o oVar) {
        return new n0<>(oVar);
    }

    private n0(com.thinkup.expressad.foundation.on.om.o.o oVar) {
        this.o = null;
        this.n = null;
        this.m = oVar;
    }
}
