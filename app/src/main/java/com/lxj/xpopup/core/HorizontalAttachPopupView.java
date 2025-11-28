package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.util.O000oO000o;
import p177o000o000.oOoOoOoO;
import p291oo00Ooo00O.C6585oOooooOooo;
import p305oo0oo0.oOOoooOOoo;

/* loaded from: classes6.dex */
public class HorizontalAttachPopupView extends AttachPopupView {

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public float f13474OoOooOoOoo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public float f13475Ooo00Ooo00;

    /* renamed from: com.lxj.xpopup.core.HorizontalAttachPopupView$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ int f13476O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final /* synthetic */ int f13477O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ boolean f13479oOOoooOOoo;

        public oOooOoOooO(boolean z, int i, int i2) {
            this.f13479oOOoooOOoo = z;
            this.f13476O000oO000o = i;
            this.f13477O00ooO00oo = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float f;
            float fM12065O0oO0O0oO0;
            if (this.f13479oOOoooOOoo) {
                HorizontalAttachPopupView horizontalAttachPopupView = HorizontalAttachPopupView.this;
                if (horizontalAttachPopupView.f13388OoO0OoO0) {
                    fM12065O0oO0O0oO0 = (O000oO000o.m12065O0oO0O0oO0(horizontalAttachPopupView.getContext()) - HorizontalAttachPopupView.this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x) + r2.f13383Oo0OoOo0Oo;
                } else {
                    fM12065O0oO0O0oO0 = ((O000oO000o.m12065O0oO0O0oO0(horizontalAttachPopupView.getContext()) - HorizontalAttachPopupView.this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x) - r2.getPopupContentView().getMeasuredWidth()) - HorizontalAttachPopupView.this.f13383Oo0OoOo0Oo;
                }
                horizontalAttachPopupView.f13474OoOooOoOoo = -fM12065O0oO0O0oO0;
            } else {
                HorizontalAttachPopupView horizontalAttachPopupView2 = HorizontalAttachPopupView.this;
                if (horizontalAttachPopupView2.m12006o000oo000o()) {
                    f = (HorizontalAttachPopupView.this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x - this.f13476O000oO000o) - r1.f13383Oo0OoOo0Oo;
                } else {
                    f = HorizontalAttachPopupView.this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x + r1.f13383Oo0OoOo0Oo;
                }
                horizontalAttachPopupView2.f13474OoOooOoOoo = f;
            }
            HorizontalAttachPopupView horizontalAttachPopupView3 = HorizontalAttachPopupView.this;
            horizontalAttachPopupView3.f13475Ooo00Ooo00 = (horizontalAttachPopupView3.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.y - (this.f13477O00ooO00oo * 0.5f)) + horizontalAttachPopupView3.f13382Oo0OOOo0OO;
            horizontalAttachPopupView3.getPopupContentView().setTranslationX(HorizontalAttachPopupView.this.f13474OoOooOoOoo);
            HorizontalAttachPopupView.this.getPopupContentView().setTranslationY(HorizontalAttachPopupView.this.f13475Ooo00Ooo00);
            HorizontalAttachPopupView.this.m11957o0000o0000();
        }
    }

    /* renamed from: com.lxj.xpopup.core.HorizontalAttachPopupView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class RunnableC5467oOooooOooo implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ Rect f13480O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final /* synthetic */ int f13481O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final /* synthetic */ int f13482O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ boolean f13484oOOoooOOoo;

        public RunnableC5467oOooooOooo(boolean z, Rect rect, int i, int i2) {
            this.f13484oOOoooOOoo = z;
            this.f13480O000oO000o = rect;
            this.f13481O00ooO00oo = i;
            this.f13482O0O0oO0O0o = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f13484oOOoooOOoo) {
                HorizontalAttachPopupView horizontalAttachPopupView = HorizontalAttachPopupView.this;
                horizontalAttachPopupView.f13474OoOooOoOoo = -(horizontalAttachPopupView.f13388OoO0OoO0 ? (O000oO000o.m12065O0oO0O0oO0(horizontalAttachPopupView.getContext()) - this.f13480O000oO000o.left) + HorizontalAttachPopupView.this.f13383Oo0OoOo0Oo : ((O000oO000o.m12065O0oO0O0oO0(horizontalAttachPopupView.getContext()) - this.f13480O000oO000o.right) - HorizontalAttachPopupView.this.getPopupContentView().getMeasuredWidth()) - HorizontalAttachPopupView.this.f13383Oo0OoOo0Oo);
            } else {
                HorizontalAttachPopupView horizontalAttachPopupView2 = HorizontalAttachPopupView.this;
                horizontalAttachPopupView2.f13474OoOooOoOoo = horizontalAttachPopupView2.m12006o000oo000o() ? (this.f13480O000oO000o.left - this.f13481O00ooO00oo) - HorizontalAttachPopupView.this.f13383Oo0OoOo0Oo : this.f13480O000oO000o.right + HorizontalAttachPopupView.this.f13383Oo0OoOo0Oo;
            }
            HorizontalAttachPopupView horizontalAttachPopupView3 = HorizontalAttachPopupView.this;
            Rect rect = this.f13480O000oO000o;
            float fHeight = rect.top + ((rect.height() - this.f13482O0O0oO0O0o) / 2.0f);
            HorizontalAttachPopupView horizontalAttachPopupView4 = HorizontalAttachPopupView.this;
            horizontalAttachPopupView3.f13475Ooo00Ooo00 = fHeight + horizontalAttachPopupView4.f13382Oo0OOOo0OO;
            horizontalAttachPopupView4.getPopupContentView().setTranslationX(HorizontalAttachPopupView.this.f13474OoOooOoOoo);
            HorizontalAttachPopupView.this.getPopupContentView().setTranslationY(HorizontalAttachPopupView.this.f13475Ooo00Ooo00);
            HorizontalAttachPopupView.this.m11957o0000o0000();
        }
    }

    public HorizontalAttachPopupView(@NonNull Context context) {
        super(context);
        this.f13474OoOooOoOoo = 0.0f;
        this.f13475Ooo00Ooo00 = 0.0f;
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() {
        super.mo11953OoO0OoO0();
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        this.f13382Oo0OOOo0OO = c6585oOooooOooo.f18491Oo0o0Oo0o0;
        int iM12062O0o00O0o00 = c6585oOooooOooo.f18490Oo0OoOo0Oo;
        if (iM12062O0o00O0o00 == 0) {
            iM12062O0o00O0o00 = O000oO000o.m12062O0o00O0o00(getContext(), 2.0f);
        }
        this.f13383Oo0OoOo0Oo = iM12062O0o00O0o00;
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    /* renamed from: OoooOƟOoooOˡƟ */
    public void mo11954OoooOOoooO() {
        int iM12065O0oO0O0oO0;
        int i;
        float fM12065O0oO0O0oO0;
        int i2;
        if (this.f13418oOOoooOOoo == null) {
            return;
        }
        boolean zM12072OOo0OOo0 = O000oO000o.m12072OOo0OOo0(getContext());
        int measuredWidth = getPopupContentView().getMeasuredWidth();
        int measuredHeight = getPopupContentView().getMeasuredHeight();
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo.f18474O0Oo0O0Oo0 == null) {
            Rect rectM18546oOooOoOooO = c6585oOooooOooo.m18546oOooOoOooO();
            rectM18546oOooOoOooO.left -= getActivityContentLeft();
            int activityContentLeft = rectM18546oOooOoOooO.right - getActivityContentLeft();
            rectM18546oOooOoOooO.right = activityContentLeft;
            this.f13388OoO0OoO0 = (rectM18546oOooOoOooO.left + activityContentLeft) / 2 > O000oO000o.m12065O0oO0O0oO0(getContext()) / 2;
            ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
            if (zM12072OOo0OOo0) {
                iM12065O0oO0O0oO0 = this.f13388OoO0OoO0 ? rectM18546oOooOoOooO.left : O000oO000o.m12065O0oO0O0oO0(getContext()) - rectM18546oOooOoOooO.right;
                i = this.f13391OoOoOoOo;
            } else {
                iM12065O0oO0O0oO0 = this.f13388OoO0OoO0 ? rectM18546oOooOoOooO.left : O000oO000o.m12065O0oO0O0oO0(getContext()) - rectM18546oOooOoOooO.right;
                i = this.f13391OoOoOoOo;
            }
            int i3 = iM12065O0oO0O0oO0 - i;
            if (getPopupContentView().getMeasuredWidth() > i3) {
                layoutParams.width = Math.max(i3, getPopupWidth());
            }
            getPopupContentView().setLayoutParams(layoutParams);
            getPopupContentView().post(new RunnableC5467oOooooOooo(zM12072OOo0OOo0, rectM18546oOooOoOooO, measuredWidth, measuredHeight));
            return;
        }
        PointF pointF = p166OoooOooo.oOooOoOooO.f4780O0OOoO0OOo;
        if (pointF != null) {
            c6585oOooooOooo.f18474O0Oo0O0Oo0 = pointF;
        }
        c6585oOooooOooo.f18474O0Oo0O0Oo0.x -= getActivityContentLeft();
        this.f13388OoO0OoO0 = this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x > ((float) O000oO000o.m12065O0oO0O0oO0(getContext())) / 2.0f;
        ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
        if (zM12072OOo0OOo0) {
            fM12065O0oO0O0oO0 = this.f13388OoO0OoO0 ? this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x : O000oO000o.m12065O0oO0O0oO0(getContext()) - this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x;
            i2 = this.f13391OoOoOoOo;
        } else {
            fM12065O0oO0O0oO0 = this.f13388OoO0OoO0 ? this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x : O000oO000o.m12065O0oO0O0oO0(getContext()) - this.f13418oOOoooOOoo.f18474O0Oo0O0Oo0.x;
            i2 = this.f13391OoOoOoOo;
        }
        int i4 = (int) (fM12065O0oO0O0oO0 - i2);
        if (getPopupContentView().getMeasuredWidth() > i4) {
            layoutParams2.width = Math.max(i4, getPopupWidth());
        }
        getPopupContentView().setLayoutParams(layoutParams2);
        getPopupContentView().post(new oOooOoOooO(zM12072OOo0OOo0, measuredWidth, measuredHeight));
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public oOoOoOoO getPopupAnimator() {
        return m12006o000oo000o() ? new p177o000o000.O000oO000o(getPopupContentView(), getAnimationDuration(), p305oo0oo0.oOoOoOoO.ScrollAlphaFromRight) : new p177o000o000.O000oO000o(getPopupContentView(), getAnimationDuration(), p305oo0oo0.oOoOoOoO.ScrollAlphaFromLeft);
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public final boolean m12006o000oo000o() {
        return (this.f13388OoO0OoO0 || this.f13418oOOoooOOoo.f18484O0ooO0oo == oOOoooOOoo.Left) && this.f13418oOOoooOOoo.f18484O0ooO0oo != oOOoooOOoo.Right;
    }
}
