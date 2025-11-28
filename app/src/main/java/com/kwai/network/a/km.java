package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.wl;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class km extends mm<gl> {
    public km(@NonNull wl.b<gl> bVar) {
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
        int i9 = 0;
        int i10 = 0;
        int iMax = 0;
        int i11 = 0;
        while (it.hasNext()) {
            wl<?> next = it.next();
            ll llVar = next.c.f;
            boolean z = zB;
            int i12 = llVar.b;
            if (i12 > 0) {
                i9 += i12;
                llVar.e = -1;
                il ilVar2 = llVar.c;
                i10 += ilVar2.a + ilVar2.d;
                zB = z;
            } else {
                il ilVar3 = llVar.c;
                boolean z2 = zB2;
                next.a(i7 - (ilVar3.c + ilVar3.b), i8 - (ilVar3.a + ilVar3.d));
                tl tlVar2 = next.b;
                int i13 = tlVar2.b;
                il ilVar4 = next.c.f.c;
                int i14 = i13 + ilVar4.a + ilVar4.d;
                i8 -= i14;
                i11 += i14;
                iMax = Math.max(iMax, tlVar2.a + ilVar4.c + ilVar4.b);
                zB = z;
                zB2 = z2;
            }
        }
        boolean z3 = zB;
        boolean z4 = zB2;
        if (i9 > 0) {
            int i15 = i8 - i10;
            Iterator<wl<?>> it2 = this.i.a.iterator();
            while (it2.hasNext()) {
                wl<?> next2 = it2.next();
                ll llVar2 = next2.c.f;
                int i16 = llVar2.b;
                il ilVar5 = llVar2.c;
                int i17 = ilVar5.c + ilVar5.b;
                if (i16 > 0) {
                    next2.a(i7 - i17, (int) Math.floor(((i15 * 1.0f) * i16) / i9));
                    tl tlVar3 = next2.b;
                    int i18 = tlVar3.b;
                    il ilVar6 = next2.c.f.c;
                    i11 += i18 + ilVar6.a + ilVar6.d;
                    iMax = Math.max(iMax, tlVar3.a + ilVar6.c + ilVar6.b);
                }
            }
        }
        if (z3) {
            this.b.a = iB;
        } else {
            tl tlVar4 = this.b;
            int i19 = tlVar4.a + iMax;
            tlVar4.a = i19;
            tlVar4.a = aa.a(this.c.f.f, i19, i);
        }
        tl tlVar5 = this.b;
        if (z4) {
            tlVar5.b = iB2;
            return;
        }
        int i20 = tlVar5.b + i11;
        tlVar5.b = i20;
        tlVar5.b = aa.a(this.c.f.e, i20, i2);
    }

    @Override // com.kwai.network.a.wl
    public void h() {
        il ilVar = this.c.f.d;
        int i = ilVar.c;
        int i2 = ilVar.a;
        int i3 = this.b.b;
        for (wl<?> wlVar : this.h) {
            il ilVar2 = wlVar.c.f.c;
            int i4 = i2 + ilVar2.a;
            this.k.put(wlVar, new ol(ilVar2.c + i, i4));
            i2 = i4 + wlVar.b.b + wlVar.c.f.c.d;
            wlVar.h();
        }
    }

    @Override // com.kwai.network.a.lm
    @NonNull
    public gl k() {
        return new gl();
    }
}
