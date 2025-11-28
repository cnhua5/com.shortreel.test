package com.bytedance.adsdk.ugeno.hm.hm;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.hm.rlu;

/* loaded from: classes3.dex */
public class jq extends gff {
    private rlu ckl;
    private float dgx;
    private float mvp;
    private boolean rlu;
    private com.bytedance.adsdk.ugeno.core.kg.fxn zu;

    public jq(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.hm.gff
    public boolean fxn(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.kg;
        if (gffVar != null && gffVar.kwc() && this.zu == null) {
            this.zu = new com.bytedance.adsdk.ugeno.core.kg.fxn();
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        rlu rluVar = this.ckl;
        return rluVar != null ? rluVar.fxn(this.kg, motionEvent, this.fxn, this) : fxn(this.kg, motionEvent);
    }

    public boolean fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.core.kg.fxn fxnVar = this.zu;
        if (fxnVar != null) {
            if (fxnVar.fxn(motionEvent)) {
                Log.d("GesThrough_UGTapEvent", "mockEvent，skip");
                return false;
            }
            this.zu.fxn(gffVar, motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.dgx = motionEvent.getRawX();
            this.mvp = motionEvent.getRawY();
        } else if (action != 1) {
            if (action == 2) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (Math.abs(rawX - this.dgx) >= 15.0f || Math.abs(rawY - this.mvp) >= 15.0f) {
                    this.rlu = true;
                }
            } else if (action == 3) {
                this.rlu = false;
            }
        } else {
            if (this.rlu) {
                this.rlu = false;
                this.dgx = 0.0f;
                this.mvp = 0.0f;
                if (this.zu != null) {
                    Log.d("GesThrough_UGTapEvent", "Non-tap event, need gesture through");
                    this.zu.fxn(gffVar);
                }
                return false;
            }
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            if (Math.abs(rawX2 - this.dgx) < 15.0f && Math.abs(rawY2 - this.mvp) < 15.0f) {
                Log.d("GesThrough_UGTapEvent", "Tap event, direct handling");
                com.bytedance.adsdk.ugeno.hm.dgx dgxVar = this.fxn;
                if (dgxVar != null) {
                    dgxVar.fxn(gffVar, this.bh, this.gff.kg());
                    this.dgx = 0.0f;
                    this.mvp = 0.0f;
                    return true;
                }
            } else {
                this.rlu = false;
                if (this.zu != null) {
                    Log.d("GesThrough_UGTapEvent", "Non-tap event, need gesture through");
                    this.zu.fxn(gffVar);
                }
            }
        }
        return true;
    }

    public void fxn(rlu rluVar) {
        this.ckl = rluVar;
    }
}
