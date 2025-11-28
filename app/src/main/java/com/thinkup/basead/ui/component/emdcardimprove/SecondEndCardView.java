package com.thinkup.basead.ui.component.emdcardimprove;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.basead.ui.ScanningAnimButton;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.core.common.ui.component.RoundImageView;

/* loaded from: classes7.dex */
public class SecondEndCardView extends RelativeLayout {
    RoundImageView m;
    ObjectAnimator m0;
    ImageView n;
    RelativeLayout o;
    TextView o0;
    ScanningAnimButton om;
    m.o on;
    TextView oo;

    public SecondEndCardView(Context context) {
        this(context, null);
    }

    public void addApkComplianceElements(boolean z) {
        RelativeLayout relativeLayout;
        View viewInflate = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_include_4_element", "layout"), (ViewGroup) null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        if (z || (relativeLayout = this.o) == null) {
            addView(viewInflate, layoutParams);
        } else {
            relativeLayout.addView(viewInflate, layoutParams);
        }
    }

    public void addCloseView(View view, ViewGroup.LayoutParams layoutParams) {
        RelativeLayout relativeLayout = this.o;
        if (relativeLayout != null) {
            relativeLayout.addView(view, layoutParams);
        } else {
            addView(view, layoutParams);
        }
    }

    public void m() {
        ScanningAnimButton scanningAnimButton = this.om;
        if (scanningAnimButton != null) {
            scanningAnimButton.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.o oVar = SecondEndCardView.this.on;
                    if (oVar != null) {
                        oVar.o(15, 36);
                    }
                }
            });
        }
        RelativeLayout relativeLayout = this.o;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.o oVar = SecondEndCardView.this.on;
                    if (oVar != null) {
                        oVar.o(15, 37);
                    }
                }
            });
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.o oVar = SecondEndCardView.this.on;
                if (oVar != null) {
                    oVar.o(15, 38);
                }
            }
        });
    }

    public int n() {
        return o0o.o(getContext(), "myoffer_endcard_improve_second_endcard", "layout");
    }

    public void o() {
        LayoutInflater.from(getContext()).inflate(n(), this);
        this.o = (RelativeLayout) findViewById(o0o.o(getContext(), "myoffer_second_ec_container", "id"));
        this.m = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_second_ec_ad_icon", "id"));
        this.n = (ImageView) findViewById(o0o.o(getContext(), "myoffer_second_ec_ad_poster", "id"));
        if (no.om(getContext()) == 2) {
            this.m.setRadiusInDip(18);
        } else {
            this.m.setRadiusInDip(24);
        }
        this.m.setNeedRadiu(true);
        this.o0 = (TextView) findViewById(o0o.o(getContext(), "myoffer_second_ec_ad_title", "id"));
        this.oo = (TextView) findViewById(o0o.o(getContext(), "myoffer_second_ec_ad_desc", "id"));
        this.om = (ScanningAnimButton) findViewById(o0o.o(getContext(), "myoffer_second_ec_cta", "id"));
        m();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.2f, 1.0f);
        this.m0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(500L);
        if (this.n != null) {
            String strO = on.o().o(m.o0.o00);
            if (TextUtils.isEmpty(strO)) {
                return;
            }
            com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO), new m.o() { // from class: com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView.1
                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    ImageView imageView = SecondEndCardView.this.n;
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ObjectAnimator objectAnimator = this.m0;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.m0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public void setAdDesc(String str) {
        if (this.oo == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.oo.setText(str);
    }

    public void setAdIcon(final String str) {
        if (this.m == null || TextUtils.isEmpty(str)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
        com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, str), layoutParams.width, layoutParams.height, new m.o() { // from class: com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView.5
            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str2, String str3) {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str2, Bitmap bitmap) {
                RoundImageView roundImageView;
                if (!TextUtils.equals(str2, str) || (roundImageView = SecondEndCardView.this.m) == null) {
                    return;
                }
                roundImageView.setImageBitmap(bitmap);
            }
        });
    }

    public void setAdPoster(final String str) {
        if (this.n == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, str), new m.o() { // from class: com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView.6
            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str2, String str3) {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str2, Bitmap bitmap) {
                ImageView imageView;
                if (!TextUtils.equals(str2, str) || (imageView = SecondEndCardView.this.n) == null) {
                    return;
                }
                imageView.setImageBitmap(bitmap);
            }
        });
    }

    public void setAdTitle(String str) {
        if (this.o0 == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.o0.setText(str);
    }

    public void setCTAText(String str) {
        if (this.om == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.om.setText(str);
    }

    public void setSecondECClickListener(m.o oVar) {
        this.on = oVar;
    }

    public SecondEndCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SecondEndCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o();
    }
}
