package com.bytedance.sdk.openadsdk.dx;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class kg {
    private ScheduledExecutorService fxn = null;
    private long gff = 0;
    private int hm;
    private tw kg;
    private fxn rb;

    /* renamed from: com.bytedance.sdk.openadsdk.dx.kg$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            System.currentTimeMillis();
            long unused = kg.this.gff;
            if (System.currentTimeMillis() - kg.this.gff > kg.this.hm) {
                kg.this.fxn.shutdown();
                if (kg.this.kg != null) {
                    kg.this.kg.kg(0, "Automatic detection of stuck");
                }
                if (kg.this.rb != null) {
                    fxn unused2 = kg.this.rb;
                }
            }
        }
    }

    public interface fxn {
    }

    public kg(tw twVar, int i) {
        this.kg = twVar;
        this.hm = i;
    }

    public void fxn(long j) {
        this.gff = j;
    }

    public boolean kg() {
        ScheduledExecutorService scheduledExecutorService = this.fxn;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public void fxn(int i) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.fxn = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dx.kg.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                long unused = kg.this.gff;
                if (System.currentTimeMillis() - kg.this.gff > kg.this.hm) {
                    kg.this.fxn.shutdown();
                    if (kg.this.kg != null) {
                        kg.this.kg.kg(0, "Automatic detection of stuck");
                    }
                    if (kg.this.rb != null) {
                        fxn unused2 = kg.this.rb;
                    }
                }
            }
        }, 0L, i, TimeUnit.MILLISECONDS);
    }

    public void fxn() {
        ScheduledExecutorService scheduledExecutorService = this.fxn;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }
}
