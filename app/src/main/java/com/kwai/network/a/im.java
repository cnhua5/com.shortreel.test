package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.wl;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public class im extends mm<gl> {
    public im(@NonNull wl.b<gl> bVar) {
        super(bVar);
    }

    @Override // com.kwai.network.a.wl
    public void a(int i, int i2) {
        if (this.h.size() > 1) {
            aa.d((in) ((fn) this.c.h).a(in.class), "key = " + this.c.g.a + " SquareLayoutRender can only have one child");
            wl<?> wlVarRemove = this.h.remove(0);
            this.h.clear();
            this.h.add(wlVarRemove);
        }
        int iB = aa.b(i, this.c.f.h);
        int iB2 = aa.b(i2, this.c.f.g);
        boolean zB = aa.b(this.c.f.f);
        boolean zB2 = aa.b(this.c.f.e);
        if (zB) {
            iB = aa.a(i, this.c.f.f);
        }
        if (zB2) {
            iB2 = aa.a(i2, this.c.f.e);
        }
        int iA = aa.a(iB, iB2);
        tl tlVar = this.b;
        tlVar.a = iA;
        tlVar.b = iA;
        il ilVar = this.c.f.d;
        int i3 = (iA - ilVar.c) - ilVar.b;
        int i4 = (iA - ilVar.a) - ilVar.d;
        Iterator<wl<?>> it = this.i.a.iterator();
        while (it.hasNext()) {
            wl<?> next = it.next();
            ll llVar = next.c.f;
            il ilVar2 = llVar.c;
            int i5 = ilVar2.c + ilVar2.b;
            int i6 = ilVar2.a + ilVar2.d;
            llVar.f = -1;
            llVar.e = -1;
            next.a(i3 - i5, i4 - i6);
        }
    }

    @Override // com.kwai.network.a.wl
    public void h() {
        il ilVar = this.c.f.d;
        int i = ilVar.c;
        int i2 = ilVar.a;
        for (wl<?> wlVar : this.h) {
            Map<wl<?>, ol> map = this.k;
            il ilVar2 = wlVar.c.f.c;
            map.put(wlVar, new ol(ilVar2.c + i, ilVar2.a + i2));
            wlVar.h();
        }
    }

    @Override // com.kwai.network.a.lm
    @NonNull
    public gl k() {
        return new gl();
    }
}
