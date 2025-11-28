package sg.bigo.ads.ad.b;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAdView;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.p;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.adview.h;

@SuppressLint({"ClickableViewAccessibility"})
/* loaded from: classes8.dex */
public final class a {
    public static final int a = 1662622472;
    private static int b = 5;

    /* renamed from: sg.bigo.ads.ad.b.a$1 */
    public static class AnonymousClass1 implements View.OnTouchListener {
        final /* synthetic */ View a;
        final /* synthetic */ View b;
        final /* synthetic */ View.OnTouchListener c;

        public AnonymousClass1(View view, View view2, View.OnTouchListener onTouchListener) {
            view = view;
            view = view2;
            onTouchListener = onTouchListener;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            if (motionEvent.getActionMasked() == 0 && view != null) {
                Object parent = view.getParent();
                if ((parent instanceof View) && u.b(((View) parent).findViewWithTag(4), rawX, rawY)) {
                    return false;
                }
            }
            return onTouchListener.onTouch(view, motionEvent);
        }
    }

    /* renamed from: sg.bigo.ads.ad.b.a$2 */
    public static class AnonymousClass2 implements View.OnTouchListener {
        final /* synthetic */ int[] a;
        final /* synthetic */ View b;
        final /* synthetic */ View c;
        final /* synthetic */ int d;
        final /* synthetic */ h e;

        public AnonymousClass2(int[] iArr, View view, View view2, int i, h hVar) {
            iArr = iArr;
            view = view;
            view = view2;
            i = i;
            hVar = hVar;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (view instanceof MediaView) {
                    ((MediaView) view).a(x, y);
                    int unused = a.b = ((Integer) view.getTag()).intValue();
                }
                int[] iArr = iArr;
                iArr[0] = x;
                iArr[1] = y;
            }
            if (actionMasked == 1) {
                if (view instanceof sg.bigo.ads.api.a) {
                    if (!((sg.bigo.ads.api.a) view).a(x, y)) {
                        return false;
                    }
                } else if (view == view || view.getTag() == 1) {
                    if (!u.a(view, x, y)) {
                        return false;
                    }
                } else if ("internal_ad_component_view".equals(view.getTag(a.a)) && !u.a(view, x, y)) {
                    return false;
                }
                if (view instanceof MediaView) {
                    view.setTag(Integer.valueOf(a.b));
                }
                sg.bigo.ads.common.t.a.a(0, 4, "NativeAdHelper", "target.getTag: " + view.getTag());
                View view2 = view;
                View view3 = view;
                int[] iArr2 = iArr;
                a.b(view2, view, view3, x, y, iArr2[0], iArr2[1], i, hVar, null);
            }
            return true;
        }
    }

    /* renamed from: sg.bigo.ads.ad.b.a$3 */
    public static class AnonymousClass3 implements View.OnTouchListener {
        final /* synthetic */ int[] a;
        final /* synthetic */ View b;
        final /* synthetic */ View c;
        final /* synthetic */ int d;
        final /* synthetic */ h e;

        public AnonymousClass3(int[] iArr, View view, View view2, int i, h hVar) {
            iArr = iArr;
            view = view;
            view = view2;
            i = i;
            hVar = hVar;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (view instanceof MediaView) {
                    ((MediaView) view).a(x, y);
                    int unused = a.b = ((Integer) view.getTag()).intValue();
                }
                int[] iArr = iArr;
                iArr[0] = x;
                iArr[1] = y;
            }
            if (actionMasked == 1) {
                if (a.a(view, x, y)) {
                    return false;
                }
                if (view instanceof MediaView) {
                    view.setTag(Integer.valueOf(a.b));
                }
                sg.bigo.ads.common.t.a.a(0, 4, "NativeAdHelper", "target.getTag: " + view.getTag());
                View view2 = view;
                View view3 = view;
                int[] iArr2 = iArr;
                a.b(view2, view, view3, x, y, iArr2[0], iArr2[1], i, hVar, null);
            }
            return true;
        }
    }

    /* renamed from: sg.bigo.ads.ad.b.a$4 */
    public static class AnonymousClass4 implements View.OnTouchListener {
        final /* synthetic */ int[] a;
        final /* synthetic */ boolean[] b;
        final /* synthetic */ View c;
        final /* synthetic */ int d;
        final /* synthetic */ InterfaceC0747a e;
        final /* synthetic */ View f;
        final /* synthetic */ int g;
        final /* synthetic */ h h;

        public AnonymousClass4(int[] iArr, boolean[] zArr, View view, int i, InterfaceC0747a interfaceC0747a, View view2, int i2, h hVar) {
            iArr = iArr;
            zArr = zArr;
            view = view;
            i = i;
            interfaceC0747a = interfaceC0747a;
            view = view2;
            i = i2;
            hVar = hVar;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            boolean z;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                int[] iArr = iArr;
                iArr[0] = x;
                iArr[1] = y;
                zArr[0] = true;
                if (view instanceof MediaView) {
                    ((MediaView) view).a(x, y);
                    int unused = a.b = ((Integer) view.getTag()).intValue();
                }
            } else if (actionMasked == 2) {
                if (!a.a(view, x, y, i)) {
                    zArr[0] = false;
                }
            } else if (actionMasked == 1) {
                if (zArr[0]) {
                    if (Math.abs(x - iArr[0]) >= i || Math.abs(y - iArr[1]) >= i) {
                        InterfaceC0747a interfaceC0747a = interfaceC0747a;
                        z = interfaceC0747a != null && interfaceC0747a.a();
                        if (z) {
                        }
                    } else {
                        z = false;
                    }
                    if (a.a(view, x, y)) {
                        return false;
                    }
                    if (view instanceof MediaView) {
                        view.setTag(Integer.valueOf(a.b));
                    }
                    Object tag = (!z || interfaceC0747a == null) ? view.getTag() : 30;
                    sg.bigo.ads.common.t.a.a(0, 4, "NativeAdHelper", "target.getTag: ".concat(String.valueOf(tag)));
                    View view2 = view;
                    View view3 = view;
                    int[] iArr2 = iArr;
                    a.b(view2, view, view3, x, y, iArr2[0], iArr2[1], i, hVar, tag);
                }
            } else if (actionMasked == 3) {
                zArr[0] = false;
            }
            return true;
        }
    }

    /* renamed from: sg.bigo.ads.ad.b.a$a */
    public interface InterfaceC0747a {
        boolean a();
    }

    @NonNull
    public static List<View> b(@Nullable List<View> list) {
        int iIntValue;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (View view : list) {
                if (view != null) {
                    Object tag = view.getTag();
                    if ((tag instanceof Integer) && ((iIntValue = ((Integer) tag).intValue()) == 7 || iIntValue == 2 || iIntValue == 6 || iIntValue == 10 || iIntValue == 26 || iIntValue == 8 || iIntValue == 5 || iIntValue == 9)) {
                        arrayList.add(view);
                    }
                }
            }
        }
        return arrayList;
    }

    private static void b(View view, View view2, int i, h hVar, @Nullable InterfaceC0747a interfaceC0747a) {
        a(view, view2, new View.OnTouchListener() { // from class: sg.bigo.ads.ad.b.a.4
            final /* synthetic */ int[] a;
            final /* synthetic */ boolean[] b;
            final /* synthetic */ View c;
            final /* synthetic */ int d;
            final /* synthetic */ InterfaceC0747a e;
            final /* synthetic */ View f;
            final /* synthetic */ int g;
            final /* synthetic */ h h;

            public AnonymousClass4(int[] iArr, boolean[] zArr, View view22, int i2, InterfaceC0747a interfaceC0747a2, View view3, int i3, h hVar2) {
                iArr = iArr;
                zArr = zArr;
                view = view22;
                i = i2;
                interfaceC0747a = interfaceC0747a2;
                view = view3;
                i = i3;
                hVar = hVar2;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                boolean z;
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    int[] iArr = iArr;
                    iArr[0] = x;
                    iArr[1] = y;
                    zArr[0] = true;
                    if (view3 instanceof MediaView) {
                        ((MediaView) view3).a(x, y);
                        int unused = a.b = ((Integer) view3.getTag()).intValue();
                    }
                } else if (actionMasked == 2) {
                    if (!a.a(view, x, y, i)) {
                        zArr[0] = false;
                    }
                } else if (actionMasked == 1) {
                    if (zArr[0]) {
                        if (Math.abs(x - iArr[0]) >= i || Math.abs(y - iArr[1]) >= i) {
                            InterfaceC0747a interfaceC0747a2 = interfaceC0747a;
                            z = interfaceC0747a2 != null && interfaceC0747a2.a();
                            if (z) {
                            }
                        } else {
                            z = false;
                        }
                        if (a.a(view3, x, y)) {
                            return false;
                        }
                        if (view3 instanceof MediaView) {
                            view3.setTag(Integer.valueOf(a.b));
                        }
                        Object tag = (!z || interfaceC0747a == null) ? view.getTag() : 30;
                        sg.bigo.ads.common.t.a.a(0, 4, "NativeAdHelper", "target.getTag: ".concat(String.valueOf(tag)));
                        View view22 = view;
                        View view32 = view;
                        int[] iArr2 = iArr;
                        a.b(view22, view3, view32, x, y, iArr2[0], iArr2[1], i, hVar, tag);
                    }
                } else if (actionMasked == 3) {
                    zArr[0] = false;
                }
                return true;
            }
        });
    }

    public static List<sg.bigo.ads.core.c.a> a(List<c.InterfaceC0797c> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (c.InterfaceC0797c interfaceC0797c : list) {
                if (interfaceC0797c != null) {
                    sg.bigo.ads.core.c.a aVar = new sg.bigo.ads.core.c.a();
                    aVar.b = interfaceC0797c.b();
                    aVar.a = interfaceC0797c.a();
                    aVar.c = interfaceC0797c.c();
                    arrayList.add(aVar);
                }
            }
        }
        return arrayList;
    }

    public static void b(View view, View view2, View view3, int i, int i2, int i3, int i4, int i5, h hVar, Object obj) {
        while ((view2.getParent() instanceof ViewGroup) && view2 != view && !(view2 instanceof NativeAdView)) {
            i += view2.getLeft();
            i3 += view2.getLeft();
            i2 += view2.getTop();
            i4 += view2.getTop();
            view2 = (View) view2.getParent();
        }
        if (obj == null || !(obj instanceof Integer)) {
            obj = view3.getTag();
        }
        hVar.a(i, i2, i3, i4, i5, obj instanceof Integer ? ((Integer) obj).intValue() : 0);
    }

    @Nullable
    public static c a(@NonNull sg.bigo.ads.api.core.g gVar) {
        m mVarE;
        int iP = gVar.a.P();
        int iW = gVar.a.w();
        int iX = gVar.a.x();
        if (iP == 1 && ((iX == 3 || iX == 4) && iW == 2 && (mVarE = gVar.a.e()) != null && mVarE.a("multi_ads.multi_ads_type") == 1)) {
            return new b(gVar);
        }
        if (iX != 1) {
            if (iX == 2) {
                if (iW == 1) {
                    return new sg.bigo.ads.ad.b.a.a(gVar);
                }
                if (iW == 2) {
                    return new sg.bigo.ads.ad.b.a.b(gVar);
                }
                return null;
            }
            if (iX != 3 && iX != 4 && iX != 12 && iX != 20) {
                switch (iX) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        if (iW == 5) {
                            return new sg.bigo.ads.ad.b.a.c(gVar);
                        }
                        return null;
                    default:
                        if (iW == 1) {
                            return new c(gVar);
                        }
                        if (iW == 2) {
                            return new d(gVar);
                        }
                        if (iW != 5) {
                            return null;
                        }
                        return new sg.bigo.ads.ad.b.a.c(gVar);
                }
            }
        }
        if (iW == 1) {
            return new sg.bigo.ads.ad.b.a.d(gVar);
        }
        if (iW == 2) {
            return new sg.bigo.ads.ad.b.a.e(gVar);
        }
        return null;
    }

    @NonNull
    public static p a(c cVar) {
        p pVar;
        String str;
        n nVarAV = ((sg.bigo.ads.core.a.a) cVar.f()).aV();
        if (nVarAV != null) {
            p pVar2 = new p(nVarAV.a, nVarAV.b);
            if (pVar2.a()) {
                sg.bigo.ads.common.t.a.a(0, 3, "nativeRation", "real size");
                return pVar2;
            }
        }
        if (!(cVar instanceof d)) {
            o.a[] aVarArrAx = ((sg.bigo.ads.core.a.a) cVar.f()).ax();
            if (!k.a(aVarArrAx)) {
                pVar = new p(aVarArrAx[0].a(), aVarArrAx[0].b());
                str = "image first size";
                sg.bigo.ads.common.t.a.a(0, 3, "nativeRation", str);
                return pVar;
            }
            return new p(-1, -1);
        }
        sg.bigo.ads.core.f.a.p pVar3 = ((d) cVar).K;
        if (pVar3 != null) {
            pVar = new p(pVar3.x, pVar3.w);
            if (pVar.a()) {
                str = "video vast size";
                sg.bigo.ads.common.t.a.a(0, 3, "nativeRation", str);
                return pVar;
            }
        }
        return new p(-1, -1);
    }

    public static void a(@NonNull View view, @NonNull View view2, int i, @Nullable h hVar, int i2) {
        if (hVar == null) {
            view2.setOnTouchListener(null);
            return;
        }
        if (i2 == 2) {
            a(view, view2, new View.OnTouchListener() { // from class: sg.bigo.ads.ad.b.a.3
                final /* synthetic */ int[] a;
                final /* synthetic */ View b;
                final /* synthetic */ View c;
                final /* synthetic */ int d;
                final /* synthetic */ h e;

                public AnonymousClass3(int[] iArr, View view22, View view3, int i3, h hVar2) {
                    iArr = iArr;
                    view = view22;
                    view = view3;
                    i = i3;
                    hVar = hVar2;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0) {
                        if (view3 instanceof MediaView) {
                            ((MediaView) view3).a(x, y);
                            int unused = a.b = ((Integer) view3.getTag()).intValue();
                        }
                        int[] iArr = iArr;
                        iArr[0] = x;
                        iArr[1] = y;
                    }
                    if (actionMasked == 1) {
                        if (a.a(view3, x, y)) {
                            return false;
                        }
                        if (view3 instanceof MediaView) {
                            view3.setTag(Integer.valueOf(a.b));
                        }
                        sg.bigo.ads.common.t.a.a(0, 4, "NativeAdHelper", "target.getTag: " + view.getTag());
                        View view22 = view;
                        View view32 = view;
                        int[] iArr2 = iArr;
                        a.b(view22, view3, view32, x, y, iArr2[0], iArr2[1], i, hVar, null);
                    }
                    return true;
                }
            });
        } else if (i2 == 3) {
            b(view3, view22, i3, hVar2, null);
        } else {
            a(view3, view22, new View.OnTouchListener() { // from class: sg.bigo.ads.ad.b.a.2
                final /* synthetic */ int[] a;
                final /* synthetic */ View b;
                final /* synthetic */ View c;
                final /* synthetic */ int d;
                final /* synthetic */ h e;

                public AnonymousClass2(int[] iArr, View view3, View view22, int i3, h hVar2) {
                    iArr = iArr;
                    view = view3;
                    view = view22;
                    i = i3;
                    hVar = hVar2;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0) {
                        if (view3 instanceof MediaView) {
                            ((MediaView) view3).a(x, y);
                            int unused = a.b = ((Integer) view3.getTag()).intValue();
                        }
                        int[] iArr = iArr;
                        iArr[0] = x;
                        iArr[1] = y;
                    }
                    if (actionMasked == 1) {
                        if (view3 instanceof sg.bigo.ads.api.a) {
                            if (!((sg.bigo.ads.api.a) view3).a(x, y)) {
                                return false;
                            }
                        } else if (view3 == view || view3.getTag() == 1) {
                            if (!u.a(view3, x, y)) {
                                return false;
                            }
                        } else if ("internal_ad_component_view".equals(view3.getTag(a.a)) && !u.a(view3, x, y)) {
                            return false;
                        }
                        if (view3 instanceof MediaView) {
                            view3.setTag(Integer.valueOf(a.b));
                        }
                        sg.bigo.ads.common.t.a.a(0, 4, "NativeAdHelper", "target.getTag: " + view.getTag());
                        View view22 = view;
                        View view32 = view;
                        int[] iArr2 = iArr;
                        a.b(view22, view3, view32, x, y, iArr2[0], iArr2[1], i, hVar, null);
                    }
                    return true;
                }
            });
        }
    }

    public static void a(@NonNull View view, @NonNull View view2, int i, @Nullable h hVar, InterfaceC0747a interfaceC0747a) {
        b(view, view2, i, hVar, interfaceC0747a);
    }

    private static void a(View view, View view2, View.OnTouchListener onTouchListener) {
        view2.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.ad.b.a.1
            final /* synthetic */ View a;
            final /* synthetic */ View b;
            final /* synthetic */ View.OnTouchListener c;

            public AnonymousClass1(View view3, View view22, View.OnTouchListener onTouchListener2) {
                view = view3;
                view = view22;
                onTouchListener = onTouchListener2;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                if (motionEvent.getActionMasked() == 0 && view != null) {
                    Object parent = view.getParent();
                    if ((parent instanceof View) && u.b(((View) parent).findViewWithTag(4), rawX, rawY)) {
                        return false;
                    }
                }
                return onTouchListener.onTouch(view3, motionEvent);
            }
        });
    }

    public static void a(View view, Object obj) {
        if (view != null) {
            view.setTag(obj);
            view.setTag(a, "internal_ad_component_view");
        }
    }

    public static /* synthetic */ boolean a(View view, int i, int i2) {
        return view instanceof MediaView ? !((MediaView) view).a(i, i2) : !u.a(view, i, i2);
    }

    public static /* synthetic */ boolean a(View view, int i, int i2, int i3) {
        int i4 = -i3;
        return i >= i4 && i2 >= i4 && i < (view.getRight() - view.getLeft()) + i3 && i2 < (view.getBottom() - view.getTop()) + i3;
    }
}
