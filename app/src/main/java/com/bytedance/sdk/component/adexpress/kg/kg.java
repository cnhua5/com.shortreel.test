package com.bytedance.sdk.component.adexpress.kg;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.kg.hie;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;

/* loaded from: classes3.dex */
public class kg implements hie {
    private int bh;
    private Context fxn;
    private ThemeStatusBroadcastReceiver gff;
    private tw hm;
    private com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn kg;
    private rlu rb;

    public kg(Context context, rlu rluVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.rb.tw twVar, tw twVar2, com.bytedance.sdk.component.adexpress.dynamic.bh.fxn fxnVar, com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn fxnVar2) {
        this.fxn = context;
        this.rb = rluVar;
        this.gff = themeStatusBroadcastReceiver;
        this.hm = twVar2;
        if (fxnVar2 != null) {
            this.kg = fxnVar2;
        } else {
            this.kg = new com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn(context, themeStatusBroadcastReceiver, z, twVar, rluVar, fxnVar);
        }
        this.kg.fxn(this.hm);
        if (twVar instanceof com.bytedance.sdk.component.adexpress.dynamic.rb.sg) {
            this.bh = 3;
        } else {
            this.bh = 2;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie
    public boolean fxn(final hie.fxn fxnVar) {
        this.rb.rb().fxn(this.bh);
        this.kg.fxn(new sg() { // from class: com.bytedance.sdk.component.adexpress.kg.kg.1
            @Override // com.bytedance.sdk.component.adexpress.kg.sg
            public void fxn(View view, zu zuVar) {
                if (fxnVar.gff()) {
                    return;
                }
                kg.this.rb.rb().rb(kg.this.bh);
                kg.this.rb.rb().bh(kg.this.bh);
                kg.this.rb.rb().hie();
                ckl cklVarKg = fxnVar.kg();
                if (cklVarKg == null) {
                    return;
                }
                cklVarKg.fxn(kg.this.kg, zuVar);
                fxnVar.fxn(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.kg.sg
            public void fxn(int i, String str) {
                kg.this.rb.rb().fxn(kg.this.bh, i, str, fxnVar.kg(kg.this));
                if (fxnVar.kg(kg.this)) {
                    fxnVar.fxn(kg.this);
                    return;
                }
                ckl cklVarKg = fxnVar.kg();
                if (cklVarKg == null) {
                    return;
                }
                cklVarKg.a_(i);
            }
        });
        return true;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.hm kg() {
        com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn fxnVar = this.kg;
        if (fxnVar != null) {
            return fxnVar.hm();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie
    public void fxn() {
        com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn fxnVar = this.kg;
        if (fxnVar != null) {
            fxnVar.kg();
        }
    }
}
