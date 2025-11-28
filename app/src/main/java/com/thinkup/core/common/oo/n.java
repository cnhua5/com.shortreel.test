package com.thinkup.core.common.oo;

import android.content.Context;

/* loaded from: classes7.dex */
public class n extends o {
    private static volatile n n;

    private n(Context context) {
        super(context);
        this.m = 1;
    }

    public static n o(Context context) {
        if (n == null) {
            synchronized (n.class) {
                try {
                    if (n == null) {
                        n = new n(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }
}
