package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;

/* loaded from: classes3.dex */
public class cv {
    public static volatile cv b;
    public Context a;

    public cv(Context context) {
        this.a = context;
    }

    public static cv a(Context context) {
        if (b == null) {
            synchronized (cv.class) {
                try {
                    if (b == null) {
                        b = new cv(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cv.1
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                try {
                    h hVarA = h.a(cv.this.a, "re_po_rt");
                    if (hVarA.b(dd.y, 0) == 1) {
                        long jA = dd.a(cv.this.a).a(dd.bh);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jB = hVarA.b(dd.z, 8) * 3600000;
                        int iB = hVarA.b(dd.q, 0);
                        if (jA > 0 && jCurrentTimeMillis - jA < WeaponHI.ii * 3600000 && WeaponHI.isList != null) {
                            int hours = new Date(jCurrentTimeMillis).getHours();
                            if (WeaponHI.isList.contains("" + hours)) {
                                return;
                            }
                        }
                        if (jCurrentTimeMillis - jA >= jB || (i2 = i) == 106 || (i2 == 100 && iB == 1)) {
                            cn.a(cv.this.a, new cf(cv.this.a, i).a(ci.a), ci.a, false, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
