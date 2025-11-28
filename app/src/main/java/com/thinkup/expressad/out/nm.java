package com.thinkup.expressad.out;

import android.content.Context;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class nm {
    protected Context m;
    protected Map<String, Object> o;

    public nm() {
    }

    public abstract void m();

    public abstract boolean o();

    private nm(Map<String, Object> map, Context context) {
        this.o = map;
        this.m = context;
    }
}
