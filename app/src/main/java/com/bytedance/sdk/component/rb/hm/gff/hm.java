package com.bytedance.sdk.component.rb.hm.gff;

import com.bytedance.sdk.component.rb.dgx;
import java.util.Map;

/* loaded from: classes3.dex */
public class hm<T> implements dgx {
    private int bh;
    private int dgx;
    private String fxn;
    private T gff;
    private com.bytedance.sdk.component.rb.sg hie;
    private T hm;
    private boolean jq;
    private String kg;
    private int rb;

    /* renamed from: sg, reason: collision with root package name */
    private Map<String, String> f20031sg;
    private boolean tw;

    @Override // com.bytedance.sdk.component.rb.dgx
    public boolean bh() {
        return this.jq;
    }

    public hm fxn(gff gffVar, T t) {
        this.gff = t;
        this.fxn = gffVar.hie();
        this.kg = gffVar.fxn();
        this.rb = gffVar.kg();
        this.bh = gffVar.gff();
        this.jq = gffVar.rlu();
        this.hie = gffVar.ckl();
        this.dgx = gffVar.xdg();
        return this;
    }

    @Override // com.bytedance.sdk.component.rb.dgx
    public T gff() {
        return this.hm;
    }

    @Override // com.bytedance.sdk.component.rb.dgx
    public Map<String, String> hm() {
        return this.f20031sg;
    }

    @Override // com.bytedance.sdk.component.rb.dgx
    public T kg() {
        return this.gff;
    }

    @Override // com.bytedance.sdk.component.rb.dgx
    public boolean rb() {
        return this.tw;
    }

    @Override // com.bytedance.sdk.component.rb.dgx
    public int sg() {
        return this.dgx;
    }

    public hm fxn(gff gffVar, T t, Map<String, String> map, boolean z) {
        this.f20031sg = map;
        this.tw = z;
        return fxn(gffVar, t);
    }

    @Override // com.bytedance.sdk.component.rb.dgx
    public String fxn() {
        return this.kg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.rb.dgx
    public void fxn(Object obj) {
        this.hm = this.gff;
        this.gff = obj;
    }
}
