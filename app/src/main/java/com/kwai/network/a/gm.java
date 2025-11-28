package com.kwai.network.a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.annotation.NonNull;
import com.kwai.network.a.wl;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class gm extends nm<rl> {

    @NonNull
    public final HorizontalScrollView l;

    @NonNull
    public final FrameLayout m;

    public gm(@NonNull wl.b<rl> bVar) {
        super(bVar);
        this.l = new HorizontalScrollView(this.c.g.b);
        this.m = new FrameLayout(this.c.g.b);
    }

    @Override // com.kwai.network.a.lm, com.kwai.network.a.wl
    public void a(@NonNull ViewGroup viewGroup) {
        aa.a(this, this.l, this.m);
        aa.a(this, viewGroup, this.l);
        super.a(viewGroup);
    }

    @Override // com.kwai.network.a.nm, com.kwai.network.a.wl, com.kwai.network.a.bl
    @NonNull
    public View d() {
        FrameLayout frameLayout = this.g;
        return frameLayout == null ? this.l : frameLayout;
    }

    @Override // com.kwai.network.a.wl
    public void h() {
        int i = 0;
        for (wl<?> wlVar : this.h) {
            il ilVar = wlVar.c.f.c;
            int i2 = i + ilVar.c;
            this.k.put(wlVar, new ol(i2, ilVar.a));
            i = i2 + wlVar.b.a + wlVar.c.f.c.b;
            wlVar.h();
        }
    }

    @Override // com.kwai.network.a.lm
    @NonNull
    public gl k() {
        return new rl();
    }

    @Override // com.kwai.network.a.nm, com.kwai.network.a.lm
    @NonNull
    public ViewGroup l() {
        return this.m;
    }

    @Override // com.kwai.network.a.lm
    public void n() {
        this.l.setHorizontalScrollBarEnabled(((rl) this.c.a).f);
    }

    @Override // com.kwai.network.a.lm
    public void o() {
        aa.a(this.l, this.c.f.d);
    }

    @Override // com.kwai.network.a.nm
    @NonNull
    public ViewGroup p() {
        return this.l;
    }

    @Override // com.kwai.network.a.nm
    public void q() {
        aa.b((View) this.m);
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
        tlVar.a = ilVar.c + ilVar.b;
        int i3 = ilVar.a;
        int i4 = ilVar.d;
        tlVar.b = i3 + i4;
        int i5 = (iB2 - i3) - i4;
        Iterator<wl<?>> it = this.i.a.iterator();
        int iMax = 0;
        int i6 = 0;
        while (it.hasNext()) {
            wl<?> next = it.next();
            il ilVar2 = next.c.f.c;
            next.a(Integer.MAX_VALUE, i5 - (ilVar2.a + ilVar2.d));
            tl tlVar2 = next.b;
            int i7 = tlVar2.a;
            il ilVar3 = next.c.f.c;
            i6 += i7 + ilVar3.c + ilVar3.b;
            iMax = Math.max(iMax, tlVar2.b + ilVar3.a + ilVar3.d);
        }
        if (zB) {
            this.b.a = iB;
        } else {
            tl tlVar3 = this.b;
            int i8 = tlVar3.a + i6;
            tlVar3.a = i8;
            tlVar3.a = aa.a(this.c.f.f, i8, i);
        }
        tl tlVar4 = this.b;
        if (zB2) {
            tlVar4.b = iB2;
            return;
        }
        int i9 = tlVar4.b + iMax;
        tlVar4.b = i9;
        tlVar4.b = aa.a(this.c.f.e, i9, i2);
    }
}
