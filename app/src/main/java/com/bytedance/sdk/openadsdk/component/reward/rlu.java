package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.component.utils.ke;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.mve;
import com.bytedance.sdk.openadsdk.core.model.uhw;
import com.bytedance.sdk.openadsdk.core.rlu.gff.fxn;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.ums;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rlu {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile rlu fxn;
    private final Context kg;
    private com.bytedance.sdk.component.tw.tw rb;
    private final AtomicBoolean gff = new AtomicBoolean(false);
    private final List<kg> hm = Collections.synchronizedList(new ArrayList());
    private final ke.fxn bh = new ke.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.rlu.2
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.component.utils.ke.fxn
        public void fxn(Context context, Intent intent, boolean z, int i) {
            if (z) {
                if (rlu.this.rb == null) {
                    rlu rluVar = rlu.this;
                    rluVar.rb = new com.bytedance.sdk.openadsdk.component.reward.kg("net connect task", rluVar.hm);
                }
                com.bytedance.sdk.component.utils.jq.fxn().post(rlu.this.rb);
            }
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$1 */
    public class AnonymousClass1 extends ums {
        boolean fxn = false;
        final /* synthetic */ AdSlot kg;

        public AnonymousClass1(AdSlot adSlot) {
            adSlot = adSlot;
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(int i, String str) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
        public String fxn() {
            return mvp.fxn(rlu.this.kg).fxn(adSlot.getCodeId(), false);
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
        public boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            boolean zFxn = mvp.fxn(rlu.this.kg).fxn(fxnVar);
            this.fxn = zFxn;
            return zFxn;
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
            if (this.fxn || fxnVar.hm() == null || fxnVar.hm().isEmpty()) {
                return;
            }
            rlu.this.fxn(fxnVar, new ckl(rlu.this.kg, fxnVar, adSlot), adSlot, true, (PAGRewardedAdLoadListener) null);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$10 */
    public class AnonymousClass10 implements Runnable {
        final /* synthetic */ boolean fxn;
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn gff;
        final /* synthetic */ AdSlot kg;

        public AnonymousClass10(boolean z, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            z = z;
            adSlot = adSlot;
            fxnVar = fxnVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            int iKg = rb.kg();
            if (!z) {
                if (iKg == 2) {
                    mvp.fxn(rlu.this.kg).fxn(adSlot, fxnVar);
                    rlu.this.hm(adSlot);
                    return;
                }
                return;
            }
            if (iKg == 2) {
                rlu.this.hm(adSlot);
            } else if (iKg == 1) {
                mvp.fxn(rlu.this.kg).fxn(adSlot.getCodeId(), (jz) null);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$2 */
    public class AnonymousClass2 implements ke.fxn {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.component.utils.ke.fxn
        public void fxn(Context context, Intent intent, boolean z, int i) {
            if (z) {
                if (rlu.this.rb == null) {
                    rlu rluVar = rlu.this;
                    rluVar.rb = new com.bytedance.sdk.openadsdk.component.reward.kg("net connect task", rluVar.hm);
                }
                com.bytedance.sdk.component.utils.jq.fxn().post(rlu.this.rb);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$3 */
    public class AnonymousClass3 implements iwp.fxn {
        final /* synthetic */ AdSlot fxn;

        public AnonymousClass3(AdSlot adSlot) {
            adSlot = adSlot;
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(int i, String str) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
            if (fxnVar.hm() == null || fxnVar.hm().isEmpty()) {
                return;
            }
            rlu.this.fxn(fxnVar, new ckl(rlu.this.kg, fxnVar, adSlot), adSlot, true, (PAGRewardedAdLoadListener) null);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$5 */
    public class AnonymousClass5 implements fxn.InterfaceC0201fxn {
        final /* synthetic */ int fxn;

        public AnonymousClass5(int i) {
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.InterfaceC0201fxn
        public void fxn(boolean z) {
            dx.fxn("RewardVideoLoadManager", "onCachedResponse: i=" + i + ", isSuccess=" + z);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$8 */
    public class AnonymousClass8 implements fxn.InterfaceC0201fxn {
        final /* synthetic */ int fxn;

        public AnonymousClass8(int i) {
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.InterfaceC0201fxn
        public void fxn(boolean z) {
            dx.fxn("RewardVideoLoadManager", "onCachedResponse: i=" + i + ", isSuccess=" + z);
        }
    }

    public static class fxn implements PAGRewardedAdLoadListener {
        private final Context fxn;
        private final com.bytedance.sdk.openadsdk.core.model.fxn gff;
        private final PAGRewardedAdLoadListener hm;
        private final AdSlot kg;
        private final boolean rb;

        public fxn(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, boolean z) {
            this.fxn = context;
            this.kg = adSlot;
            this.gff = fxnVar;
            this.hm = pAGRewardedAdLoadListener;
            this.rb = z;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: fxn */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            rlu.fxn(this.fxn).fxn(this.kg, this.gff, this.hm, pAGRewardedAd, this.rb);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bh
        public void onError(int i, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = this.hm;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(i, str);
            }
        }
    }

    public static class gff implements PAGRewardedAdLoadListener {
        private final PAGRewardedAdLoadListener fxn;
        private final AtomicInteger gff;
        private final com.bytedance.sdk.openadsdk.core.model.fxn hm;
        private final AtomicBoolean kg;

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$gff$1 */
        public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.ckl.kg {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            @Nullable
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("req_id", gff.this.hm.kg());
                return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("choose_ad_load_error").kg(jSONObject.toString());
            }
        }

        public /* synthetic */ gff(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, AnonymousClass1 anonymousClass1) {
            this(pAGRewardedAdLoadListener, fxnVar);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bh
        public void onError(int i, String str) {
            if (this.gff.decrementAndGet() > 0 || this.fxn == null || !this.kg.compareAndSet(false, true)) {
                return;
            }
            this.fxn.onError(i, str);
            com.bytedance.sdk.openadsdk.ckl.gff.fxn("choose_ad_load_error", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.rlu.gff.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.kg
                @Nullable
                public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", gff.this.hm.kg());
                    return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("choose_ad_load_error").kg(jSONObject.toString());
                }
            });
        }

        private gff(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            this.kg = new AtomicBoolean(false);
            this.fxn = pAGRewardedAdLoadListener;
            this.hm = fxnVar;
            this.gff = new AtomicInteger(fxn());
        }

        private int fxn() {
            if (!this.hm.rb()) {
                return 0;
            }
            int i = 0;
            for (int i2 = 0; i2 < this.hm.hm().size(); i2++) {
                jz jzVar = this.hm.hm().get(i2);
                if (jzVar != null && !ggo.gff(jzVar) && jzVar.zc() != null) {
                    i++;
                }
            }
            return i;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: fxn */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            this.gff.decrementAndGet();
            if (this.fxn == null || !this.kg.compareAndSet(false, true)) {
                return;
            }
            this.fxn.onAdLoaded(pAGRewardedAd);
        }
    }

    public static class kg extends com.bytedance.sdk.component.tw.tw {
        final jz fxn;
        final com.bytedance.sdk.openadsdk.core.model.fxn gff;
        final AdSlot kg;

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$kg$1 */
        public class AnonymousClass1 extends com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg {
            public AnonymousClass1() {
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
                mvp mvpVarFxn = mvp.fxn(rmu.fxn());
                kg kgVar = kg.this;
                mvpVarFxn.fxn(kgVar.kg, kgVar.gff);
            }
        }

        public kg(jz jzVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            super("Reward Task");
            this.fxn = jzVar;
            this.kg = adSlot;
            this.gff = fxnVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            jz jzVar = this.fxn;
            if (jzVar == null || jzVar.zc() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(CacheDirFactory.getICacheDir(this.fxn.yhx()).fxn(), this.fxn);
            kgVarFxn.fxn("material_meta", this.fxn);
            kgVarFxn.fxn("ad_slot", this.kg);
            com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.fxn(kgVarFxn, new com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.rlu.kg.1
                public AnonymousClass1() {
                }

                @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
                }

                @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
                    mvp mvpVarFxn = mvp.fxn(rmu.fxn());
                    kg kgVar = kg.this;
                    mvpVarFxn.fxn(kgVar.kg, kgVar.gff);
                }
            });
        }
    }

    private rlu(Context context) {
        this.kg = context == null ? rmu.fxn() : context.getApplicationContext();
        kg();
    }

    private void hm(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.ckl.hm()) {
            com.bykv.vk.openvk.fxn.fxn.fxn.sg.kg.fxn(adSlot.getBidAdm());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        mve mveVar = new mve();
        mveVar.kg = 1;
        if (rmu.hm().dgx(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            mveVar.jq = 2;
        }
        rmu.gff().fxn(adSlot, mveVar, 7, new iwp.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.rlu.7
            final /* synthetic */ PAGRewardedAdLoadListener fxn;
            final /* synthetic */ long gff;
            final /* synthetic */ AdSlot kg;

            public AnonymousClass7(PAGRewardedAdLoadListener pAGRewardedAdLoadListener2, AdSlot adSlot2, long jCurrentTimeMillis2) {
                pAGRewardedAdLoadListener = pAGRewardedAdLoadListener2;
                adSlot = adSlot2;
                j = jCurrentTimeMillis2;
            }

            @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(int i, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2;
                if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
                    ckl cklVar = new ckl(rlu.this.kg, fxnVar, adSlot);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.dx.fxn.hm.fxn().fxn(fxnVar.hm().isEmpty() ? null : fxnVar.hm().get(0));
                        com.bytedance.sdk.openadsdk.ckl.gff.fxn(fxnVar.bh(), System.currentTimeMillis() - j);
                    }
                    if (pAGRewardedAdLoadListener == null || rmu.hm().rmu() != 0) {
                        fxnVar2 = fxnVar;
                    } else {
                        rlu.this.fxn(adSlot, fxnVar, pAGRewardedAdLoadListener, (PAGRewardedAd) cklVar.fxn(), false);
                        fxnVar2 = fxnVar;
                    }
                    rlu.this.fxn(fxnVar2, cklVar, adSlot, false, pAGRewardedAdLoadListener);
                    return;
                }
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.tw.fxn(-3));
                    gffVar.fxn(-3);
                    gffVar.gff(6);
                    com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
                }
            }
        });
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.rb != null) {
            try {
                com.bytedance.sdk.component.utils.jq.fxn().removeCallbacks(this.rb);
            } catch (Exception unused) {
            }
            this.rb = null;
        }
        gff();
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$4 */
    public class AnonymousClass4 extends ums {
        boolean fxn = false;
        final /* synthetic */ AdSlot gff;
        final /* synthetic */ long hm;
        final /* synthetic */ PAGRewardedAdLoadListener kg;

        public AnonymousClass4(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, AdSlot adSlot, long j) {
            pAGRewardedAdLoadListener = pAGRewardedAdLoadListener;
            adSlot = adSlot;
            j = j;
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(int i, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = pAGRewardedAdLoadListener;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(i, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
            com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2;
            if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
                ckl cklVar = new ckl(rlu.this.kg, fxnVar, adSlot);
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.dx.fxn.hm.fxn().fxn(fxnVar.hm().isEmpty() ? null : fxnVar.hm().get(0));
                    com.bytedance.sdk.openadsdk.ckl.gff.fxn(fxnVar.bh(), System.currentTimeMillis() - j);
                }
                if (pAGRewardedAdLoadListener == null || rmu.hm().rmu() != 0) {
                    fxnVar2 = fxnVar;
                } else {
                    rlu.this.fxn(adSlot, fxnVar, pAGRewardedAdLoadListener, cklVar.fxn(), this.fxn);
                    fxnVar2 = fxnVar;
                }
                rlu.this.fxn(fxnVar2, cklVar, adSlot, false, pAGRewardedAdLoadListener);
                return;
            }
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = pAGRewardedAdLoadListener;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(-3, com.bytedance.sdk.openadsdk.core.tw.fxn(-3));
                gffVar.fxn(-3);
                gffVar.gff(6);
                com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
        public String fxn() {
            if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                return null;
            }
            String strFxn = mvp.fxn(rlu.this.kg).fxn(adSlot.getCodeId(), true);
            if (TextUtils.isEmpty(strFxn)) {
                return null;
            }
            return strFxn;
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
        public boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            boolean zFxn = mvp.fxn(rlu.this.kg).fxn(fxnVar);
            this.fxn = zFxn;
            return zFxn;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$7 */
    public class AnonymousClass7 implements iwp.fxn {
        final /* synthetic */ PAGRewardedAdLoadListener fxn;
        final /* synthetic */ long gff;
        final /* synthetic */ AdSlot kg;

        public AnonymousClass7(PAGRewardedAdLoadListener pAGRewardedAdLoadListener2, AdSlot adSlot2, long jCurrentTimeMillis2) {
            pAGRewardedAdLoadListener = pAGRewardedAdLoadListener2;
            adSlot = adSlot2;
            j = jCurrentTimeMillis2;
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(int i, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
            if (pAGRewardedAdLoadListener2 != null) {
                pAGRewardedAdLoadListener2.onError(i, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
            com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2;
            if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
                ckl cklVar = new ckl(rlu.this.kg, fxnVar, adSlot);
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.dx.fxn.hm.fxn().fxn(fxnVar.hm().isEmpty() ? null : fxnVar.hm().get(0));
                    com.bytedance.sdk.openadsdk.ckl.gff.fxn(fxnVar.bh(), System.currentTimeMillis() - j);
                }
                if (pAGRewardedAdLoadListener == null || rmu.hm().rmu() != 0) {
                    fxnVar2 = fxnVar;
                } else {
                    rlu.this.fxn(adSlot, fxnVar, pAGRewardedAdLoadListener, (PAGRewardedAd) cklVar.fxn(), false);
                    fxnVar2 = fxnVar;
                }
                rlu.this.fxn(fxnVar2, cklVar, adSlot, false, pAGRewardedAdLoadListener);
                return;
            }
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
            if (pAGRewardedAdLoadListener2 != null) {
                pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.tw.fxn(-3));
                gffVar.fxn(-3);
                gffVar.gff(6);
                com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
            }
        }
    }

    private void gff(AdSlot adSlot) {
        if (mvp.fxn(this.kg).kg(adSlot.getCodeId(), false) != null) {
            return;
        }
        mve mveVar = new mve();
        mveVar.kg = 2;
        if (rmu.hm().dgx(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            mveVar.jq = 2;
        }
        rmu.gff().fxn(adSlot, mveVar, 7, new iwp.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.rlu.3
            final /* synthetic */ AdSlot fxn;

            public AnonymousClass3(AdSlot adSlot2) {
                adSlot = adSlot2;
            }

            @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                if (fxnVar.hm() == null || fxnVar.hm().isEmpty()) {
                    return;
                }
                rlu.this.fxn(fxnVar, new ckl(rlu.this.kg, fxnVar, adSlot), adSlot, true, (PAGRewardedAdLoadListener) null);
            }
        });
    }

    private void kg(AdSlot adSlot) {
        mve mveVar = new mve();
        mveVar.kg = 2;
        if (rmu.hm().dgx(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            mveVar.jq = 2;
        }
        rmu.gff().fxn(adSlot, mveVar, 7, (com.bytedance.sdk.openadsdk.core.dx) new ums() { // from class: com.bytedance.sdk.openadsdk.component.reward.rlu.1
            boolean fxn = false;
            final /* synthetic */ AdSlot kg;

            public AnonymousClass1(AdSlot adSlot2) {
                adSlot = adSlot2;
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
            public String fxn() {
                return mvp.fxn(rlu.this.kg).fxn(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
            public boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
                boolean zFxn = mvp.fxn(rlu.this.kg).fxn(fxnVar);
                this.fxn = zFxn;
                return zFxn;
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                if (this.fxn || fxnVar.hm() == null || fxnVar.hm().isEmpty()) {
                    return;
                }
                rlu.this.fxn(fxnVar, new ckl(rlu.this.kg, fxnVar, adSlot), adSlot, true, (PAGRewardedAdLoadListener) null);
            }
        });
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$6 */
    public class AnonymousClass6 extends com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg {
        final /* synthetic */ gff fxn;
        final /* synthetic */ ckl kg;

        public AnonymousClass6(gff gffVar, ckl cklVar) {
            gffVar = gffVar;
            cklVar = cklVar;
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
            Log.d("RewardVideoLoadManager", "onVideoPreloadSuccess: ");
            if (gffVar == null || rmu.hm().rmu() != 1) {
                return;
            }
            gffVar.onAdLoaded(cklVar.fxn());
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
            if (gffVar == null || rmu.hm().rmu() != 1) {
                return;
            }
            gffVar.onError(i, str);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rlu$9 */
    public class AnonymousClass9 extends com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg {
        final /* synthetic */ ckl fxn;
        final /* synthetic */ AdSlot gff;
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn hm;
        final /* synthetic */ boolean kg;
        final /* synthetic */ gff rb;

        public AnonymousClass9(ckl cklVar, boolean z, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, gff gffVar) {
            cklVar = cklVar;
            z = z;
            adSlot = adSlot;
            fxnVar = fxnVar;
            gffVar = gffVar;
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
            cklVar.kg();
            if (z) {
                mvp.fxn(rlu.this.kg).fxn(adSlot, fxnVar);
            } else {
                if (gffVar == null || rmu.hm().rmu() != 1) {
                    return;
                }
                gffVar.onAdLoaded(cklVar.fxn());
            }
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
            if (gffVar == null || rmu.hm().rmu() != 1) {
                return;
            }
            gffVar.onError(i, str);
        }
    }

    public static rlu fxn(Context context) {
        if (fxn == null) {
            synchronized (rlu.class) {
                try {
                    if (fxn == null) {
                        fxn = new rlu(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    private void kg(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.ckl.hm()) {
            com.bykv.vk.openvk.fxn.fxn.fxn.sg.kg.fxn(adSlot.getBidAdm());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        mve mveVar = new mve();
        mveVar.kg = 1;
        if (rmu.hm().dgx(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            mveVar.jq = 2;
        }
        rmu.gff().fxn(adSlot, mveVar, 7, (com.bytedance.sdk.openadsdk.core.dx) new ums() { // from class: com.bytedance.sdk.openadsdk.component.reward.rlu.4
            boolean fxn = false;
            final /* synthetic */ AdSlot gff;
            final /* synthetic */ long hm;
            final /* synthetic */ PAGRewardedAdLoadListener kg;

            public AnonymousClass4(PAGRewardedAdLoadListener pAGRewardedAdLoadListener2, AdSlot adSlot2, long jCurrentTimeMillis2) {
                pAGRewardedAdLoadListener = pAGRewardedAdLoadListener2;
                adSlot = adSlot2;
                j = jCurrentTimeMillis2;
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(int i, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2;
                if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
                    ckl cklVar = new ckl(rlu.this.kg, fxnVar, adSlot);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.dx.fxn.hm.fxn().fxn(fxnVar.hm().isEmpty() ? null : fxnVar.hm().get(0));
                        com.bytedance.sdk.openadsdk.ckl.gff.fxn(fxnVar.bh(), System.currentTimeMillis() - j);
                    }
                    if (pAGRewardedAdLoadListener == null || rmu.hm().rmu() != 0) {
                        fxnVar2 = fxnVar;
                    } else {
                        rlu.this.fxn(adSlot, fxnVar, pAGRewardedAdLoadListener, cklVar.fxn(), this.fxn);
                        fxnVar2 = fxnVar;
                    }
                    rlu.this.fxn(fxnVar2, cklVar, adSlot, false, pAGRewardedAdLoadListener);
                    return;
                }
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.tw.fxn(-3));
                    gffVar.fxn(-3);
                    gffVar.gff(6);
                    com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
            public String fxn() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strFxn = mvp.fxn(rlu.this.kg).fxn(adSlot.getCodeId(), true);
                if (TextUtils.isEmpty(strFxn)) {
                    return null;
                }
                return strFxn;
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
            public boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
                boolean zFxn = mvp.fxn(rlu.this.kg).fxn(fxnVar);
                this.fxn = zFxn;
                return zFxn;
            }
        });
    }

    private void gff(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) throws JSONException {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVarKg;
        if (TextUtils.isEmpty(adSlot.getBidAdm()) && (fxnVarKg = mvp.fxn(this.kg).kg(adSlot.getCodeId(), true)) != null && fxnVarKg.rb()) {
            fxn(fxnVarKg, adSlot, pAGRewardedAdLoadListener);
        } else {
            hm(adSlot, pAGRewardedAdLoadListener);
        }
    }

    public void hm(AdSlot adSlot) {
        if (rb.kg() != 2) {
            return;
        }
        mvp.fxn(this.kg).fxn(adSlot.getCodeId());
    }

    public void fxn(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
            kg(adSlot);
        } else {
            gff(adSlot);
        }
    }

    private void gff() {
        if (this.gff.get()) {
            this.gff.set(false);
            try {
                ke.fxn(this.bh);
            } catch (Exception unused) {
            }
        }
    }

    public void fxn(String str, jz jzVar) {
        mvp.fxn(this.kg).fxn(str, jzVar);
    }

    private void kg() {
        if (this.gff.get()) {
            return;
        }
        this.gff.set(true);
        ke.fxn(this.bh, this.kg);
    }

    public void fxn() {
        try {
            mvp.fxn(this.kg).fxn();
        } catch (Throwable unused) {
        }
    }

    public void fxn(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) throws JSONException {
        if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
            kg(adSlot, pAGRewardedAdLoadListener);
        } else {
            gff(adSlot, pAGRewardedAdLoadListener);
        }
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) throws JSONException {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2;
        rlu rluVar;
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar3;
        AdSlot adSlot2;
        PAGRewardedAdLoadListener pAGRewardedAdLoadListener2;
        jz jzVarBh = fxnVar.bh();
        for (jz jzVar : fxnVar.hm()) {
            if (jzVar.rrd() == null) {
                jzVar.fxn(adSlot);
            }
        }
        ckl cklVar = new ckl(this.kg, fxnVar, adSlot);
        if (!ggo.gff(jzVarBh)) {
            cklVar.kg();
        }
        if (pAGRewardedAdLoadListener != null) {
            com.bytedance.sdk.openadsdk.core.mvp.gff.hm.fxn(fxnVar);
            if (rmu.hm().rmu() == 0) {
                rluVar = this;
                fxnVar3 = fxnVar;
                adSlot2 = adSlot;
                pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                rluVar.fxn(adSlot2, fxnVar3, pAGRewardedAdLoadListener2, (PAGRewardedAd) cklVar.fxn(), true);
            } else {
                rluVar = this;
                fxnVar3 = fxnVar;
                adSlot2 = adSlot;
                pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
            }
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener3 = pAGRewardedAdLoadListener2;
            AdSlot adSlot3 = adSlot2;
            com.bytedance.sdk.openadsdk.core.model.fxn fxnVar4 = fxnVar3;
            fxnVar2 = fxnVar4;
            gff gffVar = new gff(new fxn(rluVar.kg, adSlot3, fxnVar4, pAGRewardedAdLoadListener3, true), fxnVar2);
            for (int i = 0; i < fxnVar2.hm().size(); i++) {
                fxn(fxnVar2.hm().get(i), adSlot3, gffVar, cklVar);
                if (fxnVar2.hie()) {
                    break;
                }
            }
        } else {
            fxnVar2 = fxnVar;
        }
        for (int i2 = 0; i2 < fxnVar2.hm().size(); i2++) {
            com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(fxnVar2.hm().get(i2), new fxn.InterfaceC0201fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.rlu.5
                final /* synthetic */ int fxn;

                public AnonymousClass5(int i22) {
                    i = i22;
                }

                @Override // com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.InterfaceC0201fxn
                public void fxn(boolean z) {
                    dx.fxn("RewardVideoLoadManager", "onCachedResponse: i=" + i + ", isSuccess=" + z);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(com.bytedance.sdk.openadsdk.core.model.jz r4, com.bytedance.sdk.openadsdk.AdSlot r5, com.bytedance.sdk.openadsdk.component.reward.rlu.gff r6, com.bytedance.sdk.openadsdk.component.reward.ckl r7) {
        /*
            r3 = this;
            r0 = 0
            if (r6 == 0) goto Lf
            com.bytedance.sdk.openadsdk.core.settings.bh r1 = com.bytedance.sdk.openadsdk.core.rmu.hm()
            int r1 = r1.rmu()
            r2 = 1
            if (r1 != r2) goto Lf
            goto L10
        Lf:
            r2 = r0
        L10:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ggo.gff(r4)
            if (r1 != 0) goto L39
            int r1 = r4.yhx()
            com.bykv.vk.openvk.fxn.fxn.fxn.fxn.kg r1 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r1)
            java.lang.String r1 = r1.fxn()
            com.bytedance.sdk.openadsdk.core.rlu.fxn.kg r1 = com.bytedance.sdk.openadsdk.core.model.jz.fxn(r1, r4)
            java.lang.String r2 = "material_meta"
            r1.fxn(r2, r4)
            java.lang.String r4 = "ad_slot"
            r1.fxn(r4, r5)
            com.bytedance.sdk.openadsdk.component.reward.rlu$6 r4 = new com.bytedance.sdk.openadsdk.component.reward.rlu$6
            r4.<init>()
            com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.fxn(r1, r4)
            goto L3a
        L39:
            r0 = r2
        L3a:
            if (r0 == 0) goto L43
            com.bytedance.sdk.openadsdk.component.reward.tw r4 = r7.fxn()
            r6.onAdLoaded(r4)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.rlu.fxn(com.bytedance.sdk.openadsdk.core.model.jz, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.rlu$gff, com.bytedance.sdk.openadsdk.component.reward.ckl):void");
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, ckl cklVar, AdSlot adSlot, boolean z, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) throws JSONException {
        if (!z) {
            com.bytedance.sdk.openadsdk.rlu.fxn.fxn().fxn(fxnVar.bh());
        }
        AdSlot adSlot2 = adSlot;
        gff gffVar = new gff(new fxn(this.kg, adSlot2, fxnVar, pAGRewardedAdLoadListener, false), fxnVar);
        fxn(fxnVar);
        int i = 0;
        while (i < fxnVar.hm().size()) {
            jz jzVar = fxnVar.hm().get(i);
            int iFe = jzVar.fe();
            if (i == 0 && iFe == 43) {
                jzVar.zc().bh(0);
            }
            ckl cklVar2 = cklVar;
            boolean z2 = z;
            AdSlot adSlot3 = adSlot2;
            fxn(fxnVar, jzVar, cklVar2, adSlot3, z2, gffVar);
            adSlot2 = adSlot3;
            if (fxnVar.hie() && iFe != 43) {
                return;
            }
            i++;
            cklVar = cklVar2;
            z = z2;
        }
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) throws JSONException {
        uhw uhwVarMvp = fxnVar.mvp();
        int iXdg = fxnVar.hie() ? 10 : 1;
        if (uhwVarMvp != null) {
            iXdg = uhwVarMvp.xdg();
        }
        for (int i = 0; i < fxnVar.hm().size(); i++) {
            jz jzVar = fxnVar.hm().get(i);
            if (i >= iXdg) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(jzVar, new fxn.InterfaceC0201fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.rlu.8
                final /* synthetic */ int fxn;

                public AnonymousClass8(int i2) {
                    i = i2;
                }

                @Override // com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.InterfaceC0201fxn
                public void fxn(boolean z) {
                    dx.fxn("RewardVideoLoadManager", "onCachedResponse: i=" + i + ", isSuccess=" + z);
                }
            });
        }
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, jz jzVar, ckl cklVar, AdSlot adSlot, boolean z, gff gffVar) {
        ckl cklVar2;
        gff gffVar2;
        if (z && !ggo.gff(jzVar) && rmu.hm().uhw(adSlot.getCodeId()).hm == 1 && !je.hm(this.kg)) {
            fxn(new kg(jzVar, adSlot, fxnVar));
            return;
        }
        boolean z2 = false;
        boolean z3 = gffVar != null && rmu.hm().rmu() == 1;
        if (ggo.gff(jzVar)) {
            cklVar2 = cklVar;
            gffVar2 = gffVar;
            if (z) {
                mvp.fxn(this.kg).fxn(adSlot, fxnVar);
            }
        } else {
            if (jzVar.zc() != null) {
                com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(CacheDirFactory.getICacheDir(jzVar.yhx()).fxn(), jzVar);
                kgVarFxn.fxn("material_meta", jzVar);
                kgVarFxn.fxn("ad_slot", adSlot);
                cklVar2 = cklVar;
                gffVar2 = gffVar;
                com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.fxn(kgVarFxn, new com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.rlu.9
                    final /* synthetic */ ckl fxn;
                    final /* synthetic */ AdSlot gff;
                    final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn hm;
                    final /* synthetic */ boolean kg;
                    final /* synthetic */ gff rb;

                    public AnonymousClass9(ckl cklVar22, boolean z4, AdSlot adSlot2, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2, gff gffVar22) {
                        cklVar = cklVar22;
                        z = z4;
                        adSlot = adSlot2;
                        fxnVar = fxnVar2;
                        gffVar = gffVar22;
                    }

                    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar3, int i) {
                        cklVar.kg();
                        if (z) {
                            mvp.fxn(rlu.this.kg).fxn(adSlot, fxnVar);
                        } else {
                            if (gffVar == null || rmu.hm().rmu() != 1) {
                                return;
                            }
                            gffVar.onAdLoaded(cklVar.fxn());
                        }
                    }

                    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar3, int i, String str) {
                        if (gffVar == null || rmu.hm().rmu() != 1) {
                            return;
                        }
                        gffVar.onError(i, str);
                    }
                });
            } else {
                cklVar22 = cklVar;
                gffVar22 = gffVar;
                z2 = z3;
            }
            z3 = z2;
        }
        if (z3) {
            gffVar22.onAdLoaded(cklVar22.fxn());
        }
    }

    public void fxn(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, PAGRewardedAd pAGRewardedAd, boolean z) {
        com.bytedance.sdk.openadsdk.core.zu.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.rlu.10
            final /* synthetic */ boolean fxn;
            final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn gff;
            final /* synthetic */ AdSlot kg;

            public AnonymousClass10(boolean z2, AdSlot adSlot2, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2) {
                z = z2;
                adSlot = adSlot2;
                fxnVar = fxnVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                int iKg = rb.kg();
                if (!z) {
                    if (iKg == 2) {
                        mvp.fxn(rlu.this.kg).fxn(adSlot, fxnVar);
                        rlu.this.hm(adSlot);
                        return;
                    }
                    return;
                }
                if (iKg == 2) {
                    rlu.this.hm(adSlot);
                } else if (iKg == 1) {
                    mvp.fxn(rlu.this.kg).fxn(adSlot.getCodeId(), (jz) null);
                }
            }
        });
        if (pAGRewardedAdLoadListener != null) {
            pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
        }
    }

    private void fxn(kg kgVar) {
        if (kgVar == null) {
            return;
        }
        if (this.hm.size() > 0) {
            this.hm.remove(0);
        }
        this.hm.add(kgVar);
    }
}
