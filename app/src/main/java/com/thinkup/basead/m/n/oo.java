package com.thinkup.basead.m.n;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
class oo {
    private static volatile oo m = null;
    public static final String o = "oo";
    private List<o> n = new CopyOnWriteArrayList();

    public interface o {
        void o(String str, int i);

        void o(String str, com.thinkup.basead.o0.om omVar);
    }

    private oo() {
    }

    public static oo o() {
        if (m == null) {
            synchronized (oo.class) {
                try {
                    if (m == null) {
                        m = new oo();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final synchronized void m(o oVar) {
        try {
            int size = this.n.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (oVar != this.n.get(i)) {
                    i++;
                }
            }
            if (i != -1) {
                this.n.remove(i);
            }
        } finally {
        }
    }

    public final synchronized void o(o oVar) {
        this.n.add(oVar);
    }

    public final void o(String str, int i) {
        List<o> list = this.n;
        if (list != null) {
            Iterator<o> it = list.iterator();
            while (it.hasNext()) {
                it.next().o(str, i);
            }
        }
    }

    public final void o(String str, com.thinkup.basead.o0.om omVar) {
        List<o> list = this.n;
        if (list != null) {
            Iterator<o> it = list.iterator();
            while (it.hasNext()) {
                it.next().o(str, omVar);
            }
        }
    }
}
