package com.thinkup.expressad.foundation.on.om;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public class mn {
    private static final String o = "mn";
    private Context m;
    private com.thinkup.expressad.foundation.on.om.oo.o on;
    private Set<mm> o0 = new HashSet();
    private ExecutorService oo = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue());
    private AtomicInteger om = new AtomicInteger();
    private n n = new o0(new Handler(Looper.getMainLooper()));

    /* renamed from: com.thinkup.expressad.foundation.on.om.mn$1 */
    public class AnonymousClass1 implements o {
        final /* synthetic */ Object o;

        public AnonymousClass1(Object obj) {
            obj = obj;
        }

        @Override // com.thinkup.expressad.foundation.on.om.mn.o
        public final boolean o(mm<?> mmVar) {
            return mmVar.m() == obj;
        }
    }

    /* renamed from: com.thinkup.expressad.foundation.on.om.mn$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ mm o;

        public AnonymousClass2(mm mmVar) {
            mmVar = mmVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (mn.this.on == null) {
                Context unused = mn.this.m;
                new mo(null, mn.this.n).o(mmVar);
            } else {
                Context unused2 = mn.this.m;
                new mo(null, mn.this.n, mn.this.on).o(mmVar);
            }
        }
    }

    public interface o {
        boolean o(mm<?> mmVar);
    }

    public mn(Context context) {
        this.m = context.getApplicationContext();
    }

    private int o() {
        return this.om.incrementAndGet();
    }

    public final void m(mm mmVar) {
        synchronized (this) {
            this.o0.remove(mmVar);
        }
    }

    private void o(o oVar) {
        synchronized (this) {
            try {
                for (mm mmVar : this.o0) {
                    if (oVar.o(mmVar)) {
                        mmVar.oo();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private mn(Context context, com.thinkup.expressad.foundation.on.om.oo.o oVar) {
        this.on = oVar;
        this.m = context.getApplicationContext();
    }

    private void o(Object obj) {
        if (obj != null) {
            o((o) new o() { // from class: com.thinkup.expressad.foundation.on.om.mn.1
                final /* synthetic */ Object o;

                public AnonymousClass1(Object obj2) {
                    obj = obj2;
                }

                @Override // com.thinkup.expressad.foundation.on.om.mn.o
                public final boolean o(mm<?> mmVar) {
                    return mmVar.m() == obj;
                }
            });
            return;
        }
        throw new IllegalArgumentException("Cannot cancelAll with a null tag");
    }

    public final void o(mm mmVar) {
        mmVar.o(this);
        synchronized (this) {
            this.o0.add(mmVar);
        }
        mmVar.o(this.om.incrementAndGet());
        this.oo.execute(new Runnable() { // from class: com.thinkup.expressad.foundation.on.om.mn.2
            final /* synthetic */ mm o;

            public AnonymousClass2(mm mmVar2) {
                mmVar = mmVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (mn.this.on == null) {
                    Context unused = mn.this.m;
                    new mo(null, mn.this.n).o(mmVar);
                } else {
                    Context unused2 = mn.this.m;
                    new mo(null, mn.this.n, mn.this.on).o(mmVar);
                }
            }
        });
    }
}
