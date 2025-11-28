package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;

/* loaded from: classes3.dex */
public class db {
    public static volatile db b;
    public Context a;

    public db(Context context) {
        this.a = context;
    }

    public static db a(Context context) {
        if (b == null) {
            synchronized (db.class) {
                try {
                    if (b == null) {
                        b = new db(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.db.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (h.a(db.this.a, "re_po_rt").b(dd.aC, 1) == 1) {
                        long jA = dd.a(db.this.a).a();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jB = r0.b(dd.aE, 8) * 3600000;
                        if (jA > 0 && jCurrentTimeMillis - jA < WeaponHI.ii * 3600000 && WeaponHI.isList != null) {
                            int hours = new Date(jCurrentTimeMillis).getHours();
                            if (WeaponHI.isList.contains("" + hours)) {
                                return;
                            }
                        }
                        if (jCurrentTimeMillis - jA >= jB || i == 106) {
                            cn.a(db.this.a, new cl(db.this.a, i).a(ci.c), ci.c, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
