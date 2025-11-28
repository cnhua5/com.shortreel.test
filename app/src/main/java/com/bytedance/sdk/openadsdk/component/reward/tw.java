package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.kg;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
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
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class tw extends PAGRewardedAd {
    private final Context fxn;
    private final AdSlot gff;
    private com.bytedance.sdk.openadsdk.fxn.rb.fxn hm;
    private boolean jq;
    private final com.bytedance.sdk.openadsdk.core.model.fxn kg;
    private boolean rb;
    private boolean tw;
    private final AtomicBoolean bh = new AtomicBoolean(false);

    /* renamed from: sg */
    private final String f20096sg = uhw.fxn();

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.tw$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("start_activity");
            fxnVar.hm("rewarded_video");
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.tw$3 */
    public class AnonymousClass3 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ int fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, int i) {
            super(str);
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.multipro.aidl.fxn fxnVarFxn = com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn();
            if (i != 0 || tw.this.hm == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.multipro.aidl.kg.hm hmVar = new com.bytedance.sdk.openadsdk.multipro.aidl.kg.hm(tw.this.hm);
            IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(fxnVarFxn.fxn(0));
            if (iListenerManagerAsInterface != null) {
                try {
                    iListenerManagerAsInterface.registerRewardVideoListener(tw.this.f20096sg, hmVar);
                } catch (RemoteException e) {
                    dx.gff("TTRewardVideoAdImpl", e.getMessage());
                }
            }
        }
    }

    public tw(Context context, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, AdSlot adSlot) {
        this.fxn = context;
        this.kg = fxnVar;
        this.gff = adSlot;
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
            dx.gff("TTRewardVideoAdImpl", th.getMessage());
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

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.hm = new jq(pAGRewardedAdInteractionCallback);
        fxn(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.hm = new jq(pAGRewardedAdInteractionListener);
        fxn(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(@Nullable Activity activity) {
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar = this.kg;
        if (fxnVar != null && fxnVar.rb()) {
            jz jzVarBh = this.kg.bh();
            if (!com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVarBh, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
                throw new IllegalStateException("Cannot be called in a child thread —— TTRewardVideoAd.showRewardVideoAd");
            }
            List<jz> listHm = this.kg.hm();
            if (listHm != null) {
                Iterator<jz> it = listHm.iterator();
                while (it.hasNext()) {
                    IPMiBroadcastReceiver.fxn(this.fxn, it.next());
                }
            }
            if (this.bh.compareAndSet(false, true)) {
                if (jzVarBh == null || jzVarBh.zc() == null) {
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVarBh, "fullscreen_interstitial_ad", "materialMeta error ");
                    return;
                }
                Context contextFxn = activity == null ? this.fxn : activity;
                if (contextFxn == null) {
                    contextFxn = rmu.fxn();
                }
                Intent intent = fxn(this.kg) ? new Intent(contextFxn, (Class<?>) TTAdActivity.class) : fxn(jzVarBh) ? new Intent(contextFxn, (Class<?>) TTRewardExpressVideoActivity.class) : new Intent(contextFxn, (Class<?>) TTRewardVideoActivity.class);
                com.bytedance.sdk.openadsdk.component.reward.fxn.kg.fxn(intent, activity, this.rb, this.kg, this.f20096sg);
                intent.putExtra("media_extra", this.gff.getMediaExtra());
                intent.putExtra("user_id", this.gff.getUserID());
                intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    zn.fxn().fxn(this.hm);
                    this.hm = null;
                }
                boolean z = com.bytedance.sdk.openadsdk.ums.fxn.fxn("start_activity_async", 0) == 1;
                if (z) {
                    com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.component.reward.tw.1
                        public AnonymousClass1() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar2.kg("start_activity");
                            fxnVar2.hm("rewarded_video");
                            return fxnVar2;
                        }
                    });
                }
                com.bytedance.sdk.component.utils.kg.fxn(contextFxn, intent, new kg.InterfaceC0169kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.tw.2
                    final /* synthetic */ boolean fxn;
                    final /* synthetic */ jz gff;
                    final /* synthetic */ long kg;

                    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.tw$2$1 */
                    public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
                        public AnonymousClass1() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar.kg("start_activity");
                            fxnVar.hm("rewarded_video");
                            return fxnVar;
                        }
                    }

                    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.tw$2$2 */
                    public class C01772 implements com.bytedance.sdk.openadsdk.ckl.kg {
                        final /* synthetic */ long fxn;

                        public C01772(long j) {
                            j = j;
                        }

                        @Override // com.bytedance.sdk.openadsdk.ckl.kg
                        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("duration", j);
                            return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("start_activity_action").kg(jSONObject.toString());
                        }
                    }

                    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.tw$2$3 */
                    public class AnonymousClass3 implements com.bytedance.sdk.openadsdk.rmu.hm {
                        public AnonymousClass3() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar.kg("start_activity");
                            fxnVar.hm("rewarded_video");
                            return fxnVar;
                        }
                    }

                    public AnonymousClass2(boolean z2, long j, jz jzVarBh2) {
                        z = z2;
                        j = j;
                        jzVar = jzVarBh2;
                    }

                    @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
                    public void fxn() {
                        if (z) {
                            com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.component.reward.tw.2.1
                                public AnonymousClass1() {
                                }

                                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                    fxnVar2.kg("start_activity");
                                    fxnVar2.hm("rewarded_video");
                                    return fxnVar2;
                                }
                            });
                            com.bytedance.sdk.openadsdk.ckl.gff.fxn("start_activity_action", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.tw.2.2
                                final /* synthetic */ long fxn;

                                public C01772(long j) {
                                    j = j;
                                }

                                @Override // com.bytedance.sdk.openadsdk.ckl.kg
                                public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("duration", j);
                                    return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("start_activity_action").kg(jSONObject.toString());
                                }
                            });
                        }
                    }

                    @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
                    public void fxn(Throwable th) {
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "fullscreen_interstitial_ad", "activity start  fail ");
                        if (z) {
                            com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.component.reward.tw.2.3
                                public AnonymousClass3() {
                                }

                                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                    fxnVar2.kg("start_activity");
                                    fxnVar2.hm("rewarded_video");
                                    return fxnVar2;
                                }
                            });
                        }
                    }
                }, true);
                fxn.fxn(this.kg.bh(), this.rb, true);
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

    public void fxn() {
        if (this.bh.get()) {
            return;
        }
        this.rb = true;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.tw$2 */
    public class AnonymousClass2 implements kg.InterfaceC0169kg {
        final /* synthetic */ boolean fxn;
        final /* synthetic */ jz gff;
        final /* synthetic */ long kg;

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.tw$2$1 */
        public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar2.kg("start_activity");
                fxnVar2.hm("rewarded_video");
                return fxnVar2;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.tw$2$2 */
        public class C01772 implements com.bytedance.sdk.openadsdk.ckl.kg {
            final /* synthetic */ long fxn;

            public C01772(long j) {
                j = j;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j);
                return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("start_activity_action").kg(jSONObject.toString());
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.tw$2$3 */
        public class AnonymousClass3 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass3() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar2.kg("start_activity");
                fxnVar2.hm("rewarded_video");
                return fxnVar2;
            }
        }

        public AnonymousClass2(boolean z2, long j, jz jzVarBh2) {
            z = z2;
            j = j;
            jzVar = jzVarBh2;
        }

        @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
        public void fxn() {
            if (z) {
                com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.component.reward.tw.2.1
                    public AnonymousClass1() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar2.kg("start_activity");
                        fxnVar2.hm("rewarded_video");
                        return fxnVar2;
                    }
                });
                com.bytedance.sdk.openadsdk.ckl.gff.fxn("start_activity_action", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.tw.2.2
                    final /* synthetic */ long fxn;

                    public C01772(long j) {
                        j = j;
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.kg
                    public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", j);
                        return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("start_activity_action").kg(jSONObject.toString());
                    }
                });
            }
        }

        @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
        public void fxn(Throwable th) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "fullscreen_interstitial_ad", "activity start  fail ");
            if (z) {
                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.component.reward.tw.2.3
                    public AnonymousClass3() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar2.kg("start_activity");
                        fxnVar2.hm("rewarded_video");
                        return fxnVar2;
                    }
                });
            }
        }
    }

    private static boolean fxn(jz jzVar) {
        if (jzVar == null) {
            return false;
        }
        return jzVar.bh();
    }

    private void fxn(int i) {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            yws.gff(new com.bytedance.sdk.component.tw.tw("Reward_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.tw.3
                final /* synthetic */ int fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(String str, int i2) {
                    super(str);
                    i = i2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.fxn fxnVarFxn = com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn();
                    if (i != 0 || tw.this.hm == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.aidl.kg.hm hmVar = new com.bytedance.sdk.openadsdk.multipro.aidl.kg.hm(tw.this.hm);
                    IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(fxnVarFxn.fxn(0));
                    if (iListenerManagerAsInterface != null) {
                        try {
                            iListenerManagerAsInterface.registerRewardVideoListener(tw.this.f20096sg, hmVar);
                        } catch (RemoteException e) {
                            dx.gff("TTRewardVideoAdImpl", e.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    public static boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        jz jzVarBh;
        String strFxn;
        if (fxnVar == null || (jzVarBh = fxnVar.bh()) == null || com.bytedance.sdk.openadsdk.core.model.dx.gff(jzVarBh)) {
            return false;
        }
        if (jzVarBh.wc()) {
            return true;
        }
        try {
            strFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("rviv_new_arch", (String) null);
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(strFxn)) {
            return false;
        }
        JSONArray jSONArray = new JSONArray(strFxn);
        for (int i = 0; i < jSONArray.length(); i++) {
            int i2 = jSONArray.getInt(i);
            if (jz.fe(jzVarBh.fe())) {
                if (jzVarBh.wc() && jzVarBh.fe() == i2) {
                    return true;
                }
            } else if (jzVarBh.fe() == i2) {
                return true;
            }
        }
        return false;
    }
}
