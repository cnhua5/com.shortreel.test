package com.bytedance.sdk.openadsdk.jq;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.rb.dgx;
import com.bytedance.sdk.component.rb.xdg;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.lang.ref.WeakReference;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes4.dex */
public class gff implements xdg {
    private final WeakReference<ImageView> fxn;
    private xdg gff;
    private final String kg = "ImageLoaderToViewWrapper";

    /* renamed from: com.bytedance.sdk.openadsdk.jq.gff$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ ImageView fxn;
        final /* synthetic */ Object kg;

        public AnonymousClass1(ImageView imageView, Object obj) {
            imageView = imageView;
            obj = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            imageView.setImageBitmap((Bitmap) obj);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.jq.gff$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Object fxn;
        final /* synthetic */ ImageView kg;

        public AnonymousClass2(Object obj, ImageView imageView) {
            obj = obj;
            imageView = imageView;
        }

        @Override // java.lang.Runnable
        public void run() {
            gff.this.fxn(obj, imageView);
        }
    }

    private gff(ImageView imageView, xdg xdgVar) {
        this.fxn = new WeakReference<>(imageView);
        this.gff = xdgVar;
    }

    public static xdg fxn(jz jzVar, String str, ImageView imageView) {
        return new kg(jzVar, str, new gff(imageView));
    }

    public static xdg fxn(jz jzVar, String str, ImageView imageView, xdg xdgVar) {
        return new kg(jzVar, str, new gff(imageView, xdgVar));
    }

    private gff(ImageView imageView) {
        this.fxn = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.rb.xdg
    public void fxn(dgx dgxVar) {
        ImageView imageView = this.fxn.get();
        if (imageView != null) {
            Object objKg = dgxVar.kg();
            if (objKg instanceof Bitmap) {
                if (yws.bh()) {
                    imageView.setImageBitmap((Bitmap) objKg);
                } else {
                    zu.gff().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.jq.gff.1
                        final /* synthetic */ ImageView fxn;
                        final /* synthetic */ Object kg;

                        public AnonymousClass1(ImageView imageView2, Object objKg2) {
                            imageView = imageView2;
                            obj = objKg2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageBitmap((Bitmap) obj);
                        }
                    });
                }
                xdg xdgVar = this.gff;
                if (xdgVar != null) {
                    xdgVar.fxn(dgxVar);
                    return;
                }
                return;
            }
            if (objKg2 instanceof Drawable) {
                if (yws.bh()) {
                    fxn(objKg2, imageView2);
                } else {
                    zu.gff().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.jq.gff.2
                        final /* synthetic */ Object fxn;
                        final /* synthetic */ ImageView kg;

                        public AnonymousClass2(Object objKg2, ImageView imageView2) {
                            obj = objKg2;
                            imageView = imageView2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            gff.this.fxn(obj, imageView);
                        }
                    });
                }
            }
        }
    }

    public void fxn(Object obj, ImageView imageView) {
        if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(obj)) {
            C1419oOooooOooo.m3993oOooOoOooO(obj).start();
        }
        imageView.setImageDrawable((Drawable) obj);
    }

    @Override // com.bytedance.sdk.component.rb.xdg
    public void fxn(int i, String str, @Nullable Throwable th) {
        xdg xdgVar = this.gff;
        if (xdgVar != null) {
            xdgVar.fxn(i, str, th);
        }
    }
}
