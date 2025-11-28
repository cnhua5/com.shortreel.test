package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public class gff extends mvp {
    public gff(@NonNull Context context) {
        super(context);
        this.kg = false;
    }

    @Override // com.bytedance.sdk.openadsdk.common.mvp
    public void fxn() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.gff.1
            @Override // java.lang.Runnable
            public void run() {
                gff gffVar = gff.this;
                if (gffVar.fxn != null) {
                    gffVar.setVisibility(0);
                }
            }
        });
    }

    public void fxn(jz jzVar, String str, int i, String str2, long j, boolean z, int i2, long j2) {
        if (getVisibility() != 8) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, i, str2, SystemClock.elapsedRealtime() - j, z, i2, j2);
            super.kg();
        }
    }
}
