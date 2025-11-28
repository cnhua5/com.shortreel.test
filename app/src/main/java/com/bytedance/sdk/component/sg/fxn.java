package com.bytedance.sdk.component.sg;

import android.os.Bundle;
import com.bytedance.sdk.component.kg.fxn.dgx;
import com.bytedance.sdk.component.kg.fxn.fxn.fxn.rb;
import com.bytedance.sdk.component.kg.fxn.tw;
import com.bytedance.sdk.component.sg.gff.gff;
import com.bytedance.sdk.component.sg.kg.hm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class fxn {
    private static rb fxn;
    private dgx kg;

    /* renamed from: com.bytedance.sdk.component.sg.fxn$fxn */
    public static final class C0164fxn {
        private Bundle bh;
        private Set<String> rb;
        final List<tw> hm = new ArrayList();
        int fxn = 10000;
        int kg = 10000;
        int gff = 10000;

        public C0164fxn fxn(boolean z) {
            return this;
        }

        public C0164fxn gff(long j, TimeUnit timeUnit) {
            this.gff = fxn("timeout", j, timeUnit);
            return this;
        }

        public C0164fxn kg(long j, TimeUnit timeUnit) {
            this.kg = fxn("timeout", j, timeUnit);
            return this;
        }

        public C0164fxn fxn(long j, TimeUnit timeUnit) {
            this.fxn = fxn("timeout", j, timeUnit);
            return this;
        }

        public C0164fxn fxn(tw twVar) {
            this.hm.add(twVar);
            return this;
        }

        private static int fxn(String str, long j, TimeUnit timeUnit) {
            if (j < 0) {
                throw new IllegalArgumentException(str + " < 0");
            }
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis > 2147483647L) {
                    throw new IllegalArgumentException(str + " too large.");
                }
                if (millis != 0 || j <= 0) {
                    return (int) millis;
                }
                throw new IllegalArgumentException(str + " too small.");
            }
            throw new NullPointerException("unit == null");
        }

        public fxn fxn() {
            return new fxn(this);
        }
    }

    public /* synthetic */ fxn(C0164fxn c0164fxn, AnonymousClass1 anonymousClass1) {
        this(c0164fxn);
    }

    public static void fxn() {
        gff.fxn(gff.fxn.DEBUG);
    }

    public static boolean rb() {
        rb rbVar = fxn;
        if (rbVar == null) {
            return false;
        }
        return rbVar.fxn();
    }

    public dgx bh() {
        return this.kg;
    }

    public com.bytedance.sdk.component.sg.kg.kg gff() {
        return new com.bytedance.sdk.component.sg.kg.kg(this.kg);
    }

    public com.bytedance.sdk.component.sg.kg.fxn hm() {
        return new com.bytedance.sdk.component.sg.kg.fxn(this.kg);
    }

    public hm kg() {
        return new hm(this.kg);
    }

    private fxn(C0164fxn c0164fxn) {
        dgx.fxn fxnVar = new dgx.fxn();
        long j = c0164fxn.fxn;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        dgx.fxn fxnVarKg = fxnVar.fxn(j, timeUnit).gff(c0164fxn.gff, timeUnit).kg(c0164fxn.kg, timeUnit);
        List<tw> list = c0164fxn.hm;
        if (list != null && list.size() > 0) {
            Iterator<tw> it = c0164fxn.hm.iterator();
            while (it.hasNext()) {
                fxnVarKg.fxn(it.next());
            }
        }
        if (c0164fxn.bh != null) {
            Bundle unused = c0164fxn.bh;
        }
        Set unused2 = c0164fxn.rb;
        this.kg = fxnVarKg.fxn();
    }

    public static void fxn(rb rbVar) {
        fxn = rbVar;
    }
}
