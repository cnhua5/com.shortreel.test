package com.bytedance.sdk.component.bh.fxn.kg;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.bh.fxn.rb;
import com.bytedance.sdk.component.bh.fxn.tw;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public class hm {
    private final Comparator<com.bytedance.sdk.component.bh.fxn.hm.fxn> dgx;
    private volatile Handler hie;
    private volatile com.bytedance.sdk.component.bh.fxn.kg.gff.gff jq;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.bh.fxn.hm.fxn> mvp;
    public static final hm fxn = new hm();
    public static final com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn hm = new com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn();
    public static final AtomicLong rb = new AtomicLong(0);
    public static final AtomicLong bh = new AtomicLong(0);

    /* renamed from: sg, reason: collision with root package name */
    public static final long f19998sg = System.currentTimeMillis();
    public static long tw = 0;
    public volatile boolean kg = false;
    public volatile boolean gff = false;

    private hm() {
        Comparator<com.bytedance.sdk.component.bh.fxn.hm.fxn> comparator = new Comparator<com.bytedance.sdk.component.bh.fxn.hm.fxn>() { // from class: com.bytedance.sdk.component.bh.fxn.kg.hm.1
            @Override // java.util.Comparator
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar, com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar2) {
                return hm.this.fxn(fxnVar, fxnVar2);
            }
        };
        this.dgx = comparator;
        this.mvp = new PriorityBlockingQueue<>(8, comparator);
    }

    public void gff() {
        if (this.jq == null || !this.jq.isAlive()) {
            return;
        }
        synchronized (this) {
            try {
                if (this.jq != null && this.jq.isAlive()) {
                    if (this.hie != null) {
                        this.hie.removeCallbacksAndMessages(null);
                    }
                    this.jq.fxn(false);
                    this.jq.quitSafely();
                    this.jq = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean hm() {
        try {
            if (this.jq != null || com.bytedance.sdk.component.bh.fxn.kg.kg()) {
                return false;
            }
            synchronized (this) {
                if (this.jq != null) {
                    return false;
                }
                this.jq = new com.bytedance.sdk.component.bh.fxn.kg.gff.gff(this.mvp);
                this.jq.start();
                return true;
            }
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public void kg() {
        hm();
        rb();
    }

    public void rb() {
        com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(hm.ij(), 1);
        final com.bytedance.sdk.component.bh.fxn.kg.gff.gff gffVar = this.jq;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (gffVar != null) {
                gffVar.gff(2);
                return;
            }
            return;
        }
        rb rbVarXdg = tw.sg().xdg();
        if (rbVarXdg != null) {
            Executor executorHm = rbVarXdg.hm();
            if (executorHm == null) {
                executorHm = rbVarXdg.rb();
            }
            if (executorHm != null) {
                executorHm.execute(new com.bytedance.sdk.component.bh.fxn.rb.rb("flush") { // from class: com.bytedance.sdk.component.bh.fxn.kg.hm.3
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.component.bh.fxn.kg.gff.gff gffVar2 = gffVar;
                        if (gffVar2 != null) {
                            gffVar2.gff(2);
                        }
                    }
                });
            }
        }
    }

    public PriorityBlockingQueue<com.bytedance.sdk.component.bh.fxn.hm.fxn> fxn() {
        return this.mvp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int fxn(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar, com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar2) {
        long jFxn;
        long jKg;
        long jKg2;
        long jFxn2;
        if (fxnVar == null) {
            return fxnVar2 == null ? 0 : -1;
        }
        if (fxnVar2 == null) {
            return 1;
        }
        if (fxnVar.rb() == fxnVar2.rb()) {
            if (fxnVar.fxn() != null) {
                jFxn = fxnVar.fxn().fxn();
                jKg = fxnVar.fxn().kg();
            } else {
                jFxn = 0;
                jKg = 0;
            }
            if (fxnVar2.fxn() != null) {
                jFxn2 = fxnVar2.fxn().fxn();
                jKg2 = fxnVar2.fxn().kg();
            } else {
                jKg2 = 0;
                jFxn2 = 0;
            }
            if (jFxn == 0 || jFxn2 == 0) {
                return 0;
            }
            long j = jFxn - jFxn2;
            if (Math.abs(j) > 2147483647L) {
                return 0;
            }
            if (j != 0) {
                return (int) j;
            }
            if (jKg == 0 || jKg2 == 0) {
                return 0;
            }
            return (int) (jKg - jKg2);
        }
        return fxnVar.rb() - fxnVar2.rb();
    }

    public void fxn(Handler handler) {
        this.hie = handler;
    }

    public void fxn(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar, int i) {
        hm();
        rb rbVarXdg = tw.sg().xdg();
        com.bytedance.sdk.component.bh.fxn.kg.gff.gff gffVar = this.jq;
        if (gffVar != null) {
            fxn(rbVarXdg, fxnVar);
            gffVar.fxn(fxnVar, fxnVar.rb() == 4);
        }
    }

    private void fxn(final rb rbVar, com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar) {
        if (rbVar != null) {
            try {
                if (rbVar.sg()) {
                    final long jKg = (fxnVar == null || fxnVar.fxn() == null) ? 0L : fxnVar.fxn().kg();
                    if (jKg == 1) {
                        tw = System.currentTimeMillis();
                    }
                    AtomicLong atomicLongHb = hm.hb();
                    com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(atomicLongHb, 1);
                    if (atomicLongHb.get() == 200) {
                        try {
                            if (Looper.getMainLooper() == Looper.myLooper()) {
                                Executor executorHm = rbVar.hm();
                                if (executorHm == null) {
                                    executorHm = rbVar.rb();
                                }
                                if (executorHm != null) {
                                    executorHm.execute(new com.bytedance.sdk.component.bh.fxn.rb.rb("report") { // from class: com.bytedance.sdk.component.bh.fxn.kg.hm.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            hm.this.fxn(rbVar, jKg);
                                        }
                                    });
                                }
                            } else {
                                fxn(rbVar, jKg);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(rb rbVar, long j) {
        com.bytedance.sdk.component.bh.fxn.kg.gff.gff gffVar = this.jq;
        if (rbVar == null || gffVar == null) {
            return;
        }
        com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn fxnVar = hm;
        gffVar.fxn(rbVar.fxn(fxnVar.kg(j)), true);
        fxnVar.ps();
    }
}
