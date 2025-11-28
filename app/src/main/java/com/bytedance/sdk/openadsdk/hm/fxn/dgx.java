package com.bytedance.sdk.openadsdk.hm.fxn;

import android.content.Context;
import android.os.HandlerThread;
import androidx.work.WorkRequest;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class dgx implements com.bytedance.sdk.component.bh.fxn.rb {
    private final String fxn = "[7602]";

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public int bh() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public long ckl() {
        long jFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("log_queue_timeout", 40000);
        if (jFxn < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS || jFxn > UnityAdsConstants.Timeout.INIT_TIMEOUT_MS) {
            return 40000L;
        }
        return jFxn;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public com.bytedance.sdk.component.bh.fxn.bh dgx() {
        com.bytedance.sdk.component.bh.fxn.bh bhVarFxn;
        synchronized (this) {
            bhVarFxn = com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(rmu.fxn());
        }
        return bhVarFxn;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public com.bytedance.sdk.component.bh.fxn.hm.fxn fxn(JSONObject jSONObject) {
        return null;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public boolean gff() {
        return true;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public com.bytedance.sdk.component.bh.fxn.rb.gff hie() {
        return new sg();
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public Executor hm() {
        return yws.hm();
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public int je() {
        return com.bytedance.sdk.openadsdk.ums.fxn.fxn("batch_log_config", "once_max", 10);
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public String jq() {
        return qhf.hm();
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public boolean kg() {
        return false;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public com.bytedance.sdk.component.bh.fxn.sg mvp() {
        return null;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public Executor rb() {
        return yws.tw();
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public void rlu() {
        fxn.fxn(fxn.bh);
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public boolean rmu() {
        return com.bytedance.sdk.openadsdk.ums.fxn.fxn("batch_log_config", "log_list_reuse", 0) == 1;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public boolean sg() {
        return false;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public boolean tw() {
        return true;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public boolean xdg() {
        return com.bytedance.sdk.openadsdk.ums.fxn.fxn("batch_log_config", "enable", 0) == 1;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public boolean zu() {
        return BinderPoolService.fxn;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public boolean fxn() {
        return false;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public int gff(String str) {
        zu zuVarIg = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().ig();
        if (zuVarIg == null) {
            return 3;
        }
        return zuVarIg.fxn(str);
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public String kg(String str) {
        return com.bytedance.sdk.component.hm.fxn.fxn(str, com.bytedance.sdk.openadsdk.core.fxn.fxn());
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public boolean fxn(Context context) {
        return je.fxn(context);
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public String fxn(String str) {
        return com.bytedance.sdk.component.hm.fxn.kg(str, com.bytedance.sdk.openadsdk.core.fxn.fxn());
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public void fxn(boolean z, int i, long j, com.bytedance.sdk.component.bh.fxn.bh.hm hmVar) {
        Runnable runnableFxn;
        if (hmVar == null) {
            return;
        }
        fxn.fxn(fxn.gff, z, i, j);
        if (z) {
            com.bytedance.sdk.openadsdk.ckl.gff.fxn("track_link_result", false, (com.bytedance.sdk.openadsdk.ckl.kg) new rlu(true, hmVar));
            return;
        }
        zu zuVarIg = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().ig();
        if (zuVarIg == null || hmVar.hm() >= zuVarIg.fxn(hmVar.bh())) {
            com.bytedance.sdk.openadsdk.ckl.gff.fxn("track_link_result", false, (com.bytedance.sdk.openadsdk.ckl.kg) new rlu(false, hmVar));
        } else {
            if (!zuVarIg.fxn() || (runnableFxn = hmVar.fxn(com.bytedance.sdk.openadsdk.core.mvp.fxn(rmu.fxn()), null)) == null) {
                return;
            }
            yws.fxn().schedule(runnableFxn, zuVarIg.kg(hmVar.bh()), TimeUnit.SECONDS);
        }
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public void fxn(boolean z) {
        fxn.fxn(fxn.bh, z);
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb
    public HandlerThread fxn(String str, int i) {
        return com.bytedance.sdk.component.utils.tw.fxn(str, i);
    }
}
