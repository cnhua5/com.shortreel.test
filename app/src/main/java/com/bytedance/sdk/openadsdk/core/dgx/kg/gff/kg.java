package com.bytedance.sdk.openadsdk.core.dgx.kg.gff;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.mvp;
import com.bytedance.adsdk.ugeno.hm;
import com.bytedance.adsdk.ugeno.kg.gff;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg extends com.bytedance.adsdk.ugeno.kg.fxn<fxn> {
    private int bmc;
    private int oox;
    private JSONArray vkm;

    public kg(Context context) {
        super(context);
        this.bmc = 0;
        this.oox = 0;
    }

    private void gff() {
        List<gff<View>> list = ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn;
        if (list == null || list.isEmpty()) {
            return;
        }
        gff<View> gffVar = ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn.get(0);
        if (this.vkm == null) {
            return;
        }
        for (int i = 0; i < this.vkm.length(); i++) {
            mvp mvpVar = new mvp(this.kg);
            mvpVar.fxn(this.yx);
            try {
                JSONObject jSONObjectOptJSONObject = this.vkm.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.hm.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.hm.put("$item", jSONObjectOptJSONObject);
                    }
                    ((fxn) this.rb).fxn(mvpVar.fxn(gffVar.ax(), this.hm, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void hm() throws JSONException {
        for (int i = 0; i < ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn.size(); i++) {
            gff<View> gffVar = ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn.get(i);
            if (gffVar != null) {
                mvp mvpVar = new mvp(this.kg);
                mvpVar.fxn(this.yx);
                ((fxn) this.rb).fxn(mvpVar.fxn(gffVar.ax(), this.hm, (JSONObject) null));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T extends android.view.View, android.view.View] */
    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public View fxn() {
        try {
            fxn fxnVar = new fxn(this.kg);
            this.rb = fxnVar;
            fxnVar.fxn((hm) this);
        } catch (Throwable unused) {
            this.rb = new View(this.kg);
        }
        return this.rb;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.fxn, com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException {
        super.kg();
        T t = this.rb;
        if (t instanceof fxn) {
            ((fxn) t).setOrientation(this.bmc);
            ((fxn) this.rb).fxn(this);
            if (this.oox == 1) {
                hm();
            } else {
                gff();
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(String str, String str2) {
        super.fxn(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "driveMode":
                this.oox = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0);
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.bmc = 1;
                    break;
                } else {
                    this.bmc = 0;
                    break;
                }
            case "dataList":
                this.vkm = com.bytedance.adsdk.ugeno.sg.kg.fxn(str2, (JSONArray) null);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.fxn
    public void fxn(gff gffVar) {
        if (gffVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn.add(gffVar);
    }

    @Override // com.bytedance.adsdk.ugeno.kg.fxn
    public void fxn(gff gffVar, ViewGroup.LayoutParams layoutParams) {
        if (gffVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn.add(gffVar);
    }
}
