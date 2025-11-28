package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.swx;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.utils.ckl;

/* loaded from: classes4.dex */
public class TTAdActivity extends TTBaseActivity {
    private kg fxn;

    private void gff() {
        kg kgVar = this.fxn;
        if (kgVar == null) {
            super.onBackPressed();
        } else {
            kgVar.bh();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean fxn() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void kg() {
        gff();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        kg kgVar = this.fxn;
        if (kgVar != null) {
            kgVar.fxn((Activity) this);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        gff();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.fxn.rb.fxn fxnVarKg = zn.fxn().kg();
        com.bytedance.sdk.openadsdk.fxn.gff.kg kgVarGff = zn.fxn().gff();
        jz jzVarFxn = com.bytedance.sdk.openadsdk.component.reward.fxn.kg.fxn(getIntent(), bundle, (com.bytedance.sdk.openadsdk.core.rlu.hm.kg) null);
        if (jzVarFxn == null) {
            finish();
            return;
        }
        kg kgVar = new kg(this, jzVarFxn);
        this.fxn = kgVar;
        kgVar.fxn(this, bundle, fxnVarKg, kgVarGff);
        com.bytedance.sdk.openadsdk.utils.kg.fxn(jzVarFxn);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        kg kgVar = this.fxn;
        if (kgVar != null) {
            kgVar.rb(this);
        }
        zn.fxn().fxn((com.bytedance.sdk.openadsdk.fxn.rb.fxn) null);
        zn.fxn().fxn((com.bytedance.sdk.openadsdk.fxn.gff.kg) null);
        ckl.fxn();
        swx.fxn().fxn(String.valueOf(hashCode()));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onPause();
        kg kgVar = this.fxn;
        if (kgVar != null) {
            kgVar.gff(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onResume();
        kg kgVar = this.fxn;
        if (kgVar != null) {
            kgVar.kg(this);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        kg kgVar = this.fxn;
        if (kgVar != null) {
            kgVar.fxn(this, bundle);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        kg kgVar = this.fxn;
        if (kgVar != null) {
            kgVar.fxn(this);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        kg kgVar = this.fxn;
        if (kgVar != null) {
            kgVar.hm(this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        kg kgVar = this.fxn;
        if (kgVar != null) {
            kgVar.fxn(z);
        }
    }
}
