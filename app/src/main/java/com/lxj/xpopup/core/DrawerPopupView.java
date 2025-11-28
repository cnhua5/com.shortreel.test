package com.lxj.xpopup.core;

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
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.widget.PopupDrawerLayout;
import p291oo00Ooo00O.C6585oOooooOooo;
import p305oo0oo0.O000oO000o;
import p305oo0oo0.oOOoooOOoo;
import p311ooOO0ooOO0.O0O0oO0O0o;

/* loaded from: classes6.dex */
public abstract class DrawerPopupView extends BasePopupView {

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public PopupDrawerLayout f13463Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public FrameLayout f13464Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public float f13465Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public Paint f13466Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public int f13467OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public ArgbEvaluator f13468OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ */
    public Rect f13469OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public int f13470OoOO0OoOO0;

    /* renamed from: com.lxj.xpopup.core.DrawerPopupView$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements ValueAnimator.AnimatorUpdateListener {
        public oOoOoOoO() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DrawerPopupView.this.f13467OoO0OOoO0O = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            DrawerPopupView.this.postInvalidate();
        }
    }

    /* renamed from: com.lxj.xpopup.core.DrawerPopupView$oOooOęoOooOၑę */
    public class oOooOoOooO implements PopupDrawerLayout.OnCloseListener {
        public oOooOoOooO() {
        }

        @Override // com.lxj.xpopup.widget.PopupDrawerLayout.OnCloseListener
        public void onClose() {
            O0O0oO0O0o o0O0oO0O0o;
            DrawerPopupView.this.m11965O0o0OO0o0O();
            DrawerPopupView drawerPopupView = DrawerPopupView.this;
            C6585oOooooOooo c6585oOooooOooo = drawerPopupView.f13418oOOoooOOoo;
            if (c6585oOooooOooo != null && (o0O0oO0O0o = c6585oOooooOooo.f18481O0oOoO0oOo) != null) {
                o0O0oO0O0o.mo18657oOOoooOOoo(drawerPopupView);
            }
            DrawerPopupView.this.mo11971O0oooO0ooo();
        }

        @Override // com.lxj.xpopup.widget.PopupDrawerLayout.OnCloseListener
        public void onDrag(int i, float f, boolean z) {
            DrawerPopupView drawerPopupView = DrawerPopupView.this;
            C6585oOooooOooo c6585oOooooOooo = drawerPopupView.f13418oOOoooOOoo;
            if (c6585oOooooOooo == null) {
                return;
            }
            O0O0oO0O0o o0O0oO0O0o = c6585oOooooOooo.f18481O0oOoO0oOo;
            if (o0O0oO0O0o != null) {
                o0O0oO0O0o.mo18655O0O0oO0O0o(drawerPopupView, i, f, z);
            }
            DrawerPopupView drawerPopupView2 = DrawerPopupView.this;
            drawerPopupView2.f13465Oo0o0Oo0o0 = f;
            if (drawerPopupView2.f13418oOOoooOOoo.f18511oOOoooOOoo.booleanValue()) {
                DrawerPopupView.this.f13400O00ooO00oo.m16074O00ooO00oo(f);
            }
            DrawerPopupView.this.postInvalidate();
        }

        @Override // com.lxj.xpopup.widget.PopupDrawerLayout.OnCloseListener
        public void onOpen() {
        }
    }

    /* renamed from: com.lxj.xpopup.core.DrawerPopupView$oOoooĚoOoooюĚ */
    public class ViewOnClickListenerC5466oOooooOooo implements View.OnClickListener {
        public ViewOnClickListenerC5466oOooooOooo() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DrawerPopupView drawerPopupView = DrawerPopupView.this;
            C6585oOooooOooo c6585oOooooOooo = drawerPopupView.f13418oOOoooOOoo;
            if (c6585oOooooOooo != null) {
                O0O0oO0O0o o0O0oO0O0o = c6585oOooooOooo.f18481O0oOoO0oOo;
                if (o0O0oO0O0o != null) {
                    o0O0oO0O0o.mo18660oOooooOooo(drawerPopupView);
                }
                if (DrawerPopupView.this.f13418oOOoooOOoo.f18514oOooooOooo.booleanValue()) {
                    DrawerPopupView.this.mo11970O0oo0O0oo0();
                }
            }
        }
    }

    public DrawerPopupView(@NonNull Context context) {
        super(context);
        this.f13465Oo0o0Oo0o0 = 0.0f;
        this.f13466Oo0oOOo0oO = new Paint();
        this.f13468OoO0oOoO0o = new ArgbEvaluator();
        this.f13467OoO0OOoO0O = 0;
        this.f13470OoOO0OoOO0 = 0;
        this.f13463Oo0OOOo0OO = (PopupDrawerLayout) findViewById(R$id.drawerLayout);
        this.f13464Oo0OoOo0Oo = (FrameLayout) findViewById(R$id.drawerContentContainer);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public void mo11970O0oo0O0oo0() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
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
        m12003OooooOoooo(false);
        this.f13463Oo0OOOo0OO.close();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0oooŷO0oooـŷ */
    public void mo11971O0oooO0ooo() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo != null && c6585oOooooOooo.f18480O0oOOO0oOO.booleanValue()) {
            KeyboardUtils.m12053oOoOoOoO(this);
        }
        this.f13408O0oO0O0oO0.removeCallbacks(this.f13414OOOoOOOo);
        this.f13408O0oO0O0oO0.postDelayed(this.f13414OOOoOOOo, 0L);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OOo0ŻOOo0૭Ż */
    public void mo11974OOo0OOo0() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo11952OOoOOOoO() {
        super.mo11952OOoOOOoO();
        View childAt = this.f13464Oo0OoOo0Oo.getChildAt(0);
        if (childAt == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        if (this.f13418oOOoooOOoo != null) {
            layoutParams.height = -1;
            if (getPopupWidth() > 0) {
                layoutParams.width = getPopupWidth();
            }
            if (getMaxWidth() > 0) {
                layoutParams.width = Math.min(layoutParams.width, getMaxWidth());
            }
            childAt.setLayoutParams(layoutParams);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: Oo00oƀOo00oરƀ */
    public void mo11975Oo00oOo00o() {
        this.f13463Oo0OOOo0OO.open();
        m12003OooooOoooo(true);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() {
        super.mo11953OoO0OoO0();
        if (this.f13464Oo0OoOo0Oo.getChildCount() == 0) {
            m12004OoooOooo();
        }
        this.f13463Oo0OOOo0OO.isDismissOnTouchOutside = this.f13418oOOoooOOoo.f18514oOooooOooo.booleanValue();
        this.f13463Oo0OOOo0OO.setOnCloseListener(new oOooOoOooO());
        getPopupImplView().setTranslationX(this.f13418oOOoooOOoo.f18490Oo0OoOo0Oo);
        getPopupImplView().setTranslationY(this.f13418oOOoooOOoo.f18491Oo0o0Oo0o0);
        PopupDrawerLayout popupDrawerLayout = this.f13463Oo0OOOo0OO;
        oOOoooOOoo oooooooooo = this.f13418oOOoooOOoo.f18484O0ooO0oo;
        if (oooooooooo == null) {
            oooooooooo = oOOoooOOoo.Left;
        }
        popupDrawerLayout.setDrawerPosition(oooooooooo);
        PopupDrawerLayout popupDrawerLayout2 = this.f13463Oo0OOOo0OO;
        popupDrawerLayout2.enableDrag = this.f13418oOOoooOOoo.f18492Oo0oOOo0oO;
        popupDrawerLayout2.getChildAt(0).setOnClickListener(new ViewOnClickListenerC5466oOooooOooo());
    }

    /* renamed from: OooooƞOooooלƞ */
    public void m12003OooooOoooo(boolean z) {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null || !c6585oOooooOooo.f18483O0oooO0ooo.booleanValue()) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.f13468OoO0oOoO0o, Integer.valueOf(z ? 0 : getStatusBarBgColor()), Integer.valueOf(z ? getStatusBarBgColor() : 0));
        valueAnimatorOfObject.addUpdateListener(new oOoOoOoO());
        valueAnimatorOfObject.setDuration(getAnimationDuration()).start();
    }

    /* renamed from: OoooƝOoooैƝ */
    public void m12004OoooOooo() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f13464Oo0OoOo0Oo, false);
        this.f13464Oo0OoOo0Oo.addView(viewInflate);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        if (this.f13418oOOoooOOoo != null) {
            layoutParams.height = -1;
            if (getPopupWidth() > 0) {
                layoutParams.width = getPopupWidth();
            }
            if (getMaxWidth() > 0) {
                layoutParams.width = Math.min(layoutParams.width, getMaxWidth());
            }
            viewInflate.setLayoutParams(layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null || !c6585oOooooOooo.f18483O0oooO0ooo.booleanValue()) {
            return;
        }
        if (this.f13469OoO0OoO0 == null) {
            this.f13469OoO0OoO0 = new Rect(0, 0, getMeasuredWidth(), getStatusBarHeight());
        }
        this.f13466Oo0oOOo0oO.setColor(((Integer) this.f13468OoO0oOoO0o.evaluate(this.f13465Oo0o0Oo0o0, Integer.valueOf(this.f13470OoOO0OoOO0), Integer.valueOf(getStatusBarBgColor()))).intValue());
        canvas.drawRect(this.f13469OoO0OoO0, this.f13466Oo0oOOo0oO);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_drawer_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public p177o000o000.oOoOoOoO getPopupAnimator() {
        return null;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public View getPopupImplView() {
        return this.f13464Oo0OoOo0Oo.getChildAt(0);
    }
}
