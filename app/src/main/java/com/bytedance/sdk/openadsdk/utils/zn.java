package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes4.dex */
public class zn implements com.bytedance.sdk.component.rb.xdg {
    private final WeakReference<ImageView> fxn;

    public zn(ImageView imageView) {
        this.fxn = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.rb.xdg
    public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
        ImageView imageView = this.fxn.get();
        if (imageView == null) {
            return;
        }
        try {
            Object objKg = dgxVar.kg();
            if (objKg instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) objKg);
                return;
            }
            if (!(objKg instanceof Drawable)) {
                imageView.setVisibility(8);
                return;
            }
            if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(objKg)) {
                C1419oOooooOooo.m3993oOooOoOooO(objKg).start();
            }
            imageView.setImageDrawable((Drawable) objKg);
        } catch (Throwable unused) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.rb.xdg
    public void fxn(int i, String str, @Nullable Throwable th) {
        ImageView imageView = this.fxn.get();
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }
}
