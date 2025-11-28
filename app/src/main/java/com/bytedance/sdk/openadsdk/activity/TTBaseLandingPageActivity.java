package com.bytedance.sdk.openadsdk.activity;

import android.os.SystemClock;

/* loaded from: classes4.dex */
public class TTBaseLandingPageActivity extends TTBaseActivity {
    private long fxn;
    private long kg;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        long j = this.fxn;
        if (j > 0) {
            com.bytedance.sdk.openadsdk.utils.rb.fxn(j);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onPause();
        if (this.kg > 0) {
            this.fxn += SystemClock.elapsedRealtime() - this.kg;
            this.kg = 0L;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onResume();
        if (com.bytedance.sdk.openadsdk.utils.rb.gff()) {
            this.kg = SystemClock.elapsedRealtime();
        }
    }
}
