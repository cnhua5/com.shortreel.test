package com.scwang.smart.refresh.layout.simple;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import p063OO0oOO0o.EnumC1055oOooooOooo;
import p063OO0oOO0o.oOoOoOoO;
import p192o00o00.InterfaceC6331oOooOoOooO;
import p192o00o00.O000oO000o;
import p192o00o00.O00ooO00oo;
import p192o00o00.oOOoooOOoo;

/* loaded from: classes6.dex */
public abstract class SimpleComponent extends RelativeLayout implements InterfaceC6331oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public oOoOoOoO f13841O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public InterfaceC6331oOooOoOooO f13842O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public View f13843oOOoooOOoo;

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleComponent(View view) {
        this(view, view instanceof InterfaceC6331oOooOoOooO ? (InterfaceC6331oOooOoOooO) view : null);
    }

    @Override // p192o00o00.InterfaceC6331oOooOoOooO
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean mo12184O000oO000o() {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13842O00ooO00oo;
        return (interfaceC6331oOooOoOooO == null || interfaceC6331oOooOoOooO == this || !interfaceC6331oOooOoOooO.mo12184O000oO000o()) ? false : true;
    }

    /* renamed from: O00ooťO00ooӂť */
    public void mo12141O00ooO00oo(O00ooO00oo o00ooO00oo, int i, int i2) {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13842O00ooO00oo;
        if (interfaceC6331oOooOoOooO == null || interfaceC6331oOooOoOooO == this) {
            return;
        }
        interfaceC6331oOooOoOooO.mo12141O00ooO00oo(o00ooO00oo, i, i2);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo12142O0O0oO0O0o(O000oO000o o000oO000o, int i, int i2) {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13842O00ooO00oo;
        if (interfaceC6331oOooOoOooO != null && interfaceC6331oOooOoOooO != this) {
            interfaceC6331oOooOoOooO.mo12142O0O0oO0O0o(o000oO000o, i, i2);
            return;
        }
        View view = this.f13843oOOoooOOoo;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                o000oO000o.mo12182oOooOoOooO(this, ((SmartRefreshLayout.LayoutParams) layoutParams).f13805oOooOoOooO);
            }
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo2173O0OOoO0OOo(O00ooO00oo o00ooO00oo, EnumC1055oOooooOooo enumC1055oOooooOooo, EnumC1055oOooooOooo enumC1055oOooooOooo2) {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13842O00ooO00oo;
        if (interfaceC6331oOooOoOooO == null || interfaceC6331oOooOoOooO == this) {
            return;
        }
        if ((this instanceof p192o00o00.oOoOoOoO) && (interfaceC6331oOooOoOooO instanceof oOOoooOOoo)) {
            if (enumC1055oOooooOooo.isFooter) {
                enumC1055oOooooOooo = enumC1055oOooooOooo.m1322oOoOoOoO();
            }
            if (enumC1055oOooooOooo2.isFooter) {
                enumC1055oOooooOooo2 = enumC1055oOooooOooo2.m1322oOoOoOoO();
            }
        } else if ((this instanceof oOOoooOOoo) && (interfaceC6331oOooOoOooO instanceof p192o00o00.oOoOoOoO)) {
            if (enumC1055oOooooOooo.isHeader) {
                enumC1055oOooooOooo = enumC1055oOooooOooo.m1323oOooooOooo();
            }
            if (enumC1055oOooooOooo2.isHeader) {
                enumC1055oOooooOooo2 = enumC1055oOooooOooo2.m1323oOooooOooo();
            }
        }
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO2 = this.f13842O00ooO00oo;
        if (interfaceC6331oOooOoOooO2 != null) {
            interfaceC6331oOooOoOooO2.mo2173O0OOoO0OOo(o00ooO00oo, enumC1055oOooooOooo, enumC1055oOooooOooo2);
        }
    }

    @Override // p192o00o00.InterfaceC6331oOooOoOooO
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void mo12185O0Oo0O0Oo0(boolean z, float f, int i, int i2, int i3) {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13842O00ooO00oo;
        if (interfaceC6331oOooOoOooO == null || interfaceC6331oOooOoOooO == this) {
            return;
        }
        interfaceC6331oOooOoOooO.mo12185O0Oo0O0Oo0(z, f, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        return (obj instanceof InterfaceC6331oOooOoOooO) && getView() == ((InterfaceC6331oOooOoOooO) obj).getView();
    }

    @Override // p192o00o00.InterfaceC6331oOooOoOooO
    @NonNull
    public oOoOoOoO getSpinnerStyle() {
        int i;
        oOoOoOoO oooooooo = this.f13841O000oO000o;
        if (oooooooo != null) {
            return oooooooo;
        }
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13842O00ooO00oo;
        if (interfaceC6331oOooOoOooO != null && interfaceC6331oOooOoOooO != this) {
            return interfaceC6331oOooOoOooO.getSpinnerStyle();
        }
        View view = this.f13843oOOoooOOoo;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                oOoOoOoO oooooooo2 = ((SmartRefreshLayout.LayoutParams) layoutParams).f13806oOooooOooo;
                this.f13841O000oO000o = oooooooo2;
                if (oooooooo2 != null) {
                    return oooooooo2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                for (oOoOoOoO oooooooo3 : oOoOoOoO.f1667O0Oo0O0Oo0) {
                    if (oooooooo3.f1669oOoOoOoO) {
                        this.f13841O000oO000o = oooooooo3;
                        return oooooooo3;
                    }
                }
            }
        }
        oOoOoOoO oooooooo4 = oOoOoOoO.f1668oOOoooOOoo;
        this.f13841O000oO000o = oooooooo4;
        return oooooooo4;
    }

    @Override // p192o00o00.InterfaceC6331oOooOoOooO
    @NonNull
    public View getView() {
        View view = this.f13843oOOoooOOoo;
        return view == null ? this : view;
    }

    /* renamed from: oOOooşoOOooವş */
    public void mo12146oOOoooOOoo(O00ooO00oo o00ooO00oo, int i, int i2) {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13842O00ooO00oo;
        if (interfaceC6331oOooOoOooO == null || interfaceC6331oOooOoOooO == this) {
            return;
        }
        interfaceC6331oOooOoOooO.mo12146oOOoooOOoo(o00ooO00oo, i, i2);
    }

    @Override // p192o00o00.InterfaceC6331oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo12186oOoOoOoO(float f, int i, int i2) {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13842O00ooO00oo;
        if (interfaceC6331oOooOoOooO == null || interfaceC6331oOooOoOooO == this) {
            return;
        }
        interfaceC6331oOooOoOooO.mo12186oOoOoOoO(f, i, i2);
    }

    /* renamed from: oOooOęoOooOၑę */
    public boolean mo12148oOooOoOooO(boolean z) {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13842O00ooO00oo;
        return (interfaceC6331oOooOoOooO instanceof p192o00o00.oOoOoOoO) && ((p192o00o00.oOoOoOoO) interfaceC6331oOooOoOooO).mo12148oOooOoOooO(z);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public int mo12147oOooooOooo(O00ooO00oo o00ooO00oo, boolean z) {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13842O00ooO00oo;
        if (interfaceC6331oOooOoOooO == null || interfaceC6331oOooOoOooO == this) {
            return 0;
        }
        return interfaceC6331oOooOoOooO.mo12147oOooooOooo(o00ooO00oo, z);
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13842O00ooO00oo;
        if (interfaceC6331oOooOoOooO == null || interfaceC6331oOooOoOooO == this) {
            return;
        }
        interfaceC6331oOooOoOooO.setPrimaryColors(iArr);
    }

    public SimpleComponent(View view, InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO) {
        super(view.getContext(), null, 0);
        this.f13843oOOoooOOoo = view;
        this.f13842O00ooO00oo = interfaceC6331oOooOoOooO;
        if ((this instanceof p192o00o00.oOoOoOoO) && (interfaceC6331oOooOoOooO instanceof oOOoooOOoo) && interfaceC6331oOooOoOooO.getSpinnerStyle() == oOoOoOoO.f1666O0OOoO0OOo) {
            interfaceC6331oOooOoOooO.getView().setScaleY(-1.0f);
            return;
        }
        if (this instanceof oOOoooOOoo) {
            InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO2 = this.f13842O00ooO00oo;
            if ((interfaceC6331oOooOoOooO2 instanceof p192o00o00.oOoOoOoO) && interfaceC6331oOooOoOooO2.getSpinnerStyle() == oOoOoOoO.f1666O0OOoO0OOo) {
                interfaceC6331oOooOoOooO.getView().setScaleY(-1.0f);
            }
        }
    }

    public SimpleComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
