package com.kwai.network.a;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.n2;
import com.kwai.network.a.wl;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class fm extends nm<a> {

    @Nullable
    public View l;

    @NonNull
    public final FrameLayout m;

    public static final class a extends gl {
        public wl<?> f;
        public List<n2.a> g;
    }

    public fm(@NonNull wl.b<a> bVar) {
        super(bVar);
        this.l = null;
        this.m = new FrameLayout(this.c.g.b);
    }

    @Override // com.kwai.network.a.bl
    @Nullable
    public View a() {
        return this.l;
    }

    @Override // com.kwai.network.a.lm, com.kwai.network.a.xk.c
    public void b(boolean z) {
        super.b(true);
    }

    @Override // com.kwai.network.a.wl
    public void c(@NonNull ViewGroup viewGroup) {
        boolean zA = aa.a((List<?>) ((a) this.c.a).g);
        wl.b<T> bVar = this.c;
        boolean z = bVar.c != null;
        boolean z2 = bVar.i.size() > 0;
        if ((z || zA || z2) && this.l != null) {
            in inVar = (in) ((fn) this.c.h).a(in.class);
            ln lnVar = (ln) ((fn) this.c.h).a(ln.class);
            aa.a(this, this.m, this.l);
            xk xkVar = new xk(this.c.g, inVar);
            if (zA) {
                xkVar.e = new uk(inVar, this.c.g, this);
            }
            if (z) {
                wl.b<T> bVar2 = this.c;
                xkVar.d = new tk(bVar2.c, bVar2.g, inVar, lnVar);
            }
            if (z2) {
                Iterator<jl> it = this.c.i.iterator();
                while (it.hasNext()) {
                    ul ulVar = it.next().a;
                    if (ulVar != null) {
                        xkVar.a(new wk(ulVar, this.c.g, inVar, lnVar));
                    }
                }
            }
            xkVar.a(this.l);
        }
    }

    @Override // com.kwai.network.a.nm, com.kwai.network.a.wl, com.kwai.network.a.bl
    @NonNull
    public View d() {
        FrameLayout frameLayout = this.g;
        return frameLayout == null ? this.m : frameLayout;
    }

    @Override // com.kwai.network.a.lm, com.kwai.network.a.wl
    public void f() {
        wl.b<T> bVar = this.c;
        wl<?> wlVar = ((a) bVar.a).f;
        if (wlVar == null) {
            aa.d((in) ((fn) bVar.h).a(in.class), "key = " + this.c.g.a + " button content null");
            return;
        }
        a(wlVar);
        wlVar.f();
        wlVar.g();
        List<n2.a> list = ((a) this.c.a).g;
        if (aa.a((List<?>) list)) {
            b(list);
        }
    }

    @Override // com.kwai.network.a.wl
    public void h() {
        wl<?> wlVar = ((a) this.c.a).f;
        if (wlVar != null) {
            wlVar.h();
        }
    }

    @Override // com.kwai.network.a.lm
    @NonNull
    public gl k() {
        return new a();
    }

    @Override // com.kwai.network.a.nm
    @NonNull
    public ViewGroup p() {
        return this.m;
    }

    @Override // com.kwai.network.a.nm
    public void q() {
        wl.b<T> bVar = this.c;
        Context context = bVar.g.b;
        boolean zA = aa.a((List<?>) ((a) bVar.a).g);
        wl.b<T> bVar2 = this.c;
        boolean z = bVar2.c != null;
        if (!zA && !z) {
            aa.a((in) ((fn) bVar2.h).a(in.class), "key = " + this.c.g.a + " 没有按压态，也没有点击时间，不需要设置按压层");
            return;
        }
        View view = this.l;
        if (view == null) {
            view = new View(context);
        }
        this.l = view;
        int i = this.c.g.a;
        tl tlVar = this.b;
        aa.a(view, tlVar.a, tlVar.b);
        this.l.setBackground(new ColorDrawable(0));
    }

    @Override // com.kwai.network.a.wl
    public void a(int i, int i2) {
        tl tlVar;
        int iA;
        wl.b<T> bVar = this.c;
        wl<?> wlVar = ((a) bVar.a).f;
        if (wlVar != null) {
            int iB = aa.b(i, bVar.f.h);
            int iB2 = aa.b(i2, this.c.f.g);
            boolean zB = aa.b(this.c.f.f);
            boolean zB2 = aa.b(this.c.f.e);
            if (zB) {
                iB = aa.a(i, this.c.f.f);
            }
            if (zB2) {
                iB2 = aa.a(i2, this.c.f.e);
            }
            wlVar.a(iB, iB2);
            tlVar = this.b;
            tl tlVar2 = wlVar.b;
            tlVar.a = tlVar2.a;
            iA = tlVar2.b;
        } else {
            tl tlVar3 = this.b;
            int i3 = bVar.f.f;
            tlVar3.a = aa.a(i3, i3, i);
            tlVar = this.b;
            int i4 = this.c.f.e;
            iA = aa.a(i4, i4, i2);
        }
        tlVar.b = iA;
    }

    @Override // com.kwai.network.a.lm, com.kwai.network.a.wl
    public void a(@NonNull ViewGroup viewGroup) {
        wl<?> wlVar = ((a) this.c.a).f;
        aa.a(this, viewGroup, this.m);
        if (wlVar != null) {
            wlVar.d(this.m);
        }
    }

    @Override // com.kwai.network.a.lm, com.kwai.network.a.xk.c
    public void a(boolean z) {
        super.a(true);
    }
}
