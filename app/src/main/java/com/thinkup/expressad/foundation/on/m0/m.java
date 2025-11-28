package com.thinkup.expressad.foundation.on.m0;

import android.content.Context;
import java.util.WeakHashMap;

/* loaded from: classes7.dex */
public class m {
    private static WeakHashMap<Context, n> m = new WeakHashMap<>();
    private static final String o = "m";
    private n n;
    private Context o0;

    private m(Context context) {
        this.o0 = context;
        if (m.get(context) != null) {
            this.n = m.get(this.o0);
            return;
        }
        n nVar = new n(this.o0, 5);
        this.n = nVar;
        m.put(this.o0, nVar);
    }

    private void o(o oVar) {
        this.n.o(oVar);
    }
}
