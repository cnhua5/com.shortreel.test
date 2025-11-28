package com.thinkup.core.common.no.m.o.m;

import com.thinkup.core.common.no.m.m0m;
import com.thinkup.core.common.no.m.o.m.mm;
import com.thinkup.core.common.no.m.omn;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class om {
    static final /* synthetic */ boolean n = true;
    private static final Executor o0 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.thinkup.core.common.no.m.o.n.o(omn.o + " ConnectionPool", true));
    boolean m;
    private final long om;
    private final int oo;
    private final Runnable on = new Runnable() { // from class: com.thinkup.core.common.no.m.o.m.oOooOęoOooOၑę
        @Override // java.lang.Runnable
        public final void run() throws IOException {
            this.f15083oOOoooOOoo.o0();
        }
    };
    private final Deque<oo> m0 = new ArrayDeque();
    final on o = new on();

    public om(int i, TimeUnit timeUnit) {
        this.oo = i;
        this.om = timeUnit.toNanos(5L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0() throws IOException {
        while (true) {
            long jO = o(System.nanoTime());
            if (jO == -1) {
                return;
            }
            if (jO > 0) {
                long j = jO / 1000000;
                long j2 = jO - (1000000 * j);
                synchronized (this) {
                    try {
                        wait(j, (int) j2);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    public final synchronized int m() {
        return this.m0.size();
    }

    public final void n() throws IOException {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator<oo> it = this.m0.iterator();
                while (it.hasNext()) {
                    oo next = it.next();
                    if (next.oo.isEmpty()) {
                        next.m = true;
                        arrayList.add(next);
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            com.thinkup.core.common.no.m.o.n.o(((oo) it2.next()).m());
        }
    }

    public final synchronized int o() {
        int i;
        Iterator<oo> it = this.m0.iterator();
        i = 0;
        while (it.hasNext()) {
            if (it.next().oo.isEmpty()) {
                i++;
            }
        }
        return i;
    }

    public final boolean m(oo ooVar) {
        if (!n && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (ooVar.m || this.oo == 0) {
            this.m0.remove(ooVar);
            return true;
        }
        notifyAll();
        return false;
    }

    public final boolean o(com.thinkup.core.common.no.m.o oVar, mm mmVar, List<m0m> list, boolean z) {
        if (!n && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (oo ooVar : this.m0) {
            if (!z || ooVar.on()) {
                if (ooVar.o(oVar, list)) {
                    mmVar.o(ooVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final void o(oo ooVar) {
        if (!n && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.m) {
            this.m = true;
            o0.execute(this.on);
        }
        this.m0.add(ooVar);
    }

    private long o(long j) throws IOException {
        int size;
        synchronized (this) {
            try {
                oo ooVar = null;
                long j2 = Long.MIN_VALUE;
                int i = 0;
                int i2 = 0;
                for (oo ooVar2 : this.m0) {
                    List<Reference<mm>> list = ooVar2.oo;
                    int i3 = 0;
                    while (true) {
                        if (i3 < list.size()) {
                            Reference<mm> reference = list.get(i3);
                            if (reference.get() == null) {
                                com.thinkup.core.common.no.m.o.on.n.oo().o("A connection to " + ooVar2.o().o().o() + " was leaked. Did you forget to close a response body?", ((mm.o) reference).o);
                                list.remove(i3);
                                ooVar2.m = true;
                                if (list.isEmpty()) {
                                    ooVar2.om = j - this.om;
                                    size = 0;
                                    break;
                                }
                            } else {
                                i3++;
                            }
                        } else {
                            size = list.size();
                            break;
                        }
                    }
                    if (size > 0) {
                        i2++;
                    } else {
                        i++;
                        long j3 = j - ooVar2.om;
                        if (j3 > j2) {
                            ooVar = ooVar2;
                            j2 = j3;
                        }
                    }
                }
                long j4 = this.om;
                if (j2 < j4 && i <= this.oo) {
                    if (i > 0) {
                        return j4 - j2;
                    }
                    if (i2 > 0) {
                        return j4;
                    }
                    this.m = false;
                    return -1L;
                }
                this.m0.remove(ooVar);
                com.thinkup.core.common.no.m.o.n.o(ooVar.m());
                return 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int o(oo ooVar, long j) {
        List<Reference<mm>> list = ooVar.oo;
        int i = 0;
        while (i < list.size()) {
            Reference<mm> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                com.thinkup.core.common.no.m.o.on.n.oo().o("A connection to " + ooVar.o().o().o() + " was leaked. Did you forget to close a response body?", ((mm.o) reference).o);
                list.remove(i);
                ooVar.m = true;
                if (list.isEmpty()) {
                    ooVar.om = j - this.om;
                    return 0;
                }
            }
        }
        return list.size();
    }

    private void o(m0m m0mVar, IOException iOException) {
        if (m0mVar.m().type() != Proxy.Type.DIRECT) {
            com.thinkup.core.common.no.m.o oVarO = m0mVar.o();
            oVarO.on().connectFailed(oVarO.o().o(), m0mVar.m().address(), iOException);
        }
        this.o.o(m0mVar);
    }
}
