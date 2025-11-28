package com.kwai.network.a;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.n2;
import com.kwai.network.a.wl;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class xl extends dm<a> {

    @NonNull
    public final rn h;

    public static final class a extends gl {
        public String f;
        public String g;
        public ImageView.ScaleType h;
        public int i;
    }

    public xl(@NonNull wl.b<a> bVar) {
        super(bVar);
        this.h = new rn(this.c.g.b);
    }

    @Override // com.kwai.network.a.bl
    @Nullable
    public View a() {
        return this.h;
    }

    @Override // com.kwai.network.a.wl
    public void b(@NonNull List<n2.a> list) {
        int i = this.c.g.a;
        if (aa.a((List<?>) list)) {
            for (n2.a aVar : list) {
                if (aVar != null && aVar.a == i) {
                    j2 j2Var = aVar.b;
                    if (j2Var != null) {
                        wl.b<T> bVar = this.c;
                        bVar.b = aa.a(bVar.g.b, bVar.h, (a) bVar.a, j2Var);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.kwai.network.a.wl
    public void f() {
        wl.b<T> bVar = this.c;
        int i = bVar.g.a;
        a((a) bVar.a);
        wl.b<T> bVar2 = this.c;
        String str = ((a) bVar2.a).g;
        boolean z = bVar2.c != null;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean z2 = this.c.i.size() > 0;
        if (z || !zIsEmpty || z2) {
            in inVar = (in) ((fn) this.c.h).a(in.class);
            ln lnVar = (ln) ((fn) this.c.h).a(ln.class);
            xk xkVar = new xk(this.c.g, inVar);
            if (!zIsEmpty) {
                xkVar.e = new uk(inVar, this.c.g, this);
            }
            if (z) {
                wl.b<T> bVar3 = this.c;
                xkVar.d = new tk(bVar3.c, bVar3.g, inVar, lnVar);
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
            xkVar.a(this.h);
        }
    }

    @Override // com.kwai.network.a.dm
    @NonNull
    public View k() {
        return this.h;
    }

    @Override // com.kwai.network.a.wl
    public void a(int i, int i2) {
        tl tlVar = this.b;
        int i3 = this.c.f.f;
        tlVar.a = aa.a(i3, i3, i);
        tl tlVar2 = this.b;
        int i4 = this.c.f.e;
        tlVar2.b = aa.a(i4, i4, i2);
        tl tlVar3 = this.b;
        tlVar3.a = aa.b(tlVar3.a, this.c.f.h);
        tl tlVar4 = this.b;
        tlVar4.b = aa.b(tlVar4.b, this.c.f.g);
    }

    @Override // com.kwai.network.a.xk.c
    public void b(boolean z) {
        a((a) this.c.a);
    }

    public final void a(@Nullable a aVar) {
        if (aVar != null) {
            a(aVar.f);
            this.h.setScaleType(aVar.h);
            this.h.setAlpha(aVar.b);
            hl hlVar = aVar.a;
            if (hlVar != null) {
                this.h.setRoundRadius(hlVar);
            }
            Drawable drawable = aVar.d;
            if (drawable != null) {
                this.h.setBackground(drawable);
            }
            int i = aVar.i;
            if (i != 0) {
                this.h.setColorFilter(i);
            }
        }
    }

    @Override // com.kwai.network.a.xk.c
    public void a(boolean z) {
        if (z) {
            a((a) this.c.b);
        } else {
            a(((a) this.c.a).g);
        }
    }

    @Override // com.kwai.network.a.wl
    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable j2 j2Var) {
        if (!a(list)) {
            return false;
        }
        wl.b<T> bVar = this.c;
        a aVarA = aa.a(bVar.g.b, bVar.h, (a) bVar.a, j2Var);
        if (aVarA == null) {
            return false;
        }
        a(aVarA);
        this.c.a = aVarA;
        return true;
    }

    public final void a(@Nullable String str) {
        hn hnVar;
        if (TextUtils.isEmpty(str) || (hnVar = (hn) ((fn) this.c.h).a(hn.class)) == null) {
            return;
        }
        rn rnVar = this.h;
        ll llVar = this.c.f;
        hnVar.a(str, rnVar, llVar.f, llVar.e);
    }
}
