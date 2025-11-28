package com.thinkup.basead.m.o0;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.component.CTAButtonLayout;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public final class o {
    ImageView m;
    boolean m0;
    int mm;
    int mo;
    View n;
    CTAButtonLayout o;
    View o0;
    ValueAnimator om;
    boolean on;
    Context oo;

    public o(final Context context) {
        this.oo = context;
        this.n = LayoutInflater.from(context).inflate(o0o.o(context, "myoffer_letter_top_layout", "layout"), (ViewGroup) null);
        View view = new View(context);
        this.o0 = view;
        view.setBackgroundResource(o0o.o(context, "myoffer_letter_bottom", mn.n));
        this.o = (CTAButtonLayout) this.n.findViewById(o0o.o(context, "myoffer_panel_cta_layout", "id"));
        this.m = (ImageView) this.n.findViewById(o0o.o(context, "myoffer_letter_icon", "id"));
        String strO = on.o().o(m.o0.n);
        String strO2 = on.o().o(m.o0.o0);
        if (!TextUtils.isEmpty(strO)) {
            com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO), new m.o() { // from class: com.thinkup.basead.m.o0.o.1
                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    Context context2;
                    View viewFindViewById;
                    View view2 = o.this.n;
                    if (view2 == null || (context2 = context) == null || (viewFindViewById = view2.findViewById(o0o.o(context2, "myoffer_letter_top", "id"))) == null) {
                        return;
                    }
                    viewFindViewById.setBackground(new BitmapDrawable(context.getResources(), bitmap));
                }
            });
        }
        if (TextUtils.isEmpty(strO2)) {
            return;
        }
        com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO2), new m.o() { // from class: com.thinkup.basead.m.o0.o.2
            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str, String str2) {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str, Bitmap bitmap) {
                ImageView imageView = o.this.m;
                if (imageView == null || context == null) {
                    return;
                }
                imageView.setImageBitmap(bitmap);
            }
        });
    }

    public final int m() {
        return this.mm;
    }

    public final void n() {
        this.m0 = true;
        try {
            ValueAnimator valueAnimator = this.om;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.om.cancel();
        } catch (Throwable unused) {
        }
    }

    public final void o(RelativeLayout relativeLayout, int i) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(8, i);
        this.n.setLayoutParams(layoutParams);
        relativeLayout.addView(this.n, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(8, this.n.getId());
        layoutParams2.addRule(5, this.n.getId());
        layoutParams2.addRule(7, this.n.getId());
        relativeLayout.addView(this.o0, 0, layoutParams2);
    }

    public final View o0() {
        return this.o;
    }

    public final void o(ooo oooVar, oom oomVar, final m.o oVar) {
        if (!TextUtils.isEmpty(oooVar.m0m())) {
            this.o.initSetting(oooVar, oomVar, false, new m.o() { // from class: com.thinkup.basead.m.o0.o.3
                @Override // com.thinkup.basead.ui.om.m.o
                public final void o(int i, int i2) {
                    m.o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.o(i, i2);
                    }
                }
            });
            this.o.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.m.o0.o.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.o(1, 1);
                    }
                }
            });
            this.m.setVisibility(8);
            this.o.setVisibility(0);
        } else {
            this.o.setVisibility(8);
            this.m.setVisibility(0);
        }
        new com.thinkup.basead.ui.om.o(oooVar, oomVar).m(this.n);
    }

    public final void o(int i) {
        this.mo = (i * 111) / 300;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.n.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = this.mo;
        this.n.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.o0.getLayoutParams();
        layoutParams2.width = i;
        layoutParams2.height = (layoutParams.height * 200) / 111;
        this.o0.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.o.getLayoutParams();
        layoutParams3.height = (layoutParams.height * 48) / 126;
        layoutParams3.bottomMargin = (this.mo / 129) * 35;
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.m.getLayoutParams();
        int i2 = this.mo;
        layoutParams4.bottomMargin = (i2 / 129) * 35;
        this.mm = i2 / 3;
    }

    public final void o(final View view) {
        if (this.on || this.m0) {
            return;
        }
        this.on = true;
        view.postDelayed(new Runnable() { // from class: com.thinkup.basead.m.o0.o.5
            @Override // java.lang.Runnable
            public final void run() {
                o.this.om = ValueAnimator.ofFloat(0.0f, 720.0f);
                o.this.om.setDuration(2000L);
                o.this.om.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.basead.m.o0.o.5.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        double dSin = Math.sin(Math.toRadians(((Float) valueAnimator.getAnimatedValue()).floatValue())) * Math.pow(((valueAnimator.getDuration() * 2) - valueAnimator.getCurrentPlayTime()) / (valueAnimator.getDuration() * 2.0f), 2.0d);
                        view.setTranslationY(-((float) (o.this.mm * dSin)));
                    }
                });
                if (o.this.om.isStarted()) {
                    return;
                }
                o.this.om.start();
            }
        }, 2000L);
    }

    public final int o() {
        return this.mo;
    }
}
