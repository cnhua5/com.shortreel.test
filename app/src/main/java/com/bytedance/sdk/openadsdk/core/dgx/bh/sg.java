package com.bytedance.sdk.openadsdk.core.dgx.bh;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.ckl;
import com.bytedance.adsdk.ugeno.core.dgx;
import com.bytedance.adsdk.ugeno.core.mvp;
import com.bytedance.adsdk.ugeno.core.xdg;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.rz;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class sg extends hm {
    private com.bytedance.adsdk.ugeno.kg.gff ke;
    private com.bytedance.sdk.openadsdk.core.widget.rb mve;
    private com.bytedance.adsdk.ugeno.kg.gff uhw;
    private boolean zn;

    public sg(Context context, jz jzVar, boolean z, fxn fxnVar, ViewGroup viewGroup) {
        super(context, jzVar, z, fxnVar, viewGroup);
        this.zn = false;
    }

    private boolean ckl() {
        jz jzVar = this.rb;
        return jzVar != null && jzVar.vkm() == 1;
    }

    private void mvp() {
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.uhw;
        if (gffVar != null) {
            gffVar.gff(8);
        }
        com.bytedance.adsdk.ugeno.kg.gff gffVar2 = this.ke;
        if (gffVar2 != null) {
            gffVar2.gff(8);
        }
    }

    private void rlu() {
        dgx dgxVar = new dgx();
        HashMap map = new HashMap();
        map.put("image_info", this.bh.dgx());
        map.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_CACHE_DIR, this.bh.zu());
        dgxVar.fxn(map);
        dgxVar.fxn(this.kg);
        dgxVar.fxn(this.hm);
        dgxVar.kg(this.bx);
        this.fxn.fxn("ad", dgxVar);
    }

    private int zu() {
        rlu();
        try {
            this.fxn.fxn(this.bx, this.gff);
            if (this.gff != null) {
                if (TextUtils.equals(this.iwp, "rewarded_video")) {
                    this.uhw = this.gff.rb("RVCountdown");
                    this.ke = this.gff.rb("RVSkipView");
                } else {
                    this.uhw = this.gff.rb("FVCountdown");
                    this.ke = this.gff.rb("FVSkipView");
                }
                mvp();
            }
            this.bh.rz().kg();
            this.bh.rz().gff();
            return 0;
        } catch (NoClassDefFoundError unused) {
            return 140;
        } catch (UnsatisfiedLinkError unused2) {
            return 139;
        } catch (Throwable unused3) {
            return 141;
        }
    }

    public void dgx() {
        mvp mvpVar = this.fxn;
        if (mvpVar != null) {
            mvpVar.fxn(this.gff, "show", new Object[0]);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.bh.hm
    public JSONObject fxn() {
        JSONObject jSONObjectGff = this.bh.gff();
        if (jSONObjectGff != null) {
            return jSONObjectGff.optJSONObject("xTemplate");
        }
        return null;
    }

    public void hie() {
        mvp mvpVar = this.fxn;
        if (mvpVar != null) {
            mvpVar.fxn(this.gff, "videoFail", new Object[0]);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.bh.hm
    public int hm() {
        if (!this.bh.ils()) {
            return jq();
        }
        dx.fxn("UGenRender", "renderWidget: only update data");
        return zu();
    }

    public int jq() {
        rlu();
        this.fxn.fxn((ckl) this);
        this.fxn.fxn((xdg) this);
        if (ckl()) {
            this.fxn.fxn(new gff());
        }
        rz rzVarJt = this.rb.jt();
        try {
            if (rzVarJt != null) {
                this.gff = this.fxn.fxn(this.hm, this.bx, rzVarJt.rb());
            } else {
                this.gff = this.fxn.fxn(this.hm, this.bx, (JSONObject) null);
            }
            if (this.gff != null) {
                if (TextUtils.equals(this.iwp, "rewarded_video")) {
                    this.uhw = this.gff.rb("RVCountdown");
                    this.ke = this.gff.rb("RVSkipView");
                } else {
                    this.uhw = this.gff.rb("FVCountdown");
                    this.ke = this.gff.rb("FVSkipView");
                }
                mvp();
            }
            this.bh.rz().kg();
            this.bh.rz().gff();
            return 0;
        } catch (NoClassDefFoundError unused) {
            return 140;
        } catch (UnsatisfiedLinkError unused2) {
            return 139;
        } catch (Throwable unused3) {
            return 141;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.bh.hm
    public JSONObject kg() {
        return this.bh.gff();
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.bh.hm, com.bytedance.sdk.component.adexpress.dynamic.hm
    public void setSoundMute(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.bh.hm, com.bytedance.sdk.component.adexpress.dynamic.hm
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) throws NumberFormatException {
        if (this.gff == null) {
            return;
        }
        boolean z2 = i == 1;
        fxn(charSequence, z2, i2, z);
        kg(charSequence, z2, i2, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.bh.hm
    public com.bytedance.adsdk.ugeno.kg.gff sg() {
        com.bytedance.adsdk.ugeno.kg.gff<View> gffVar = this.gff;
        if (gffVar == null) {
            return null;
        }
        return gffVar.rb("Playable");
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.bh.hm
    public com.bytedance.adsdk.ugeno.kg.gff tw() {
        com.bytedance.adsdk.ugeno.kg.gff<View> gffVar = this.gff;
        if (gffVar == null) {
            return null;
        }
        return gffVar.rb("VideoV3");
    }

    private void kg(CharSequence charSequence, boolean z, int i, boolean z2) {
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.ke;
        if (gffVar != null && (gffVar instanceof com.bytedance.sdk.openadsdk.core.dgx.kg.bh)) {
            int i2 = 0;
            if (!z && !z2) {
                i2 = 8;
            }
            gffVar.gff(i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.bh.hm
    public void fxn(com.bytedance.sdk.openadsdk.core.widget.rb rbVar) {
        this.mve = rbVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.bytedance.sdk.openadsdk.core.dgx.bh.hm, com.bytedance.adsdk.ugeno.core.ckl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(com.bytedance.adsdk.ugeno.kg.gff r13, java.lang.String r14, com.bytedance.adsdk.ugeno.hm.bh.fxn r15) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.dgx.bh.sg.fxn(com.bytedance.adsdk.ugeno.kg.gff, java.lang.String, com.bytedance.adsdk.ugeno.hm.bh$fxn):void");
    }

    private void fxn(CharSequence charSequence, boolean z, int i, boolean z2) throws NumberFormatException {
        int i2;
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.uhw;
        if (gffVar != null && (gffVar instanceof com.bytedance.sdk.openadsdk.core.dgx.kg.kg)) {
            try {
                i2 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                dx.gff("UGenRender", "parse duration exception", charSequence);
                i2 = 0;
            }
            if (!z2 && i2 > 0 && !this.zn) {
                this.uhw.gff(0);
                if (!z && this.bh.fxn() && com.bytedance.sdk.component.adexpress.hm.bh.kg(this.bh.hm())) {
                    ((com.bytedance.sdk.openadsdk.core.dgx.kg.kg) this.uhw).dgx(String.valueOf(i));
                    return;
                } else if (!"open_ad".equals(this.bh.hm()) && this.bh.fxn()) {
                    this.zn = true;
                    this.uhw.gff(8);
                    return;
                } else {
                    ((com.bytedance.sdk.openadsdk.core.dgx.kg.kg) this.uhw).dgx(String.valueOf(charSequence));
                    return;
                }
            }
            this.uhw.gff(8);
        }
    }

    private Context fxn(View view) {
        Activity activityFxn = view != null ? com.bytedance.sdk.component.utils.kg.fxn(view) : null;
        return activityFxn == null ? this.kg : activityFxn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.bh.hm
    public void fxn(long j, long j2) {
        super.fxn(j, j2);
        mvp mvpVar = this.fxn;
        if (mvpVar != null) {
            mvpVar.fxn(this.gff, "videoProgress", Long.valueOf(j), Long.valueOf(j2));
        }
    }
}
