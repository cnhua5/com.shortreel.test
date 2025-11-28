package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.thinkup.basead.ui.BaseEndCardView;
import com.thinkup.basead.ui.BaseShakeView;
import com.thinkup.basead.ui.component.CTAButtonLayout;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.core.common.ui.component.RoundImageView;

/* loaded from: classes7.dex */
public class SplashEndCardView extends BaseEndCardView {
    TextView m0;
    TextView mm;
    BaseShakeView mn;
    CTAButtonLayout mo;
    ImageView n0;
    private long nm;
    private final View.OnClickListener nn;
    private View no;
    RoundImageView om;
    TextView on;
    protected String oo;

    public SplashEndCardView(Context context, ooo oooVar, oom oomVar) {
        View viewFindViewById;
        super(context, oooVar, oomVar);
        this.oo = "Skip";
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.thinkup.basead.ui.SplashEndCardView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseEndCardView.o oVar;
                oon oonVar = SplashEndCardView.this.o0;
                if (oonVar != null) {
                    if (oonVar.m0m() == 0) {
                        BaseEndCardView.o oVar2 = SplashEndCardView.this.mListener;
                        if (oVar2 != null) {
                            oVar2.o(22);
                            return;
                        }
                        return;
                    }
                    SplashEndCardView splashEndCardView = SplashEndCardView.this;
                    CTAButtonLayout cTAButtonLayout = splashEndCardView.mo;
                    if (cTAButtonLayout == null || view != cTAButtonLayout || (oVar = splashEndCardView.mListener) == null) {
                        return;
                    }
                    oVar.o(22);
                }
            }
        };
        this.nn = onClickListener;
        this.oo = getResources().getString(o0o.o(getContext(), "myoffer_splash_skip_text", "string"));
        View viewInflate = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_splash_endcard", "layout"), (ViewGroup) this, true);
        this.no = viewInflate;
        this.om = (RoundImageView) viewInflate.findViewById(o0o.o(getContext(), "myoffer_splash_endcard_icon", "id"));
        this.mo = (CTAButtonLayout) this.no.findViewById(o0o.o(getContext(), "myoffer_splash_endcard_cta", "id"));
        this.on = (TextView) this.no.findViewById(o0o.o(getContext(), "myoffer_splash_endcard_title", "id"));
        this.m0 = (TextView) this.no.findViewById(o0o.o(getContext(), "myoffer_splash_endcard_desc", "id"));
        this.mm = (TextView) this.no.findViewById(o0o.o(getContext(), "myoffer_splash_endcard_count_down_text", "id"));
        this.mn = (BaseShakeView) this.no.findViewById(o0o.o(getContext(), "myoffer_splash_endcard_shake_hint_text", "id"));
        this.n0 = (ImageView) this.no.findViewById(o0o.o(getContext(), "myoffer_splash_endcard_top_bg", "id"));
        if (!this.m.n()) {
            setOnClickListener(onClickListener);
        }
        RoundImageView roundImageView = this.om;
        if (roundImageView != null) {
            roundImageView.setNeedRadiu(true);
            this.om.setRadiusInDip(12);
        }
        if (this.mo != null && !this.m.n()) {
            this.mo.setOnClickListener(onClickListener);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(o0o.o(getContext(), 12.0f));
        setBackground(gradientDrawable);
        if (this.mm != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(Integer.MIN_VALUE);
            gradientDrawable2.setCornerRadius(o0o.o(getContext(), 12.0f));
            this.mm.setBackground(gradientDrawable2);
            this.mm.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.SplashEndCardView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseEndCardView.o oVar = SplashEndCardView.this.mListener;
                    if (oVar instanceof BaseEndCardView.m) {
                        ((BaseEndCardView.m) oVar).m();
                    }
                }
            });
        }
        if (TextUtils.isEmpty(this.m.om0()) && TextUtils.isEmpty(this.m.omo()) && (viewFindViewById = this.no.findViewById(o0o.o(getContext(), "myoffer_splash_endcard_header_container", "id"))) != null) {
            viewFindViewById.getLayoutParams().height = o0o.o(getContext(), 240.0f);
        }
        String strO = on.o().o(m.o0.oo);
        if (TextUtils.isEmpty(strO)) {
            return;
        }
        com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO), new m.o() { // from class: com.thinkup.basead.ui.SplashEndCardView.3
            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str, String str2) {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str, Bitmap bitmap) {
                if (bitmap != null) {
                    SplashEndCardView.this.n0.setImageBitmap(bitmap);
                }
            }
        });
    }

    public void init(BaseEndCardView.o oVar, long j) {
        this.mListener = oVar;
        final String strOmm = this.m.omm();
        if (TextUtils.isEmpty(strOmm)) {
            strOmm = this.m.on0();
        }
        int iO = o0o.o(getContext(), 60.0f);
        com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, strOmm), iO, iO, new m.o() { // from class: com.thinkup.basead.ui.SplashEndCardView.4
            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str, String str2) {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str, Bitmap bitmap) {
                if (TextUtils.equals(str, strOmm)) {
                    SplashEndCardView.this.om.setImageBitmap(bitmap);
                }
            }
        });
        CTAButtonLayout cTAButtonLayout = this.mo;
        if (cTAButtonLayout != null) {
            cTAButtonLayout.initSetting(this.m, this.n, true, new m.o() { // from class: com.thinkup.basead.ui.SplashEndCardView.5
                @Override // com.thinkup.basead.ui.om.m.o
                public final void o(int i, int i2) {
                    BaseEndCardView.o oVar2 = SplashEndCardView.this.mListener;
                    if (oVar2 != null) {
                        oVar2.o(i2);
                    }
                }
            });
        }
        if (TextUtils.isEmpty(this.m.om0())) {
            this.on.setVisibility(8);
        } else {
            this.on.setVisibility(0);
            this.on.setText(this.m.om0());
        }
        if (TextUtils.isEmpty(this.m.omo())) {
            this.m0.setVisibility(8);
        } else {
            this.m0.setVisibility(0);
            this.m0.setText(this.m.omo());
        }
        if (com.thinkup.basead.m.oo.o(this.n)) {
            this.mn.setVisibility(0);
            this.mn.setShakeSetting(this.n.nn, this.m.moo());
            if (this.o0.m0m() != 1 && !this.m.n()) {
                this.mn.setOnClickListener(this.nn);
            }
            this.mn.setOnShakeListener(new BaseShakeView.o() { // from class: com.thinkup.basead.ui.SplashEndCardView.6
                @Override // com.thinkup.basead.ui.BaseShakeView.o
                public final boolean o() {
                    BaseEndCardView.o oVar2;
                    if (!com.thinkup.basead.ui.om.m.o(SplashEndCardView.this.nm, SplashEndCardView.this.n) || (oVar2 = SplashEndCardView.this.mListener) == null) {
                        return false;
                    }
                    oVar2.o(9);
                    return true;
                }
            }, this.o0);
        } else {
            this.mn.setVisibility(8);
        }
        this.nm = j;
    }

    @Override // com.thinkup.basead.ui.BaseEndCardView
    public final void o() {
    }

    public void onCountDownTick(long j) {
        TextView textView = this.mm;
        if (textView != null) {
            textView.setText((j / 1000) + "s | " + this.oo);
        }
    }
}
