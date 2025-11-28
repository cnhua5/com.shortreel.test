package com.bytedance.sdk.openadsdk.core.jq;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.core.model.mve;
import com.bytedance.sdk.openadsdk.utils.swx;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class sg {
    private AdSlot fxn;
    private final Context gff;
    private PAGBannerAdLoadListener hm;
    private com.bytedance.sdk.openadsdk.core.model.jz tw;
    private final AtomicBoolean rb = new AtomicBoolean(false);
    private int bh = 5;

    /* renamed from: sg, reason: collision with root package name */
    private final swx f20127sg = swx.gff();
    private final com.bytedance.sdk.openadsdk.core.iwp kg = com.bytedance.sdk.openadsdk.core.rmu.gff();

    private sg(Context context) {
        if (context != null) {
            this.gff = context.getApplicationContext();
        } else {
            this.gff = com.bytedance.sdk.openadsdk.core.rmu.fxn();
        }
    }

    public static sg fxn(Context context) {
        return new sg(context);
    }

    public void fxn(AdSlot adSlot, int i, @Nullable com.bytedance.sdk.openadsdk.common.bh bhVar) {
        this.f20127sg.rb();
        if (this.rb.get()) {
            return;
        }
        this.bh = i;
        this.rb.set(true);
        this.fxn = adSlot;
        if (bhVar instanceof PAGBannerAdLoadListener) {
            this.hm = (PAGBannerAdLoadListener) bhVar;
        }
        fxn(adSlot);
    }

    private void fxn(final AdSlot adSlot) {
        if (adSlot == null) {
            return;
        }
        mve mveVar = new mve();
        mveVar.jq = 2;
        if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
            this.kg.fxn(adSlot, mveVar, this.bh, (com.bytedance.sdk.openadsdk.core.dx) new com.bytedance.sdk.openadsdk.core.ums() { // from class: com.bytedance.sdk.openadsdk.core.jq.sg.1
                @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(int i, String str) {
                    sg.this.fxn(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
                    sg.this.fxn(fxnVar, gffVar, adSlot);
                }
            });
        } else {
            this.kg.fxn(adSlot, mveVar, this.bh, new iwp.fxn() { // from class: com.bytedance.sdk.openadsdk.core.jq.sg.2
                @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(int i, String str) {
                    sg.this.fxn(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
                    sg.this.fxn(fxnVar, gffVar, adSlot);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar, AdSlot adSlot) {
        if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
            com.bytedance.sdk.openadsdk.core.model.jz jzVarDgx = fxnVar.dgx();
            this.tw = jzVarDgx;
            fxn(jzVarDgx, adSlot);
            if (com.bytedance.sdk.component.utils.ckl.hm()) {
                Log.e("ExpressAdLoadManager", "onAdLoad: net work response duration = " + this.f20127sg.hm() + "run in  " + Thread.currentThread().getName());
            }
            if (this.rb.getAndSet(false)) {
                yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.sg.3
                    @Override // java.lang.Runnable
                    public void run() {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (sg.this.tw != null) {
                            sg sgVar = sg.this;
                            sgVar.fxn(sgVar.tw, jElapsedRealtime);
                        }
                    }
                });
                return;
            }
            return;
        }
        fxn(-3, com.bytedance.sdk.openadsdk.core.tw.fxn(-3));
        gffVar.fxn(-3);
        gffVar.gff(8);
        com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, AdSlot adSlot) {
        for (com.bytedance.sdk.openadsdk.core.model.jz jzVar2 : jzVar.qm()) {
            if (com.bytedance.sdk.openadsdk.core.model.jz.rb(jzVar2) && jzVar2.zc() != null && jzVar2.zc().dgx() != null) {
                if (com.bytedance.sdk.openadsdk.core.rmu.hm().hm(String.valueOf(jzVar2.xs())) && com.bytedance.sdk.openadsdk.core.rmu.hm().np()) {
                    com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = com.bytedance.sdk.openadsdk.core.model.jz.fxn(CacheDirFactory.getICacheDir(jzVar2.yhx()).gff(), jzVar2);
                    kgVarFxn.fxn("material_meta", jzVar2);
                    kgVarFxn.fxn("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.fxn(kgVarFxn, null);
                }
            }
        }
    }

    private PAGBannerAd fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        int width;
        int height;
        PAGBannerSize pAGBannerSizeIek = jzVar.iek();
        float fMin = Math.min(this.fxn.getExpressViewAcceptedHeight(), 250.0f);
        if (pAGBannerSizeIek != null) {
            width = pAGBannerSizeIek.getWidth();
            height = pAGBannerSizeIek.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        float expressViewAcceptedWidth = width > 0 ? width : this.fxn.getExpressViewAcceptedWidth();
        if (height > 0) {
            fMin = height;
        }
        this.fxn.setExpressViewAccepted(expressViewAcceptedWidth, fMin);
        return new com.bytedance.sdk.openadsdk.core.hm.sg(this.gff, jzVar, this.fxn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, long j) {
        if (this.hm != null) {
            PAGBannerAd pAGBannerAdFxn = fxn(jzVar);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jHm = this.f20127sg.hm();
            if (!TextUtils.isEmpty(this.fxn.getBidAdm())) {
                com.bytedance.sdk.openadsdk.ckl.gff.fxn(jzVar, jHm);
            }
            this.hm.onAdLoaded(pAGBannerAdFxn);
            fxn(jzVar, jHm, j, jElapsedRealtime);
        }
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, final long j, final long j2, final long j3) {
        try {
            if (!com.bytedance.sdk.openadsdk.core.rmu.hm().deg() || !com.bytedance.sdk.openadsdk.ums.fxn.hm() || this.bh != 1 || jzVar == null || jzVar.qm() == null || jzVar.qm().isEmpty() || jzVar.hm().fxn() == null) {
                return;
            }
            final JSONObject jSONObjectFxn = jzVar.hm().fxn();
            com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, jSONObjectFxn.optString(ITTVideoEngineEventSource.KEY_TAG, ""), "load_ad_time", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.core.jq.sg.4
                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    try {
                        long jOptLong = jSONObjectFxn.optLong("callback_start", 0L);
                        long j4 = j2;
                        long j5 = j4 - jOptLong;
                        long j6 = j3 - j4;
                        JSONObject jSONObjectOptJSONObject = jSONObjectFxn.optJSONObject("extra_data");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        jSONObjectOptJSONObject.put("thread_dispatch_duration", j5);
                        jSONObjectOptJSONObject.put("build_banner_ad_duration", j6);
                        jSONObjectOptJSONObject.put("ad_load_duration_full", j);
                        return jSONObjectOptJSONObject;
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject kg() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("duration", jSONObjectFxn.optLong("duration", 0L));
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(int i, String str) {
        PAGBannerAdLoadListener pAGBannerAdLoadListener;
        if (!this.rb.getAndSet(false) || (pAGBannerAdLoadListener = this.hm) == null) {
            return;
        }
        pAGBannerAdLoadListener.onError(i, str);
    }
}
