package com.bytedance.sdk.openadsdk.component.kg;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.common.bh;
import com.bytedance.sdk.openadsdk.core.dx;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.core.model.gff;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.mve;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.tw;
import com.bytedance.sdk.openadsdk.core.ums;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.kg;
import com.bytedance.sdk.openadsdk.utils.swx;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class fxn {
    private static volatile fxn fxn;
    private final iwp kg = rmu.gff();

    private fxn() {
    }

    public static fxn fxn() {
        if (fxn == null) {
            synchronized (fxn.class) {
                try {
                    if (fxn == null) {
                        fxn = new fxn();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public void fxn(final Context context, final AdSlot adSlot, final bh bhVar) {
        final swx swxVarKg = swx.kg();
        if (kg.fxn()) {
            this.kg.fxn(adSlot, new mve(), 5, (dx) new ums() { // from class: com.bytedance.sdk.openadsdk.component.kg.fxn.1
                @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(int i, String str) {
                    bhVar.onError(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, gff gffVar) {
                    fxn.this.fxn(fxnVar, gffVar, context, adSlot, bhVar, swxVarKg);
                }
            });
        } else {
            this.kg.fxn(adSlot, new mve(), 5, new iwp.fxn() { // from class: com.bytedance.sdk.openadsdk.component.kg.fxn.2
                @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(int i, String str) {
                    bhVar.onError(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, gff gffVar) {
                    fxn.this.fxn(fxnVar, gffVar, context, adSlot, bhVar, swxVarKg);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, gff gffVar, Context context, AdSlot adSlot, bh bhVar, swx swxVar) {
        if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
            List<jz> listHm = fxnVar.hm();
            ArrayList arrayList = new ArrayList(listHm.size());
            for (jz jzVar : listHm) {
                if (jz.rb(jzVar) || (jzVar != null && jzVar.rni())) {
                    PAGNativeAd pAGNativeAdFxn = fxn(context, jzVar, adSlot);
                    if (bhVar instanceof PAGNativeAdLoadListener) {
                        arrayList.add(pAGNativeAdFxn);
                    }
                }
                if (jz.rb(jzVar) && jzVar.zc() != null && jzVar.zc().dgx() != null) {
                    if (rmu.hm().hm(String.valueOf(jzVar.xs())) && rmu.hm().np()) {
                        if (jzVar.zc() != null) {
                            jzVar.zc().bh(1);
                        }
                        if (jzVar.tut() != null) {
                            jzVar.tut().bh(1);
                        }
                        com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(CacheDirFactory.getICacheDir(jzVar.yhx()).gff(), jzVar);
                        kgVarFxn.fxn("material_meta", jzVar);
                        kgVarFxn.fxn("ad_slot", adSlot);
                        com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.fxn(kgVarFxn, null);
                    }
                    IPMiBroadcastReceiver.fxn(context, jzVar);
                }
            }
            boolean z = bhVar instanceof PAGNativeAdLoadListener;
            if (z && !arrayList.isEmpty()) {
                if (adSlot != null && !TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.ckl.gff.fxn(listHm.get(0), swxVar.hm());
                }
                if (z) {
                    ((PAGNativeAdLoadListener) bhVar).onAdLoaded(arrayList.get(0));
                }
                if (gffVar.rb() == null || gffVar.rb().isEmpty()) {
                    return;
                }
                gffVar.gff(4);
                gff.fxn(gffVar);
                return;
            }
            bhVar.onError(-4, tw.fxn(-4));
            gffVar.fxn(-4);
            gffVar.gff(4);
            gff.fxn(gffVar);
            return;
        }
        bhVar.onError(-3, tw.fxn(-3));
        gffVar.fxn(-3);
        gffVar.gff(4);
        gff.fxn(gffVar);
    }

    private PAGNativeAd fxn(Context context, jz jzVar, AdSlot adSlot) {
        if (jzVar.qn() != 2) {
            return new com.bytedance.sdk.openadsdk.fxn.kg.kg(context, jzVar, 5, adSlot);
        }
        if (jzVar.zc() != null) {
            return new com.bytedance.sdk.openadsdk.fxn.kg.fxn.kg(context, jzVar, adSlot);
        }
        return new com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff(context, jzVar, adSlot);
    }
}
