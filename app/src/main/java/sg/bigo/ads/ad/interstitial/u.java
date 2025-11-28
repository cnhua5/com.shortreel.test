package sg.bigo.ads.ad.interstitial;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.R;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.core.c;

/* loaded from: classes8.dex */
public class u extends e {

    @NonNull
    public final sg.bigo.ads.ad.b.c c;
    ImageView e;
    ImageView f;
    public Bitmap g;
    protected Bitmap h;
    private int k = 0;
    private final List<w> l = new ArrayList();
    private boolean m = false;
    private boolean n = false;
    public int i = 0;
    final AtomicBoolean j = new AtomicBoolean(false);
    final d d = new d();

    /* renamed from: sg.bigo.ads.ad.interstitial.u$1 */
    public class AnonymousClass1 implements ValueCallback<Bitmap> {
        final /* synthetic */ ImageView a;

        /* renamed from: sg.bigo.ads.ad.interstitial.u$1$1 */
        public class RunnableC07871 implements Runnable {
            final /* synthetic */ Bitmap a;

            public RunnableC07871(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                imageView.setImageBitmap(bitmap);
            }
        }

        public AnonymousClass1(ImageView imageView) {
            imageView = imageView;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            imageView.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.u.1.1
                final /* synthetic */ Bitmap a;

                public RunnableC07871(Bitmap bitmap2) {
                    bitmap = bitmap2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.setImageBitmap(bitmap);
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$10 */
    public class AnonymousClass10 implements sg.bigo.ads.common.p.g {
        final /* synthetic */ ImageView a;

        public AnonymousClass10(ImageView imageView) {
            imageView = imageView;
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(int i, @NonNull String str, String str2) {
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
            imageView.setImageBitmap(bitmap);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$11 */
    public class AnonymousClass11 implements ValueCallback<Bitmap> {
        public AnonymousClass11() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            u.this.a(bitmap);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$12 */
    public class AnonymousClass12 implements w {
        final /* synthetic */ ValueCallback a;

        public AnonymousClass12(ValueCallback valueCallback) {
            valueCallback = valueCallback;
        }

        @Override // sg.bigo.ads.ad.interstitial.w
        public final void a() {
            valueCallback.onReceiveValue(u.this.g);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$13 */
    public class AnonymousClass13 implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ ValueCallback b;

        public AnonymousClass13(String str, ValueCallback valueCallback) {
            str = str;
            valueCallback = valueCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            valueCallback.onReceiveValue(sg.bigo.ads.common.utils.d.a(Uri.parse(str).getPath(), u.this.c.b.e));
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$14 */
    public class AnonymousClass14 implements sg.bigo.ads.common.p.g {
        final /* synthetic */ ValueCallback a;

        public AnonymousClass14(ValueCallback valueCallback) {
            valueCallback = valueCallback;
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(int i, @NonNull String str, String str2) {
            valueCallback.onReceiveValue(null);
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
            valueCallback.onReceiveValue(bitmap);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$2 */
    public class AnonymousClass2 implements w {
        final /* synthetic */ ImageView a;

        /* renamed from: sg.bigo.ads.ad.interstitial.u$2$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            @RequiresApi(api = 17)
            public final void run() {
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                imageView.setImageBitmap(u.this.g);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }

        public AnonymousClass2(ImageView imageView) {
            imageView = imageView;
        }

        @Override // sg.bigo.ads.ad.interstitial.w
        public final void a() {
            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.u.2.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 17)
                public final void run() {
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    imageView.setImageBitmap(u.this.g);
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$3 */
    public class AnonymousClass3 implements w {
        final /* synthetic */ ViewGroup a;

        public AnonymousClass3(ViewGroup viewGroup) {
            viewGroup = viewGroup;
        }

        @Override // sg.bigo.ads.ad.interstitial.w
        public final void a() {
            Integer numA = sg.bigo.ads.common.w.b.a(u.this.g);
            if (numA != null) {
                u.this.d.a(numA.intValue());
            }
            u.this.b(viewGroup);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$4 */
    public class AnonymousClass4 implements ValueCallback<Bitmap> {
        final /* synthetic */ ViewGroup a;

        public AnonymousClass4(ViewGroup viewGroup) {
            viewGroup = viewGroup;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            View viewFindViewWithTag = viewGroup.findViewWithTag("adview_background_main_tag");
            if (viewFindViewWithTag instanceof ImageView) {
                u.this.f = (ImageView) viewFindViewWithTag;
            } else {
                Context context = viewGroup.getContext();
                if (context != null) {
                    u.this.f = new ImageView(context);
                    u.this.f.setTag("adview_background_main_tag");
                    u.this.f.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    sg.bigo.ads.common.utils.u.a(u.this.f, viewGroup, null, 0);
                }
            }
            ImageView imageView = u.this.f;
            if (imageView == null || bitmap2 == null) {
                return;
            }
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            u.this.f.setImageBitmap(bitmap2);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ int b;

        public AnonymousClass5(ViewGroup viewGroup, int i) {
            viewGroup = viewGroup;
            i = i;
        }

        @Override // java.lang.Runnable
        @RequiresApi(api = 17)
        public final void run() {
            View viewFindViewWithTag = viewGroup.findViewWithTag("adview_background_main_tag");
            if (viewFindViewWithTag instanceof ImageView) {
                u.this.f = (ImageView) viewFindViewWithTag;
            } else {
                Context context = viewGroup.getContext();
                if (context != null) {
                    u.this.f = new ImageView(context);
                    u.this.f.setTag("adview_background_main_tag");
                    u.this.f.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    sg.bigo.ads.common.utils.u.a(u.this.f, viewGroup, null, 0);
                }
            }
            ImageView imageView = u.this.f;
            if (imageView != null) {
                imageView.setBackgroundColor(i);
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$6 */
    public class AnonymousClass6 implements sg.bigo.ads.common.p.g {
        public AnonymousClass6() {
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(int i, @NonNull String str, String str2) {
            u.this.j.set(false);
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
            u uVar = u.this;
            uVar.h = bitmap;
            uVar.i = sg.bigo.ads.common.w.b.a(bitmap, 0);
            u.this.j.set(false);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$7 */
    public class AnonymousClass7 implements w {
        final /* synthetic */ ValueCallback a;

        public AnonymousClass7(ValueCallback valueCallback) {
            valueCallback = valueCallback;
        }

        @Override // sg.bigo.ads.ad.interstitial.w
        public final void a() {
            valueCallback.onReceiveValue(u.this.g);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$8 */
    public class AnonymousClass8 implements sg.bigo.ads.common.p.g {
        public AnonymousClass8() {
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(int i, @NonNull String str, String str2) {
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
            ImageView imageView = u.this.e;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.u$9 */
    public class AnonymousClass9 implements w {

        /* renamed from: sg.bigo.ads.ad.interstitial.u$9$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap a;

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                u.this.f.setScaleType(ImageView.ScaleType.CENTER_CROP);
                sg.bigo.ads.common.utils.d.a(u.this.f, bitmap);
            }
        }

        public AnonymousClass9() {
        }

        @Override // sg.bigo.ads.ad.interstitial.w
        public final void a() {
            u.this.f.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.u.9.1
                final /* synthetic */ Bitmap a;

                public AnonymousClass1(Bitmap bitmap) {
                    bitmap = bitmap;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    u.this.f.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    sg.bigo.ads.common.utils.d.a(u.this.f, bitmap);
                }
            });
        }
    }

    public interface a {
        Pair<String, String> a(@NonNull TextView textView, @Nullable String str, @Nullable String str2);
    }

    public u(@NonNull sg.bigo.ads.ad.b.c cVar) {
        this.c = cVar;
    }

    public final synchronized void a(@Nullable Bitmap bitmap) {
        try {
            this.g = bitmap;
            Iterator<w> it = this.l.iterator();
            while (it.hasNext()) {
                it.next().a();
                it.remove();
            }
            this.k = 2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void b(@NonNull ViewGroup viewGroup) {
        sg.bigo.ads.common.utils.d.a(viewGroup.getContext(), this.g, new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.u.4
            final /* synthetic */ ViewGroup a;

            public AnonymousClass4(ViewGroup viewGroup2) {
                viewGroup = viewGroup2;
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                Bitmap bitmap2 = bitmap;
                View viewFindViewWithTag = viewGroup.findViewWithTag("adview_background_main_tag");
                if (viewFindViewWithTag instanceof ImageView) {
                    u.this.f = (ImageView) viewFindViewWithTag;
                } else {
                    Context context = viewGroup.getContext();
                    if (context != null) {
                        u.this.f = new ImageView(context);
                        u.this.f.setTag("adview_background_main_tag");
                        u.this.f.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        sg.bigo.ads.common.utils.u.a(u.this.f, viewGroup, null, 0);
                    }
                }
                ImageView imageView = u.this.f;
                if (imageView == null || bitmap2 == null) {
                    return;
                }
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                u.this.f.setImageBitmap(bitmap2);
            }
        });
    }

    public final void d() {
        if (this.g == null) {
            ImageView imageView = this.e;
            if (imageView != null && this.m) {
                a(imageView);
            }
            if (this.f == null || !this.n) {
                return;
            }
            a(new w() { // from class: sg.bigo.ads.ad.interstitial.u.9

                /* renamed from: sg.bigo.ads.ad.interstitial.u$9$1 */
                public class AnonymousClass1 implements Runnable {
                    final /* synthetic */ Bitmap a;

                    public AnonymousClass1(Bitmap bitmap) {
                        bitmap = bitmap;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        u.this.f.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        sg.bigo.ads.common.utils.d.a(u.this.f, bitmap);
                    }
                }

                public AnonymousClass9() {
                }

                @Override // sg.bigo.ads.ad.interstitial.w
                public final void a() {
                    u.this.f.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.u.9.1
                        final /* synthetic */ Bitmap a;

                        public AnonymousClass1(Bitmap bitmap) {
                            bitmap = bitmap;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            u.this.f.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            sg.bigo.ads.common.utils.d.a(u.this.f, bitmap);
                        }
                    });
                }
            });
        }
    }

    @NonNull
    public d e() {
        return this.d;
    }

    public void f() {
    }

    @Nullable
    public final synchronized Bitmap g() {
        Bitmap bitmap = this.h;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        return this.h;
    }

    @NonNull
    public final synchronized sg.bigo.ads.common.p h() {
        Bitmap bitmap = this.h;
        if (bitmap != null) {
            return new sg.bigo.ads.common.p(bitmap.getWidth(), this.h.getHeight());
        }
        return new sg.bigo.ads.common.p(-1, -1);
    }

    public final synchronized void i() {
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) this.c.f();
        if (aVar.aR()) {
            Bitmap bitmap = this.h;
            if (bitmap == null || bitmap.isRecycled()) {
                if (this.j.compareAndSet(false, true)) {
                    String strAT = aVar.aT();
                    if (sg.bigo.ads.common.utils.q.a((CharSequence) strAT)) {
                        return;
                    }
                    sg.bigo.ads.common.p.e.a(this.c.b.e, strAT, aVar.al(), new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.interstitial.u.6
                        public AnonymousClass6() {
                        }

                        @Override // sg.bigo.ads.common.p.g
                        public final void a(int i, @NonNull String str, String str2) {
                            u.this.j.set(false);
                        }

                        @Override // sg.bigo.ads.common.p.g
                        public final void a(@NonNull Bitmap bitmap2, @NonNull sg.bigo.ads.common.p.f fVar) {
                            u uVar = u.this;
                            uVar.h = bitmap2;
                            uVar.i = sg.bigo.ads.common.w.b.a(bitmap2, 0);
                            u.this.j.set(false);
                        }
                    });
                }
            }
        }
    }

    public static void a(@Nullable View view) {
        AdOptionsView adOptionsView;
        if (view == null || (adOptionsView = (AdOptionsView) view.findViewById(R.id.inter_options)) == null) {
            return;
        }
        adOptionsView.setVisibility(adOptionsView.findViewWithTag("ad_options_real_view") == null ? 8 : 0);
    }

    private synchronized void b(ValueCallback<Bitmap> valueCallback) {
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) this.c.f();
        if (aVar.aR()) {
            String strB = sg.bigo.ads.common.o.b(this.c.b.e, aVar.aN());
            if (sg.bigo.ads.common.utils.q.a((CharSequence) strB)) {
                valueCallback.onReceiveValue(null);
                return;
            } else {
                sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.u.13
                    final /* synthetic */ String a;
                    final /* synthetic */ ValueCallback b;

                    public AnonymousClass13(String str, ValueCallback valueCallback2) {
                        str = str;
                        valueCallback = valueCallback2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        valueCallback.onReceiveValue(sg.bigo.ads.common.utils.d.a(Uri.parse(str).getPath(), u.this.c.b.e));
                    }
                });
                return;
            }
        }
        String strAT = aVar.aT();
        if (sg.bigo.ads.common.utils.q.a((CharSequence) strAT)) {
            valueCallback2.onReceiveValue(null);
        } else {
            sg.bigo.ads.common.p.e.a(this.c.b.e, strAT, aVar.al(), new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.interstitial.u.14
                final /* synthetic */ ValueCallback a;

                public AnonymousClass14(ValueCallback valueCallback2) {
                    valueCallback = valueCallback2;
                }

                @Override // sg.bigo.ads.common.p.g
                public final void a(int i, @NonNull String str, String str2) {
                    valueCallback.onReceiveValue(null);
                }

                @Override // sg.bigo.ads.common.p.g
                public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
                    valueCallback.onReceiveValue(bitmap);
                }
            });
        }
    }

    public void a(@NonNull ViewGroup viewGroup) {
        this.n = true;
        a(new w() { // from class: sg.bigo.ads.ad.interstitial.u.3
            final /* synthetic */ ViewGroup a;

            public AnonymousClass3(ViewGroup viewGroup2) {
                viewGroup = viewGroup2;
            }

            @Override // sg.bigo.ads.ad.interstitial.w
            public final void a() {
                Integer numA = sg.bigo.ads.common.w.b.a(u.this.g);
                if (numA != null) {
                    u.this.d.a(numA.intValue());
                }
                u.this.b(viewGroup);
            }
        });
    }

    public final void a(@NonNull ViewGroup viewGroup, int i) {
        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.u.5
            final /* synthetic */ ViewGroup a;
            final /* synthetic */ int b;

            public AnonymousClass5(ViewGroup viewGroup2, int i2) {
                viewGroup = viewGroup2;
                i = i2;
            }

            @Override // java.lang.Runnable
            @RequiresApi(api = 17)
            public final void run() {
                View viewFindViewWithTag = viewGroup.findViewWithTag("adview_background_main_tag");
                if (viewFindViewWithTag instanceof ImageView) {
                    u.this.f = (ImageView) viewFindViewWithTag;
                } else {
                    Context context = viewGroup.getContext();
                    if (context != null) {
                        u.this.f = new ImageView(context);
                        u.this.f.setTag("adview_background_main_tag");
                        u.this.f.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        sg.bigo.ads.common.utils.u.a(u.this.f, viewGroup, null, 0);
                    }
                }
                ImageView imageView = u.this.f;
                if (imageView != null) {
                    imageView.setBackgroundColor(i);
                }
            }
        });
    }

    public void a(@NonNull ViewGroup viewGroup, @NonNull View view, int i, int i2, int i3, @Nullable View... viewArr) {
        a(viewGroup, view, null, i, i2, i3, viewArr);
    }

    /* JADX WARN: Type inference failed for: r1v26, types: [sg.bigo.ads.api.core.c] */
    public void a(@NonNull ViewGroup viewGroup, @NonNull View view, a aVar, int i, int i2, int i3, @Nullable View... viewArr) {
        ArrayList arrayList = new ArrayList();
        c.d popPage = this.c.getPopPage();
        TextView textView = (TextView) view.findViewById(R.id.inter_title);
        if (textView != null) {
            textView.setTag(2);
            a(aVar, textView, this.c.getTitle(), popPage == null ? "" : popPage.b());
            arrayList.add(textView);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.inter_description);
        if (textView2 != null) {
            textView2.setTag(6);
            a(aVar, textView2, this.c.getDescription(), popPage == null ? "" : popPage.c());
            arrayList.add(textView2);
        }
        TextView textView3 = (TextView) view.findViewById(R.id.inter_warning);
        if (textView3 != null) {
            textView3.setTag(8);
            String warning = this.c.getWarning();
            if (TextUtils.isEmpty(warning)) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(warning);
            }
            arrayList.add(textView3);
        }
        TextView textView4 = (TextView) view.findViewById(R.id.inter_btn_cta);
        if (textView4 != null) {
            textView4.setTag(7);
            a(aVar, textView4, this.c.getCallToAction(), "");
            arrayList.add(textView4);
        }
        TextView textView5 = (TextView) view.findViewById(R.id.inter_btn_cta_main);
        if (textView5 != null) {
            textView5.setTag(7);
            a(aVar, textView5, sg.bigo.ads.common.utils.a.a(textView5.getContext(), R.string.bigo_ad_cta_default, new Object[0]), "");
            arrayList.add(textView5);
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.inter_end_page_image);
        if (imageView != null) {
            imageView.setTag(5);
            AnonymousClass1 anonymousClass1 = new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.u.1
                final /* synthetic */ ImageView a;

                /* renamed from: sg.bigo.ads.ad.interstitial.u$1$1 */
                public class RunnableC07871 implements Runnable {
                    final /* synthetic */ Bitmap a;

                    public RunnableC07871(Bitmap bitmap2) {
                        bitmap = bitmap2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                }

                public AnonymousClass1(ImageView imageView2) {
                    imageView = imageView2;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap2) {
                    imageView.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.u.1.1
                        final /* synthetic */ Bitmap a;

                        public RunnableC07871(Bitmap bitmap22) {
                            bitmap = bitmap22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            imageView.setImageBitmap(bitmap);
                        }
                    });
                }
            };
            Bitmap bitmap = this.h;
            if (bitmap != null) {
                anonymousClass1.onReceiveValue(bitmap);
            } else {
                a(new w() { // from class: sg.bigo.ads.ad.interstitial.u.7
                    final /* synthetic */ ValueCallback a;

                    public AnonymousClass7(ValueCallback anonymousClass12) {
                        valueCallback = anonymousClass12;
                    }

                    @Override // sg.bigo.ads.ad.interstitial.w
                    public final void a() {
                        valueCallback.onReceiveValue(u.this.g);
                    }
                });
            }
        }
        TextView textView6 = (TextView) view.findViewById(R.id.inter_company);
        if (textView6 != null) {
            textView6.setTag(26);
            if (popPage == null || sg.bigo.ads.common.utils.q.a((CharSequence) popPage.f())) {
                textView6.setVisibility(8);
            } else {
                a(aVar, textView6, popPage.f(), "");
            }
            arrayList.add(textView6);
        }
        TextView textView7 = (TextView) view.findViewById(R.id.inter_star_num);
        View viewFindViewById = view.findViewById(R.id.inter_star_layout);
        if (textView7 != null && viewFindViewById != null) {
            viewFindViewById.setTag(26);
            textView7.setText(sg.bigo.ads.ad.b.f.c(((sg.bigo.ads.core.a.a) this.c.f()).n()));
            arrayList.add(viewFindViewById);
        }
        TextView textView8 = (TextView) view.findViewById(R.id.inter_commit_num);
        if (textView8 != null) {
            textView8.setTag(26);
            textView8.setText(sg.bigo.ads.ad.b.f.b(((sg.bigo.ads.core.a.a) this.c.f()).n()) + " " + sg.bigo.ads.common.utils.a.a(viewGroup.getContext(), R.string.bigo_ad_comment_num_text, new Object[0]));
            arrayList.add(textView8);
        }
        TextView textView9 = (TextView) view.findViewById(R.id.inter_download_num);
        View viewFindViewById2 = view.findViewById(R.id.inter_download_num_layout);
        if (textView9 != null && viewFindViewById2 != null) {
            viewFindViewById2.setTag(26);
            textView9.setText(sg.bigo.ads.ad.b.f.a(((sg.bigo.ads.core.a.a) this.c.f()).n()));
            arrayList.add(viewFindViewById2);
        }
        View viewFindViewById3 = view.findViewById(R.id.inter_everyone_layout);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setTag(26);
            arrayList.add(viewFindViewById3);
        }
        this.e = (ImageView) view.findViewById(R.id.inter_icon);
        AdOptionsView adOptionsView = (AdOptionsView) view.findViewById(R.id.inter_options);
        MediaView mediaView = (MediaView) view.findViewById(R.id.inter_media);
        sg.bigo.ads.ad.b.c cVar = this.c;
        cVar.I = i3;
        cVar.a(viewGroup, mediaView, this.e, adOptionsView, (List<View>) arrayList, i2, viewArr);
        if (this.e == null || this.c.hasIcon()) {
            return;
        }
        String strA = popPage == null ? "" : popPage.a();
        if (sg.bigo.ads.common.utils.q.a((CharSequence) strA) || !URLUtil.isNetworkUrl(strA)) {
            if (i == 2) {
                this.e.setImageDrawable(sg.bigo.ads.common.utils.a.a(this.e.getContext(), R.drawable.bigo_ad_icon_default));
                return;
            } else if (i == 1) {
                a(this.e);
                return;
            } else {
                if (i == 3) {
                    this.e.setImageDrawable(sg.bigo.ads.common.utils.a.a(this.e.getContext(), R.drawable.bigo_ad_icon_novideo_default));
                    return;
                }
                return;
            }
        }
        if (!sg.bigo.ads.api.a.i.a.n().a(9) || !URLUtil.isHttpUrl(strA)) {
            sg.bigo.ads.ad.b.c cVar2 = this.c;
            sg.bigo.ads.common.p.e.b(cVar2.b.e, null, strA, ((sg.bigo.ads.core.a.a) cVar2.f()).al(), new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.interstitial.u.8
                public AnonymousClass8() {
                }

                @Override // sg.bigo.ads.common.p.g
                public final void a(int i4, @NonNull String str, String str2) {
                }

                @Override // sg.bigo.ads.common.p.g
                public final void a(@NonNull Bitmap bitmap2, @NonNull sg.bigo.ads.common.p.f fVar) {
                    ImageView imageView2 = u.this.e;
                    if (imageView2 != null) {
                        imageView2.setImageBitmap(bitmap2);
                    }
                }
            });
            return;
        }
        sg.bigo.ads.ad.b.c cVar3 = this.c;
        if (cVar3 == null || cVar3.f() == 0) {
            return;
        }
        sg.bigo.ads.core.d.b.a((sg.bigo.ads.api.core.c) this.c.f(), 3000, 10220, "Invalid http url: ".concat(String.valueOf(strA)));
    }

    public final synchronized void a(ValueCallback<Bitmap> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        a(new w() { // from class: sg.bigo.ads.ad.interstitial.u.12
            final /* synthetic */ ValueCallback a;

            public AnonymousClass12(ValueCallback valueCallback2) {
                valueCallback = valueCallback2;
            }

            @Override // sg.bigo.ads.ad.interstitial.w
            public final void a() {
                valueCallback.onReceiveValue(u.this.g);
            }
        });
    }

    public final void a(@NonNull ImageView imageView) {
        this.m = true;
        a(new w() { // from class: sg.bigo.ads.ad.interstitial.u.2
            final /* synthetic */ ImageView a;

            /* renamed from: sg.bigo.ads.ad.interstitial.u$2$1 */
            public class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 17)
                public final void run() {
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    imageView.setImageBitmap(u.this.g);
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
            }

            public AnonymousClass2(ImageView imageView2) {
                imageView = imageView2;
            }

            @Override // sg.bigo.ads.ad.interstitial.w
            public final void a() {
                sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.u.2.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    @RequiresApi(api = 17)
                    public final void run() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        imageView.setImageBitmap(u.this.g);
                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    }
                });
            }
        });
    }

    private static void a(a aVar, @NonNull TextView textView, @Nullable String str, @Nullable String str2) {
        Pair<String, String> pairA;
        if (aVar != null && (pairA = aVar.a(textView, str, str2)) != null) {
            str = (String) pairA.first;
            str2 = (String) pairA.second;
        }
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        } else {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            textView.setText(str2);
        }
    }

    private synchronized void a(@NonNull w wVar) {
        if (this.g != null) {
            wVar.a();
            return;
        }
        this.l.add(wVar);
        if (this.k == 1) {
            return;
        }
        this.k = 1;
        b(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.u.11
            public AnonymousClass11() {
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                u.this.a(bitmap);
            }
        });
    }
}
