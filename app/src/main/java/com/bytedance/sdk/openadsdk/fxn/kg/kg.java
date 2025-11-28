package com.bytedance.sdk.openadsdk.fxn.kg;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rlu.kg.bh;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.xdg;
import com.bytedance.sdk.openadsdk.multipro.kg.fxn;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.List;

/* loaded from: classes4.dex */
public class kg extends tw implements gff.InterfaceC0124gff, gff.hm, fxn.InterfaceC0223fxn {
    private boolean dgx;
    private boolean hie;
    private final com.bytedance.sdk.openadsdk.multipro.kg.fxn jq;
    private AdSlot mvp;
    private long rlu;
    private gff tw;

    /* renamed from: com.bytedance.sdk.openadsdk.fxn.kg.kg$1 */
    public class AnonymousClass1 implements bh.fxn {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh.fxn
        public void fxn(View view, int i) {
            xdg xdgVar = kg.this.fxn;
            if (xdgVar != null) {
                xdgVar.fxn(view, i);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.fxn.kg.kg$2 */
    public class AnonymousClass2 implements bh.kg {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh.kg
        public void fxn(boolean z, long j, long j2, long j3, boolean z2) {
            kg.this.jq.fxn = z;
            kg.this.jq.rb = j;
            kg.this.jq.bh = j2;
            kg.this.jq.f20205sg = j3;
            kg.this.jq.hm = z2;
        }
    }

    public kg(@NonNull Context context, @NonNull jz jzVar, int i, AdSlot adSlot) {
        super(context, jzVar, i, true);
        this.hie = false;
        this.dgx = true;
        this.rb = i;
        this.mvp = adSlot;
        this.jq = new com.bytedance.sdk.openadsdk.multipro.kg.fxn();
        fxn(this.bh);
        fxn("embeded_ad");
        this.hm.fxn(this);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.kg.fxn.InterfaceC0223fxn
    public com.bytedance.sdk.openadsdk.multipro.kg.fxn bh() {
        return this.jq;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void e_() {
        gff gffVar = this.tw;
        if (gffVar != null) {
            gffVar.fxn(this);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void f_() {
        gff gffVar = this.tw;
        if (gffVar != null) {
            gffVar.kg(this);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void g_() {
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void h_() {
        gff gffVar = this.tw;
        if (gffVar != null) {
            gffVar.gff(this);
        }
    }

    public View rb() {
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar;
        jz jzVar = this.kg;
        if (jzVar != null && this.gff != null) {
            if (jz.rb(jzVar)) {
                try {
                    bhVar = new com.bytedance.sdk.openadsdk.core.rlu.kg.bh(this.gff, this.kg, this.fxn.fxn());
                    jz jzVar2 = this.kg;
                    if (jzVar2 != null && jzVar2.ew()) {
                        com.bytedance.sdk.openadsdk.core.mvp.bh bhVarFxn = bhVar.fxn((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        fxn fxnVar = this.hm;
                        if (fxnVar != null) {
                            fxnVar.fxn(bhVarFxn);
                        }
                    }
                    this.fxn.fxn(bhVar.getNativeVideoController());
                    fxn fxnVar2 = this.hm;
                    if (fxnVar2 != null) {
                        fxnVar2.fxn(bhVar);
                    }
                    bhVar.setVideoAdClickListenerTTNativeAd(this);
                    bhVar.setAdCreativeClickListener(new bh.fxn() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.kg.1
                        public AnonymousClass1() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh.fxn
                        public void fxn(View view, int i) {
                            xdg xdgVar = kg.this.fxn;
                            if (xdgVar != null) {
                                xdgVar.fxn(view, i);
                            }
                        }
                    });
                    bhVar.setControllerStatusCallBack(new bh.kg() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.kg.2
                        public AnonymousClass2() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh.kg
                        public void fxn(boolean z, long j, long j2, long j3, boolean z2) {
                            kg.this.jq.fxn = z;
                            kg.this.jq.rb = j;
                            kg.this.jq.bh = j2;
                            kg.this.jq.f20205sg = j3;
                            kg.this.jq.hm = z2;
                        }
                    });
                    bhVar.setVideoAdLoadListener(this);
                    bhVar.setVideoAdInteractionListener(this);
                    if (5 == this.rb) {
                        bhVar.setIsAutoPlay(this.hie ? this.mvp.isAutoPlay() : this.dgx);
                    } else {
                        bhVar.setIsAutoPlay(this.dgx);
                    }
                    bhVar.fxn(rmu.hm().kg(String.valueOf(this.bh)), "feedGetAdView");
                } catch (Exception e) {
                    ApmHelper.reportCustomError("", "getAdView null", e);
                }
                if (!jz.rb(this.kg) && bhVar != null && bhVar.fxn(0L, true, false)) {
                    return bhVar;
                }
                ApmHelper.reportCustomError(this.kg.pfi() + "," + bhVar, "getAdView null", new RuntimeException());
            } else {
                bhVar = null;
                if (!jz.rb(this.kg)) {
                }
                ApmHelper.reportCustomError(this.kg.pfi() + "," + bhVar, "getAdView null", new RuntimeException());
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.fxn.kg.tw, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        fxn fxnVar = this.hm;
        if (fxnVar != null) {
            fxnVar.mvp();
        }
    }

    private void fxn(int i) {
        int iKg = rmu.hm().kg(i);
        int iGff = je.gff(rmu.fxn());
        if (3 == iKg) {
            this.hie = false;
            this.dgx = false;
        } else {
            if (1 == iKg && qhf.hm(iGff)) {
                this.hie = false;
            } else if (2 == iKg) {
                if (qhf.rb(iGff) || qhf.hm(iGff) || qhf.bh(iGff)) {
                    this.hie = false;
                }
            } else if (4 == iKg) {
                this.hie = true;
            } else if (5 == iKg && (qhf.hm(iGff) || qhf.bh(iGff))) {
            }
            this.dgx = true;
        }
        fxn fxnVar = this.hm;
        if (fxnVar != null) {
            fxnVar.fxn(this.hie);
        }
    }

    public kg(@NonNull Context context, @NonNull jz jzVar, int i, AdSlot adSlot, fxn fxnVar, xdg xdgVar) {
        super(context, jzVar, i, false);
        this.hie = false;
        this.dgx = true;
        this.hm = fxnVar;
        this.fxn = xdgVar;
        this.rb = i;
        this.mvp = adSlot;
        this.jq = new com.bytedance.sdk.openadsdk.multipro.kg.fxn();
        fxn(this.bh);
        fxn("embeded_ad");
        fxnVar.fxn(this);
    }

    public void fxn(gff gffVar) {
        this.tw = gffVar;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.hm
    public void fxn(int i, int i2) {
        gff gffVar = this.tw;
        if (gffVar != null) {
            gffVar.fxn(i, i2);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.InterfaceC0124gff
    public void fxn(long j, long j2) {
        this.rlu = j;
    }

    @Override // com.bytedance.sdk.openadsdk.fxn.kg.tw
    public void fxn(String str) {
        super.fxn(str);
    }
}
