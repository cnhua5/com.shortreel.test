package com.bytedance.sdk.openadsdk.mvp;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* loaded from: classes4.dex */
public class jq {
    private final AudioManager fxn;
    private int kg = -1;
    private boolean gff = false;

    public jq(Context context) {
        this.fxn = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public int fxn() {
        return this.kg;
    }

    public void fxn(boolean z) {
        fxn(z, false);
    }

    public void fxn(boolean z, boolean z2) {
        if (this.fxn == null) {
            return;
        }
        int i = 0;
        if (z) {
            int iSg = DeviceUtils.sg();
            if (iSg != 0) {
                this.kg = iSg;
            } else if (!z2) {
                return;
            }
            fxn(3, 0, 0);
            this.gff = true;
            return;
        }
        int iJq = this.kg;
        if (iJq == 0) {
            iJq = DeviceUtils.jq() / 15;
        } else {
            if (iJq == -1) {
                if (!z2) {
                    return;
                } else {
                    iJq = DeviceUtils.jq() / 15;
                }
            }
            this.kg = -1;
            fxn(3, iJq, i);
            this.gff = true;
        }
        i = 1;
        this.kg = -1;
        fxn(3, iJq, i);
        this.gff = true;
    }

    private void fxn(int i, int i2, int i3) {
        try {
            this.fxn.setStreamVolume(i, i2, i3);
        } catch (Throwable unused) {
        }
    }
}
