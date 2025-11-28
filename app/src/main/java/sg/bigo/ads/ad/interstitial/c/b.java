package sg.bigo.ads.ad.interstitial.c;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.b.a;
import sg.bigo.ads.ad.interstitial.multi_img.view.d;
import sg.bigo.ads.ad.interstitial.u;
import sg.bigo.ads.common.view.Indicator;
import sg.bigo.ads.common.view.ViewFlow;

/* loaded from: classes8.dex */
public abstract class b extends a {
    protected final sg.bigo.ads.ad.interstitial.d o;
    protected final sg.bigo.ads.ad.interstitial.multi_img.b p;
    protected ViewFlow q;
    protected Indicator r;
    protected LinearLayout s;
    protected sg.bigo.ads.ad.interstitial.multi_img.view.c t;
    protected sg.bigo.ads.ad.interstitial.multi_img.view.c u;
    protected sg.bigo.ads.ad.interstitial.multi_img.a v;
    private final ValueCallback<Double> w;
    private final AtomicBoolean x;
    private final List<Runnable> y;

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$1 */
    public class AnonymousClass1 implements ValueCallback<Double> {
        public AnonymousClass1() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Double d) {
            Double d2 = d;
            if (d2 != null) {
                b.this.b(d2.doubleValue());
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$10 */
    public class AnonymousClass10 implements Runnable {

        /* renamed from: sg.bigo.ads.ad.interstitial.c.b$10$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                if (bVar.q.g) {
                    return;
                }
                b.a(bVar, 3L, 0L, 300L);
            }
        }

        public AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.q.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.b.10.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b bVar = b.this;
                    if (bVar.q.g) {
                        return;
                    }
                    b.a(bVar, 3L, 0L, 300L);
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$11 */
    public class AnonymousClass11 implements ViewFlow.d {
        public AnonymousClass11() {
        }

        @Override // sg.bigo.ads.common.view.ViewFlow.d
        public final void a() {
            b.this.f.a(4, 29);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$12 */
    public class AnonymousClass12 implements ValueCallback<sg.bigo.ads.ad.interstitial.multi_img.view.a> {
        final /* synthetic */ sg.bigo.ads.ad.interstitial.r a;

        /* renamed from: sg.bigo.ads.ad.interstitial.c.b$12$1 */
        public class AnonymousClass1 implements ValueCallback<Bitmap> {
            final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

            public AnonymousClass1(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar) {
                aVar = aVar;
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                Bitmap bitmap2 = bitmap;
                if (bitmap2 != null) {
                    aVar.a(bitmap2);
                }
            }
        }

        public AnonymousClass12(sg.bigo.ads.ad.interstitial.r rVar) {
            rVar = rVar;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar) {
            sg.bigo.ads.ad.interstitial.v.a(rVar, new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.c.b.12.1
                final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

                public AnonymousClass1(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar2) {
                    aVar = aVar2;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 != null) {
                        aVar.a(bitmap2);
                    }
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$2 */
    public class AnonymousClass2 implements d.a {
        final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

        public AnonymousClass2(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar) {
            aVar = aVar;
        }

        @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
        public final void a() {
            b.this.v.a(b.this.q.a(aVar.j));
        }

        @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
        public final void b() {
            aVar.r = null;
            a();
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$3 */
    public class AnonymousClass3 implements a.InterfaceC0747a {
        public AnonymousClass3() {
        }

        @Override // sg.bigo.ads.ad.b.a.InterfaceC0747a
        public final boolean a() {
            return b.this.q.h;
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$4 */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[sg.bigo.ads.ad.interstitial.multi_img.d.values().length];
            a = iArr;
            try {
                iArr[sg.bigo.ads.ad.interstitial.multi_img.d.LTR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[sg.bigo.ads.ad.interstitial.multi_img.d.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[sg.bigo.ads.ad.interstitial.multi_img.d.FULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[sg.bigo.ads.ad.interstitial.multi_img.d.TILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$5 */
    public class AnonymousClass5 implements u.a {
        final /* synthetic */ u.a a;

        public AnonymousClass5(u.a aVar) {
            aVar = aVar;
        }

        @Override // sg.bigo.ads.ad.interstitial.u.a
        public final Pair<String, String> a(@NonNull TextView textView, @Nullable String str, @Nullable String str2) {
            if (textView.getTag() == 2 && sg.bigo.ads.common.utils.q.a((CharSequence) str2)) {
                str2 = b.this.f.getDescription();
            }
            u.a aVar = aVar;
            return aVar != null ? aVar.a(textView, str, str2) : Pair.create(str, str2);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$6 */
    public class AnonymousClass6 implements ValueCallback<Bitmap> {
        final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

        public AnonymousClass6(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar) {
            aVar = aVar;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            aVar.a(bitmap);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$7 */
    public class AnonymousClass7 extends AnimatorListenerAdapter {
        final /* synthetic */ long a;
        final /* synthetic */ long b;

        public AnonymousClass7(long j, long j2) {
            j = j;
            j = j2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            b.a(b.this, j - 1, 300L, j);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$8 */
    public class AnonymousClass8 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ Animator.AnimatorListener b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;
        final /* synthetic */ int e;

        /* renamed from: sg.bigo.ads.ad.interstitial.c.b$8$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                b.a(b.this, j, 300L, j);
            }
        }

        public AnonymousClass8(AtomicBoolean atomicBoolean, Animator.AnimatorListener animatorListener, long j, long j2, int i) {
            atomicBoolean = atomicBoolean;
            animatorListener = animatorListener;
            j = j;
            j = j2;
            i = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (atomicBoolean.get()) {
                return;
            }
            if (b.this.x.get()) {
                atomicBoolean.set(true);
                valueAnimator.removeListener(animatorListener);
                valueAnimator.cancel();
                b.this.y.add(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.b.8.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                        b.a(b.this, j, 300L, j);
                    }
                });
                return;
            }
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue instanceof Integer) {
                b.this.q.scrollTo(i + ((Integer) animatedValue).intValue(), b.this.q.getScrollY());
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$9 */
    public class AnonymousClass9 implements ValueCallback<Integer> {
        public AnonymousClass9() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Integer num) {
            Iterator it = b.this.y.iterator();
            while (it.hasNext()) {
                b.this.q.post((Runnable) it.next());
            }
            b.this.y.clear();
            sg.bigo.ads.ad.interstitial.multi_img.f.a(b.this.q, (ValueCallback<Integer>) null);
        }
    }

    public b(@NonNull sg.bigo.ads.ad.b.c cVar, int i, @NonNull sg.bigo.ads.api.a.m mVar, @NonNull sg.bigo.ads.ad.interstitial.multi_img.b bVar, @Nullable sg.bigo.ads.ad.interstitial.e.c cVar2) {
        super(cVar, i, mVar, cVar2);
        this.w = new ValueCallback<Double>() { // from class: sg.bigo.ads.ad.interstitial.c.b.1
            public AnonymousClass1() {
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Double d) {
                Double d2 = d;
                if (d2 != null) {
                    b.this.b(d2.doubleValue());
                }
            }
        };
        this.x = new AtomicBoolean(false);
        this.y = new ArrayList();
        this.p = bVar;
        this.o = new sg.bigo.ads.ad.interstitial.d();
    }

    public void g(sg.bigo.ads.ad.interstitial.r rVar) {
    }

    public final boolean l() {
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.p;
        return bVar == null || bVar.b == sg.bigo.ads.ad.interstitial.multi_img.d.NONE;
    }

    public final void m() {
        this.x.set(true);
    }

    public final void n() {
        this.x.set(false);
        if (sg.bigo.ads.ad.interstitial.multi_img.f.a(this.q)) {
            sg.bigo.ads.ad.interstitial.multi_img.f.a(this.q, new ValueCallback<Integer>() { // from class: sg.bigo.ads.ad.interstitial.c.b.9
                public AnonymousClass9() {
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Integer num) {
                    Iterator it = b.this.y.iterator();
                    while (it.hasNext()) {
                        b.this.q.post((Runnable) it.next());
                    }
                    b.this.y.clear();
                    sg.bigo.ads.ad.interstitial.multi_img.f.a(b.this.q, (ValueCallback<Integer>) null);
                }
            });
            return;
        }
        Iterator<Runnable> it = this.y.iterator();
        while (it.hasNext()) {
            this.q.post(it.next());
        }
        this.y.clear();
    }

    private sg.bigo.ads.ad.interstitial.multi_img.view.a a(sg.bigo.ads.ad.interstitial.r rVar, sg.bigo.ads.ad.interstitial.multi_img.c cVar, int i, String str, boolean z) {
        sg.bigo.ads.ad.interstitial.multi_img.view.a aVar = new sg.bigo.ads.ad.interstitial.multi_img.view.a(this.j.getContext(), this.p, cVar, e(), i, str, z, new ValueCallback<sg.bigo.ads.ad.interstitial.multi_img.view.a>() { // from class: sg.bigo.ads.ad.interstitial.c.b.12
            final /* synthetic */ sg.bigo.ads.ad.interstitial.r a;

            /* renamed from: sg.bigo.ads.ad.interstitial.c.b$12$1 */
            public class AnonymousClass1 implements ValueCallback<Bitmap> {
                final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

                public AnonymousClass1(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar2) {
                    aVar = aVar2;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 != null) {
                        aVar.a(bitmap2);
                    }
                }
            }

            public AnonymousClass12(sg.bigo.ads.ad.interstitial.r rVar2) {
                rVar = rVar2;
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar2) {
                sg.bigo.ads.ad.interstitial.v.a(rVar, new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.c.b.12.1
                    final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

                    public AnonymousClass1(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar22) {
                        aVar = aVar22;
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null) {
                            aVar.a(bitmap2);
                        }
                    }
                });
            }
        });
        ViewFlow.b bVar = new ViewFlow.b();
        bVar.a = -1;
        bVar.b = -1;
        bVar.c = false;
        bVar.d = cVar.d;
        this.q.addView(aVar.j, bVar);
        if (this.v != null) {
            aVar.r = new d.a() { // from class: sg.bigo.ads.ad.interstitial.c.b.2
                final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

                public AnonymousClass2(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar2) {
                    aVar = aVar2;
                }

                @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
                public final void a() {
                    b.this.v.a(b.this.q.a(aVar.j));
                }

                @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
                public final void b() {
                    aVar.r = null;
                    a();
                }
            };
        }
        return aVar2;
    }

    public void b(double d) {
        if (d <= 3.0d) {
            sg.bigo.ads.ad.interstitial.multi_img.view.c cVar = this.t;
            if (cVar != null) {
                cVar.a(false);
            }
            sg.bigo.ads.ad.interstitial.multi_img.view.c cVar2 = this.u;
            if (cVar2 != null) {
                cVar2.a(false);
                return;
            }
            return;
        }
        sg.bigo.ads.ad.interstitial.multi_img.view.c cVar3 = this.t;
        if (cVar3 != null) {
            cVar3.a(true);
        }
        sg.bigo.ads.ad.interstitial.multi_img.view.c cVar4 = this.u;
        if (cVar4 != null) {
            cVar4.a(true);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c.a
    public final void d(sg.bigo.ads.ad.interstitial.r rVar) {
        b bVar = this;
        Context context = bVar.j.getContext();
        sg.bigo.ads.ad.interstitial.multi_img.b bVar2 = bVar.p;
        List<String> listA = bVar2 != null ? bVar2.a() : null;
        sg.bigo.ads.ad.interstitial.multi_img.b bVar3 = bVar.p;
        boolean z = bVar3 != null && bVar3.e;
        sg.bigo.ads.ad.interstitial.multi_img.d dVar = bVar3 != null ? bVar3.b : sg.bigo.ads.ad.interstitial.multi_img.d.NONE;
        sg.bigo.ads.ad.interstitial.multi_img.c cVar = bVar3 != null ? bVar3.d : sg.bigo.ads.ad.interstitial.multi_img.c.FILL_MATCH_SELF;
        sg.bigo.ads.common.p pVarA = sg.bigo.ads.ad.interstitial.s.a(bVar.f);
        bVar.q = (ViewFlow) bVar.k.findViewById(R.id.inter_media_ad_view_flow);
        bVar.r = (Indicator) bVar.k.findViewById(R.id.inter_vf_indicator);
        int iK = bVar.k();
        if (iK == 2) {
            bVar.k.setBackgroundColor(bVar.o.a(ViewCompat.MEASURED_STATE_MASK));
        } else if (iK == 3 || iK == 4) {
            bVar.k.setBackgroundColor(bVar.o.a(ViewCompat.MEASURED_STATE_MASK));
            bVar.v = new sg.bigo.ads.ad.interstitial.multi_img.a(bVar.k, bVar.q, bVar.o, iK);
        } else {
            bVar.k.setBackgroundColor(bVar.o.a(-1));
        }
        bVar.s = (LinearLayout) bVar.k.findViewById(R.id.inter_media_bottom_layout);
        if (sg.bigo.ads.common.utils.q.a((CharSequence) bVar.f.getWarning())) {
            ((ViewGroup.MarginLayoutParams) bVar.s.getLayoutParams()).topMargin = sg.bigo.ads.common.utils.e.a(context, 8);
        }
        g(rVar);
        bVar.o.a(bVar.w);
        if (bVar.p != null) {
            Context context2 = bVar.j.getContext();
            bVar.q.setDividerWidth(sg.bigo.ads.common.utils.e.a(context2, dVar.f));
            bVar.q.setContentMaxWidthSpace(sg.bigo.ads.common.utils.e.a(context2, dVar.i));
            bVar.q.setViewStyle(dVar.j);
            bVar.q.setOnItemChangeListener(new sg.bigo.ads.ad.interstitial.multi_img.f(dVar, bVar.r, bVar.v));
            int i = 0;
            int i2 = 0;
            while (listA != null && i2 < listA.size()) {
                String str = listA.get(i2);
                if (!TextUtils.isEmpty(str) && URLUtil.isNetworkUrl(str)) {
                    bVar.a(rVar, cVar, iK, str, ((sg.bigo.ads.core.a.a) bVar.f.f()).al());
                    i++;
                }
                i2++;
                bVar = this;
            }
            int iMax = Math.max(dVar == sg.bigo.ads.ad.interstitial.multi_img.d.CENTER ? 3 - i : 0, 0);
            if (z) {
                iMax = Math.max(iMax, 1);
            }
            int i3 = iMax;
            for (int i4 = 0; i4 < i3; i4++) {
                sg.bigo.ads.ad.interstitial.v.a(rVar, new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.c.b.6
                    final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

                    public AnonymousClass6(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar) {
                        aVar = aVar;
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                        aVar.a(bitmap);
                    }
                });
            }
            bVar = this;
            bVar.q.setMainChildSize(pVarA);
            int i5 = AnonymousClass4.a[dVar.ordinal()];
            if (i5 == 1 || i5 == 2 || i5 == 3 || i5 == 4) {
                AnonymousClass11 anonymousClass11 = new ViewFlow.d() { // from class: sg.bigo.ads.ad.interstitial.c.b.11
                    public AnonymousClass11() {
                    }

                    @Override // sg.bigo.ads.common.view.ViewFlow.d
                    public final void a() {
                        b.this.f.a(4, 29);
                    }
                };
                sg.bigo.ads.ad.interstitial.multi_img.view.c cVar2 = new sg.bigo.ads.ad.interstitial.multi_img.view.c(context2, true);
                bVar.t = cVar2;
                bVar.q.setStartView(cVar2.a);
                bVar.q.setOnStartViewShowListener(anonymousClass11);
                sg.bigo.ads.ad.interstitial.multi_img.view.c cVar3 = new sg.bigo.ads.ad.interstitial.multi_img.view.c(context2, false);
                bVar.u = cVar3;
                bVar.q.setEndView(cVar3.a);
                bVar.q.setOnEndViewShowListener(anonymousClass11);
            }
            int itemCount = dVar == sg.bigo.ads.ad.interstitial.multi_img.d.CENTER ? bVar.q.getItemCount() >> 1 : 0;
            bVar.q.b(itemCount);
            sg.bigo.ads.ad.interstitial.multi_img.a aVar = bVar.v;
            if (aVar != null) {
                aVar.b(itemCount);
            }
        }
        if (bVar.l()) {
            return;
        }
        sg.bigo.ads.ad.interstitial.multi_img.b bVar4 = bVar.p;
        int iA = bVar4 != null ? bVar4.a.a("endpage.multi_guide") : 0;
        switch (iA) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                bVar.a(iA, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.b.10

                    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$10$1 */
                    public class AnonymousClass1 implements Runnable {
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            b bVar = b.this;
                            if (bVar.q.g) {
                                return;
                            }
                            b.a(bVar, 3L, 0L, 300L);
                        }
                    }

                    public AnonymousClass10() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.q.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.b.10.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                b bVar5 = b.this;
                                if (bVar5.q.g) {
                                    return;
                                }
                                b.a(bVar5, 3L, 0L, 300L);
                            }
                        });
                    }
                });
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                bVar.q.setFlipInterval((iA - 5) * 1000);
                bVar.q.c();
                break;
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c.a
    public final void a(double d) {
    }

    @Override // sg.bigo.ads.ad.interstitial.v
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0060  */
    @Override // sg.bigo.ads.ad.interstitial.c.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r8, boolean r9, boolean r10) {
        /*
            r7 = this;
            sg.bigo.ads.common.view.ViewFlow r0 = r7.q
            java.util.List r0 = r0.getItems()
            android.view.ViewGroup r1 = r7.k
            r2 = 9
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            sg.bigo.ads.ad.b.a.a(r1, r2)
            sg.bigo.ads.common.view.ViewFlow r1 = r7.q
            sg.bigo.ads.ad.b.a.a(r1, r2)
            r1 = 0
            r2 = 4
            if (r10 == 0) goto L2d
            android.view.ViewGroup r10 = r7.j
            android.view.ViewGroup r3 = r7.k
            sg.bigo.ads.ad.b.c r4 = r7.f
            sg.bigo.ads.ad.b.a.a(r10, r3, r2, r4, r8)
            android.view.ViewGroup r10 = r7.j
            sg.bigo.ads.common.view.ViewFlow r3 = r7.q
            sg.bigo.ads.ad.b.c r4 = r7.f
            sg.bigo.ads.ad.b.a.a(r10, r3, r2, r4, r8)
            goto L3d
        L2d:
            android.view.ViewGroup r10 = r7.j
            android.view.ViewGroup r3 = r7.k
            sg.bigo.ads.core.adview.h r4 = sg.bigo.ads.ad.interstitial.r.F
            sg.bigo.ads.ad.b.a.a(r10, r3, r2, r4, r1)
            android.view.ViewGroup r10 = r7.j
            sg.bigo.ads.common.view.ViewFlow r3 = r7.q
            sg.bigo.ads.ad.b.a.a(r10, r3, r2, r4, r1)
        L3d:
            boolean r10 = r7.l()
            if (r10 != 0) goto L62
            sg.bigo.ads.ad.interstitial.multi_img.b r10 = r7.p
            r3 = 1
            if (r10 == 0) goto L51
            sg.bigo.ads.api.a.m r10 = r10.a
            java.lang.String r4 = "endpage.multi_click_type"
            int r10 = r10.a(r4)
            goto L52
        L51:
            r10 = r3
        L52:
            r4 = 2
            r5 = 3
            if (r10 == r4) goto L60
            if (r10 == r5) goto L59
            goto L62
        L59:
            if (r8 == r3) goto L5e
            if (r8 == r4) goto L5e
            goto L60
        L5e:
            r8 = r5
            goto L63
        L60:
            r3 = r1
            goto L5e
        L62:
            r3 = r1
        L63:
            java.util.Iterator r10 = r0.iterator()
        L67:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto La6
            java.lang.Object r0 = r10.next()
            android.view.View r0 = (android.view.View) r0
            int r4 = sg.bigo.ads.ad.interstitial.multi_img.view.d.e
            java.lang.Object r0 = r0.getTag(r4)
            boolean r4 = r0 instanceof sg.bigo.ads.ad.interstitial.multi_img.view.d
            if (r4 == 0) goto L67
            sg.bigo.ads.ad.interstitial.multi_img.view.d r0 = (sg.bigo.ads.ad.interstitial.multi_img.view.d) r0
            sg.bigo.ads.common.view.RoundedFrameLayout r4 = r0.j
            r5 = 5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            sg.bigo.ads.ad.b.a.a(r4, r5)
            android.view.ViewGroup r4 = r7.j
            sg.bigo.ads.common.view.RoundedFrameLayout r0 = r0.j
            if (r9 == 0) goto La0
            sg.bigo.ads.ad.b.c r5 = r7.f
            if (r3 == 0) goto L9c
            sg.bigo.ads.ad.interstitial.c.b$3 r6 = new sg.bigo.ads.ad.interstitial.c.b$3
            r6.<init>()
            sg.bigo.ads.ad.b.a.a(r4, r0, r2, r5, r6)
            goto L67
        L9c:
            sg.bigo.ads.ad.b.a.a(r4, r0, r2, r5, r8)
            goto L67
        La0:
            sg.bigo.ads.core.adview.h r5 = sg.bigo.ads.ad.interstitial.r.F
            sg.bigo.ads.ad.b.a.a(r4, r0, r2, r5, r1)
            goto L67
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.c.b.a(int, boolean, boolean):void");
    }

    public static /* synthetic */ void a(b bVar, long j, long j2, long j3) {
        if (j > 0) {
            ViewFlow viewFlow = bVar.q;
            if (!viewFlow.g && !viewFlow.e()) {
                bVar.q.setScrollEnabled(false);
                int iA = sg.bigo.ads.common.utils.e.a(bVar.j.getContext(), 40);
                int scrollX = bVar.q.getScrollX();
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iA, 0);
                valueAnimatorOfInt.setDuration(2 * j3);
                valueAnimatorOfInt.setStartDelay(j2);
                valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                AnonymousClass7 anonymousClass7 = new AnimatorListenerAdapter() { // from class: sg.bigo.ads.ad.interstitial.c.b.7
                    final /* synthetic */ long a;
                    final /* synthetic */ long b;

                    public AnonymousClass7(long j4, long j32) {
                        j = j4;
                        j = j32;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        b.a(b.this, j - 1, 300L, j);
                    }
                };
                valueAnimatorOfInt.addListener(anonymousClass7);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sg.bigo.ads.ad.interstitial.c.b.8
                    final /* synthetic */ AtomicBoolean a;
                    final /* synthetic */ Animator.AnimatorListener b;
                    final /* synthetic */ long c;
                    final /* synthetic */ long d;
                    final /* synthetic */ int e;

                    /* renamed from: sg.bigo.ads.ad.interstitial.c.b$8$1 */
                    public class AnonymousClass1 implements Runnable {
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                            b.a(b.this, j, 300L, j);
                        }
                    }

                    public AnonymousClass8(AtomicBoolean atomicBoolean2, Animator.AnimatorListener anonymousClass72, long j4, long j32, int scrollX2) {
                        atomicBoolean = atomicBoolean2;
                        animatorListener = anonymousClass72;
                        j = j4;
                        j = j32;
                        i = scrollX2;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        if (atomicBoolean.get()) {
                            return;
                        }
                        if (b.this.x.get()) {
                            atomicBoolean.set(true);
                            valueAnimator.removeListener(animatorListener);
                            valueAnimator.cancel();
                            b.this.y.add(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.b.8.1
                                public AnonymousClass1() {
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                                    b.a(b.this, j, 300L, j);
                                }
                            });
                            return;
                        }
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        if (animatedValue instanceof Integer) {
                            b.this.q.scrollTo(i + ((Integer) animatedValue).intValue(), b.this.q.getScrollY());
                        }
                    }
                });
                valueAnimatorOfInt.start();
                return;
            }
        }
        bVar.q.setScrollEnabled(true);
    }

    @Override // sg.bigo.ads.ad.interstitial.v
    public final void a(@NonNull sg.bigo.ads.ad.interstitial.r rVar, View view) {
    }

    @Override // sg.bigo.ads.ad.interstitial.v
    public final boolean a(@NonNull sg.bigo.ads.ad.interstitial.r rVar, @NonNull ViewGroup viewGroup, @NonNull View view, u.a aVar, int i, int i2, int i3, @Nullable View... viewArr) {
        return super.a(rVar, viewGroup, view, new u.a() { // from class: sg.bigo.ads.ad.interstitial.c.b.5
            final /* synthetic */ u.a a;

            public AnonymousClass5(u.a aVar2) {
                aVar = aVar2;
            }

            @Override // sg.bigo.ads.ad.interstitial.u.a
            public final Pair<String, String> a(@NonNull TextView textView, @Nullable String str, @Nullable String str2) {
                if (textView.getTag() == 2 && sg.bigo.ads.common.utils.q.a((CharSequence) str2)) {
                    str2 = b.this.f.getDescription();
                }
                u.a aVar2 = aVar;
                return aVar2 != null ? aVar2.a(textView, str, str2) : Pair.create(str, str2);
            }
        }, i, i2, i3, viewArr);
    }
}
