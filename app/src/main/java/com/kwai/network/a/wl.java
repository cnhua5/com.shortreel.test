package com.kwai.network.a;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.bl;
import com.kwai.network.a.gl;
import com.kwai.network.a.n2;
import com.kwai.network.a.xk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class wl<T extends gl> implements xk.c, bl {

    @NonNull
    public final b<T> c;

    @NonNull
    public final Rect a = new Rect();

    @NonNull
    public final tl b = new tl();

    @Nullable
    public lm<?> d = null;

    @Nullable
    public bl.a e = null;

    @Nullable
    public qn f = null;
    public FrameLayout g = null;

    public class a implements bl.a {
        public a() {
        }

        @Override // com.kwai.network.a.bl.a
        @NonNull
        public tl a() {
            wl wlVar = wl.this;
            return aa.a(wlVar.b, wlVar.c.a.c);
        }

        @Override // com.kwai.network.a.bl.a
        public float b() {
            return wl.this.c.a.b;
        }

        @Override // com.kwai.network.a.bl.a
        @NonNull
        public Rect c() {
            wl wlVar = wl.this;
            return aa.a(wlVar.a, wlVar.c.a.c);
        }
    }

    public static class b<T extends gl> {

        @NonNull
        public T a;

        @Nullable
        public T b;

        @Nullable
        public kl c;

        @Nullable
        public vl d;

        @Nullable
        public ml e;

        @NonNull
        public ll f;

        @NonNull
        public nl g;

        @NonNull
        public cl h;

        @NonNull
        public final List<jl> i = new ArrayList();

        public b(@NonNull T t, @NonNull ll llVar, @NonNull nl nlVar, @NonNull cl clVar) {
            this.a = t;
            this.f = llVar;
            this.g = nlVar;
            this.h = clVar;
        }
    }

    public wl(@NonNull b<T> bVar) {
        this.c = bVar;
    }

    public <Service> Service a(@NonNull Class<Service> cls) {
        return (Service) ((fn) this.c.h).a(cls);
    }

    public abstract void a(int i, int i2);

    public abstract void a(@NonNull ViewGroup viewGroup);

    @Override // com.kwai.network.a.bl
    @NonNull
    public bl.a b() {
        return new a();
    }

    @Override // com.kwai.network.a.bl
    @Nullable
    public bl.a c() {
        return this.e;
    }

    @Nullable
    public View d() {
        return null;
    }

    public abstract void f();

    public abstract void g();

    public abstract void h();

    @CallSuper
    public void i() {
        tl tlVar = this.b;
        Rect rect = this.a;
        lm<?> lmVar = null;
        wl<T> wlVar = this;
        int i = 0;
        int i2 = 0;
        while (true) {
            lm<?> lmVar2 = wlVar.d;
            if (lmVar2 == null) {
                break;
            }
            ol olVar = lmVar2.k.get(wlVar);
            if (olVar == null) {
                olVar = new ol(0, 0);
            }
            i += olVar.b;
            i2 += olVar.a;
            if (lmVar2.j) {
                lmVar = lmVar2;
                break;
            } else {
                lmVar = lmVar2;
                wlVar = lmVar;
            }
        }
        rect.left = i;
        rect.top = i2;
        if (lmVar != null) {
            rect.right = Math.max(lmVar.b.a - (i + tlVar.a), 0);
            rect.bottom = Math.max(lmVar.b.b - (rect.top + tlVar.b), 0);
        }
        b<T> bVar = this.c;
        sl slVar = bVar.a.c;
        Context context = bVar.g.b;
        if (slVar == null) {
            aa.a((in) ((fn) bVar.h).a(in.class), "key = " + this.c.g.a + " 当前控件没有shadow，不需要创建shadow容器");
            return;
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        this.g = frameLayout;
        qn qnVar = this.f;
        if (qnVar == null) {
            qnVar = new qn(context);
        }
        this.f = qnVar;
        aa.a(this.g, this.b.a + (qn.a(slVar) * 2), this.b.b + ((slVar.a + Math.abs(slVar.c)) * 2));
        aa.a((View) this.f);
        this.f.setShadow(slVar);
    }

    public void j() {
        View viewD = d();
        if (viewD != null) {
            viewD.setVisibility(this.c.a.e ? 4 : 0);
        }
    }

    @CallSuper
    public void a(@Nullable bl.a aVar) {
        if (aVar != null) {
            this.c.a.b = aVar.b();
            tl tlVarA = aVar.a();
            Rect rectC = aVar.c();
            tl tlVar = this.b;
            tlVar.a = tlVarA.a;
            tlVar.b = tlVarA.b;
            Rect rect = this.a;
            rect.left = rectC.left;
            rect.top = rectC.top;
            rect.right = rectC.right;
            rect.bottom = rectC.bottom;
        }
        this.e = null;
    }

    @CallSuper
    public void b(@NonNull ViewGroup viewGroup) {
        qn qnVar = this.f;
        if (qnVar != null) {
            aa.a((wl<?>) this, (ViewGroup) this.g, (View) qnVar);
        }
    }

    public void c(@NonNull ViewGroup viewGroup) {
    }

    public final void d(@NonNull ViewGroup viewGroup) {
        b(viewGroup);
        a(viewGroup);
        c(viewGroup);
    }

    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable j2 j2Var) {
        return false;
    }

    public void b(@NonNull List<n2.a> list) {
    }

    public final boolean a(@Nullable List<Integer> list) {
        if (!aa.a((List<?>) list)) {
            return false;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == this.c.g.a) {
                return true;
            }
        }
        return false;
    }
}
