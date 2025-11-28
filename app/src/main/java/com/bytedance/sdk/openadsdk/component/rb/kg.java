package com.bytedance.sdk.openadsdk.component.rb;

import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public class kg {
    private String bh;
    private int fxn;
    private jz gff;
    private com.bytedance.sdk.openadsdk.core.model.fxn hm;
    private int kg;
    private int rb;

    /* renamed from: sg, reason: collision with root package name */
    private boolean f20083sg;

    public kg(int i, int i2, jz jzVar, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        this.fxn = i;
        this.kg = i2;
        this.gff = jzVar;
        this.hm = fxnVar;
    }

    public String bh() {
        return this.bh;
    }

    public com.bytedance.sdk.openadsdk.core.model.fxn fxn() {
        return this.hm;
    }

    public int gff() {
        return this.kg;
    }

    public jz hm() {
        return this.gff;
    }

    public int kg() {
        return this.fxn;
    }

    public int rb() {
        return this.rb;
    }

    public void fxn(boolean z) {
        this.f20083sg = z;
    }

    public kg(int i, int i2, int i3, String str) {
        this.fxn = i;
        this.kg = i2;
        this.rb = i3;
        this.bh = str;
    }
}
