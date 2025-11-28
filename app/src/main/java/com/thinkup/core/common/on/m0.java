package com.thinkup.core.common.on;

import com.thinkup.core.common.on.o0nm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class m0 {
    protected o m;
    protected boolean n;
    protected List<o> o;

    public final o m() {
        List<o> list = this.o;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.o.get(r0.size() - 1);
    }

    public final boolean n() {
        return this.n;
    }

    public final o o() {
        List<o> list = this.o;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.o.get(0);
    }

    public final int o0() {
        List<o> list = this.o;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final List<o0nm.o> om() {
        List<o> list = this.o;
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<o> it = this.o.iterator();
        while (it.hasNext()) {
            o0mm unitGroupInfo = it.next().oo().getUnitGroupInfo();
            arrayList.add(new o0nm.o(unitGroupInfo, unitGroupInfo.n0o()));
        }
        return arrayList;
    }

    public final o oo() {
        return this.m;
    }
}
