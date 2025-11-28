package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public class hie extends sg {
    private long fxn;
    private long kg;

    public hie(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setClickable(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.sg
    public boolean fxn() {
        return false;
    }

    public long getDisplayDuration() {
        if (this.fxn == 0) {
            return 0L;
        }
        if (this.kg == 0) {
            this.kg = SystemClock.elapsedRealtime();
        }
        return this.kg - this.fxn;
    }

    public void gff() {
        setVisibility(8);
        if (this.fxn != 0) {
            this.kg = SystemClock.elapsedRealtime();
        }
    }

    public boolean hm() {
        return this.fxn > 0 && this.kg > 0;
    }

    public void kg(jz jzVar, int i) {
        if (isShown()) {
            return;
        }
        kg();
        setVisibility(0);
        this.fxn = SystemClock.elapsedRealtime();
        fxn(jzVar, i);
    }
}
