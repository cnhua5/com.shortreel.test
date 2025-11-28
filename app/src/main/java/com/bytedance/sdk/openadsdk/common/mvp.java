package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.ums;
import com.bytedance.sdk.openadsdk.utils.zn;

/* loaded from: classes4.dex */
public class mvp extends com.bytedance.sdk.openadsdk.core.bh.gff {
    private Runnable bh;
    protected dgx fxn;
    private int gff;
    private long hm;
    protected boolean kg;
    private Runnable rb;

    /* renamed from: sg, reason: collision with root package name */
    private boolean f20072sg;
    private int tw;

    public mvp(@NonNull Context context) {
        super(context);
        this.hm = 10L;
        this.kg = true;
        this.f20072sg = false;
        this.tw = 1;
        gff();
    }

    private void gff() {
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(int i) {
        dgx dgxVar = this.fxn;
        if (dgxVar != null) {
            dgxVar.fxn(i);
        }
        if (i == 100 && this.kg) {
            kg();
        }
    }

    public dgx getLoadingStyle() {
        return this.fxn;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gff(configuration.orientation);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.rb;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.rb = null;
        }
    }

    public void setOnlyLoading(boolean z) {
        this.f20072sg = z;
    }

    private void gff(int i) {
        if (this.tw != i) {
            this.tw = i;
        }
    }

    public void fxn(jz jzVar) {
        ums umsVarDx;
        if (jzVar != null && (umsVarDx = jzVar.dx()) != null) {
            this.hm = umsVarDx.fxn();
        }
        dgx dgxVar = new dgx(getContext());
        this.fxn = dgxVar;
        View viewFxn = dgxVar.fxn();
        if (viewFxn.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewFxn.getParent()).removeView(viewFxn);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        viewFxn.setLayoutParams(layoutParams);
        if (jzVar != null) {
            boolean zOn = jzVar.on();
            com.bytedance.sdk.openadsdk.core.widget.rmu rmuVarKg = this.fxn.kg();
            if (rmuVarKg != null) {
                if (!this.f20072sg && !zOn) {
                    com.bytedance.sdk.openadsdk.core.model.je jeVarIb = (jzVar.ib() == null || TextUtils.isEmpty(jzVar.ib().fxn())) ? null : jzVar.ib();
                    if (jeVarIb != null && !TextUtils.isEmpty(jeVarIb.fxn())) {
                        try {
                            com.bytedance.sdk.openadsdk.jq.hm.fxn(jeVarIb).gff(1).fxn(new com.bytedance.sdk.openadsdk.jq.kg(jzVar, jeVarIb.fxn(), new zn(rmuVarKg)));
                        } catch (Throwable unused) {
                        }
                    } else {
                        rmuVarKg.setVisibility(8);
                    }
                } else {
                    rmuVarKg.setVisibility(8);
                }
            }
            com.bytedance.sdk.openadsdk.core.bh.tw twVarGff = this.fxn.gff();
            if (twVarGff != null) {
                if (!this.f20072sg && !zOn) {
                    if (!TextUtils.isEmpty(jzVar.ta())) {
                        twVarGff.setText(jzVar.ta());
                    } else {
                        twVarGff.setVisibility(8);
                    }
                } else {
                    twVarGff.setText("Loading");
                }
            }
        }
        addView(viewFxn);
        gff(getResources().getConfiguration().orientation);
    }

    public void kg() {
        this.gff = 0;
        dgx dgxVar = this.fxn;
        if (dgxVar != null) {
            removeView(dgxVar.fxn);
            this.fxn.hm();
        }
        setVisibility(8);
        this.fxn = null;
        Runnable runnable = this.rb;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.bh;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        this.bh = null;
        this.rb = null;
    }

    public void fxn() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.mvp.1
            @Override // java.lang.Runnable
            public void run() {
                mvp mvpVar = mvp.this;
                if (mvpVar.fxn != null) {
                    mvpVar.setVisibility(0);
                }
            }
        });
        if (this.rb == null) {
            this.rb = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.mvp.2
                @Override // java.lang.Runnable
                public void run() {
                    mvp.this.kg();
                }
            };
        }
        postDelayed(this.rb, this.hm * 1000);
    }

    public void fxn(int i) {
        if (i == 100 || Math.abs(i - this.gff) >= 7) {
            this.gff = i;
            if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
                kg(this.gff);
                return;
            }
            if (this.bh == null) {
                this.bh = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.mvp.3
                    @Override // java.lang.Runnable
                    public void run() {
                        mvp mvpVar = mvp.this;
                        mvpVar.kg(mvpVar.gff);
                    }
                };
            }
            post(this.bh);
        }
    }
}
