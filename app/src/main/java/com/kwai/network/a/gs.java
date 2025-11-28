package com.kwai.network.a;

import android.os.Debug;
import android.util.Log;
import com.kwai.network.a.ts;
import com.kwai.network.library.base.constants.CleanablePaths;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class gs implements l0 {
    public static boolean v = false;
    public static gs w;
    public static Executor x;
    public boolean a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public String j;
    public Throwable k;
    public final fj l;
    public a m;
    public bt n = new bt();
    public Collection<is> o = Collections.EMPTY_LIST;
    public HashMap<String, Boolean> p = new HashMap<>();
    public HashMap<String, is> q = new HashMap<>();
    public HashMap<String, is> r = new HashMap<>();
    public HashMap<String, String> s = new HashMap<>();
    public volatile int t = 0;
    public final ks u;

    public interface a {
    }

    public interface b {
    }

    public gs() {
        fj fjVar = new fj(fj.d);
        this.l = fjVar;
        aa.a(fjVar);
        hs.a(fjVar);
        ls.a(fjVar);
        ls.a(fjVar);
        ks ksVar = new ks(t8.a(CleanablePaths.SharedPreferencePath.SP_NEO_CONFIG));
        this.u = ksVar;
        ksVar.a(fjVar);
        this.p.put("eveFunnelDslConfig", Boolean.FALSE);
    }

    public static Executor j() {
        if (x == null) {
            synchronized (as.class) {
                try {
                    try {
                        if (x == null) {
                            x = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(64), new ThreadPoolExecutor.DiscardPolicy());
                        }
                    } catch (Throwable unused) {
                        return Executors.newFixedThreadPool(1);
                    }
                } finally {
                }
            }
        }
        return x;
    }

    public static gs k() {
        if (w == null) {
            synchronized (gs.class) {
                try {
                    if (w == null) {
                        w = new gs();
                    }
                } finally {
                }
            }
        }
        return w;
    }

    public /* synthetic */ void l() throws IOException {
        nd.a("Neo-KwaiCollector", "initNeoTasks");
        if (this.s.isEmpty()) {
            HashMap<String, String> mapA = gt.a();
            this.s = mapA;
            for (Map.Entry<String, String> entry : mapA.entrySet()) {
                JSONObject msg = new JSONObject();
                f.b(msg, "track_id", UUID.randomUUID().toString());
                f.b(msg, "url", entry.getKey());
                f.b(msg, "msg", entry.getValue());
                Intrinsics.checkNotNullParameter("ad_neo_dsl_load_start", "key");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ((ja) ia.g).a("ad_neo_dsl_load_start", msg);
                try {
                    a(new is(entry.getKey(), entry.getValue()), new fs(this, entry, msg));
                } catch (Exception e) {
                    a("fail to initNeoTasks:" + entry.getKey(), e);
                    f.a(msg, "success", 0);
                    f.b(msg, "error_message", "exception:" + e.getMessage());
                    Intrinsics.checkNotNullParameter("ad_neo_dsl_load_finish", "key");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    ((ja) ia.g).a("ad_neo_dsl_load_finish", msg);
                }
            }
        }
    }

    public Object a(Collection<is> collection) throws Exception {
        h();
        bt btVar = new bt();
        Object objA = a(collection, btVar);
        this.o = collection;
        this.q.clear();
        a(btVar);
        this.t++;
        return objA;
    }

    @Override // com.kwai.network.a.l0
    public void b() {
        nd.a("Neo-KwaiCollector", "onAdActivityCreate: ");
        a(ts.a.onAdActivityCreate, (Object) null);
    }

    @Override // com.kwai.network.a.l0
    public void c() {
        nd.a("Neo-KwaiCollector", "onAdActivityStart: ");
        a(ts.a.onAdActivityStart, (Object) null);
    }

    @Override // com.kwai.network.a.l0
    public void d() {
        nd.a("Neo-KwaiCollector", "onAdActivityStop: ");
        a(ts.a.onAdActivityStop, (Object) null);
    }

    @Override // com.kwai.network.a.l0
    public void e() {
        String string;
        nd.d("Neo-KwaiCollector", "onAdActivityDestroy: ");
        a(ts.a.onAdActivityDestroy, (Object) null);
        if (this.b < 1) {
            return;
        }
        JSONObject msg = new JSONObject();
        f.a(msg, "exec_count", this.b);
        f.a(msg, "exec_nanos", this.c);
        f.a(msg, "thread_nanos", this.h);
        f.a(msg, "parse_nanos", this.d);
        f.a(msg, "load_nanos", this.e);
        f.a(msg, "load_count", this.f);
        f.a(msg, "load_bytes", this.g);
        f.a(msg, "maint_nanos", Debug.threadCpuTimeNanos());
        if (!this.a) {
            f.a(msg, "error_count", this.i);
            Throwable th = this.k;
            if (th == null) {
                string = this.j;
            } else {
                StringBuilder sb = new StringBuilder(this.j);
                sb.append("\n Caused by ");
                sb.append(th.getClass().getSimpleName());
                sb.append(": ");
                sb.append(th.getMessage());
                if (th.getCause() != null) {
                    sb.append("\n  Cause by ");
                    sb.append(th.getCause().getClass().getSimpleName());
                    sb.append(": ");
                    sb.append(th.getCause().getMessage());
                }
                string = sb.toString();
            }
            f.b(msg, "error_msg", string);
        }
        Intrinsics.checkNotNullParameter("ad_neo_dsl_performance", "key");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((ja) ia.g).a("ad_neo_dsl_performance", msg);
    }

    @Override // com.kwai.network.a.l0
    public void f() {
        nd.a("Neo-KwaiCollector", "onAdActivityResume: ");
        a(ts.a.onAdActivityResume, (Object) null);
    }

    public synchronized void g() {
        try {
            nd.a("Neo-KwaiCollector", "init");
            if (!v) {
                aa.c();
                v = true;
            }
            ks ksVar = this.u;
            if (!ksVar.c) {
                ksVar.a.edit().putInt("__launchid", ksVar.b).apply();
                ksVar.c = true;
            }
            f.a(new Runnable() { // from class: com.kwai.network.a.OoOooƔOoOooғƔ
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    this.f13183oOOoooOOoo.l();
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void h() {
        oj.a.clear();
        hs.b();
    }

    public synchronized void i() {
    }

    public /* synthetic */ void b(is isVar, b bVar) throws IOException {
        try {
            if (!this.q.containsKey(isVar.a)) {
                bt btVar = new bt(this.n);
                a(Arrays.asList(isVar), btVar);
                a(btVar);
                this.q.put(isVar.a, isVar);
            } else if (!this.q.get(isVar.a).equals(isVar)) {
                this.q.put(isVar.a, isVar);
                h();
                bt btVar2 = new bt();
                Collection<is> collection = this.o;
                if (collection != null) {
                    a(collection, btVar2);
                }
                a(this.q.values(), btVar2);
                a(btVar2);
                this.t++;
            }
            if (bVar != null) {
                ((fs) bVar).a();
            }
        } catch (Exception e) {
            a("sideload fail", e);
            if (bVar != null) {
                fs fsVar = (fs) bVar;
                nd.b("Neo-KwaiCollector", "sideload fail: " + ((String) fsVar.a.getKey()), e);
                f.a(fsVar.b, "success", 0);
                f.b(fsVar.b, "error_message", "error:" + e.getMessage());
                JSONObject msg = fsVar.b;
                Intrinsics.checkNotNullParameter("ad_neo_dsl_load_finish", "key");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ((ja) ia.g).a("ad_neo_dsl_load_finish", msg);
            }
        }
    }

    @Override // com.kwai.network.a.l0
    public void a() {
        nd.a("Neo-KwaiCollector", "onAdActivityPause: ");
        a(ts.a.onAdActivityPause, (Object) null);
    }

    public /* synthetic */ void a(int i, Runnable runnable) throws IOException {
        if (i == this.t || i == 0) {
            long jThreadCpuTimeNanos = Debug.threadCpuTimeNanos();
            try {
                runnable.run();
            } catch (Throwable th) {
                a("fail to execute", th);
            }
            long jThreadCpuTimeNanos2 = Debug.threadCpuTimeNanos();
            this.h = jThreadCpuTimeNanos2;
            long j = jThreadCpuTimeNanos2 - jThreadCpuTimeNanos;
            if (j <= 0 || j >= 10000000000L) {
                return;
            }
            this.b++;
            this.c += j;
        }
    }

    public void a(final is isVar, final b bVar) {
        a(new Runnable() { // from class: com.kwai.network.a.OoOoƒOoOoतƒ
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.f13186oOOoooOOoo.b(isVar, bVar);
            }
        }, false);
    }

    public final void a(ts.a aVar, Object obj) {
        Log.i("Neo-KwaiCollector", "onAppEvent: " + aVar);
        final Map map = (Map) this.n.e.a.get(aVar);
        if (map != null) {
            final WeakReference weakReference = obj == null ? null : new WeakReference(obj);
            a(new Runnable() { // from class: com.kwai.network.a.OoOoOƓOoOoOಢƓ
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    this.f13182oOOoooOOoo.a(weakReference, map);
                }
            }, true);
        }
    }

    public Object a(Collection<is> collection, bt btVar) throws Exception {
        g();
        Exception e = null;
        Object objA = null;
        for (is isVar : collection) {
            if (!this.p.containsKey(isVar.a) || this.p.get(isVar.a).booleanValue()) {
                aj ajVar = new aj();
                if (btVar != null) {
                    if (ajVar.b == null) {
                        ajVar.b = new HashMap<>();
                    }
                    ajVar.b.put("__registers__", btVar);
                    btVar.j = isVar.a;
                }
                String strA = isVar.a();
                gj gjVar = new gj(strA, 0, strA.length(), this.l);
                try {
                    long jThreadCpuTimeNanos = Debug.threadCpuTimeNanos();
                    zi ziVarA = zi.a(gjVar, isVar.a);
                    long jThreadCpuTimeNanos2 = Debug.threadCpuTimeNanos();
                    objA = ziVarA.a(ajVar, isVar.a);
                    long jThreadCpuTimeNanos3 = Debug.threadCpuTimeNanos() - jThreadCpuTimeNanos;
                    long length = strA.length();
                    this.e += jThreadCpuTimeNanos3;
                    this.d += jThreadCpuTimeNanos2 - jThreadCpuTimeNanos;
                    this.f++;
                    this.g += length;
                } catch (Exception e2) {
                    e = e2;
                }
                if (btVar != null) {
                    btVar.j = null;
                }
            }
        }
        if (e == null) {
            return objA;
        }
        throw e;
    }

    public /* synthetic */ void a(WeakReference weakReference, Map map) throws IOException {
        Object obj;
        if (weakReference == null) {
            obj = null;
        } else {
            obj = weakReference.get();
            if (obj == null) {
                return;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            Iterator it = ((ArrayList) entry.getValue()).iterator();
            while (it.hasNext()) {
                ts tsVar = (ts) it.next();
                try {
                    tsVar.a(obj, (String) entry.getKey());
                } catch (Exception e) {
                    a("[" + ((String) entry.getKey()) + "]" + tsVar.d + " eval fail onAppEvent", e);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008b A[LOOP:1: B:44:0x0081->B:46:0x008b, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r8, java.lang.Throwable r9) throws java.io.IOException {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "onError："
            r0.append(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Neo-KwaiCollector"
            com.kwai.network.a.nd.a(r1, r0, r9)
            long r2 = r7.i
            r4 = 1
            long r2 = r2 + r4
            r7.i = r2
            r7.j = r8
            r7.k = r9
            com.kwai.network.a.nd.a(r1, r8, r9)
            com.kwai.network.a.gs$a r0 = r7.m
            if (r0 == 0) goto L91
            com.kwai.network.a.et r0 = (com.kwai.network.a.et) r0
            r0.d = r8
            r0.e = r9
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.String> r2 = r0.f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "ERROR: "
            r3.append(r4)
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            r2.add(r3)
            if (r9 == 0) goto L81
            java.io.StringWriter r2 = new java.io.StringWriter     // Catch: java.io.IOException -> L81
            r2.<init>()     // Catch: java.io.IOException -> L81
            java.io.PrintWriter r3 = new java.io.PrintWriter     // Catch: java.io.IOException -> L81
            r3.<init>(r2)     // Catch: java.io.IOException -> L81
            r9.printStackTrace(r3)     // Catch: java.io.IOException -> L81
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.io.IOException -> L81
            java.io.StringReader r5 = new java.io.StringReader     // Catch: java.io.IOException -> L81
            java.lang.String r2 = r2.toString()     // Catch: java.io.IOException -> L81
            r5.<init>(r2)     // Catch: java.io.IOException -> L81
            r4.<init>(r5)     // Catch: java.io.IOException -> L81
            r3.close()     // Catch: java.io.IOException -> L81
        L64:
            java.lang.String r2 = r4.readLine()     // Catch: java.io.IOException -> L81
            if (r2 == 0) goto L81
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.String> r3 = r0.f     // Catch: java.io.IOException -> L81
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L81
            r5.<init>()     // Catch: java.io.IOException -> L81
            java.lang.String r6 = "    "
            r5.append(r6)     // Catch: java.io.IOException -> L81
            r5.append(r2)     // Catch: java.io.IOException -> L81
            java.lang.String r2 = r5.toString()     // Catch: java.io.IOException -> L81
            r3.add(r2)     // Catch: java.io.IOException -> L81
            goto L64
        L81:
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.String> r2 = r0.f
            int r2 = r2.size()
            r3 = 100
            if (r2 <= r3) goto L91
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.String> r2 = r0.f
            r2.poll()
            goto L81
        L91:
            java.lang.String r0 = "key"
            java.lang.String r2 = "ad_neo_dsl_error"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            com.kwai.network.a.f.b(r3, r0, r8)
            java.lang.String r8 = com.kwai.network.a.nd.a(r9)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto Lb4
            java.lang.String r0 = "stack_trace"
            com.kwai.network.a.f.b(r3, r0, r8)
        Lb4:
            com.kwai.network.a.ha r8 = com.kwai.network.a.ia.g
            com.kwai.network.a.ja r8 = (com.kwai.network.a.ja) r8
            r8.b(r2, r3)
            if (r9 == 0) goto Lc7
            com.kwai.network.a.yr.a(r9)     // Catch: java.lang.Throwable -> Lc1
            goto Lc7
        Lc1:
            r8 = move-exception
            java.lang.String r9 = "report Exception error"
            com.kwai.network.a.nd.a(r1, r9, r8)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.gs.a(java.lang.String, java.lang.Throwable):void");
    }

    public void a(final Runnable runnable, boolean z) {
        final int i = z ? this.t : 0;
        j().execute(new Runnable() { // from class: com.kwai.network.a.Ooo00ƕOoo00ชƕ
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.f13189oOOoooOOoo.a(i, runnable);
            }
        });
    }

    public synchronized void a(bt btVar) {
        btVar.a.a.isEmpty();
        i();
        this.n = btVar;
    }
}
