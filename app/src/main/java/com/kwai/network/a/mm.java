package com.kwai.network.a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.gl;
import com.kwai.network.a.wl;
import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class mm<T extends gl> extends lm<T> {
    public FrameLayout l;

    public mm(@NonNull wl.b<T> bVar) {
        super(bVar);
        this.l = null;
    }

    @Override // com.kwai.network.a.lm
    public void a(@Nullable gl glVar) {
        FrameLayout frameLayout = this.l;
        if (frameLayout == null || glVar == null) {
            return;
        }
        Drawable drawable = glVar.d;
        frameLayout.setAlpha(glVar.b);
        if (drawable != null) {
            this.l.setBackground(drawable);
        }
    }

    @Override // com.kwai.network.a.wl
    public void b(@NonNull ViewGroup viewGroup) {
        StringBuilder sb;
        String str;
        qn qnVar = this.f;
        if (qnVar != null) {
            aa.a(this, this.g, qnVar);
        }
        in inVar = (in) ((fn) this.c.h).a(in.class);
        T t = this.c.a;
        sl slVar = t.c;
        if (t.d == null) {
            sb = new StringBuilder();
            sb.append("key = ");
            sb.append(this.c.g.a);
            str = " 当前控件没有背景，不需要考虑是否加入到shadow容器了";
        } else if (slVar != null && this.f != null) {
            aa.a(this, this.g, this.l);
            aa.a(this, viewGroup, d());
        } else {
            sb = new StringBuilder();
            sb.append("key = ");
            sb.append(this.c.g.a);
            str = " 当前控件无shadow有背景，不需要把背景添加到shadow容器";
        }
        sb.append(str);
        aa.a(inVar, sb.toString());
        aa.a(this, viewGroup, d());
    }

    @Override // com.kwai.network.a.wl, com.kwai.network.a.bl
    @Nullable
    public View d() {
        FrameLayout frameLayout = this.g;
        return frameLayout != null ? frameLayout : this.l;
    }

    @Override // com.kwai.network.a.wl
    public void i() {
        super.i();
        wl.b<T> bVar = this.c;
        T t = bVar.a;
        sl slVar = t.c;
        Context context = bVar.g.b;
        Drawable drawable = t.d;
        if (drawable != null) {
            FrameLayout frameLayout = this.l;
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            this.l = frameLayout;
            if (slVar == null || this.f == null) {
                tl tlVar = this.b;
                aa.a(frameLayout, tlVar.a, tlVar.b);
            } else {
                int iA = qn.a(slVar);
                int iAbs = slVar.a + Math.abs(slVar.c);
                aa.a((View) this.l);
                aa.a(this.l, iA, iA, iAbs, iAbs);
            }
            this.l.setBackground(drawable);
            this.l.setAlpha(this.c.a.b);
        } else {
            aa.a((in) ((fn) bVar.h).a(in.class), "key = " + this.c.g.a + " 当前控件没有背景，不需要创建内容容器");
        }
        this.j = d() != null;
        aa.a(d(), this.a, slVar);
        j();
        Iterator<wl<?>> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().i();
        }
    }

    @Override // com.kwai.network.a.lm
    @Nullable
    public ViewGroup l() {
        FrameLayout frameLayout = this.g;
        return frameLayout != null ? frameLayout : this.l;
    }

    @Override // com.kwai.network.a.lm
    public void o() {
        if (this.l != null) {
            aa.a(d(), this.c.f.d);
        }
    }
}
