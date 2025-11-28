package com.kuaishou.weapon.p0;

import android.content.Context;

/* loaded from: classes3.dex */
public class dc {
    public static volatile dc b;
    public Context a;

    public dc(Context context) {
        this.a = context;
    }

    public static dc a(Context context) {
        if (b == null) {
            synchronized (dc.class) {
                try {
                    if (b == null) {
                        b = new dc(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.dc.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (h.a(dc.this.a, "re_po_rt").b(dd.B, 0) == 1) {
                        long jA = dd.a(dc.this.a).a(dd.bn);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - jA >= r1.b(dd.E, 2) * 3600000 || i == 106) {
                            try {
                                String strA = new cm(dc.this.a).a(ci.i);
                                int iIntValue = Integer.valueOf(ci.i).intValue();
                                if (strA != null && strA.length() > 10) {
                                    new ba(dc.this.a, strA, iIntValue).a("1000");
                                }
                            } catch (Throwable unused) {
                            }
                            dd.a(dc.this.a).a(dd.bn, jCurrentTimeMillis);
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        });
    }
}
