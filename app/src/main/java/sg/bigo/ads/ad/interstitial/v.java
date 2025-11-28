package sg.bigo.ads.ad.interstitial;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.Iterator;
import java.util.WeakHashMap;
import sg.bigo.ads.ad.interstitial.d;
import sg.bigo.ads.ad.interstitial.u;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.common.w.b;

/* loaded from: classes8.dex */
public abstract class v extends e {
    public static long c = 15;
    public static long d = 300;
    public static int e = 255;

    @NonNull
    public final sg.bigo.ads.ad.b.c f;

    @NonNull
    protected final sg.bigo.ads.api.a.m g;
    private long h = 0;
    private final WeakHashMap<Object, ValueCallback<Bitmap>> i = new WeakHashMap<>();

    /* renamed from: sg.bigo.ads.ad.interstitial.v$1 */
    public class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        public AnonymousClass1() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            v.this.h = SystemClock.elapsedRealtime();
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.v$2 */
    public class AnonymousClass2 implements ValueCallback<Bitmap> {
        final /* synthetic */ View a;
        final /* synthetic */ d.a b = null;

        /* renamed from: sg.bigo.ads.ad.interstitial.v$2$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ int a;

            /* renamed from: sg.bigo.ads.ad.interstitial.v$2$1$1 */
            public class C07881 extends b.a {
                final /* synthetic */ long a;

                public C07881(long j) {
                    j = j;
                }

                @Override // sg.bigo.ads.common.w.b.a
                public final long a() {
                    return j;
                }
            }

            public AnonymousClass1(int i) {
                i = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.common.w.b.a(view, i, new b.a() { // from class: sg.bigo.ads.ad.interstitial.v.2.1.1
                    final /* synthetic */ long a;

                    public C07881(long j) {
                        j = j;
                    }

                    @Override // sg.bigo.ads.common.w.b.a
                    public final long a() {
                        return j;
                    }
                });
            }
        }

        public AnonymousClass2(View view) {
            view = view;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (bitmap2 == null) {
                v.this.a(view, this);
                return;
            }
            Integer numA = sg.bigo.ads.common.w.b.a(bitmap2);
            if (numA != null) {
                d.a aVar = this.b;
                view.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.v.2.1
                    final /* synthetic */ int a;

                    /* renamed from: sg.bigo.ads.ad.interstitial.v$2$1$1 */
                    public class C07881 extends b.a {
                        final /* synthetic */ long a;

                        public C07881(long j) {
                            j = j;
                        }

                        @Override // sg.bigo.ads.common.w.b.a
                        public final long a() {
                            return j;
                        }
                    }

                    public AnonymousClass1(int i) {
                        i = i;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        sg.bigo.ads.common.w.b.a(view, i, new b.a() { // from class: sg.bigo.ads.ad.interstitial.v.2.1.1
                            final /* synthetic */ long a;

                            public C07881(long j) {
                                j = j;
                            }

                            @Override // sg.bigo.ads.common.w.b.a
                            public final long a() {
                                return j;
                            }
                        });
                    }
                });
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.v$3 */
    public class AnonymousClass3 implements ValueCallback<Bitmap> {
        final /* synthetic */ View a;
        final /* synthetic */ d.a b = null;

        /* renamed from: sg.bigo.ads.ad.interstitial.v$3$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap a;
            final /* synthetic */ long b;
            final /* synthetic */ Bitmap c;

            public AnonymousClass1(Bitmap bitmap, long j, Bitmap bitmap2) {
                bitmap = bitmap;
                j = j;
                bitmap = bitmap2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.common.w.b.a(view, new BitmapDrawable(view.getResources(), bitmap), j);
                if (AnonymousClass3.this.b != null) {
                    sg.bigo.ads.common.w.b.a(bitmap);
                }
            }
        }

        public AnonymousClass3(View view) {
            view = view;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            v vVar = v.this;
            if (bitmap2 == null) {
                vVar.a(view, this);
            } else {
                view.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.v.3.1
                    final /* synthetic */ Bitmap a;
                    final /* synthetic */ long b;
                    final /* synthetic */ Bitmap c;

                    public AnonymousClass1(Bitmap bitmap3, long j, Bitmap bitmap22) {
                        bitmap = bitmap3;
                        j = j;
                        bitmap = bitmap22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        sg.bigo.ads.common.w.b.a(view, new BitmapDrawable(view.getResources(), bitmap), j);
                        if (AnonymousClass3.this.b != null) {
                            sg.bigo.ads.common.w.b.a(bitmap);
                        }
                    }
                });
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.v$4 */
    public class AnonymousClass4 implements ValueCallback<Bitmap> {
        public AnonymousClass4() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                synchronized (v.this.i) {
                    try {
                        Iterator it = v.this.i.values().iterator();
                        while (it.hasNext()) {
                            ((ValueCallback) it.next()).onReceiveValue(bitmap2);
                        }
                        v.this.i.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public interface a {
        void a(View view);
    }

    public v(@NonNull sg.bigo.ads.ad.b.c cVar, @NonNull sg.bigo.ads.api.a.m mVar) {
        this.f = cVar;
        this.g = mVar;
    }

    @CallSuper
    public final void c(@NonNull r rVar) {
        if (this.i.isEmpty()) {
            return;
        }
        a(rVar, new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.v.4
            public AnonymousClass4() {
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                Bitmap bitmap2 = bitmap;
                if (bitmap2 != null) {
                    synchronized (v.this.i) {
                        try {
                            Iterator it = v.this.i.values().iterator();
                            while (it.hasNext()) {
                                ((ValueCallback) it.next()).onReceiveValue(bitmap2);
                            }
                            v.this.i.clear();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        });
    }

    public boolean d() {
        return false;
    }

    public abstract int e();

    public boolean f() {
        return false;
    }

    public static u a(@NonNull r rVar) {
        if (rVar != null) {
            return rVar.Z();
        }
        return null;
    }

    public final sg.bigo.ads.common.p b(r rVar) {
        if (d()) {
            sg.bigo.ads.common.p pVarH = a(rVar).h();
            if (pVarH.a()) {
                return pVarH;
            }
        }
        return s.a(this.f);
    }

    private static void a(View view, int i) {
        if (view == null) {
            return;
        }
        view.setBackgroundColor(i);
    }

    private void b(r rVar, View view) {
        int i;
        if (rVar == null || view == null) {
            return;
        }
        if (d() && (i = a(rVar).i) != 0) {
            a(view, i);
            return;
        }
        Integer numA = s.a((NativeAd) this.f);
        if (numA != null) {
            a(view, numA.intValue());
        } else {
            a(rVar, new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.v.2
                final /* synthetic */ View a;
                final /* synthetic */ d.a b = null;

                /* renamed from: sg.bigo.ads.ad.interstitial.v$2$1 */
                public class AnonymousClass1 implements Runnable {
                    final /* synthetic */ int a;

                    /* renamed from: sg.bigo.ads.ad.interstitial.v$2$1$1 */
                    public class C07881 extends b.a {
                        final /* synthetic */ long a;

                        public C07881(long j) {
                            j = j;
                        }

                        @Override // sg.bigo.ads.common.w.b.a
                        public final long a() {
                            return j;
                        }
                    }

                    public AnonymousClass1(int i) {
                        i = i;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        sg.bigo.ads.common.w.b.a(view, i, new b.a() { // from class: sg.bigo.ads.ad.interstitial.v.2.1.1
                            final /* synthetic */ long a;

                            public C07881(long j) {
                                j = j;
                            }

                            @Override // sg.bigo.ads.common.w.b.a
                            public final long a() {
                                return j;
                            }
                        });
                    }
                }

                public AnonymousClass2(View view2) {
                    view = view2;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 == null) {
                        v.this.a(view, this);
                        return;
                    }
                    Integer numA2 = sg.bigo.ads.common.w.b.a(bitmap2);
                    if (numA2 != null) {
                        d.a aVar = this.b;
                        view.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.v.2.1
                            final /* synthetic */ int a;

                            /* renamed from: sg.bigo.ads.ad.interstitial.v$2$1$1 */
                            public class C07881 extends b.a {
                                final /* synthetic */ long a;

                                public C07881(long j) {
                                    j = j;
                                }

                                @Override // sg.bigo.ads.common.w.b.a
                                public final long a() {
                                    return j;
                                }
                            }

                            public AnonymousClass1(int i2) {
                                i = i2;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                sg.bigo.ads.common.w.b.a(view, i, new b.a() { // from class: sg.bigo.ads.ad.interstitial.v.2.1.1
                                    final /* synthetic */ long a;

                                    public C07881(long j) {
                                        j = j;
                                    }

                                    @Override // sg.bigo.ads.common.w.b.a
                                    public final long a() {
                                        return j;
                                    }
                                });
                            }
                        });
                    }
                }
            });
        }
    }

    public final void a(View view, ValueCallback<Bitmap> valueCallback) {
        if (view != null) {
            synchronized (this.i) {
                this.i.put(view, valueCallback);
            }
        }
    }

    public void a(@NonNull r rVar, View view) {
        int i;
        Bitmap bitmapG;
        if (rVar == null || view == null) {
            return;
        }
        int iE = e();
        if (iE == 2) {
            i = ViewCompat.MEASURED_STATE_MASK;
        } else {
            if (iE == 3) {
                b(rVar, view);
                return;
            }
            if (iE == 4) {
                AnonymousClass3 anonymousClass3 = new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.v.3
                    final /* synthetic */ View a;
                    final /* synthetic */ d.a b = null;

                    /* renamed from: sg.bigo.ads.ad.interstitial.v$3$1 */
                    public class AnonymousClass1 implements Runnable {
                        final /* synthetic */ Bitmap a;
                        final /* synthetic */ long b;
                        final /* synthetic */ Bitmap c;

                        public AnonymousClass1(Bitmap bitmap3, long j, Bitmap bitmap22) {
                            bitmap = bitmap3;
                            j = j;
                            bitmap = bitmap22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            sg.bigo.ads.common.w.b.a(view, new BitmapDrawable(view.getResources(), bitmap), j);
                            if (AnonymousClass3.this.b != null) {
                                sg.bigo.ads.common.w.b.a(bitmap);
                            }
                        }
                    }

                    public AnonymousClass3(View view2) {
                        view = view2;
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                        Bitmap bitmap22 = bitmap;
                        v vVar = v.this;
                        if (bitmap22 == null) {
                            vVar.a(view, this);
                        } else {
                            view.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.v.3.1
                                final /* synthetic */ Bitmap a;
                                final /* synthetic */ long b;
                                final /* synthetic */ Bitmap c;

                                public AnonymousClass1(Bitmap bitmap3, long j, Bitmap bitmap222) {
                                    bitmap = bitmap3;
                                    j = j;
                                    bitmap = bitmap222;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    sg.bigo.ads.common.w.b.a(view, new BitmapDrawable(view.getResources(), bitmap), j);
                                    if (AnonymousClass3.this.b != null) {
                                        sg.bigo.ads.common.w.b.a(bitmap);
                                    }
                                }
                            });
                        }
                    }
                };
                if (!d() || (bitmapG = a(rVar).g()) == null) {
                    a(rVar, anonymousClass3);
                    return;
                } else {
                    anonymousClass3.onReceiveValue(bitmapG);
                    return;
                }
            }
            i = -1;
        }
        a(view2, i);
    }

    public static void a(@NonNull r rVar, ValueCallback<Bitmap> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        u uVarA = a(rVar);
        if (uVarA == null) {
            valueCallback.onReceiveValue(sg.bigo.ads.common.utils.d.a(1, 1, Bitmap.Config.ARGB_8888));
        } else {
            uVarA.a(valueCallback);
        }
    }

    public boolean a(@NonNull r rVar, @NonNull ViewGroup viewGroup, @NonNull View view, u.a aVar, int i, int i2, int i3, @Nullable View... viewArr) {
        u uVarA = a(rVar);
        if (uVarA == null) {
            return false;
        }
        uVarA.a(viewGroup, view, aVar, i, i2, i3, viewArr);
        sg.bigo.ads.common.utils.u.a(view, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: sg.bigo.ads.ad.interstitial.v.1
            public AnonymousClass1() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                v.this.h = SystemClock.elapsedRealtime();
            }
        });
        if (!f()) {
            return true;
        }
        u.a(view);
        return true;
    }

    public static /* synthetic */ boolean a(v vVar) {
        return (vVar.h != 0 ? SystemClock.elapsedRealtime() - vVar.h : 0L) > c;
    }
}
