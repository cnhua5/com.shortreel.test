package sg.bigo.ads.ad.interstitial.d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import java.util.Iterator;
import java.util.WeakHashMap;
import sg.bigo.ads.R;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.common.w.b;

/* loaded from: classes8.dex */
public abstract class a extends sg.bigo.ads.ad.interstitial.u {
    public static long k = sg.bigo.ads.ad.interstitial.v.c;
    public static long l = sg.bigo.ads.ad.interstitial.v.d;
    public static int m = sg.bigo.ads.ad.interstitial.v.e;
    protected final WeakHashMap<Object, ValueCallback<Bitmap>> n;
    protected final sg.bigo.ads.ad.interstitial.d o;
    protected sg.bigo.ads.ad.interstitial.r p;

    @Nullable
    protected ViewGroup q;
    protected ViewGroup r;

    @Nullable
    protected sg.bigo.ads.ad.interstitial.x s;

    @Nullable
    protected sg.bigo.ads.api.a.m t;

    @Nullable
    protected sg.bigo.ads.ad.interstitial.f u;

    @Nullable
    protected TextView v;
    boolean w;
    private final ValueCallback<Double> x;
    private long y;

    /* renamed from: sg.bigo.ads.ad.interstitial.d.a$1 */
    public class AnonymousClass1 implements ValueCallback<Double> {
        public AnonymousClass1() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Double d) {
            Double d2 = d;
            if (d2 != null) {
                a.this.a(d2.doubleValue());
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.a$2 */
    public class AnonymousClass2 implements ViewTreeObserver.OnGlobalLayoutListener {
        public AnonymousClass2() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            a.this.y = SystemClock.elapsedRealtime();
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.a$3 */
    public class AnonymousClass3 implements ValueCallback<Bitmap> {
        public AnonymousClass3() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                synchronized (a.this.n) {
                    try {
                        Iterator<ValueCallback<Bitmap>> it = a.this.n.values().iterator();
                        while (it.hasNext()) {
                            it.next().onReceiveValue(bitmap2);
                        }
                        a.this.n.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.a$4 */
    public class AnonymousClass4 implements ValueCallback<Bitmap> {

        /* renamed from: sg.bigo.ads.ad.interstitial.d.a$4$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Integer a;
            final /* synthetic */ long b;

            /* renamed from: sg.bigo.ads.ad.interstitial.d.a$4$1$1 */
            public class C07751 extends b.a {
                public C07751() {
                }

                @Override // sg.bigo.ads.common.w.b.a
                public final long a() {
                    return j;
                }
            }

            public AnonymousClass1(Integer num, long j) {
                num = num;
                j = j;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                sg.bigo.ads.common.w.b.a(aVar.q, aVar.o.a(num.intValue()), new b.a() { // from class: sg.bigo.ads.ad.interstitial.d.a.4.1.1
                    public C07751() {
                    }

                    @Override // sg.bigo.ads.common.w.b.a
                    public final long a() {
                        return j;
                    }
                });
            }
        }

        public AnonymousClass4() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (bitmap2 == null) {
                synchronized (a.this.n) {
                    a aVar = a.this;
                    aVar.n.put(aVar.q, this);
                }
            } else {
                long j = a.a(a.this) ? a.l : 0L;
                Integer numA = sg.bigo.ads.common.w.b.a(bitmap2);
                if (numA != null) {
                    a.this.q.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.a.4.1
                        final /* synthetic */ Integer a;
                        final /* synthetic */ long b;

                        /* renamed from: sg.bigo.ads.ad.interstitial.d.a$4$1$1 */
                        public class C07751 extends b.a {
                            public C07751() {
                            }

                            @Override // sg.bigo.ads.common.w.b.a
                            public final long a() {
                                return j;
                            }
                        }

                        public AnonymousClass1(Integer numA2, long j2) {
                            num = numA2;
                            j = j2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            a aVar2 = a.this;
                            sg.bigo.ads.common.w.b.a(aVar2.q, aVar2.o.a(num.intValue()), new b.a() { // from class: sg.bigo.ads.ad.interstitial.d.a.4.1.1
                                public C07751() {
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
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.a$5 */
    public class AnonymousClass5 implements ValueCallback<Bitmap> {

        /* renamed from: sg.bigo.ads.ad.interstitial.d.a$5$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap a;
            final /* synthetic */ long b;
            final /* synthetic */ Integer c;

            /* renamed from: sg.bigo.ads.ad.interstitial.d.a$5$1$1 */
            public class C07761 implements ValueCallback<Integer> {
                final /* synthetic */ BitmapDrawable a;

                public C07761(BitmapDrawable bitmapDrawable) {
                    bitmapDrawable = bitmapDrawable;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Integer num) {
                    Integer num2 = num;
                    if (num2 != null) {
                        bitmapDrawable.setAlpha(num2.intValue());
                    }
                }
            }

            /* renamed from: sg.bigo.ads.ad.interstitial.d.a$5$1$2 */
            public class AnonymousClass2 implements ValueCallback<Void> {
                public AnonymousClass2() {
                }

                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(Void r1) {
                }
            }

            public AnonymousClass1(Bitmap bitmap, long j, Integer num) {
                bitmap = bitmap;
                j = j;
                num = num;
            }

            @Override // java.lang.Runnable
            public final void run() {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(a.this.q.getResources(), bitmap);
                bitmapDrawable.setAlpha(0);
                sg.bigo.ads.ad.interstitial.multi_img.a.a(a.this.q, "adview_background_main_tag", bitmapDrawable);
                sg.bigo.ads.ad.interstitial.c.a(0, a.m, j, new ValueCallback<Integer>() { // from class: sg.bigo.ads.ad.interstitial.d.a.5.1.1
                    final /* synthetic */ BitmapDrawable a;

                    public C07761(BitmapDrawable bitmapDrawable2) {
                        bitmapDrawable = bitmapDrawable2;
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Integer num) {
                        Integer num2 = num;
                        if (num2 != null) {
                            bitmapDrawable.setAlpha(num2.intValue());
                        }
                    }
                }, new ValueCallback<Void>() { // from class: sg.bigo.ads.ad.interstitial.d.a.5.1.2
                    public AnonymousClass2() {
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* bridge */ /* synthetic */ void onReceiveValue(Void r1) {
                    }
                });
                Integer num = num;
                if (num != null) {
                    a.this.o.a(num.intValue());
                }
            }
        }

        public AnonymousClass5() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (bitmap2 == null) {
                synchronized (a.this.n) {
                    a aVar = a.this;
                    aVar.n.put(aVar.q, this);
                }
            } else {
                long j = a.a(a.this) ? a.l : 0L;
                Bitmap bitmapB = sg.bigo.ads.common.utils.d.b(a.this.q.getContext(), bitmap2);
                a.this.q.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.a.5.1
                    final /* synthetic */ Bitmap a;
                    final /* synthetic */ long b;
                    final /* synthetic */ Integer c;

                    /* renamed from: sg.bigo.ads.ad.interstitial.d.a$5$1$1 */
                    public class C07761 implements ValueCallback<Integer> {
                        final /* synthetic */ BitmapDrawable a;

                        public C07761(BitmapDrawable bitmapDrawable2) {
                            bitmapDrawable = bitmapDrawable2;
                        }

                        @Override // android.webkit.ValueCallback
                        public final /* synthetic */ void onReceiveValue(Integer num) {
                            Integer num2 = num;
                            if (num2 != null) {
                                bitmapDrawable.setAlpha(num2.intValue());
                            }
                        }
                    }

                    /* renamed from: sg.bigo.ads.ad.interstitial.d.a$5$1$2 */
                    public class AnonymousClass2 implements ValueCallback<Void> {
                        public AnonymousClass2() {
                        }

                        @Override // android.webkit.ValueCallback
                        public final /* bridge */ /* synthetic */ void onReceiveValue(Void r1) {
                        }
                    }

                    public AnonymousClass1(Bitmap bitmapB2, long j2, Integer num) {
                        bitmap = bitmapB2;
                        j = j2;
                        num = num;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(a.this.q.getResources(), bitmap);
                        bitmapDrawable2.setAlpha(0);
                        sg.bigo.ads.ad.interstitial.multi_img.a.a(a.this.q, "adview_background_main_tag", bitmapDrawable2);
                        sg.bigo.ads.ad.interstitial.c.a(0, a.m, j, new ValueCallback<Integer>() { // from class: sg.bigo.ads.ad.interstitial.d.a.5.1.1
                            final /* synthetic */ BitmapDrawable a;

                            public C07761(BitmapDrawable bitmapDrawable22) {
                                bitmapDrawable = bitmapDrawable22;
                            }

                            @Override // android.webkit.ValueCallback
                            public final /* synthetic */ void onReceiveValue(Integer num) {
                                Integer num2 = num;
                                if (num2 != null) {
                                    bitmapDrawable.setAlpha(num2.intValue());
                                }
                            }
                        }, new ValueCallback<Void>() { // from class: sg.bigo.ads.ad.interstitial.d.a.5.1.2
                            public AnonymousClass2() {
                            }

                            @Override // android.webkit.ValueCallback
                            public final /* bridge */ /* synthetic */ void onReceiveValue(Void r1) {
                            }
                        });
                        Integer num = num;
                        if (num != null) {
                            a.this.o.a(num.intValue());
                        }
                    }
                });
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.a$6 */
    public class AnonymousClass6 implements ValueCallback<Bitmap> {
        final /* synthetic */ TextView a;
        final /* synthetic */ b.a b;

        /* renamed from: sg.bigo.ads.ad.interstitial.d.a$6$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ int a;

            public AnonymousClass1(int i) {
                i = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                sg.bigo.ads.ad.interstitial.d.a(textView, i, aVar);
            }
        }

        public AnonymousClass6(TextView textView, b.a aVar) {
            textView = textView;
            aVar = aVar;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                textView.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.a.6.1
                    final /* synthetic */ int a;

                    public AnonymousClass1(int i) {
                        i = i;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        sg.bigo.ads.ad.interstitial.d.a(textView, i, aVar);
                    }
                });
            } else {
                synchronized (a.this.n) {
                    a.this.n.put(textView, this);
                }
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.a$a */
    public static class C0777a {
        public final int a;
        public final boolean b;

        private C0777a(int i, boolean z) {
            this.a = i;
            this.b = z;
        }

        public /* synthetic */ C0777a(int i, boolean z, byte b) {
            this(i, z);
        }
    }

    public a(@NonNull sg.bigo.ads.ad.b.c cVar) {
        super(cVar);
        this.n = new WeakHashMap<>();
        this.x = new ValueCallback<Double>() { // from class: sg.bigo.ads.ad.interstitial.d.a.1
            public AnonymousClass1() {
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Double d) {
                Double d2 = d;
                if (d2 != null) {
                    a.this.a(d2.doubleValue());
                }
            }
        };
        this.y = 0L;
        this.o = new sg.bigo.ads.ad.interstitial.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int a(sg.bigo.ads.ad.interstitial.u uVar, @Nullable sg.bigo.ads.api.a.m mVar) {
        return uVar instanceof sg.bigo.ads.ad.interstitial.f.c ? ((sg.bigo.ads.ad.interstitial.f.c) uVar).H() : a(mVar, "video_play_page.webview_layout");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int b(sg.bigo.ads.ad.interstitial.u uVar, @Nullable sg.bigo.ads.api.a.m mVar) {
        return uVar instanceof sg.bigo.ads.ad.interstitial.f.c ? ((sg.bigo.ads.ad.interstitial.f.c) uVar).I() : b(mVar, "video_play_page.webview_force_time");
    }

    public abstract void a(double d);

    @Override // sg.bigo.ads.ad.interstitial.u
    @NonNull
    public final sg.bigo.ads.ad.interstitial.d e() {
        return this.o;
    }

    @Override // sg.bigo.ads.ad.interstitial.u
    public void f() {
        super.f();
        this.w = true;
    }

    public final Context j() {
        ViewGroup viewGroup = this.q;
        return viewGroup != null ? viewGroup.getContext() : ((sg.bigo.ads.ad.interstitial.u) this).c.b.e;
    }

    @Nullable
    public abstract ViewGroup k();

    @Nullable
    public abstract MediaView l();

    @Nullable
    public abstract Button m();

    public boolean n() {
        return false;
    }

    public void o() {
        int iX = x();
        if (iX == 2) {
            a(ViewCompat.MEASURED_STATE_MASK);
            return;
        }
        if (iX == 3) {
            a(ViewCompat.MEASURED_STATE_MASK);
            r();
        } else if (iX != 4) {
            a(-1);
        } else {
            a(ViewCompat.MEASURED_STATE_MASK);
            s();
        }
    }

    @CallSuper
    public void p() {
        if (this.n.isEmpty()) {
            return;
        }
        a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.a.3
            public AnonymousClass3() {
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                Bitmap bitmap2 = bitmap;
                if (bitmap2 != null) {
                    synchronized (a.this.n) {
                        try {
                            Iterator<ValueCallback<Bitmap>> it = a.this.n.values().iterator();
                            while (it.hasNext()) {
                                it.next().onReceiveValue(bitmap2);
                            }
                            a.this.n.clear();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        });
    }

    public void q() {
        String strI = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) this).c.f()).i();
        TextView textView = (TextView) this.q.findViewById(R.id.inter_advertiser);
        TextView textView2 = (TextView) this.q.findViewById(R.id.inter_ad_label);
        if (textView != null) {
            if (TextUtils.isEmpty(strI)) {
                textView.setVisibility(8);
                return;
            }
            textView.setText(strI);
            textView.setPadding(sg.bigo.ads.common.utils.e.a(this.q.getContext(), 4), sg.bigo.ads.common.utils.e.a(textView.getContext(), 1), sg.bigo.ads.common.utils.e.a(textView.getContext(), 4), sg.bigo.ads.common.utils.e.a(textView.getContext(), 1));
            textView2.setText(R.string.bigo_ad_tag);
        }
    }

    public void r() {
        Integer numA = sg.bigo.ads.ad.interstitial.s.a((NativeAd) ((sg.bigo.ads.ad.interstitial.u) this).c);
        if (numA != null) {
            a(numA.intValue());
        } else {
            a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.a.4

                /* renamed from: sg.bigo.ads.ad.interstitial.d.a$4$1 */
                public class AnonymousClass1 implements Runnable {
                    final /* synthetic */ Integer a;
                    final /* synthetic */ long b;

                    /* renamed from: sg.bigo.ads.ad.interstitial.d.a$4$1$1 */
                    public class C07751 extends b.a {
                        public C07751() {
                        }

                        @Override // sg.bigo.ads.common.w.b.a
                        public final long a() {
                            return j;
                        }
                    }

                    public AnonymousClass1(Integer numA2, long j2) {
                        num = numA2;
                        j = j2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        a aVar2 = a.this;
                        sg.bigo.ads.common.w.b.a(aVar2.q, aVar2.o.a(num.intValue()), new b.a() { // from class: sg.bigo.ads.ad.interstitial.d.a.4.1.1
                            public C07751() {
                            }

                            @Override // sg.bigo.ads.common.w.b.a
                            public final long a() {
                                return j;
                            }
                        });
                    }
                }

                public AnonymousClass4() {
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 == null) {
                        synchronized (a.this.n) {
                            a aVar = a.this;
                            aVar.n.put(aVar.q, this);
                        }
                    } else {
                        long j2 = a.a(a.this) ? a.l : 0L;
                        Integer numA2 = sg.bigo.ads.common.w.b.a(bitmap2);
                        if (numA2 != null) {
                            a.this.q.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.a.4.1
                                final /* synthetic */ Integer a;
                                final /* synthetic */ long b;

                                /* renamed from: sg.bigo.ads.ad.interstitial.d.a$4$1$1 */
                                public class C07751 extends b.a {
                                    public C07751() {
                                    }

                                    @Override // sg.bigo.ads.common.w.b.a
                                    public final long a() {
                                        return j;
                                    }
                                }

                                public AnonymousClass1(Integer numA22, long j22) {
                                    num = numA22;
                                    j = j22;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    a aVar2 = a.this;
                                    sg.bigo.ads.common.w.b.a(aVar2.q, aVar2.o.a(num.intValue()), new b.a() { // from class: sg.bigo.ads.ad.interstitial.d.a.4.1.1
                                        public C07751() {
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
            });
        }
    }

    @RequiresApi(api = 17)
    public void s() {
        a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.a.5

            /* renamed from: sg.bigo.ads.ad.interstitial.d.a$5$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ Bitmap a;
                final /* synthetic */ long b;
                final /* synthetic */ Integer c;

                /* renamed from: sg.bigo.ads.ad.interstitial.d.a$5$1$1 */
                public class C07761 implements ValueCallback<Integer> {
                    final /* synthetic */ BitmapDrawable a;

                    public C07761(BitmapDrawable bitmapDrawable22) {
                        bitmapDrawable = bitmapDrawable22;
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Integer num) {
                        Integer num2 = num;
                        if (num2 != null) {
                            bitmapDrawable.setAlpha(num2.intValue());
                        }
                    }
                }

                /* renamed from: sg.bigo.ads.ad.interstitial.d.a$5$1$2 */
                public class AnonymousClass2 implements ValueCallback<Void> {
                    public AnonymousClass2() {
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* bridge */ /* synthetic */ void onReceiveValue(Void r1) {
                    }
                }

                public AnonymousClass1(Bitmap bitmapB2, long j2, Integer num) {
                    bitmap = bitmapB2;
                    j = j2;
                    num = num;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    BitmapDrawable bitmapDrawable22 = new BitmapDrawable(a.this.q.getResources(), bitmap);
                    bitmapDrawable22.setAlpha(0);
                    sg.bigo.ads.ad.interstitial.multi_img.a.a(a.this.q, "adview_background_main_tag", bitmapDrawable22);
                    sg.bigo.ads.ad.interstitial.c.a(0, a.m, j, new ValueCallback<Integer>() { // from class: sg.bigo.ads.ad.interstitial.d.a.5.1.1
                        final /* synthetic */ BitmapDrawable a;

                        public C07761(BitmapDrawable bitmapDrawable222) {
                            bitmapDrawable = bitmapDrawable222;
                        }

                        @Override // android.webkit.ValueCallback
                        public final /* synthetic */ void onReceiveValue(Integer num) {
                            Integer num2 = num;
                            if (num2 != null) {
                                bitmapDrawable.setAlpha(num2.intValue());
                            }
                        }
                    }, new ValueCallback<Void>() { // from class: sg.bigo.ads.ad.interstitial.d.a.5.1.2
                        public AnonymousClass2() {
                        }

                        @Override // android.webkit.ValueCallback
                        public final /* bridge */ /* synthetic */ void onReceiveValue(Void r1) {
                        }
                    });
                    Integer num = num;
                    if (num != null) {
                        a.this.o.a(num.intValue());
                    }
                }
            }

            public AnonymousClass5() {
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                Bitmap bitmap2 = bitmap;
                if (bitmap2 == null) {
                    synchronized (a.this.n) {
                        a aVar = a.this;
                        aVar.n.put(aVar.q, this);
                    }
                } else {
                    long j2 = a.a(a.this) ? a.l : 0L;
                    Bitmap bitmapB2 = sg.bigo.ads.common.utils.d.b(a.this.q.getContext(), bitmap2);
                    a.this.q.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.a.5.1
                        final /* synthetic */ Bitmap a;
                        final /* synthetic */ long b;
                        final /* synthetic */ Integer c;

                        /* renamed from: sg.bigo.ads.ad.interstitial.d.a$5$1$1 */
                        public class C07761 implements ValueCallback<Integer> {
                            final /* synthetic */ BitmapDrawable a;

                            public C07761(BitmapDrawable bitmapDrawable222) {
                                bitmapDrawable = bitmapDrawable222;
                            }

                            @Override // android.webkit.ValueCallback
                            public final /* synthetic */ void onReceiveValue(Integer num) {
                                Integer num2 = num;
                                if (num2 != null) {
                                    bitmapDrawable.setAlpha(num2.intValue());
                                }
                            }
                        }

                        /* renamed from: sg.bigo.ads.ad.interstitial.d.a$5$1$2 */
                        public class AnonymousClass2 implements ValueCallback<Void> {
                            public AnonymousClass2() {
                            }

                            @Override // android.webkit.ValueCallback
                            public final /* bridge */ /* synthetic */ void onReceiveValue(Void r1) {
                            }
                        }

                        public AnonymousClass1(Bitmap bitmapB22, long j22, Integer num) {
                            bitmap = bitmapB22;
                            j = j22;
                            num = num;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            BitmapDrawable bitmapDrawable222 = new BitmapDrawable(a.this.q.getResources(), bitmap);
                            bitmapDrawable222.setAlpha(0);
                            sg.bigo.ads.ad.interstitial.multi_img.a.a(a.this.q, "adview_background_main_tag", bitmapDrawable222);
                            sg.bigo.ads.ad.interstitial.c.a(0, a.m, j, new ValueCallback<Integer>() { // from class: sg.bigo.ads.ad.interstitial.d.a.5.1.1
                                final /* synthetic */ BitmapDrawable a;

                                public C07761(BitmapDrawable bitmapDrawable2222) {
                                    bitmapDrawable = bitmapDrawable2222;
                                }

                                @Override // android.webkit.ValueCallback
                                public final /* synthetic */ void onReceiveValue(Integer num) {
                                    Integer num2 = num;
                                    if (num2 != null) {
                                        bitmapDrawable.setAlpha(num2.intValue());
                                    }
                                }
                            }, new ValueCallback<Void>() { // from class: sg.bigo.ads.ad.interstitial.d.a.5.1.2
                                public AnonymousClass2() {
                                }

                                @Override // android.webkit.ValueCallback
                                public final /* bridge */ /* synthetic */ void onReceiveValue(Void r1) {
                                }
                            });
                            Integer num = num;
                            if (num != null) {
                                a.this.o.a(num.intValue());
                            }
                        }
                    });
                }
            }
        });
    }

    @CallSuper
    public void t() {
    }

    @NonNull
    public final C0777a u() {
        sg.bigo.ads.api.a.m mVar = this.t;
        if (mVar == null) {
            return new C0777a(-16736769, false, (byte) 0);
        }
        boolean[] zArr = new boolean[1];
        return new C0777a(sg.bigo.ads.ad.interstitial.s.a(((sg.bigo.ads.ad.interstitial.u) this).c, mVar.a("video_play_page.cta_color"), zArr), true ^ zArr[0], (byte) 0);
    }

    public final boolean v() {
        sg.bigo.ads.api.a.m mVar = this.t;
        if (mVar != null) {
            return mVar.c("video_play_page.is_cta_show_animation");
        }
        return false;
    }

    public final int w() {
        sg.bigo.ads.api.a.m mVar = this.t;
        return sg.bigo.ads.ad.interstitial.multi_img.e.a(mVar != null ? mVar.a("video_play_page.mediaview_colour") : 3);
    }

    public int x() {
        sg.bigo.ads.api.a.m mVar = this.t;
        return sg.bigo.ads.ad.interstitial.multi_img.e.a(mVar != null ? mVar.a("video_play_page.background_colour") : 1);
    }

    public int y() {
        sg.bigo.ads.api.a.m mVar = this.t;
        if (mVar != null) {
            return mVar.a("video_play_page.ad_component_show_time");
        }
        return -1;
    }

    public static int a(@Nullable sg.bigo.ads.api.a.m mVar, @Nullable String str) {
        int iA = (mVar == null || sg.bigo.ads.common.utils.q.a((CharSequence) str)) ? 0 : mVar.a(str);
        if (iA == 1 || iA == 2 || iA == 3 || iA == 4 || iA == 7 || iA == 8) {
            return iA;
        }
        return 0;
    }

    @IntRange(from = -1, to = 8)
    public static int b(@Nullable sg.bigo.ads.api.a.m mVar, @Nullable String str) {
        int iA = (mVar == null || sg.bigo.ads.common.utils.q.a((CharSequence) str)) ? 0 : mVar.a(str, -1);
        switch (iA) {
            case -1:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return iA;
            case 0:
            default:
                return 0;
        }
    }

    public static sg.bigo.ads.ad.interstitial.c.w b(@NonNull sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.api.a.m mVar, int i) {
        return i != 3 ? i != 5 ? i != 6 ? new sg.bigo.ads.ad.interstitial.c.w(cVar, mVar) : new sg.bigo.ads.ad.interstitial.c.z(cVar, mVar) : new sg.bigo.ads.ad.interstitial.c.y(cVar, mVar) : new sg.bigo.ads.ad.interstitial.c.x(cVar, mVar);
    }

    public static w a(@NonNull sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.api.a.m mVar, int i) {
        return i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? new x(cVar, mVar) : new ac(cVar, mVar) : new ab(cVar, mVar) : new aa(cVar, mVar) : new z(cVar, mVar) : new y(cVar, mVar);
    }

    @NonNull
    public static sg.bigo.ads.ad.interstitial.u a(@NonNull sg.bigo.ads.ad.b.c cVar) {
        return new sg.bigo.ads.ad.interstitial.u(cVar);
    }

    @NonNull
    public static sg.bigo.ads.ad.interstitial.u a(@NonNull sg.bigo.ads.ad.b.c cVar, int i) {
        switch (i) {
            case 13:
                return new n(cVar);
            case 14:
                return new o(cVar);
            case 15:
                return new p(cVar);
            case 16:
                return new q(cVar);
            case 17:
                return new r(cVar);
            case 18:
                return new s(cVar);
            case 19:
                return new b(cVar);
            case 20:
                return new c(cVar);
            case 21:
                return new d(cVar);
            case 22:
                return new e(cVar);
            case 23:
                return new f(cVar);
            case 24:
                return new g(cVar);
            case 25:
                return new h(cVar);
            case 26:
                return new i(cVar);
            case 27:
                return new j(cVar);
            case 28:
                return new k(cVar);
            case 29:
                return new l(cVar);
            case 30:
            default:
                return new sg.bigo.ads.ad.interstitial.u(cVar);
            case 31:
            case 32:
                sg.bigo.ads.common.p pVarA = sg.bigo.ads.ad.interstitial.s.a(cVar);
                return ((31 == i || 32 == i) && pVarA.a()) ? pVarA.getWidth() / pVarA.getHeight() > 0 ? new u(cVar) : 31 == i ? new t(cVar) : new v(cVar) : new sg.bigo.ads.ad.interstitial.u(cVar);
        }
    }

    public void a(int i) {
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(this.o.a(i));
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.u
    public final void a(@NonNull ViewGroup viewGroup) {
    }

    public final void a(TextView textView, b.a aVar) {
        if (textView == null) {
            return;
        }
        Integer numA = sg.bigo.ads.ad.interstitial.s.a((NativeAd) ((sg.bigo.ads.ad.interstitial.u) this).c);
        if (numA == null) {
            a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.a.6
                final /* synthetic */ TextView a;
                final /* synthetic */ b.a b;

                /* renamed from: sg.bigo.ads.ad.interstitial.d.a$6$1 */
                public class AnonymousClass1 implements Runnable {
                    final /* synthetic */ int a;

                    public AnonymousClass1(int i) {
                        i = i;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        sg.bigo.ads.ad.interstitial.d.a(textView, i, aVar);
                    }
                }

                public AnonymousClass6(TextView textView2, b.a aVar2) {
                    textView = textView2;
                    aVar = aVar2;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 != null) {
                        textView.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.a.6.1
                            final /* synthetic */ int a;

                            public AnonymousClass1(int i) {
                                i = i;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                sg.bigo.ads.ad.interstitial.d.a(textView, i, aVar);
                            }
                        });
                    } else {
                        synchronized (a.this.n) {
                            a.this.n.put(textView, this);
                        }
                    }
                }
            });
        } else {
            sg.bigo.ads.ad.interstitial.d.a(textView2, numA.intValue(), aVar2);
        }
    }

    public static /* synthetic */ boolean a(a aVar) {
        return (aVar.y != 0 ? SystemClock.elapsedRealtime() - aVar.y : 0L) > k;
    }

    public final boolean a(sg.bigo.ads.ad.interstitial.r rVar, @NonNull ViewGroup viewGroup, @NonNull sg.bigo.ads.ad.interstitial.x xVar, @NonNull sg.bigo.ads.api.a.m mVar, sg.bigo.ads.ad.interstitial.f fVar) {
        ViewGroup viewGroup2;
        if (rVar == null) {
            return false;
        }
        this.p = rVar;
        this.q = viewGroup;
        if (viewGroup != null) {
            ViewGroup viewGroup3 = (ViewGroup) viewGroup.findViewById(R.id.inter_media_container);
            this.r = viewGroup3;
            viewGroup2 = viewGroup3 == null ? this.q : null;
            this.s = xVar;
            this.t = mVar;
            this.u = fVar;
            this.v = (TextView) this.q.findViewById(R.id.inter_warning);
            sg.bigo.ads.common.utils.u.a(this.q, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: sg.bigo.ads.ad.interstitial.d.a.2
                public AnonymousClass2() {
                }

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    a.this.y = SystemClock.elapsedRealtime();
                }
            });
            o();
            t();
            q();
            this.o.a(this.x);
            return true;
        }
        this.r = viewGroup2;
        this.s = xVar;
        this.t = mVar;
        this.u = fVar;
        this.v = (TextView) this.q.findViewById(R.id.inter_warning);
        sg.bigo.ads.common.utils.u.a(this.q, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: sg.bigo.ads.ad.interstitial.d.a.2
            public AnonymousClass2() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                a.this.y = SystemClock.elapsedRealtime();
            }
        });
        o();
        t();
        q();
        this.o.a(this.x);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(sg.bigo.ads.ad.interstitial.u uVar) {
        if (uVar instanceof sg.bigo.ads.ad.interstitial.f.c) {
            return ((sg.bigo.ads.ad.interstitial.f.c) uVar).J();
        }
        return false;
    }
}
