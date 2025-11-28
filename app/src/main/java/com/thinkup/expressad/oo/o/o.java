package com.thinkup.expressad.oo.o;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class o {
    private static final String o = "o";
    private ConcurrentHashMap<String, n> m;

    /* renamed from: com.thinkup.expressad.oo.o.o$o, reason: collision with other inner class name */
    public static class C0582o {
        private static final o o = new o(0);

        private C0582o() {
        }
    }

    public /* synthetic */ o(byte b) {
        this();
    }

    private void m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var == null) {
            return;
        }
        try {
            String str = o0Var.noo() + "_" + o0Var.on00() + "_" + o0Var.mom();
            if (this.m.containsKey(str)) {
                this.m.remove(str);
            }
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.getMessage();
            }
        }
    }

    public static o o() {
        return C0582o.o;
    }

    private o() {
        this.m = new ConcurrentHashMap<>();
    }

    public final void o(n nVar, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var == null || nVar == null) {
            return;
        }
        try {
            String str = o0Var.noo() + "_" + o0Var.on00() + "_" + o0Var.mom();
            if (this.m.containsKey(str)) {
                this.m.remove(str);
            }
            this.m.put(str, nVar);
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.getMessage();
            }
        }
    }

    public final n o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var == null) {
            return null;
        }
        try {
            String str = o0Var.noo() + "_" + o0Var.on00() + "_" + o0Var.mom();
            if (this.m.containsKey(str)) {
                return this.m.get(str);
            }
            n nVar = new n(o0Var, o0Var.mom(), o0Var.noo());
            this.m.put(str, nVar);
            return nVar;
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.getMessage();
            }
            return null;
        }
    }
}
