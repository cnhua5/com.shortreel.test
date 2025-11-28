package com.bytedance.sdk.openadsdk.core.hm;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.jq.je;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.xdg;
import com.bytedance.sdk.openadsdk.core.rlu.kg.bh;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.mvp;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class jq extends com.bytedance.sdk.openadsdk.core.jq.fxn implements gff.InterfaceC0124gff, gff.hm {
    private com.bytedance.sdk.openadsdk.core.rlu.kg.bh ckl;
    public boolean fxn;
    private PAGBannerAdWrapperListener je;
    private dx rlu;
    private long rmu;
    private String xdg;
    private com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh zu;

    public static class fxn {
        public FrameLayout fxn;
        public com.bytedance.sdk.openadsdk.core.bh.hm gff;
        public PAGLogoView hm;
        public mvp kg;
        public com.bytedance.sdk.openadsdk.core.bh.hm rb;

        private fxn() {
        }
    }

    public jq(@NonNull Context context) {
        super(context);
        this.fxn = true;
        this.kg = context;
    }

    private void rb() {
        je jeVarFxn = kg.fxn(this.rlu.getExpectExpressWidth(), this.rlu.getExpectExpressHeight());
        if (this.rlu.getExpectExpressWidth() <= 0 || this.rlu.getExpectExpressHeight() <= 0) {
            int iGff = wc.gff(this.kg);
            this.f20122sg = iGff;
            this.tw = Float.valueOf(iGff / jeVarFxn.kg).intValue();
        } else {
            this.f20122sg = wc.kg(this.kg, this.rlu.getExpectExpressWidth());
            this.tw = wc.kg(this.kg, this.rlu.getExpectExpressHeight());
        }
        int i = this.f20122sg;
        if (i > 0 && i > wc.gff(this.kg)) {
            this.f20122sg = wc.gff(this.kg);
            this.tw = Float.valueOf(this.tw * (wc.gff(this.kg) / this.f20122sg)).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.f20122sg, this.tw);
        }
        layoutParams.width = this.f20122sg;
        layoutParams.height = this.tw;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        fxn(jeVarFxn);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void e_() {
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void f_() {
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.hm
    public void fxn(int i, int i2) {
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void g_() {
    }

    public long getVideoProgress() {
        return this.rmu;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void h_() {
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.je = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.xdg = str;
    }

    private fxn kg(je jeVar) {
        fxn fxnVar = new fxn();
        fxnVar.fxn = new FrameLayout(this.kg);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        fxnVar.fxn.setLayoutParams(layoutParams);
        fxnVar.kg = new mvp(this.kg);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        fxnVar.kg.setLayoutParams(layoutParams2);
        fxnVar.fxn.addView(fxnVar.kg);
        int iKg = wc.kg(this.kg, 5.0f);
        if (jeVar == null || jeVar.fxn != 1) {
            fxnVar.gff = com.bytedance.sdk.openadsdk.core.widget.bh.kg(getContext());
        } else {
            fxnVar.gff = com.bytedance.sdk.openadsdk.core.widget.bh.fxn(getContext());
        }
        fxnVar.gff.setId(520093697);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = GravityCompat.END;
        layoutParams3.setMargins(iKg, iKg, iKg, iKg);
        fxnVar.gff.setLayoutParams(layoutParams3);
        fxnVar.fxn.addView(fxnVar.gff);
        fxnVar.hm = PAGLogoView.createPAGLogoViewByMaterial(this.kg, this.gff);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388691;
        layoutParams4.setMargins(iKg, iKg, iKg, iKg);
        fxnVar.hm.setLayoutParams(layoutParams4);
        fxnVar.fxn.addView(fxnVar.hm);
        fxnVar.rb = new com.bytedance.sdk.openadsdk.core.bh.hm(this.kg);
        int iKg2 = wc.kg(this.kg, 11.0f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iKg2, iKg2);
        layoutParams5.gravity = 8388693;
        layoutParams5.rightMargin = iKg;
        layoutParams5.bottomMargin = iKg;
        fxnVar.rb.setVisibility(8);
        fxnVar.rb.setScaleType(ImageView.ScaleType.FIT_CENTER);
        fxnVar.rb.setLayoutParams(layoutParams5);
        fxnVar.fxn.addView(fxnVar.rb);
        return fxnVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.fxn
    public void fxn(View view, int i, xdg xdgVar) {
        dx dxVar = this.rlu;
        if (dxVar != null) {
            dxVar.fxn(view, i, xdgVar);
            com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = this.ckl;
            if (bhVar == null || bhVar.getNativeVideoController() == null) {
                return;
            }
            this.ckl.getNativeVideoController().swx();
        }
    }

    public void fxn(jz jzVar, dx dxVar, com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh bhVar) {
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.gff = jzVar;
        this.rlu = dxVar;
        this.zu = bhVar;
        this.bh = "banner_ad";
        dxVar.addView(this, new ViewGroup.LayoutParams(-2, -2));
        rb();
    }

    private void fxn(je jeVar) {
        View view;
        jz jzVar = this.gff;
        if (jzVar != null) {
            int iPfi = jzVar.pfi();
            fxn fxnVarKg = kg(jeVar);
            if (fxnVarKg == null || (view = fxnVarKg.fxn) == null) {
                return;
            }
            addView(view);
            com.bytedance.sdk.openadsdk.core.bh.hm hmVar = fxnVarKg.gff;
            PAGLogoView pAGLogoView = fxnVarKg.hm;
            com.bytedance.sdk.openadsdk.core.bh.hm hmVar2 = fxnVarKg.rb;
            if (hmVar2 != null && this.gff.ud()) {
                wc.fxn((View) hmVar2, 0);
                com.bytedance.sdk.openadsdk.je.kg.kg().fxn((int) wc.fxn(rmu.fxn(), 11.0f, true), hmVar2, this.gff);
            }
            com.bytedance.sdk.openadsdk.core.rlu.kg.bh videoView = getVideoView();
            if (videoView != null) {
                this.ckl = videoView;
                videoView.setVideoAdLoadListener(this);
                this.ckl.setVideoAdInteractionListener(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(hmVar, FriendlyObstructionPurpose.CLOSE_AD));
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                arrayList.add(new Pair(pAGLogoView, friendlyObstructionPurpose));
                arrayList.add(new Pair(hmVar2, friendlyObstructionPurpose));
                this.ckl.fxn(arrayList);
                this.ckl.setAdCreativeClickListener(new bh.fxn() { // from class: com.bytedance.sdk.openadsdk.core.hm.jq.1
                    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh.fxn
                    public void fxn(View view2, int i) {
                        if (jq.this.je != null) {
                            jq.this.je.onAdClicked();
                        }
                    }
                });
            }
            if (pAGLogoView != null) {
                pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.jq.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.fxn(((com.bytedance.sdk.openadsdk.core.jq.fxn) jq.this).kg, ((com.bytedance.sdk.openadsdk.core.jq.fxn) jq.this).gff, ((com.bytedance.sdk.openadsdk.core.jq.fxn) jq.this).bh);
                    }
                });
            }
            if (hmVar != null) {
                hmVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.jq.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        jq.this.fxn();
                    }
                });
            }
            mvp mvpVar = fxnVarKg.kg;
            jz jzVar2 = this.gff;
            if (jzVar2 != null && jzVar2.jpi() != null && mvpVar != null) {
                int iDgx = this.gff.jpi().dgx();
                float fMvp = this.gff.jpi().mvp();
                if (iDgx > 0 && fMvp > 0.0f) {
                    mvpVar.setRatio(iDgx / fMvp);
                } else if (iPfi == 15) {
                    mvpVar.setRatio(0.5625f);
                } else if (iPfi == 5) {
                    mvpVar.setRatio(1.7777778f);
                } else {
                    mvpVar.setRatio(1.0f);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (videoView != null && mvpVar != null) {
                mvpVar.addView(videoView, layoutParams);
                videoView.setTag(520093762, Boolean.TRUE);
            }
            fxn((View) videoView, true);
            fxn((View) this, true);
            fxn(mvpVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.fxn
    public void fxn() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.rb;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.gff.gff gffVar = this.hm;
        if (gffVar != null) {
            gffVar.fxn();
        } else {
            TTDelegateActivity.fxn(this.gff, this.xdg);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void fxn(long j, long j2) {
        this.rmu = j;
    }
}
