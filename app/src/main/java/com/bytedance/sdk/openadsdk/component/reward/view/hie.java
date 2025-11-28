package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jq.ckl;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hie {
    private final Activity bh;
    private boolean dgx;
    com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh fxn;

    @NonNull
    private com.bytedance.sdk.openadsdk.component.reward.fxn.fxn hie;
    private hm jq;
    Handler kg;

    /* renamed from: sg */
    private final jz f20097sg;
    private final String tw;
    boolean gff = false;
    boolean hm = false;
    boolean rb = false;

    public hie(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.hie = fxnVar;
        this.bh = fxnVar.zk;
        this.f20097sg = fxnVar.kg;
        this.tw = fxnVar.rb;
    }

    public void bh() {
        if (this.dgx) {
            return;
        }
        this.dgx = true;
        hm hmVar = this.jq;
        if (hmVar != null) {
            hmVar.mvp();
        }
        Handler handler = this.kg;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void ckl() {
        if (jz.rb(this.f20097sg) && this.f20097sg.mcr() == 3 && this.f20097sg.fa() == 0) {
            try {
                if (this.f20097sg.hyg() == 1) {
                    int iKg = wc.kg(rmu.fxn(), 90.0f);
                    FrameLayout frameLayout = (FrameLayout) this.jq.getBackupContainerBackgroundView();
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams.bottomMargin = iKg;
                        frameLayout.setLayoutParams(layoutParams);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public int dgx() {
        hm hmVar = this.jq;
        if (hmVar != null) {
            return hmVar.getDynamicShowType();
        }
        return 0;
    }

    public void fxn(AdSlot adSlot, dx dxVar) {
        if (this.rb) {
            return;
        }
        this.rb = true;
        hm hmVar = new hm(this.hie, adSlot, this.tw);
        this.jq = hmVar;
        dxVar.fxn(hmVar, hmVar.getVideoFrameLayout());
    }

    public boolean gff() {
        return this.gff;
    }

    public boolean hie() {
        hm hmVar = this.jq;
        return hmVar != null && hmVar.jz();
    }

    public boolean hm() {
        return this.hm;
    }

    public boolean jq() {
        hm hmVar = this.jq;
        if (hmVar == null) {
            return false;
        }
        return hmVar.ums();
    }

    public FrameLayout kg() {
        hm hmVar = this.jq;
        if (hmVar == null) {
            return null;
        }
        FrameLayout videoFrameLayout = hmVar.getVideoFrameLayout();
        if (this.jq.ums()) {
            ckl();
        }
        return videoFrameLayout;
    }

    public boolean mvp() {
        hm hmVar = this.jq;
        if (hmVar != null) {
            return hmVar.zn instanceof com.bytedance.sdk.component.adexpress.rb.fxn;
        }
        return false;
    }

    public Handler rb() {
        if (this.kg == null) {
            this.kg = new Handler(Looper.getMainLooper());
        }
        return this.kg;
    }

    public void rlu() {
        hm hmVar = this.jq;
        if (hmVar == null) {
            return;
        }
        hmVar.je();
    }

    public void sg() {
        hm hmVar = this.jq;
        if (hmVar != null) {
            hmVar.hie();
        }
    }

    public void tw() {
        hm hmVar = this.jq;
        if (hmVar != null) {
            hmVar.dgx();
        }
    }

    public void zu() {
        hm hmVar = this.jq;
        if (hmVar == null) {
            return;
        }
        hmVar.ud();
        this.jq.hie();
    }

    public hm fxn() {
        return this.jq;
    }

    public void kg(boolean z) {
        this.hm = z;
    }

    private com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh kg(jz jzVar) {
        if (jzVar.lu() == 4) {
            return com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(this.bh, this.tw);
        }
        return null;
    }

    public void fxn(boolean z) {
        this.gff = z;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.jq.jq jqVar, com.bytedance.sdk.openadsdk.core.jq.tw twVar) {
        jz jzVar;
        if (this.jq == null || (jzVar = this.f20097sg) == null) {
            return;
        }
        this.fxn = kg(jzVar);
        jqVar.fxn(this.jq);
        jqVar.fxn(this.fxn);
        this.jq.setClickListener(jqVar);
        twVar.fxn((View) this.jq);
        twVar.fxn(this.fxn);
        this.jq.setClickCreativeListener(twVar);
    }

    public void fxn(ckl cklVar) {
        hm hmVar = this.jq;
        if (hmVar == null) {
            return;
        }
        hmVar.setExpressVideoListenerProxy(cklVar);
    }

    public void fxn(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        hm hmVar = this.jq;
        if (hmVar == null) {
            return;
        }
        hmVar.setExpressInteractionListener(pAGExpressAdWrapperListener);
    }

    public JSONObject fxn(JSONObject jSONObject) {
        hm hmVar = this.jq;
        if (hmVar != null) {
            return hmVar.fxn(jSONObject, this.hie.kg);
        }
        return null;
    }

    public void fxn(int i, boolean z) {
        hm hmVar = this.jq;
        if (hmVar != null) {
            hmVar.fxn(i, z, false);
        }
    }

    public void fxn(int i, String str) throws JSONException {
        hm hmVar = this.jq;
        if (hmVar != null) {
            hmVar.kg(i, str);
        }
    }

    public void fxn(jz jzVar) {
        hm hmVar = this.jq;
        if (hmVar != null) {
            hmVar.fxn(jzVar, jzVar.rrd(), jzVar.rb(), this.hie.pjf, !r1.bfa);
        }
    }

    public void fxn(@NonNull com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.hie = fxnVar;
    }
}
