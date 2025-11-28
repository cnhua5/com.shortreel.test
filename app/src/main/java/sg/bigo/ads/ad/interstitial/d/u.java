package sg.bigo.ads.ad.interstitial.d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.d.a;
import sg.bigo.ads.ad.interstitial.multi_img.view.IconListView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.common.view.AutoNextLineLinearLayout;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.common.view.RoundedImageView;

/* loaded from: classes8.dex */
public class u extends a {
    private Bitmap A;
    private float x;
    protected MediaView y;
    private float z;

    /* renamed from: sg.bigo.ads.ad.interstitial.d.u$1 */
    public class AnonymousClass1 implements sg.bigo.ads.core.player.b.b {

        /* renamed from: sg.bigo.ads.ad.interstitial.d.u$1$1 */
        public class RunnableC07831 implements Runnable {
            public RunnableC07831() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                u uVar = u.this;
                u.a(uVar, uVar.q);
            }
        }

        public AnonymousClass1() {
        }

        @Override // sg.bigo.ads.core.player.b.b
        public final void a(Bitmap bitmap) {
            if (((sg.bigo.ads.ad.interstitial.u) u.this).c.h || bitmap == null) {
                return;
            }
            u uVar = u.this;
            if (uVar.q != null) {
                uVar.A = bitmap;
                u.this.q.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.u.1.1
                    public RunnableC07831() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        u uVar2 = u.this;
                        u.a(uVar2, uVar2.q);
                    }
                });
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.u$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ ImageView b;
        final /* synthetic */ View c;

        /* renamed from: sg.bigo.ads.ad.interstitial.d.u$2$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap a;

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                imageView.setImageBitmap(bitmap);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int height = u.this.y.getHeight();
                layoutParams.height = height;
                layoutParams.width = u.this.A();
                imageView.setLayoutParams(layoutParams);
                View view = view;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    layoutParams2.height = height;
                    layoutParams2.width = u.this.A();
                    view.setLayoutParams(layoutParams2);
                }
            }
        }

        public AnonymousClass2(ViewGroup viewGroup, ImageView imageView, View view) {
            viewGroup = viewGroup;
            imageView = imageView;
            view = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Bitmap bitmapB = sg.bigo.ads.common.utils.d.b(viewGroup.getContext(), u.this.A);
            if (bitmapB == null || ((sg.bigo.ads.ad.interstitial.u) u.this).c.h) {
                return;
            }
            imageView.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.u.2.1
                final /* synthetic */ Bitmap a;

                public AnonymousClass1(Bitmap bitmapB2) {
                    bitmap = bitmapB2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.setImageBitmap(bitmap);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    int height = u.this.y.getHeight();
                    layoutParams.height = height;
                    layoutParams.width = u.this.A();
                    imageView.setLayoutParams(layoutParams);
                    View view = view;
                    if (view != null) {
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        layoutParams2.height = height;
                        layoutParams2.width = u.this.A();
                        view.setLayoutParams(layoutParams2);
                    }
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.u$3 */
    public class AnonymousClass3 implements ValueCallback<Bitmap> {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ boolean b;

        public AnonymousClass3(ViewGroup viewGroup, boolean z) {
            viewGroup = viewGroup;
            z = z;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            u.this.a(viewGroup, (String[]) null, z);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.u$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ Bitmap b;
        final /* synthetic */ ImageView c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ View f;

        /* renamed from: sg.bigo.ads.ad.interstitial.d.u$4$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap a;

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                imageView.setImageBitmap(bitmap);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                layoutParams.width = i;
                layoutParams.height = i;
                imageView.setLayoutParams(layoutParams);
                View view = view;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                    layoutParams2.width = i;
                    layoutParams2.height = i;
                    view.setLayoutParams(layoutParams2);
                }
            }
        }

        public AnonymousClass4(ViewGroup viewGroup, Bitmap bitmap, ImageView imageView, int i, int i2, View view) {
            viewGroup = viewGroup;
            bitmap = bitmap;
            imageView = imageView;
            i = i;
            i = i2;
            view = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Bitmap bitmapB = sg.bigo.ads.common.utils.d.b(viewGroup.getContext(), bitmap);
            if (bitmapB == null || ((sg.bigo.ads.ad.interstitial.u) u.this).c.h) {
                return;
            }
            imageView.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.u.4.1
                final /* synthetic */ Bitmap a;

                public AnonymousClass1(Bitmap bitmapB2) {
                    bitmap = bitmapB2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.setImageBitmap(bitmap);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    layoutParams.width = i;
                    layoutParams.height = i;
                    imageView.setLayoutParams(layoutParams);
                    View view = view;
                    if (view != null) {
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                        layoutParams2.width = i;
                        layoutParams2.height = i;
                        view.setLayoutParams(layoutParams2);
                    }
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.u$5 */
    public class AnonymousClass5 implements sg.bigo.ads.common.p.g {
        final /* synthetic */ AdImageView a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;
        final /* synthetic */ RoundedFrameLayout e;

        public AnonymousClass5(AdImageView adImageView, ViewGroup viewGroup, int i, boolean z, RoundedFrameLayout roundedFrameLayout) {
            adImageView = adImageView;
            viewGroup = viewGroup;
            i = i;
            z = z;
            roundedFrameLayout = roundedFrameLayout;
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(int i, @NonNull String str, String str2) {
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
            if (((sg.bigo.ads.ad.interstitial.u) u.this).c.h) {
                return;
            }
            adImageView.setBackground(null);
            sg.bigo.ads.common.p pVarB = u.b(bitmap, viewGroup, i, z);
            ViewGroup.LayoutParams layoutParams = roundedFrameLayout.getLayoutParams();
            layoutParams.width = pVarB.getWidth();
            layoutParams.height = pVarB.getHeight();
            roundedFrameLayout.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = adImageView.getLayoutParams();
            layoutParams2.width = pVarB.getWidth();
            layoutParams2.height = pVarB.getHeight();
            adImageView.setLayoutParams(layoutParams2);
            if (z) {
                u.this.a(viewGroup, bitmap, pVarB, i);
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.d.u$6 */
    public class AnonymousClass6 implements View.OnTouchListener {
        final /* synthetic */ View a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        public AnonymousClass6(View view, int i, int i2) {
            view = view;
            i = i;
            i = i2;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            sg.bigo.ads.ad.b.c cVar;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                u.this.x = motionEvent.getX();
                u.this.z = motionEvent.getY();
                return !view.isScrollContainer();
            }
            if (actionMasked != 1) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean zA = sg.bigo.ads.common.utils.u.a(view, Math.round(u.this.x), Math.round(u.this.z));
            boolean zA2 = sg.bigo.ads.common.utils.u.a(view, Math.round(x), Math.round(y));
            Object tag = view.getTag();
            int iIntValue = i;
            if (tag instanceof Integer) {
                iIntValue = ((Integer) tag).intValue();
            }
            int i = iIntValue;
            int i2 = i;
            if (2 == i2) {
                if (zA && zA2) {
                    cVar = ((sg.bigo.ads.ad.interstitial.u) u.this).c;
                }
                return false;
            }
            if (3 == i2 || 1 != i2 || !zA) {
                return false;
            }
            cVar = ((sg.bigo.ads.ad.interstitial.u) u.this).c;
            cVar.a(Math.round(x), Math.round(y), Math.round(u.this.x), Math.round(u.this.z), 8, i);
            return false;
        }
    }

    public u(@NonNull sg.bigo.ads.ad.b.c cVar) {
        super(cVar);
    }

    public int A() {
        return -1;
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    @Nullable
    public final ViewGroup k() {
        return this.y;
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    @Nullable
    public final MediaView l() {
        return this.y;
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    @Nullable
    public final Button m() {
        return null;
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    public final void o() {
        String[] strArrE;
        int i;
        int i2;
        u uVar = this;
        int iX = uVar.x();
        if (iX == 1) {
            uVar.a(-1);
        } else {
            uVar.a(ViewCompat.MEASURED_STATE_MASK);
        }
        int i3 = 0;
        boolean z = iX == 1;
        ViewGroup viewGroup = uVar.q;
        if (viewGroup != null) {
            c.d popPage = ((sg.bigo.ads.ad.interstitial.u) uVar).c.getPopPage();
            if (popPage != null && popPage.e() != null && popPage.e().length > 0) {
                strArrE = popPage.e();
            } else if (((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) uVar).c.f()).ax() != null) {
                o.a[] aVarArrAx = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) uVar).c.f()).ax();
                String[] strArr = new String[aVarArrAx.length];
                for (int i4 = 0; i4 < aVarArrAx.length; i4++) {
                    strArr[i4] = aVarArrAx[i4].c();
                }
                strArrE = strArr;
            } else {
                strArrE = null;
            }
            boolean zIsEmpty = strArrE == null || strArrE.length == 0;
            if (strArrE != null && 1 == strArrE.length) {
                zIsEmpty = TextUtils.isEmpty(strArrE[0]);
            }
            if (zIsEmpty) {
                uVar.a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.u.3
                    final /* synthetic */ ViewGroup a;
                    final /* synthetic */ boolean b;

                    public AnonymousClass3(ViewGroup viewGroup2, boolean z2) {
                        viewGroup = viewGroup2;
                        z = z2;
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                        u.this.a(viewGroup, (String[]) null, z);
                    }
                });
            } else {
                uVar.a(viewGroup2, strArrE, z2);
            }
            ViewGroup viewGroup2 = uVar.q;
            IconListView iconListView = (IconListView) viewGroup2.findViewById(R.id.download_msg_list);
            if (iconListView != null && uVar.u != null) {
                iconListView.setThemeWhite(!z2);
                iconListView.a(uVar.u);
                sg.bigo.ads.ad.b.a.a(viewGroup2, iconListView, 8, ((sg.bigo.ads.ad.interstitial.u) uVar).c, 0);
            }
            ViewGroup viewGroup3 = uVar.q;
            int i5 = z2 ? -16777216 : -1;
            int iB = z2 ? sg.bigo.ads.common.utils.q.b("#B3000000", ViewCompat.MEASURED_STATE_MASK) : sg.bigo.ads.common.utils.q.b("#B3FFFFFF", -1);
            ((TextView) viewGroup3.findViewById(R.id.inter_title)).setTextColor(i5);
            ((TextView) viewGroup3.findViewById(R.id.tv_gp_info_extra_about)).setTextColor(i5);
            ((TextView) viewGroup3.findViewById(R.id.inter_description)).setTextColor(iB);
            ((TextView) viewGroup3.findViewById(R.id.tv_desc_below)).setTextColor(iB);
            View viewFindViewById = uVar.q.findViewById(R.id.bigo_ad_mask_vertical);
            GradientDrawable gradientDrawable = (GradientDrawable) viewFindViewById.getBackground();
            int[] iArr = new int[2];
            if (z2) {
                iArr[0] = 16777215;
                iArr[1] = -1;
            } else {
                iArr[0] = 2105636;
                iArr[1] = -16777216;
            }
            gradientDrawable.setColors(iArr);
            viewFindViewById.setBackground(gradientDrawable);
            RoundedImageView roundedImageView = (RoundedImageView) uVar.q.findViewById(R.id.inter_icon);
            if (roundedImageView != null) {
                roundedImageView.setCornerRadius(sg.bigo.ads.common.utils.e.a(r6.getContext(), 6));
            }
            if (uVar.v != null) {
                int iF = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) uVar).c.f()).B() == null ? 0 : ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) uVar).c.f()).B().f();
                if (iF > 0) {
                    float f = iF * 0.01f;
                    if (f > 0.15f) {
                        f = 0.15f;
                    }
                    int iRound = Math.round(sg.bigo.ads.common.utils.e.c(uVar.v.getContext()) * f);
                    ViewGroup.LayoutParams layoutParams = uVar.v.getLayoutParams();
                    layoutParams.height = iRound;
                    uVar.v.setLayoutParams(layoutParams);
                } else {
                    uVar.v.setVisibility(8);
                }
                uVar.v.setTextColor(z2 ? sg.bigo.ads.common.utils.q.b("#4D202124", ViewCompat.MEASURED_STATE_MASK) : sg.bigo.ads.common.utils.q.b("#4DFFFFFF", -1));
            }
            Button button = (Button) uVar.q.findViewById(R.id.inter_btn_cta);
            ViewGroup viewGroup4 = (ViewGroup) uVar.q.findViewById(R.id.inter_btn_cta_layout);
            if (button != null && viewGroup4 != null) {
                ViewGroup viewGroup5 = uVar.q;
                a.C0777a c0777aU = uVar.u();
                sg.bigo.ads.ad.interstitial.d.b(button, c0777aU.a);
                if (uVar.v()) {
                    sg.bigo.ads.ad.interstitial.c.e(viewGroup4);
                }
                TextView textView = (TextView) viewGroup5.findViewById(R.id.inter_company);
                if (textView != null) {
                    textView.setTextColor(c0777aU.a);
                }
            }
            c.d popPage2 = ((sg.bigo.ads.ad.interstitial.u) uVar).c.getPopPage();
            if (popPage2 == null || popPage2.d() == null) {
                return;
            }
            ViewGroup viewGroup6 = uVar.q;
            AutoNextLineLinearLayout autoNextLineLinearLayout = (AutoNextLineLinearLayout) viewGroup6.findViewById(R.id.fbl_genre);
            String[] strArrD = popPage2.d();
            try {
                Context context = viewGroup6.getContext();
                int iA = sg.bigo.ads.common.utils.e.a(context, 1);
                int iA2 = sg.bigo.ads.common.utils.e.a(context, 5);
                int iA3 = sg.bigo.ads.common.utils.e.a(context, 12);
                int iA4 = sg.bigo.ads.common.utils.e.a(context, 14);
                int iA5 = sg.bigo.ads.common.utils.e.a(context, 28);
                int iB2 = z2 ? sg.bigo.ads.common.utils.q.b("#B3000000", ViewCompat.MEASURED_STATE_MASK) : sg.bigo.ads.common.utils.q.b("#B3FFFFFF", -1);
                int iB3 = z2 ? sg.bigo.ads.common.utils.q.b("#26202124", ViewCompat.MEASURED_STATE_MASK) : sg.bigo.ads.common.utils.q.b("#26FFFFFF", -1);
                int i6 = 0;
                while (i6 < strArrD.length) {
                    String str = strArrD[i6];
                    if (TextUtils.isEmpty(str)) {
                        i = iB3;
                        i2 = i3;
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setText(str);
                        textView2.setTextColor(iB2);
                        textView2.setTextSize(13.0f);
                        textView2.setPadding(iA3, iA2, iA3, iA2);
                        textView2.setGravity(17);
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(i3);
                        gradientDrawable2.setStroke(iA, iB3);
                        gradientDrawable2.setCornerRadius(iA4);
                        textView2.setBackground(gradientDrawable2);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, iA5);
                        layoutParams2.topMargin = iA3;
                        layoutParams2.rightMargin = iA3;
                        textView2.setTag(27);
                        i = iB3;
                        i2 = 0;
                        sg.bigo.ads.ad.b.a.a(viewGroup6, textView2, 8, ((sg.bigo.ads.ad.interstitial.u) uVar).c, 0);
                        autoNextLineLinearLayout.addView(textView2, layoutParams2);
                    }
                    i6++;
                    uVar = this;
                    i3 = i2;
                    iB3 = i;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    public final void t() {
        super.t();
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            MediaView mediaView = (MediaView) viewGroup.findViewById(R.id.inter_media);
            this.y = mediaView;
            mediaView.setImageBlurBorder(false);
            c(this.q);
            TextView textView = (TextView) this.q.findViewById(R.id.tv_desc_below);
            if (textView != null) {
                c.d popPage = ((sg.bigo.ads.ad.interstitial.u) this).c.getPopPage();
                String strC = popPage != null ? popPage.c() : "";
                if (TextUtils.isEmpty(strC)) {
                    strC = ((sg.bigo.ads.ad.interstitial.u) this).c.getDescription();
                }
                if (TextUtils.isEmpty(strC)) {
                    strC = sg.bigo.ads.common.utils.a.a(j(), R.string.bigo_ad_description_default, new Object[0]);
                }
                textView.setText(strC);
                textView.setTag(6);
                sg.bigo.ads.ad.b.a.a(this.q, textView, 8, ((sg.bigo.ads.ad.interstitial.u) this).c, 0);
            }
            TextView textView2 = (TextView) this.q.findViewById(R.id.tv_gp_info_extra_about);
            if (textView2 != null) {
                textView2.setTag(27);
                sg.bigo.ads.ad.b.a.a(this.q, textView2, 8, ((sg.bigo.ads.ad.interstitial.u) this).c, 0);
            }
            ImageView imageView = (ImageView) this.q.findViewById(R.id.iv_gp_info_extra_arrow);
            if (imageView != null) {
                imageView.setTag(27);
                sg.bigo.ads.ad.b.a.a(this.q, imageView, 8, ((sg.bigo.ads.ad.interstitial.u) this).c, 0);
            }
        }
    }

    public void c(@NonNull ViewGroup viewGroup) {
        sg.bigo.ads.common.p pVarA = sg.bigo.ads.ad.interstitial.s.a(((sg.bigo.ads.ad.interstitial.u) this).c);
        sg.bigo.ads.common.p pVarB = sg.bigo.ads.common.p.b(pVarA.getWidth(), pVarA.getHeight(), viewGroup.getContext().getResources().getDisplayMetrics().widthPixels);
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(R.id.bigo_ad_material_container);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams.topMargin = pVarB.getHeight() - sg.bigo.ads.common.utils.e.a(viewGroup.getContext(), 25);
        linearLayout.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.y.getLayoutParams();
        layoutParams2.height = pVarB.getHeight();
        this.y.setLayoutParams(layoutParams2);
        a(viewGroup, pVarB);
    }

    public static sg.bigo.ads.common.p b(@NonNull Bitmap bitmap, @NonNull ViewGroup viewGroup, int i, boolean z) {
        int iA = sg.bigo.ads.common.utils.e.a(viewGroup.getContext(), 20);
        sg.bigo.ads.common.p pVarA = sg.bigo.ads.common.p.a(bitmap.getWidth(), bitmap.getHeight(), i);
        if (z) {
            if (pVarA.getWidth() < viewGroup.getContext().getResources().getDisplayMetrics().widthPixels - iA) {
                return sg.bigo.ads.common.p.a(bitmap.getWidth(), bitmap.getHeight(), i - iA);
            }
        }
        return pVarA;
    }

    private RoundedFrameLayout a(@NonNull ViewGroup viewGroup, @NonNull Context context, String str, Bitmap bitmap, int i, boolean z, boolean z2) {
        u uVar;
        ViewGroup viewGroup2;
        boolean z3;
        RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context);
        roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 4));
        roundedFrameLayout.setStrokeWidth(sg.bigo.ads.common.utils.e.a(context, 1));
        roundedFrameLayout.setStrokeColor(sg.bigo.ads.common.utils.q.b("#08000000", -7829368));
        AdImageView adImageView = new AdImageView(context);
        int iA = sg.bigo.ads.common.utils.e.a(context, 200);
        adImageView.setBlurBorder(false);
        if (bitmap == null) {
            adImageView.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#FFE1E1E6", -7829368));
            adImageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_icon_default_only_icon));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, iA);
            layoutParams.width = iA;
            layoutParams.height = iA;
            roundedFrameLayout.setLayoutParams(layoutParams);
            adImageView.setLayoutParams(new FrameLayout.LayoutParams(-2, iA));
            uVar = this;
            viewGroup2 = viewGroup;
            z3 = z;
            adImageView.a(new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.interstitial.d.u.5
                final /* synthetic */ AdImageView a;
                final /* synthetic */ ViewGroup b;
                final /* synthetic */ int c;
                final /* synthetic */ boolean d;
                final /* synthetic */ RoundedFrameLayout e;

                public AnonymousClass5(AdImageView adImageView2, ViewGroup viewGroup22, int iA2, boolean z32, RoundedFrameLayout roundedFrameLayout2) {
                    adImageView = adImageView2;
                    viewGroup = viewGroup22;
                    i = iA2;
                    z = z32;
                    roundedFrameLayout = roundedFrameLayout2;
                }

                @Override // sg.bigo.ads.common.p.g
                public final void a(int i2, @NonNull String str2, String str22) {
                }

                @Override // sg.bigo.ads.common.p.g
                public final void a(@NonNull Bitmap bitmap2, @NonNull sg.bigo.ads.common.p.f fVar) {
                    if (((sg.bigo.ads.ad.interstitial.u) u.this).c.h) {
                        return;
                    }
                    adImageView.setBackground(null);
                    sg.bigo.ads.common.p pVarB = u.b(bitmap2, viewGroup, i, z);
                    ViewGroup.LayoutParams layoutParams2 = roundedFrameLayout.getLayoutParams();
                    layoutParams2.width = pVarB.getWidth();
                    layoutParams2.height = pVarB.getHeight();
                    roundedFrameLayout.setLayoutParams(layoutParams2);
                    ViewGroup.LayoutParams layoutParams22 = adImageView.getLayoutParams();
                    layoutParams22.width = pVarB.getWidth();
                    layoutParams22.height = pVarB.getHeight();
                    adImageView.setLayoutParams(layoutParams22);
                    if (z) {
                        u.this.a(viewGroup, bitmap2, pVarB, i);
                    }
                }
            });
            adImageView2.a(str, ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) uVar).c.f()).al());
        } else {
            uVar = this;
            viewGroup22 = viewGroup;
            z32 = z;
            sg.bigo.ads.common.p pVarB = b(bitmap, viewGroup22, iA2, z32);
            roundedFrameLayout2.setLayoutParams(new FrameLayout.LayoutParams(pVarB.getWidth(), pVarB.getHeight()));
            adImageView2.setImageBitmap(bitmap);
            if (z32) {
                a(viewGroup22, bitmap, pVarB, iA2);
            }
        }
        adImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        roundedFrameLayout2.addView(adImageView2);
        if (i != 1 && i != 2) {
            sg.bigo.ads.ad.b.a.a(viewGroup22, roundedFrameLayout2, 8, ((sg.bigo.ads.ad.interstitial.u) uVar).c, i);
        }
        if (z2 && !z32) {
            sg.bigo.ads.common.e.a.a((View) roundedFrameLayout2, 10);
            roundedFrameLayout2.setBackgroundColor(-1);
        }
        return roundedFrameLayout2;
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    public final void a(double d) {
    }

    @Override // sg.bigo.ads.ad.interstitial.d.a
    public final void a(int i) {
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(i);
        }
    }

    private void a(@NonNull View view, int i, int i2) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.ad.interstitial.d.u.6
            final /* synthetic */ View a;
            final /* synthetic */ int b;
            final /* synthetic */ int c;

            public AnonymousClass6(View view2, int i3, int i22) {
                view = view2;
                i = i3;
                i = i22;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                sg.bigo.ads.ad.b.c cVar;
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    u.this.x = motionEvent.getX();
                    u.this.z = motionEvent.getY();
                    return !view.isScrollContainer();
                }
                if (actionMasked != 1) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                boolean zA = sg.bigo.ads.common.utils.u.a(view, Math.round(u.this.x), Math.round(u.this.z));
                boolean zA2 = sg.bigo.ads.common.utils.u.a(view, Math.round(x), Math.round(y));
                Object tag = view.getTag();
                int iIntValue = i;
                if (tag instanceof Integer) {
                    iIntValue = ((Integer) tag).intValue();
                }
                int i3 = iIntValue;
                int i22 = i;
                if (2 == i22) {
                    if (zA && zA2) {
                        cVar = ((sg.bigo.ads.ad.interstitial.u) u.this).c;
                    }
                    return false;
                }
                if (3 == i22 || 1 != i22 || !zA) {
                    return false;
                }
                cVar = ((sg.bigo.ads.ad.interstitial.u) u.this).c;
                cVar.a(Math.round(x), Math.round(y), Math.round(u.this.x), Math.round(u.this.z), 8, i3);
                return false;
            }
        });
    }

    public void a(@NonNull ViewGroup viewGroup, Bitmap bitmap, sg.bigo.ads.common.p pVar, int i) {
        FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(R.id.fl_multi_container);
        if (frameLayout != null) {
            int i2 = viewGroup.getContext().getResources().getDisplayMetrics().widthPixels;
            int iA = sg.bigo.ads.common.utils.e.a(viewGroup.getContext(), 20);
            int i3 = i2 - (iA * 2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            marginLayoutParams.leftMargin = iA;
            marginLayoutParams.rightMargin = iA;
            frameLayout.setLayoutParams(marginLayoutParams);
            if (pVar.getWidth() < i3) {
                ImageView imageView = (ImageView) viewGroup.findViewById(R.id.iv_blur_bg);
                View viewFindViewById = viewGroup.findViewById(R.id.iv_blur_bg_mask);
                if (imageView == null || bitmap == null) {
                    return;
                }
                sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.u.4
                    final /* synthetic */ ViewGroup a;
                    final /* synthetic */ Bitmap b;
                    final /* synthetic */ ImageView c;
                    final /* synthetic */ int d;
                    final /* synthetic */ int e;
                    final /* synthetic */ View f;

                    /* renamed from: sg.bigo.ads.ad.interstitial.d.u$4$1 */
                    public class AnonymousClass1 implements Runnable {
                        final /* synthetic */ Bitmap a;

                        public AnonymousClass1(Bitmap bitmapB2) {
                            bitmap = bitmapB2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            imageView.setImageBitmap(bitmap);
                            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                            AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                            layoutParams.width = i;
                            layoutParams.height = i;
                            imageView.setLayoutParams(layoutParams);
                            View view = view;
                            if (view != null) {
                                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                                AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                layoutParams2.width = i;
                                layoutParams2.height = i;
                                view.setLayoutParams(layoutParams2);
                            }
                        }
                    }

                    public AnonymousClass4(ViewGroup viewGroup2, Bitmap bitmap2, ImageView imageView2, int i32, int i4, View viewFindViewById2) {
                        viewGroup = viewGroup2;
                        bitmap = bitmap2;
                        imageView = imageView2;
                        i = i32;
                        i = i4;
                        view = viewFindViewById2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap bitmapB2 = sg.bigo.ads.common.utils.d.b(viewGroup.getContext(), bitmap);
                        if (bitmapB2 == null || ((sg.bigo.ads.ad.interstitial.u) u.this).c.h) {
                            return;
                        }
                        imageView.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.u.4.1
                            final /* synthetic */ Bitmap a;

                            public AnonymousClass1(Bitmap bitmapB22) {
                                bitmap = bitmapB22;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                imageView.setImageBitmap(bitmap);
                                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                layoutParams.width = i;
                                layoutParams.height = i;
                                imageView.setLayoutParams(layoutParams);
                                View view = view;
                                if (view != null) {
                                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                                    AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                    layoutParams2.width = i;
                                    layoutParams2.height = i;
                                    view.setLayoutParams(layoutParams2);
                                }
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.u
    public final void a(@NonNull ViewGroup viewGroup, @NonNull View view, int i, int i2, int i3, @Nullable View... viewArr) {
        super.a(viewGroup, view, i, i2, i3, viewArr);
        MediaView mediaView = this.y;
        if (mediaView != null) {
            mediaView.b().a(new sg.bigo.ads.core.player.b.b() { // from class: sg.bigo.ads.ad.interstitial.d.u.1

                /* renamed from: sg.bigo.ads.ad.interstitial.d.u$1$1 */
                public class RunnableC07831 implements Runnable {
                    public RunnableC07831() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        u uVar2 = u.this;
                        u.a(uVar2, uVar2.q);
                    }
                }

                public AnonymousClass1() {
                }

                @Override // sg.bigo.ads.core.player.b.b
                public final void a(Bitmap bitmap) {
                    if (((sg.bigo.ads.ad.interstitial.u) u.this).c.h || bitmap == null) {
                        return;
                    }
                    u uVar = u.this;
                    if (uVar.q != null) {
                        uVar.A = bitmap;
                        u.this.q.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.u.1.1
                            public RunnableC07831() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                u uVar2 = u.this;
                                u.a(uVar2, uVar2.q);
                            }
                        });
                    }
                }
            });
        }
        sg.bigo.ads.ad.interstitial.x xVar = this.s;
        boolean z = false;
        int i4 = xVar != null ? xVar.i : 0;
        View viewFindViewById = viewGroup.findViewById(R.id.inter_media_container);
        sg.bigo.ads.ad.b.a.a(viewFindViewById, 9);
        sg.bigo.ads.ad.interstitial.x xVar2 = this.s;
        if (xVar2 == null || !xVar2.g) {
            MediaView mediaView2 = this.y;
            if (mediaView2 != null) {
                mediaView2.setOtherClickAreaClick(false);
            }
            if (viewFindViewById != null) {
                sg.bigo.ads.ad.b.a.a(viewGroup, viewFindViewById, 8, sg.bigo.ads.ad.interstitial.r.F, 0);
            }
        } else {
            MediaView mediaView3 = this.y;
            if (mediaView3 != null) {
                mediaView3.setOtherClickAreaClick(true);
            }
            if (viewFindViewById != null) {
                sg.bigo.ads.ad.b.a.a(viewGroup, viewFindViewById, 8, ((sg.bigo.ads.ad.interstitial.u) this).c, i4);
            }
        }
        sg.bigo.ads.ad.interstitial.x xVar3 = this.s;
        if (xVar3 != null && xVar3.f) {
            z = true;
        }
        MediaView mediaView4 = this.y;
        if (mediaView4 != null) {
            sg.bigo.ads.ad.b.a.a(viewGroup, mediaView4, 8, ((sg.bigo.ads.ad.interstitial.u) this).c, i4);
            this.y.setMediaAreaClickable(z);
            this.y.b().a(!z);
        }
    }

    public void a(@NonNull ViewGroup viewGroup, sg.bigo.ads.common.p pVar) {
        View viewFindViewById = viewGroup.findViewById(R.id.bigo_ad_mask_vertical);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        layoutParams.height = pVar.getHeight();
        viewFindViewById.setLayoutParams(layoutParams);
    }

    public void a(@NonNull ViewGroup viewGroup, @Nullable String[] strArr, boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        sg.bigo.ads.ad.interstitial.x xVar;
        sg.bigo.ads.ad.interstitial.x xVar2;
        sg.bigo.ads.api.a.m mVar = this.t;
        int i3 = 0;
        int iA = mVar == null ? 0 : mVar.a("video_play_page.click_type");
        View view = (ScrollView) viewGroup.findViewById(R.id.native_view);
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) viewGroup.findViewById(R.id.bigo_ad_scroll_images);
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setOrientation(0);
        Context context = viewGroup.getContext();
        boolean z2 = strArr == null || strArr.length == 0 || strArr.length == 1;
        if (!z2) {
            int iA2 = sg.bigo.ads.common.utils.e.a(context, 20);
            int iA3 = sg.bigo.ads.common.utils.e.a(context, 12);
            while (true) {
                int i4 = i3;
                if (i4 >= strArr.length) {
                    break;
                }
                String str = strArr[i4];
                if (TextUtils.isEmpty(str) || !URLUtil.isNetworkUrl(str)) {
                    i = iA2;
                    i2 = i4;
                } else {
                    i = iA2;
                    i2 = i4;
                    RoundedFrameLayout roundedFrameLayoutA = a(viewGroup, context, str, (Bitmap) null, iA, false, z);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.leftMargin = i2 == 0 ? i : iA3;
                    if (i2 + 1 == strArr.length) {
                        layoutParams2.rightMargin = i;
                    }
                    linearLayout.addView(roundedFrameLayoutA, layoutParams2);
                    if (iA == 2) {
                        sg.bigo.ads.ad.b.a.a(viewGroup, roundedFrameLayoutA, 8, ((sg.bigo.ads.ad.interstitial.u) this).c, iA);
                    }
                }
                i3 = i2 + 1;
                iA2 = i;
            }
        } else {
            linearLayout.addView(a(viewGroup, context, (strArr == null || 1 != strArr.length) ? "" : strArr[0], this.g, iA, true, z));
        }
        if (z2) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, sg.bigo.ads.common.utils.e.a(viewGroup.getContext(), 202));
        }
        horizontalScrollView.addView(linearLayout, layoutParams);
        if (iA == 3) {
            if (z2 && (xVar = this.s) != null && xVar.f) {
                horizontalScrollView.setTag(9);
                sg.bigo.ads.ad.b.a.a(viewGroup, horizontalScrollView, 8, ((sg.bigo.ads.ad.interstitial.u) this).c, iA);
                return;
            }
            return;
        }
        if (z2 && (xVar2 = this.s) != null && xVar2.f) {
            horizontalScrollView.setTag(9);
            sg.bigo.ads.ad.b.a.a(viewGroup, horizontalScrollView, 8, ((sg.bigo.ads.ad.interstitial.u) this).c, iA);
        } else {
            a(horizontalScrollView, 5, iA);
        }
        if (view != null) {
            a(view, 10, iA);
        }
    }

    public static /* synthetic */ void a(u uVar, ViewGroup viewGroup) {
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.iv_media_blur_bg);
        View viewFindViewById = viewGroup.findViewById(R.id.iv_media_blur_bg_mask);
        if (uVar.y == null || imageView == null || uVar.A == null) {
            return;
        }
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.u.2
            final /* synthetic */ ViewGroup a;
            final /* synthetic */ ImageView b;
            final /* synthetic */ View c;

            /* renamed from: sg.bigo.ads.ad.interstitial.d.u$2$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ Bitmap a;

                public AnonymousClass1(Bitmap bitmapB2) {
                    bitmap = bitmapB2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.setImageBitmap(bitmap);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    int height = u.this.y.getHeight();
                    layoutParams.height = height;
                    layoutParams.width = u.this.A();
                    imageView.setLayoutParams(layoutParams);
                    View view = view;
                    if (view != null) {
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        layoutParams2.height = height;
                        layoutParams2.width = u.this.A();
                        view.setLayoutParams(layoutParams2);
                    }
                }
            }

            public AnonymousClass2(ViewGroup viewGroup2, ImageView imageView2, View viewFindViewById2) {
                viewGroup = viewGroup2;
                imageView = imageView2;
                view = viewFindViewById2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmapB2 = sg.bigo.ads.common.utils.d.b(viewGroup.getContext(), u.this.A);
                if (bitmapB2 == null || ((sg.bigo.ads.ad.interstitial.u) u.this).c.h) {
                    return;
                }
                imageView.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.u.2.1
                    final /* synthetic */ Bitmap a;

                    public AnonymousClass1(Bitmap bitmapB22) {
                        bitmap = bitmapB22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView.setImageBitmap(bitmap);
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        int height = u.this.y.getHeight();
                        layoutParams.height = height;
                        layoutParams.width = u.this.A();
                        imageView.setLayoutParams(layoutParams);
                        View view = view;
                        if (view != null) {
                            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                            layoutParams2.height = height;
                            layoutParams2.width = u.this.A();
                            view.setLayoutParams(layoutParams2);
                        }
                    }
                });
            }
        });
    }
}
