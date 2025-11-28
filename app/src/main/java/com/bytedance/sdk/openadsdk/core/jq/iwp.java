package com.bytedance.sdk.openadsdk.core.jq;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class iwp implements com.bytedance.sdk.openadsdk.core.dgx.sg.gff {
    private String bh;
    private long fxn = 0;
    private long kg = 0;
    private int gff = 0;
    private String hm = null;
    private String rb = null;

    /* renamed from: sg, reason: collision with root package name */
    private final AtomicBoolean f20125sg = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.gff
    public void fxn(String str) {
        this.bh = str;
        this.fxn = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.gff
    public void kg(String str) {
        this.rb = str;
        this.kg = SystemClock.elapsedRealtime();
        this.f20125sg.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.gff
    public void fxn(int i, String str, String str2) {
        this.gff = i;
        this.hm = str;
        this.rb = str2;
        this.kg = SystemClock.elapsedRealtime();
        this.f20125sg.set(false);
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str) {
        if (this.f20125sg.get()) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, false, str, "success", this.kg - this.fxn, this.rb, this.bh, 0, null);
        } else {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, false, str, "fail", this.kg - this.fxn, this.rb, this.bh, this.gff, this.hm);
        }
    }
}
