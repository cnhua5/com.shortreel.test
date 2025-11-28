package com.bytedance.sdk.component.bh.fxn.kg;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.bh.fxn.fxn.rb;
import com.bytedance.sdk.component.bh.fxn.tw;

/* loaded from: classes3.dex */
public class fxn {
    public static boolean bh() {
        rb rbVarHm = tw.sg().hm();
        return (rbVarHm == null || TextUtils.isEmpty(rbVarHm.bh())) ? false : true;
    }

    public static long fxn(int i, Context context) {
        return kg(i, context);
    }

    public static boolean gff() {
        rb rbVarHm = tw.sg().hm();
        return (rbVarHm == null || TextUtils.isEmpty(rbVarHm.hm())) ? false : true;
    }

    public static boolean hm() {
        rb rbVarHm = tw.sg().hm();
        return (rbVarHm == null || TextUtils.isEmpty(rbVarHm.rb())) ? false : true;
    }

    private static long kg(int i, Context context) {
        if (context == null) {
            return i;
        }
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory() / 1048576;
        long jMaxMemory = (runtime.maxMemory() / 1048576) - (runtime.totalMemory() / 1048576);
        if (jMaxMemory <= 0) {
            if (jFreeMemory <= 2) {
                return 1L;
            }
            return jFreeMemory <= 10 ? Math.min(i, 10) : Math.min((jFreeMemory / 2) * 10, i);
        }
        long j = ((jFreeMemory + jMaxMemory) - 10) / 2;
        if (j <= 2) {
            return 1L;
        }
        return j <= 10 ? Math.min(i, 10) : Math.min(j * 10, i);
    }

    public static boolean rb() {
        rb rbVarHm = tw.sg().hm();
        return (rbVarHm == null || TextUtils.isEmpty(rbVarHm.gff())) ? false : true;
    }

    public static boolean fxn() {
        rb rbVarHm = tw.sg().hm();
        return (rbVarHm == null || TextUtils.isEmpty(rbVarHm.fxn())) ? false : true;
    }

    public static boolean kg() {
        rb rbVarHm = tw.sg().hm();
        return (rbVarHm == null || TextUtils.isEmpty(rbVarHm.kg())) ? false : true;
    }
}
