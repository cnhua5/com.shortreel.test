package com.bytedance.sdk.component.adexpress.hm;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class hm {
    public static void fxn(com.bytedance.sdk.component.tw.tw twVar, int i) {
        if (twVar == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.fxn.fxn.gff gffVarGff = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff();
        ExecutorService executorServiceZu = gffVarGff != null ? gffVarGff.zu() : null;
        if (executorServiceZu == null) {
            com.bytedance.sdk.component.tw.bh.fxn(twVar, i);
        } else {
            twVar.setPriority(i);
            executorServiceZu.execute(twVar);
        }
    }

    public static void kg(com.bytedance.sdk.component.tw.tw twVar, int i) {
        if (twVar == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.fxn.fxn.gff gffVarGff = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff();
        ExecutorService executorServiceRlu = gffVarGff != null ? gffVarGff.rlu() : null;
        if (executorServiceRlu == null) {
            com.bytedance.sdk.component.tw.bh.fxn(twVar);
        } else {
            twVar.setPriority(i);
            executorServiceRlu.execute(twVar);
        }
    }

    public static ScheduledFuture fxn(Runnable runnable, long j, TimeUnit timeUnit) {
        return com.bytedance.sdk.component.tw.bh.bh().schedule(runnable, j, timeUnit);
    }
}
