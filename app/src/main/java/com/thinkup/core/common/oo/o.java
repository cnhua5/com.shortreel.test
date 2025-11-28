package com.thinkup.core.common.oo;

import android.content.Context;
import com.thinkup.core.common.o0.nn;
import com.thinkup.core.common.o0.oo;
import com.thinkup.core.common.on.non;
import java.util.List;

/* loaded from: classes7.dex */
public class o {
    protected int m;
    nn o;

    public o(Context context) {
        this.o = nn.o(oo.o(context));
    }

    public final void o(String str, int i, int i2) {
        this.o.o(this.m, str, i, i2);
    }

    public final void o(String str, long j) {
        this.o.o(this.m, str, j);
    }

    public final void o(String str, String str2) {
        this.o.o(str, this.m, str2);
    }

    private List<non> o() {
        return this.o.o(this.m);
    }

    public final List<non> o(List<String> list) {
        return this.o.o(list, this.m);
    }
}
