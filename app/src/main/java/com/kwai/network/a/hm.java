package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.wl;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class hm extends mm<gl> {
    public hm(@NonNull wl.b<gl> bVar) {
        super(bVar);
    }

    @Override // com.kwai.network.a.wl
    public void a(int i, int i2) {
        int i3;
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
        int i4 = ilVar.c;
        int i5 = ilVar.b;
        tlVar.a = i4 + i5;
        int i6 = ilVar.a;
        int i7 = ilVar.d;
        tlVar.b = i6 + i7;
        int i8 = (iB - i4) - i5;
        int i9 = (iB2 - i6) - i7;
        Iterator<wl<?>> it = this.i.a.iterator();
        int i10 = 0;
        int i11 = 0;
        int iMax = 0;
        int i12 = 0;
        while (it.hasNext()) {
            wl<?> next = it.next();
            ll llVar = next.c.f;
            boolean z = zB;
            int i13 = llVar.b;
            if (i13 > 0) {
                i10 += i13;
                llVar.f = -1;
                il ilVar2 = llVar.c;
                i11 += ilVar2.c + ilVar2.b;
                zB = z;
            } else {
                il ilVar3 = llVar.c;
                boolean z2 = zB2;
                next.a(i8 - (ilVar3.c + ilVar3.b), i9 - (ilVar3.a + ilVar3.d));
                tl tlVar2 = next.b;
                int i14 = tlVar2.a;
                il ilVar4 = next.c.f.c;
                int i15 = i14 + ilVar4.c + ilVar4.b;
                i8 -= i15;
                i12 += i15;
                iMax = Math.max(iMax, tlVar2.b + ilVar4.a + ilVar4.d);
                zB = z;
                zB2 = z2;
            }
        }
        boolean z3 = zB;
        boolean z4 = zB2;
        if (i10 > 0) {
            int i16 = i8 - i11;
            Iterator<wl<?>> it2 = this.i.a.iterator();
            while (it2.hasNext()) {
                wl<?> next2 = it2.next();
                ll llVar2 = next2.c.f;
                int i17 = llVar2.b;
                il ilVar5 = llVar2.c;
                int i18 = ilVar5.a + ilVar5.d;
                if (i17 > 0) {
                    float f = ((i16 * 1.0f) * i17) / i10;
                    i3 = i16;
                    next2.a((int) Math.floor(f), i9 - i18);
                    tl tlVar3 = next2.b;
                    int i19 = tlVar3.a;
                    il ilVar6 = next2.c.f.c;
                    i12 += i19 + ilVar6.c + ilVar6.b;
                    iMax = Math.max(iMax, tlVar3.b + ilVar6.a + ilVar6.d);
                } else {
                    i3 = i16;
                }
                i16 = i3;
            }
        }
        if (z3) {
            this.b.a = iB;
        } else {
            tl tlVar4 = this.b;
            int i20 = tlVar4.a + i12;
            tlVar4.a = i20;
            tlVar4.a = aa.a(this.c.f.f, i20, i);
        }
        tl tlVar5 = this.b;
        if (z4) {
            tlVar5.b = iB2;
            return;
        }
        int i21 = tlVar5.b + iMax;
        tlVar5.b = i21;
        tlVar5.b = aa.a(this.c.f.e, i21, i2);
    }

    @Override // com.kwai.network.a.wl
    public void h() {
        il ilVar = this.c.f.d;
        int i = ilVar.c;
        int i2 = ilVar.a;
        int i3 = this.b.a;
        for (wl<?> wlVar : this.h) {
            il ilVar2 = wlVar.c.f.c;
            int i4 = i + ilVar2.c;
            this.k.put(wlVar, new ol(i4, ilVar2.a + i2));
            i = i4 + wlVar.b.a + wlVar.c.f.c.b;
            wlVar.h();
        }
    }

    @Override // com.kwai.network.a.lm
    @NonNull
    public gl k() {
        return new gl();
    }
}
