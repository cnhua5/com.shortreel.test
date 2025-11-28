package com.bytedance.sdk.openadsdk.component.jq;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.component.adexpress.kg.rlu;
import com.bytedance.sdk.component.adexpress.kg.zu;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.jq.bx;
import com.bytedance.sdk.openadsdk.core.jq.ckl;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg extends dx {
    private FrameLayout ax;
    private final com.bytedance.sdk.openadsdk.component.bh.kg bh;
    private gff.fxn ci;
    boolean fxn;
    int gff;
    private com.bytedance.sdk.openadsdk.component.bh.fxn ggo;
    float hm;
    boolean kg;
    private final com.bytedance.sdk.openadsdk.component.fxn rb;

    /* renamed from: sg, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.component.tw.fxn f20082sg;
    private com.bytedance.sdk.openadsdk.component.tw.gff tw;

    public kg(@NonNull Context context, jz jzVar, AdSlot adSlot, String str, com.bytedance.sdk.openadsdk.component.fxn fxnVar, com.bytedance.sdk.openadsdk.component.bh.kg kgVar, com.bytedance.sdk.openadsdk.component.tw.fxn fxnVar2) {
        super(context, jzVar, adSlot, str, true, true);
        this.fxn = true;
        this.kg = false;
        this.gff = 0;
        this.hm = 1.0f;
        this.rb = fxnVar;
        this.bh = kgVar;
        this.f20082sg = fxnVar2;
        if (jzVar == null || jzVar.msi() == null) {
            return;
        }
        this.gff = jzVar.msi().kg();
        this.hm = jzVar.msi().fxn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff(zu zuVar) {
        if (zuVar == null) {
            return;
        }
        if (zuVar.fxn() != null) {
            if (this.fxn) {
                zuVar.fxn().setTag(com.bytedance.sdk.component.adexpress.dynamic.fxn.bh, 1);
                ((FrameLayout) zuVar.fxn()).removeAllViews();
                FrameLayout frameLayout = (FrameLayout) zuVar.fxn();
                this.ax = frameLayout;
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).gravity = 17;
                this.fxn = false;
                return;
            }
            return;
        }
        double dRb = zuVar.rb();
        double dBh = zuVar.bh();
        double dSg = zuVar.sg();
        double dTw = zuVar.tw();
        int iKg = wc.kg(this.jq, (float) dRb);
        int iKg2 = wc.kg(this.jq, (float) dBh);
        int iKg3 = wc.kg(this.jq, (float) dSg);
        int iKg4 = wc.kg(this.jq, (float) dTw);
        if ((dTw != AudioStats.AUDIO_AMPLITUDE_NONE && dSg != AudioStats.AUDIO_AMPLITUDE_NONE) || this.zn.gff() == 7 || this.zn.gff() == 10) {
            if ((this.zn.gff() == 7 || this.zn.gff() == 10) && (zuVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.kg)) {
                FrameLayout frameLayoutCkl = ((com.bytedance.sdk.openadsdk.core.dgx.bh.kg) zuVar).ckl();
                if (frameLayoutCkl != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    frameLayoutCkl.addView(this.ax, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.ax.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(iKg3, iKg4);
            }
            layoutParams2.width = iKg3;
            layoutParams2.height = iKg4;
            layoutParams2.topMargin = iKg2;
            layoutParams2.leftMargin = iKg;
            layoutParams2.setMarginStart(iKg);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.ax.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void bh() {
        com.bytedance.sdk.openadsdk.component.bh.fxn fxnVar = this.ggo;
        if (fxnVar != null) {
            fxnVar.kg(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(int i, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public int getDynamicShowType() {
        if (this.zn == null) {
            return 1;
        }
        return super.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.component.sg.fxn.fxn(this.mvp, rmu.hm().bh(String.valueOf(this.mvp.xs())));
    }

    public FrameLayout getVideoFrameLayout() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public long hm() {
        return this.f20082sg.gff();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void kg() {
        super.kg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public int rb() {
        com.bytedance.sdk.openadsdk.component.tw.gff gffVar = this.tw;
        if (gffVar != null && gffVar.sg()) {
            return 1;
        }
        com.bytedance.sdk.openadsdk.component.tw.gff gffVar2 = this.tw;
        if (gffVar2 != null && gffVar2.bh()) {
            return 3;
        }
        com.bytedance.sdk.openadsdk.component.tw.gff gffVar3 = this.tw;
        if (gffVar3 != null && gffVar3.rb()) {
            return 2;
        }
        com.bytedance.sdk.openadsdk.component.tw.gff gffVar4 = this.tw;
        if (gffVar4 == null || !gffVar4.gff()) {
            com.bytedance.sdk.openadsdk.component.tw.gff gffVar5 = this.tw;
            return (gffVar5 == null || !gffVar5.hm()) ? 3 : 5;
        }
        sg(4);
        return 4;
    }

    public void setExpressVideoListenerProxy(gff.fxn fxnVar) {
        this.ci = fxnVar;
    }

    public void setTopListener(com.bytedance.sdk.openadsdk.component.bh.fxn fxnVar) {
        this.ggo = fxnVar;
    }

    public void setVideoManager(com.bytedance.sdk.openadsdk.component.tw.gff gffVar) {
        this.tw = gffVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public void sg() {
        this.ckl = true;
        this.ax = new FrameLayout(this.jq);
        if (!com.bytedance.sdk.openadsdk.core.dgx.hm.fxn(this.mvp) && !com.bytedance.sdk.openadsdk.core.dgx.hm.kg(this.mvp)) {
            addView(this.ax, new FrameLayout.LayoutParams(-1, -1));
        }
        super.sg();
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.mvp.sg() { // from class: com.bytedance.sdk.openadsdk.component.jq.kg.1
            @Override // com.bytedance.sdk.openadsdk.mvp.sg
            public void fxn(zu zuVar) {
                kg.this.fxn(zuVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.component.adexpress.kg.ckl
    public void fxn(com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar, zu zuVar) {
        this.zn = hmVar;
        if (hmVar instanceof bx) {
            bx bxVar = (bx) hmVar;
            if (bxVar.xdg() != null) {
                bxVar.xdg().fxn((ckl) this);
            }
        }
        if (zuVar != null && zuVar.kg()) {
            fxn(zuVar);
        }
        super.fxn(hmVar, zuVar);
    }

    public void fxn(final zu zuVar) {
        if (zuVar == null) {
            return;
        }
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.jq.kg.2
            @Override // java.lang.Runnable
            public void run() {
                kg.this.gff(zuVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn() {
        com.bytedance.sdk.openadsdk.component.bh.fxn fxnVar = this.ggo;
        if (fxnVar != null) {
            fxnVar.fxn(this);
        }
    }

    public void fxn(long j, long j2) {
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.hm) {
            ((com.bytedance.sdk.openadsdk.core.dgx.bh.hm) hmVar).fxn(j, j2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public boolean fxn(JSONObject jSONObject) {
        jz jzVar;
        if (jSONObject == null) {
            this.kg = false;
            return false;
        }
        int i = this.gff;
        if (i != 1 && i != 2) {
            this.kg = false;
            return false;
        }
        int iOptInt = jSONObject.optInt("switch", 0);
        float fOptDouble = (float) jSONObject.optDouble("speed", AudioStats.AUDIO_AMPLITUDE_NONE);
        this.hm = fOptDouble;
        if (fOptDouble <= 0.0f && (jzVar = this.mvp) != null && jzVar.msi() != null) {
            this.hm = this.mvp.msi().fxn();
        }
        boolean z = iOptInt == 1;
        this.kg = z;
        com.bytedance.sdk.openadsdk.component.bh.kg kgVar = this.bh;
        if (kgVar != null) {
            kgVar.fxn(this.gff, this.hm, z);
            com.bytedance.sdk.openadsdk.component.tw.gff gffVar = this.tw;
            if (gffVar != null && gffVar.kg() != null && this.f20082sg != null) {
                this.tw.kg().fxn(this.f20082sg.fxn());
                com.bytedance.sdk.component.utils.dx.fxn("PAGAppOpenAdExpressView", "isAccelerate =" + this.kg + ",total duration = " + this.tw.kg().rmu());
            }
        }
        if (this.gff == 1) {
            return true;
        }
        if (!this.kg) {
            this.hm = 1.0f;
        }
        com.bytedance.sdk.openadsdk.component.tw.gff gffVar2 = this.tw;
        if (gffVar2 != null) {
            return gffVar2.fxn(this.hm);
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public long gff() {
        return this.f20082sg.gff();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(int i) {
        com.bytedance.sdk.openadsdk.component.tw.gff gffVar = this.tw;
        if (gffVar == null) {
            return;
        }
        if (i != 1) {
            if (i == 2) {
                gffVar.tw();
                this.bh.hm();
                return;
            } else if (i == 3) {
                gffVar.jq();
                this.bh.gff();
                return;
            } else if (i == 4) {
                gffVar.hie();
                return;
            } else if (i != 5) {
                return;
            }
        }
        if (gffVar.rb() || this.tw.bh()) {
            return;
        }
        this.tw.fxn(getVideoFrameLayout(), this.rb, this.mvp);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public void gff(JSONObject jSONObject) throws JSONException {
        jz jzVar = this.mvp;
        boolean z = jzVar != null && jzVar.bfa() == 0;
        jz jzVar2 = this.mvp;
        com.bytedance.sdk.openadsdk.component.sg.fxn.fxn(jSONObject, jzVar2 != null ? jzVar2.xs() : 0, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.component.adexpress.kg.tw
    public void fxn(View view, int i, com.bytedance.sdk.component.adexpress.gff gffVar) {
        if (i != -1 && gffVar != null && i == 3) {
            bh();
        } else {
            super.fxn(view, i, gffVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public void fxn(rlu.fxn fxnVar) {
        fxnVar.rb(com.bytedance.sdk.openadsdk.component.sg.fxn.fxn());
    }
}
