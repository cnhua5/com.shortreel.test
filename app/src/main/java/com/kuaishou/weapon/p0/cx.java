package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;

/* loaded from: classes3.dex */
public class cx {
    public static volatile cx b;
    public Context a;

    public cx(Context context) {
        this.a = context;
    }

    public static cx a(Context context) {
        if (b == null) {
            synchronized (cx.class) {
                try {
                    if (b == null) {
                        b = new cx(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cx.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (h.a(cx.this.a, "re_po_rt").b(dd.G, 1) == 1) {
                        long jA = dd.a(cx.this.a).a(dd.bm);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jB = r0.b(dd.I, 12) * 3600000;
                        if (jA > 0 && jCurrentTimeMillis - jA < WeaponHI.ii * 3600000 && WeaponHI.isList != null) {
                            int hours = new Date(jCurrentTimeMillis).getHours();
                            if (WeaponHI.isList.contains("" + hours)) {
                                return;
                            }
                        }
                        if (jCurrentTimeMillis - jA >= jB || i == 106) {
                            cn.a(cx.this.a, new ch(cx.this.a).a(ci.h), ci.h, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
