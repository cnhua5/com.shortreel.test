package com.bytedance.sdk.component.rb.hm.gff.fxn.kg;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.rb.rmu;

/* loaded from: classes3.dex */
public class gff implements rmu {
    private final rmu fxn;
    private final com.bytedance.sdk.component.rb.hm.gff.fxn.fxn kg;

    public gff(rmu rmuVar) {
        this(rmuVar, null);
    }

    public gff(rmu rmuVar, com.bytedance.sdk.component.rb.hm.gff.fxn.fxn fxnVar) {
        this.fxn = rmuVar;
        this.kg = fxnVar;
    }

    @Override // com.bytedance.sdk.component.rb.fxn
    public boolean kg(String str) {
        return this.fxn.kg(str);
    }

    @Override // com.bytedance.sdk.component.rb.fxn
    public boolean fxn(String str, Bitmap bitmap) {
        return this.fxn.fxn(str, bitmap);
    }

    @Override // com.bytedance.sdk.component.rb.fxn
    public Bitmap fxn(String str) {
        return this.fxn.fxn(str);
    }
}
