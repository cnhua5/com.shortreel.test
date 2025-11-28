package com.thinkup.basead.exoplayer.o0;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public interface n {
    void o(Exception exc);

    void o0();

    void om();

    void oo();

    public static final class o {
        private final CopyOnWriteArrayList<C0475o> o = new CopyOnWriteArrayList<>();

        /* renamed from: com.thinkup.basead.exoplayer.o0.n$o$o, reason: collision with other inner class name */
        public static final class C0475o {
            public final n m;
            public final Handler o;

            public C0475o(Handler handler, n nVar) {
                this.o = handler;
                this.m = nVar;
            }
        }

        public final void m() {
            Iterator<C0475o> it = this.o.iterator();
            while (it.hasNext()) {
                C0475o next = it.next();
                final n nVar = next.m;
                next.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.o0.n.o.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        nVar.oo();
                    }
                });
            }
        }

        public final void n() {
            Iterator<C0475o> it = this.o.iterator();
            while (it.hasNext()) {
                C0475o next = it.next();
                final n nVar = next.m;
                next.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.o0.n.o.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        nVar.om();
                    }
                });
            }
        }

        public final void o(Handler handler, n nVar) {
            com.thinkup.basead.exoplayer.mn.o.o((handler == null || nVar == null) ? false : true);
            this.o.add(new C0475o(handler, nVar));
        }

        public final void o(n nVar) {
            Iterator<C0475o> it = this.o.iterator();
            while (it.hasNext()) {
                C0475o next = it.next();
                if (next.m == nVar) {
                    this.o.remove(next);
                }
            }
        }

        public final void o() {
            Iterator<C0475o> it = this.o.iterator();
            while (it.hasNext()) {
                C0475o next = it.next();
                final n nVar = next.m;
                next.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.o0.n.o.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        nVar.o0();
                    }
                });
            }
        }

        public final void o(final Exception exc) {
            Iterator<C0475o> it = this.o.iterator();
            while (it.hasNext()) {
                C0475o next = it.next();
                final n nVar = next.m;
                next.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.o0.n.o.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        nVar.o(exc);
                    }
                });
            }
        }
    }
}
