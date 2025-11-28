package com.chartboost.sdk.impl;

import android.view.View;
import androidx.annotation.Nullable;

/* loaded from: classes4.dex */
public class fd {
    public final hc a;
    public final String b;
    public final h5 c;
    public final String d;

    public fd(View view, h5 h5Var, @Nullable String str) {
        this.a = new hc(view);
        this.b = view.getClass().getCanonicalName();
        this.c = h5Var;
        this.d = str;
    }

    public String a() {
        return this.d;
    }

    public h5 b() {
        return this.c;
    }

    public hc c() {
        return this.a;
    }

    public String d() {
        return this.b;
    }
}
