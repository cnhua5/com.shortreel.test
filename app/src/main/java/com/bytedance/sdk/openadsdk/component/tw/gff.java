package com.bytedance.sdk.openadsdk.component.tw;

import android.content.Context;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.gff.fxn;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.hm.rb.kg.ckl;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class gff implements fxn.InterfaceC0189fxn {
    private Context fxn;
    private jz gff;
    private kg hm;
    private FrameLayout kg;
    private boolean rb = false;

    public gff(Context context) {
        this.fxn = context.getApplicationContext();
    }

    public boolean bh() {
        kg kgVar = this.hm;
        return (kgVar == null || kgVar.dgx() == null || !this.hm.dgx().sg()) ? false : true;
    }

    public long ckl() {
        kg kgVar = this.hm;
        if (kgVar != null) {
            return kgVar.jq() + this.hm.sg();
        }
        return 0L;
    }

    public void dgx() throws JSONException {
        kg kgVar = this.hm;
        if (kgVar != null) {
            kgVar.gff();
        }
    }

    public void fxn(FrameLayout frameLayout, jz jzVar) {
        this.kg = frameLayout;
        this.gff = jzVar;
        this.hm = new kg(this.fxn, frameLayout, jzVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.gff.fxn.InterfaceC0189fxn
    public long getVideoProgress() {
        return rlu();
    }

    public boolean gff() {
        return this.rb;
    }

    public void hie() {
        kg kgVar = this.hm;
        if (kgVar == null) {
            return;
        }
        kgVar.hm();
        this.hm = null;
    }

    public boolean hm() {
        kg kgVar = this.hm;
        return (kgVar == null || kgVar.dgx() == null || !this.hm.dgx().kg()) ? false : true;
    }

    public void jq() {
        try {
            if (bh()) {
                dgx();
            }
        } catch (Throwable th) {
            dx.gff("TTAppOpenVideoManager", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public kg kg() {
        return this.hm;
    }

    public void mvp() {
        kg kgVar = this.hm;
        if (kgVar == null) {
            return;
        }
        this.fxn = null;
        kgVar.hm();
        this.hm = null;
    }

    public boolean rb() {
        kg kgVar = this.hm;
        return (kgVar == null || kgVar.dgx() == null || !this.hm.dgx().bh()) ? false : true;
    }

    public long rlu() {
        kg kgVar = this.hm;
        if (kgVar != null) {
            return kgVar.bh();
        }
        return 0L;
    }

    public boolean sg() {
        kg kgVar = this.hm;
        return kgVar != null && kgVar.zu();
    }

    public void tw() {
        try {
            if (rb()) {
                this.hm.kg();
            }
        } catch (Throwable th) {
            dx.gff("TTAppOpenVideoManager", "open_ad", "AppOpenVideoManager onPause throw Exception :" + th.getMessage());
        }
    }

    public long zu() {
        kg kgVar = this.hm;
        if (kgVar != null) {
            return kgVar.sg();
        }
        return 0L;
    }

    public boolean fxn() {
        com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(CacheDirFactory.getICacheDir(0).kg(), this.gff);
        kgVarFxn.kg(this.gff.gq());
        kgVarFxn.kg(this.kg.getWidth());
        kgVarFxn.gff(this.kg.getHeight());
        kgVarFxn.gff(this.gff.yup());
        kgVarFxn.fxn(0L);
        kgVarFxn.fxn(true);
        return this.hm.fxn(kgVarFxn);
    }

    public void fxn(boolean z) {
        this.rb = z;
    }

    public void fxn(gff.fxn fxnVar) {
        kg kgVar = this.hm;
        if (kgVar != null) {
            kgVar.fxn(fxnVar);
        }
    }

    public boolean fxn(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.fxn fxnVar, jz jzVar) {
        fxn(frameLayout, jzVar);
        fxn(fxnVar);
        try {
            return fxn();
        } catch (Throwable th) {
            dx.gff("TTAppOpenVideoManager", "open_ad", "ttAppOpenAd playVideo error: " + th.getMessage());
            return false;
        }
    }

    public boolean fxn(float f) {
        try {
            kg kgVar = this.hm;
            if (kgVar != null) {
                return kgVar.fxn(f);
            }
            return false;
        } catch (Throwable th) {
            dx.gff("TTAppOpenVideoManager", "open_ad", "setPlaybackSpeed error: " + th.getMessage());
            return false;
        }
    }

    public void fxn(int i) {
        if (this.hm != null) {
            ckl.fxn fxnVar = new ckl.fxn();
            fxnVar.kg(rlu());
            fxnVar.hm(ckl());
            fxnVar.gff(zu());
            fxnVar.gff(i);
            fxnVar.hm(this.hm.tw());
            fxnVar.fxn(this.hm.rmu());
            this.hm.fxn(fxnVar);
        }
    }
}
