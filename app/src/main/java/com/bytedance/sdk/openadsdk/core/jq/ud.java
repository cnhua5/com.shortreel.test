package com.bytedance.sdk.openadsdk.core.jq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.rlu.kg.bh;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class ud extends dx implements gff.InterfaceC0124gff, gff.hm {
    private long ax;
    boolean bh;
    private long ci;
    private xdg fxn;
    boolean gff;
    private com.bytedance.sdk.openadsdk.multipro.kg.fxn ggo;
    boolean hm;
    private com.bytedance.sdk.openadsdk.core.rlu.kg.bh ij;
    private boolean ils;
    int kg;
    int rb;
    private com.bytedance.sdk.openadsdk.fxn.kg.gff rz;

    /* renamed from: sg */
    boolean f20128sg;
    int tw;

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.ud$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.mvp.sg {

        /* renamed from: com.bytedance.sdk.openadsdk.core.jq.ud$1$1 */
        public class RunnableC01941 implements Runnable {
            final /* synthetic */ com.bytedance.sdk.component.adexpress.kg.zu fxn;

            public RunnableC01941(com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
                zuVar = zuVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                ud.this.fxn(zuVar, true);
            }
        }

        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.mvp.sg
        public void fxn(com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
            yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.ud.1.1
                final /* synthetic */ com.bytedance.sdk.component.adexpress.kg.zu fxn;

                public RunnableC01941(com.bytedance.sdk.component.adexpress.kg.zu zuVar2) {
                    zuVar = zuVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ud.this.fxn(zuVar, true);
                }
            });
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.ud$2 */
    public class AnonymousClass2 implements bh.kg {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh.kg
        public void fxn(boolean z, long j, long j2, long j3, boolean z2) {
            ud.this.ggo.fxn = z;
            ud.this.ggo.rb = j;
            ud.this.ggo.bh = j2;
            ud.this.ggo.f20205sg = j3;
            ud.this.ggo.hm = z2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.ud$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ com.bytedance.sdk.component.adexpress.kg.zu fxn;

        public AnonymousClass3(com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
            zuVar = zuVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ud.this.gff(zuVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.ud$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            ud.this.fxn.setCanInterruptVideoPlay(true);
            ud.this.fxn.performClick();
            ud udVar = ud.this;
            udVar.kg(udVar.je, udVar.ud);
        }
    }

    public ud(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.jz jzVar, AdSlot adSlot, String str, boolean z) {
        super(context, jzVar, adSlot, str, false, true);
        this.kg = 1;
        this.gff = false;
        this.hm = true;
        this.bh = true;
        this.f20128sg = true;
        this.tw = -1;
        this.ils = z;
        zu();
    }

    public void gff(@NonNull com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
        if (fxn(zuVar, false)) {
            this.rlu.removeAllViews();
            if (this.fxn != null) {
                int i = this.tw;
                if ((i == 7 || i == 10) && (zuVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.kg)) {
                    FrameLayout frameLayoutCkl = ((com.bytedance.sdk.openadsdk.core.dgx.bh.kg) zuVar).ckl();
                    if (frameLayoutCkl != null) {
                        frameLayoutCkl.removeAllViews();
                        if (this.tw == 10) {
                            this.fxn.setClickable(false);
                        }
                        frameLayoutCkl.addView(this.fxn, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else if (zuVar.fxn() == null) {
                    this.rlu.addView(this.fxn);
                } else if (this.f20128sg) {
                    zuVar.fxn().setTag(com.bytedance.sdk.component.adexpress.dynamic.fxn.bh, 1);
                    ((FrameLayout) zuVar.fxn()).removeAllViews();
                    ((FrameLayout) zuVar.fxn()).addView(this.fxn, new FrameLayout.LayoutParams(-1, -1));
                    this.f20128sg = false;
                }
                this.fxn.fxn(0L, true, false);
                hm(this.rb);
                if (!com.bytedance.sdk.component.utils.je.hm(this.jq) && !this.hm && this.bh) {
                    this.fxn.rb();
                }
                if (TextUtils.equals("embeded_ad", this.hie)) {
                    return;
                }
                setShowAdInteractionView(false);
            }
        }
    }

    private void setShowAdInteractionView(boolean z) {
        xdg xdgVar = this.fxn;
        if (xdgVar != null) {
            xdgVar.setShowAdInteractionView(z);
        }
    }

    private void uhw() {
        try {
            this.ggo = new com.bytedance.sdk.openadsdk.multipro.kg.fxn();
            xdg xdgVar = new xdg(this.jq, this.mvp, this.hie, this.uhw, this.ils);
            this.fxn = xdgVar;
            xdgVar.setShouldCheckNetChange(false);
            this.fxn.setControllerStatusCallBack(new bh.kg() { // from class: com.bytedance.sdk.openadsdk.core.jq.ud.2
                public AnonymousClass2() {
                }

                @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh.kg
                public void fxn(boolean z, long j, long j2, long j3, boolean z2) {
                    ud.this.ggo.fxn = z;
                    ud.this.ggo.rb = j;
                    ud.this.ggo.bh = j2;
                    ud.this.ggo.f20205sg = j3;
                    ud.this.ggo.hm = z2;
                }
            });
            this.fxn.setVideoAdLoadListener(this);
            this.fxn.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.hie)) {
                this.fxn.setIsAutoPlay(this.gff ? this.dgx.isAutoPlay() : this.hm);
            } else if ("open_ad".equals(this.hie)) {
                this.fxn.setIsAutoPlay(true);
            } else {
                this.fxn.setIsAutoPlay(this.hm);
            }
            if ("open_ad".equals(this.hie)) {
                this.fxn.fxn(true, "initVideo");
            } else {
                boolean zKg = com.bytedance.sdk.openadsdk.core.rmu.hm().kg(String.valueOf(this.rb));
                this.iwp = zKg;
                this.fxn.fxn(zKg, "initVideo");
            }
            this.fxn.hm();
        } catch (Exception unused) {
            this.fxn = null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void bh() {
    }

    public void ckl() {
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = this.ij;
        if (bhVar != null) {
            bhVar.rlu();
            return;
        }
        xdg xdgVar = this.fxn;
        if (xdgVar != null) {
            xdgVar.rlu();
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void e_() {
        this.bh = false;
        this.kg = 2;
        com.bytedance.sdk.openadsdk.fxn.kg.gff gffVar = this.rz;
        if (gffVar != null) {
            gffVar.fxn(null);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void f_() {
        this.bh = false;
        this.zu = true;
        this.kg = 3;
        com.bytedance.sdk.openadsdk.fxn.kg.gff gffVar = this.rz;
        if (gffVar != null) {
            gffVar.kg(null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn() {
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void g_() {
        this.bh = false;
        this.zu = false;
        this.kg = 2;
    }

    public xdg getExpressVideoView() {
        return this.fxn;
    }

    public com.bytedance.sdk.openadsdk.fxn.kg.gff getVideoAdListener() {
        return this.rz;
    }

    @Nullable
    public com.bytedance.sdk.openadsdk.core.rlu.kg.gff getVideoController() {
        xdg xdgVar = this.fxn;
        if (xdgVar != null) {
            return xdgVar.getNativeVideoController();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.multipro.kg.fxn getVideoModel() {
        return this.ggo;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void h_() {
        this.bh = false;
        this.kg = 5;
        com.bytedance.sdk.component.adexpress.kg.kg kgVar = this.mve;
        if (kgVar != null && kgVar.kg() != null) {
            this.mve.kg().onvideoComplate();
        }
        com.bytedance.sdk.openadsdk.fxn.kg.gff gffVar = this.rz;
        if (gffVar != null) {
            gffVar.gff(null);
        }
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.hm) {
            ((com.bytedance.sdk.openadsdk.core.dgx.bh.hm) hmVar).onvideoComplate();
        }
    }

    public void hm(int i) {
        int iKg = com.bytedance.sdk.openadsdk.core.rmu.hm().kg(i);
        if (3 == iKg) {
            this.gff = false;
            this.hm = false;
        } else if (4 == iKg) {
            this.gff = true;
        } else {
            int iGff = com.bytedance.sdk.component.utils.je.gff(com.bytedance.sdk.openadsdk.core.rmu.fxn());
            if (1 == iKg) {
                this.gff = false;
                this.hm = qhf.hm(iGff);
            } else if (2 == iKg) {
                if (qhf.rb(iGff) || qhf.hm(iGff) || qhf.bh(iGff)) {
                    this.gff = false;
                    this.hm = true;
                }
            } else if (5 == iKg && (qhf.hm(iGff) || qhf.bh(iGff))) {
                this.gff = false;
                this.hm = true;
            }
        }
        if (this.hm) {
            return;
        }
        this.kg = 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void kg() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public int rb() {
        xdg xdgVar;
        if (this.kg == 3 && (xdgVar = this.fxn) != null) {
            xdgVar.hm();
        }
        xdg xdgVar2 = this.fxn;
        if (xdgVar2 != null && xdgVar2.getNativeVideoController().zu()) {
            this.kg = 1;
        }
        sg(this.kg);
        return this.kg;
    }

    public boolean rlu() {
        return this.ils;
    }

    public void rmu() {
        com.bytedance.sdk.openadsdk.core.rlu.kg.gff videoController = getVideoController();
        if (videoController != null) {
            videoController.fxn(3, true);
        }
    }

    public void setBackupVideoView(com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar) {
        this.ij = bhVar;
    }

    public void setVideoAdListener(com.bytedance.sdk.openadsdk.fxn.kg.gff gffVar) {
        this.rz = gffVar;
    }

    public void xdg() {
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = this.ij;
        if (bhVar != null) {
            bhVar.ckl();
            return;
        }
        xdg xdgVar = this.fxn;
        if (xdgVar != null) {
            xdgVar.ckl();
        }
    }

    public void zu() {
        this.rlu = new FrameLayout(this.jq);
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.mvp;
        int iXs = jzVar != null ? jzVar.xs() : 0;
        this.rb = iXs;
        hm(iXs);
        uhw();
        addView(this.rlu, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.mvp.sg() { // from class: com.bytedance.sdk.openadsdk.core.jq.ud.1

            /* renamed from: com.bytedance.sdk.openadsdk.core.jq.ud$1$1 */
            public class RunnableC01941 implements Runnable {
                final /* synthetic */ com.bytedance.sdk.component.adexpress.kg.zu fxn;

                public RunnableC01941(com.bytedance.sdk.component.adexpress.kg.zu zuVar2) {
                    zuVar = zuVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ud.this.fxn(zuVar, true);
                }
            }

            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.mvp.sg
            public void fxn(com.bytedance.sdk.component.adexpress.kg.zu zuVar2) {
                yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.ud.1.1
                    final /* synthetic */ com.bytedance.sdk.component.adexpress.kg.zu fxn;

                    public RunnableC01941(com.bytedance.sdk.component.adexpress.kg.zu zuVar22) {
                        zuVar = zuVar22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ud.this.fxn(zuVar, true);
                    }
                });
            }
        });
    }

    private void kg(long j, long j2) throws JSONException {
        int iAbs = (int) Math.abs(this.je - j);
        int i = this.je;
        if (i < 0 || iAbs > 500 || i > j2 || iAbs >= 500 || this.dx.contains(this.ud)) {
            return;
        }
        if (this.je > j) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.ud.4
                public AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    ud.this.fxn.setCanInterruptVideoPlay(true);
                    ud.this.fxn.performClick();
                    ud udVar = ud.this;
                    udVar.kg(udVar.je, udVar.ud);
                }
            }, iAbs);
        } else {
            this.fxn.setCanInterruptVideoPlay(true);
            this.fxn.performClick();
            kg(this.je, this.ud);
        }
        this.dx.add(this.ud);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.component.adexpress.kg.ckl
    public void fxn(com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar, com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
        this.zn = hmVar;
        this.tw = hmVar.gff();
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar2 = this.zn;
        if ((hmVar2 instanceof bx) && ((bx) hmVar2).xdg() != null) {
            ((bx) this.zn).xdg().fxn((ckl) this);
        }
        if (zuVar != null && zuVar.kg()) {
            fxn(zuVar);
        }
        super.fxn(hmVar, zuVar);
    }

    private void fxn(com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
        if (zuVar == null) {
            return;
        }
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.ud.3
            final /* synthetic */ com.bytedance.sdk.component.adexpress.kg.zu fxn;

            public AnonymousClass3(com.bytedance.sdk.component.adexpress.kg.zu zuVar2) {
                zuVar = zuVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                ud.this.gff(zuVar);
            }
        });
    }

    public boolean fxn(com.bytedance.sdk.component.adexpress.kg.zu zuVar, boolean z) {
        int i;
        double dRb = zuVar.rb();
        double dBh = zuVar.bh();
        double dSg = zuVar.sg();
        double dTw = zuVar.tw();
        if ((dSg == AudioStats.AUDIO_AMPLITUDE_NONE || dTw == AudioStats.AUDIO_AMPLITUDE_NONE) && (i = this.tw) != 7 && i != 10 && i != 9) {
            return false;
        }
        int iKg = wc.kg(this.jq, (float) dRb);
        int iKg2 = wc.kg(this.jq, (float) dBh);
        int iKg3 = wc.kg(this.jq, (float) dSg);
        int iKg4 = wc.kg(this.jq, (float) dTw);
        float fMin = Math.min(Math.min(wc.kg(this.jq, zuVar.dgx()), wc.kg(this.jq, zuVar.mvp())), Math.min(wc.kg(this.jq, zuVar.rlu()), wc.kg(this.jq, zuVar.zu())));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.rlu.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iKg3, iKg4);
        }
        layoutParams.width = iKg3;
        layoutParams.height = iKg4;
        layoutParams.topMargin = iKg2;
        layoutParams.leftMargin = iKg;
        layoutParams.setMarginStart(iKg);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        this.rlu.setLayoutParams(layoutParams);
        wc.kg(this.rlu, fMin);
        xdg xdgVar = this.fxn;
        if (xdgVar == null || !z) {
            return true;
        }
        xdgVar.fxn(iKg3, iKg4);
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public long hm() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public long gff() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(boolean z, String str) {
        xdg xdgVar;
        if (this.mvp.kaj() || (xdgVar = this.fxn) == null) {
            return;
        }
        xdgVar.fxn(z, str);
        setSoundMute(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(int i) {
        xdg xdgVar = this.fxn;
        if (xdgVar == null) {
            return;
        }
        if (i == 1) {
            xdgVar.fxn(0L, true, false);
            return;
        }
        if (i == 2 || i == 3) {
            xdgVar.setCanInterruptVideoPlay(true);
            this.fxn.performClick();
        } else if (i == 4) {
            xdgVar.getNativeVideoController().rb();
        } else {
            if (i != 5) {
                return;
            }
            xdgVar.fxn(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.component.adexpress.kg.tw
    public void fxn(View view, int i, com.bytedance.sdk.component.adexpress.gff gffVar) {
        if (i == -1 || gffVar == null) {
            return;
        }
        if (i == 11) {
            try {
                xdg xdgVar = this.fxn;
                if (xdgVar != null) {
                    xdgVar.setCanInterruptVideoPlay(true);
                    this.fxn.performClick();
                    if (this.zu) {
                        this.fxn.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.jg).setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.fxn(view, i, gffVar);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void fxn(long j, long j2) throws JSONException {
        this.bh = false;
        int i = this.kg;
        if (i != 5 && i != 3 && j > this.ax) {
            this.kg = 2;
        }
        this.ax = j;
        this.ci = j2;
        com.bytedance.sdk.component.adexpress.kg.kg kgVar = this.mve;
        if (kgVar != null && kgVar.kg() != null) {
            this.mve.kg().setTimeUpdate(((int) (j2 - j)) / 1000);
        }
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.hm) {
            ((com.bytedance.sdk.openadsdk.core.dgx.bh.hm) hmVar).setTimeUpdate(((int) (j2 - j)) / 1000);
            ((com.bytedance.sdk.openadsdk.core.dgx.bh.hm) this.zn).fxn(j, j2);
        }
        kg(j, j2);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.hm
    public void fxn(int i, int i2) {
        this.ax = this.ci;
        this.kg = 4;
        com.bytedance.sdk.openadsdk.fxn.kg.gff gffVar = this.rz;
        if (gffVar != null) {
            gffVar.fxn(i, i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.dx, com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(int i, String str) {
        this.je = i;
        this.ud = str;
    }
}
