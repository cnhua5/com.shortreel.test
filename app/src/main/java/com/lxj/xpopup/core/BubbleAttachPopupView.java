package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.util.O000oO000o;
import com.lxj.xpopup.widget.BubbleLayout;
import p166OoooOooo.oOooOoOooO;
import p291oo00Ooo00O.C6585oOooooOooo;

/* loaded from: classes6.dex */
public abstract class BubbleAttachPopupView extends BasePopupView {

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public int f13435Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public int f13436Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public BubbleLayout f13437Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public boolean f13438Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public float f13439OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public float f13440OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ */
    public boolean f13441OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public float f13442OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public float f13443OoOoOOoOoO;

    /* renamed from: OoOoƒOoOoतƒ */
    public int f13444OoOoOoOo;

    /* renamed from: com.lxj.xpopup.core.BubbleAttachPopupView$oOOooşoOOooವş */
    public class oOOoooOOoo implements Runnable {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ boolean f13445O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ Rect f13447oOOoooOOoo;

        public oOOoooOOoo(Rect rect, boolean z) {
            this.f13447oOOoooOOoo = rect;
            this.f13445O000oO000o = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            BubbleAttachPopupView bubbleAttachPopupView = BubbleAttachPopupView.this;
            C6585oOooooOooo c6585oOooooOooo = bubbleAttachPopupView.f13418oOOoooOOoo;
            if (c6585oOooooOooo == null) {
                return;
            }
            if (c6585oOooooOooo.f18495OoO0OoO0) {
                Rect rect = this.f13447oOOoooOOoo;
                bubbleAttachPopupView.f13440OoO0oOoO0o = (((rect.left + rect.right) / 2.0f) + bubbleAttachPopupView.f13436Oo0OoOo0Oo) - (bubbleAttachPopupView.getPopupContentView().getMeasuredWidth() / 2.0f);
            } else if (this.f13445O000oO000o) {
                if (bubbleAttachPopupView.f13441OoO0OoO0) {
                    int iM12065O0oO0O0oO0 = O000oO000o.m12065O0oO0O0oO0(bubbleAttachPopupView.getContext()) - this.f13447oOOoooOOoo.right;
                    BubbleAttachPopupView bubbleAttachPopupView2 = BubbleAttachPopupView.this;
                    bubbleAttachPopupView.f13440OoO0oOoO0o = -((iM12065O0oO0O0oO0 - bubbleAttachPopupView2.f13436Oo0OoOo0Oo) - bubbleAttachPopupView2.f13437Oo0o0Oo0o0.getShadowRadius());
                } else {
                    int iM12065O0oO0O0oO02 = O000oO000o.m12065O0oO0O0oO0(bubbleAttachPopupView.getContext()) - this.f13447oOOoooOOoo.left;
                    BubbleAttachPopupView bubbleAttachPopupView3 = BubbleAttachPopupView.this;
                    bubbleAttachPopupView.f13440OoO0oOoO0o = -(((iM12065O0oO0O0oO02 + bubbleAttachPopupView3.f13436Oo0OoOo0Oo) + bubbleAttachPopupView3.f13437Oo0o0Oo0o0.getShadowRadius()) - BubbleAttachPopupView.this.getPopupContentView().getMeasuredWidth());
                }
            } else if (bubbleAttachPopupView.f13441OoO0OoO0) {
                bubbleAttachPopupView.f13440OoO0oOoO0o = ((this.f13447oOOoooOOoo.right + bubbleAttachPopupView.f13436Oo0OoOo0Oo) - bubbleAttachPopupView.getPopupContentView().getMeasuredWidth()) + BubbleAttachPopupView.this.f13437Oo0o0Oo0o0.getShadowRadius();
            } else {
                bubbleAttachPopupView.f13440OoO0oOoO0o = (this.f13447oOOoooOOoo.left + bubbleAttachPopupView.f13436Oo0OoOo0Oo) - bubbleAttachPopupView.f13437Oo0o0Oo0o0.getShadowRadius();
            }
            if (BubbleAttachPopupView.this.m11996o0000o0000()) {
                BubbleAttachPopupView.this.f13439OoO0OOoO0O = (this.f13447oOOoooOOoo.top - r0.getPopupContentView().getMeasuredHeight()) - BubbleAttachPopupView.this.f13435Oo0OOOo0OO;
            } else {
                BubbleAttachPopupView.this.f13439OoO0OOoO0O = this.f13447oOOoooOOoo.bottom + r0.f13435Oo0OOOo0OO;
            }
            if (BubbleAttachPopupView.this.m11996o0000o0000()) {
                BubbleAttachPopupView.this.f13437Oo0o0Oo0o0.setLook(BubbleLayout.Look.BOTTOM);
            } else {
                BubbleAttachPopupView.this.f13437Oo0o0Oo0o0.setLook(BubbleLayout.Look.TOP);
            }
            BubbleAttachPopupView bubbleAttachPopupView4 = BubbleAttachPopupView.this;
            if (bubbleAttachPopupView4.f13418oOOoooOOoo.f18495OoO0OoO0) {
                bubbleAttachPopupView4.f13437Oo0o0Oo0o0.setLookPositionCenter(true);
            } else if (!this.f13445O000oO000o) {
                BubbleLayout bubbleLayout = bubbleAttachPopupView4.f13437Oo0o0Oo0o0;
                Rect rect2 = this.f13447oOOoooOOoo;
                bubbleLayout.setLookPosition(Math.max(0, (int) (((rect2.right - (rect2.width() / 2)) - BubbleAttachPopupView.this.f13440OoO0oOoO0o) - (r3.f13437Oo0o0Oo0o0.mLookWidth / 2))));
            } else if (bubbleAttachPopupView4.f13441OoO0OoO0) {
                BubbleLayout bubbleLayout2 = bubbleAttachPopupView4.f13437Oo0o0Oo0o0;
                float fWidth = (-bubbleAttachPopupView4.f13440OoO0oOoO0o) - (this.f13447oOOoooOOoo.width() / 2);
                BubbleAttachPopupView bubbleAttachPopupView5 = BubbleAttachPopupView.this;
                bubbleLayout2.setLookPosition(Math.max(0, (int) ((fWidth - bubbleAttachPopupView5.f13436Oo0OoOo0Oo) + (bubbleAttachPopupView5.f13437Oo0o0Oo0o0.mLookWidth / 2))));
            } else {
                BubbleLayout bubbleLayout3 = bubbleAttachPopupView4.f13437Oo0o0Oo0o0;
                int iWidth = this.f13447oOOoooOOoo.width() / 2;
                BubbleAttachPopupView bubbleAttachPopupView6 = BubbleAttachPopupView.this;
                bubbleLayout3.setLookPosition(Math.max(0, (iWidth - bubbleAttachPopupView6.f13436Oo0OoOo0Oo) + (bubbleAttachPopupView6.f13437Oo0o0Oo0o0.mLookWidth / 2)));
            }
            BubbleAttachPopupView.this.f13437Oo0o0Oo0o0.invalidate();
            BubbleAttachPopupView.this.getPopupContentView().setTranslationX(BubbleAttachPopupView.this.f13440OoO0oOoO0o);
            BubbleAttachPopupView.this.getPopupContentView().setTranslationY(BubbleAttachPopupView.this.f13439OoO0OOoO0O);
            BubbleAttachPopupView.this.m11993OoooOOoooO();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BubbleAttachPopupView$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements Runnable {

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ boolean f13449oOOoooOOoo;

        public oOoOoOoO(boolean z) {
            this.f13449oOOoooOOoo = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            BubbleAttachPopupView bubbleAttachPopupView = BubbleAttachPopupView.this;
            C6585oOooooOooo c6585oOooooOooo = bubbleAttachPopupView.f13418oOOoooOOoo;
            if (c6585oOooooOooo == null) {
                return;
            }
            if (c6585oOooooOooo.f18495OoO0OoO0) {
                bubbleAttachPopupView.f13440OoO0oOoO0o = (c6585oOooooOooo.f18474O0Oo0O0Oo0.x + bubbleAttachPopupView.f13436Oo0OoOo0Oo) - (bubbleAttachPopupView.getPopupContentView().getMeasuredWidth() / 2.0f);
            } else if (this.f13449oOOoooOOoo) {
                bubbleAttachPopupView.f13440OoO0oOoO0o = -(((O000oO000o.m12065O0oO0O0oO0(bubbleAttachPopupView.getContext()) - BubbleAttachPopupView.this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x) - r2.f13436Oo0OoOo0Oo) - (r2.getPopupContentView().getMeasuredWidth() / 2.0f));
            } else {
                bubbleAttachPopupView.f13440OoO0oOoO0o = ((c6585oOooooOooo.f18474O0Oo0O0Oo0.x + bubbleAttachPopupView.f13436Oo0OoOo0Oo) - bubbleAttachPopupView.getPopupContentView().getMeasuredWidth()) + BubbleAttachPopupView.this.f13437Oo0o0Oo0o0.getShadowRadius();
            }
            if (BubbleAttachPopupView.this.m11996o0000o0000()) {
                BubbleAttachPopupView bubbleAttachPopupView2 = BubbleAttachPopupView.this;
                bubbleAttachPopupView2.f13439OoO0OOoO0O = (bubbleAttachPopupView2.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y - bubbleAttachPopupView2.getPopupContentView().getMeasuredHeight()) - BubbleAttachPopupView.this.f13435Oo0OOOo0OO;
            } else {
                BubbleAttachPopupView bubbleAttachPopupView3 = BubbleAttachPopupView.this;
                bubbleAttachPopupView3.f13439OoO0OOoO0O = bubbleAttachPopupView3.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y + bubbleAttachPopupView3.f13435Oo0OOOo0OO;
            }
            BubbleAttachPopupView bubbleAttachPopupView4 = BubbleAttachPopupView.this;
            if (bubbleAttachPopupView4.f13418oOOoooOOoo.f18495OoO0OoO0) {
                bubbleAttachPopupView4.f13437Oo0o0Oo0o0.setLookPositionCenter(true);
            } else if (bubbleAttachPopupView4.m11996o0000o0000()) {
                BubbleAttachPopupView.this.f13437Oo0o0Oo0o0.setLook(BubbleLayout.Look.BOTTOM);
            } else {
                BubbleAttachPopupView.this.f13437Oo0o0Oo0o0.setLook(BubbleLayout.Look.TOP);
            }
            BubbleAttachPopupView bubbleAttachPopupView5 = BubbleAttachPopupView.this;
            bubbleAttachPopupView5.f13437Oo0o0Oo0o0.setLookPosition(Math.max(0, (int) (((bubbleAttachPopupView5.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x - bubbleAttachPopupView5.f13436Oo0OoOo0Oo) - bubbleAttachPopupView5.f13440OoO0oOoO0o) - (r1.mLookWidth / 2))));
            BubbleAttachPopupView.this.f13437Oo0o0Oo0o0.invalidate();
            BubbleAttachPopupView.this.getPopupContentView().setTranslationX(BubbleAttachPopupView.this.f13440OoO0oOoO0o);
            BubbleAttachPopupView.this.getPopupContentView().setTranslationY(BubbleAttachPopupView.this.f13439OoO0OOoO0O);
            BubbleAttachPopupView.this.m11993OoooOOoooO();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BubbleAttachPopupView$oOooOęoOooOၑę */
    public class RunnableC5463oOooOoOooO implements Runnable {
        public RunnableC5463oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BubbleAttachPopupView.this.mo11994OooooOoooo();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BubbleAttachPopupView$oOoooĚoOoooюĚ */
    public class RunnableC5464oOooooOooo implements Runnable {
        public RunnableC5464oOooooOooo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BubbleAttachPopupView.this.mo11994OooooOoooo();
        }
    }

    public BubbleAttachPopupView(@NonNull Context context) {
        super(context);
        this.f13435Oo0OOOo0OO = 0;
        this.f13436Oo0OoOo0Oo = 0;
        this.f13440OoO0oOoO0o = 0.0f;
        this.f13439OoO0OOoO0O = 0.0f;
        this.f13442OoOO0OoOO0 = O000oO000o.m12064O0o0oO0o0o(getContext());
        this.f13444OoOoOoOo = O000oO000o.m12062O0o00O0o00(getContext(), 10.0f);
        this.f13443OoOoOOoOoO = 0.0f;
        this.f13437Oo0o0Oo0o0 = (BubbleLayout) findViewById(R$id.bubbleContainer);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo11952OOoOOOoO() {
        super.mo11952OOoOOOoO();
        O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new RunnableC5464oOooooOooo());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() {
        super.mo11953OoO0OoO0();
        if (this.f13437Oo0o0Oo0o0.getChildCount() == 0) {
            m11995OoooOooo();
        }
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo.f18471O00ooO00oo == null && c6585oOooooOooo.f18474O0Oo0O0Oo0 == null) {
            throw new IllegalArgumentException("atView() or watchView() must be called for BubbleAttachPopupView before show()！");
        }
        this.f13437Oo0o0Oo0o0.setElevation(O000oO000o.m12062O0o00O0o00(getContext(), 10.0f));
        this.f13437Oo0o0Oo0o0.setShadowRadius(O000oO000o.m12062O0o00O0o00(getContext(), 0.0f));
        C6585oOooooOooo c6585oOooooOooo2 = this.f13418oOOoooOOoo;
        this.f13435Oo0OOOo0OO = c6585oOooooOooo2.f18491Oo0o0Oo0o0;
        this.f13436Oo0OoOo0Oo = c6585oOooooOooo2.f18490Oo0OoOo0Oo;
        O000oO000o.m12056O000oO000o((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new RunnableC5463oOooOoOooO());
    }

    /* renamed from: OoooOƟOoooOˡƟ */
    public void m11993OoooOOoooO() {
        m11979Oo0oOOo0oO();
        mo11975Oo00oOo00o();
        m11973OOOoOOOo();
    }

    /* renamed from: OooooƞOooooלƞ */
    public void mo11994OooooOoooo() {
        int iM12068O0oo0O0oo0;
        int i;
        float fM12068O0oo0O0oo0;
        int i2;
        if (this.f13418oOOoooOOoo == null) {
            return;
        }
        this.f13442OoOO0OoOO0 = O000oO000o.m12064O0o0oO0o0o(getContext()) - this.f13444OoOoOoOo;
        boolean zM12072OOo0OOo0 = O000oO000o.m12072OOo0OOo0(getContext());
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo.f18474O0Oo0O0Oo0 != null) {
            PointF pointF = oOooOoOooO.f4780O0OOoO0OOo;
            if (pointF != null) {
                c6585oOooooOooo.f18474O0Oo0O0Oo0 = pointF;
            }
            c6585oOooooOooo.f18474O0Oo0O0Oo0.x -= getActivityContentLeft();
            float f = this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y;
            this.f13443OoOoOOoOoO = f;
            if (f + getPopupContentView().getMeasuredHeight() > this.f13442OoOO0OoOO0) {
                this.f13438Oo0oOOo0oO = this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y > ((float) O000oO000o.m12068O0oo0O0oo0(getContext())) / 2.0f;
            } else {
                this.f13438Oo0oOOo0oO = false;
            }
            this.f13441OoO0OoO0 = this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x > ((float) O000oO000o.m12065O0oO0O0oO0(getContext())) / 2.0f;
            ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
            if (m11996o0000o0000()) {
                fM12068O0oo0O0oo0 = this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y - getStatusBarHeight();
                i2 = this.f13444OoOoOoOo;
            } else {
                fM12068O0oo0O0oo0 = O000oO000o.m12068O0oo0O0oo0(getContext()) - this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y;
                i2 = this.f13444OoOoOoOo;
            }
            int i3 = (int) (fM12068O0oo0O0oo0 - i2);
            int iM12065O0oO0O0oO0 = (int) ((this.f13441OoO0OoO0 ? this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x : O000oO000o.m12065O0oO0O0oO0(getContext()) - this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x) - this.f13444OoOoOoOo);
            if (getPopupContentView().getMeasuredHeight() > i3) {
                layoutParams.height = i3;
            }
            if (getPopupContentView().getMeasuredWidth() > iM12065O0oO0O0oO0) {
                layoutParams.width = iM12065O0oO0O0oO0;
            }
            getPopupContentView().setLayoutParams(layoutParams);
            getPopupContentView().post(new oOoOoOoO(zM12072OOo0OOo0));
            return;
        }
        Rect rectM18546oOooOoOooO = c6585oOooooOooo.m18546oOooOoOooO();
        rectM18546oOooOoOooO.left -= getActivityContentLeft();
        int activityContentLeft = rectM18546oOooOoOooO.right - getActivityContentLeft();
        rectM18546oOooOoOooO.right = activityContentLeft;
        int i4 = (rectM18546oOooOoOooO.left + activityContentLeft) / 2;
        boolean z = ((float) (rectM18546oOooOoOooO.bottom + getPopupContentView().getMeasuredHeight())) > this.f13442OoOO0OoOO0;
        this.f13443OoOoOOoOoO = (rectM18546oOooOoOooO.top + rectM18546oOooOoOooO.bottom) / 2.0f;
        if (z) {
            this.f13438Oo0oOOo0oO = true;
        } else {
            this.f13438Oo0oOOo0oO = false;
        }
        this.f13441OoO0OoO0 = i4 > O000oO000o.m12065O0oO0O0oO0(getContext()) / 2;
        ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
        if (m11996o0000o0000()) {
            iM12068O0oo0O0oo0 = rectM18546oOooOoOooO.top - getStatusBarHeight();
            i = this.f13444OoOoOoOo;
        } else {
            iM12068O0oo0O0oo0 = O000oO000o.m12068O0oo0O0oo0(getContext()) - rectM18546oOooOoOooO.bottom;
            i = this.f13444OoOoOoOo;
        }
        int i5 = iM12068O0oo0O0oo0 - i;
        int iM12065O0oO0O0oO02 = (this.f13441OoO0OoO0 ? rectM18546oOooOoOooO.right : O000oO000o.m12065O0oO0O0oO0(getContext()) - rectM18546oOooOoOooO.left) - this.f13444OoOoOoOo;
        if (getPopupContentView().getMeasuredHeight() > i5) {
            layoutParams2.height = i5;
        }
        if (getPopupContentView().getMeasuredWidth() > iM12065O0oO0O0oO02) {
            layoutParams2.width = iM12065O0oO0O0oO02;
        }
        getPopupContentView().setLayoutParams(layoutParams2);
        getPopupContentView().post(new oOOoooOOoo(rectM18546oOooOoOooO, zM12072OOo0OOo0));
    }

    /* renamed from: OoooƝOoooैƝ */
    public void m11995OoooOooo() {
        this.f13437Oo0o0Oo0o0.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f13437Oo0o0Oo0o0, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_bubble_attach_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public p177o000o000.oOoOoOoO getPopupAnimator() {
        return new p177o000o000.oOOoooOOoo(getPopupContentView(), getAnimationDuration(), p305oo0oo0.oOoOoOoO.ScaleAlphaFromCenter);
    }

    /* renamed from: o0000Ơo0000ୋƠ */
    public boolean m11996o0000o0000() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        return c6585oOooooOooo.f18502Ooo0oOoo0o ? this.f13443OoOoOOoOoO > ((float) (O000oO000o.m12064O0o0oO0o0o(getContext()) / 2)) : (this.f13438Oo0oOOo0oO || c6585oOooooOooo.f18484O0ooO0oo == p305oo0oo0.oOOoooOOoo.Top) && c6585oOooooOooo.f18484O0ooO0oo != p305oo0oo0.oOOoooOOoo.Bottom;
    }
}
