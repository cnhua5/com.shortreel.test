package com.kwai.network.a;

import com.kwai.network.a.jn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class rk implements jn.f {
    public final List<jn.f> a = new ArrayList();

    @Override // com.kwai.network.a.jn.f
    public void a(jn jnVar, int i, int i2) {
        Iterator<jn.f> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(jnVar, i, i2);
        }
    }
}
