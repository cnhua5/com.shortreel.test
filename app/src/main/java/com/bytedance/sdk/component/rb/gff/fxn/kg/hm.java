package com.bytedance.sdk.component.rb.gff.fxn.kg;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.rb.rmu;

/* loaded from: classes3.dex */
public class hm implements rmu {
    private final rmu fxn;
    private final com.bytedance.sdk.component.rb.gff.fxn.kg kg;

    public hm(rmu rmuVar) {
        this(rmuVar, null);
    }

    public hm(rmu rmuVar, com.bytedance.sdk.component.rb.gff.fxn.kg kgVar) {
        this.fxn = rmuVar;
        this.kg = kgVar;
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
