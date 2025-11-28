package com.thinkup.basead.on;

import com.thinkup.core.common.o.m;
import com.thinkup.core.common.oo0.o;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class m {
    public static final String o = "m";
    private Map<String, AbstractC0500m> m;

    /* renamed from: com.thinkup.basead.on.m$m, reason: collision with other inner class name */
    public static abstract class AbstractC0500m implements Serializable {
        private int m;
        private volatile boolean n = false;
        private Map<String, Object> o;

        public AbstractC0500m() {
        }

        public abstract void m();

        public abstract void m(mm mmVar);

        public abstract void n();

        public abstract void o();

        public abstract void o(com.thinkup.basead.o0.om omVar);

        public abstract void o(mm mmVar);

        public abstract void o(boolean z);

        public void o0() {
            if (this.n) {
                return;
            }
            this.n = true;
            Map<String, Object> map = this.o;
            if (map != null) {
                map.put(m.C0541m.o, Integer.valueOf(this.m));
            }
        }

        public final int oo() {
            return this.m;
        }

        public final void o(int i) {
            this.m = i;
        }

        public AbstractC0500m(Map<String, Object> map, final String str) {
            this.o = map;
            com.thinkup.core.common.oo0.o.o().o(str, new o.InterfaceC0548o() { // from class: com.thinkup.basead.on.m.m.1
                @Override // com.thinkup.core.common.oo0.o.InterfaceC0548o
                public final void o(String str2) {
                    if (!str.equals(str2) || AbstractC0500m.this.n) {
                        return;
                    }
                    AbstractC0500m.this.o(3);
                    AbstractC0500m.this.o0();
                }
            });
        }
    }

    public static class o {
        private static final m o = new m(0);

        private o() {
        }
    }

    public /* synthetic */ m(byte b) {
        this();
    }

    public static m o() {
        return o.o;
    }

    public final void m(String str) {
        this.m.remove(str);
    }

    private m() {
        this.m = new HashMap(2);
    }

    public final void o(String str, AbstractC0500m abstractC0500m) {
        this.m.put(str, abstractC0500m);
    }

    public final AbstractC0500m o(String str) {
        return this.m.get(str);
    }
}
