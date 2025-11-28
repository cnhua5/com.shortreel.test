package com.lxj.xpopup.impl;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.BasePopupView;
import p177o000o000.O0OOoO0OOo;
import p177o000o000.oOoOoOoO;
import p291oo00Ooo00O.C6585oOooooOooo;

/* loaded from: classes6.dex */
public class FullScreenPopupView extends BasePopupView {

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public ArgbEvaluator f13566Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public View f13567Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public FrameLayout f13568Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public Paint f13569Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public O0OOoO0OOo f13570OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public int f13571OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ */
    public Rect f13572OoO0OoO0;

    /* renamed from: com.lxj.xpopup.impl.FullScreenPopupView$oOooOęoOooOၑę */
    public class oOooOoOooO implements ValueAnimator.AnimatorUpdateListener {
        public oOooOoOooO() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            FullScreenPopupView.this.f13571OoO0oOoO0o = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            FullScreenPopupView.this.postInvalidate();
        }
    }

    public FullScreenPopupView(@NonNull Context context) {
        super(context);
        this.f13566Oo0OOOo0OO = new ArgbEvaluator();
        this.f13569Oo0oOOo0oO = new Paint();
        this.f13571OoO0oOoO0o = 0;
        this.f13568Oo0o0Oo0o0 = (FrameLayout) findViewById(R$id.fullPopupContainer);
    }

    /* renamed from: OooooƞOooooלƞ */
    private void m12033OooooOoooo(boolean z) {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null || !c6585oOooooOooo.f18483O0oooO0ooo.booleanValue()) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.f13566Oo0OOOo0OO, Integer.valueOf(z ? 0 : getStatusBarBgColor()), Integer.valueOf(z ? getStatusBarBgColor() : 0));
        valueAnimatorOfObject.addUpdateListener(new oOooOoOooO());
        valueAnimatorOfObject.setDuration(getAnimationDuration()).start();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OOo0ŻOOo0૭Ż */
    public void mo11974OOo0OOo0() {
        super.mo11974OOo0OOo0();
        m12033OooooOoooo(false);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: Oo00oƀOo00oરƀ */
    public void mo11975Oo00oOo00o() {
        super.mo11975Oo00oOo00o();
        m12033OooooOoooo(true);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() {
        super.mo11953OoO0OoO0();
        if (this.f13568Oo0o0Oo0o0.getChildCount() == 0) {
            m12034OoooOooo();
        }
        getPopupContentView().setTranslationX(this.f13418oOOoooOOoo.f18490Oo0OoOo0Oo);
        getPopupContentView().setTranslationY(this.f13418oOOoooOOoo.f18491Oo0o0Oo0o0);
    }

    /* renamed from: OoooƝOoooैƝ */
    public void m12034OoooOooo() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f13568Oo0o0Oo0o0, false);
        this.f13567Oo0OoOo0Oo = viewInflate;
        this.f13568Oo0o0Oo0o0.addView(viewInflate);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null || !c6585oOooooOooo.f18483O0oooO0ooo.booleanValue()) {
            return;
        }
        this.f13569Oo0oOOo0oO.setColor(this.f13571OoO0oOoO0o);
        Rect rect = new Rect(0, 0, getMeasuredWidth(), getStatusBarHeight());
        this.f13572OoO0OoO0 = rect;
        canvas.drawRect(rect, this.f13569Oo0oOOo0oO);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getInnerLayoutId() {
        return R$layout._xpopup_fullscreen_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public oOoOoOoO getPopupAnimator() {
        if (this.f13570OoO0OOoO0O == null) {
            this.f13570OoO0OOoO0O = new O0OOoO0OOo(getPopupContentView(), getAnimationDuration(), p305oo0oo0.oOoOoOoO.TranslateFromBottom);
        }
        return this.f13570OoO0OOoO0O;
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (this.f13418oOOoooOOoo != null && this.f13570OoO0OOoO0O != null) {
            getPopupContentView().setTranslationX(this.f13570OoO0OOoO0O.f16164O00ooO00oo);
            getPopupContentView().setTranslationY(this.f13570OoO0OOoO0O.f16165O0O0oO0O0o);
            this.f13570OoO0OOoO0O.f16177oOooooOooo = true;
        }
        super.onDetachedFromWindow();
    }
}
