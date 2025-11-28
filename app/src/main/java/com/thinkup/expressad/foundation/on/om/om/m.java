package com.thinkup.expressad.foundation.on.om.om;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class m {
    private final List<com.thinkup.expressad.foundation.on.om.n.n> m;
    private final InputStream n;
    private final int o;

    public m(int i, List<com.thinkup.expressad.foundation.on.om.n.n> list) {
        this(i, list, null);
    }

    public final List<com.thinkup.expressad.foundation.on.om.n.n> m() {
        return Collections.unmodifiableList(this.m);
    }

    public final InputStream n() {
        return this.n;
    }

    public final int o() {
        return this.o;
    }

    public m(int i, List<com.thinkup.expressad.foundation.on.om.n.n> list, InputStream inputStream) {
        this.o = i;
        this.m = list;
        this.n = inputStream;
    }
}
