package com.kwai.network.a;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class kg<V, O> implements jg<V, O> {
    public final List<fi<V>> a;

    public kg(V v) {
        this(Collections.singletonList(new fi(v)));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.a.toArray()));
        }
        return sb.toString();
    }

    public kg(List<fi<V>> list) {
        this.a = list;
    }
}
