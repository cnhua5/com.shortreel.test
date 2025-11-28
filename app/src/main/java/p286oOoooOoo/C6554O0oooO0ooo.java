package p286oOoooOoo;

import com.airbnb.lottie.O0ooO0oo;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p225o0oOOo0oOO.AbstractC6424oOooOoOooO;
import p225o0oOOo0oOO.InterfaceC6425oOooooOooo;
import p225o0oOOo0oOO.oOOoooOOoo;
import p225o0oOOo0oOO.oOoOoOoO;

/* renamed from: oOooɪoOooӒɪ.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C6554O0oooO0ooo implements oOOoooOOoo, oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Executor f18342oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f18343oOooOoOooO = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Queue f18344oOooooOooo = new ArrayDeque();

    public C6554O0oooO0ooo(Executor executor) {
        this.f18342oOoOoOoO = executor;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m18272O000oO000o(final AbstractC6424oOooOoOooO abstractC6424oOooOoOooO) {
        Oo0o0Oo0o0.m18288oOooooOooo(abstractC6424oOooOoOooO);
        synchronized (this) {
            try {
                Queue queue = this.f18344oOooooOooo;
                if (queue != null) {
                    queue.add(abstractC6424oOooOoOooO);
                    return;
                }
                for (final Map.Entry entry : m18273oOOoooOOoo(abstractC6424oOooOoOooO)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, abstractC6424oOooOoOooO) { // from class: oOooɪoOooӒɪ.O0ooŵO0ooॷŵ

                        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
                        public final /* synthetic */ Map.Entry f18345oOOoooOOoo;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((InterfaceC6425oOooooOooo) this.f18345oOOoooOOoo.getKey()).mo17291oOooOoOooO(null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final synchronized Set m18273oOOoooOOoo(AbstractC6424oOooOoOooO abstractC6424oOooOoOooO) {
        throw null;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m18274oOoOoOoO() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.f18344oOooooOooo;
                if (queue != null) {
                    this.f18344oOooooOooo = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                O0ooO0oo.m6003oOooOoOooO(it.next());
                m18272O000oO000o(null);
            }
        }
    }

    @Override // p225o0oOOo0oOO.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public synchronized void mo17290oOooOoOooO(Class cls, Executor executor, InterfaceC6425oOooooOooo interfaceC6425oOooooOooo) {
        try {
            Oo0o0Oo0o0.m18288oOooooOooo(cls);
            Oo0o0Oo0o0.m18288oOooooOooo(interfaceC6425oOooooOooo);
            Oo0o0Oo0o0.m18288oOooooOooo(executor);
            if (!this.f18343oOooOoOooO.containsKey(cls)) {
                this.f18343oOooOoOooO.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f18343oOooOoOooO.get(cls)).put(interfaceC6425oOooooOooo, executor);
        } catch (Throwable th) {
            throw th;
        }
    }
}
