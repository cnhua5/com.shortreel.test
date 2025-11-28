package com.kwai.network.a;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.gl;
import com.kwai.network.a.wl;
import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class nm<T extends gl> extends lm<T> {
    public nm(@NonNull wl.b<T> bVar) {
        super(bVar);
    }

    @Override // com.kwai.network.a.lm
    public void a(@Nullable gl glVar) {
        ViewGroup viewGroupP = p();
        if (glVar != null) {
            Drawable drawable = glVar.d;
            viewGroupP.setAlpha(glVar.b);
            if (drawable != null) {
                viewGroupP.setBackground(drawable);
            }
        }
    }

    @Override // com.kwai.network.a.wl
    public void b(@NonNull ViewGroup viewGroup) {
        qn qnVar = this.f;
        if (qnVar != null) {
            aa.a(this, this.g, qnVar);
        }
        sl slVar = this.c.a.c;
        ViewGroup viewGroupL = l();
        if (slVar == null || this.f == null) {
            aa.a((in) ((fn) this.c.h).a(in.class), "key = " + this.c.g.a + " 没有shadow的话，直接就是内容容器作为根容器");
        } else {
            aa.a(this, this.g, viewGroupL);
        }
        aa.a(this, viewGroup, d());
    }

    @Override // com.kwai.network.a.wl, com.kwai.network.a.bl
    @Nullable
    public abstract View d();

    @Override // com.kwai.network.a.wl
    public void i() {
        super.i();
        T t = this.c.a;
        Drawable drawable = t.d;
        sl slVar = t.c;
        ViewGroup viewGroupP = p();
        viewGroupP.setAlpha(this.c.a.b);
        if (drawable != null) {
            viewGroupP.setBackground(drawable);
        }
        if (slVar == null || this.f == null) {
            tl tlVar = this.b;
            aa.a(viewGroupP, tlVar.a, tlVar.b);
        } else {
            int iA = qn.a(slVar);
            int iAbs = slVar.a + Math.abs(slVar.c);
            aa.a((View) viewGroupP);
            aa.a(viewGroupP, iA, iA, iAbs, iAbs);
        }
        q();
        aa.a(d(), this.a, slVar);
        j();
        Iterator<wl<?>> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().i();
        }
    }

    @Override // com.kwai.network.a.lm
    @NonNull
    public ViewGroup l() {
        return p();
    }

    @Override // com.kwai.network.a.lm
    public boolean m() {
        return true;
    }

    @NonNull
    public abstract ViewGroup p();

    public abstract void q();
}
