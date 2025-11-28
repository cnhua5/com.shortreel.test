package p083OOo0OOo0;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.scwang.smart.refresh.layout.kernel.R$id;
import java.util.LinkedList;
import p078OOOoOOOo.AbstractC1096oOooooOooo;
import p078OOOoOOOo.oOoOoOoO;
import p102Oo00Oo00.InterfaceC1151oOooOoOooO;
import p102Oo00Oo00.O00ooO00oo;
import p192o00o00.InterfaceC6332oOooooOooo;
import p192o00o00.O000oO000o;

/* renamed from: OOo0̡OOo0హ̡.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes6.dex */
public class oOooOoOooO implements InterfaceC6332oOooooOooo, InterfaceC1151oOooOoOooO, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public View f2233O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public View f2234O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public View f2235O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public View f2236O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f2237O0Oo0O0Oo0 = 0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f2238O0OooO0Ooo = true;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f2239O0o00O0o00 = true;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public p072OOOOOOOO.oOooOoOooO f2240O0o0OO0o0O = new p072OOOOOOOO.oOooOoOooO();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public View f2241oOOoooOOoo;

    public oOooOoOooO(View view) {
        this.f2234O00ooO00oo = view;
        this.f2233O000oO000o = view;
        this.f2241oOOoooOOoo = view;
    }

    @Override // p192o00o00.InterfaceC6332oOooooOooo
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean mo1732O000oO000o() {
        return this.f2239O0o00O0o00 && this.f2240O0o0OO0o0O.mo1529oOooOoOooO(this.f2241oOOoooOOoo);
    }

    @Override // p192o00o00.InterfaceC6332oOooooOooo
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void mo1733O00ooO00oo(O000oO000o o000oO000o, View view, View view2) {
        m1738O0o00O0o00(this.f2241oOOoooOOoo, o000oO000o);
        if (view == null && view2 == null) {
            return;
        }
        this.f2235O0O0oO0O0o = view;
        this.f2236O0OOoO0OOo = view2;
        FrameLayout frameLayout = new FrameLayout(this.f2241oOOoooOOoo.getContext());
        int iIndexOfChild = o000oO000o.mo12181oOoOoOoO().getLayout().indexOfChild(this.f2241oOOoooOOoo);
        o000oO000o.mo12181oOoOoOoO().getLayout().removeView(this.f2241oOOoooOOoo);
        frameLayout.addView(this.f2241oOOoooOOoo, 0, new ViewGroup.LayoutParams(-1, -1));
        o000oO000o.mo12181oOoOoOoO().getLayout().addView(frameLayout, iIndexOfChild, this.f2241oOOoooOOoo.getLayoutParams());
        this.f2241oOOoooOOoo = frameLayout;
        if (view != null) {
            view.setTag(R$id.srl_tag, "fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int iIndexOfChild2 = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            layoutParams.height = oOoOoOoO.m1606O0OOoO0OOo(view);
            viewGroup.addView(new Space(this.f2241oOOoooOOoo.getContext()), iIndexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 != null) {
            view2.setTag(R$id.srl_tag, "fixed-bottom");
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
            int iIndexOfChild3 = viewGroup2.indexOfChild(view2);
            viewGroup2.removeView(view2);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
            layoutParams2.height = oOoOoOoO.m1606O0OOoO0OOo(view2);
            viewGroup2.addView(new Space(this.f2241oOOoooOOoo.getContext()), iIndexOfChild3, layoutParams2);
            layoutParams3.gravity = 80;
            frameLayout.addView(view2, 1, layoutParams3);
        }
    }

    @Override // p192o00o00.InterfaceC6332oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public View mo1734O0O0oO0O0o() {
        return this.f2234O00ooO00oo;
    }

    @Override // p192o00o00.InterfaceC6332oOooooOooo
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void mo1735O0OOoO0OOo(O00ooO00oo o00ooO00oo) {
        if (o00ooO00oo instanceof p072OOOOOOOO.oOooOoOooO) {
            this.f2240O0o0OO0o0O = (p072OOOOOOOO.oOooOoOooO) o00ooO00oo;
        } else {
            this.f2240O0o0OO0o0O.f2090oOooooOooo = o00ooO00oo;
        }
    }

    @Override // p192o00o00.InterfaceC6332oOooooOooo
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean mo1736O0Oo0O0Oo0() {
        return this.f2238O0OooO0Ooo && this.f2240O0o0OO0o0O.mo1530oOooooOooo(this.f2241oOOoooOOoo);
    }

    @Override // p102Oo00Oo00.InterfaceC1151oOooOoOooO
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void mo1737O0OooO0Ooo(boolean z, boolean z2) {
        this.f2238O0OooO0Ooo = z;
        this.f2239O0o00O0o00 = z2;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m1738O0o00O0o00(View view, O000oO000o o000oO000o) {
        boolean zIsInEditMode = this.f2241oOOoooOOoo.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = m1740O0o0oO0o0o(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!zIsInEditMode) {
                AbstractC1096oOooooOooo.m1615oOooooOooo(view, o000oO000o, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f2234O00ooO00oo = view2;
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public View m1739O0o0OO0o0O(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (oOoOoOoO.m1605O0O0oO0O0o(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && !(childAt instanceof ViewPager2) && oOoOoOoO.m1603O000oO000o(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View viewM1739O0o0OO0o0O = m1739O0o0OO0o0O(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return viewM1739O0o0OO0o0O;
                }
            }
        }
        return view2;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public View m1740O0o0oO0o0o(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && oOoOoOoO.m1603O000oO000o(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        linkedList.add(viewGroup.getChildAt(i));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    @Override // p192o00o00.InterfaceC6332oOooooOooo
    public View getView() {
        return this.f2241oOOoooOOoo;
    }

    @Override // p192o00o00.InterfaceC6332oOooooOooo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo1741oOOoooOOoo(int i, int i2, int i3) {
        boolean z;
        View viewFindViewById;
        View viewFindViewById2;
        boolean z2 = true;
        if (i2 == -1 || (viewFindViewById2 = this.f2233O000oO000o.findViewById(i2)) == null) {
            z = false;
        } else if (i > 0) {
            viewFindViewById2.setTranslationY(i);
            z = true;
        } else {
            if (viewFindViewById2.getTranslationY() > 0.0f) {
                viewFindViewById2.setTranslationY(0.0f);
            }
            z = false;
        }
        if (i3 == -1 || (viewFindViewById = this.f2233O000oO000o.findViewById(i3)) == null) {
            z2 = z;
        } else if (i < 0) {
            viewFindViewById.setTranslationY(i);
        } else {
            if (viewFindViewById.getTranslationY() < 0.0f) {
                viewFindViewById.setTranslationY(0.0f);
            }
            z2 = z;
        }
        if (z2) {
            this.f2233O000oO000o.setTranslationY(0.0f);
        } else {
            this.f2233O000oO000o.setTranslationY(i);
        }
        View view = this.f2235O0O0oO0O0o;
        if (view != null) {
            view.setTranslationY(Math.max(0, i));
        }
        View view2 = this.f2236O0OOoO0OOo;
        if (view2 != null) {
            view2.setTranslationY(Math.min(0, i));
        }
    }

    @Override // p192o00o00.InterfaceC6332oOooooOooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public ValueAnimator.AnimatorUpdateListener mo1742oOoOoOoO(int i) {
        View view = this.f2234O00ooO00oo;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !view.canScrollVertically(1)) && (i <= 0 || !this.f2234O00ooO00oo.canScrollVertically(-1))) {
            return null;
        }
        this.f2237O0Oo0O0Oo0 = i;
        return this;
    }

    @Override // p192o00o00.InterfaceC6332oOooooOooo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo1743oOooOoOooO(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f2241oOOoooOOoo.getLeft(), -this.f2241oOOoooOOoo.getTop());
        View view = this.f2234O00ooO00oo;
        View view2 = this.f2241oOOoooOOoo;
        if (view != view2) {
            this.f2234O00ooO00oo = m1739O0o0OO0o0O(view2, pointF, view);
        }
        if (this.f2234O00ooO00oo == this.f2241oOOoooOOoo) {
            this.f2240O0o0OO0o0O.f2089oOooOoOooO = null;
        } else {
            this.f2240O0o0OO0o0O.f2089oOooOoOooO = pointF;
        }
    }

    @Override // p192o00o00.InterfaceC6332oOooooOooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo1744oOooooOooo(boolean z) {
        this.f2240O0o0OO0o0O.f2088oOoOoOoO = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (iIntValue - this.f2237O0Oo0O0Oo0) * this.f2234O00ooO00oo.getScaleY();
            View view = this.f2234O00ooO00oo;
            if (view instanceof AbsListView) {
                oOoOoOoO.m1608O0OooO0Ooo((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f2237O0Oo0O0Oo0 = iIntValue;
    }
}
