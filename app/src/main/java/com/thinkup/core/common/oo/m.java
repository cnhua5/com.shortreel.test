package com.thinkup.core.common.oo;

import android.content.Context;

/* loaded from: classes7.dex */
public final class m extends o {
    protected static volatile o n;

    private m(Context context) {
        super(context);
        this.m = 2;
    }

    public static o o(Context context) {
        if (n == null) {
            synchronized (o.class) {
                try {
                    if (n == null) {
                        n = new m(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }
}
