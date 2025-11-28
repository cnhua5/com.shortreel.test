package com.kwai.network.a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.kwai.network.a.wl;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class jm extends nm<rl> {

    @NonNull
    public final ScrollView l;

    @NonNull
    public final FrameLayout m;

    public jm(@NonNull wl.b<rl> bVar) {
        super(bVar);
        this.l = new ScrollView(this.c.g.b);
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
            int i2 = i + ilVar.a;
            this.k.put(wlVar, new ol(ilVar.c, i2));
            i = i2 + wlVar.b.b + wlVar.c.f.c.d;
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
        this.l.setVerticalScrollBarEnabled(((rl) this.c.a).f);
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
        int i3 = ilVar.c;
        int i4 = ilVar.b;
        tlVar.a = i3 + i4;
        tlVar.b = ilVar.a + ilVar.d;
        int i5 = (iB - i3) - i4;
        Iterator<wl<?>> it = this.i.a.iterator();
        int iMax = 0;
        int i6 = 0;
        while (it.hasNext()) {
            wl<?> next = it.next();
            il ilVar2 = next.c.f.c;
            next.a(i5 - (ilVar2.c + ilVar2.b), Integer.MAX_VALUE);
            tl tlVar2 = next.b;
            int i7 = tlVar2.b;
            il ilVar3 = next.c.f.c;
            i6 += i7 + ilVar3.a + ilVar3.d;
            iMax = Math.max(iMax, tlVar2.a + ilVar3.c + ilVar3.b);
        }
        if (zB) {
            this.b.a = iB;
        } else {
            tl tlVar3 = this.b;
            int i8 = tlVar3.a + iMax;
            tlVar3.a = i8;
            tlVar3.a = aa.a(this.c.f.f, i8, i);
        }
        tl tlVar4 = this.b;
        if (zB2) {
            tlVar4.b = iB2;
        } else {
            int i9 = tlVar4.b + i6;
            tlVar4.b = i9;
            tlVar4.b = aa.a(this.c.f.e, i9, i2);
        }
        ScrollView scrollView = this.l;
        tl tlVar5 = this.b;
        aa.a(scrollView, tlVar5.a, tlVar5.b);
    }
}
