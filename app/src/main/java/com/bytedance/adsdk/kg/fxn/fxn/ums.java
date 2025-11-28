package com.bytedance.adsdk.kg.fxn.fxn;

import com.bytedance.adsdk.kg.fxn.kg.fxn;
import com.bytedance.adsdk.kg.gff.kg.ud;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class ums implements gff, fxn.InterfaceC0131fxn {
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> bh;
    private final String fxn;
    private final List<fxn.InterfaceC0131fxn> gff = new ArrayList();
    private final ud.fxn hm;
    private final boolean kg;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> rb;

    /* renamed from: sg */
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> f19878sg;

    public ums(com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.gff.kg.ud udVar) {
        this.fxn = udVar.fxn();
        this.kg = udVar.bh();
        this.hm = udVar.kg();
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn = udVar.hm().fxn();
        this.rb = fxnVarFxn;
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn2 = udVar.gff().fxn();
        this.bh = fxnVarFxn2;
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn3 = udVar.rb().fxn();
        this.f19878sg = fxnVarFxn3;
        fxnVar.fxn(fxnVarFxn);
        fxnVar.fxn(fxnVarFxn2);
        fxnVar.fxn(fxnVarFxn3);
        fxnVarFxn.fxn(this);
        fxnVarFxn2.fxn(this);
        fxnVarFxn3.fxn(this);
    }

    public boolean bh() {
        return this.kg;
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.gff
    public void fxn(List<gff> list, List<gff> list2) {
    }

    public com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> gff() {
        return this.rb;
    }

    public com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> hm() {
        return this.bh;
    }

    public ud.fxn kg() {
        return this.hm;
    }

    public com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> rb() {
        return this.f19878sg;
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        for (int i = 0; i < this.gff.size(); i++) {
            this.gff.get(i).fxn();
        }
    }

    public void fxn(fxn.InterfaceC0131fxn interfaceC0131fxn) {
        this.gff.add(interfaceC0131fxn);
    }
}
