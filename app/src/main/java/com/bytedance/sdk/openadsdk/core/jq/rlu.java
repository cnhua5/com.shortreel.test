package com.bytedance.sdk.openadsdk.core.jq;

import com.bytedance.sdk.openadsdk.utils.yws;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rlu implements com.bytedance.adsdk.ugeno.core.je, com.bytedance.sdk.component.adexpress.kg.jq {
    private boolean bh;
    private final com.bytedance.sdk.openadsdk.hm.hm.rb fxn;
    private final com.bytedance.sdk.openadsdk.core.model.jz gff;
    private final String hm;
    private final String kg;
    private long rb;

    public rlu(com.bytedance.sdk.openadsdk.hm.hm.rb rbVar, String str, com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str2, boolean z) {
        this.fxn = rbVar;
        this.kg = str;
        this.hm = str2;
        this.gff = jzVar;
        this.bh = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void bh(int i) {
        final String str;
        System.currentTimeMillis();
        if (i == 3) {
            this.fxn.sg("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.fxn.sg("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.fxn.fxn(true);
        yws.kg(new com.bytedance.sdk.component.tw.tw("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.jq.rlu.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.hm.gff.kg(rlu.this.gff, rlu.this.kg, str, (JSONObject) null);
            }
        }, 10);
    }

    public void dgx() {
        this.fxn.dgx();
        this.fxn.mvp();
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void gff(int i) {
        if (i == 3) {
            this.fxn.hm("dynamic_sub_analysis2_end");
        } else {
            this.fxn.hm("dynamic_sub_analysis_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void hie() {
        this.fxn.kg();
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void hm() {
        this.fxn.fxn();
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void jq() {
        this.fxn.ckl();
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void rb() {
        this.fxn.kg();
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void sg() {
        this.fxn.fxn(true);
        this.fxn.rlu();
        yws.kg(new com.bytedance.sdk.component.tw.tw("native_success") { // from class: com.bytedance.sdk.openadsdk.core.jq.rlu.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.hm.gff.kg(rlu.this.gff, rlu.this.kg, "dynamic_backup_render", (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void tw() {
        this.fxn.zu();
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void fxn(boolean z) {
        this.fxn.fxn(z ? 1 : 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void hm(int i) {
        if (i == 3) {
            this.fxn.hm("dynamic_sub_render2_start");
        } else {
            this.fxn.hm("dynamic_sub_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void kg(int i) {
        if (i == 3) {
            this.fxn.hm("dynamic_sub_analysis2_start");
        } else {
            this.fxn.hm("dynamic_sub_analysis_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void rb(int i) {
        if (i == 3) {
            this.fxn.hm("dynamic_sub_render2_end");
        } else {
            this.fxn.hm("dynamic_sub_render_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void fxn(int i, String str) throws JSONException {
        this.fxn.fxn(i, str);
        dgx.fxn("Web", i, str, this.kg, this.hm, this.gff);
    }

    @Override // com.bytedance.adsdk.ugeno.core.je
    public void gff() {
        this.fxn.rb("ugen_sub_render_start");
    }

    @Override // com.bytedance.adsdk.ugeno.core.je
    public void kg() {
        this.fxn.rb("ugen_sub_analysis_end");
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void fxn(int i) {
        this.rb = System.currentTimeMillis();
        if (i == 3) {
            this.fxn.gff("dynamic_render2_start");
        } else {
            this.fxn.gff("dynamic_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void bh() {
        this.fxn.gff();
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.jq
    public void fxn(int i, int i2, String str, boolean z) throws JSONException {
        if (!z) {
            this.fxn.fxn(true);
        }
        if (i == 3) {
            this.fxn.kg(i2, "dynamic_render2_error");
        } else {
            this.fxn.kg(i2, "dynamic_render_error");
        }
        dgx.fxn("NDR", i2, str, this.kg, this.hm, this.gff);
    }

    @Override // com.bytedance.adsdk.ugeno.core.je
    public void fxn() {
        this.fxn.fxn("ugen_render_start", this.bh);
        this.fxn.rb("ugen_sub_analysis_start");
    }

    @Override // com.bytedance.adsdk.ugeno.core.je
    public void fxn(com.bytedance.adsdk.ugeno.core.rmu rmuVar) throws JSONException {
        if (rmuVar.fxn() == 0) {
            this.fxn.rb("ugen_sub_render_end");
            this.fxn.bh("ugen_render_success");
        } else {
            this.fxn.gff(rmuVar.fxn(), "ugen_render_error");
            dgx.fxn("UGen", rmuVar.fxn(), rmuVar.kg(), this.kg, this.hm, this.gff);
        }
        this.fxn.fxn(true);
    }
}
