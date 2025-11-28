package com.thinkup.core.common.no.m;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class mn {
    final com.thinkup.core.common.no.m.o.m.om o;

    public mn() {
        this(5, TimeUnit.MINUTES);
    }

    private int m() {
        return this.o.m();
    }

    private void n() throws IOException {
        this.o.n();
    }

    private int o() {
        return this.o.o();
    }

    public mn(int i, TimeUnit timeUnit) {
        this.o = new com.thinkup.core.common.no.m.o.m.om(i, timeUnit);
    }
}
