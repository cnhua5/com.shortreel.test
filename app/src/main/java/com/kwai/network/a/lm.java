package com.kwai.network.a;

import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.bl;
import com.kwai.network.a.gl;
import com.kwai.network.a.n2;
import com.kwai.network.a.wl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class lm<T extends gl> extends wl<T> {

    @NonNull
    public List<wl<?>> h;

    @NonNull
    public ek i;
    public boolean j;

    @NonNull
    public Map<wl<?>, ol> k;

    public lm(@NonNull wl.b<T> bVar) {
        super(bVar);
        this.h = new ArrayList();
        this.i = new ek();
        this.k = new HashMap();
        this.j = m();
    }

    @Override // com.kwai.network.a.wl
    public void a(@NonNull ViewGroup viewGroup) {
        for (wl<?> wlVar : this.h) {
            ViewGroup viewGroupL = l();
            if (viewGroupL == null) {
                viewGroupL = viewGroup;
            }
            wlVar.d(viewGroupL);
        }
    }

    public abstract void a(@Nullable gl glVar);

    @Override // com.kwai.network.a.wl
    public void b(@NonNull List<n2.a> list) {
        int i = this.c.g.a;
        if (aa.a((List<?>) list)) {
            Iterator<n2.a> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                n2.a next = it.next();
                if (next != null && i == next.a) {
                    if (next.b != null) {
                        this.c.b = (T) k();
                        wl.b<T> bVar = this.c;
                        aa.a(bVar.h, bVar.g.b, bVar.a, bVar.b, next.b);
                    }
                }
            }
        }
        Iterator<wl<?>> it2 = this.h.iterator();
        while (it2.hasNext()) {
            it2.next().b(list);
        }
    }

    @Override // com.kwai.network.a.wl
    public void f() {
        n();
        Iterator<wl<?>> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // com.kwai.network.a.wl
    public void g() {
        o();
        Iterator<wl<?>> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().g();
        }
    }

    @NonNull
    public abstract T k();

    @Nullable
    public abstract ViewGroup l();

    public boolean m() {
        return false;
    }

    public void n() {
    }

    public void o() {
    }

    @Override // com.kwai.network.a.wl
    public void a(@Nullable bl.a aVar) {
        super.a(aVar);
        for (wl<?> wlVar : this.h) {
            wlVar.a(wlVar.e);
        }
    }

    @Override // com.kwai.network.a.xk.c
    @CallSuper
    public void b(boolean z) {
        a(this.c.a);
        Iterator<wl<?>> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().b(z);
        }
    }

    @Override // com.kwai.network.a.xk.c
    @CallSuper
    public void a(boolean z) {
        a(this.c.b);
        Iterator<wl<?>> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().a(z);
        }
    }

    @Override // com.kwai.network.a.wl
    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable j2 j2Var) {
        Iterator<wl<?>> it = this.h.iterator();
        boolean zA = false;
        while (it.hasNext()) {
            zA |= it.next().a(str, list, j2Var);
        }
        return zA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(wl<?> wlVar) {
        if (wlVar != null) {
            this.h.add(wlVar);
            wlVar.d = this;
            ek ekVar = this.i;
            ekVar.getClass();
            int i = wlVar.c.f.a;
            for (int size = ekVar.a.size() - 1; size >= 0 && ekVar.a.get(size).c.f.a < i; size--) {
                ekVar.b.addFirst(ekVar.a.remove(size));
            }
            ekVar.a.add(wlVar);
            ekVar.a.addAll(ekVar.b);
            ekVar.b.clear();
        }
    }
}
