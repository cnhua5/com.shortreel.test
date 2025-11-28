package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.widget.SmartDragLayout;
import p177o000o000.C6155oOooOoOooO;
import p177o000o000.O0OOoO0OOo;
import p177o000o000.oOoOoOoO;
import p291oo00Ooo00O.C6585oOooooOooo;
import p305oo0oo0.O000oO000o;
import p311ooOO0ooOO0.O0O0oO0O0o;

/* loaded from: classes6.dex */
public class BottomPopupView extends BasePopupView {

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public SmartDragLayout f13431Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public O0OOoO0OOo f13432Oo0OoOo0Oo;

    /* renamed from: com.lxj.xpopup.core.BottomPopupView$oOooOęoOooOၑę */
    public class oOooOoOooO implements SmartDragLayout.OnCloseListener {
        public oOooOoOooO() {
        }

        @Override // com.lxj.xpopup.widget.SmartDragLayout.OnCloseListener
        public void onClose() {
            O0O0oO0O0o o0O0oO0O0o;
            BottomPopupView.this.m11965O0o0OO0o0O();
            BottomPopupView bottomPopupView = BottomPopupView.this;
            C6585oOooooOooo c6585oOooooOooo = bottomPopupView.f13418oOOoooOOoo;
            if (c6585oOooooOooo != null && (o0O0oO0O0o = c6585oOooooOooo.f18481O0oOoO0oOo) != null) {
                o0O0oO0O0o.mo18657oOOoooOOoo(bottomPopupView);
            }
            BottomPopupView.this.mo11971O0oooO0ooo();
        }

        @Override // com.lxj.xpopup.widget.SmartDragLayout.OnCloseListener
        public void onDrag(int i, float f, boolean z) {
            BottomPopupView bottomPopupView = BottomPopupView.this;
            C6585oOooooOooo c6585oOooooOooo = bottomPopupView.f13418oOOoooOOoo;
            if (c6585oOooooOooo == null) {
                return;
            }
            O0O0oO0O0o o0O0oO0O0o = c6585oOooooOooo.f18481O0oOoO0oOo;
            if (o0O0oO0O0o != null) {
                o0O0oO0O0o.mo18655O0O0oO0O0o(bottomPopupView, i, f, z);
            }
            if (!BottomPopupView.this.f13418oOOoooOOoo.f18511oOOoooOOoo.booleanValue() || BottomPopupView.this.f13418oOOoooOOoo.f18470O000oO000o.booleanValue()) {
                return;
            }
            BottomPopupView bottomPopupView2 = BottomPopupView.this;
            bottomPopupView2.setBackgroundColor(bottomPopupView2.f13400O00ooO00oo.m16075O0O0oO0O0o(f));
        }

        @Override // com.lxj.xpopup.widget.SmartDragLayout.OnCloseListener
        public void onOpen() {
        }
    }

    /* renamed from: com.lxj.xpopup.core.BottomPopupView$oOoooĚoOoooюĚ */
    public class ViewOnClickListenerC5462oOooooOooo implements View.OnClickListener {
        public ViewOnClickListenerC5462oOooooOooo() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BottomPopupView bottomPopupView = BottomPopupView.this;
            C6585oOooooOooo c6585oOooooOooo = bottomPopupView.f13418oOOoooOOoo;
            if (c6585oOooooOooo != null) {
                O0O0oO0O0o o0O0oO0O0o = c6585oOooooOooo.f18481O0oOoO0oOo;
                if (o0O0oO0O0o != null) {
                    o0O0oO0O0o.mo18660oOooooOooo(bottomPopupView);
                }
                BottomPopupView bottomPopupView2 = BottomPopupView.this;
                if (bottomPopupView2.f13418oOOoooOOoo.f18514oOooooOooo != null) {
                    bottomPopupView2.mo11970O0oo0O0oo0();
                }
            }
        }
    }

    public BottomPopupView(@NonNull Context context) {
        super(context);
        this.f13431Oo0OOOo0OO = (SmartDragLayout) findViewById(R$id.bottomPopupContainer);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public void mo11970O0oo0O0oo0() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return;
        }
        if (!c6585oOooooOooo.f18492Oo0oOOo0oO) {
            super.mo11970O0oo0O0oo0();
            return;
        }
        O000oO000o o000oO000o = this.f13403O0Oo0O0Oo0;
        O000oO000o o000oO000o2 = O000oO000o.Dismissing;
        if (o000oO000o == o000oO000o2) {
            return;
        }
        this.f13403O0Oo0O0Oo0 = o000oO000o2;
        if (c6585oOooooOooo.f18480O0oOOO0oOO.booleanValue()) {
            KeyboardUtils.m12053oOoOoOoO(this);
        }
        clearFocus();
        this.f13431Oo0OOOo0OO.close();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0oooŷO0oooـŷ */
    public void mo11971O0oooO0ooo() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return;
        }
        if (!c6585oOooooOooo.f18492Oo0oOOo0oO) {
            super.mo11971O0oooO0ooo();
            return;
        }
        if (c6585oOooooOooo.f18480O0oOOO0oOO.booleanValue()) {
            KeyboardUtils.m12053oOoOoOoO(this);
        }
        this.f13408O0oO0O0oO0.removeCallbacks(this.f13414OOOoOOOo);
        this.f13408O0oO0O0oO0.postDelayed(this.f13414OOOoOOOo, 0L);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OOo0ŻOOo0૭Ż */
    public void mo11974OOo0OOo0() {
        C6155oOooOoOooO c6155oOooOoOooO;
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return;
        }
        if (!c6585oOooooOooo.f18492Oo0oOOo0oO) {
            super.mo11974OOo0OOo0();
            return;
        }
        if (c6585oOooooOooo.f18470O000oO000o.booleanValue() && (c6155oOooOoOooO = this.f13401O0O0oO0O0o) != null) {
            c6155oOooOoOooO.mo16072oOooOoOooO();
        }
        this.f13431Oo0OOOo0OO.close();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo11952OOoOOOoO() {
        super.mo11952OOoOOOoO();
        com.lxj.xpopup.util.O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), null);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: Oo00oƀOo00oરƀ */
    public void mo11975Oo00oOo00o() {
        C6155oOooOoOooO c6155oOooOoOooO;
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return;
        }
        if (!c6585oOooooOooo.f18492Oo0oOOo0oO) {
            super.mo11975Oo00oOo00o();
            return;
        }
        if (c6585oOooooOooo.f18470O000oO000o.booleanValue() && (c6155oOooOoOooO = this.f13401O0O0oO0O0o) != null) {
            c6155oOooOoOooO.mo16073oOooooOooo();
        }
        this.f13431Oo0OOOo0OO.open();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() {
        super.mo11953OoO0OoO0();
        if (this.f13431Oo0OOOo0OO.getChildCount() == 0) {
            m11992OoooOooo();
        }
        this.f13431Oo0OOOo0OO.setDuration(getAnimationDuration());
        this.f13431Oo0OOOo0OO.enableDrag(this.f13418oOOoooOOoo.f18492Oo0oOOo0oO);
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo.f18492Oo0oOOo0oO) {
            c6585oOooooOooo.f18472O0O0oO0O0o = null;
            getPopupImplView().setTranslationX(this.f13418oOOoooOOoo.f18490Oo0OoOo0Oo);
            getPopupImplView().setTranslationY(this.f13418oOOoooOOoo.f18491Oo0o0Oo0o0);
        } else {
            getPopupContentView().setTranslationX(this.f13418oOOoooOOoo.f18490Oo0OoOo0Oo);
            getPopupContentView().setTranslationY(this.f13418oOOoooOOoo.f18491Oo0o0Oo0o0);
        }
        this.f13431Oo0OOOo0OO.dismissOnTouchOutside(this.f13418oOOoooOOoo.f18514oOooooOooo.booleanValue());
        this.f13431Oo0OOOo0OO.isThreeDrag(this.f13418oOOoooOOoo.f18500Ooo00Ooo00);
        com.lxj.xpopup.util.O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), null);
        this.f13431Oo0OOOo0OO.setOnCloseListener(new oOooOoOooO());
        this.f13431Oo0OOOo0OO.setOnClickListener(new ViewOnClickListenerC5462oOooooOooo());
    }

    /* renamed from: OoooƝOoooैƝ */
    public void m11992OoooOooo() {
        this.f13431Oo0OOOo0OO.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f13431Oo0OOOo0OO, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return 0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_bottom_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public oOoOoOoO getPopupAnimator() {
        if (this.f13418oOOoooOOoo == null) {
            return null;
        }
        if (this.f13432Oo0OoOo0Oo == null) {
            this.f13432Oo0OoOo0Oo = new O0OOoO0OOo(getPopupContentView(), getAnimationDuration(), p305oo0oo0.oOoOoOoO.TranslateFromBottom);
        }
        if (this.f13418oOOoooOOoo.f18492Oo0oOOo0oO) {
            return null;
        }
        return this.f13432Oo0OoOo0Oo;
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo != null && !c6585oOooooOooo.f18492Oo0oOOo0oO && this.f13432Oo0OoOo0Oo != null) {
            getPopupContentView().setTranslationX(this.f13432Oo0OoOo0Oo.f16164O00ooO00oo);
            getPopupContentView().setTranslationY(this.f13432Oo0OoOo0Oo.f16165O0O0oO0O0o);
            this.f13432Oo0OoOo0Oo.f16177oOooooOooo = true;
        }
        super.onDetachedFromWindow();
    }
}
