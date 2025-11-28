package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;

/* loaded from: classes3.dex */
public class cz {
    public static volatile cz b;
    public Context a;

    public cz(Context context) {
        this.a = context;
    }

    public static cz a(Context context) {
        if (b == null) {
            synchronized (cz.class) {
                try {
                    if (b == null) {
                        b = new cz(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i, final int i2) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cz.1
            @Override // java.lang.Runnable
            public void run() {
                int i3;
                try {
                    h hVarA = h.a(cz.this.a, "re_po_rt");
                    if (hVarA.b(dd.P, 1) == 1) {
                        long jA = dd.a(cz.this.a).a(dd.bj);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jB = hVarA.b(dd.R, 1) * 3600000;
                        long jB2 = hVarA.b(dd.S, 5) * 60000;
                        int iB = hVarA.b(dd.T, 0);
                        if (jA > 0 && jCurrentTimeMillis - jA < WeaponHI.ii * 3600000 && WeaponHI.isList != null) {
                            int hours = new Date(jCurrentTimeMillis).getHours();
                            if (WeaponHI.isList.contains("" + hours)) {
                                return;
                            }
                        }
                        long j = jCurrentTimeMillis - jA;
                        if (j >= jB || (((i3 = i) == 100 && iB == 1) || i3 == 106 || (i3 != 100 && i3 > 0 && j >= jB2))) {
                            cn.a(cz.this.a, new cj(cz.this.a, i, i2).a(ci.d), ci.d, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
