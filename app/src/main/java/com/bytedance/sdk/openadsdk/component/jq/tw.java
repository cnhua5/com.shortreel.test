package com.bytedance.sdk.openadsdk.component.jq;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class tw {
    private static boolean fxn;
    private static Drawable kg;
    private rmu gff;
    private TextView hm;

    public static Drawable gff() {
        return kg;
    }

    public void fxn(gff gffVar, jz jzVar, float f, float f2, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (gffVar != null) {
            this.gff = gffVar.getHostAppIcon();
            this.hm = gffVar.getHostAppName();
            View userInfo = gffVar.getUserInfo();
            if (gffVar instanceof hm) {
                rmu rmuVar = this.gff;
                if (rmuVar != null && (layoutParams2 = rmuVar.getLayoutParams()) != null) {
                    if (jzVar.hyg() == 1) {
                        int iKg = wc.kg(this.gff.getContext(), 40.0f);
                        layoutParams2.width = iKg;
                        layoutParams2.height = iKg;
                    } else {
                        int iKg2 = wc.kg(this.gff.getContext(), 30.0f);
                        layoutParams2.width = iKg2;
                        layoutParams2.height = iKg2;
                    }
                    this.gff.setLayoutParams(layoutParams2);
                }
                if (this.hm != null) {
                    if (jzVar.hyg() == 1) {
                        this.hm.setTextSize(30.0f);
                    } else {
                        this.hm.setTextSize(24.0f);
                    }
                }
                if (userInfo != null && (layoutParams = userInfo.getLayoutParams()) != null) {
                    if (jzVar.hyg() == 1) {
                        layoutParams.height = wc.kg(userInfo.getContext(), 107.0f);
                    } else {
                        layoutParams.height = wc.kg(userInfo.getContext(), 60.0f);
                    }
                    userInfo.setLayoutParams(layoutParams);
                }
            }
            if (userInfo != null) {
                userInfo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.jq.tw.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
        }
    }

    public void kg() {
        if (fxn) {
            return;
        }
        try {
            int iJq = jq.kg().jq();
            if (iJq != 0) {
                kg = com.bytedance.sdk.openadsdk.core.rmu.fxn().getResources().getDrawable(iJq);
            }
            fxn = true;
        } catch (Throwable unused) {
            fxn = true;
        }
    }

    public void fxn() {
        String strTw = jq.kg().tw();
        if (TextUtils.isEmpty(strTw)) {
            this.hm.setVisibility(8);
        } else {
            this.hm.setText(strTw);
        }
        kg();
        try {
            Drawable drawable = kg;
            if (drawable == null) {
                this.gff.setVisibility(8);
                return;
            }
            this.gff.setImageDrawable(drawable);
            if (this.hm.getVisibility() == 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.gff.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.gff.setLayoutParams(marginLayoutParams);
            }
        } catch (Throwable unused) {
            this.gff.setVisibility(8);
        }
    }
}
