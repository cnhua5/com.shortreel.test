package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.kg;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.ax;
import com.bytedance.sdk.openadsdk.utils.uhw;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class hm extends PAGAppOpenAd {
    private final Context fxn;
    private final AdSlot gff;
    private com.bytedance.sdk.openadsdk.fxn.hm.kg hm;
    private boolean jq;
    private final jz kg;

    /* renamed from: sg, reason: collision with root package name */
    private final boolean f20080sg;
    private boolean tw;
    private final AtomicBoolean rb = new AtomicBoolean(false);
    private final String bh = uhw.fxn();

    public hm(Context context, @NonNull jz jzVar, boolean z, AdSlot adSlot) {
        this.fxn = context;
        this.kg = jzVar;
        this.f20080sg = z;
        this.gff = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        jz jzVar = this.kg;
        if (jzVar == null || jzVar.of() == null) {
            return null;
        }
        try {
            return this.kg.of().get(str);
        } catch (Throwable th) {
            dx.gff("TTAppOpenAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        jz jzVar = this.kg;
        if (jzVar != null) {
            return jzVar.of();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.jq) {
            return;
        }
        ax.fxn(this.kg, d, str, str2);
        this.jq = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.hm = new rb(pAGAppOpenAdInteractionCallback);
        fxn();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.hm = new rb(pAGAppOpenAdInteractionListener);
        fxn();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(Activity activity) {
        int rotation;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (this.rb.getAndSet(true)) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
        }
        IPMiBroadcastReceiver.fxn(this.fxn, this.kg);
        Context contextFxn = activity != null ? activity : this.fxn;
        if (contextFxn == null) {
            contextFxn = rmu.fxn();
        }
        try {
            rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        } catch (Exception unused) {
            rotation = 0;
        }
        Intent intent = new Intent(contextFxn, (Class<?>) TTAppOpenAdActivity.class);
        intent.putExtra("orientation_angle", rotation);
        intent.putExtra("ad_source", this.f20080sg ? 1 : 2);
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.kg.jf().toString());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_META_MD5, this.bh);
        } else {
            zn.fxn().rb();
            intent.putExtra("meta_index", zn.fxn().fxn(this.kg));
            zn.fxn().fxn(this.hm);
            this.hm = null;
        }
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        com.bytedance.sdk.component.utils.kg.fxn(contextFxn, intent, new kg.InterfaceC0169kg() { // from class: com.bytedance.sdk.openadsdk.component.hm.2
            @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
            public void fxn() {
            }

            @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
            public void fxn(Throwable th) {
            }
        });
        zu.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.hm.3
            @Override // java.lang.Runnable
            public void run() {
                if (hm.this.gff != null) {
                    try {
                        if (hm.this.kg == null || jz.sg(hm.this.kg) || hm.this.kg.xir()) {
                            return;
                        }
                        bh bhVarFxn = bh.fxn(hm.this.fxn);
                        bhVarFxn.bh(Integer.parseInt(hm.this.gff.getCodeId()));
                        bhVarFxn.fxn(hm.this.gff);
                    } catch (Throwable unused2) {
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.tw) {
            return;
        }
        ax.fxn(this.kg, d);
        this.tw = true;
    }

    private void fxn() {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            yws.gff(new tw("AppOpenAd_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.hm.1
                @Override // java.lang.Runnable
                public void run() {
                    IListenerManager iListenerManagerAsInterface;
                    com.bytedance.sdk.openadsdk.multipro.aidl.fxn fxnVarFxn = com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn();
                    if (hm.this.hm == null || (iListenerManagerAsInterface = IListenerManager.Stub.asInterface(fxnVarFxn.fxn(7))) == null) {
                        return;
                    }
                    try {
                        iListenerManagerAsInterface.registerAppOpenAdListener(hm.this.bh, new com.bytedance.sdk.openadsdk.multipro.aidl.kg.fxn(hm.this.hm));
                        hm.this.hm = null;
                    } catch (RemoteException e) {
                        dx.gff("TTAppOpenAdImpl", e.getMessage());
                    }
                }
            }, 5);
        }
    }
}
