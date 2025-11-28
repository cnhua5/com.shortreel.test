package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.util.O000oO000o;
import p166OoooOooo.oOooOoOooO;
import p291oo00Ooo00O.C6585oOooooOooo;

/* loaded from: classes6.dex */
public abstract class AttachPopupView extends BasePopupView {

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public int f13382Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public int f13383Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public FrameLayout f13384Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public boolean f13385Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public float f13386OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public float f13387OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ */
    public boolean f13388OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public float f13389OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public float f13390OoOoOOoOoO;

    /* renamed from: OoOoƒOoOoतƒ */
    public int f13391OoOoOoOo;

    /* renamed from: com.lxj.xpopup.core.AttachPopupView$oOOooşoOOooವş */
    public class oOOoooOOoo implements Runnable {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ Rect f13392O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ boolean f13394oOOoooOOoo;

        public oOOoooOOoo(boolean z, Rect rect) {
            this.f13394oOOoooOOoo = z;
            this.f13392O000oO000o = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView attachPopupView = AttachPopupView.this;
            if (attachPopupView.f13418oOOoooOOoo == null) {
                return;
            }
            if (this.f13394oOOoooOOoo) {
                attachPopupView.f13387OoO0oOoO0o = -(attachPopupView.f13388OoO0OoO0 ? ((O000oO000o.m12065O0oO0O0oO0(attachPopupView.getContext()) - this.f13392O000oO000o.left) - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) - AttachPopupView.this.f13383Oo0OoOo0Oo : (O000oO000o.m12065O0oO0O0oO0(attachPopupView.getContext()) - this.f13392O000oO000o.right) + AttachPopupView.this.f13383Oo0OoOo0Oo);
            } else {
                attachPopupView.f13387OoO0oOoO0o = attachPopupView.f13388OoO0OoO0 ? this.f13392O000oO000o.left + attachPopupView.f13383Oo0OoOo0Oo : (this.f13392O000oO000o.right - attachPopupView.getPopupContentView().getMeasuredWidth()) - AttachPopupView.this.f13383Oo0OoOo0Oo;
            }
            AttachPopupView attachPopupView2 = AttachPopupView.this;
            if (attachPopupView2.f13418oOOoooOOoo.f18495OoO0OoO0) {
                if (attachPopupView2.f13388OoO0OoO0) {
                    if (this.f13394oOOoooOOoo) {
                        attachPopupView2.f13387OoO0oOoO0o -= (this.f13392O000oO000o.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                    } else {
                        attachPopupView2.f13387OoO0oOoO0o += (this.f13392O000oO000o.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                    }
                } else if (this.f13394oOOoooOOoo) {
                    attachPopupView2.f13387OoO0oOoO0o += (this.f13392O000oO000o.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                } else {
                    attachPopupView2.f13387OoO0oOoO0o -= (this.f13392O000oO000o.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                }
            }
            if (AttachPopupView.this.m11958o000o000()) {
                AttachPopupView.this.f13386OoO0OOoO0O = (this.f13392O000oO000o.top - r0.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.f13382Oo0OOOo0OO;
            } else {
                AttachPopupView.this.f13386OoO0OOoO0O = this.f13392O000oO000o.bottom + r0.f13382Oo0OOOo0OO;
            }
            AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.f13387OoO0oOoO0o);
            AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.f13386OoO0OOoO0O);
            AttachPopupView.this.m11957o0000o0000();
        }
    }

    /* renamed from: com.lxj.xpopup.core.AttachPopupView$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements Runnable {

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ boolean f13396oOOoooOOoo;

        public oOoOoOoO(boolean z) {
            this.f13396oOOoooOOoo = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            float fM12065O0oO0O0oO0;
            AttachPopupView attachPopupView = AttachPopupView.this;
            C6585oOooooOooo c6585oOooooOooo = attachPopupView.f13418oOOoooOOoo;
            if (c6585oOooooOooo == null) {
                return;
            }
            if (this.f13396oOOoooOOoo) {
                if (attachPopupView.f13388OoO0OoO0) {
                    fM12065O0oO0O0oO0 = ((O000oO000o.m12065O0oO0O0oO0(attachPopupView.getContext()) - AttachPopupView.this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x) - r2.getPopupContentView().getMeasuredWidth()) - AttachPopupView.this.f13383Oo0OoOo0Oo;
                } else {
                    fM12065O0oO0O0oO0 = (O000oO000o.m12065O0oO0O0oO0(attachPopupView.getContext()) - AttachPopupView.this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x) + r2.f13383Oo0OoOo0Oo;
                }
                attachPopupView.f13387OoO0oOoO0o = -fM12065O0oO0O0oO0;
            } else {
                boolean z = attachPopupView.f13388OoO0OoO0;
                float f = c6585oOooooOooo.f18474O0Oo0O0Oo0.x;
                attachPopupView.f13387OoO0oOoO0o = z ? f + attachPopupView.f13383Oo0OoOo0Oo : (f - attachPopupView.getPopupContentView().getMeasuredWidth()) - AttachPopupView.this.f13383Oo0OoOo0Oo;
            }
            AttachPopupView attachPopupView2 = AttachPopupView.this;
            if (attachPopupView2.f13418oOOoooOOoo.f18495OoO0OoO0) {
                if (attachPopupView2.f13388OoO0OoO0) {
                    if (this.f13396oOOoooOOoo) {
                        attachPopupView2.f13387OoO0oOoO0o += attachPopupView2.getPopupContentView().getMeasuredWidth() / 2.0f;
                    } else {
                        attachPopupView2.f13387OoO0oOoO0o -= attachPopupView2.getPopupContentView().getMeasuredWidth() / 2.0f;
                    }
                } else if (this.f13396oOOoooOOoo) {
                    attachPopupView2.f13387OoO0oOoO0o -= attachPopupView2.getPopupContentView().getMeasuredWidth() / 2.0f;
                } else {
                    attachPopupView2.f13387OoO0oOoO0o += attachPopupView2.getPopupContentView().getMeasuredWidth() / 2.0f;
                }
            }
            if (AttachPopupView.this.m11958o000o000()) {
                AttachPopupView attachPopupView3 = AttachPopupView.this;
                attachPopupView3.f13386OoO0OOoO0O = (attachPopupView3.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y - attachPopupView3.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.f13382Oo0OOOo0OO;
            } else {
                AttachPopupView attachPopupView4 = AttachPopupView.this;
                attachPopupView4.f13386OoO0OOoO0O = attachPopupView4.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y + attachPopupView4.f13382Oo0OOOo0OO;
            }
            AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.f13387OoO0oOoO0o);
            AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.f13386OoO0OOoO0O);
            AttachPopupView.this.m11957o0000o0000();
        }
    }

    /* renamed from: com.lxj.xpopup.core.AttachPopupView$oOooOęoOooOၑę */
    public class RunnableC5457oOooOoOooO implements Runnable {
        public RunnableC5457oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView.this.mo11954OoooOOoooO();
        }
    }

    /* renamed from: com.lxj.xpopup.core.AttachPopupView$oOoooĚoOoooюĚ */
    public class RunnableC5458oOooooOooo implements Runnable {
        public RunnableC5458oOooooOooo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView.this.mo11954OoooOOoooO();
        }
    }

    public AttachPopupView(@NonNull Context context) {
        super(context);
        this.f13382Oo0OOOo0OO = 0;
        this.f13383Oo0OoOo0Oo = 0;
        this.f13387OoO0oOoO0o = 0.0f;
        this.f13386OoO0OOoO0O = 0.0f;
        this.f13389OoOO0OoOO0 = O000oO000o.m12064O0o0oO0o0o(getContext());
        this.f13391OoOoOoOo = O000oO000o.m12062O0o00O0o00(getContext(), 10.0f);
        this.f13390OoOoOOoOoO = 0.0f;
        this.f13384Oo0o0Oo0o0 = (FrameLayout) findViewById(R$id.attachPopupContainer);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo11952OOoOOOoO() {
        super.mo11952OOoOOOoO();
        O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new RunnableC5458oOooooOooo());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() {
        super.mo11953OoO0OoO0();
        if (this.f13384Oo0o0Oo0o0.getChildCount() == 0) {
            m11956OoooOooo();
        }
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo.f18471O00ooO00oo == null && c6585oOooooOooo.f18474O0Oo0O0Oo0 == null) {
            throw new IllegalArgumentException("atView() or watchView() must be called for AttachPopupView before show()！");
        }
        this.f13382Oo0OOOo0OO = c6585oOooooOooo.f18491Oo0o0Oo0o0;
        int i = c6585oOooooOooo.f18490Oo0OoOo0Oo;
        this.f13383Oo0OoOo0Oo = i;
        this.f13384Oo0o0Oo0o0.setTranslationX(i);
        this.f13384Oo0o0Oo0o0.setTranslationY(this.f13418oOOoooOOoo.f18491Oo0o0Oo0o0);
        m11955OooooOoooo();
        O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new RunnableC5457oOooOoOooO());
    }

    /* renamed from: OoooOƟOoooOˡƟ */
    public void mo11954OoooOOoooO() {
        if (this.f13418oOOoooOOoo == null) {
            return;
        }
        int navBarHeight = getNavBarHeight();
        this.f13389OoOO0OoOO0 = (O000oO000o.m12064O0o0oO0o0o(getContext()) - this.f13391OoOoOoOo) - navBarHeight;
        boolean zM12072OOo0OOo0 = O000oO000o.m12072OOo0OOo0(getContext());
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo.f18474O0Oo0O0Oo0 != null) {
            PointF pointF = oOooOoOooO.f4780O0OOoO0OOo;
            if (pointF != null) {
                c6585oOooooOooo.f18474O0Oo0O0Oo0 = pointF;
            }
            c6585oOooooOooo.f18474O0Oo0O0Oo0.x -= getActivityContentLeft();
            float f = this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y;
            this.f13390OoOoOOoOoO = f;
            if (f + getPopupContentView().getMeasuredHeight() > this.f13389OoOO0OoOO0) {
                this.f13385Oo0oOOo0oO = this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y > ((float) O000oO000o.m12068O0oo0O0oo0(getContext())) / 2.0f;
            } else {
                this.f13385Oo0oOOo0oO = false;
            }
            this.f13388OoO0OoO0 = this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x < ((float) O000oO000o.m12065O0oO0O0oO0(getContext())) / 2.0f;
            ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
            int statusBarHeight = (int) (m11958o000o000() ? (this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y - getStatusBarHeight()) - this.f13391OoOoOoOo : ((O000oO000o.m12068O0oo0O0oo0(getContext()) - this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y) - this.f13391OoOoOoOo) - navBarHeight);
            int iM12065O0oO0O0oO0 = (int) ((this.f13388OoO0OoO0 ? O000oO000o.m12065O0oO0O0oO0(getContext()) - this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x : this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x) - this.f13391OoOoOoOo);
            if (getPopupContentView().getMeasuredHeight() > statusBarHeight) {
                layoutParams.height = statusBarHeight;
            }
            if (getPopupContentView().getMeasuredWidth() > iM12065O0oO0O0oO0) {
                layoutParams.width = Math.max(iM12065O0oO0O0oO0, getPopupWidth());
            }
            getPopupContentView().setLayoutParams(layoutParams);
            getPopupContentView().post(new oOoOoOoO(zM12072OOo0OOo0));
            return;
        }
        Rect rectM18546oOooOoOooO = c6585oOooooOooo.m18546oOooOoOooO();
        rectM18546oOooOoOooO.left -= getActivityContentLeft();
        int activityContentLeft = rectM18546oOooOoOooO.right - getActivityContentLeft();
        rectM18546oOooOoOooO.right = activityContentLeft;
        int i = (rectM18546oOooOoOooO.left + activityContentLeft) / 2;
        boolean z = ((float) (rectM18546oOooOoOooO.bottom + getPopupContentView().getMeasuredHeight())) > this.f13389OoOO0OoOO0;
        int i2 = rectM18546oOooOoOooO.top;
        this.f13390OoOoOOoOoO = (rectM18546oOooOoOooO.bottom + i2) / 2.0f;
        if (z) {
            int statusBarHeight2 = (i2 - getStatusBarHeight()) - this.f13391OoOoOoOo;
            if (getPopupContentView().getMeasuredHeight() > statusBarHeight2) {
                this.f13385Oo0oOOo0oO = ((float) statusBarHeight2) > this.f13389OoOO0OoOO0 - ((float) rectM18546oOooOoOooO.bottom);
            } else {
                this.f13385Oo0oOOo0oO = true;
            }
        } else {
            this.f13385Oo0oOOo0oO = false;
        }
        this.f13388OoO0OoO0 = i < O000oO000o.m12065O0oO0O0oO0(getContext()) / 2;
        ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
        int statusBarHeight3 = m11958o000o000() ? (rectM18546oOooOoOooO.top - getStatusBarHeight()) - this.f13391OoOoOoOo : ((O000oO000o.m12068O0oo0O0oo0(getContext()) - rectM18546oOooOoOooO.bottom) - this.f13391OoOoOoOo) - navBarHeight;
        int iM12065O0oO0O0oO02 = (this.f13388OoO0OoO0 ? O000oO000o.m12065O0oO0O0oO0(getContext()) - rectM18546oOooOoOooO.left : rectM18546oOooOoOooO.right) - this.f13391OoOoOoOo;
        if (getPopupContentView().getMeasuredHeight() > statusBarHeight3) {
            layoutParams2.height = statusBarHeight3;
        }
        if (getPopupContentView().getMeasuredWidth() > iM12065O0oO0O0oO02) {
            layoutParams2.width = Math.max(iM12065O0oO0O0oO02, getPopupWidth());
        }
        getPopupContentView().setLayoutParams(layoutParams2);
        getPopupContentView().post(new oOOoooOOoo(zM12072OOo0OOo0, rectM18546oOooOoOooO));
    }

    /* renamed from: OooooƞOooooלƞ */
    public void m11955OooooOoooo() {
        Drawable.ConstantState constantState;
        if (this.f13404O0OooO0Ooo) {
            return;
        }
        if (getPopupImplView().getBackground() != null && (constantState = getPopupImplView().getBackground().getConstantState()) != null) {
            this.f13384Oo0o0Oo0o0.setBackground(constantState.newDrawable(getResources()));
            getPopupImplView().setBackground(null);
        }
        this.f13384Oo0o0Oo0o0.setElevation(O000oO000o.m12062O0o00O0o00(getContext(), 10.0f));
    }

    /* renamed from: OoooƝOoooैƝ */
    public void m11956OoooOooo() {
        this.f13384Oo0o0Oo0o0.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f13384Oo0o0Oo0o0, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_attach_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public p177o000o000.oOoOoOoO getPopupAnimator() {
        if (m11958o000o000()) {
            return new p177o000o000.O000oO000o(getPopupContentView(), getAnimationDuration(), this.f13388OoO0OoO0 ? p305oo0oo0.oOoOoOoO.ScrollAlphaFromLeftBottom : p305oo0oo0.oOoOoOoO.ScrollAlphaFromRightBottom);
        }
        return new p177o000o000.O000oO000o(getPopupContentView(), getAnimationDuration(), this.f13388OoO0OoO0 ? p305oo0oo0.oOoOoOoO.ScrollAlphaFromLeftTop : p305oo0oo0.oOoOoOoO.ScrollAlphaFromRightTop);
    }

    /* renamed from: o0000Ơo0000ୋƠ */
    public void m11957o0000o0000() {
        m11979Oo0oOOo0oO();
        mo11975Oo00oOo00o();
        m11973OOOoOOOo();
    }

    /* renamed from: o000ơo000ࠦơ */
    public boolean m11958o000o000() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        return c6585oOooooOooo.f18502Ooo0oOoo0o ? this.f13390OoOoOOoOoO > ((float) (O000oO000o.m12064O0o0oO0o0o(getContext()) / 2)) : (this.f13385Oo0oOOo0oO || c6585oOooooOooo.f18484O0ooO0oo == p305oo0oo0.oOOoooOOoo.Top) && c6585oOooooOooo.f18484O0ooO0oo != p305oo0oo0.oOOoooOOoo.Bottom;
    }
}
