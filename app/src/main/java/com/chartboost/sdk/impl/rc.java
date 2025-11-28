package com.chartboost.sdk.impl;

import android.content.Context;

/* loaded from: classes4.dex */
public class rc {
    public boolean a;

    public String a() {
        return "1.5.3-Chartboost";
    }

    public final void b(Context context) {
        ld.a(context, "Application Context cannot be null");
    }

    public void c() {
        ld.a();
        bc.a().d();
    }

    public void a(Context context) {
        b(context);
        if (b()) {
            return;
        }
        a(true);
        pd.c().a(context);
        lc.g().a(context);
        ec.a(context);
        vc.a(context);
        ed.a(context);
        md.b().a(context);
        bc.a().a(context);
        qd.b().a(context);
    }

    public boolean b() {
        return this.a;
    }

    public void a(boolean z) {
        this.a = z;
    }
}
