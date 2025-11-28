package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$color;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.util.O000oO000o;
import p177o000o000.oOOoooOOoo;
import p177o000o000.oOoOoOoO;
import p291oo00Ooo00O.C6585oOooooOooo;

/* loaded from: classes6.dex */
public class CenterPopupView extends BasePopupView {

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public FrameLayout f13459Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public int f13460Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public int f13461Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public View f13462Oo0oOOo0oO;

    public CenterPopupView(@NonNull Context context) {
        super(context);
        this.f13459Oo0OOOo0OO = (FrameLayout) findViewById(R$id.centerPopupContainer);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo11962O0Oo0O0Oo0() {
        super.mo11962O0Oo0O0Oo0();
        this.f13459Oo0OOOo0OO.setBackground(O000oO000o.m12059O0OOoO0OOo(getResources().getColor(R$color._xpopup_dark_color), this.f13418oOOoooOOoo.f18479O0oO0O0oO0));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0OooūO0Oooېū */
    public void mo11963O0OooO0Ooo() {
        super.mo11963O0OooO0Ooo();
        this.f13459Oo0OOOo0OO.setBackground(O000oO000o.m12059O0OOoO0OOo(getResources().getColor(R$color._xpopup_light_color), this.f13418oOOoooOOoo.f18479O0oO0O0oO0));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo11952OOoOOOoO() {
        super.mo11952OOoOOOoO();
        O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), null);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() {
        super.mo11953OoO0OoO0();
        if (this.f13459Oo0OOOo0OO.getChildCount() == 0) {
            m12002OoooOooo();
        }
        getPopupContentView().setTranslationX(this.f13418oOOoooOOoo.f18490Oo0OoOo0Oo);
        getPopupContentView().setTranslationY(this.f13418oOOoooOOoo.f18491Oo0o0Oo0o0);
        O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), null);
    }

    /* renamed from: OooooƞOooooלƞ */
    public void m12001OooooOoooo() {
        if (this.f13460Oo0OoOo0Oo == 0) {
            if (this.f13418oOOoooOOoo.f18497OoOoOOoOoO) {
                mo11962O0Oo0O0Oo0();
            } else {
                mo11963O0OooO0Ooo();
            }
        }
    }

    /* renamed from: OoooƝOoooैƝ */
    public void m12002OoooOooo() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f13459Oo0OOOo0OO, false);
        this.f13462Oo0oOOo0oO = viewInflate;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewInflate.getLayoutParams();
        layoutParams.gravity = 17;
        this.f13459Oo0OOOo0OO.addView(this.f13462Oo0oOOo0oO, layoutParams);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return 0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_center_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return 0;
        }
        int i = c6585oOooooOooo.f18475O0OooO0Ooo;
        return i == 0 ? (int) (O000oO000o.m12065O0oO0O0oO0(getContext()) * 0.85f) : i;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public oOoOoOoO getPopupAnimator() {
        return new oOOoooOOoo(getPopupContentView(), getAnimationDuration(), p305oo0oo0.oOoOoOoO.ScaleAlphaFromCenter);
    }
}
