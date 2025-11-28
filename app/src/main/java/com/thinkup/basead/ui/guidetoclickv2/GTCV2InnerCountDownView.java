package com.thinkup.basead.ui.guidetoclickv2;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.ooo.o0n;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: classes7.dex */
public class GTCV2InnerCountDownView extends RelativeLayout {
    TextView m;
    final long m0;
    private o mm;
    final long mo;
    TextView n;
    o0n o;
    TextView o0;
    ImageView om;
    ImageView on;
    ImageView oo;

    public interface o {
        void m();

        void o();
    }

    public GTCV2InnerCountDownView(Context context) {
        super(context);
        this.m0 = UnityAdsConstants.Timeout.INIT_TIMEOUT_MS;
        this.mo = 500L;
        o();
    }

    private void o() {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_g2c_inner_count_down_view", "layout"), this);
        this.oo = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_item_close_iv", "id"));
        this.om = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_item_gift_icon", "id"));
        this.on = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_item_ribbon", "id"));
        this.m = (TextView) findViewById(o0o.o(getContext(), "myoffer_g2c_ct_min", "id"));
        this.n = (TextView) findViewById(o0o.o(getContext(), "myoffer_g2c_ct_sec", "id"));
        this.o0 = (TextView) findViewById(o0o.o(getContext(), "myoffer_g2c_ct_cta", "id"));
        String strO = on.o().o(m.o0.on);
        if (!TextUtils.isEmpty(strO)) {
            com.thinkup.core.common.res.m.o(com.thinkup.core.common.n.o0n.m().on()).o(new oo(3, strO), new m.o() { // from class: com.thinkup.basead.ui.guidetoclickv2.GTCV2InnerCountDownView.1
                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    ImageView imageView = GTCV2InnerCountDownView.this.om;
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                }
            });
        }
        String strO2 = on.o().o(m.o0.m0);
        if (TextUtils.isEmpty(strO2)) {
            return;
        }
        com.thinkup.core.common.res.m.o(com.thinkup.core.common.n.o0n.m().on()).o(new oo(3, strO2), new m.o() { // from class: com.thinkup.basead.ui.guidetoclickv2.GTCV2InnerCountDownView.2
            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str, String str2) {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str, Bitmap bitmap) {
                ImageView imageView = GTCV2InnerCountDownView.this.on;
                if (imageView != null) {
                    imageView.setImageBitmap(bitmap);
                }
            }
        });
    }

    public void initSetting(final o oVar) throws Throwable {
        this.mm = oVar;
        o0n o0nVar = new o0n() { // from class: com.thinkup.basead.ui.guidetoclickv2.GTCV2InnerCountDownView.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
            }

            @Override // com.thinkup.core.common.ooo.o0n
            public final void o(long j) {
                long j2 = j / 1000;
                int i = (int) (j2 / 60);
                int i2 = (int) (j2 % 60);
                TextView textView = GTCV2InnerCountDownView.this.m;
                if (textView != null) {
                    textView.setText(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i)));
                }
                TextView textView2 = GTCV2InnerCountDownView.this.n;
                if (textView2 != null) {
                    textView2.setText(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i2)));
                }
            }

            @Override // com.thinkup.core.common.ooo.o0n
            public final void o() {
                o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.m();
                }
            }
        };
        this.o = o0nVar;
        o0nVar.m();
        setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.GTCV2InnerCountDownView.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
        this.o0.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.GTCV2InnerCountDownView.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.o();
                }
            }
        });
        this.oo.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.GTCV2InnerCountDownView.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.m();
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    public final void onPause() {
        o0n o0nVar = this.o;
        if (o0nVar != null) {
            o0nVar.o0();
        }
    }

    public final void onResume() throws Throwable {
        o0n o0nVar = this.o;
        if (o0nVar != null) {
            o0nVar.oo();
        }
    }

    public final void release() {
        o0n o0nVar = this.o;
        if (o0nVar != null) {
            o0nVar.n();
        }
    }

    public GTCV2InnerCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m0 = UnityAdsConstants.Timeout.INIT_TIMEOUT_MS;
        this.mo = 500L;
        o();
    }

    public GTCV2InnerCountDownView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m0 = UnityAdsConstants.Timeout.INIT_TIMEOUT_MS;
        this.mo = 500L;
        o();
    }
}
