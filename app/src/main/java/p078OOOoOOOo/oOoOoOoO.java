package p078OOOoOOOo;

import android.content.res.Resources;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.scwang.smart.refresh.layout.kernel.R$id;
import p192o00o00.InterfaceC6331oOooOoOooO;

/* renamed from: OOOo̠OOOoෞ̠.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes6.dex */
public class oOoOoOoO implements Interpolator {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final float f2139O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final float f2140O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final float f2141oOOoooOOoo = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int f2142oOoOoOoO = 1;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int f2143oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f2144oOooOoOooO;

    static {
        float fM1609O0o00O0o00 = 1.0f / m1609O0o00O0o00(1.0f);
        f2139O000oO000o = fM1609O0o00O0o00;
        f2140O00ooO00oo = 1.0f - (fM1609O0o00O0o00 * m1609O0o00O0o00(1.0f));
    }

    public oOoOoOoO(int i) {
        this.f2144oOooOoOooO = i;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m1603O000oO000o(View view) {
        if (view instanceof InterfaceC6331oOooOoOooO) {
            return false;
        }
        return m1604O00ooO00oo(view) || (view instanceof ViewPager) || (view instanceof ViewPager2) || (view instanceof NestedScrollingParent);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m1604O00ooO00oo(View view) {
        if (view instanceof InterfaceC6331oOooOoOooO) {
            return false;
        }
        return (view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof ScrollingView) || (view instanceof WebView) || (view instanceof NestedScrollingChild);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m1605O0O0oO0O0o(View view, View view2, float f, float f2, PointF pointF) {
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f, f2};
        fArr[0] = (view.getScrollX() - view2.getLeft()) + f;
        float scrollY = fArr[1] + (view.getScrollY() - view2.getTop());
        fArr[1] = scrollY;
        float f3 = fArr[0];
        boolean z = f3 >= 0.0f && scrollY >= 0.0f && f3 < ((float) view2.getWidth()) && fArr[1] < ((float) view2.getHeight());
        if (z && pointF != null) {
            pointF.set(fArr[0] - f, fArr[1] - f2);
        }
        return z;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static int m1606O0OOoO0OOo(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i = layoutParams.height;
        view.measure(childMeasureSpec, i > 0 ? View.MeasureSpec.makeMeasureSpec(i, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static float m1607O0Oo0O0Oo0(int i) {
        return i / f2141oOOoooOOoo;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static void m1608O0OooO0Ooo(AbsListView absListView, int i) {
        absListView.scrollListBy(i);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static float m1609O0o00O0o00(float f) {
        float f2 = f * 8.0f;
        return f2 < 1.0f ? f2 - (1.0f - ((float) Math.exp(-f2))) : ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f) + 0.36787945f;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m1610oOOoooOOoo(View view, int i) {
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i);
            return;
        }
        if (view instanceof AbsListView) {
            ((AbsListView) view).fling(i);
            return;
        }
        if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).fling(i);
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).fling(0, i);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m1611oOoOoOoO(float f) {
        return (int) ((f * f2141oOOoooOOoo) + 0.5f);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m1612oOooOoOooO(View view, PointF pointF, boolean z) {
        if (view.canScrollVertically(1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null && !m1604O00ooO00oo(view)) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (m1605O0O0oO0O0o(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    Object tag = childAt.getTag(R$id.srl_tag);
                    if ("fixed".equals(tag) || "fixed-top".equals(tag)) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean zM1612oOooOoOooO = m1612oOooOoOooO(childAt, pointF, z);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return zM1612oOooOoOooO;
                }
            }
        }
        return z || view.canScrollVertically(-1);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m1613oOooooOooo(View view, PointF pointF) {
        if (view.canScrollVertically(-1) && view.getVisibility() == 0) {
            return false;
        }
        if (!(view instanceof ViewGroup) || pointF == null) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        PointF pointF2 = new PointF();
        for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount - 1);
            if (m1605O0O0oO0O0o(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                Object tag = childAt.getTag(R$id.srl_tag);
                if ("fixed".equals(tag) || "fixed-bottom".equals(tag)) {
                    return false;
                }
                pointF.offset(pointF2.x, pointF2.y);
                boolean zM1613oOooooOooo = m1613oOooooOooo(childAt, pointF);
                pointF.offset(-pointF2.x, -pointF2.y);
                return zM1613oOooooOooo;
            }
        }
        return true;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (this.f2144oOooOoOooO == f2142oOoOoOoO) {
            float f2 = 1.0f - f;
            return 1.0f - (f2 * f2);
        }
        float fM1609O0o00O0o00 = f2139O000oO000o * m1609O0o00O0o00(f);
        return fM1609O0o00O0o00 > 0.0f ? fM1609O0o00O0o00 + f2140O00ooO00oo : fM1609O0o00O0o00;
    }
}
