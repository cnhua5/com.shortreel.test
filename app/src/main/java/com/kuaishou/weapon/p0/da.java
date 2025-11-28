package com.kuaishou.weapon.p0;

import android.content.Context;

/* loaded from: classes3.dex */
public class da {
    public static volatile da b;
    public Context a;

    public da(Context context) {
        this.a = context;
    }

    public static da a(Context context) {
        if (b == null) {
            synchronized (da.class) {
                try {
                    if (b == null) {
                        b = new da(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.da.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    h.a(da.this.a, "re_po_rt").b(dd.ap, 1);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
