package com.bytedance.sdk.openadsdk.core.tw;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.bh;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes4.dex */
public class fxn {
    private static volatile fxn fxn;
    private static volatile long gff;
    private static volatile boolean kg;
    private Handler rb;
    private final Queue<C0208fxn> hm = new LinkedList();
    private final bh bh = rmu.hm();

    /* renamed from: com.bytedance.sdk.openadsdk.core.tw.fxn$fxn, reason: collision with other inner class name */
    public static class C0208fxn {
        private final long fxn;
        private final String kg;

        private C0208fxn(long j, String str) {
            this.fxn = j;
            this.kg = str;
        }
    }

    private fxn() {
    }

    private synchronized boolean kg(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iUms = this.bh.ums();
        long jDx = this.bh.dx();
        if (this.hm.size() <= 0 || this.hm.size() < iUms) {
            this.hm.offer(new C0208fxn(jCurrentTimeMillis, str));
        } else {
            long jAbs = Math.abs(jCurrentTimeMillis - this.hm.peek().fxn);
            if (jAbs <= jDx) {
                kg(jDx - jAbs);
                return true;
            }
            this.hm.poll();
            this.hm.offer(new C0208fxn(jCurrentTimeMillis, str));
        }
        return false;
    }

    public synchronized String gff() {
        String str;
        try {
            HashMap map = new HashMap();
            for (C0208fxn c0208fxn : this.hm) {
                if (map.containsKey(c0208fxn.kg)) {
                    map.put(c0208fxn.kg, Integer.valueOf(((Integer) map.get(c0208fxn.kg)).intValue() + 1));
                } else {
                    map.put(c0208fxn.kg, 1);
                }
            }
            str = "";
            int i = Integer.MIN_VALUE;
            for (String str2 : map.keySet()) {
                int iIntValue = ((Integer) map.get(str2)).intValue();
                if (i < iIntValue) {
                    str = str2;
                    i = iIntValue;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    public static fxn fxn() {
        if (fxn == null) {
            synchronized (fxn.class) {
                try {
                    if (fxn == null) {
                        fxn = new fxn();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public synchronized boolean fxn(String str) {
        try {
            if (kg(str)) {
                fxn(true);
                fxn(gff);
            } else {
                fxn(false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return kg;
    }

    private synchronized void fxn(long j) {
        try {
            if (this.rb == null) {
                this.rb = new Handler(Looper.getMainLooper());
            }
            this.rb.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.tw.fxn.1
                @Override // java.lang.Runnable
                public void run() {
                    fxn.this.fxn(false);
                }
            }, j);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean kg() {
        return kg;
    }

    private synchronized void kg(long j) {
        gff = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void fxn(boolean z) {
        kg = z;
    }
}
