package com.bytedance.sdk.openadsdk.core.dgx.hm;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.ckl;
import com.bytedance.adsdk.ugeno.core.mvp;
import com.bytedance.adsdk.ugeno.core.rlu;
import com.bytedance.adsdk.ugeno.core.xdg;
import com.bytedance.adsdk.ugeno.hm.bh;
import com.bytedance.adsdk.ugeno.kg.gff;
import com.bytedance.sdk.openadsdk.core.dgx.sg.hm;
import com.bytedance.sdk.openadsdk.utils.yws;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn implements ckl, xdg {
    private final Context fxn;
    private InterfaceC0182fxn gff;
    private xdg hm;
    private gff<View> kg;

    /* renamed from: com.bytedance.sdk.openadsdk.core.dgx.hm.fxn$fxn, reason: collision with other inner class name */
    public interface InterfaceC0182fxn {
        void fxn(rlu rluVar);
    }

    public fxn(Context context) {
        this.fxn = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(JSONObject jSONObject, JSONObject jSONObject2, hm hmVar) throws JSONException {
        try {
            mvp mvpVar = new mvp(this.fxn);
            gff<View> gffVarFxn = mvpVar.fxn(jSONObject);
            this.kg = gffVarFxn;
            if (gffVarFxn == null) {
                if (hmVar != null) {
                    hmVar.fxn(3000, "ugen render fail");
                    return;
                }
                return;
            }
            View viewDgx = gffVarFxn.dgx();
            if (viewDgx != null) {
                viewDgx.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.dgx.hm.fxn.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
            mvpVar.fxn((ckl) this);
            mvpVar.fxn((xdg) this);
            if (jSONObject2 != null) {
                try {
                    jSONObject2.put("language", com.bytedance.sdk.openadsdk.core.mvp.kg());
                    jSONObject2.put("os", "Android");
                } catch (JSONException unused) {
                }
            }
            mvpVar.kg(jSONObject2);
            if (hmVar != null) {
                hmVar.fxn(this.kg);
            }
        } catch (Exception e) {
            if (hmVar != null) {
                hmVar.fxn(3000, "ugen render fail exception is" + e.getMessage());
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.ckl
    public void fxn(gff gffVar, String str, bh.fxn fxnVar) {
    }

    public void fxn(final JSONObject jSONObject, final JSONObject jSONObject2, final hm hmVar) throws JSONException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            kg(jSONObject, jSONObject2, hmVar);
        } else {
            yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgx.hm.fxn.1
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    fxn.this.kg(jSONObject, jSONObject2, hmVar);
                }
            });
        }
    }

    public void fxn(InterfaceC0182fxn interfaceC0182fxn) {
        this.gff = interfaceC0182fxn;
    }

    public void fxn(xdg xdgVar) {
        this.hm = xdgVar;
    }

    @Override // com.bytedance.adsdk.ugeno.core.ckl
    public void fxn(rlu rluVar, ckl.kg kgVar, ckl.fxn fxnVar) {
        InterfaceC0182fxn interfaceC0182fxn;
        if (rluVar == null) {
            return;
        }
        if ((rluVar.kg() == 1 || rluVar.kg() == 4) && (interfaceC0182fxn = this.gff) != null) {
            interfaceC0182fxn.fxn(rluVar);
        }
        if (kgVar == null || rluVar.hm() == null) {
            return;
        }
        kgVar.fxn(rluVar.hm());
    }

    @Override // com.bytedance.adsdk.ugeno.core.xdg
    public void fxn(gff gffVar, MotionEvent motionEvent) {
        xdg xdgVar = this.hm;
        if (xdgVar != null) {
            xdgVar.fxn(gffVar, motionEvent);
        }
    }
}
