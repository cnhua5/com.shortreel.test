package com.bytedance.sdk.component.tw;

import com.bytedance.sdk.component.tw.fxn;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class bh extends rb {
    private static volatile ThreadPoolExecutor bh;
    private static volatile ScheduledExecutorService dgx;
    private static volatile ThreadPoolExecutor hie;
    private static volatile ThreadPoolExecutor jq;
    public static gff kg;
    private static volatile ThreadPoolExecutor rb;

    /* renamed from: sg */
    private static volatile ThreadPoolExecutor f20037sg;
    private static volatile ThreadPoolExecutor tw;
    public static final int fxn = Runtime.getRuntime().availableProcessors();
    public static int gff = 120;
    public static boolean hm = true;

    /* renamed from: com.bytedance.sdk.component.tw.bh$1 */
    public static class AnonymousClass1 implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    }

    public static ScheduledExecutorService bh() {
        if (dgx == null) {
            synchronized (bh.class) {
                try {
                    if (dgx == null) {
                        dgx = Executors.newSingleThreadScheduledExecutor(rb.fxn().createThreadFactory(5, "scheduled"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dgx;
    }

    public static void fxn(tw twVar) {
        if (rb == null) {
            kg();
        }
        if (twVar == null || rb == null) {
            return;
        }
        rb.execute(twVar);
    }

    public static ExecutorService gff() {
        return fxn(10);
    }

    public static ExecutorService hie() {
        if (jq == null) {
            synchronized (bh.class) {
                try {
                    if (jq == null) {
                        fxn fxnVarFxn = new fxn.C0166fxn().fxn("computation").fxn(3).kg(10).fxn(20L).fxn(TimeUnit.SECONDS).fxn(new PriorityBlockingQueue()).fxn(tw()).fxn(rb.fxn().createThreadFactory(10, "computation")).fxn();
                        jq = fxnVarFxn;
                        fxnVarFxn.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return jq;
    }

    public static ExecutorService hm() {
        if (tw == null) {
            synchronized (bh.class) {
                try {
                    if (tw == null) {
                        fxn fxnVarFxn = new fxn.C0166fxn().fxn("log").kg(10).fxn(4).fxn(20L).fxn(TimeUnit.SECONDS).fxn(new PriorityBlockingQueue()).fxn(tw()).fxn(rb.fxn().createThreadFactory(10, "log")).fxn();
                        tw = fxnVarFxn;
                        fxnVarFxn.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return tw;
    }

    public static gff jq() {
        return kg;
    }

    public static ExecutorService kg() {
        if (rb == null) {
            synchronized (bh.class) {
                try {
                    if (rb == null) {
                        rb = new fxn.C0166fxn().fxn("init").fxn(0).kg(10).fxn(5L).fxn(TimeUnit.SECONDS).fxn(new SynchronousQueue()).fxn(tw()).fxn(rb.fxn().createThreadFactory(10, "init")).fxn();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return rb;
    }

    public static ExecutorService rb() {
        if (hie == null) {
            synchronized (bh.class) {
                try {
                    if (hie == null) {
                        fxn fxnVarFxn = new fxn.C0166fxn().fxn("aidl").kg(10).fxn(2).fxn(30L).fxn(TimeUnit.SECONDS).fxn(new PriorityBlockingQueue()).fxn(tw()).fxn(rb.fxn().createThreadFactory(10, "aidl")).fxn();
                        hie = fxnVarFxn;
                        fxnVarFxn.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return hie;
    }

    public static boolean sg() {
        return hm;
    }

    public static RejectedExecutionHandler tw() {
        return new RejectedExecutionHandler() { // from class: com.bytedance.sdk.component.tw.bh.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }

    public static void gff(tw twVar) {
        if (tw == null) {
            hm();
        }
        if (twVar == null || tw == null) {
            return;
        }
        tw.execute(twVar);
    }

    public static ExecutorService fxn(int i) {
        if (bh == null) {
            synchronized (bh.class) {
                try {
                    if (bh == null) {
                        fxn fxnVarFxn = new fxn.C0166fxn().fxn("io").fxn(2).kg(i).fxn(20L).fxn(TimeUnit.SECONDS).fxn(new LinkedBlockingQueue()).fxn(tw()).fxn(rb.fxn().createThreadFactory(i, "io")).fxn();
                        bh = fxnVarFxn;
                        fxnVarFxn.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bh;
    }

    public static void gff(tw twVar, int i) {
        if (twVar != null) {
            twVar.setPriority(i);
        }
        hm(twVar);
    }

    public static void gff(int i) {
        gff = i;
    }

    public static void kg(tw twVar) {
        if (bh == null) {
            gff();
        }
        if (bh != null) {
            bh.execute(twVar);
        }
    }

    public static void hm(tw twVar) {
        if (hie == null) {
            rb();
        }
        if (twVar == null || hie == null) {
            return;
        }
        hie.execute(twVar);
    }

    public static void rb(tw twVar) {
        if (f20037sg == null) {
            kg(5);
        }
        if (twVar == null || f20037sg == null) {
            return;
        }
        f20037sg.execute(twVar);
    }

    public static void kg(tw twVar, int i) {
        if (twVar != null) {
            twVar.setPriority(i);
        }
        gff(twVar);
    }

    public static void fxn(tw twVar, int i) {
        kg(twVar);
    }

    public static void fxn(tw twVar, int i, int i2) {
        if (bh == null) {
            fxn(i2);
        }
        if (twVar == null || bh == null) {
            return;
        }
        twVar.setPriority(i);
        bh.execute(twVar);
    }

    public static ExecutorService kg(int i) {
        if (f20037sg == null) {
            synchronized (bh.class) {
                try {
                    if (f20037sg == null) {
                        fxn fxnVarFxn = new fxn.C0166fxn().fxn("ad").fxn(2).kg(i).fxn(20L).fxn(TimeUnit.SECONDS).fxn(new LinkedBlockingQueue()).fxn(tw()).fxn(rb.fxn().createThreadFactory(i, "ad")).fxn();
                        f20037sg = fxnVarFxn;
                        fxnVarFxn.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f20037sg;
    }

    public static void fxn(boolean z) {
        hm = z;
    }

    public static void fxn(gff gffVar) {
        kg = gffVar;
    }
}
