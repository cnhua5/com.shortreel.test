package com.bytedance.sdk.openadsdk.bx.kg;

import android.view.View;
import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public class tw extends kg {
    private int hm;

    public tw(Integer num, View view, jz jzVar, rb.fxn fxnVar) {
        super(num, view, jzVar, 2000, fxnVar);
        this.hm = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.bx.kg.kg
    public int bh() {
        return 200;
    }

    @Override // com.bytedance.sdk.openadsdk.bx.kg.kg
    public void fxn() {
        if (this.hm != 1) {
            return;
        }
        super.fxn();
    }

    @Override // com.bytedance.sdk.openadsdk.bx.kg.kg
    public boolean gff() {
        return bh.fxn(this.fxn.get(), this.kg.va()) && this.hm == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.bx.kg.kg
    public void hm() {
        super.hm();
    }

    @Override // com.bytedance.sdk.openadsdk.bx.kg.kg
    public void kg(int i) {
        if (jq()) {
            return;
        }
        if (i == 6 || i == 5) {
            this.hm = 0;
            tw();
        }
        if (i == 3 || i == 2) {
            this.hm = 2;
            tw();
        }
        if (this.hm == 1 || i != 0) {
            return;
        }
        this.hm = 1;
        fxn();
    }

    @Override // com.bytedance.sdk.openadsdk.bx.kg.kg
    public boolean mvp() {
        int i = this.hm;
        boolean z = i == 2 || i == 0;
        if (z) {
            this.gff.set(false);
        }
        return !z || super.mvp();
    }
}
