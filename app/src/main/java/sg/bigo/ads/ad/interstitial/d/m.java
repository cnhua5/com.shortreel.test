package sg.bigo.ads.ad.interstitial.d;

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
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.b.a;
import sg.bigo.ads.ad.interstitial.multi_img.view.d;
import sg.bigo.ads.ad.interstitial.u;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.common.view.Indicator;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.common.view.ViewFlow;

/* loaded from: classes8.dex */
public class m extends a {
    protected LinearLayout A;
    protected sg.bigo.ads.ad.interstitial.multi_img.view.c B;
    protected sg.bigo.ads.ad.interstitial.multi_img.view.c C;
    protected sg.bigo.ads.ad.interstitial.multi_img.a D;
    protected sg.bigo.ads.ad.interstitial.multi_img.view.b E;
    protected sg.bigo.ads.ad.interstitial.multi_img.b F;
    private final Set<sg.bigo.ads.ad.interstitial.multi_img.view.d> G;
    private final a.InterfaceC0747a H;
    private final AtomicBoolean I;
    private final List<Runnable> J;
    protected ViewFlow x;
    protected Indicator y;
    protected RoundedFrameLayout z;

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$1 */
    public class AnonymousClass1 implements a.InterfaceC0747a {
        public AnonymousClass1() {
        }

        @Override // sg.bigo.ads.ad.b.a.InterfaceC0747a
        public final boolean a() {
            ViewFlow viewFlow = m.this.x;
            if (viewFlow != null) {
                return viewFlow.h;
            }
            return false;
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$10 */
    public class AnonymousClass10 implements ValueCallback<Bitmap> {
        final /* synthetic */ boolean a;
        final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a b;

        public AnonymousClass10(boolean z, sg.bigo.ads.ad.interstitial.multi_img.view.a aVar) {
            z = z;
            aVar = aVar;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                if (z) {
                    synchronized (m.this.G) {
                        m.this.G.remove(aVar);
                    }
                }
                aVar.a(bitmap2);
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$11 */
    public class AnonymousClass11 implements ValueCallback<Bitmap> {
        final /* synthetic */ Set a;

        public AnonymousClass11(Set set) {
            set = set;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (bitmap2 == null) {
                synchronized (m.this.G) {
                    m.this.G.addAll(set);
                }
                return;
            }
            for (sg.bigo.ads.ad.interstitial.multi_img.view.d dVar : set) {
                if (dVar instanceof sg.bigo.ads.ad.interstitial.multi_img.view.b) {
                    ((sg.bigo.ads.ad.interstitial.multi_img.view.b) dVar).a(bitmap2);
                } else if (dVar instanceof sg.bigo.ads.ad.interstitial.multi_img.view.a) {
                    ((sg.bigo.ads.ad.interstitial.multi_img.view.a) dVar).a(bitmap2);
                }
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$12 */
    public class AnonymousClass12 extends AnimatorListenerAdapter {
        final /* synthetic */ long a;
        final /* synthetic */ long b;

        public AnonymousClass12(long j, long j2) {
            j = j;
            j = j2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            m.a(m.this, j - 1, 300L, j);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$13 */
    public class AnonymousClass13 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ Animator.AnimatorListener b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;
        final /* synthetic */ int e;

        /* renamed from: sg.bigo.ads.ad.interstitial.d.m$13$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass13 anonymousClass13 = AnonymousClass13.this;
                m.a(m.this, j, 300L, j);
            }
        }

        public AnonymousClass13(AtomicBoolean atomicBoolean, Animator.AnimatorListener animatorListener, long j, long j2, int i) {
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
            if (m.this.I.get()) {
                atomicBoolean.set(true);
                valueAnimator.removeListener(animatorListener);
                valueAnimator.cancel();
                m.this.J.add(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.m.13.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass13 anonymousClass13 = AnonymousClass13.this;
                        m.a(m.this, j, 300L, j);
                    }
                });
                return;
            }
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue instanceof Integer) {
                m.this.x.scrollTo(i + ((Integer) animatedValue).intValue(), m.this.x.getScrollY());
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$14 */
    public class AnonymousClass14 implements ValueCallback<Integer> {
        public AnonymousClass14() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Integer num) {
            Iterator it = m.this.J.iterator();
            while (it.hasNext()) {
                m.this.x.post((Runnable) it.next());
            }
            m.this.J.clear();
            sg.bigo.ads.ad.interstitial.multi_img.f.a(m.this.x, (ValueCallback<Integer>) null);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$2 */
    public class AnonymousClass2 implements Runnable {

        /* renamed from: sg.bigo.ads.ad.interstitial.d.m$2$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                m mVar = m.this;
                if (mVar.x.g) {
                    return;
                }
                m.a(mVar, 3L, 0L, 300L);
            }
        }

        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.this.x.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.m.2.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    m mVar = m.this;
                    if (mVar.x.g) {
                        return;
                    }
                    m.a(mVar, 3L, 0L, 300L);
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$3 */
    public class AnonymousClass3 implements ViewFlow.d {
        public AnonymousClass3() {
        }

        @Override // sg.bigo.ads.common.view.ViewFlow.d
        public final void a() {
            ((sg.bigo.ads.ad.interstitial.u) m.this).c.a(8, 29);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$4 */
    public class AnonymousClass4 implements ValueCallback<sg.bigo.ads.ad.interstitial.multi_img.view.a> {

        /* renamed from: sg.bigo.ads.ad.interstitial.d.m$4$1 */
        public class AnonymousClass1 implements ValueCallback<Bitmap> {
            final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

            public AnonymousClass1(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar) {
                aVar = aVar;
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                Bitmap bitmap2 = bitmap;
                if (bitmap2 != null) {
                    synchronized (m.this.G) {
                        m.this.G.remove(aVar);
                    }
                    aVar.a(bitmap2);
                }
            }
        }

        public AnonymousClass4() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar) {
            m.this.a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.m.4.1
                final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

                public AnonymousClass1(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar2) {
                    aVar = aVar2;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 != null) {
                        synchronized (m.this.G) {
                            m.this.G.remove(aVar);
                        }
                        aVar.a(bitmap2);
                    }
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$5 */
    public class AnonymousClass5 implements d.a {
        final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

        public AnonymousClass5(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar) {
            aVar = aVar;
        }

        @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
        public final void a() {
            m.this.D.a(m.this.x.a(aVar.j));
        }

        @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
        public final void b() {
            aVar.r = null;
            a();
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$6 */
    public static /* synthetic */ class AnonymousClass6 {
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

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$7 */
    public class AnonymousClass7 implements u.a {
        final /* synthetic */ u.a a;

        public AnonymousClass7(u.a aVar) {
            aVar = aVar;
        }

        @Override // sg.bigo.ads.ad.interstitial.u.a
        public final Pair<String, String> a(@NonNull TextView textView, @Nullable String str, @Nullable String str2) {
            if (textView != null && textView.getTag() == 2 && sg.bigo.ads.common.utils.q.a((CharSequence) str2)) {
                str2 = ((sg.bigo.ads.ad.interstitial.u) m.this).c.getDescription();
            }
            u.a aVar = aVar;
            return aVar != null ? aVar.a(textView, str, str2) : Pair.create(str, str2);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$8 */
    public class AnonymousClass8 implements d.a {
        public AnonymousClass8() {
        }

        @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
        public final void a() {
            m mVar = m.this;
            m.this.D.a(mVar.x.a(mVar.E.j));
        }

        @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
        public final void b() {
            m.this.E.r = null;
            a();
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$9 */
    public class AnonymousClass9 implements ValueCallback<Bitmap> {
        final /* synthetic */ boolean a;

        public AnonymousClass9(boolean z) {
            z = z;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                if (z) {
                    synchronized (m.this.G) {
                        m.this.G.remove(m.this.E);
                    }
                }
                m.this.E.a(bitmap2);
            }
        }
    }

    public m(@NonNull sg.bigo.ads.ad.b.c cVar) {
        super(cVar);
        this.G = new HashSet();
        this.H = new a.InterfaceC0747a() { // from class: sg.bigo.ads.ad.interstitial.d.m.1
            public AnonymousClass1() {
            }

            @Override // sg.bigo.ads.ad.b.a.InterfaceC0747a
            public final boolean a() {
                ViewFlow viewFlow = m.this.x;
                if (viewFlow != null) {
                    return viewFlow.h;
                }
                return false;
            }
        };
        this.I = new AtomicBoolean(false);
        this.J = new ArrayList();
    }

    public final void A() {
        int iA = this.x.a(this.E.j);
        if (iA < 0 || iA == this.x.getCurrentItem()) {
            return;
        }
        this.x.b(iA);
    }

    @Nullable
    public final sg.bigo.ads.api.a.m B() {
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.F;
        if (bVar != null) {
            return bVar.a;
        }
        return null;
    }

    public boolean C() {
        return E() == sg.bigo.ads.ad.interstitial.multi_img.d.NONE;
    }

    public int D() {
        return w();
    }

    public sg.bigo.ads.ad.interstitial.multi_img.d E() {
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.F;
        return bVar != null ? bVar.b : sg.bigo.ads.ad.interstitial.multi_img.d.NONE;
    }

    public sg.bigo.ads.ad.interstitial.multi_img.c F() {
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.F;
        return bVar != null ? bVar.d : sg.bigo.ads.ad.interstitial.multi_img.c.FILL_MATCH_SELF;
    }

    public final void G() {
        this.I.set(true);
    }

    public final void H() {
        this.I.set(false);
        if (sg.bigo.ads.ad.interstitial.multi_img.f.a(this.x)) {
            sg.bigo.ads.ad.interstitial.multi_img.f.a(this.x, new ValueCallback<Integer>() { // from class: sg.bigo.ads.ad.interstitial.d.m.14
                public AnonymousClass14() {
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Integer num) {
                    Iterator it = m.this.J.iterator();
                    while (it.hasNext()) {
                        m.this.x.post((Runnable) it.next());
                    }
                    m.this.J.clear();
                    sg.bigo.ads.ad.interstitial.multi_img.f.a(m.this.x, (ValueCallback<Integer>) null);
                }
            });
            return;
        }
        Iterator<Runnable> it = this.J.iterator();
        while (it.hasNext()) {
            this.x.post(it.next());
        }
        this.J.clear();
    }

    public void I() {
        if (C()) {
            return;
        }
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.F;
        int iA = bVar != null ? bVar.a.a("video_play_page.multi_guide") : 0;
        switch (iA) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                a(iA, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.m.2

                    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$2$1 */
                    public class AnonymousClass1 implements Runnable {
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            m mVar = m.this;
                            if (mVar.x.g) {
                                return;
                            }
                            m.a(mVar, 3L, 0L, 300L);
                        }
                    }

                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        m.this.x.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.m.2.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                m mVar = m.this;
                                if (mVar.x.g) {
                                    return;
                                }
                                m.a(mVar, 3L, 0L, 300L);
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
                this.x.setFlipInterval((iA - 5) * 1000);
                this.x.c();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J() {
        /*
            Method dump skipped, instructions count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.d.m.J():void");
    }

    public final boolean K() {
        View viewA;
        ViewFlow viewFlow = this.x;
        if (viewFlow == null) {
            return false;
        }
        List<View> items = viewFlow.getItems();
        if (sg.bigo.ads.common.utils.k.a((Collection) items) || items.size() != 1 || (viewA = this.x.a(0)) == null) {
            return false;
        }
        Object tag = viewA.getTag(sg.bigo.ads.ad.interstitial.multi_img.view.d.e);
        if (tag instanceof sg.bigo.ads.ad.interstitial.multi_img.view.d) {
            sg.bigo.ads.ad.interstitial.multi_img.view.d dVar = (sg.bigo.ads.ad.interstitial.multi_img.view.d) tag;
            sg.bigo.ads.ad.interstitial.multi_img.c cVar = sg.bigo.ads.ad.interstitial.multi_img.c.FILL_MATCH_PARENT;
            dVar.a(cVar);
            dVar.a(4);
            this.x.setViewStyle(3);
            ((ViewFlow.b) viewA.getLayoutParams()).d = cVar.d;
            return true;
        }
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a, sg.bigo.ads.ad.interstitial.u
    public final void f() {
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar = this.E;
        if (bVar != null) {
            ((MediaView) bVar.l).c();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    @Nullable
    public final ViewGroup k() {
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar = this.E;
        if (bVar != null) {
            return bVar.k;
        }
        return null;
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    @Nullable
    public final MediaView l() {
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar = this.E;
        if (bVar != null) {
            return (MediaView) bVar.l;
        }
        return null;
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    @Nullable
    public final Button m() {
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar = this.E;
        if (bVar != null) {
            return bVar.a;
        }
        return null;
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    public final void p() {
        super.p();
        synchronized (this.G) {
            try {
                if (!this.G.isEmpty()) {
                    HashSet hashSet = new HashSet(this.G);
                    this.G.clear();
                    a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.m.11
                        final /* synthetic */ Set a;

                        public AnonymousClass11(Set hashSet2) {
                            set = hashSet2;
                        }

                        @Override // android.webkit.ValueCallback
                        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                            Bitmap bitmap2 = bitmap;
                            if (bitmap2 == null) {
                                synchronized (m.this.G) {
                                    m.this.G.addAll(set);
                                }
                                return;
                            }
                            for (sg.bigo.ads.ad.interstitial.multi_img.view.d dVar : set) {
                                if (dVar instanceof sg.bigo.ads.ad.interstitial.multi_img.view.b) {
                                    ((sg.bigo.ads.ad.interstitial.multi_img.view.b) dVar).a(bitmap2);
                                } else if (dVar instanceof sg.bigo.ads.ad.interstitial.multi_img.view.a) {
                                    ((sg.bigo.ads.ad.interstitial.multi_img.view.a) dVar).a(bitmap2);
                                }
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    public final void r() {
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    public final void s() {
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    @CallSuper
    public void t() {
        m mVar = this;
        super.t();
        Context context = mVar.q.getContext();
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = mVar.F;
        List<String> listA = bVar != null ? bVar.a() : null;
        sg.bigo.ads.ad.interstitial.multi_img.b bVar2 = mVar.F;
        boolean z = bVar2 != null && bVar2.e;
        sg.bigo.ads.ad.interstitial.multi_img.d dVarE = mVar.E();
        sg.bigo.ads.ad.interstitial.multi_img.c cVarF = mVar.F();
        sg.bigo.ads.common.p pVarA = sg.bigo.ads.ad.interstitial.s.a(((sg.bigo.ads.ad.interstitial.u) mVar).c);
        mVar.x = (ViewFlow) mVar.q.findViewById(R.id.inter_media_ad_view_flow);
        mVar.y = (Indicator) mVar.q.findViewById(R.id.inter_vf_indicator);
        int iX = mVar.x();
        if (iX == 3 || iX == 4) {
            mVar.D = new sg.bigo.ads.ad.interstitial.multi_img.a(mVar.q, mVar.x, mVar.o, iX);
        }
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar3 = new sg.bigo.ads.ad.interstitial.multi_img.view.b(context, cVarF, mVar.z(), mVar.w(), iX);
        mVar.E = bVar3;
        mVar.z = bVar3.j;
        ((MediaView) bVar3.l).setImageBlurBorder(false);
        mVar.E.a(pVarA.b, pVarA.c);
        if (mVar.E.b()) {
            boolean zAR = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) mVar).c.f()).aR();
            if (zAR) {
                synchronized (mVar.G) {
                    mVar.G.add(mVar.E);
                }
            }
            if (mVar.D != null) {
                mVar.E.r = new d.a() { // from class: sg.bigo.ads.ad.interstitial.d.m.8
                    public AnonymousClass8() {
                    }

                    @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
                    public final void a() {
                        m mVar2 = m.this;
                        m.this.D.a(mVar2.x.a(mVar2.E.j));
                    }

                    @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
                    public final void b() {
                        m.this.E.r = null;
                        a();
                    }
                };
            }
            mVar.a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.m.9
                final /* synthetic */ boolean a;

                public AnonymousClass9(boolean zAR2) {
                    z = zAR2;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 != null) {
                        if (z) {
                            synchronized (m.this.G) {
                                m.this.G.remove(m.this.E);
                            }
                        }
                        m.this.E.a(bitmap2);
                    }
                }
            });
        }
        mVar.A = (LinearLayout) mVar.q.findViewById(R.id.inter_media_bottom_layout);
        if (sg.bigo.ads.common.utils.q.a((CharSequence) ((sg.bigo.ads.ad.interstitial.u) mVar).c.getWarning())) {
            ((ViewGroup.MarginLayoutParams) mVar.A.getLayoutParams()).topMargin = sg.bigo.ads.common.utils.e.a(context, 8);
        }
        mVar.a(mVar.p);
        if (mVar.F != null) {
            mVar.x.setDividerWidth(sg.bigo.ads.common.utils.e.a(context, dVarE.f));
            mVar.x.setContentMaxWidthSpace(sg.bigo.ads.common.utils.e.a(context, dVarE.i));
            mVar.x.setViewStyle(dVarE.j);
            mVar.x.setOnItemChangeListener(new sg.bigo.ads.ad.interstitial.multi_img.f(dVarE, mVar.y, mVar.D));
            int i = 0;
            int i2 = 0;
            while (listA != null && i2 < listA.size()) {
                String str = listA.get(i2);
                if (!TextUtils.isEmpty(str) && URLUtil.isNetworkUrl(str)) {
                    mVar.a(context, cVarF, iX, str, ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) mVar).c.f()).al());
                    i++;
                }
                i2++;
                mVar = this;
            }
            int iMax = Math.max(dVarE == sg.bigo.ads.ad.interstitial.multi_img.d.CENTER ? 2 - i : 0, 0);
            if (z) {
                iMax = Math.max(iMax, 1);
            }
            int i3 = 0;
            while (i3 < iMax) {
                int i4 = i + 1;
                sg.bigo.ads.ad.interstitial.multi_img.view.a aVarA = a(context, cVarF, iX, (String) null, false);
                boolean zAR2 = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) this).c.f()).aR();
                if (zAR2) {
                    synchronized (this.G) {
                        this.G.add(aVarA);
                    }
                }
                a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.m.10
                    final /* synthetic */ boolean a;
                    final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a b;

                    public AnonymousClass10(boolean zAR22, sg.bigo.ads.ad.interstitial.multi_img.view.a aVarA2) {
                        z = zAR22;
                        aVar = aVarA2;
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null) {
                            if (z) {
                                synchronized (m.this.G) {
                                    m.this.G.remove(aVar);
                                }
                            }
                            aVar.a(bitmap2);
                        }
                    }
                });
                i3++;
                i = i4;
            }
            mVar = this;
            sg.bigo.ads.ad.interstitial.multi_img.d dVar = sg.bigo.ads.ad.interstitial.multi_img.d.CENTER;
            int i5 = dVarE == dVar ? i >> 1 : 0;
            ViewFlow.b bVar4 = new ViewFlow.b();
            bVar4.a = pVarA.b;
            bVar4.b = pVarA.c;
            bVar4.c = true;
            bVar4.d = cVarF.d;
            mVar.x.addView(mVar.z, Math.max(0, i5), bVar4);
            int i6 = AnonymousClass6.a[dVarE.ordinal()];
            if (i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4) {
                AnonymousClass3 anonymousClass3 = new ViewFlow.d() { // from class: sg.bigo.ads.ad.interstitial.d.m.3
                    public AnonymousClass3() {
                    }

                    @Override // sg.bigo.ads.common.view.ViewFlow.d
                    public final void a() {
                        ((sg.bigo.ads.ad.interstitial.u) m.this).c.a(8, 29);
                    }
                };
                sg.bigo.ads.ad.interstitial.multi_img.view.c cVar = new sg.bigo.ads.ad.interstitial.multi_img.view.c(context, true);
                mVar.B = cVar;
                mVar.x.setStartView(cVar.a);
                mVar.x.setOnStartViewShowListener(anonymousClass3);
                sg.bigo.ads.ad.interstitial.multi_img.view.c cVar2 = new sg.bigo.ads.ad.interstitial.multi_img.view.c(context, false);
                mVar.C = cVar2;
                mVar.x.setEndView(cVar2.a);
                mVar.x.setOnEndViewShowListener(anonymousClass3);
            }
            int iA = dVarE == dVar ? mVar.x.a(mVar.z) : 0;
            mVar.x.b(iA);
            sg.bigo.ads.ad.interstitial.multi_img.a aVar = mVar.D;
            if (aVar != null) {
                aVar.b(iA);
            }
        }
        mVar.b(mVar.y());
        mVar.I();
    }

    public boolean z() {
        return false;
    }

    private sg.bigo.ads.ad.interstitial.multi_img.view.a a(Context context, sg.bigo.ads.ad.interstitial.multi_img.c cVar, int i, String str, boolean z) {
        sg.bigo.ads.ad.interstitial.multi_img.view.a aVar = new sg.bigo.ads.ad.interstitial.multi_img.view.a(context, this.F, cVar, D(), i, str, z, new ValueCallback<sg.bigo.ads.ad.interstitial.multi_img.view.a>() { // from class: sg.bigo.ads.ad.interstitial.d.m.4

            /* renamed from: sg.bigo.ads.ad.interstitial.d.m$4$1 */
            public class AnonymousClass1 implements ValueCallback<Bitmap> {
                final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

                public AnonymousClass1(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar2) {
                    aVar = aVar2;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 != null) {
                        synchronized (m.this.G) {
                            m.this.G.remove(aVar);
                        }
                        aVar.a(bitmap2);
                    }
                }
            }

            public AnonymousClass4() {
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar2) {
                m.this.a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.m.4.1
                    final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

                    public AnonymousClass1(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar22) {
                        aVar = aVar22;
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null) {
                            synchronized (m.this.G) {
                                m.this.G.remove(aVar);
                            }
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
        this.x.addView(aVar.j, bVar);
        if (this.D != null) {
            aVar.r = new d.a() { // from class: sg.bigo.ads.ad.interstitial.d.m.5
                final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

                public AnonymousClass5(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar2) {
                    aVar = aVar2;
                }

                @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
                public final void a() {
                    m.this.D.a(m.this.x.a(aVar.j));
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

    public void b(int i) {
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    public void a(double d) {
        if (d <= 3.0d) {
            sg.bigo.ads.ad.interstitial.multi_img.view.c cVar = this.B;
            if (cVar != null) {
                cVar.a(false);
            }
            sg.bigo.ads.ad.interstitial.multi_img.view.c cVar2 = this.C;
            if (cVar2 != null) {
                cVar2.a(false);
                return;
            }
            return;
        }
        sg.bigo.ads.ad.interstitial.multi_img.view.c cVar3 = this.B;
        if (cVar3 != null) {
            cVar3.a(true);
        }
        sg.bigo.ads.ad.interstitial.multi_img.view.c cVar4 = this.C;
        if (cVar4 != null) {
            cVar4.a(true);
        }
    }

    public void a(int i, boolean z, int i2, boolean z2) {
        T t;
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar = this.E;
        if (bVar == null || (t = bVar.l) == 0) {
            return;
        }
        if (z2) {
            sg.bigo.ads.ad.b.a.a(this.q, t, 8, ((sg.bigo.ads.ad.interstitial.u) this).c, this.H);
        } else {
            sg.bigo.ads.ad.b.a.a(this.q, t, 8, ((sg.bigo.ads.ad.interstitial.u) this).c, i2);
        }
        if (z) {
            ((MediaView) this.E.l).setMediaAreaClickable(true);
            ((MediaView) this.E.l).b().a(false);
        } else {
            ((MediaView) this.E.l).setMediaAreaClickable(false);
            ((MediaView) this.E.l).b().a(true);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.u
    public final void a(@NonNull ViewGroup viewGroup, @NonNull View view, u.a aVar, int i, int i2, int i3, @Nullable View... viewArr) {
        super.a(viewGroup, view, new u.a() { // from class: sg.bigo.ads.ad.interstitial.d.m.7
            final /* synthetic */ u.a a;

            public AnonymousClass7(u.a aVar2) {
                aVar = aVar2;
            }

            @Override // sg.bigo.ads.ad.interstitial.u.a
            public final Pair<String, String> a(@NonNull TextView textView, @Nullable String str, @Nullable String str2) {
                if (textView != null && textView.getTag() == 2 && sg.bigo.ads.common.utils.q.a((CharSequence) str2)) {
                    str2 = ((sg.bigo.ads.ad.interstitial.u) m.this).c.getDescription();
                }
                u.a aVar2 = aVar;
                return aVar2 != null ? aVar2.a(textView, str, str2) : Pair.create(str, str2);
            }
        }, i, i2, i3, viewArr);
        J();
    }

    public final void a(sg.bigo.ads.ad.interstitial.a aVar, @NonNull ViewGroup viewGroup, @NonNull sg.bigo.ads.ad.interstitial.x xVar, @NonNull sg.bigo.ads.ad.interstitial.multi_img.b bVar, sg.bigo.ads.ad.interstitial.f fVar) {
        this.F = bVar;
        a(aVar, viewGroup, xVar, bVar.a, fVar);
    }

    public static /* synthetic */ void a(m mVar, long j, long j2, long j3) {
        if (j > 0) {
            ViewFlow viewFlow = mVar.x;
            if (!viewFlow.g && !viewFlow.e()) {
                mVar.x.setScrollEnabled(false);
                int iA = sg.bigo.ads.common.utils.e.a(mVar.q.getContext(), 40);
                int scrollX = mVar.x.getScrollX();
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iA, 0);
                valueAnimatorOfInt.setDuration(2 * j3);
                valueAnimatorOfInt.setStartDelay(j2);
                valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                AnonymousClass12 anonymousClass12 = new AnimatorListenerAdapter() { // from class: sg.bigo.ads.ad.interstitial.d.m.12
                    final /* synthetic */ long a;
                    final /* synthetic */ long b;

                    public AnonymousClass12(long j4, long j32) {
                        j = j4;
                        j = j32;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        m.a(m.this, j - 1, 300L, j);
                    }
                };
                valueAnimatorOfInt.addListener(anonymousClass12);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sg.bigo.ads.ad.interstitial.d.m.13
                    final /* synthetic */ AtomicBoolean a;
                    final /* synthetic */ Animator.AnimatorListener b;
                    final /* synthetic */ long c;
                    final /* synthetic */ long d;
                    final /* synthetic */ int e;

                    /* renamed from: sg.bigo.ads.ad.interstitial.d.m$13$1 */
                    public class AnonymousClass1 implements Runnable {
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass13 anonymousClass13 = AnonymousClass13.this;
                            m.a(m.this, j, 300L, j);
                        }
                    }

                    public AnonymousClass13(AtomicBoolean atomicBoolean2, Animator.AnimatorListener anonymousClass122, long j4, long j32, int scrollX2) {
                        atomicBoolean = atomicBoolean2;
                        animatorListener = anonymousClass122;
                        j = j4;
                        j = j32;
                        i = scrollX2;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        if (atomicBoolean.get()) {
                            return;
                        }
                        if (m.this.I.get()) {
                            atomicBoolean.set(true);
                            valueAnimator.removeListener(animatorListener);
                            valueAnimator.cancel();
                            m.this.J.add(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.m.13.1
                                public AnonymousClass1() {
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    AnonymousClass13 anonymousClass13 = AnonymousClass13.this;
                                    m.a(m.this, j, 300L, j);
                                }
                            });
                            return;
                        }
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        if (animatedValue instanceof Integer) {
                            m.this.x.scrollTo(i + ((Integer) animatedValue).intValue(), m.this.x.getScrollY());
                        }
                    }
                });
                valueAnimatorOfInt.start();
                return;
            }
        }
        mVar.x.setScrollEnabled(true);
    }

    public void a(sg.bigo.ads.ad.interstitial.r rVar) {
    }
}
