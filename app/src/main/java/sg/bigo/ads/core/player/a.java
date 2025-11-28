package sg.bigo.ads.core.player;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class a {
    c a;
    Map<String, b> b = new HashMap();
    Map<String, RunnableC0843a> c = new HashMap();

    /* renamed from: sg.bigo.ads.core.player.a$a, reason: collision with other inner class name */
    public class RunnableC0843a implements Runnable {
        WeakReference<sg.bigo.ads.common.h.a> a;

        public RunnableC0843a(sg.bigo.ads.common.h.a aVar) {
            this.a = new WeakReference<>(aVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    WeakReference<sg.bigo.ads.common.h.a> weakReference = RunnableC0843a.this.a;
                    if (weakReference == null || weakReference.get() == null) {
                        return;
                    }
                    RunnableC0843a runnableC0843a = RunnableC0843a.this;
                    a.this.c.remove(runnableC0843a.a.get().a);
                    RunnableC0843a runnableC0843a2 = RunnableC0843a.this;
                    a.this.a.c(runnableC0843a2.a.get());
                }
            });
        }
    }

    public class b implements Runnable {
        sg.bigo.ads.common.h.a a;

        public b(sg.bigo.ads.common.h.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.a.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    b bVar = b.this;
                    sg.bigo.ads.common.h.a aVar = bVar.a;
                    if (aVar != null) {
                        a.this.b.remove(aVar.a);
                        b bVar2 = b.this;
                        a.this.a.b(bVar2.a);
                        str = "call onDownloadFillTime";
                    } else {
                        str = "downloadInfo is null, not call onDownloadFillTime";
                    }
                    sg.bigo.ads.common.t.a.a(0, 3, "AdFillStrategyManager", str);
                }
            });
        }
    }

    public interface c {
        void b(sg.bigo.ads.common.h.a aVar);

        void c(sg.bigo.ads.common.h.a aVar);
    }

    public a(c cVar) {
        this.a = cVar;
    }

    public final void a(sg.bigo.ads.common.h.a aVar) {
        if (aVar.c()) {
            if (aVar.e() > 0) {
                c(aVar);
            }
            if (aVar.f() > 0) {
                if (this.c.containsKey(aVar.a)) {
                    sg.bigo.ads.common.n.d.a(this.c.remove(aVar.a));
                }
                RunnableC0843a runnableC0843a = new RunnableC0843a(aVar);
                this.c.put(aVar.a, runnableC0843a);
                sg.bigo.ads.common.n.d.a(3, runnableC0843a, aVar.f() * 1000);
            }
        }
    }

    public final void b(sg.bigo.ads.common.h.a aVar) {
        if (this.c.containsKey(aVar.a)) {
            sg.bigo.ads.common.n.d.a(this.c.get(aVar.a));
            this.c.remove(aVar.a);
        }
    }

    public final void c(sg.bigo.ads.common.h.a aVar) {
        if (this.b.containsKey(aVar.a)) {
            sg.bigo.ads.common.n.d.a(this.b.remove(aVar.a));
            sg.bigo.ads.common.t.a.a(0, 3, "AdFillStrategyManager", "fillTimeRunnableList.containsKey: " + aVar.a);
        }
        b bVar = new b(aVar);
        this.b.put(aVar.a, bVar);
        sg.bigo.ads.common.n.d.a(3, bVar, aVar.e() * 1000);
        sg.bigo.ads.common.t.a.a(0, 3, "AdFillStrategyManager", "startFillTimeRunnable at: " + aVar.e());
    }
}
