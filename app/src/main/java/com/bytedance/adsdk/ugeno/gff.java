package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.adjust.sdk.Constants;
import com.bytedance.adsdk.ugeno.core.mvp;
import com.bytedance.adsdk.ugeno.sg.tw;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
/* loaded from: classes3.dex */
public class gff extends com.bytedance.adsdk.ugeno.kg.fxn<com.bytedance.adsdk.ugeno.bh.kg> {
    private String bmc;
    private float cj;
    private float gb;
    private float iqs;
    private int jch;
    private com.bytedance.adsdk.ugeno.kg.gff jg;
    private float jt;
    private float lu;
    private float on;
    private boolean oox;
    private String op;
    private JSONArray opx;
    private int qx;
    private boolean vkm;
    private boolean zc;

    public gff(Context context) {
        super(context);
        this.vkm = true;
        this.oox = true;
        this.jt = 0.0f;
        this.cj = 2000.0f;
        this.op = Constants.NORMAL;
        this.zc = true;
        this.qx = Color.parseColor("#666666");
        this.jch = Color.parseColor("#ffffff");
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(JSONObject jSONObject) {
    }

    @Override // com.bytedance.adsdk.ugeno.kg.fxn, com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException, Resources.NotFoundException {
        super.kg();
        JSONArray jSONArray = this.opx;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.bh.kg) this.rb).sg((int) this.on).tw((int) this.gb).jq((int) this.iqs).gff(this.zc).rb(this.jch).bh(this.qx).gff(this.op).hm(this.vkm).rb(this.lu).fxn(this.oox).hm((int) this.cj).gff(this.zc);
        for (int i = 0; i < this.opx.length(); i++) {
            mvp mvpVar = new mvp(this.kg);
            mvpVar.fxn(this.yx);
            com.bytedance.adsdk.ugeno.kg.gff<View> gffVarKg = mvpVar.kg(this.jg.ax(), (com.bytedance.adsdk.ugeno.kg.gff<View>) null);
            mvpVar.kg(this.opx.optJSONObject(i));
            ((com.bytedance.adsdk.ugeno.bh.kg) this.rb).fxn((com.bytedance.adsdk.ugeno.bh.kg) gffVarKg);
        }
        if (this.oox) {
            ((com.bytedance.adsdk.ugeno.bh.kg) this.rb).gff();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public View fxn() {
        com.bytedance.adsdk.ugeno.bh.kg kgVar = new com.bytedance.adsdk.ugeno.bh.kg(this.kg);
        this.rb = kgVar;
        kgVar.fxn((hm) this);
        return this.rb;
    }

    public void fxn(com.bytedance.adsdk.ugeno.bh.gff gffVar) {
        T t = this.rb;
        if (t != 0) {
            ((com.bytedance.adsdk.ugeno.bh.kg) t).setOnPageChangeListener(gffVar);
        }
    }

    public void fxn(int i) {
        T t = this.rb;
        if (t != 0) {
            ((com.bytedance.adsdk.ugeno.bh.kg) t).rlu(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.fxn
    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        this.jg = gffVar;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(String str, String str2) {
        super.fxn(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "delayStart":
                this.jt = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case "indicatorColor":
                this.qx = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2);
                break;
            case "nextMargin":
                this.iqs = tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f));
                break;
            case "effect":
                this.op = str2;
                break;
            case "direction":
                this.bmc = str2;
                break;
            case "indicator":
                this.zc = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, true);
                break;
            case "previousMargin":
                this.gb = tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f));
                break;
            case "loop":
                this.vkm = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, true);
                break;
            case "speed":
                this.cj = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 500.0f);
                break;
            case "pageCount":
                this.lu = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 1.0f);
                break;
            case "pageMargin":
                this.on = tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.jch = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2);
                break;
            case "autoplay":
                this.oox = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, true);
                break;
            case "dataList":
                this.opx = com.bytedance.adsdk.ugeno.sg.kg.fxn(str2, (JSONArray) null);
                break;
        }
    }
}
