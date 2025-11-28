package com.thinkup.basead.ui.om;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.thinkup.basead.oo;
import com.thinkup.basead.ui.RoundCornerRelativeLayout;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.omo;
import com.thinkup.core.common.res.m;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public final class o {
    ImageView m;
    TextView m0;
    ImageView mm;
    private final ooo<?> mn;
    RoundCornerRelativeLayout mo;
    TextView n;
    private final oom n0;
    private FrameLayout nm;
    private View nn;
    private oon no;
    View o;
    TextView o0;
    TextView om;
    TextView on;
    TextView oo;

    /* renamed from: com.thinkup.basead.ui.om.o$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* renamed from: com.thinkup.basead.ui.om.o$10 */
    public class AnonymousClass10 implements View.OnClickListener {
        final /* synthetic */ Context o;

        /* renamed from: com.thinkup.basead.ui.om.o$10$1 */
        public class AnonymousClass1 implements oo.o {
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.oo.o
            public final void m() {
            }

            @Override // com.thinkup.basead.oo.o
            public final void o() {
            }
        }

        public AnonymousClass10(Context context) {
            this.o = context;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new com.thinkup.basead.oo().o(this.o, o.this.mn, o.this.n0, new oo.o() { // from class: com.thinkup.basead.ui.om.o.10.1
                public AnonymousClass1() {
                }

                @Override // com.thinkup.basead.oo.o
                public final void m() {
                }

                @Override // com.thinkup.basead.oo.o
                public final void o() {
                }
            });
        }
    }

    /* renamed from: com.thinkup.basead.ui.om.o$2 */
    public class AnonymousClass2 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View o;

        public AnonymousClass2(View view) {
            this.o = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            this.o.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            int height = this.o.getHeight();
            int width = this.o.getWidth();
            int iO = o0o.o(this.o.getContext(), 8.0f);
            ViewGroup.LayoutParams layoutParams = this.o.getLayoutParams();
            layoutParams.height = iO;
            if (width <= 0 || height <= 0) {
                layoutParams.width = iO;
            } else {
                layoutParams.width = (iO * width) / height;
            }
            this.o.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: com.thinkup.basead.ui.om.o$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* renamed from: com.thinkup.basead.ui.om.o$4 */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            omo.o(o0n.m().on(), o.this.mn.mmo());
        }
    }

    /* renamed from: com.thinkup.basead.ui.om.o$5 */
    public class AnonymousClass5 implements View.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            omo.o(o0n.m().on(), o.this.mn.mmm());
        }
    }

    /* renamed from: com.thinkup.basead.ui.om.o$6 */
    public class AnonymousClass6 implements View.OnClickListener {
        public AnonymousClass6() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            omo.o(o0n.m().on(), o.this.mn.m0());
        }
    }

    /* renamed from: com.thinkup.basead.ui.om.o$7 */
    public class AnonymousClass7 implements View.OnClickListener {
        public AnonymousClass7() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            omo.o(o0n.m().on(), o.this.n0.nn.om0o());
        }
    }

    /* renamed from: com.thinkup.basead.ui.om.o$8 */
    public class AnonymousClass8 implements View.OnClickListener {
        public AnonymousClass8() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* renamed from: com.thinkup.basead.ui.om.o$9 */
    public class AnonymousClass9 implements m.o {

        /* renamed from: com.thinkup.basead.ui.om.o$9$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (o.this.n0 != null && o.this.mn.n() && o.this.n0.om == 28) {
                    o.this.m.setBackgroundColor(Color.parseColor("#66999999"));
                }
            }
        }

        public AnonymousClass9() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, o.this.mn.ono())) {
                o.this.m.setScaleType(ImageView.ScaleType.FIT_XY);
                o.this.m.setImageBitmap(bitmap);
                o.this.m.setVisibility(0);
                o.this.m.post(new Runnable() { // from class: com.thinkup.basead.ui.om.o.9.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (o.this.n0 != null && o.this.mn.n() && o.this.n0.om == 28) {
                            o.this.m.setBackgroundColor(Color.parseColor("#66999999"));
                        }
                    }
                });
            }
        }
    }

    public o(ooo<?> oooVar, oom oomVar) {
        this.mn = oooVar;
        this.n0 = oomVar;
        if (oooVar != null) {
            this.no = oomVar.nn;
        }
    }

    private void n(View view) {
        Context context = view.getContext();
        this.nm = (FrameLayout) view.findViewById(o0o.o(context, "myoffer_ad_logo_container", "id"));
        this.m = (ImageView) view.findViewById(o0o.o(context, "myoffer_ad_logo", "id"));
        this.mo = (RoundCornerRelativeLayout) view.findViewById(o0o.o(context, "myoffer_banner_ad_logo_container", "id"));
        this.mm = (ImageView) view.findViewById(o0o.o(context, "myoffer_banner_self_ad_logo_label", "id"));
        if (this.m == null) {
            this.m = (ImageView) view.findViewById(o0o.o(context, "myoffer_banner_self_ad_logo", "id"));
        }
        View view2 = this.nn;
        if (this.nm != null && view2 != null && view2.getVisibility() == 0) {
            if (view2.getParent() != null && (view2.getParent() instanceof ViewGroup)) {
                ((ViewGroup) view2.getParent()).removeView(view2);
            }
            this.nm.removeAllViews();
            this.nm.addView(view2);
            view2.getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass2(view2));
            return;
        }
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setVisibility(0);
            this.m.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.m.setOnClickListener(new AnonymousClass8());
            this.m.setImageResource(o0o.o(context, "myoffer_ad_logo_default", mn.n));
            if (!TextUtils.isEmpty(this.mn.ono())) {
                int iO = o0o.o(context, 100.0f);
                com.thinkup.core.common.res.m.o(context).o(new com.thinkup.core.common.res.oo(3, this.mn.ono()), iO, iO, new AnonymousClass9());
            } else if (this.mn.mno() != null) {
                Bitmap bitmapMno = this.mn.mno();
                ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
                int i = layoutParams.height;
                layoutParams.width = (int) (i * ((bitmapMno.getWidth() * 1.0f) / bitmapMno.getHeight()));
                layoutParams.height = i;
                this.m.setLayoutParams(layoutParams);
                this.m.setScaleType(ImageView.ScaleType.FIT_XY);
                this.m.setImageBitmap(bitmapMno);
                this.m.setImageBitmap(this.mn.mno());
                this.m.setVisibility(0);
            } else if (this.mn.n()) {
                this.m.setVisibility(4);
            }
        }
        if (this.mo != null) {
            ooo<?> oooVar = this.mn;
            if (oooVar == null || TextUtils.isEmpty(oooVar.nnn()) || this.mm == null) {
                this.mo.setRadius(0);
                return;
            }
            this.mo.setRadius(2);
            this.mm.setVisibility(0);
            this.m.setClickable(false);
            this.mo.setOnClickListener(new AnonymousClass10(context));
        }
    }

    private boolean o0(View view) {
        if (this.nm == null || view == null || view.getVisibility() != 0) {
            return false;
        }
        if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        this.nm.removeAllViews();
        this.nm.addView(view);
        view.getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass2(view));
        return true;
    }

    public final void m(View view) {
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        Context context2 = view.getContext();
        this.nm = (FrameLayout) view.findViewById(o0o.o(context2, "myoffer_ad_logo_container", "id"));
        this.m = (ImageView) view.findViewById(o0o.o(context2, "myoffer_ad_logo", "id"));
        this.mo = (RoundCornerRelativeLayout) view.findViewById(o0o.o(context2, "myoffer_banner_ad_logo_container", "id"));
        this.mm = (ImageView) view.findViewById(o0o.o(context2, "myoffer_banner_self_ad_logo_label", "id"));
        if (this.m == null) {
            this.m = (ImageView) view.findViewById(o0o.o(context2, "myoffer_banner_self_ad_logo", "id"));
        }
        View view2 = this.nn;
        if (this.nm == null || view2 == null || view2.getVisibility() != 0) {
            ImageView imageView = this.m;
            if (imageView != null) {
                imageView.setVisibility(0);
                this.m.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.m.setOnClickListener(new AnonymousClass8());
                this.m.setImageResource(o0o.o(context2, "myoffer_ad_logo_default", mn.n));
                if (!TextUtils.isEmpty(this.mn.ono())) {
                    int iO = o0o.o(context2, 100.0f);
                    com.thinkup.core.common.res.m.o(context2).o(new com.thinkup.core.common.res.oo(3, this.mn.ono()), iO, iO, new AnonymousClass9());
                } else if (this.mn.mno() != null) {
                    Bitmap bitmapMno = this.mn.mno();
                    ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
                    int i = layoutParams.height;
                    layoutParams.width = (int) (i * ((bitmapMno.getWidth() * 1.0f) / bitmapMno.getHeight()));
                    layoutParams.height = i;
                    this.m.setLayoutParams(layoutParams);
                    this.m.setScaleType(ImageView.ScaleType.FIT_XY);
                    this.m.setImageBitmap(bitmapMno);
                    this.m.setImageBitmap(this.mn.mno());
                    this.m.setVisibility(0);
                } else if (this.mn.n()) {
                    this.m.setVisibility(4);
                }
            }
            if (this.mo != null) {
                ooo<?> oooVar = this.mn;
                if (oooVar == null || TextUtils.isEmpty(oooVar.nnn()) || this.mm == null) {
                    this.mo.setRadius(0);
                } else {
                    this.mo.setRadius(2);
                    this.mm.setVisibility(0);
                    this.m.setClickable(false);
                    this.mo.setOnClickListener(new AnonymousClass10(context2));
                }
            }
        } else {
            if (view2.getParent() != null && (view2.getParent() instanceof ViewGroup)) {
                ((ViewGroup) view2.getParent()).removeView(view2);
            }
            this.nm.removeAllViews();
            this.nm.addView(view2);
            view2.getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass2(view2));
        }
        ViewGroup viewGroup = (ViewGroup) view.findViewById(o0o.o(context, "myoffer_four_element_container", "id"));
        this.o = viewGroup;
        if (viewGroup == null) {
            return;
        }
        this.n = (TextView) viewGroup.findViewById(o0o.o(context, "myoffer_publisher_name", "id"));
        this.oo = (TextView) this.o.findViewById(o0o.o(context, "myoffer_privacy_agreement", "id"));
        this.om = (TextView) this.o.findViewById(o0o.o(context, "myoffer_permission_manage", "id"));
        this.o0 = (TextView) this.o.findViewById(o0o.o(context, "myoffer_version_name", "id"));
        this.on = (TextView) this.o.findViewById(o0o.o(context, "myoffer_function_manage", "id"));
        this.m0 = (TextView) this.o.findViewById(o0o.o(context, "myoffer_disclaimer", "id"));
        View viewFindViewById = view.findViewById(o0o.o(context, "myoffer_four_element_container_bg", "id"));
        View viewFindViewById2 = this.o.findViewById(o0o.o(context, "myoffer_center_line1", "id"));
        if (viewFindViewById2 == null) {
            viewFindViewById2 = this.o.findViewById(o0o.o(context, "myoffer_banner_center_line", "id"));
        }
        View viewFindViewById3 = this.o.findViewById(o0o.o(context, "myoffer_center_line2", "id"));
        if (viewFindViewById3 == null) {
            viewFindViewById3 = this.o.findViewById(o0o.o(context, "myoffer_banner_center_line2", "id"));
        }
        View viewFindViewById4 = this.o.findViewById(o0o.o(context, "myoffer_center_line3", "id"));
        if (this.mn.mnm()) {
            this.o.setVisibility(0);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            TextView textView = this.n;
            if (textView != null) {
                textView.setVisibility(0);
                this.n.setText(this.mn.mon());
                this.n.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.om.o.1
                    public AnonymousClass1() {
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                    }
                });
            }
            TextView textView2 = this.o0;
            if (textView2 != null) {
                textView2.setVisibility(0);
                this.o0.setText(context.getResources().getString(o0o.o(context, "myoffer_panel_version", "string"), this.mn.mm0()));
                this.o0.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.om.o.3
                    public AnonymousClass3() {
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                    }
                });
            }
            if (this.oo != null) {
                if (TextUtils.isEmpty(this.mn.mmo())) {
                    this.oo.setVisibility(8);
                } else {
                    this.oo.setVisibility(0);
                    this.oo.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.om.o.4
                        public AnonymousClass4() {
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            omo.o(o0n.m().on(), o.this.mn.mmo());
                        }
                    });
                }
            }
            if (this.om != null) {
                if (TextUtils.isEmpty(this.mn.mmm())) {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(8);
                    }
                    this.om.setVisibility(8);
                } else {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(0);
                    }
                    this.om.setVisibility(0);
                    this.om.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.om.o.5
                        public AnonymousClass5() {
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            omo.o(o0n.m().on(), o.this.mn.mmm());
                        }
                    });
                }
            }
            if (this.on != null) {
                if (TextUtils.isEmpty(this.mn.m0())) {
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(8);
                    }
                    this.on.setVisibility(8);
                } else {
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(0);
                    }
                    this.on.setVisibility(0);
                    this.on.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.om.o.6
                        public AnonymousClass6() {
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            omo.o(o0n.m().on(), o.this.mn.m0());
                        }
                    });
                }
            }
        } else {
            if (this.o != null && !TextUtils.equals(String.valueOf(this.no.onm()), "2")) {
                this.o.setVisibility(8);
            }
            TextView textView3 = this.o0;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.n;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.oo;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            TextView textView6 = this.om;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            TextView textView7 = this.on;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
            if (viewFindViewById != null) {
                try {
                    viewFindViewById.setBackground(null);
                } catch (Throwable unused) {
                }
            }
        }
        if (this.m0 != null) {
            View view3 = this.o;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            this.m0.setVisibility(0);
            if (viewFindViewById4 != null && this.mn.mnm()) {
                viewFindViewById4.setVisibility(0);
            }
            if (TextUtils.isEmpty(this.n0.nn.om0o())) {
                return;
            }
            this.m0.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.om.o.7
                public AnonymousClass7() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    omo.o(o0n.m().on(), o.this.n0.nn.om0o());
                }
            });
        }
    }

    public final void o(View view) {
        this.nn = view;
    }

    public final void o() {
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = this.o;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private void o(BaseAd baseAd, com.thinkup.core.basead.m.o0 o0Var) {
        o(baseAd, o0Var, false);
    }

    public final void o(BaseAd baseAd, com.thinkup.core.basead.m.o0 o0Var, boolean z) {
        oom oomVar = this.n0;
        if (oomVar == null || baseAd == null || o0Var == null || this.o == null || oomVar.om != 34) {
            return;
        }
        String domain = baseAd.getDomain();
        String warning = baseAd.getWarning();
        String adFrom = baseAd.getAdFrom();
        if (TextUtils.isEmpty(domain) && TextUtils.isEmpty(warning) && TextUtils.isEmpty(adFrom)) {
            return;
        }
        this.o.setVisibility(0);
        if (z && this.o0 != null && !TextUtils.isEmpty(adFrom)) {
            o(this.o0, adFrom);
            o0Var.om(this.o0);
        }
        if (this.om != null && !TextUtils.isEmpty(domain)) {
            o(this.om, domain);
            o0Var.on(this.om);
        }
        if (this.on == null || TextUtils.isEmpty(warning)) {
            return;
        }
        o(this.on, warning);
        o0Var.m0(this.on);
    }

    private static void o(TextView textView, String str) {
        if (textView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
    }
}
