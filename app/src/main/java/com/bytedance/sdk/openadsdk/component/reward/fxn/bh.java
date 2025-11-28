package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.gff.kg;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.qhf;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class bh {

    @NonNull
    private fxn fxn;
    private boolean kg;

    public bh(fxn fxnVar) {
        this.fxn = fxnVar;
    }

    private void kg() {
        com.bytedance.sdk.openadsdk.activity.tw twVar;
        fxn fxnVar = this.fxn;
        Activity activity = fxnVar.zk;
        jz jzVar = fxnVar.kg;
        String str = fxnVar.rb;
        com.bytedance.sdk.openadsdk.core.jq.jq jqVar = new com.bytedance.sdk.openadsdk.core.jq.jq(activity, jzVar, str, qhf.fxn(str)) { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.bh.3
            @Override // com.bytedance.sdk.openadsdk.core.gff.kg, com.bytedance.sdk.openadsdk.core.gff.gff
            public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
                super.fxn(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        jqVar.fxn(new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.bh.4
            @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
            public void fxn(View view, int i) {
                bh.this.fxn.ei.swx();
            }
        });
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        fxn fxnVar2 = this.fxn;
        if (fxnVar2.bfa && (twVar = fxnVar2.gs) != null) {
            int i = twVar.dgx + 1;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
        }
        jqVar.fxn(map);
        fxn fxnVar3 = this.fxn;
        Activity activity2 = fxnVar3.zk;
        jz jzVar2 = fxnVar3.kg;
        String str2 = fxnVar3.rb;
        com.bytedance.sdk.openadsdk.core.jq.tw twVar2 = new com.bytedance.sdk.openadsdk.core.jq.tw(activity2, jzVar2, str2, qhf.fxn(str2)) { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.bh.5
            @Override // com.bytedance.sdk.openadsdk.core.gff.fxn, com.bytedance.sdk.openadsdk.core.gff.kg, com.bytedance.sdk.openadsdk.core.gff.gff
            public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
                HashMap map2 = new HashMap();
                map2.put("duration", Long.valueOf(bh.this.fxn.bx.mvp()));
                if (bh.this.fxn.gs != null) {
                    bh.this.fxn.gs.fxn(map2, f, f2);
                }
                fxn(map2);
                super.fxn(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        twVar2.fxn(new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.bh.6
            @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
            public void fxn(View view, int i2) {
                bh.this.fxn.ei.swx();
            }
        });
        HashMap map2 = new HashMap();
        map2.put("click_scence", 1);
        twVar2.fxn(map2);
        this.fxn.mve.fxn(jqVar, twVar2);
    }

    public void fxn(float[] fArr) {
        com.bytedance.sdk.openadsdk.component.reward.view.hie hieVar;
        this.kg = true;
        Arrays.toString(fArr);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(String.valueOf(this.fxn.kg.xs())).setExpressViewAcceptedSize(fArr[0], fArr[1]).build();
        fxn fxnVar = this.fxn;
        fxnVar.mve.fxn(adSlotBuild, fxnVar.qhf.ckl);
        fxn fxnVar2 = this.fxn;
        mvp mvpVar = fxnVar2.yws;
        if (mvpVar != null && (hieVar = fxnVar2.mve) != null) {
            mvpVar.fxn(hieVar.fxn());
        }
        this.fxn.mve.fxn(new com.bytedance.sdk.openadsdk.core.jq.ckl() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.bh.1
            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public void bh() {
                bh.this.fxn.ci.fxn(bh.this.fxn.afz);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public void fxn(boolean z, String str) {
                if (bh.this.fxn.pjf != z) {
                    bh.this.fxn.yws.fxn(str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public long gff() {
                return bh.this.fxn.bx.rlu();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public long hm() {
                return bh.this.fxn.bx.fxn();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public boolean kg(JSONObject jSONObject) {
                return com.bytedance.sdk.openadsdk.component.reward.fxn.fxn(bh.this.fxn);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public int rb() {
                if (bh.this.fxn.mve.gff()) {
                    return 4;
                }
                if (bh.this.fxn.mve.hm()) {
                    return 5;
                }
                if (bh.this.fxn.bx.hie()) {
                    return 1;
                }
                if (bh.this.fxn.bx.bh()) {
                    return 2;
                }
                bh.this.fxn.bx.jq();
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public void kg() {
                if (bh.this.fxn.qhf == null || bh.this.fxn.qhf.hie() == null) {
                    return;
                }
                bh.this.fxn.qhf.hie().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public void fxn() {
                bh.this.fxn.yws.hm();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public void fxn(String str, JSONObject jSONObject) {
                if (bh.this.fxn == null || bh.this.fxn.ei == null) {
                    return;
                }
                bh.this.fxn.ei.fxn(str, jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public void kg(int i) {
                bh.this.fxn.fsb = i;
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public boolean fxn(JSONObject jSONObject) {
                if (bh.this.fxn == null || bh.this.fxn.bx == null) {
                    return false;
                }
                return bh.this.fxn.bx.fxn(jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public void fxn(int i) {
                if (i != 1) {
                    if (i == 2) {
                        bh.this.fxn.bx.ils();
                        return;
                    }
                    if (i == 3) {
                        bh.this.fxn.bx.fxn(bh.this.fxn.ei);
                        return;
                    } else if (i == 4) {
                        bh.this.fxn.bx.je();
                        return;
                    } else if (i != 5) {
                        return;
                    }
                }
                if (bh.this.fxn.bx.bh() || bh.this.fxn.bx.jq()) {
                    return;
                }
                bh.this.fxn.ei.fxn(0L, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public void fxn(int i, String str) {
                bh.this.fxn.bx.fxn(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
            public void fxn(int i, com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
                bh.this.fxn.qhf.fxn(i, zuVar);
            }
        });
        this.fxn.mve.fxn(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.bh.2
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
                if (bh.this.fxn == null || bh.this.fxn.kg == null || !bh.this.fxn.kg.xa()) {
                    return;
                }
                bh.this.fxn.ei.swx();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i) {
                if (!bh.this.fxn.kg.obr()) {
                    bh.this.fxn.ils.fxn(true);
                    bh.this.fxn.ils.rb();
                }
                bh.this.fxn.mve.rb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.bh.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bh.this.fxn.afz.fxn(false, false, false, 90);
                    }
                });
                bh.this.fxn.qhf.rlu();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f, float f2) {
                dx dxVar;
                if (!bh.this.fxn.kg.obr()) {
                    if (bh.this.fxn.mve.jq()) {
                        bh.this.fxn.afz.fxn(true);
                        bh.this.fxn.bx.hm(false);
                    } else {
                        bh.this.fxn.bx.hm(true);
                    }
                    bh.this.fxn.qhf.fxn(8);
                    bh.this.fxn.ils.fxn(true);
                    bh.this.fxn.ils.rb();
                    if (bh.this.fxn.mve.jq()) {
                        bh.this.fxn.mve.kg().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        bh.this.fxn.afz.fxn(bh.this.fxn.qhf.bh());
                    } else if (bh.this.fxn.kg.zc() != null && bh.this.fxn.afz.fxn()) {
                        bh.this.fxn.kwc = true;
                    }
                }
                bh.this.fxn.afz.uhw();
                if (dx.gff(bh.this.fxn.kg) && (dxVar = bh.this.fxn.qhf.ckl) != null) {
                    dxVar.gff();
                }
                bh.this.fxn.qhf.rlu();
            }
        });
        kg();
        FrameLayout.LayoutParams layoutParams = (this.fxn.kg.obr() || com.bytedance.sdk.openadsdk.core.dgx.hm.fxn(this.fxn.kg.bfa()) || dx.gff(this.fxn.kg)) ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.fxn.qhf.bh().addView(this.fxn.mve.fxn(), layoutParams);
        if (!this.fxn.mve.jq()) {
            this.fxn.afz.fxn(false);
        }
        this.fxn.mve.zu();
    }

    public void fxn(jz jzVar) {
        com.bytedance.sdk.openadsdk.component.reward.view.hie hieVar = this.fxn.mve;
        if (hieVar != null) {
            com.bytedance.sdk.openadsdk.component.reward.view.hm hmVarFxn = hieVar.fxn();
            ViewParent parent = hmVarFxn.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(hmVarFxn);
            }
            this.fxn.qhf.bh().addView(hmVarFxn);
            if (!this.fxn.mve.jq()) {
                this.fxn.afz.fxn(false);
            }
            this.fxn.mve.fxn(jzVar);
            kg();
        }
    }

    public boolean fxn() {
        return this.kg;
    }

    public void fxn(@NonNull fxn fxnVar) {
        this.fxn = fxnVar;
    }
}
