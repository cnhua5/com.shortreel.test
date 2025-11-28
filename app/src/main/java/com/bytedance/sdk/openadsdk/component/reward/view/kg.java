package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* loaded from: classes4.dex */
public class kg extends com.bytedance.sdk.openadsdk.core.bh.gff {
    private com.bytedance.sdk.openadsdk.activity.tw bh;
    private final boolean fxn;
    private com.bytedance.sdk.openadsdk.core.bh.gff gff;
    private float hm;
    private final boolean kg;
    private float rb;

    /* renamed from: sg, reason: collision with root package name */
    private boolean f20099sg;

    public kg(@NonNull Context context, boolean z, boolean z2, final int i) {
        super(context);
        this.fxn = z;
        this.kg = z2;
        if (z) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.kg.2
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i);
                }
            });
            setClipToOutline(true);
            return;
        }
        this.gff = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.gff, layoutParams);
        this.gff.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.kg.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i);
            }
        });
        this.gff.setClipToOutline(true);
    }

    public void fxn(jq jqVar, FrameLayout.LayoutParams layoutParams) {
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = this.gff;
        if (gffVar != null) {
            gffVar.addView(jqVar, layoutParams);
        } else {
            addView(jqVar, layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        com.bytedance.sdk.openadsdk.activity.tw twVar;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVarKe;
        super.onAttachedToWindow();
        if (this.f20099sg || (twVar = this.bh) == null || (fxnVarKe = twVar.ke()) == null) {
            return;
        }
        fxnVarKe.ggo.kg(true);
        this.f20099sg = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.bytedance.sdk.openadsdk.activity.tw twVar;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVarKe;
        super.onDetachedFromWindow();
        if (!this.f20099sg || (twVar = this.bh) == null || (fxnVarKe = twVar.ke()) == null) {
            return;
        }
        fxnVarKe.ggo.kg(false);
        this.f20099sg = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.bh.gff, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.kg) {
            float f = this.hm;
            if (f > 0.0f) {
                int iMax = Math.max(0, (size - ((int) (size2 * f))) / 2);
                setPadding(iMax, 0, iMax, 0);
            } else {
                float f2 = this.rb;
                if (f2 > 0.0f) {
                    int iMax2 = Math.max(0, (size - ((int) (size * f2))) / 2);
                    setPadding(iMax2, 0, iMax2, 0);
                }
            }
        } else if (this.fxn) {
            float f3 = this.hm;
            if (f3 > 0.0f) {
                i2 = View.MeasureSpec.makeMeasureSpec((int) (size / f3), 1073741824);
            } else {
                float f4 = this.rb;
                if (f4 > 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size2 * f4), 1073741824);
                }
            }
        } else {
            float f5 = this.hm;
            if (f5 > 0.0f) {
                int iMax3 = Math.max(0, (size - ((int) (size2 * f5))) / 2);
                setPadding(iMax3, 0, iMax3, 0);
            } else {
                float f6 = this.rb;
                if (f6 > 0.0f) {
                    int iMax4 = Math.max(0, (size - ((int) (size * f6))) / 2);
                    setPadding(iMax4, 0, iMax4, 0);
                }
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        com.bytedance.sdk.openadsdk.activity.tw twVar;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVarKe;
        super.onWindowFocusChanged(z);
        if (this.f20099sg == z || (twVar = this.bh) == null || (fxnVarKe = twVar.ke()) == null) {
            return;
        }
        fxnVarKe.ggo.kg(z);
    }

    public void setScene(com.bytedance.sdk.openadsdk.activity.tw twVar) {
        this.bh = twVar;
    }

    public void setWidthAndHeightRatio(float f) {
        this.hm = f;
    }

    public void setWidthOrHeightInParentRatio(float f) {
        this.rb = f;
    }

    public void fxn() {
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = this.gff;
        if (gffVar != null) {
            gffVar.removeAllViews();
        } else {
            removeAllViews();
        }
    }
}
