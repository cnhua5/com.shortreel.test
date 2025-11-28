package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.O000oO000o;
import com.lxj.xpopup.widget.PartShadowContainer;
import p177o000o000.O0OOoO0OOo;
import p311ooOO0ooOO0.InterfaceC6617oOooooOooo;

/* loaded from: classes6.dex */
public abstract class PartShadowPopupView extends BasePopupView {

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public PartShadowContainer f13585Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public boolean f13586Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public boolean f13587Oo0o0Oo0o0;

    /* renamed from: com.lxj.xpopup.impl.PartShadowPopupView$oOOooşoOOooವş */
    public class oOOoooOOoo implements InterfaceC6617oOooooOooo {
        public oOOoooOOoo() {
        }

        @Override // p311ooOO0ooOO0.InterfaceC6617oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public void mo12048oOooOoOooO() {
            if (PartShadowPopupView.this.f13418oOOoooOOoo.f18514oOooooOooo.booleanValue()) {
                PartShadowPopupView.this.mo11970O0oo0O0oo0();
            }
        }
    }

    /* renamed from: com.lxj.xpopup.impl.PartShadowPopupView$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements Runnable {
        public oOoOoOoO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PartShadowPopupView.this.m12045o0000o0000();
            PartShadowPopupView.this.getPopupImplView().setAlpha(1.0f);
        }
    }

    /* renamed from: com.lxj.xpopup.impl.PartShadowPopupView$oOooOęoOooOၑę */
    public class RunnableC5476oOooOoOooO implements Runnable {
        public RunnableC5476oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PartShadowPopupView.this.m12046OoooOOoooO();
        }
    }

    /* renamed from: com.lxj.xpopup.impl.PartShadowPopupView$oOoooĚoOoooюĚ */
    public class RunnableC5477oOooooOooo implements Runnable {
        public RunnableC5477oOooooOooo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PartShadowPopupView.this.m12046OoooOOoooO();
        }
    }

    public PartShadowPopupView(@NonNull Context context) {
        super(context);
        this.f13586Oo0OoOo0Oo = false;
        PartShadowContainer partShadowContainer = (PartShadowContainer) findViewById(R$id.attachPopupContainer);
        this.f13585Oo0OOOo0OO = partShadowContainer;
        partShadowContainer.popupView = this;
    }

    /* renamed from: o0000Ơo0000ୋƠ */
    public void m12045o0000o0000() {
        if (this.f13586Oo0OoOo0Oo) {
            return;
        }
        this.f13586Oo0OoOo0Oo = true;
        m11979Oo0oOOo0oO();
        mo11975Oo00oOo00o();
        m11973OOOoOOOo();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo11952OOoOOOoO() {
        super.mo11952OOoOOOoO();
        O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new RunnableC5477oOooooOooo());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() {
        if (this.f13585Oo0OOOo0OO.getChildCount() == 0) {
            m12047OooooOoooo();
        }
        if (this.f13418oOOoooOOoo.f18511oOOoooOOoo.booleanValue()) {
            this.f13400O00ooO00oo.f16175oOoOoOoO = getPopupContentView();
        }
        getPopupImplView().setTranslationX(this.f13418oOOoooOOoo.f18490Oo0OoOo0Oo);
        getPopupImplView().setTranslationY(this.f13418oOOoooOOoo.f18491Oo0o0Oo0o0);
        getPopupImplView().setAlpha(0.0f);
        O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new RunnableC5476oOooOoOooO());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOoƒOoOoतƒ */
    public void mo11985OoOoOoOo() {
        super.mo11985OoOoOoOo();
        this.f13586Oo0OoOo0Oo = false;
    }

    /* renamed from: OoooOƟOoooOˡƟ */
    public void m12046OoooOOoooO() {
        if (this.f13418oOOoooOOoo.f18471O00ooO00oo == null) {
            throw new IllegalArgumentException("atView() must be called before show()！");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getPopupContentView().getLayoutParams();
        Rect rectM18546oOooOoOooO = this.f13418oOOoooOOoo.m18546oOooOoOooO();
        int iHeight = rectM18546oOooOoOooO.top + (rectM18546oOooOoOooO.height() / 2);
        View popupImplView = getPopupImplView();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) popupImplView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        if ((iHeight > getMeasuredHeight() / 2 || this.f13418oOOoooOOoo.f18484O0ooO0oo == p305oo0oo0.oOOoooOOoo.Top) && this.f13418oOOoooOOoo.f18484O0ooO0oo != p305oo0oo0.oOOoooOOoo.Bottom) {
            marginLayoutParams.height = rectM18546oOooOoOooO.top;
            this.f13587Oo0o0Oo0o0 = true;
            layoutParams.gravity = 80;
            if (getMaxHeight() > 0) {
                layoutParams.height = Math.min(popupImplView.getMeasuredHeight(), getMaxHeight());
            }
        } else {
            int measuredHeight = getMeasuredHeight();
            int i = rectM18546oOooOoOooO.bottom;
            marginLayoutParams.height = measuredHeight - i;
            this.f13587Oo0o0Oo0o0 = false;
            marginLayoutParams.topMargin = i;
            layoutParams.gravity = 48;
            if (getMaxHeight() > 0) {
                layoutParams.height = Math.min(popupImplView.getMeasuredHeight(), getMaxHeight());
            }
        }
        getPopupContentView().setLayoutParams(marginLayoutParams);
        popupImplView.setLayoutParams(layoutParams);
        getPopupContentView().post(new oOoOoOoO());
        PartShadowContainer partShadowContainer = this.f13585Oo0OOOo0OO;
        partShadowContainer.notDismissArea = this.f13418oOOoooOOoo.f18508o0000o0000;
        partShadowContainer.setOnClickOutsideListener(new oOOoooOOoo());
    }

    /* renamed from: OooooƞOooooלƞ */
    public void m12047OooooOoooo() {
        this.f13585Oo0OOOo0OO.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f13585Oo0OOOo0OO, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_partshadow_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public p177o000o000.oOoOoOoO getPopupAnimator() {
        return new O0OOoO0OOo(getPopupImplView(), getAnimationDuration(), this.f13587Oo0o0Oo0o0 ? p305oo0oo0.oOoOoOoO.TranslateFromBottom : p305oo0oo0.oOoOoOoO.TranslateFromTop);
    }
}
