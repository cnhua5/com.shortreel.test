package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.util.O000oO000o;
import com.lxj.xpopup.widget.PositionPopupContainer;
import p177o000o000.oOOoooOOoo;
import p291oo00Ooo00O.C6585oOooooOooo;
import p305oo0oo0.EnumC6602oOooOoOooO;

/* loaded from: classes6.dex */
public class PositionPopupView extends BasePopupView {

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public PositionPopupContainer f13516Oo0OOOo0OO;

    /* renamed from: com.lxj.xpopup.core.PositionPopupView$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements Runnable {
        public oOoOoOoO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PositionPopupView.this.m12019OooooOoooo();
        }
    }

    /* renamed from: com.lxj.xpopup.core.PositionPopupView$oOooOęoOooOၑę */
    public class oOooOoOooO implements Runnable {
        public oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PositionPopupView.this.m12019OooooOoooo();
        }
    }

    /* renamed from: com.lxj.xpopup.core.PositionPopupView$oOoooĚoOoooюĚ */
    public class C5471oOooooOooo implements PositionPopupContainer.OnPositionDragListener {
        public C5471oOooooOooo() {
        }

        @Override // com.lxj.xpopup.widget.PositionPopupContainer.OnPositionDragListener
        public void onDismiss() {
            PositionPopupView.this.mo11970O0oo0O0oo0();
        }
    }

    public PositionPopupView(@NonNull Context context) {
        super(context);
        this.f13516Oo0OOOo0OO = (PositionPopupContainer) findViewById(R$id.positionPopupContainer);
        this.f13516Oo0OOOo0OO.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f13516Oo0OOOo0OO, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo11952OOoOOOoO() {
        super.mo11952OOoOOOoO();
        O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new oOoOoOoO());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() {
        super.mo11953OoO0OoO0();
        setClipChildren(false);
        setClipToPadding(false);
        PositionPopupContainer positionPopupContainer = this.f13516Oo0OOOo0OO;
        positionPopupContainer.enableDrag = this.f13418oOOoooOOoo.f18492Oo0oOOo0oO;
        positionPopupContainer.dragOrientation = getDragOrientation();
        O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new oOooOoOooO());
        this.f13516Oo0OOOo0OO.setOnPositionDragChangeListener(new C5471oOooooOooo());
    }

    /* renamed from: OoooOƟOoooOˡƟ */
    public void m12018OoooOOoooO() {
        m11979Oo0oOOo0oO();
        mo11975Oo00oOo00o();
        m11973OOOoOOOo();
    }

    /* renamed from: OooooƞOooooלƞ */
    public final void m12019OooooOoooo() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return;
        }
        if (c6585oOooooOooo.f18495OoO0OoO0) {
            this.f13516Oo0OOOo0OO.setTranslationX((!O000oO000o.m12072OOo0OOo0(getContext()) ? O000oO000o.m12065O0oO0O0oO0(getContext()) - this.f13516Oo0OOOo0OO.getMeasuredWidth() : -(O000oO000o.m12065O0oO0O0oO0(getContext()) - this.f13516Oo0OOOo0OO.getMeasuredWidth())) / 2.0f);
        } else {
            this.f13516Oo0OOOo0OO.setTranslationX(c6585oOooooOooo.f18490Oo0OoOo0Oo);
        }
        this.f13516Oo0OOOo0OO.setTranslationY(this.f13418oOOoooOOoo.f18491Oo0o0Oo0o0);
        m12018OoooOOoooO();
    }

    public EnumC6602oOooOoOooO getDragOrientation() {
        return EnumC6602oOooOoOooO.DragToUp;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_position_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public p177o000o000.oOoOoOoO getPopupAnimator() {
        return new oOOoooOOoo(getPopupContentView(), getAnimationDuration(), p305oo0oo0.oOoOoOoO.ScaleAlphaFromCenter);
    }
}
