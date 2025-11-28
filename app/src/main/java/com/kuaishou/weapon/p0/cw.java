package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;

/* loaded from: classes3.dex */
public class cw {
    public static volatile cw b;
    public Context a;

    public cw(Context context) {
        this.a = context;
    }

    public static cw a(Context context) {
        if (b == null) {
            synchronized (cw.class) {
                try {
                    if (b == null) {
                        b = new cw(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        try {
            h hVarA = h.a(this.a, "re_po_rt");
            final boolean zE = hVarA.e("a1_p_s_p_s");
            final boolean zE2 = hVarA.e("a1_p_s_p_s_c_b");
            if ((zE || zE2) && WeaponHI.as) {
                n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cw.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int i2;
                        try {
                            h hVarA2 = h.a(cw.this.a, "re_po_rt");
                            if (hVarA2.b(dd.o, 0) == 1) {
                                if (zE || zE2) {
                                    long jA = dd.a(cw.this.a).a(dd.bi);
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    long jB = hVarA2.b(dd.p, 8) * 3600000;
                                    int iB = hVarA2.b(dd.q, 0);
                                    if (jA > 0 && jCurrentTimeMillis - jA < WeaponHI.ii * 3600000 && WeaponHI.isList != null) {
                                        int hours = new Date(jCurrentTimeMillis).getHours();
                                        if (WeaponHI.isList.contains("" + hours)) {
                                            return;
                                        }
                                    }
                                    if (jCurrentTimeMillis - jA >= jB || (((i2 = i) == 100 && iB == 1) || i2 == 106)) {
                                        cn.a(cw.this.a, new cg(cw.this.a, i).a(ci.e), ci.e, true, true);
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }
}
