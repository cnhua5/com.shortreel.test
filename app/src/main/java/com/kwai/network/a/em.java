package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.wl;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public class em extends mm<gl> {
    public em(@NonNull wl.b<gl> bVar) {
        super(bVar);
    }

    @Override // com.kwai.network.a.wl
    public void a(int i, int i2) {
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
        tl tlVar = this.b;
        il ilVar = this.c.f.d;
        int i3 = ilVar.c;
        int i4 = ilVar.b;
        tlVar.a = i3 + i4;
        int i5 = ilVar.a;
        int i6 = ilVar.d;
        tlVar.b = i5 + i6;
        int i7 = (iB - i3) - i4;
        int i8 = (iB2 - i5) - i6;
        Iterator<wl<?>> it = this.i.a.iterator();
        int iMax = 0;
        int iMax2 = 0;
        while (it.hasNext()) {
            wl<?> next = it.next();
            il ilVar2 = next.c.f.c;
            next.a(i7 - (ilVar2.c + ilVar2.b), i8 - (ilVar2.a + ilVar2.d));
            int i9 = next.b.a;
            il ilVar3 = next.c.f.c;
            iMax2 = Math.max(iMax2, i9 + ilVar3.c + ilVar3.b);
            int i10 = next.b.b;
            il ilVar4 = next.c.f.c;
            iMax = Math.max(iMax, i10 + ilVar4.a + ilVar4.d);
        }
        if (zB) {
            this.b.a = iB;
        } else {
            tl tlVar2 = this.b;
            int i11 = tlVar2.a + iMax2;
            tlVar2.a = i11;
            tlVar2.a = aa.a(this.c.f.f, i11, i);
        }
        tl tlVar3 = this.b;
        if (zB2) {
            tlVar3.b = iB2;
            return;
        }
        int i12 = tlVar3.b + iMax;
        tlVar3.b = i12;
        tlVar3.b = aa.a(this.c.f.e, i12, i2);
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
