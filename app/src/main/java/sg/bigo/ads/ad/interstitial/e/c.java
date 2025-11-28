package sg.bigo.ads.ad.interstitial.e;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import sg.bigo.ads.ad.interstitial.t;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.IconAds;
import sg.bigo.ads.api.IconAdsRequest;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.utils.b;
import sg.bigo.ads.common.utils.n;
import sg.bigo.ads.common.utils.r;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.RealtimeBlurLinearLayout;
import sg.bigo.ads.common.w.b;

/* loaded from: classes8.dex */
public final class c {
    public final t a;
    public final sg.bigo.ads.ad.interstitial.e.a.a b;
    public final sg.bigo.ads.ad.interstitial.e.a.c c;
    final sg.bigo.ads.ad.interstitial.g.a d;
    public IconAds e;
    public int f;
    public b h;
    public b i;
    public sg.bigo.ads.ad.interstitial.e.a j;
    public sg.bigo.ads.ad.interstitial.e.a k;
    public n l;
    public n m;
    public final a g = new a((byte) 0);
    public boolean n = false;
    public String o = "";
    public boolean p = false;
    public List<NativeAd> q = new ArrayList();
    public List<NativeAd> r = new ArrayList();
    public Map<Integer, Boolean> s = new ConcurrentHashMap();
    public Map<Integer, Boolean> t = new ConcurrentHashMap();
    List<Integer> u = new ArrayList();
    List<Integer> v = new ArrayList();
    final sg.bigo.ads.api.d w = new sg.bigo.ads.api.d() { // from class: sg.bigo.ads.ad.interstitial.e.c.1
        public AnonymousClass1() {
        }

        private int a(@NonNull NativeAd nativeAd, @NonNull List<NativeAd> list) {
            c cVar = c.this;
            int iA = sg.bigo.ads.ad.interstitial.e.a.b.a(cVar.p ? cVar.b : cVar.c);
            int iIndexOf = list.indexOf(nativeAd);
            if (iA == 0) {
                return 0;
            }
            return iIndexOf / iA;
        }

        @Override // sg.bigo.ads.api.d
        public final void b(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad click.");
            n nVar = c.this.l;
            if (nVar != null) {
                nVar.b();
                c.this.l = null;
            }
            n nVar2 = c.this.m;
            if (nVar2 != null) {
                nVar2.b();
                c.this.m = null;
            }
        }

        @Override // sg.bigo.ads.api.d
        public final void c(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad click.");
        }

        @Override // sg.bigo.ads.api.d
        public final void d(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad click.");
        }

        @Override // sg.bigo.ads.api.d
        public final void a(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.ad.interstitial.e.a.b bVar;
            List<Integer> list;
            List<NativeAd> list2;
            Map<Integer, Boolean> map;
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad impression.");
            c cVar = c.this;
            if (cVar.p) {
                bVar = cVar.b;
                list = cVar.u;
                list2 = cVar.q;
                map = cVar.s;
            } else {
                bVar = cVar.c;
                list = cVar.v;
                list2 = cVar.r;
                map = cVar.t;
            }
            c.a(bVar, list, list2, map, a(nativeAd, list2));
        }

        @Override // sg.bigo.ads.api.d
        public final void a(@NonNull NativeAd nativeAd, @NonNull AdError adError) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad error, code=" + adError.getCode() + ", message=" + adError.getMessage());
        }
    };

    /* renamed from: sg.bigo.ads.ad.interstitial.e.c$1 */
    public class AnonymousClass1 extends sg.bigo.ads.api.d {
        public AnonymousClass1() {
        }

        private int a(@NonNull NativeAd nativeAd, @NonNull List<NativeAd> list) {
            c cVar = c.this;
            int iA = sg.bigo.ads.ad.interstitial.e.a.b.a(cVar.p ? cVar.b : cVar.c);
            int iIndexOf = list.indexOf(nativeAd);
            if (iA == 0) {
                return 0;
            }
            return iIndexOf / iA;
        }

        @Override // sg.bigo.ads.api.d
        public final void b(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad click.");
            n nVar = c.this.l;
            if (nVar != null) {
                nVar.b();
                c.this.l = null;
            }
            n nVar2 = c.this.m;
            if (nVar2 != null) {
                nVar2.b();
                c.this.m = null;
            }
        }

        @Override // sg.bigo.ads.api.d
        public final void c(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad click.");
        }

        @Override // sg.bigo.ads.api.d
        public final void d(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad click.");
        }

        @Override // sg.bigo.ads.api.d
        public final void a(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.ad.interstitial.e.a.b bVar;
            List<Integer> list;
            List<NativeAd> list2;
            Map<Integer, Boolean> map;
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad impression.");
            c cVar = c.this;
            if (cVar.p) {
                bVar = cVar.b;
                list = cVar.u;
                list2 = cVar.q;
                map = cVar.s;
            } else {
                bVar = cVar.c;
                list = cVar.v;
                list2 = cVar.r;
                map = cVar.t;
            }
            c.a(bVar, list, list2, map, a(nativeAd, list2));
        }

        @Override // sg.bigo.ads.api.d
        public final void a(@NonNull NativeAd nativeAd, @NonNull AdError adError) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad error, code=" + adError.getCode() + ", message=" + adError.getMessage());
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.e.c$2 */
    public class AnonymousClass2 implements AdLoadListener<IconAds> {
        public AnonymousClass2() {
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        public final /* synthetic */ void onAdLoaded(@NonNull Ad ad) {
            IconAds iconAds = (IconAds) ad;
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "load icon ads onAdLoaded");
            c cVar = c.this;
            if (cVar.a() || iconAds == null) {
                return;
            }
            cVar.e = iconAds;
            iconAds.setAdInteractionListener(cVar.w);
            c.b(cVar.k, cVar.i);
            c.b(cVar.j, cVar.h);
            if (iconAds instanceof sg.bigo.ads.ad.a.a) {
                for (sg.bigo.ads.ad.b.a.c cVar2 : ((sg.bigo.ads.ad.a.a) iconAds).a) {
                    sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) cVar2.f();
                    if (aVar != null) {
                        o.a aVarAv = aVar.av();
                        String strC = aVarAv != null ? aVarAv.c() : null;
                        if (URLUtil.isNetworkUrl(strC)) {
                            if (sg.bigo.ads.api.a.i.a.n().a(9) && URLUtil.isHttpUrl(strC)) {
                                sg.bigo.ads.core.d.b.a(aVar, 3000, 10220, "Invalid http url: ".concat(String.valueOf(strC)));
                            } else {
                                sg.bigo.ads.common.p.e.b(cVar2.b.e, sg.bigo.ads.common.u.a.e.i(), strC, aVar.al(), cVar2);
                            }
                        }
                    }
                }
            }
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        public final void onError(@NonNull AdError adError) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "load icon ads error, code=" + adError.getCode() + ", message=" + adError.getMessage());
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.e.c$3 */
    public class AnonymousClass3 extends b {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ViewGroup viewGroup, sg.bigo.ads.ad.interstitial.e.a.b bVar, int i) {
            super(viewGroup, bVar, (byte) 0);
            i = i;
        }

        /* JADX WARN: Code restructure failed: missing block: B:83:0x006e, code lost:
        
            if (r3 == 2) goto L84;
         */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0067  */
        @Override // sg.bigo.ads.ad.interstitial.e.c.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean a() {
            /*
                Method dump skipped, instructions count: 227
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.e.c.AnonymousClass3.a():boolean");
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.e.c$4 */
    public class AnonymousClass4 extends b {
        final /* synthetic */ ViewGroup a;
        private boolean e = false;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(ViewGroup viewGroup, sg.bigo.ads.ad.interstitial.e.a.b bVar, ViewGroup viewGroup2) {
            super(viewGroup, bVar, (byte) 0);
            viewGroup = viewGroup2;
            this.e = false;
        }

        @Override // sg.bigo.ads.ad.interstitial.e.c.b
        public final void a(sg.bigo.ads.ad.interstitial.e.a aVar) {
            sg.bigo.ads.ad.interstitial.g.a aVar2;
            RealtimeBlurLinearLayout realtimeBlurLinearLayout;
            super.a(aVar);
            if (!this.e || (aVar2 = c.this.d) == null || (realtimeBlurLinearLayout = aVar.a) == null) {
                return;
            }
            aVar2.a(realtimeBlurLinearLayout);
        }

        /* JADX WARN: Removed duplicated region for block: B:82:0x00fd  */
        @Override // sg.bigo.ads.ad.interstitial.e.c.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean a() {
            /*
                Method dump skipped, instructions count: 264
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.e.c.AnonymousClass4.a():boolean");
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.e.c$5 */
    public class AnonymousClass5 extends n {
        final /* synthetic */ List a;
        final /* synthetic */ sg.bigo.ads.ad.interstitial.e.a.b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(long j, List list, sg.bigo.ads.ad.interstitial.e.a.b bVar) {
            super(j, 1000L);
            list = list;
            bVar = bVar;
        }

        @Override // sg.bigo.ads.common.utils.n
        public final void a() {
            NativeAd nativeAd = (NativeAd) list.get(0);
            if (nativeAd instanceof sg.bigo.ads.ad.b.c) {
                sg.bigo.ads.ad.b.a.c cVar = (sg.bigo.ads.ad.b.a.c) nativeAd;
                if (cVar.g) {
                    return;
                }
                cVar.a(bVar.b(), 22);
            }
        }

        @Override // sg.bigo.ads.common.utils.n
        public final void a(long j) {
        }
    }

    public static class a implements IconAdsRequest.b {
        public int a;

        private a() {
            this.a = 1;
        }

        @Override // sg.bigo.ads.api.IconAdsRequest.b
        public final int a() {
            return this.a;
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static abstract class b implements Runnable {
        private long a;
        private boolean b;

        @NonNull
        public final ViewGroup c;

        @NonNull
        public final sg.bigo.ads.ad.interstitial.e.a.b d;
        private boolean e;
        private boolean f;

        /* renamed from: sg.bigo.ads.ad.interstitial.e.c$b$1 */
        public class AnonymousClass1 extends b.a {
            final /* synthetic */ long a = 300;

            public AnonymousClass1() {
            }

            @Override // sg.bigo.ads.common.w.b.a
            public final long a() {
                return this.a;
            }
        }

        /* renamed from: sg.bigo.ads.ad.interstitial.e.c$b$2 */
        public class AnonymousClass2 extends b.c {
            final /* synthetic */ ValueAnimator a;
            final /* synthetic */ sg.bigo.ads.ad.interstitial.e.a b;

            public AnonymousClass2(ValueAnimator valueAnimator, sg.bigo.ads.ad.interstitial.e.a aVar) {
                valueAnimator = valueAnimator;
                aVar = aVar;
            }

            @Override // sg.bigo.ads.common.utils.b.c, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                b.this.a(aVar);
            }

            @Override // sg.bigo.ads.common.utils.b.c, android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                ValueAnimator valueAnimator = valueAnimator;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
            }
        }

        /* renamed from: sg.bigo.ads.ad.interstitial.e.c$b$3 */
        public class AnonymousClass3 implements Runnable {
            final /* synthetic */ View a;
            final /* synthetic */ ViewGroup b;
            final /* synthetic */ View c;
            final /* synthetic */ Integer d;
            final /* synthetic */ sg.bigo.ads.ad.interstitial.e.a e;

            /* renamed from: sg.bigo.ads.ad.interstitial.e.c$b$3$1 */
            public class AnonymousClass1 extends sg.bigo.ads.common.h {
                final /* synthetic */ ValueAnimator a;

                public AnonymousClass1(ValueAnimator valueAnimator) {
                    valueAnimator = valueAnimator;
                }

                @Override // sg.bigo.ads.common.h, android.transition.Transition.TransitionListener
                public final void onTransitionEnd(Transition transition) {
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    b.this.a(aVar);
                }

                @Override // sg.bigo.ads.common.h, android.transition.Transition.TransitionListener
                public final void onTransitionStart(Transition transition) {
                    ValueAnimator valueAnimator = valueAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }

            public AnonymousClass3(View view, ViewGroup viewGroup, View view2, Integer num, sg.bigo.ads.ad.interstitial.e.a aVar) {
                view = view;
                viewGroup = viewGroup;
                view = view2;
                num = num;
                aVar = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                u.b(view);
                viewGroup.addView(view, view.getLayoutParams());
                ValueAnimator valueAnimatorA = b.this.a(num);
                TransitionSet transitionSet = new TransitionSet();
                transitionSet.addTransition(new ChangeBounds());
                transitionSet.setDuration(300L);
                transitionSet.addListener((Transition.TransitionListener) new sg.bigo.ads.common.h() { // from class: sg.bigo.ads.ad.interstitial.e.c.b.3.1
                    final /* synthetic */ ValueAnimator a;

                    public AnonymousClass1(ValueAnimator valueAnimatorA2) {
                        valueAnimator = valueAnimatorA2;
                    }

                    @Override // sg.bigo.ads.common.h, android.transition.Transition.TransitionListener
                    public final void onTransitionEnd(Transition transition) {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        b.this.a(aVar);
                    }

                    @Override // sg.bigo.ads.common.h, android.transition.Transition.TransitionListener
                    public final void onTransitionStart(Transition transition) {
                        ValueAnimator valueAnimator = valueAnimator;
                        if (valueAnimator != null) {
                            valueAnimator.start();
                        }
                    }
                });
                TransitionManager.beginDelayedTransition(viewGroup, transitionSet);
            }
        }

        /* renamed from: sg.bigo.ads.ad.interstitial.e.c$b$4 */
        public class AnonymousClass4 implements Runnable {
            final /* synthetic */ sg.bigo.ads.ad.interstitial.e.a a;

            public AnonymousClass4(sg.bigo.ads.ad.interstitial.e.a aVar) {
                aVar = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.ad.interstitial.e.a aVar = aVar;
                aVar.b.setFlipInterval(aVar.c);
                aVar.b.c();
            }
        }

        private b(@NonNull ViewGroup viewGroup, @NonNull sg.bigo.ads.ad.interstitial.e.a.b bVar) {
            this.c = viewGroup;
            this.d = bVar;
            this.a = 0L;
            this.b = false;
            this.e = false;
            this.f = false;
        }

        public final ValueAnimator a(@Nullable Integer num) {
            if (num == null) {
                return null;
            }
            return sg.bigo.ads.common.w.b.a(this.c, num.intValue(), new b.a() { // from class: sg.bigo.ads.ad.interstitial.e.c.b.1
                final /* synthetic */ long a = 300;

                public AnonymousClass1() {
                }

                @Override // sg.bigo.ads.common.w.b.a
                public final long a() {
                    return this.a;
                }
            });
        }

        public abstract boolean a();

        public final void b() {
            this.b = true;
            this.e = false;
            this.c.removeCallbacks(this);
        }

        public final void c() {
            this.e = false;
            this.f = true;
            this.c.removeCallbacks(this);
        }

        public final boolean d() {
            if (this.b || this.e) {
                return false;
            }
            this.e = true;
            this.f = false;
            if (this.a == 0) {
                this.a = SystemClock.elapsedRealtime();
            }
            this.c.postDelayed(this, Math.max(this.d.j() - (SystemClock.elapsedRealtime() - this.a), 0L));
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.b && !this.f && a()) {
                this.b = true;
            }
            this.e = false;
        }

        public /* synthetic */ b(ViewGroup viewGroup, sg.bigo.ads.ad.interstitial.e.a.b bVar, byte b) {
            this(viewGroup, bVar);
        }

        public final void a(@NonNull ViewGroup viewGroup, @NonNull View view, @Nullable Integer num, sg.bigo.ads.ad.interstitial.e.a aVar) {
            u.b(view);
            viewGroup.addView(view);
            sg.bigo.ads.common.e.a.a(view, 100.0f);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).addRule(12);
            } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 80;
            }
            ValueAnimator valueAnimatorA = a(num);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.1f, 1, 0.0f);
            translateAnimation.setDuration(300L);
            translateAnimation.setAnimationListener(new b.c() { // from class: sg.bigo.ads.ad.interstitial.e.c.b.2
                final /* synthetic */ ValueAnimator a;
                final /* synthetic */ sg.bigo.ads.ad.interstitial.e.a b;

                public AnonymousClass2(ValueAnimator valueAnimatorA2, sg.bigo.ads.ad.interstitial.e.a aVar2) {
                    valueAnimator = valueAnimatorA2;
                    aVar = aVar2;
                }

                @Override // sg.bigo.ads.common.utils.b.c, android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    b.this.a(aVar);
                }

                @Override // sg.bigo.ads.common.utils.b.c, android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    ValueAnimator valueAnimator = valueAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            });
            view.startAnimation(translateAnimation);
        }

        public void a(sg.bigo.ads.ad.interstitial.e.a aVar) {
            if (aVar != null && aVar.c > 0) {
                aVar.b.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.e.c.b.4
                    final /* synthetic */ sg.bigo.ads.ad.interstitial.e.a a;

                    public AnonymousClass4(sg.bigo.ads.ad.interstitial.e.a aVar2) {
                        aVar = aVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        sg.bigo.ads.ad.interstitial.e.a aVar2 = aVar;
                        aVar2.b.setFlipInterval(aVar2.c);
                        aVar.b.c();
                    }
                });
            }
        }
    }

    public c(@NonNull t tVar, @NonNull m mVar, @Nullable sg.bigo.ads.ad.interstitial.g.a aVar) {
        this.a = tVar;
        this.b = new sg.bigo.ads.ad.interstitial.e.a.a(mVar);
        this.c = new sg.bigo.ads.ad.interstitial.e.a.c(mVar, aVar == null || aVar.g());
        this.d = aVar;
    }

    public static /* synthetic */ List a(IconAds iconAds) {
        if (!(iconAds instanceof sg.bigo.ads.ad.a.a)) {
            if (iconAds != null) {
                return Arrays.asList(iconAds.getNativeAds());
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (sg.bigo.ads.ad.b.a.c cVar : ((sg.bigo.ads.ad.a.a) iconAds).a) {
            if (!cVar.isExpired() && !cVar.i) {
                if (cVar.x) {
                    arrayList.add(cVar);
                } else if (!cVar.y) {
                    arrayList2.add(cVar);
                }
            }
        }
        arrayList.addAll(arrayList2);
        sg.bigo.ads.ad.b.a.c[] cVarArr = new sg.bigo.ads.ad.b.a.c[arrayList.size()];
        sg.bigo.ads.common.utils.k.a(arrayList, cVarArr);
        return Arrays.asList(cVarArr);
    }

    private void d() {
        b();
        sg.bigo.ads.ad.interstitial.e.a aVar = this.j;
        if (aVar != null) {
            aVar.b.d();
            u.b(this.j.a);
        }
        this.j = null;
    }

    public final void b() {
        b bVar = this.h;
        if (bVar != null) {
            bVar.b();
        }
        this.h = null;
    }

    public final void c() {
        b bVar = this.i;
        if (bVar != null) {
            bVar.b();
        }
        this.i = null;
    }

    public static /* synthetic */ n a(c cVar, sg.bigo.ads.ad.interstitial.e.a.b bVar, List list) {
        int iO;
        if (bVar == null || !bVar.a() || (iO = bVar.o()) < 0) {
            return null;
        }
        return new n(r.a.a(iO)) { // from class: sg.bigo.ads.ad.interstitial.e.c.5
            final /* synthetic */ List a;
            final /* synthetic */ sg.bigo.ads.ad.interstitial.e.a.b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(long j, List list2, sg.bigo.ads.ad.interstitial.e.a.b bVar2) {
                super(j, 1000L);
                list = list2;
                bVar = bVar2;
            }

            @Override // sg.bigo.ads.common.utils.n
            public final void a() {
                NativeAd nativeAd = (NativeAd) list.get(0);
                if (nativeAd instanceof sg.bigo.ads.ad.b.c) {
                    sg.bigo.ads.ad.b.a.c cVar2 = (sg.bigo.ads.ad.b.a.c) nativeAd;
                    if (cVar2.g) {
                        return;
                    }
                    cVar2.a(bVar.b(), 22);
                }
            }

            @Override // sg.bigo.ads.common.utils.n
            public final void a(long j) {
            }
        };
    }

    public static void b(sg.bigo.ads.ad.interstitial.e.a aVar, b bVar) {
        if (aVar == null) {
            if (bVar != null) {
                bVar.d();
            }
        } else {
            int i = aVar.c;
            if (i > 0) {
                aVar.b.setFlipInterval(i);
                aVar.b.c();
            }
        }
    }

    public final void a(ViewGroup viewGroup, int i) {
        sg.bigo.ads.core.d.b.a((sg.bigo.ads.api.core.c) this.a.f(), i);
        this.p = true;
        if (viewGroup == null) {
            a(this.b, "endPageView is null", i);
            return;
        }
        if (sg.bigo.ads.ad.interstitial.e.a.b.b(this.b)) {
            a(this.b, "config is invalid", i);
            return;
        }
        if (!a(i)) {
            a(this.b, "icon request hasScene return false", i);
            return;
        }
        d();
        AnonymousClass3 anonymousClass3 = new b(viewGroup, this.b) { // from class: sg.bigo.ads.ad.interstitial.e.c.3
            final /* synthetic */ int a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ViewGroup viewGroup2, sg.bigo.ads.ad.interstitial.e.a.b bVar, int i2) {
                super(viewGroup2, bVar, (byte) 0);
                i = i2;
            }

            @Override // sg.bigo.ads.ad.interstitial.e.c.b
            public final boolean a() {
                /*
                    Method dump skipped, instructions count: 227
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.e.c.AnonymousClass3.a():boolean");
            }
        };
        this.h = anonymousClass3;
        anonymousClass3.d();
    }

    public final void a(sg.bigo.ads.ad.interstitial.e.a.b bVar, String str, int i) {
        if (bVar != null) {
            sg.bigo.ads.core.d.b.a(this.a.f(), str, i, bVar.i(), this.o, bVar.f());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(sg.bigo.ads.ad.interstitial.e.a.b r7, java.util.List r8, java.util.List r9, java.util.Map r10, int r11) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.e.c.a(sg.bigo.ads.ad.interstitial.e.a.b, java.util.List, java.util.List, java.util.Map, int):void");
    }

    public static void a(sg.bigo.ads.ad.interstitial.e.a aVar, b bVar) {
        if (aVar != null) {
            aVar.b.d();
        } else if (bVar != null) {
            bVar.c();
        }
    }

    public static /* synthetic */ void a(c cVar, int i) {
        Ad ad = cVar.e;
        if (ad instanceof sg.bigo.ads.api.b.e) {
            ((sg.bigo.ads.api.b.e) ad).b = i;
        }
    }

    public static /* synthetic */ void a(c cVar, sg.bigo.ads.ad.interstitial.e.a.b bVar, int i, List list) {
        if (bVar == null || list == null) {
            return;
        }
        sg.bigo.ads.core.d.b.a(cVar.a.f(), i, bVar.i(), cVar.o, list.size(), bVar.f(), bVar.a());
    }

    public static /* synthetic */ void a(c cVar, boolean z) {
        Ad ad = cVar.e;
        if (ad instanceof sg.bigo.ads.api.b.e) {
            ((sg.bigo.ads.api.b.e) ad).c = z;
        }
    }

    public final boolean a() {
        t tVar = this.a;
        return tVar.i || tVar.z.i;
    }

    public final boolean a(int i) {
        return (this.f & i) == i;
    }
}
