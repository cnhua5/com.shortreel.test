package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.camera.video.AudioStats;
import com.bytedance.sdk.component.adexpress.kg.zu;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.core.jq.bx;
import com.bytedance.sdk.openadsdk.core.jq.ckl;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.jq.rmu;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm extends dx {
    public static float fxn = 100.0f;
    private float bh;
    rmu gff;
    public int hm;
    ckl kg;
    private final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn rb;

    /* renamed from: sg */
    private com.bytedance.sdk.openadsdk.dx.fxn.fxn f20098sg;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.hm$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.mvp.sg {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.mvp.sg
        public void fxn(zu zuVar) {
            hm.this.fxn(zuVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.hm$2 */
    public class AnonymousClass2 implements com.bytedance.sdk.component.adexpress.kg.gff {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.component.adexpress.kg.gff
        public boolean fxn(ViewGroup viewGroup, int i) {
            try {
                ((dx) viewGroup).dx();
                hm.this.gff = new rmu(viewGroup.getContext());
                hm hmVar = hm.this;
                hmVar.gff.fxn(((dx) hmVar).mvp, (dx) viewGroup, hm.this.rb.wc);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.hm$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ zu fxn;

        public AnonymousClass3(zu zuVar) {
            zuVar = zuVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            hm.this.hm(zuVar);
        }
    }

    public hm(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar, AdSlot adSlot, String str) {
        super(fxnVar.zk, fxnVar.kg, adSlot, str, fxnVar.pjf, !fxnVar.bfa);
        this.hm = 1;
        this.bh = -1.0f;
        this.rb = fxnVar;
        setVideoBusiness(fxnVar.ei);
    }

    private void gff(zu zuVar) {
        FrameLayout frameLayoutXdg;
        boolean z;
        try {
            if (!(zuVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.kg) || (frameLayoutXdg = ((com.bytedance.sdk.openadsdk.core.dgx.bh.kg) zuVar).xdg()) == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.activity.tw twVar = this.rb.gs;
            boolean z2 = true;
            if (twVar == null || twVar.ps() == null) {
                z = false;
            } else {
                com.bytedance.sdk.openadsdk.activity.tw twVarTw = this.rb.gs.ps().tw();
                com.bytedance.sdk.openadsdk.activity.tw twVar2 = this.rb.gs;
                z = twVarTw == twVar2;
                if (!twVar2.ps().je() && z) {
                    z2 = false;
                }
            }
            boolean z3 = z2;
            com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = new com.bytedance.sdk.openadsdk.dx.fxn.fxn(this.jq, this.mvp, this.rb.fqt, z3, frameLayoutXdg);
            this.f20098sg = fxnVar;
            fxnVar.fxn(this.rb.ei);
            this.f20098sg.fxn(false, (com.bytedance.sdk.openadsdk.mvp.bh) null);
            this.f20098sg.fxn();
            com.bytedance.sdk.component.utils.dx.fxn("TTAD.FRExpressView", "initPlayable success mute = " + this.rb.pjf + ",isCurrentScene->" + z + ",isMute = " + z3);
        } catch (Throwable unused) {
        }
    }

    public void hm(zu zuVar) {
        if (zuVar == null) {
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
                    frameLayoutCkl.addView(this.rlu, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.rlu.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(iKg3, iKg4);
            }
            layoutParams2.width = iKg3;
            layoutParams2.height = iKg4;
            layoutParams2.topMargin = iKg2;
            layoutParams2.leftMargin = iKg;
            layoutParams2.setMarginStart(iKg);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.rlu.setLayoutParams(layoutParams2);
        }
    }

    private void rlu() {
        setBackupListener(new com.bytedance.sdk.component.adexpress.kg.gff() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.hm.2
            public AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.component.adexpress.kg.gff
            public boolean fxn(ViewGroup viewGroup, int i) {
                try {
                    ((dx) viewGroup).dx();
                    hm.this.gff = new rmu(viewGroup.getContext());
                    hm hmVar = hm.this;
                    hmVar.gff.fxn(((dx) hmVar).mvp, (dx) viewGroup, hm.this.rb.wc);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void bh() {
        ckl cklVar = this.kg;
        if (cklVar != null) {
            cklVar.bh();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public void dgx() {
        super.dgx();
        if (this.f20098sg != null) {
            com.bytedance.sdk.openadsdk.activity.tw twVar = this.rb.gs;
            if (twVar != null && twVar.ps() != null) {
                this.f20098sg.fxn(true);
            }
            this.f20098sg.gff();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.model.dx dxVar;
        mvp mvpVar = this.rb.qhf;
        if (mvpVar != null && (dxVar = mvpVar.ckl) != null && dxVar.jq()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.bh = motionEvent.getY();
            } else if (action == 1) {
            }
            if (wc.fxn(this.bh, motionEvent.getY(), this.jq)) {
                dxVar.kg(5);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public View getBackupContainerBackgroundView() {
        if (ums()) {
            return this.gff.getBackupContainerBackgroundView();
        }
        return null;
    }

    public FrameLayout getVideoFrameLayout() {
        return ums() ? this.gff.getVideoContainer() : this.rlu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public void hie() {
        super.hie();
        if (this.f20098sg != null) {
            com.bytedance.sdk.openadsdk.activity.tw twVar = this.rb.gs;
            if (twVar != null && twVar.ps() != null) {
                this.f20098sg.fxn(this.rb.gs.ps().je());
            }
            this.f20098sg.kg();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public boolean jq() {
        com.bytedance.sdk.openadsdk.activity.tw twVar = this.rb.gs;
        return twVar == null || !twVar.ps().ums();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public void mvp() {
        try {
            com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.f20098sg;
            if (fxnVar != null) {
                fxnVar.hm();
            }
        } catch (Throwable unused) {
        }
        super.mvp();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public int rb() {
        ckl cklVar = this.kg;
        if (cklVar == null) {
            return 0;
        }
        int iRb = cklVar.rb();
        sg(iRb);
        return iRb;
    }

    public void setExpressVideoListenerProxy(ckl cklVar) {
        this.kg = cklVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.component.adexpress.dynamic.hm
    public void setSoundMute(boolean z) {
        super.setSoundMute(z);
        com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.f20098sg;
        if (fxnVar != null) {
            fxnVar.fxn(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public void sg() {
        this.ckl = true;
        this.rlu = new FrameLayout(this.jq);
        if (!com.bytedance.sdk.openadsdk.core.dgx.hm.fxn(this.mvp) && !com.bytedance.sdk.openadsdk.core.dgx.hm.kg(this.mvp)) {
            addView(this.rlu, new FrameLayout.LayoutParams(-1, -1));
        }
        super.sg();
        com.bytedance.sdk.component.jq.bh webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
        rlu();
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.mvp.sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.hm.1
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.mvp.sg
            public void fxn(zu zuVar) {
                hm.this.fxn(zuVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public boolean tw() {
        com.bytedance.sdk.openadsdk.activity.tw twVar = this.rb.gs;
        if (twVar == null || !twVar.ps().ums()) {
            return true;
        }
        return this.rb.xtn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public boolean kg(JSONObject jSONObject) {
        return com.bytedance.sdk.openadsdk.component.reward.fxn.fxn(this.rb);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.component.adexpress.kg.ckl
    public void fxn(com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar, zu zuVar) {
        this.zn = hmVar;
        jz jzVar = this.mvp;
        if (jzVar != null && jzVar.obr()) {
            super.fxn(hmVar, zuVar);
            return;
        }
        if (hmVar instanceof bx) {
            bx bxVar = (bx) hmVar;
            if (bxVar.xdg() != null) {
                bxVar.xdg().fxn((ckl) this);
            }
        }
        if (zuVar != null && zuVar.kg()) {
            fxn(zuVar);
            int iGff = hmVar.gff();
            this.hm = iGff;
            if (iGff == 10 && ggo.gff(this.mvp)) {
                gff(zuVar);
            }
        }
        super.fxn(hmVar, zuVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void kg() {
        ckl cklVar = this.kg;
        if (cklVar != null) {
            cklVar.kg();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void kg(int i) {
        ckl cklVar = this.kg;
        if (cklVar != null) {
            cklVar.kg(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public long gff() {
        ckl cklVar = this.kg;
        if (cklVar != null) {
            return cklVar.gff();
        }
        return 0L;
    }

    public void fxn(zu zuVar) {
        if (zuVar == null) {
            return;
        }
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.hm.3
            final /* synthetic */ zu fxn;

            public AnonymousClass3(zu zuVar2) {
                zuVar = zuVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                hm.this.hm(zuVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx
    public rb.fxn gff(int i) {
        com.bytedance.sdk.openadsdk.activity.tw twVar;
        rb.fxn fxnVarGff = super.gff(i);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.rb;
        if (fxnVar.bfa && (twVar = fxnVar.gs) != null) {
            fxnVarGff.kg = twVar.dgx;
        }
        return fxnVarGff;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(String str, JSONObject jSONObject) {
        super.fxn(str, jSONObject);
        ckl cklVar = this.kg;
        if (cklVar != null) {
            cklVar.fxn(str, jSONObject);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(boolean z, String str) {
        ckl cklVar = this.kg;
        if (cklVar != null) {
            cklVar.fxn(z, str);
        }
        setSoundMute(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public boolean fxn(JSONObject jSONObject) {
        Objects.toString(jSONObject);
        ckl cklVar = this.kg;
        if (cklVar != null) {
            return cklVar.fxn(jSONObject);
        }
        return super.fxn(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public long hm() {
        ckl cklVar = this.kg;
        if (cklVar != null) {
            return cklVar.hm();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn() {
        ckl cklVar = this.kg;
        if (cklVar != null) {
            cklVar.fxn();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(int i) {
        ckl cklVar = this.kg;
        if (cklVar != null) {
            cklVar.fxn(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(int i, zu zuVar) {
        ckl cklVar = this.kg;
        if (cklVar != null) {
            cklVar.fxn(i, zuVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.component.adexpress.kg.tw
    public void fxn(View view, int i, com.bytedance.sdk.component.adexpress.gff gffVar) {
        if (i != -1 && gffVar != null && i == 3) {
            bh();
        } else {
            super.fxn(view, i, gffVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(int i, String str) {
        ckl cklVar = this.kg;
        if (cklVar != null) {
            cklVar.fxn(i, str);
        }
    }

    public void fxn(long j, long j2) {
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.hm) {
            ((com.bytedance.sdk.openadsdk.core.dgx.bh.hm) hmVar).fxn(j, j2);
        }
    }
}
