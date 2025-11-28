package com.bytedance.sdk.openadsdk.core.dgx.jq;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.ckl;
import com.bytedance.adsdk.ugeno.core.dgx;
import com.bytedance.adsdk.ugeno.core.mvp;
import com.bytedance.adsdk.ugeno.core.rlu;
import com.bytedance.adsdk.ugeno.core.xdg;
import com.bytedance.adsdk.ugeno.hm.bh;
import com.bytedance.adsdk.ugeno.kg.gff;
import com.bytedance.sdk.openadsdk.core.dgx.sg.hm;
import com.bytedance.sdk.openadsdk.utils.yws;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn implements ckl, xdg {
    private Context fxn;
    private gff gff;
    private mvp kg;

    public fxn(Context context) {
        this.fxn = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, hm hmVar) {
        this.kg = new mvp(this.fxn);
        fxn();
        this.kg.fxn((ckl) this);
        this.kg.fxn((xdg) this);
        if (jSONObject == null || jSONObject2 == null) {
            if (hmVar != null) {
                hmVar.fxn(133, "template or data is null");
                return;
            }
            return;
        }
        try {
            gff<View> gffVarFxn = this.kg.fxn(jSONObject, jSONObject2, jSONObject3);
            this.gff = gffVarFxn;
            if (gffVarFxn != null) {
                hmVar.fxn(gffVarFxn);
            } else if (hmVar != null) {
                hmVar.fxn(3000, "ugen render fail");
            }
        } catch (NoClassDefFoundError unused) {
            if (hmVar != null) {
                hmVar.fxn(138, "ugen render yoga error");
            }
        } catch (UnsatisfiedLinkError unused2) {
            if (hmVar != null) {
                hmVar.fxn(139, "ugen render yoga error");
            }
        } catch (Throwable unused3) {
            if (hmVar != null) {
                hmVar.fxn(138, "ugen render error");
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.ckl
    public void fxn(rlu rluVar, ckl.kg kgVar, ckl.fxn fxnVar) {
    }

    @Override // com.bytedance.adsdk.ugeno.core.xdg
    public void fxn(gff gffVar, MotionEvent motionEvent) {
    }

    @Override // com.bytedance.adsdk.ugeno.core.ckl
    public void fxn(gff gffVar, String str, bh.fxn fxnVar) {
    }

    public void fxn(final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final hm hmVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            kg(jSONObject, jSONObject2, jSONObject3, hmVar);
        } else {
            yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgx.jq.fxn.1
                @Override // java.lang.Runnable
                public void run() {
                    fxn.this.kg(jSONObject, jSONObject2, jSONObject3, hmVar);
                }
            });
        }
    }

    private void fxn() {
        dgx dgxVar = new dgx();
        dgxVar.fxn(this.fxn);
        this.kg.fxn("page", dgxVar);
    }
}
