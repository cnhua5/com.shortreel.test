package com.thinkup.basead.exoplayer.o0;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes7.dex */
public final class nn extends Exception {
    public static final int m = 2;
    public static final int o = 1;
    public final int n;

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    private nn(int i) {
        this.n = i;
    }

    public nn(Exception exc) {
        super(exc);
        this.n = 2;
    }
}
