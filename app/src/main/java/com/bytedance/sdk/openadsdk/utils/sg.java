package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinEventTypes;
import com.ss.texturerender.TextureRenderKeys;

/* loaded from: classes4.dex */
public class sg {
    static int fxn = -1;
    private static long gff;
    static float kg;

    public static class fxn {
        public final int fxn;
        public final float kg;

        public fxn(int i, float f) {
            this.fxn = i;
            this.kg = f;
        }
    }

    private static void fxn(Intent intent) {
        if (intent.getIntExtra("status", -1) == 2) {
            fxn = 1;
        } else {
            fxn = 0;
        }
        kg = (intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) * 100) / intent.getIntExtra(TextureRenderKeys.KEY_IS_SCALE, -1);
    }

    @NonNull
    public static fxn fxn() {
        if (gff == 0 || SystemClock.elapsedRealtime() - gff > 60000) {
            Intent intentRegisterReceiver = com.bytedance.sdk.openadsdk.core.rmu.fxn().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            Log.d("BatteryDataWatcher", "obtainCurrentState: registerReceiver result is ".concat(String.valueOf(intentRegisterReceiver)));
            if (intentRegisterReceiver != null) {
                fxn(intentRegisterReceiver);
                gff = SystemClock.elapsedRealtime();
            }
        }
        return new fxn(fxn, kg);
    }
}
