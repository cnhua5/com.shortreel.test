package com.bytedance.adsdk.ugeno.core.kg;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.core.ckl;
import com.bytedance.adsdk.ugeno.core.hie;
import com.bytedance.adsdk.ugeno.core.rlu;
import com.bytedance.adsdk.ugeno.sg.jq;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class kg implements jq.fxn {
    private Handler bh = new jq(Looper.getMainLooper(), this);
    private int fxn;
    private Context gff;
    private rlu hm;
    private ckl kg;
    private com.bytedance.adsdk.ugeno.kg.gff rb;

    public kg(Context context, rlu rluVar, com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        this.gff = context;
        this.hm = rluVar;
        this.rb = gffVar;
    }

    public void fxn(ckl cklVar) {
        this.kg = cklVar;
    }

    public void fxn() {
        rlu rluVar = this.hm;
        if (rluVar == null) {
            return;
        }
        try {
            int i = Integer.parseInt(com.bytedance.adsdk.ugeno.gff.kg.fxn(rluVar.gff().optString("delay"), this.rb.mvp()));
            this.fxn = i;
            this.bh.sendEmptyMessageDelayed(1001, i);
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.sg.jq.fxn
    public void fxn(Message message) {
        if (message.what != 1001) {
            return;
        }
        JSONObject jSONObjectGff = this.hm.gff();
        if (TextUtils.equals(jSONObjectGff.optString("type"), "onAnimation")) {
            String strOptString = jSONObjectGff.optString("nodeId");
            com.bytedance.adsdk.ugeno.kg.gff gffVar = this.rb;
            com.bytedance.adsdk.ugeno.kg.gff gffVarHm = gffVar.kg(gffVar).hm(strOptString);
            new hie(gffVarHm.dgx(), com.bytedance.adsdk.ugeno.core.fxn.fxn(jSONObjectGff.optJSONObject("animatorSet"), gffVarHm)).fxn();
        } else {
            ckl cklVar = this.kg;
            if (cklVar != null) {
                rlu rluVar = this.hm;
                com.bytedance.adsdk.ugeno.kg.gff gffVar2 = this.rb;
                cklVar.fxn(rluVar, gffVar2, gffVar2);
            }
        }
        this.bh.removeMessages(1001);
    }
}
