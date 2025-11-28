package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;

/* loaded from: classes4.dex */
public class je {
    private String bh;
    private String fxn;
    private int gff;
    private double hm;
    private int kg;
    private boolean rb;

    public boolean bh() {
        return this.rb;
    }

    public String fxn() {
        return this.fxn;
    }

    public int gff() {
        return this.gff;
    }

    public double hm() {
        return this.hm;
    }

    public int kg() {
        return this.kg;
    }

    public boolean rb() {
        return !TextUtils.isEmpty(this.fxn) && this.kg > 0 && this.gff > 0;
    }

    public String sg() {
        return this.bh;
    }

    public void fxn(String str) {
        this.fxn = str;
    }

    public void kg(int i) {
        this.gff = i;
    }

    public void fxn(int i) {
        this.kg = i;
    }

    public void kg(String str) {
        this.bh = str;
    }

    public void fxn(boolean z) {
        this.rb = z;
    }
}
