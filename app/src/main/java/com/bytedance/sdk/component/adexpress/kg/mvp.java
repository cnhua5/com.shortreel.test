package com.bytedance.sdk.component.adexpress.kg;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.kg.hie;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class mvp implements hie.fxn {
    ckl fxn;
    private jq gff;
    private AtomicBoolean hm = new AtomicBoolean(false);

    @NonNull
    private List<hie> kg;

    public mvp(List<hie> list, jq jqVar) {
        this.kg = list;
        this.gff = jqVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie.fxn
    public void fxn() {
        this.gff.hm();
        Iterator<hie> it = this.kg.iterator();
        while (it.hasNext() && !it.next().fxn(this)) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie.fxn
    public boolean gff() {
        return this.hm.get();
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie.fxn
    public boolean kg(hie hieVar) {
        int iIndexOf = this.kg.indexOf(hieVar);
        return iIndexOf < this.kg.size() - 1 && iIndexOf >= 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie.fxn
    public ckl kg() {
        return this.fxn;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie.fxn
    public void fxn(hie hieVar) {
        int iIndexOf = this.kg.indexOf(hieVar);
        if (iIndexOf < 0) {
            return;
        }
        do {
            iIndexOf++;
            if (iIndexOf >= this.kg.size()) {
                return;
            }
        } while (!this.kg.get(iIndexOf).fxn(this));
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie.fxn
    public void fxn(ckl cklVar) {
        this.fxn = cklVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie.fxn
    public void fxn(boolean z) {
        this.hm.getAndSet(z);
    }
}
