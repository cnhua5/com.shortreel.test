package com.thinkup.core.common.no.m.o.oo;

import com.thinkup.core.common.no.m.o.oo.m0;
import com.thinkup.core.common.no.m.omn;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class om implements Closeable {
    static final int m = 1;
    static final int n = 2;
    static final int o = 16777216;
    static final int o0 = 3;
    static final long oo = 1000000000;
    private static final ExecutorService oom = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.thinkup.core.common.no.m.o.n.o(omn.o + " Http2Connection", true));
    static final /* synthetic */ boolean ooo = true;
    int mm;
    int mn;
    final String mo;
    final n0 n0;
    long nm;
    final no o00;
    final mm o0m;
    final oo o0n;
    final Socket o0o;
    final boolean om;
    private final ScheduledExecutorService om0;
    private final ExecutorService omo;
    final n on;
    final Set<Integer> oo0;
    private boolean oon;
    final Map<Integer, mo> m0 = new LinkedHashMap();
    private long omm = 0;
    private long omn = 0;
    private long on0 = 0;
    private long ono = 0;
    private long onm = 0;
    private long onn = 0;
    private long m00 = 0;
    long no = 0;
    no nn = new no();

    public final class m extends com.thinkup.core.common.no.m.o.m {
        public m() {
            super(omn.o + " %s ping", om.this.mo);
        }

        @Override // com.thinkup.core.common.no.m.o.m
        public final void n() throws IOException {
            boolean z;
            synchronized (om.this) {
                if (om.this.omn < om.this.omm) {
                    z = true;
                } else {
                    om.n(om.this);
                    z = false;
                }
            }
            if (z) {
                om.this.o((IOException) null);
            } else {
                om.this.o(false, 1, 0);
            }
        }
    }

    public static abstract class n {
        public static final n m0 = new n() { // from class: com.thinkup.core.common.no.m.o.oo.om.n.1
            @Override // com.thinkup.core.common.no.m.o.oo.om.n
            public final void o(mo moVar) {
                moVar.o(com.thinkup.core.common.no.m.o.oo.m.REFUSED_STREAM, (IOException) null);
            }
        };

        public abstract void o(mo moVar);

        public void o(om omVar) {
        }
    }

    public final class o0 extends com.thinkup.core.common.no.m.o.m {
        final int m;
        final boolean o;
        final int o0;

        public o0(int i, int i2) {
            super(omn.o + " %s ping %08x%08x", om.this.mo, Integer.valueOf(i), Integer.valueOf(i2));
            this.o = true;
            this.m = i;
            this.o0 = i2;
        }

        @Override // com.thinkup.core.common.no.m.o.m
        public final void n() throws IOException {
            om.this.o(this.o, this.m, this.o0);
        }
    }

    public class oo extends com.thinkup.core.common.no.m.o.m implements m0.m {
        final m0 o;

        /* renamed from: com.thinkup.core.common.no.m.o.oo.om$oo$3, reason: invalid class name */
        public class AnonymousClass3 extends com.thinkup.core.common.no.m.o.m {
            public AnonymousClass3(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // com.thinkup.core.common.no.m.o.m
            public final void n() {
                om omVar = om.this;
                omVar.on.o(omVar);
            }
        }

        public oo(m0 m0Var) {
            super(omn.o + " %s", om.this.mo);
            this.o = m0Var;
        }

        @Override // com.thinkup.core.common.no.m.o.oo.m0.m
        public final void m() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.thinkup.core.common.no.m.o.oo.m] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.thinkup.core.common.no.m.o.oo.m0, java.io.Closeable] */
        @Override // com.thinkup.core.common.no.m.o.m
        public final void n() throws Throwable {
            com.thinkup.core.common.no.m.o.oo.m mVar;
            com.thinkup.core.common.no.m.o.oo.m mVar2;
            com.thinkup.core.common.no.m.o.oo.m mVar3 = com.thinkup.core.common.no.m.o.oo.m.INTERNAL_ERROR;
            IOException e = null;
            try {
                try {
                    this.o.o(this);
                    while (this.o.o(false, (m0.m) this)) {
                    }
                    mVar2 = com.thinkup.core.common.no.m.o.oo.m.NO_ERROR;
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th) {
                    th = th;
                    mVar = mVar3;
                    om.this.o(mVar, mVar3, e);
                    com.thinkup.core.common.no.m.o.n.o(this.o);
                    throw th;
                }
                try {
                    om.this.o(mVar2, com.thinkup.core.common.no.m.o.oo.m.CANCEL, (IOException) null);
                    mVar = mVar2;
                } catch (IOException e3) {
                    e = e3;
                    com.thinkup.core.common.no.m.o.oo.m mVar4 = com.thinkup.core.common.no.m.o.oo.m.PROTOCOL_ERROR;
                    om omVar = om.this;
                    omVar.o(mVar4, mVar4, e);
                    mVar = omVar;
                    mVar3 = this.o;
                    com.thinkup.core.common.no.m.o.n.o((Closeable) mVar3);
                }
                mVar3 = this.o;
                com.thinkup.core.common.no.m.o.n.o((Closeable) mVar3);
            } catch (Throwable th2) {
                th = th2;
                om.this.o(mVar, mVar3, e);
                com.thinkup.core.common.no.m.o.n.o(this.o);
                throw th;
            }
        }

        @Override // com.thinkup.core.common.no.m.o.oo.m0.m
        public final void o() {
        }

        @Override // com.thinkup.core.common.no.m.o.oo.m0.m
        public final void o0() {
        }

        @Override // com.thinkup.core.common.no.m.o.oo.m0.m
        public final void o(boolean z, int i, com.thinkup.core.common.no.n.oo ooVar, int i2) throws IOException {
            if (om.n(i)) {
                om.this.o(i, ooVar, i2, z);
                return;
            }
            mo moVarO = om.this.o(i);
            if (moVarO == null) {
                om.this.o(i, com.thinkup.core.common.no.m.o.oo.m.PROTOCOL_ERROR);
                long j = i2;
                om.this.o(j);
                ooVar.mo(j);
                return;
            }
            moVarO.o(ooVar, i2);
            if (z) {
                moVarO.o(com.thinkup.core.common.no.m.o.n.n, true);
            }
        }

        @Override // com.thinkup.core.common.no.m.o.oo.m0.m
        public final void o(boolean z, int i, List<com.thinkup.core.common.no.m.o.oo.n> list) {
            if (om.n(i)) {
                om.this.o(i, list, z);
                return;
            }
            synchronized (om.this) {
                try {
                    mo moVarO = om.this.o(i);
                    if (moVarO == null) {
                        if (om.this.oon) {
                            return;
                        }
                        om omVar = om.this;
                        if (i <= omVar.mm) {
                            return;
                        }
                        if (i % 2 == omVar.mn % 2) {
                            return;
                        }
                        final mo moVar = new mo(i, om.this, false, z, com.thinkup.core.common.no.m.o.n.m(list));
                        om omVar2 = om.this;
                        omVar2.mm = i;
                        omVar2.m0.put(Integer.valueOf(i), moVar);
                        om.oom.execute(new com.thinkup.core.common.no.m.o.m(omn.o + " %s stream %d", new Object[]{om.this.mo, Integer.valueOf(i)}) { // from class: com.thinkup.core.common.no.m.o.oo.om.oo.1
                            @Override // com.thinkup.core.common.no.m.o.m
                            public final void n() {
                                try {
                                    om.this.on.o(moVar);
                                } catch (IOException e) {
                                    com.thinkup.core.common.no.m.o.on.n.oo().o(4, "Http2Connection.Listener failure for " + om.this.mo, e);
                                    try {
                                        moVar.o(com.thinkup.core.common.no.m.o.oo.m.PROTOCOL_ERROR, e);
                                    } catch (IOException unused) {
                                    }
                                }
                            }
                        });
                        return;
                    }
                    moVarO.o(com.thinkup.core.common.no.m.o.n.m(list), z);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.thinkup.core.common.no.m.o.oo.m0.m
        public final void o(int i, com.thinkup.core.common.no.m.o.oo.m mVar) {
            if (om.n(i)) {
                om.this.n(i, mVar);
                return;
            }
            mo moVarM = om.this.m(i);
            if (moVarM != null) {
                moVarM.m(mVar);
            }
        }

        @Override // com.thinkup.core.common.no.m.o.oo.m0.m
        public final void o(final no noVar) {
            try {
                om.this.om0.execute(new com.thinkup.core.common.no.m.o.m(omn.o + " %s ACK Settings", new Object[]{om.this.mo}) { // from class: com.thinkup.core.common.no.m.o.oo.om.oo.2
                    final /* synthetic */ boolean o = false;

                    @Override // com.thinkup.core.common.no.m.o.m
                    public final void n() {
                        mo[] moVarArr;
                        long j;
                        oo ooVar = oo.this;
                        boolean z = this.o;
                        no noVar2 = noVar;
                        synchronized (om.this.o0m) {
                            synchronized (om.this) {
                                try {
                                    int iOo = om.this.o00.oo();
                                    if (z) {
                                        om.this.o00.o();
                                    }
                                    om.this.o00.o(noVar2);
                                    int iOo2 = om.this.o00.oo();
                                    moVarArr = null;
                                    if (iOo2 == -1 || iOo2 == iOo) {
                                        j = 0;
                                    } else {
                                        j = iOo2 - iOo;
                                        if (!om.this.m0.isEmpty()) {
                                            moVarArr = (mo[]) om.this.m0.values().toArray(new mo[om.this.m0.size()]);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            try {
                                om omVar = om.this;
                                omVar.o0m.o(omVar.o00);
                            } catch (IOException e) {
                                om.this.o(e);
                            }
                        }
                        if (moVarArr != null) {
                            for (mo moVar : moVarArr) {
                                synchronized (moVar) {
                                    moVar.o(j);
                                }
                            }
                        }
                        om.oom.execute(ooVar.new AnonymousClass3(omn.o + " %s settings", om.this.mo));
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }

        private void o(boolean z, no noVar) {
            mo[] moVarArr;
            long j;
            synchronized (om.this.o0m) {
                synchronized (om.this) {
                    try {
                        int iOo = om.this.o00.oo();
                        if (z) {
                            om.this.o00.o();
                        }
                        om.this.o00.o(noVar);
                        int iOo2 = om.this.o00.oo();
                        moVarArr = null;
                        if (iOo2 == -1 || iOo2 == iOo) {
                            j = 0;
                        } else {
                            j = iOo2 - iOo;
                            if (!om.this.m0.isEmpty()) {
                                moVarArr = (mo[]) om.this.m0.values().toArray(new mo[om.this.m0.size()]);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    om omVar = om.this;
                    omVar.o0m.o(omVar.o00);
                } catch (IOException e) {
                    om.this.o(e);
                }
            }
            if (moVarArr != null) {
                for (mo moVar : moVarArr) {
                    synchronized (moVar) {
                        moVar.o(j);
                    }
                }
            }
            om.oom.execute(new AnonymousClass3(omn.o + " %s settings", om.this.mo));
        }

        @Override // com.thinkup.core.common.no.m.o.oo.m0.m
        public final void o(boolean z, int i, int i2) {
            if (!z) {
                try {
                    om.this.om0.execute(om.this.new o0(i, i2));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            }
            synchronized (om.this) {
                try {
                    if (i == 1) {
                        om.om(om.this);
                    } else if (i == 2) {
                        om.on(om.this);
                    } else if (i == 3) {
                        om.m0(om.this);
                        om.this.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.thinkup.core.common.no.m.o.oo.m0.m
        public final void o(int i, com.thinkup.core.common.no.n.om omVar) {
            mo[] moVarArr;
            omVar.mm();
            synchronized (om.this) {
                moVarArr = (mo[]) om.this.m0.values().toArray(new mo[om.this.m0.size()]);
                om.mo(om.this);
            }
            for (mo moVar : moVarArr) {
                if (moVar.n > i && moVar.m()) {
                    moVar.m(com.thinkup.core.common.no.m.o.oo.m.REFUSED_STREAM);
                    om.this.m(moVar.n);
                }
            }
        }

        @Override // com.thinkup.core.common.no.m.o.oo.m0.m
        public final void o(int i, long j) {
            if (i == 0) {
                synchronized (om.this) {
                    om omVar = om.this;
                    omVar.nm += j;
                    omVar.notifyAll();
                }
                return;
            }
            mo moVarO = om.this.o(i);
            if (moVarO != null) {
                synchronized (moVarO) {
                    moVarO.o(j);
                }
            }
        }

        @Override // com.thinkup.core.common.no.m.o.oo.m0.m
        public final void o(int i, List<com.thinkup.core.common.no.m.o.oo.n> list) throws Throwable {
            om.this.o(i, list);
        }
    }

    public om(o oVar) {
        no noVar = new no();
        this.o00 = noVar;
        this.oo0 = new LinkedHashSet();
        this.n0 = oVar.om;
        boolean z = oVar.on;
        this.om = z;
        this.on = oVar.oo;
        int i = z ? 1 : 2;
        this.mn = i;
        if (z) {
            this.mn = i + 2;
        }
        if (z) {
            this.nn.o(7, 16777216);
        }
        String str = oVar.m;
        this.mo = str;
        String str2 = omn.o;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, com.thinkup.core.common.no.m.o.n.o(com.thinkup.core.common.no.m.o.n.o("%s %s Writer", str2, str), false));
        this.om0 = scheduledThreadPoolExecutor;
        if (oVar.m0 != 0) {
            m mVar = new m();
            int i2 = oVar.m0;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(mVar, i2, i2, TimeUnit.MILLISECONDS);
        }
        this.omo = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), com.thinkup.core.common.no.m.o.n.o(com.thinkup.core.common.no.m.o.n.o("%s %s Push Observer", str2, str), true));
        noVar.o(7, 65535);
        noVar.o(5, 16384);
        this.nm = noVar.oo();
        this.o0o = oVar.o;
        this.o0m = new mm(oVar.o0, z);
        this.o0n = new oo(new m0(oVar.n, z));
    }

    public static /* synthetic */ long m0(om omVar) {
        long j = omVar.onn;
        omVar.onn = 1 + j;
        return j;
    }

    private void mm() {
        this.o0m.o();
        this.o0m.m(this.nn);
        if (this.nn.oo() != 65535) {
            this.o0m.o(0, r0 - 65535);
        }
        new Thread(this.o0n).start();
    }

    public static /* synthetic */ boolean mo(om omVar) {
        omVar.oon = true;
        return true;
    }

    public static boolean n(int i) {
        return i != 0 && (i & 1) == 0;
    }

    public static /* synthetic */ long om(om omVar) {
        long j = omVar.omn;
        omVar.omn = 1 + j;
        return j;
    }

    public static /* synthetic */ long on(om omVar) {
        long j = omVar.ono;
        omVar.ono = 1 + j;
        return j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        o(com.thinkup.core.common.no.m.o.oo.m.NO_ERROR, com.thinkup.core.common.no.m.o.oo.m.CANCEL, (IOException) null);
    }

    private synchronized void m0() {
        while (this.onn < this.onm) {
            wait();
        }
    }

    private void mo() {
        this.o0m.m();
    }

    public static /* synthetic */ long n(om omVar) {
        long j = omVar.omm;
        omVar.omm = 1 + j;
        return j;
    }

    private void om() throws IOException {
        synchronized (this) {
            this.onm++;
        }
        o(false, 3, 1330343787);
        m0();
    }

    private void on() throws IOException {
        synchronized (this) {
            this.onm++;
        }
        o(false, 3, 1330343787);
    }

    private synchronized int oo() {
        return this.m0.size();
    }

    public final synchronized mo m(int i) {
        mo moVarRemove;
        moVarRemove = this.m0.remove(Integer.valueOf(i));
        notifyAll();
        return moVarRemove;
    }

    private mo n(int i, List<com.thinkup.core.common.no.m.o.oo.n> list, boolean z) throws Throwable {
        Throwable th;
        boolean z2 = !z;
        synchronized (this.o0m) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.mn > 1073741823) {
                                try {
                                    o(com.thinkup.core.common.no.m.o.oo.m.REFUSED_STREAM);
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            try {
                                if (!this.oon) {
                                    int i2 = this.mn;
                                    this.mn = i2 + 2;
                                    mo moVar = new mo(i2, this, z2, false, null);
                                    boolean z3 = !z || this.nm == 0 || moVar.m == 0;
                                    if (moVar.o()) {
                                        this.m0.put(Integer.valueOf(i2), moVar);
                                    }
                                    if (i == 0) {
                                        this.o0m.o(z2, i2, list);
                                    } else if (!this.om) {
                                        this.o0m.o(i, i2, list);
                                    } else {
                                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                    }
                                    if (z3) {
                                        this.o0m.m();
                                    }
                                    return moVar;
                                }
                                throw new com.thinkup.core.common.no.m.o.oo.o();
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
    }

    public final synchronized mo o(int i) {
        return this.m0.get(Integer.valueOf(i));
    }

    public final synchronized int o() {
        return this.o00.o0();
    }

    private mo m(int i, List<com.thinkup.core.common.no.m.o.oo.n> list, boolean z) {
        if (!this.om) {
            return n(i, list, z);
        }
        throw new IllegalStateException("Client cannot push requests.");
    }

    public final synchronized void o(long j) {
        long j2 = this.no + j;
        this.no = j2;
        if (j2 >= this.nn.oo() / 2) {
            o(0, this.no);
            this.no = 0L;
        }
    }

    public static class o {
        String m;
        int m0;
        com.thinkup.core.common.no.n.oo n;
        Socket o;
        com.thinkup.core.common.no.n.o0 o0;
        n oo = n.m0;
        n0 om = n0.o;
        boolean on = true;

        private o o(Socket socket) {
            SocketAddress remoteSocketAddress = socket.getRemoteSocketAddress();
            return o(socket, remoteSocketAddress instanceof InetSocketAddress ? ((InetSocketAddress) remoteSocketAddress).getHostName() : remoteSocketAddress.toString(), com.thinkup.core.common.no.n.nm.o(com.thinkup.core.common.no.n.nm.m(socket)), com.thinkup.core.common.no.n.nm.o(com.thinkup.core.common.no.n.nm.o(socket)));
        }

        public final o o(Socket socket, String str, com.thinkup.core.common.no.n.oo ooVar, com.thinkup.core.common.no.n.o0 o0Var) {
            this.o = socket;
            this.m = str;
            this.n = ooVar;
            this.o0 = o0Var;
            return this;
        }

        public final o o(n nVar) {
            this.oo = nVar;
            return this;
        }

        private o o(n0 n0Var) {
            this.om = n0Var;
            return this;
        }

        public final o o(int i) {
            this.m0 = i;
            return this;
        }

        public final om o() {
            return new om(this);
        }
    }

    public final void m(int i, com.thinkup.core.common.no.m.o.oo.m mVar) {
        this.o0m.o(i, mVar);
    }

    public final synchronized boolean m(long j) {
        if (this.oon) {
            return false;
        }
        if (this.ono < this.on0) {
            if (j >= this.m00) {
                return false;
            }
        }
        return true;
    }

    public final mo o(List<com.thinkup.core.common.no.m.o.oo.n> list, boolean z) {
        return n(0, list, z);
    }

    public final void o(int i, boolean z, List<com.thinkup.core.common.no.m.o.oo.n> list) {
        this.o0m.o(z, i, list);
    }

    public final void m() {
        this.o0m.o();
        this.o0m.m(this.nn);
        if (this.nn.oo() != 65535) {
            this.o0m.o(0, r0 - 65535);
        }
        new Thread(this.o0n).start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.o0m.n());
        r6 = r2;
        r8.nm -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r9, boolean r10, com.thinkup.core.common.no.n.n r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            com.thinkup.core.common.no.m.o.oo.mm r12 = r8.o0m
            r12.o(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L67
            monitor-enter(r8)
        L12:
            long r4 = r8.nm     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L32
            java.util.Map<java.lang.Integer, com.thinkup.core.common.no.m.o.oo.mo> r2 = r8.m0     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            if (r2 == 0) goto L2a
            r8.wait()     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            goto L12
        L28:
            r9 = move-exception
            goto L65
        L2a:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            throw r9     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
        L32:
            long r4 = java.lang.Math.min(r12, r4)     // Catch: java.lang.Throwable -> L28
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L28
            com.thinkup.core.common.no.m.o.oo.mm r4 = r8.o0m     // Catch: java.lang.Throwable -> L28
            int r4 = r4.n()     // Catch: java.lang.Throwable -> L28
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L28
            long r4 = r8.nm     // Catch: java.lang.Throwable -> L28
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L28
            long r4 = r4 - r6
            r8.nm = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L28
            long r12 = r12 - r6
            com.thinkup.core.common.no.m.o.oo.mm r4 = r8.o0m
            if (r10 == 0) goto L53
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L53
            r5 = 1
            goto L54
        L53:
            r5 = r3
        L54:
            r4.o(r5, r9, r11, r2)
            goto Ld
        L58:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L28
            r9.interrupt()     // Catch: java.lang.Throwable -> L28
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L28
            r9.<init>()     // Catch: java.lang.Throwable -> L28
            throw r9     // Catch: java.lang.Throwable -> L28
        L65:
            monitor-exit(r8)
            throw r9
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.oo.om.o(int, boolean, com.thinkup.core.common.no.n.n, long):void");
    }

    public final void n() {
        synchronized (this) {
            try {
                long j = this.ono;
                long j2 = this.on0;
                if (j < j2) {
                    return;
                }
                this.on0 = j2 + 1;
                this.m00 = System.nanoTime() + 1000000000;
                try {
                    this.om0.execute(new com.thinkup.core.common.no.m.o.m(omn.o + " %s ping", this.mo) { // from class: com.thinkup.core.common.no.m.o.oo.om.3
                        @Override // com.thinkup.core.common.no.m.o.m
                        public final void n() throws IOException {
                            om.this.o(false, 2, 0);
                        }
                    });
                } catch (RejectedExecutionException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(final int i, final com.thinkup.core.common.no.m.o.oo.m mVar) {
        try {
            this.om0.execute(new com.thinkup.core.common.no.m.o.m("%s %s stream %d", new Object[]{omn.o, this.mo, Integer.valueOf(i)}) { // from class: com.thinkup.core.common.no.m.o.oo.om.1
                @Override // com.thinkup.core.common.no.m.o.m
                public final void n() throws IOException {
                    try {
                        om.this.m(i, mVar);
                    } catch (IOException e) {
                        om.this.o(e);
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void o(final int i, final long j) {
        try {
            this.om0.execute(new com.thinkup.core.common.no.m.o.m("%s Window Update %s stream %d", new Object[]{omn.o, this.mo, Integer.valueOf(i)}) { // from class: com.thinkup.core.common.no.m.o.oo.om.2
                @Override // com.thinkup.core.common.no.m.o.m
                public final void n() throws IOException {
                    try {
                        om.this.o0m.o(i, j);
                    } catch (IOException e) {
                        om.this.o(e);
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void o(boolean z, int i, int i2) throws IOException {
        try {
            this.o0m.o(z, i, i2);
        } catch (IOException e) {
            o(e);
        }
    }

    public final void n(final int i, final com.thinkup.core.common.no.m.o.oo.m mVar) {
        o(new com.thinkup.core.common.no.m.o.m(omn.o + " %s Push Reset[%s]", new Object[]{this.mo, Integer.valueOf(i)}) { // from class: com.thinkup.core.common.no.m.o.oo.om.7
            @Override // com.thinkup.core.common.no.m.o.m
            public final void n() {
                synchronized (om.this) {
                    om.this.oo0.remove(Integer.valueOf(i));
                }
            }
        });
    }

    private void o(com.thinkup.core.common.no.m.o.oo.m mVar) {
        synchronized (this.o0m) {
            synchronized (this) {
                if (this.oon) {
                    return;
                }
                this.oon = true;
                this.o0m.o(this.mm, mVar, com.thinkup.core.common.no.m.o.n.o);
            }
        }
    }

    public final void o(com.thinkup.core.common.no.m.o.oo.m mVar, com.thinkup.core.common.no.m.o.oo.m mVar2, IOException iOException) throws IOException {
        mo[] moVarArr;
        if (!ooo && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        try {
            o(mVar);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.m0.isEmpty()) {
                    moVarArr = null;
                } else {
                    moVarArr = (mo[]) this.m0.values().toArray(new mo[this.m0.size()]);
                    this.m0.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (moVarArr != null) {
            for (mo moVar : moVarArr) {
                try {
                    moVar.o(mVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.o0m.close();
        } catch (IOException unused3) {
        }
        try {
            this.o0o.close();
        } catch (IOException unused4) {
        }
        this.om0.shutdown();
        this.omo.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(IOException iOException) throws IOException {
        com.thinkup.core.common.no.m.o.oo.m mVar = com.thinkup.core.common.no.m.o.oo.m.PROTOCOL_ERROR;
        o(mVar, mVar, iOException);
    }

    private void o(no noVar) {
        synchronized (this.o0m) {
            synchronized (this) {
                if (!this.oon) {
                    this.nn.o(noVar);
                } else {
                    throw new com.thinkup.core.common.no.m.o.oo.o();
                }
            }
            this.o0m.m(noVar);
        }
    }

    public final void o(final int i, final List<com.thinkup.core.common.no.m.o.oo.n> list) throws Throwable {
        Throwable th;
        synchronized (this) {
            try {
                if (this.oo0.contains(Integer.valueOf(i))) {
                    try {
                        o(i, com.thinkup.core.common.no.m.o.oo.m.PROTOCOL_ERROR);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.oo0.add(Integer.valueOf(i));
                try {
                    try {
                        o(new com.thinkup.core.common.no.m.o.m(omn.o + " %s Push Request[%s]", new Object[]{this.mo, Integer.valueOf(i)}) { // from class: com.thinkup.core.common.no.m.o.oo.om.4
                            @Override // com.thinkup.core.common.no.m.o.m
                            public final void n() {
                                try {
                                    om.this.o0m.o(i, com.thinkup.core.common.no.m.o.oo.m.CANCEL);
                                    synchronized (om.this) {
                                        om.this.oo0.remove(Integer.valueOf(i));
                                    }
                                } catch (IOException unused) {
                                }
                            }
                        });
                    } catch (RejectedExecutionException unused) {
                    }
                } catch (RejectedExecutionException unused2) {
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final void o(final int i, final List<com.thinkup.core.common.no.m.o.oo.n> list, final boolean z) {
        try {
            try {
                o(new com.thinkup.core.common.no.m.o.m(omn.o + " %s Push Headers[%s]", new Object[]{this.mo, Integer.valueOf(i)}) { // from class: com.thinkup.core.common.no.m.o.oo.om.5
                    @Override // com.thinkup.core.common.no.m.o.m
                    public final void n() {
                        try {
                            om.this.o0m.o(i, com.thinkup.core.common.no.m.o.oo.m.CANCEL);
                            synchronized (om.this) {
                                om.this.oo0.remove(Integer.valueOf(i));
                            }
                        } catch (IOException unused) {
                        }
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        } catch (RejectedExecutionException unused2) {
        }
    }

    public final void o(final int i, com.thinkup.core.common.no.n.oo ooVar, final int i2, final boolean z) throws IOException {
        final com.thinkup.core.common.no.n.n nVar = new com.thinkup.core.common.no.n.n();
        long j = i2;
        ooVar.o(j);
        ooVar.a_(nVar, j);
        if (nVar.m() == j) {
            o(new com.thinkup.core.common.no.m.o.m(omn.o + " %s Push Data[%s]", new Object[]{this.mo, Integer.valueOf(i)}) { // from class: com.thinkup.core.common.no.m.o.oo.om.6
                @Override // com.thinkup.core.common.no.m.o.m
                public final void n() {
                    try {
                        om.this.n0.o(nVar, i2);
                        om.this.o0m.o(i, com.thinkup.core.common.no.m.o.oo.m.CANCEL);
                        synchronized (om.this) {
                            om.this.oo0.remove(Integer.valueOf(i));
                        }
                    } catch (IOException unused) {
                    }
                }
            });
            return;
        }
        throw new IOException(nVar.m() + " != " + i2);
    }

    private synchronized void o(com.thinkup.core.common.no.m.o.m mVar) {
        if (!this.oon) {
            this.omo.execute(mVar);
        }
    }
}
