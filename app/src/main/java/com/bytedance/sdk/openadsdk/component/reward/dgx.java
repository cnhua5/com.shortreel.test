package com.bytedance.sdk.openadsdk.component.reward;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.qhf;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class dgx {
    private boolean bh;
    private final fxn fxn;
    private long gff;
    private long hm;
    private long kg;
    private boolean rb;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.dgx$1 */
    public static class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ int fxn;

        public AnonymousClass1(int i) {
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reason", i);
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public interface fxn {
        void fxn();
    }

    public dgx(fxn fxnVar) {
        this.rb = true;
        this.fxn = fxnVar;
        int iFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("reward_callback_fallback", 0);
        if (iFxn != 0) {
            this.rb = false;
            if (iFxn == 2) {
                this.bh = true;
            }
        }
    }

    public static void fxn(jz jzVar, boolean z, int i) {
        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, qhf.fxn(jzVar), z ? "reward_callback" : "reward_fail_callback", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.dgx.1
            final /* synthetic */ int fxn;

            public AnonymousClass1(int i2) {
                i = i2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("reason", i);
                    return jSONObject;
                } catch (Throwable unused) {
                    return null;
                }
            }
        });
    }

    public void gff() {
        this.rb = true;
    }

    public void hm() {
        if (this.fxn != null) {
            long jElapsedRealtime = (this.hm + (this.gff > 0 ? SystemClock.elapsedRealtime() - this.gff : 0L)) / 1000;
            if (this.rb) {
                return;
            }
            if (this.bh || jElapsedRealtime >= this.kg) {
                this.fxn.fxn();
            }
        }
    }

    public void kg() {
        if (this.rb) {
            return;
        }
        this.gff = SystemClock.elapsedRealtime();
    }

    public void fxn(long j) {
        if (j <= this.kg) {
            return;
        }
        this.kg = j;
    }

    public void fxn() {
        if (!this.rb && this.gff > 0) {
            this.hm += SystemClock.elapsedRealtime() - this.gff;
            this.gff = 0L;
        }
    }
}
