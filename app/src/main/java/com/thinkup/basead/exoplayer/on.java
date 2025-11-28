package com.thinkup.basead.exoplayer;

import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes7.dex */
public final class on extends Exception {
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 0;
    public final int o0;
    public final int oo;

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    private on(int i, String str, Throwable th, int i2) {
        super(str, th);
        this.o0 = i;
        this.oo = i2;
    }

    private Exception m() {
        com.thinkup.basead.exoplayer.mn.o.m(this.o0 == 1);
        return (Exception) getCause();
    }

    private RuntimeException n() {
        com.thinkup.basead.exoplayer.mn.o.m(this.o0 == 2);
        return (RuntimeException) getCause();
    }

    public static on o(Exception exc, int i) {
        return new on(1, null, exc, i);
    }

    public static on o(IOException iOException) {
        return new on(0, null, iOException, -1);
    }

    public static on o(RuntimeException runtimeException) {
        return new on(2, null, runtimeException, -1);
    }

    private IOException o() {
        com.thinkup.basead.exoplayer.mn.o.m(this.o0 == 0);
        return (IOException) getCause();
    }
}
