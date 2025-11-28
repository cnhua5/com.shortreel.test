package com.kwai.network.a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.gl;
import com.kwai.network.a.wl;

/* loaded from: classes6.dex */
public abstract class dm<T extends gl> extends wl<T> {
    public dm(@NonNull wl.b<T> bVar) {
        super(bVar);
    }

    @Override // com.kwai.network.a.wl
    @CallSuper
    public void a(@NonNull ViewGroup viewGroup) {
        aa.a(this, viewGroup, d());
    }

    @Override // com.kwai.network.a.wl
    public void b(@NonNull ViewGroup viewGroup) {
        qn qnVar = this.f;
        if (qnVar != null) {
            aa.a(this, this.g, qnVar);
        }
        wl.b<T> bVar = this.c;
        if (bVar.a.c != null && this.f != null) {
            aa.a(this, this.g, k());
            return;
        }
        aa.a((in) ((fn) bVar.h).a(in.class), "key = " + this.c.g.a + " 当前控件没有shadow，不需要在画布中增加shadow根容器");
    }

    @Override // com.kwai.network.a.wl, com.kwai.network.a.bl
    @Nullable
    public View d() {
        FrameLayout frameLayout = this.g;
        return frameLayout != null ? frameLayout : k();
    }

    @Override // com.kwai.network.a.wl
    public void g() {
        aa.a(k(), this.c.f.d);
    }

    @Override // com.kwai.network.a.wl
    public void h() {
    }

    @Override // com.kwai.network.a.wl
    public void i() {
        super.i();
        sl slVar = this.c.a.c;
        if (slVar == null || this.f == null) {
            View viewK = k();
            tl tlVar = this.b;
            aa.a(viewK, tlVar.a, tlVar.b);
        } else {
            int iA = qn.a(slVar);
            int iAbs = slVar.a + Math.abs(slVar.c);
            aa.a(k());
            aa.a(k(), iA, iA, iAbs, iAbs);
        }
        j();
        l();
        aa.a(d(), this.a, slVar);
    }

    @Nullable
    public abstract View k();

    public void l() {
    }
}
