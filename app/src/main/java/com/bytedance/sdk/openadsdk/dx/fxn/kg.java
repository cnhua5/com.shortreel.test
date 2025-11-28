package com.bytedance.sdk.openadsdk.dx.fxn;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.mvp.bh;
import com.bytedance.sdk.openadsdk.utils.wc;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class kg extends fxn {
    private String bh;
    private bh gff;
    private final FrameLayout hm;
    private volatile boolean kg;
    private FrameLayout rb;

    public kg(Context context, jz jzVar, int i, boolean z, FrameLayout frameLayout, String str) {
        super(context, jzVar, i, z, frameLayout);
        this.hm = frameLayout;
        this.bh = str;
        kg(false);
        int iGff = wc.gff(context);
        int iRb = wc.rb(context);
        if (i == 1) {
            if (iGff <= iRb) {
                this.fxn.layout(0, 0, iGff, iRb);
                return;
            }
        } else {
            if (i != 2) {
                return;
            }
            if (iGff > iRb) {
                this.fxn.layout(0, 0, iGff, iRb);
                return;
            }
        }
        this.fxn.layout(0, 0, iRb, iGff);
    }

    public String jq() {
        return this.bh;
    }

    public void tw() {
        super.fxn(true, new bh() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.kg.1
            @Override // com.bytedance.sdk.openadsdk.mvp.bh
            public void fxn() {
                if (kg.this.gff != null) {
                    kg.this.gff.fxn();
                } else {
                    kg.this.kg = true;
                }
            }
        });
    }

    public void fxn(FrameLayout frameLayout, bh bhVar) {
        this.rb = frameLayout;
        frameLayout.addView(this.hm);
        this.gff = bhVar;
        if (this.kg) {
            this.gff.fxn();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.dx.fxn.fxn
    public void fxn() throws JSONException {
        this.rb.setVisibility(0);
        super.fxn();
    }
}
