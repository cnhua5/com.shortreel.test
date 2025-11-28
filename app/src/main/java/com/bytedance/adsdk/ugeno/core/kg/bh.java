package com.bytedance.adsdk.ugeno.core.kg;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.core.ckl;
import com.bytedance.adsdk.ugeno.core.rlu;
import com.bytedance.adsdk.ugeno.sg.jq;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class bh implements jq.fxn {
    private com.bytedance.adsdk.ugeno.kg.gff bh;
    private boolean fxn;
    private ckl gff;
    private Context hm;
    private int kg;
    private rlu rb;

    /* renamed from: sg, reason: collision with root package name */
    private Handler f19914sg = new jq(Looper.getMainLooper(), this);

    public bh(Context context, rlu rluVar, com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        this.hm = context;
        this.rb = rluVar;
        this.bh = gffVar;
    }

    public void fxn(ckl cklVar) {
        this.gff = cklVar;
    }

    public void fxn() {
        rlu rluVar = this.rb;
        if (rluVar == null) {
            return;
        }
        JSONObject jSONObjectGff = rluVar.gff();
        try {
            this.kg = Integer.parseInt(com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObjectGff.optString("interval", "8000"), this.bh.mvp()));
            this.fxn = jSONObjectGff.optBoolean("repeat");
            this.f19914sg.sendEmptyMessageDelayed(1001, this.kg);
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.sg.jq.fxn
    public void fxn(Message message) {
        if (message.what != 1001) {
            return;
        }
        ckl cklVar = this.gff;
        if (cklVar != null) {
            rlu rluVar = this.rb;
            com.bytedance.adsdk.ugeno.kg.gff gffVar = this.bh;
            cklVar.fxn(rluVar, gffVar, gffVar);
        }
        if (this.fxn) {
            this.f19914sg.sendEmptyMessageDelayed(1001, this.kg);
        } else {
            this.f19914sg.removeMessages(1001);
        }
    }
}
