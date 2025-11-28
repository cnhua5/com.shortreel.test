package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.component.utils.ke;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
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
public class rb {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile rb fxn;
    private final Context kg;
    private com.bytedance.sdk.component.tw.tw rb;
    private final AtomicBoolean gff = new AtomicBoolean(false);
    private final List<gff> hm = Collections.synchronizedList(new ArrayList());
    private final ke.fxn bh = new ke.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.rb.2
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.component.utils.ke.fxn
        public void fxn(Context context, Intent intent, boolean z, int i) {
            if (z) {
                if (rb.this.rb == null) {
                    rb rbVar = rb.this;
                    rbVar.rb = new com.bytedance.sdk.openadsdk.component.reward.kg("fsv net connect task", rbVar.hm);
                }
                com.bytedance.sdk.component.utils.jq.fxn().post(rb.this.rb);
            }
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$1 */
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
            return hm.fxn(rb.this.kg).fxn(adSlot.getCodeId(), false);
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
        public boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            boolean zFxn = hm.fxn(rb.this.kg).fxn(fxnVar);
            this.fxn = zFxn;
            return zFxn;
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
            if (this.fxn || fxnVar.hm() == null || fxnVar.hm().isEmpty()) {
                return;
            }
            rb.this.fxn(fxnVar, new zu(rb.this.kg, fxnVar), adSlot, true, (PAGInterstitialAdLoadListener) null);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$2 */
    public class AnonymousClass2 implements ke.fxn {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.component.utils.ke.fxn
        public void fxn(Context context, Intent intent, boolean z, int i) {
            if (z) {
                if (rb.this.rb == null) {
                    rb rbVar = rb.this;
                    rbVar.rb = new com.bytedance.sdk.openadsdk.component.reward.kg("fsv net connect task", rbVar.hm);
                }
                com.bytedance.sdk.component.utils.jq.fxn().post(rb.this.rb);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$3 */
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
            rb.this.fxn(fxnVar, new zu(rb.this.kg, fxnVar), adSlot, true, (PAGInterstitialAdLoadListener) null);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$5 */
    public class AnonymousClass5 implements fxn.InterfaceC0201fxn {
        public AnonymousClass5() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.InterfaceC0201fxn
        public void fxn(boolean z) {
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ boolean fxn;
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn gff;
        final /* synthetic */ AdSlot kg;

        public AnonymousClass6(boolean z, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            z = z;
            adSlot = adSlot;
            fxnVar = fxnVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            int iKg = rb.kg();
            if (!z) {
                if (iKg == 2) {
                    hm.fxn(rb.this.kg).fxn(adSlot, fxnVar);
                    rb.this.hm(adSlot);
                    return;
                }
                return;
            }
            if (iKg == 2) {
                rb.this.hm(adSlot);
            } else if (iKg == 1) {
                hm.fxn(rb.this.kg).fxn(adSlot.getCodeId(), (jz) null);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$9 */
    public class AnonymousClass9 implements fxn.InterfaceC0201fxn {
        final /* synthetic */ int fxn;

        public AnonymousClass9(int i) {
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.InterfaceC0201fxn
        public void fxn(boolean z) {
            dx.fxn("ScreenVideoLoadM", "onCachedResponse: i=" + i + ", isSuccess=" + z);
        }
    }

    public static class fxn implements PAGInterstitialAdLoadListener {
        private final Context fxn;
        private final com.bytedance.sdk.openadsdk.core.model.fxn gff;
        private final PAGInterstitialAdLoadListener hm;
        private final AdSlot kg;
        private final boolean rb;

        public fxn(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, boolean z) {
            this.fxn = context;
            this.kg = adSlot;
            this.gff = fxnVar;
            this.hm = pAGInterstitialAdLoadListener;
            this.rb = z;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: fxn */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            rb.fxn(this.fxn).fxn(this.kg, this.gff, this.hm, pAGInterstitialAd, this.rb);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bh
        public void onError(int i, String str) {
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = this.hm;
            if (pAGInterstitialAdLoadListener != null) {
                pAGInterstitialAdLoadListener.onError(i, str);
            }
        }
    }

    public static class gff extends com.bytedance.sdk.component.tw.tw {
        final jz fxn;
        final com.bytedance.sdk.openadsdk.core.model.fxn gff;
        final AdSlot kg;

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$gff$1 */
        public class AnonymousClass1 extends com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg {
            public AnonymousClass1() {
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
                hm hmVarFxn = hm.fxn(rmu.fxn());
                gff gffVar2 = gff.this;
                hmVarFxn.fxn(gffVar2.kg, gffVar2.gff);
            }
        }

        public gff(jz jzVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            super("Fullscreen Task");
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
            com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.fxn(kgVarFxn, new com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.rb.gff.1
                public AnonymousClass1() {
                }

                @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
                }

                @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
                    hm hmVarFxn = hm.fxn(rmu.fxn());
                    gff gffVar2 = gff.this;
                    hmVarFxn.fxn(gffVar2.kg, gffVar2.gff);
                }
            });
        }
    }

    public static class kg implements PAGInterstitialAdLoadListener {
        private final PAGInterstitialAdLoadListener fxn;
        private final AtomicInteger gff;
        private final com.bytedance.sdk.openadsdk.core.model.fxn hm;
        private final AtomicBoolean kg;

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$kg$1 */
        public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.ckl.kg {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            @Nullable
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("req_id", kg.this.hm.kg());
                return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("choose_ad_load_error").kg(jSONObject.toString());
            }
        }

        public /* synthetic */ kg(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, AnonymousClass1 anonymousClass1) {
            this(pAGInterstitialAdLoadListener, fxnVar);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bh
        public void onError(int i, String str) {
            if (this.gff.decrementAndGet() > 0 || !this.kg.compareAndSet(false, true)) {
                return;
            }
            this.fxn.onError(i, str);
            com.bytedance.sdk.openadsdk.ckl.gff.fxn("choose_ad_load_error", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.rb.kg.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.kg
                @Nullable
                public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", kg.this.hm.kg());
                    return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("choose_ad_load_error").kg(jSONObject.toString());
                }
            });
        }

        private kg(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            this.kg = new AtomicBoolean(false);
            this.fxn = pAGInterstitialAdLoadListener;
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
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            this.gff.decrementAndGet();
            if (this.fxn == null || !this.kg.compareAndSet(false, true)) {
                return;
            }
            this.fxn.onAdLoaded(pAGInterstitialAd);
        }
    }

    private rb(Context context) {
        this.kg = context == null ? rmu.fxn() : context.getApplicationContext();
        gff();
    }

    private void hm(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        mve mveVar = new mve();
        mveVar.gff = 1;
        if (rmu.hm().dgx(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            mveVar.jq = 2;
        }
        rmu.gff().fxn(adSlot, mveVar, 8, new iwp.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.rb.8
            final /* synthetic */ PAGInterstitialAdLoadListener fxn;
            final /* synthetic */ long gff;
            final /* synthetic */ AdSlot kg;

            public AnonymousClass8(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2, AdSlot adSlot2, long jCurrentTimeMillis2) {
                pAGInterstitialAdLoadListener = pAGInterstitialAdLoadListener2;
                adSlot = adSlot2;
                j = jCurrentTimeMillis2;
            }

            @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(int i, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2;
                if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
                    zu zuVar = new zu(rb.this.kg, fxnVar);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.dx.fxn.hm.fxn().fxn(fxnVar.hm().isEmpty() ? null : fxnVar.hm().get(0));
                        com.bytedance.sdk.openadsdk.ckl.gff.fxn(fxnVar.bh(), System.currentTimeMillis() - j);
                    }
                    if (pAGInterstitialAdLoadListener == null || rmu.hm().rmu() != 0) {
                        fxnVar2 = fxnVar;
                    } else {
                        rb.this.fxn(adSlot, fxnVar, pAGInterstitialAdLoadListener, (PAGInterstitialAd) zuVar.fxn(), false);
                        fxnVar2 = fxnVar;
                    }
                    rb.this.fxn(fxnVar2, zuVar, adSlot, false, pAGInterstitialAdLoadListener);
                    return;
                }
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.tw.fxn(-3));
                    gffVar.fxn(-3);
                    gffVar.gff(5);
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
        hm();
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$4 */
    public class AnonymousClass4 extends ums {
        boolean fxn = false;
        final /* synthetic */ AdSlot gff;
        final /* synthetic */ long hm;
        final /* synthetic */ PAGInterstitialAdLoadListener kg;

        public AnonymousClass4(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, AdSlot adSlot, long j) {
            pAGInterstitialAdLoadListener = pAGInterstitialAdLoadListener;
            adSlot = adSlot;
            j = j;
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(int i, String str) {
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = pAGInterstitialAdLoadListener;
            if (pAGInterstitialAdLoadListener != null) {
                pAGInterstitialAdLoadListener.onError(i, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
            com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2;
            if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
                zu zuVar = new zu(rb.this.kg, fxnVar);
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.dx.fxn.hm.fxn().fxn(fxnVar.hm().isEmpty() ? null : fxnVar.hm().get(0));
                    com.bytedance.sdk.openadsdk.ckl.gff.fxn(fxnVar.bh(), System.currentTimeMillis() - j);
                }
                if (pAGInterstitialAdLoadListener == null || rmu.hm().rmu() != 0) {
                    fxnVar2 = fxnVar;
                } else {
                    rb.this.fxn(adSlot, fxnVar, pAGInterstitialAdLoadListener, zuVar.fxn(), this.fxn);
                    fxnVar2 = fxnVar;
                }
                rb.this.fxn(fxnVar2, zuVar, adSlot, false, pAGInterstitialAdLoadListener);
                return;
            }
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = pAGInterstitialAdLoadListener;
            if (pAGInterstitialAdLoadListener != null) {
                pAGInterstitialAdLoadListener.onError(-3, com.bytedance.sdk.openadsdk.core.tw.fxn(-3));
                gffVar.fxn(-3);
                gffVar.gff(5);
                com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
        public String fxn() {
            if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                return null;
            }
            String strFxn = hm.fxn(rb.this.kg).fxn(adSlot.getCodeId(), true);
            if (TextUtils.isEmpty(strFxn)) {
                return null;
            }
            return strFxn;
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
        public boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            boolean zFxn = hm.fxn(rb.this.kg).fxn(fxnVar);
            this.fxn = zFxn;
            return zFxn;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$7 */
    public class AnonymousClass7 extends com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg {
        final /* synthetic */ kg fxn;
        final /* synthetic */ zu kg;

        public AnonymousClass7(kg kgVar, zu zuVar) {
            kgVar = kgVar;
            zuVar = zuVar;
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
            if (kgVar == null || rmu.hm().rmu() != 1) {
                return;
            }
            kgVar.onAdLoaded(zuVar.fxn());
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
            if (kgVar == null || rmu.hm().rmu() != 1) {
                return;
            }
            kgVar.onError(i, str);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$8 */
    public class AnonymousClass8 implements iwp.fxn {
        final /* synthetic */ PAGInterstitialAdLoadListener fxn;
        final /* synthetic */ long gff;
        final /* synthetic */ AdSlot kg;

        public AnonymousClass8(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2, AdSlot adSlot2, long jCurrentTimeMillis2) {
            pAGInterstitialAdLoadListener = pAGInterstitialAdLoadListener2;
            adSlot = adSlot2;
            j = jCurrentTimeMillis2;
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(int i, String str) {
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
            if (pAGInterstitialAdLoadListener2 != null) {
                pAGInterstitialAdLoadListener2.onError(i, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
            com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2;
            if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
                zu zuVar = new zu(rb.this.kg, fxnVar);
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.dx.fxn.hm.fxn().fxn(fxnVar.hm().isEmpty() ? null : fxnVar.hm().get(0));
                    com.bytedance.sdk.openadsdk.ckl.gff.fxn(fxnVar.bh(), System.currentTimeMillis() - j);
                }
                if (pAGInterstitialAdLoadListener == null || rmu.hm().rmu() != 0) {
                    fxnVar2 = fxnVar;
                } else {
                    rb.this.fxn(adSlot, fxnVar, pAGInterstitialAdLoadListener, (PAGInterstitialAd) zuVar.fxn(), false);
                    fxnVar2 = fxnVar;
                }
                rb.this.fxn(fxnVar2, zuVar, adSlot, false, pAGInterstitialAdLoadListener);
                return;
            }
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
            if (pAGInterstitialAdLoadListener2 != null) {
                pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.tw.fxn(-3));
                gffVar.fxn(-3);
                gffVar.gff(5);
                com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
            }
        }
    }

    private void gff(AdSlot adSlot) {
        if (hm.fxn(this.kg).kg(adSlot.getCodeId(), false) != null) {
            return;
        }
        mve mveVar = new mve();
        mveVar.gff = 2;
        if (rmu.hm().dgx(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            mveVar.jq = 2;
        }
        rmu.gff().fxn(adSlot, mveVar, 8, new iwp.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.rb.3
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
                rb.this.fxn(fxnVar, new zu(rb.this.kg, fxnVar), adSlot, true, (PAGInterstitialAdLoadListener) null);
            }
        });
    }

    private void kg(AdSlot adSlot) {
        mve mveVar = new mve();
        mveVar.gff = 2;
        if (rmu.hm().dgx(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            mveVar.jq = 2;
        }
        rmu.gff().fxn(adSlot, mveVar, 8, (com.bytedance.sdk.openadsdk.core.dx) new ums() { // from class: com.bytedance.sdk.openadsdk.component.reward.rb.1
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
                return hm.fxn(rb.this.kg).fxn(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
            public boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
                boolean zFxn = hm.fxn(rb.this.kg).fxn(fxnVar);
                this.fxn = zFxn;
                return zFxn;
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                if (this.fxn || fxnVar.hm() == null || fxnVar.hm().isEmpty()) {
                    return;
                }
                rb.this.fxn(fxnVar, new zu(rb.this.kg, fxnVar), adSlot, true, (PAGInterstitialAdLoadListener) null);
            }
        });
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.rb$10 */
    public class AnonymousClass10 extends com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg {
        final /* synthetic */ zu fxn;
        final /* synthetic */ AdSlot gff;
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn hm;
        final /* synthetic */ boolean kg;
        final /* synthetic */ kg rb;

        public AnonymousClass10(zu zuVar, boolean z, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, kg kgVar) {
            zuVar = zuVar;
            z = z;
            adSlot = adSlot;
            fxnVar = fxnVar;
            kgVar = kgVar;
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
            zuVar.kg();
            if (z) {
                hm.fxn(rb.this.kg).fxn(adSlot, fxnVar);
            } else {
                if (kgVar == null || rmu.hm().rmu() != 1) {
                    return;
                }
                kgVar.onAdLoaded(zuVar.fxn());
            }
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
            if (kgVar == null || rmu.hm().rmu() != 1) {
                return;
            }
            kgVar.onError(i, str);
        }
    }

    public static rb fxn(Context context) {
        if (fxn == null) {
            synchronized (rb.class) {
                try {
                    if (fxn == null) {
                        fxn = new rb(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public void hm(AdSlot adSlot) {
        if (kg() != 2) {
            return;
        }
        hm.fxn(this.kg).fxn(adSlot.getCodeId());
    }

    private void kg(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        mve mveVar = new mve();
        mveVar.gff = 1;
        if (rmu.hm().dgx(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            mveVar.jq = 2;
        }
        rmu.gff().fxn(adSlot, mveVar, 8, (com.bytedance.sdk.openadsdk.core.dx) new ums() { // from class: com.bytedance.sdk.openadsdk.component.reward.rb.4
            boolean fxn = false;
            final /* synthetic */ AdSlot gff;
            final /* synthetic */ long hm;
            final /* synthetic */ PAGInterstitialAdLoadListener kg;

            public AnonymousClass4(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2, AdSlot adSlot2, long jCurrentTimeMillis2) {
                pAGInterstitialAdLoadListener = pAGInterstitialAdLoadListener2;
                adSlot = adSlot2;
                j = jCurrentTimeMillis2;
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(int i, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2;
                if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
                    zu zuVar = new zu(rb.this.kg, fxnVar);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.dx.fxn.hm.fxn().fxn(fxnVar.hm().isEmpty() ? null : fxnVar.hm().get(0));
                        com.bytedance.sdk.openadsdk.ckl.gff.fxn(fxnVar.bh(), System.currentTimeMillis() - j);
                    }
                    if (pAGInterstitialAdLoadListener == null || rmu.hm().rmu() != 0) {
                        fxnVar2 = fxnVar;
                    } else {
                        rb.this.fxn(adSlot, fxnVar, pAGInterstitialAdLoadListener, zuVar.fxn(), this.fxn);
                        fxnVar2 = fxnVar;
                    }
                    rb.this.fxn(fxnVar2, zuVar, adSlot, false, pAGInterstitialAdLoadListener);
                    return;
                }
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.tw.fxn(-3));
                    gffVar.fxn(-3);
                    gffVar.gff(5);
                    com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
            public String fxn() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strFxn = hm.fxn(rb.this.kg).fxn(adSlot.getCodeId(), true);
                if (TextUtils.isEmpty(strFxn)) {
                    return null;
                }
                return strFxn;
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
            public boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
                boolean zFxn = hm.fxn(rb.this.kg).fxn(fxnVar);
                this.fxn = zFxn;
                return zFxn;
            }
        });
    }

    private void gff(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) throws JSONException {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVarKg;
        if (TextUtils.isEmpty(adSlot.getBidAdm()) && (fxnVarKg = hm.fxn(this.kg).kg(adSlot.getCodeId(), true)) != null && fxnVarKg.rb()) {
            fxn(adSlot, fxnVarKg, pAGInterstitialAdLoadListener);
        } else {
            hm(adSlot, pAGInterstitialAdLoadListener);
        }
    }

    private void hm() {
        if (this.gff.get()) {
            this.gff.set(false);
            try {
                ke.fxn(this.bh);
            } catch (Exception unused) {
            }
        }
    }

    public void fxn() {
        try {
            hm.fxn(this.kg).fxn();
        } catch (Throwable unused) {
        }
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
            return;
        }
        this.gff.set(true);
        ke.fxn(this.bh, this.kg);
    }

    public static int kg() {
        return com.bytedance.sdk.openadsdk.ums.fxn.fxn("ivrv_load_ad_cache_strategy", 0);
    }

    public void fxn(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) throws JSONException {
        if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
            kg(adSlot, pAGInterstitialAdLoadListener);
        } else {
            gff(adSlot, pAGInterstitialAdLoadListener);
        }
    }

    private void fxn(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) throws JSONException {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2;
        rb rbVar;
        AdSlot adSlot2;
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar3;
        PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2;
        jz jzVarBh = fxnVar.bh();
        for (jz jzVar : fxnVar.hm()) {
            if (jzVar.rrd() == null) {
                jzVar.fxn(adSlot);
            }
        }
        zu zuVar = new zu(this.kg, fxnVar);
        if (!ggo.gff(jzVarBh)) {
            zuVar.kg();
        }
        if (pAGInterstitialAdLoadListener != null) {
            com.bytedance.sdk.openadsdk.core.mvp.gff.hm.fxn(fxnVar);
            if (rmu.hm().rmu() == 0) {
                rbVar = this;
                adSlot2 = adSlot;
                fxnVar3 = fxnVar;
                pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                rbVar.fxn(adSlot2, fxnVar3, pAGInterstitialAdLoadListener2, (PAGInterstitialAd) zuVar.fxn(), true);
            } else {
                rbVar = this;
                adSlot2 = adSlot;
                fxnVar3 = fxnVar;
                pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
            }
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener3 = pAGInterstitialAdLoadListener2;
            AdSlot adSlot3 = adSlot2;
            com.bytedance.sdk.openadsdk.core.model.fxn fxnVar4 = fxnVar3;
            fxnVar2 = fxnVar4;
            kg kgVar = new kg(new fxn(rbVar.kg, adSlot3, fxnVar4, pAGInterstitialAdLoadListener3, true), fxnVar2);
            for (int i = 0; i < fxnVar2.hm().size(); i++) {
                fxn(fxnVar2.hm().get(i), adSlot3, kgVar, zuVar);
                if (fxnVar2.hie()) {
                    break;
                }
            }
        } else {
            fxnVar2 = fxnVar;
        }
        for (int i2 = 0; i2 < fxnVar2.hm().size(); i2++) {
            com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(fxnVar2.hm().get(i2), new fxn.InterfaceC0201fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.rb.5
                public AnonymousClass5() {
                }

                @Override // com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.InterfaceC0201fxn
                public void fxn(boolean z) {
                }
            });
        }
    }

    public void fxn(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, PAGInterstitialAd pAGInterstitialAd, boolean z) {
        com.bytedance.sdk.openadsdk.core.zu.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.rb.6
            final /* synthetic */ boolean fxn;
            final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn gff;
            final /* synthetic */ AdSlot kg;

            public AnonymousClass6(boolean z2, AdSlot adSlot2, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2) {
                z = z2;
                adSlot = adSlot2;
                fxnVar = fxnVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                int iKg = rb.kg();
                if (!z) {
                    if (iKg == 2) {
                        hm.fxn(rb.this.kg).fxn(adSlot, fxnVar);
                        rb.this.hm(adSlot);
                        return;
                    }
                    return;
                }
                if (iKg == 2) {
                    rb.this.hm(adSlot);
                } else if (iKg == 1) {
                    hm.fxn(rb.this.kg).fxn(adSlot.getCodeId(), (jz) null);
                }
            }
        });
        if (pAGInterstitialAdLoadListener != null) {
            pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(com.bytedance.sdk.openadsdk.core.model.jz r4, com.bytedance.sdk.openadsdk.AdSlot r5, com.bytedance.sdk.openadsdk.component.reward.rb.kg r6, com.bytedance.sdk.openadsdk.component.reward.zu r7) {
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
            if (r1 != 0) goto L3f
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.jz.rb(r4)
            if (r1 == 0) goto L3f
            int r1 = r4.yhx()
            com.bykv.vk.openvk.fxn.fxn.fxn.fxn.kg r1 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r1)
            java.lang.String r1 = r1.fxn()
            com.bytedance.sdk.openadsdk.core.rlu.fxn.kg r1 = com.bytedance.sdk.openadsdk.core.model.jz.fxn(r1, r4)
            java.lang.String r2 = "material_meta"
            r1.fxn(r2, r4)
            java.lang.String r4 = "ad_slot"
            r1.fxn(r4, r5)
            com.bytedance.sdk.openadsdk.component.reward.rb$7 r4 = new com.bytedance.sdk.openadsdk.component.reward.rb$7
            r4.<init>()
            com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.fxn(r1, r4)
            goto L40
        L3f:
            r0 = r2
        L40:
            if (r0 == 0) goto L49
            com.bytedance.sdk.openadsdk.component.reward.bh r4 = r7.fxn()
            r6.onAdLoaded(r4)
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.rb.fxn(com.bytedance.sdk.openadsdk.core.model.jz, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.rb$kg, com.bytedance.sdk.openadsdk.component.reward.zu):void");
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, zu zuVar, AdSlot adSlot, boolean z, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) throws JSONException {
        if (!z) {
            com.bytedance.sdk.openadsdk.rlu.fxn.fxn().fxn(fxnVar.bh());
        }
        AdSlot adSlot2 = adSlot;
        kg kgVar = new kg(new fxn(this.kg, adSlot2, fxnVar, pAGInterstitialAdLoadListener, false), fxnVar);
        fxn(fxnVar);
        int i = 0;
        while (i < fxnVar.hm().size()) {
            jz jzVar = fxnVar.hm().get(i);
            int iFe = jzVar.fe();
            if (i == 0 && iFe == 43) {
                jzVar.zc().bh(0);
            }
            zu zuVar2 = zuVar;
            boolean z2 = z;
            AdSlot adSlot3 = adSlot2;
            fxn(fxnVar, jzVar, zuVar2, adSlot3, z2, kgVar);
            adSlot2 = adSlot3;
            if (fxnVar.hie() && jzVar.fe() != 43) {
                return;
            }
            i++;
            zuVar = zuVar2;
            z = z2;
        }
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) throws JSONException {
        uhw uhwVarMvp = fxnVar.mvp();
        int iXdg = fxnVar.hie() ? 10 : 1;
        if (uhwVarMvp != null) {
            iXdg = uhwVarMvp.xdg();
        }
        for (int i = 0; i < fxnVar.hm().size() && i < iXdg; i++) {
            com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(fxnVar.hm().get(i), new fxn.InterfaceC0201fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.rb.9
                final /* synthetic */ int fxn;

                public AnonymousClass9(int i2) {
                    i = i2;
                }

                @Override // com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.InterfaceC0201fxn
                public void fxn(boolean z) {
                    dx.fxn("ScreenVideoLoadM", "onCachedResponse: i=" + i + ", isSuccess=" + z);
                }
            });
        }
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, jz jzVar, zu zuVar, AdSlot adSlot, boolean z, kg kgVar) {
        zu zuVar2;
        kg kgVar2;
        if (z && !ggo.gff(jzVar) && jz.rb(jzVar) && rmu.hm().uhw(adSlot.getCodeId()).hm == 1 && !je.hm(this.kg)) {
            fxn(new gff(jzVar, adSlot, fxnVar));
            return;
        }
        boolean z2 = false;
        boolean z3 = kgVar != null && rmu.hm().rmu() == 1;
        if (ggo.gff(jzVar)) {
            zuVar2 = zuVar;
            kgVar2 = kgVar;
            if (z) {
                hm.fxn(this.kg).fxn(adSlot, fxnVar);
            }
        } else if (jz.rb(jzVar)) {
            if (jzVar.zc() != null) {
                com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(CacheDirFactory.getICacheDir(jzVar.yhx()).fxn(), jzVar);
                kgVarFxn.fxn("material_meta", jzVar);
                kgVarFxn.fxn("ad_slot", adSlot);
                zuVar2 = zuVar;
                kgVar2 = kgVar;
                com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.fxn(kgVarFxn, new com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.rb.10
                    final /* synthetic */ zu fxn;
                    final /* synthetic */ AdSlot gff;
                    final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn hm;
                    final /* synthetic */ boolean kg;
                    final /* synthetic */ kg rb;

                    public AnonymousClass10(zu zuVar22, boolean z4, AdSlot adSlot2, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2, kg kgVar22) {
                        zuVar = zuVar22;
                        z = z4;
                        adSlot = adSlot2;
                        fxnVar = fxnVar2;
                        kgVar = kgVar22;
                    }

                    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
                        zuVar.kg();
                        if (z) {
                            hm.fxn(rb.this.kg).fxn(adSlot, fxnVar);
                        } else {
                            if (kgVar == null || rmu.hm().rmu() != 1) {
                                return;
                            }
                            kgVar.onAdLoaded(zuVar.fxn());
                        }
                    }

                    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
                        if (kgVar == null || rmu.hm().rmu() != 1) {
                            return;
                        }
                        kgVar.onError(i, str);
                    }
                });
            } else {
                zuVar22 = zuVar;
                kgVar22 = kgVar;
                z2 = z3;
            }
            z3 = z2;
        } else {
            zuVar22 = zuVar;
            kgVar22 = kgVar;
            if (z4) {
                hm.fxn(this.kg).fxn(adSlot2, fxnVar2);
            }
        }
        if (z3) {
            kgVar22.onAdLoaded(zuVar22.fxn());
        }
    }

    private void fxn(gff gffVar) {
        if (gffVar == null) {
            return;
        }
        if (this.hm.size() > 0) {
            this.hm.remove(0);
        }
        this.hm.add(gffVar);
    }

    public void fxn(String str, jz jzVar) {
        hm.fxn(this.kg).fxn(str, jzVar);
    }
}
