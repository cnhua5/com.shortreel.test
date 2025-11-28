package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.kg;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.ax;
import com.bytedance.sdk.openadsdk.utils.uhw;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class bh extends PAGInterstitialAd {
    private final Context fxn;
    private com.bytedance.sdk.openadsdk.fxn.gff.kg gff;
    private boolean jq;
    private final com.bytedance.sdk.openadsdk.core.model.fxn kg;
    private boolean tw;
    private final AtomicBoolean rb = new AtomicBoolean(false);
    private boolean bh = false;
    private boolean hm = false;

    /* renamed from: sg, reason: collision with root package name */
    private final String f20084sg = uhw.fxn();

    public bh(Context context, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        this.fxn = context;
        this.kg = fxnVar;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar = this.kg;
        if (fxnVar == null || fxnVar.bh() == null || this.kg.bh().of() == null) {
            return null;
        }
        try {
            return this.kg.bh().of().get(str);
        } catch (Throwable th) {
            dx.gff("TTFullScreenVideoAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar = this.kg;
        if (fxnVar == null || fxnVar.bh() == null) {
            return null;
        }
        return this.kg.bh().of();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.jq) {
            return;
        }
        ax.fxn(this.kg.bh(), d, str, str2);
        this.jq = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.gff = new com.bytedance.sdk.openadsdk.component.gff.fxn(pAGInterstitialAdInteractionCallback);
        fxn(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.gff = new com.bytedance.sdk.openadsdk.component.gff.fxn(pAGInterstitialAdInteractionListener);
        fxn(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(Activity activity) {
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar = this.kg;
        if (fxnVar != null && fxnVar.rb()) {
            final jz jzVarBh = this.kg.bh();
            if (!com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVarBh, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
                throw new IllegalStateException("Cannot be called in a child thread —— TTFullScreenVideoAd.showFullScreenVideoAd");
            }
            List<jz> listHm = this.kg.hm();
            if (listHm != null) {
                Iterator<jz> it = listHm.iterator();
                while (it.hasNext()) {
                    IPMiBroadcastReceiver.fxn(this.fxn, it.next());
                }
            }
            if (!this.rb.get()) {
                this.rb.set(true);
                if (jzVarBh == null || (jzVarBh.zc() == null && jzVarBh.mq() == null)) {
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVarBh, "fullscreen_interstitial_ad", "materialMeta error ");
                    return;
                }
                Context contextFxn = activity == null ? this.fxn : activity;
                if (contextFxn == null) {
                    contextFxn = rmu.fxn();
                }
                Intent intent = tw.fxn(this.kg) ? new Intent(contextFxn, (Class<?>) TTAdActivity.class) : fxn(jzVarBh) ? com.bytedance.sdk.openadsdk.component.reward.kg.tw.fxn(jzVarBh) ? new Intent(contextFxn, (Class<?>) TTInterstitialExpressActivity.class) : new Intent(contextFxn, (Class<?>) TTFullScreenExpressVideoActivity.class) : com.bytedance.sdk.openadsdk.component.reward.kg.tw.fxn(jzVarBh) ? new Intent(contextFxn, (Class<?>) TTInterstitialActivity.class) : new Intent(contextFxn, (Class<?>) TTFullScreenVideoActivity.class);
                intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
                com.bytedance.sdk.openadsdk.component.reward.fxn.kg.fxn(intent, activity, this.hm, this.kg, this.f20084sg);
                intent.putExtra("is_verity_playable", this.bh);
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    zn.fxn().fxn(this.gff);
                    this.gff = null;
                }
                final boolean z = com.bytedance.sdk.openadsdk.ums.fxn.fxn("start_activity_async", 0) == 1;
                if (z) {
                    com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.component.reward.bh.1
                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar2.kg("start_activity");
                            fxnVar2.hm("fullscreen_interstitial_ad");
                            return fxnVar2;
                        }
                    });
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                com.bytedance.sdk.component.utils.kg.fxn(contextFxn, intent, new kg.InterfaceC0169kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.bh.2
                    @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
                    public void fxn() {
                        if (bh.this.bh) {
                            try {
                                com.bytedance.sdk.openadsdk.ckl.gff.fxn().fxn(jzVarBh.zc().mvp());
                            } catch (Throwable unused) {
                            }
                        }
                        if (z) {
                            com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.component.reward.bh.2.1
                                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                    fxnVar2.kg("start_activity");
                                    fxnVar2.hm("fullscreen_interstitial_ad");
                                    return fxnVar2;
                                }
                            });
                            final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            com.bytedance.sdk.openadsdk.ckl.gff.fxn("start_activity_action", false, new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.bh.2.2
                                @Override // com.bytedance.sdk.openadsdk.ckl.kg
                                public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("duration", jElapsedRealtime2);
                                    return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("start_activity_action").kg(jSONObject.toString());
                                }
                            });
                        }
                    }

                    @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
                    public void fxn(Throwable th) {
                        if (bh.this.bh) {
                            try {
                                com.bytedance.sdk.openadsdk.ckl.gff.fxn().fxn(jzVarBh.zc().mvp(), -1, th != null ? th.getMessage() : "playable tool error open");
                            } catch (Throwable unused) {
                            }
                        }
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVarBh, "fullscreen_interstitial_ad", "activity start  fail ");
                        if (z) {
                            com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.component.reward.bh.2.3
                                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                    fxnVar2.kg("start_activity");
                                    fxnVar2.hm("fullscreen_interstitial_ad");
                                    return fxnVar2;
                                }
                            });
                        }
                    }
                }, true);
                fxn.fxn(this.kg.bh(), this.hm, false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.tw) {
            return;
        }
        ax.fxn(this.kg.bh(), d);
        this.tw = true;
    }

    public void fxn(boolean z) {
        this.bh = z;
    }

    public void fxn() {
        if (this.rb.get()) {
            return;
        }
        this.hm = true;
    }

    private static boolean fxn(jz jzVar) {
        if (jzVar == null) {
            return false;
        }
        return jzVar.bh();
    }

    private void fxn(final int i) {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            yws.gff(new com.bytedance.sdk.component.tw.tw("FullScreen_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.bh.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.fxn fxnVarFxn = com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn();
                    if (i != 1 || bh.this.gff == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.aidl.kg.gff gffVar = new com.bytedance.sdk.openadsdk.multipro.aidl.kg.gff(bh.this.gff);
                    IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(fxnVarFxn.fxn(1));
                    if (iListenerManagerAsInterface != null) {
                        try {
                            iListenerManagerAsInterface.registerFullVideoListener(bh.this.f20084sg, gffVar);
                        } catch (RemoteException e) {
                            dx.gff("TTFullScreenVideoAdImpl", e.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }
}
