package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.je.fxn.fxn;
import java.util.Objects;

/* loaded from: classes4.dex */
public class rmu {

    public interface fxn {
        void fxn();

        void fxn(com.bytedance.sdk.openadsdk.je.fxn.kg kgVar);
    }

    public static void fxn(com.bytedance.sdk.openadsdk.je.fxn fxnVar, int i, int i2, fxn fxnVar2, String str) {
        fxn(fxnVar, i, i2, fxnVar2, str, 0);
    }

    public static void fxn(com.bytedance.sdk.openadsdk.je.fxn fxnVar, int i, int i2, final fxn fxnVar2, String str, int i3) {
        Objects.toString(fxnVar);
        com.bytedance.sdk.openadsdk.je.kg.kg().hm().fxn(fxnVar, new fxn.InterfaceC0219fxn() { // from class: com.bytedance.sdk.openadsdk.utils.rmu.1
            @Override // com.bytedance.sdk.openadsdk.je.fxn.fxn.InterfaceC0219fxn
            public void fxn(String str2, com.bytedance.sdk.openadsdk.je.fxn.kg kgVar) {
                fxn fxnVar3;
                if (kgVar.rb() && (fxnVar3 = fxnVar2) != null) {
                    fxnVar3.fxn(kgVar);
                    return;
                }
                fxn fxnVar4 = fxnVar2;
                if (fxnVar4 != null) {
                    fxnVar4.fxn();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.je.fxn.fxn.InterfaceC0219fxn
            public void fxn(int i4, String str2, Throwable th) {
                fxn fxnVar3 = fxnVar2;
                if (fxnVar3 != null) {
                    fxnVar3.fxn();
                }
            }
        }, i, i2, ImageView.ScaleType.CENTER_INSIDE, str, i3, null);
    }

    public static Drawable fxn(byte[] bArr, int i) {
        if (bArr != null && bArr.length > 0) {
            try {
                return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            } catch (Throwable unused) {
                return new ColorDrawable(0);
            }
        }
        return new ColorDrawable(0);
    }
}
