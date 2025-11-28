package com.bytedance.adsdk.ugeno.jq.rb;

import android.content.Context;
import android.graphics.Color;
import com.bytedance.adsdk.ugeno.kg.gff;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class kg extends gff<fxn> {
    private static final int cj = Color.parseColor("#FFC642");
    private static final int op = Color.parseColor("#e3e3e4");
    private int bmc;
    private int fxn;
    private float jt;
    private float oox;
    private float vkm;

    public kg(Context context) {
        super(context);
        this.fxn = cj;
        this.bmc = op;
        this.vkm = 4.0f;
        this.oox = 20.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    /* renamed from: gff, reason: merged with bridge method [inline-methods] */
    public fxn fxn() {
        fxn fxnVar = new fxn(this.kg);
        fxnVar.fxn(this);
        return fxnVar;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException {
        super.kg();
        if (ci()) {
            ((fxn) this.rb).fxn(this.vkm, this.fxn, this.bmc, this.oox, (int) this.jt);
        } else {
            ((fxn) this.rb).fxn(this.vkm, this.fxn, this.bmc, this.oox, 5);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(String str, String str2) {
        super.fxn(str, str2);
        str.getClass();
        switch (str) {
            case "highLightColor":
            case "highlightColor":
                this.fxn = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2);
                break;
            case "lowLightColor":
            case "lowlightColor":
                this.bmc = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2, op);
                break;
            case "gap":
                this.jt = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case "size":
                this.oox = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 20.0f);
                break;
            case "score":
                this.vkm = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 4.0f);
                break;
        }
    }
}
