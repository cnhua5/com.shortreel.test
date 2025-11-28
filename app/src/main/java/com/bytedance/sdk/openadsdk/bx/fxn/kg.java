package com.bytedance.sdk.openadsdk.bx.fxn;

import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {
    private final jz kg;
    private int fxn = gff.kg;
    private final AtomicBoolean gff = new AtomicBoolean(false);
    private final AtomicBoolean hm = new AtomicBoolean(true);
    private final AtomicInteger rb = new AtomicInteger(0);
    private long bh = 0;

    /* renamed from: sg, reason: collision with root package name */
    private long f20063sg = 0;
    private final Runnable tw = new Runnable() { // from class: com.bytedance.sdk.openadsdk.bx.fxn.kg.3
        @Override // java.lang.Runnable
        public void run() {
            kg.this.hm();
        }
    };

    public kg(jz jzVar) {
        this.kg = jzVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bh() {
        if (this.rb.get() != 1 || this.bh == 0) {
            return;
        }
        Handler handlerFxn = fxn.fxn();
        if (handlerFxn != null) {
            handlerFxn.removeCallbacks(this.tw);
        }
        this.f20063sg += SystemClock.elapsedRealtime() - this.bh;
        this.bh = 0L;
        this.rb.set(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hm() {
        if (this.gff.compareAndSet(false, true)) {
            kg();
            final long jElapsedRealtime = this.f20063sg + (SystemClock.elapsedRealtime() - this.bh);
            this.f20063sg = jElapsedRealtime;
            yws.gff(new tw("ev_tracker") { // from class: com.bytedance.sdk.openadsdk.bx.fxn.kg.1
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    String strFxn = qhf.fxn(kg.this.kg);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ev_wait_time_server", kg.this.kg.sje() * 1000);
                        jSONObject.put("ev_wait_time_client", jElapsedRealtime);
                    } catch (JSONException e) {
                        dx.gff("EvTracker", e.getMessage());
                    }
                    com.bytedance.sdk.openadsdk.hm.gff.kg(kg.this.kg, strFxn, kg.this.kg.ob(), jSONObject);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rb() {
        if (this.rb.get() == 2) {
            this.bh = SystemClock.elapsedRealtime();
            Handler handlerFxn = fxn.fxn();
            if (handlerFxn != null) {
                handlerFxn.postDelayed(this.tw, this.fxn - this.f20063sg);
            }
            this.rb.set(1);
        }
    }

    public void fxn() {
        if (this.rb.get() != 0) {
            return;
        }
        this.fxn = this.kg.sje() * 1000;
        this.rb.set(1);
        this.bh = SystemClock.elapsedRealtime();
        Handler handlerFxn = fxn.fxn();
        if (handlerFxn != null) {
            handlerFxn.postDelayed(this.tw, this.fxn);
        }
    }

    public boolean gff() {
        return this.rb.get() == 3;
    }

    public void kg() {
        this.rb.set(3);
        Handler handlerFxn = fxn.fxn();
        if (handlerFxn != null) {
            handlerFxn.removeCallbacks(this.tw);
        }
    }

    public void fxn(final int i) {
        Handler handlerFxn;
        if (this.rb.get() == 3 || (handlerFxn = fxn.fxn()) == null) {
            return;
        }
        handlerFxn.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bx.fxn.kg.2
            @Override // java.lang.Runnable
            public void run() {
                if (i == 4 && kg.this.hm.get()) {
                    kg.this.rb();
                    return;
                }
                int i2 = i;
                if (i2 == 8) {
                    kg.this.bh();
                } else if (i2 == 5) {
                    kg.this.hm();
                }
            }
        });
    }

    public void fxn(boolean z) {
        this.hm.set(z);
    }
}
