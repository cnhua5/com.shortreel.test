package com.bytedance.sdk.component.tw.gff;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class bh extends ThreadPoolExecutor {
    private final String fxn;
    private int gff;
    private int hm;
    private int kg;
    private boolean rb;

    /* renamed from: com.bytedance.sdk.component.tw.gff.bh$1 */
    public class AnonymousClass1 extends kg {
        final /* synthetic */ RunnableFuture fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, String str, RunnableFuture runnableFuture) {
            super(i, str);
            runnableFuture = runnableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            runnableFuture.run();
        }
    }

    /* renamed from: com.bytedance.sdk.component.tw.gff.bh$2 */
    public class AnonymousClass2 extends kg {
        public AnonymousClass2(String str, Runnable runnable) {
            super(str, runnable);
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnableBh = bh();
            if (runnableBh != null) {
                runnableBh.run();
            }
        }
    }

    public static class fxn {
        private String fxn = "cache";
        private int kg = 4;
        private int gff = 100;
        private int hm = 0;
        private long rb = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        private boolean bh = false;

        /* renamed from: sg */
        private TimeUnit f20039sg = TimeUnit.MILLISECONDS;
        private boolean tw = false;
        private BlockingQueue<Runnable> jq = new PriorityBlockingQueue();
        private ThreadFactory hie = null;

        public fxn hm(int i) {
            return this;
        }

        public fxn rb(int i) {
            return this;
        }

        public fxn fxn(String str) {
            this.fxn = str;
            return this;
        }

        public fxn gff(int i) {
            this.hm = i;
            return this;
        }

        public fxn kg(int i) {
            this.gff = i;
            return this;
        }

        public fxn fxn(int i) {
            this.kg = i;
            return this;
        }

        public fxn kg(boolean z) {
            this.tw = z;
            return this;
        }

        public fxn fxn(long j) {
            this.rb = j;
            return this;
        }

        public fxn fxn(boolean z) {
            this.bh = z;
            return this;
        }

        public bh fxn() {
            if (this.hie == null) {
                this.hie = new hm(this.fxn);
            }
            if (this.kg < 0) {
                this.kg = 8;
            }
            if (this.kg == 0) {
                this.jq = new SynchronousQueue();
            }
            if (this.jq == null) {
                this.jq = new LinkedBlockingQueue();
            }
            if (this.gff > 100) {
                this.gff = 100;
            }
            int i = this.gff;
            int i2 = this.kg;
            if (i < i2) {
                this.gff = i2;
            }
            return new bh(this);
        }
    }

    public /* synthetic */ bh(fxn fxnVar, AnonymousClass1 anonymousClass1) {
        this(fxnVar);
    }

    private void gff() {
        try {
            if (this.kg != 0 && getCorePoolSize() > this.kg && getQueue().size() == 0) {
                setCorePoolSize(this.kg);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void kg() {
        try {
            if (this.kg != 0 && getCorePoolSize() < this.gff) {
                int size = getQueue().size();
                if (getActiveCount() < this.kg || size < this.hm) {
                    return;
                }
                setCorePoolSize(this.gff);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        boolean z = runnable instanceof kg;
        if (z) {
            ((kg) runnable).gff(SystemClock.elapsedRealtime());
        }
        super.afterExecute(runnable, th);
        if (z) {
            kg kgVar = (kg) runnable;
            kgVar.kg();
            kgVar.fxn();
            kgVar.gff();
            kgVar.hm();
            kgVar.rb();
        }
        gff();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        if (runnable instanceof kg) {
            ((kg) runnable).kg(SystemClock.elapsedRealtime());
        }
        super.beforeExecute(thread, runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bytedance.sdk.component.tw.gff.fxn fxnVarFxn;
        if (!(runnable instanceof kg)) {
            runnable = new kg("unknown", runnable) { // from class: com.bytedance.sdk.component.tw.gff.bh.2
                public AnonymousClass2(String str, Runnable runnable2) {
                    super(str, runnable2);
                }

                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnableBh = bh();
                    if (runnableBh != null) {
                        runnableBh.run();
                    }
                }
            };
        }
        if (!"cache".equals(this.fxn)) {
            String name = Thread.currentThread().getName();
            if (!TextUtils.isEmpty(name) && name.startsWith(hm.fxn(this.fxn)) && (fxnVarFxn = gff.fxn()) != null) {
                fxnVarFxn.fxn(this, (kg) runnable2);
            }
        }
        ((kg) runnable2).fxn(SystemClock.elapsedRealtime());
        try {
            super.execute(runnable2);
            kg();
        } catch (Throwable th) {
            fxn(runnable2, th);
        }
    }

    public void fxn(fxn fxnVar) {
        try {
            if (fxnVar.kg >= 0 && this.kg != fxnVar.kg) {
                int i = fxnVar.kg;
                this.kg = i;
                setCorePoolSize(i);
            }
            this.gff = fxnVar.gff;
            this.hm = fxnVar.hm;
            allowCoreThreadTimeOut(fxnVar.bh);
            this.rb = fxnVar.tw;
        } catch (Throwable th) {
            th.getMessage();
        }
        String unused = fxnVar.fxn;
        int unused2 = fxnVar.kg;
        int unused3 = fxnVar.gff;
        long unused4 = fxnVar.rb;
        int unused5 = fxnVar.hm;
        boolean unused6 = fxnVar.tw;
        BlockingQueue unused7 = fxnVar.jq;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("aidl".equals(this.fxn)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return "aidl".equals(this.fxn) ? Collections.EMPTY_LIST : super.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        int iFxn;
        String strKg;
        runnable.getClass();
        RunnableFuture runnableFutureNewTaskFor = newTaskFor(runnable, null);
        if (runnable instanceof kg) {
            kg kgVar = (kg) runnable;
            iFxn = kgVar.fxn();
            strKg = kgVar.kg();
        } else {
            iFxn = 6;
            strKg = "";
        }
        if (iFxn == 0 || TextUtils.isEmpty(strKg)) {
            new RuntimeException();
        }
        execute(new kg(iFxn, strKg) { // from class: com.bytedance.sdk.component.tw.gff.bh.1
            final /* synthetic */ RunnableFuture fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(int iFxn2, String strKg2, RunnableFuture runnableFutureNewTaskFor2) {
                super(iFxn2, strKg2);
                runnableFuture = runnableFutureNewTaskFor2;
            }

            @Override // java.lang.Runnable
            public void run() {
                runnableFuture.run();
            }
        });
        return runnableFutureNewTaskFor2;
    }

    private bh(fxn fxnVar) {
        super(fxnVar.kg, Integer.MAX_VALUE, fxnVar.rb, fxnVar.f20039sg, (BlockingQueue<Runnable>) fxnVar.jq, fxnVar.hie);
        this.rb = false;
        String unused = fxnVar.fxn;
        int unused2 = fxnVar.kg;
        int unused3 = fxnVar.gff;
        long unused4 = fxnVar.rb;
        int unused5 = fxnVar.hm;
        boolean unused6 = fxnVar.tw;
        BlockingQueue unused7 = fxnVar.jq;
        this.fxn = fxnVar.fxn;
        this.kg = fxnVar.kg;
        this.gff = fxnVar.gff;
        this.hm = fxnVar.hm;
        allowCoreThreadTimeOut(fxnVar.bh);
        this.rb = fxnVar.tw;
    }

    private void fxn(Runnable runnable, Throwable th) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Handler handlerKg = gff.kg();
                if (handlerKg != null) {
                    handlerKg.post(runnable);
                    return;
                }
                return;
            }
            runnable.run();
        } catch (Throwable unused) {
        }
    }

    public boolean fxn() {
        return this.rb;
    }
}
