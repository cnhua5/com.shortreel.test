package com.bytedance.sdk.openadsdk.core.gff;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public abstract class rb extends fxn {
    public rb(@NonNull Context context, @NonNull jz jzVar, @NonNull String str, int i) {
        super(context, jzVar, str, i);
    }

    public abstract void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, int i, int i2, int i3, boolean z);

    @Override // com.bytedance.sdk.openadsdk.core.gff.fxn, com.bytedance.sdk.openadsdk.core.gff.kg, com.bytedance.sdk.openadsdk.core.gff.gff
    public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
        if (fxn(view, z)) {
            fxn(view, f, f2, f3, f4, sparseArray, this.zn, this.ke, this.mve, z);
        }
        super.fxn(view, f, f2, f3, f4, sparseArray, z);
    }
}
