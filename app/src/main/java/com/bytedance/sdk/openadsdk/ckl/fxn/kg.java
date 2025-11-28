package com.bytedance.sdk.openadsdk.ckl.fxn;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.qhf;

/* loaded from: classes4.dex */
public class kg {
    private String bh;
    private String fxn;
    private String gff;
    private int hm;
    private jz kg;
    private boolean rb;

    /* renamed from: sg, reason: collision with root package name */
    private int f20067sg;
    private int tw = 0;
    private int jq = 0;

    public String bh() {
        return this.bh;
    }

    public String fxn() {
        return this.fxn;
    }

    public String gff() {
        jz jzVar;
        if (TextUtils.isEmpty(this.gff) && (jzVar = this.kg) != null) {
            this.gff = qhf.fxn(jzVar);
        }
        return this.gff;
    }

    public int hm() {
        return this.hm;
    }

    public int jq() {
        return this.jq;
    }

    public jz kg() {
        return this.kg;
    }

    public boolean rb() {
        return this.rb;
    }

    public int sg() {
        return this.f20067sg;
    }

    public int tw() {
        return this.tw;
    }

    public void fxn(String str) {
        this.fxn = str;
    }

    public void kg(String str) {
        this.gff = str;
    }

    public void fxn(jz jzVar) {
        this.kg = jzVar;
    }

    public void kg(int i) {
        this.f20067sg = i;
    }

    public void fxn(int i) {
        this.hm = i;
    }

    public void fxn(boolean z) {
        this.rb = z;
    }

    public void gff(String str) {
        this.bh = str;
    }
}
