package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bytedance.sdk.openadsdk.core.bh;

/* loaded from: classes4.dex */
public class rb extends bh {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile rb fxn;

    private rb(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bh
    public /* bridge */ /* synthetic */ bh.gff fxn() {
        return super.fxn();
    }

    public static rb fxn(Context context) {
        if (fxn == null) {
            synchronized (rb.class) {
                try {
                    if (fxn == null) {
                        fxn = new rb(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }
}
