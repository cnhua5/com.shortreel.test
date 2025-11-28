package com.bytedance.sdk.component.bh.fxn.fxn.fxn;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bytedance.sdk.component.bh.fxn.fxn.fxn.kg;

/* loaded from: classes3.dex */
public class fxn extends kg {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile fxn fxn;

    private fxn(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.fxn.kg
    public /* bridge */ /* synthetic */ kg.C0156kg fxn() {
        return super.fxn();
    }

    public static fxn fxn(Context context) {
        if (fxn == null) {
            synchronized (fxn.class) {
                try {
                    if (fxn == null) {
                        fxn = new fxn(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }
}
