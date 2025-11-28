package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.util.O000oO000o;
import com.lxj.xpopup.widget.BubbleLayout;
import p291oo00Ooo00O.C6585oOooooOooo;
import p305oo0oo0.oOOoooOOoo;

/* loaded from: classes6.dex */
public class BubbleHorizontalAttachPopupView extends BubbleAttachPopupView {

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public float f13452OoOooOoOoo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public float f13453Ooo00Ooo00;

    /* renamed from: com.lxj.xpopup.core.BubbleHorizontalAttachPopupView$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ boolean f13455oOOoooOOoo;

        public oOooOoOooO(boolean z) {
            this.f13455oOOoooOOoo = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            float measuredWidth;
            float fM12065O0oO0O0oO0;
            BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView = BubbleHorizontalAttachPopupView.this;
            if (bubbleHorizontalAttachPopupView.f13418oOOoooOOoo == null) {
                return;
            }
            if (this.f13455oOOoooOOoo) {
                if (bubbleHorizontalAttachPopupView.f13441OoO0OoO0) {
                    fM12065O0oO0O0oO0 = (O000oO000o.m12065O0oO0O0oO0(bubbleHorizontalAttachPopupView.getContext()) - BubbleHorizontalAttachPopupView.this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x) + r2.f13436Oo0OoOo0Oo;
                } else {
                    fM12065O0oO0O0oO0 = ((O000oO000o.m12065O0oO0O0oO0(bubbleHorizontalAttachPopupView.getContext()) - BubbleHorizontalAttachPopupView.this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x) - r2.getPopupContentView().getMeasuredWidth()) - BubbleHorizontalAttachPopupView.this.f13436Oo0OoOo0Oo;
                }
                bubbleHorizontalAttachPopupView.f13452OoOooOoOoo = -fM12065O0oO0O0oO0;
            } else {
                if (bubbleHorizontalAttachPopupView.m11999o00O0o00O0()) {
                    measuredWidth = (BubbleHorizontalAttachPopupView.this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x - r1.getPopupContentView().getMeasuredWidth()) - BubbleHorizontalAttachPopupView.this.f13436Oo0OoOo0Oo;
                } else {
                    measuredWidth = BubbleHorizontalAttachPopupView.this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x + r1.f13436Oo0OoOo0Oo;
                }
                bubbleHorizontalAttachPopupView.f13452OoOooOoOoo = measuredWidth;
            }
            BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView2 = BubbleHorizontalAttachPopupView.this;
            float measuredHeight = bubbleHorizontalAttachPopupView2.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y - (bubbleHorizontalAttachPopupView2.getPopupContentView().getMeasuredHeight() * 0.5f);
            BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView3 = BubbleHorizontalAttachPopupView.this;
            bubbleHorizontalAttachPopupView2.f13453Ooo00Ooo00 = measuredHeight + bubbleHorizontalAttachPopupView3.f13435Oo0OOOo0OO;
            bubbleHorizontalAttachPopupView3.m12000o000oo000o();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BubbleHorizontalAttachPopupView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class RunnableC5465oOooooOooo implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ Rect f13456O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ boolean f13458oOOoooOOoo;

        public RunnableC5465oOooooOooo(boolean z, Rect rect) {
            this.f13458oOOoooOOoo = z;
            this.f13456O000oO000o = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f13458oOOoooOOoo) {
                BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView = BubbleHorizontalAttachPopupView.this;
                bubbleHorizontalAttachPopupView.f13452OoOooOoOoo = -(bubbleHorizontalAttachPopupView.f13441OoO0OoO0 ? (O000oO000o.m12065O0oO0O0oO0(bubbleHorizontalAttachPopupView.getContext()) - this.f13456O000oO000o.left) + BubbleHorizontalAttachPopupView.this.f13436Oo0OoOo0Oo : ((O000oO000o.m12065O0oO0O0oO0(bubbleHorizontalAttachPopupView.getContext()) - this.f13456O000oO000o.right) - BubbleHorizontalAttachPopupView.this.getPopupContentView().getMeasuredWidth()) - BubbleHorizontalAttachPopupView.this.f13436Oo0OoOo0Oo);
            } else {
                BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView2 = BubbleHorizontalAttachPopupView.this;
                bubbleHorizontalAttachPopupView2.f13452OoOooOoOoo = bubbleHorizontalAttachPopupView2.m11999o00O0o00O0() ? (this.f13456O000oO000o.left - BubbleHorizontalAttachPopupView.this.getPopupContentView().getMeasuredWidth()) - BubbleHorizontalAttachPopupView.this.f13436Oo0OoOo0Oo : this.f13456O000oO000o.right + BubbleHorizontalAttachPopupView.this.f13436Oo0OoOo0Oo;
            }
            BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView3 = BubbleHorizontalAttachPopupView.this;
            Rect rect = this.f13456O000oO000o;
            float fHeight = rect.top + ((rect.height() - BubbleHorizontalAttachPopupView.this.getPopupContentView().getMeasuredHeight()) / 2.0f);
            BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView4 = BubbleHorizontalAttachPopupView.this;
            bubbleHorizontalAttachPopupView3.f13453Ooo00Ooo00 = fHeight + bubbleHorizontalAttachPopupView4.f13435Oo0OOOo0OO;
            bubbleHorizontalAttachPopupView4.m12000o000oo000o();
        }
    }

    public BubbleHorizontalAttachPopupView(@NonNull Context context) {
        super(context);
        this.f13452OoOooOoOoo = 0.0f;
        this.f13453Ooo00Ooo00 = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public boolean m11999o00O0o00O0() {
        return (this.f13441OoO0OoO0 || this.f13418oOOoooOOoo.f18484O0ooO0oo == oOOoooOOoo.Left) && this.f13418oOOoooOOoo.f18484O0ooO0oo != oOOoooOOoo.Right;
    }

    @Override // com.lxj.xpopup.core.BubbleAttachPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() {
        this.f13437Oo0o0Oo0o0.setLook(BubbleLayout.Look.LEFT);
        super.mo11953OoO0OoO0();
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        this.f13435Oo0OOOo0OO = c6585oOooooOooo.f18491Oo0o0Oo0o0;
        int iM12062O0o00O0o00 = c6585oOooooOooo.f18490Oo0OoOo0Oo;
        if (iM12062O0o00O0o00 == 0) {
            iM12062O0o00O0o00 = O000oO000o.m12062O0o00O0o00(getContext(), 2.0f);
        }
        this.f13436Oo0OoOo0Oo = iM12062O0o00O0o00;
    }

    @Override // com.lxj.xpopup.core.BubbleAttachPopupView
    /* renamed from: OooooƞOooooלƞ */
    public void mo11994OooooOoooo() {
        int iM12065O0oO0O0oO0;
        int i;
        float fM12065O0oO0O0oO0;
        int i2;
        boolean zM12072OOo0OOo0 = O000oO000o.m12072OOo0OOo0(getContext());
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo.f18474O0Oo0O0Oo0 == null) {
            Rect rectM18546oOooOoOooO = c6585oOooooOooo.m18546oOooOoOooO();
            rectM18546oOooOoOooO.left -= getActivityContentLeft();
            int activityContentLeft = rectM18546oOooOoOooO.right - getActivityContentLeft();
            rectM18546oOooOoOooO.right = activityContentLeft;
            this.f13441OoO0OoO0 = (rectM18546oOooOoOooO.left + activityContentLeft) / 2 > O000oO000o.m12065O0oO0O0oO0(getContext()) / 2;
            ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
            if (zM12072OOo0OOo0) {
                iM12065O0oO0O0oO0 = this.f13441OoO0OoO0 ? rectM18546oOooOoOooO.left : O000oO000o.m12065O0oO0O0oO0(getContext()) - rectM18546oOooOoOooO.right;
                i = this.f13444OoOoOoOo;
            } else {
                iM12065O0oO0O0oO0 = this.f13441OoO0OoO0 ? rectM18546oOooOoOooO.left : O000oO000o.m12065O0oO0O0oO0(getContext()) - rectM18546oOooOoOooO.right;
                i = this.f13444OoOoOoOo;
            }
            int i3 = iM12065O0oO0O0oO0 - i;
            if (getPopupContentView().getMeasuredWidth() > i3) {
                layoutParams.width = Math.max(i3, getPopupWidth());
            }
            getPopupContentView().setLayoutParams(layoutParams);
            getPopupContentView().post(new RunnableC5465oOooooOooo(zM12072OOo0OOo0, rectM18546oOooOoOooO));
            return;
        }
        PointF pointF = p166OoooOooo.oOooOoOooO.f4780O0OOoO0OOo;
        if (pointF != null) {
            c6585oOooooOooo.f18474O0Oo0O0Oo0 = pointF;
        }
        c6585oOooooOooo.f18474O0Oo0O0Oo0.x -= getActivityContentLeft();
        this.f13441OoO0OoO0 = this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x > ((float) O000oO000o.m12065O0oO0O0oO0(getContext())) / 2.0f;
        ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
        if (zM12072OOo0OOo0) {
            fM12065O0oO0O0oO0 = this.f13441OoO0OoO0 ? this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x : O000oO000o.m12065O0oO0O0oO0(getContext()) - this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x;
            i2 = this.f13444OoOoOoOo;
        } else {
            fM12065O0oO0O0oO0 = this.f13441OoO0OoO0 ? this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x : O000oO000o.m12065O0oO0O0oO0(getContext()) - this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x;
            i2 = this.f13444OoOoOoOo;
        }
        int i4 = (int) (fM12065O0oO0O0oO0 - i2);
        if (getPopupContentView().getMeasuredWidth() > i4) {
            layoutParams2.width = Math.max(i4, getPopupWidth());
        }
        getPopupContentView().setLayoutParams(layoutParams2);
        getPopupContentView().post(new oOooOoOooO(zM12072OOo0OOo0));
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public final void m12000o000oo000o() {
        if (m11999o00O0o00O0()) {
            this.f13437Oo0o0Oo0o0.setLook(BubbleLayout.Look.RIGHT);
        } else {
            this.f13437Oo0o0Oo0o0.setLook(BubbleLayout.Look.LEFT);
        }
        if (this.f13435Oo0OOOo0OO == 0) {
            this.f13437Oo0o0Oo0o0.setLookPositionCenter(true);
        } else {
            this.f13437Oo0o0Oo0o0.setLookPosition(Math.max(0, (int) (((r0.getMeasuredHeight() / 2.0f) - this.f13435Oo0OOOo0OO) - (this.f13437Oo0o0Oo0o0.mLookLength / 2))));
        }
        this.f13437Oo0o0Oo0o0.invalidate();
        getPopupContentView().setTranslationX(this.f13452OoOooOoOoo);
        getPopupContentView().setTranslationY(this.f13453Ooo00Ooo00);
        m11993OoooOOoooO();
    }
}
