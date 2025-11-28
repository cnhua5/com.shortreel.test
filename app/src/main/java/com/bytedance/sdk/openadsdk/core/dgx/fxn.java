package com.bytedance.sdk.openadsdk.core.dgx;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.ugeno.fxn;
import com.bytedance.sdk.component.rb.dgx;
import com.bytedance.sdk.component.rb.hie;
import com.bytedance.sdk.component.rb.xdg;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.sg;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.ss.texturerender.TextureRenderKeys;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes4.dex */
public class fxn implements com.bytedance.adsdk.ugeno.fxn {

    /* renamed from: com.bytedance.sdk.openadsdk.core.dgx.fxn$fxn, reason: collision with other inner class name */
    public interface InterfaceC0181fxn {
        void fxn(Drawable drawable);
    }

    public static class kg implements xdg {
        private final WeakReference<ImageView> fxn;
        private final int gff;
        private final int hm;
        private final fxn kg;

        public kg(ImageView imageView, fxn fxnVar, int i, int i2) {
            this.fxn = new WeakReference<>(imageView);
            this.kg = fxnVar;
            this.gff = i;
            this.hm = i2;
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(dgx dgxVar) {
            try {
                final ImageView imageView = this.fxn.get();
                if (imageView == null) {
                    return;
                }
                final Object objKg = dgxVar.kg();
                if (objKg instanceof Drawable) {
                    yws.fxn((Runnable) new tw("load_draw_img") { // from class: com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Object obj = objKg;
                                if (C1418oOooOoOooO.m3992oOooOoOooO(obj)) {
                                    C1419oOooooOooo.m3993oOooOoOooO(obj).start();
                                }
                            }
                            imageView.setImageDrawable((Drawable) objKg);
                        }
                    });
                    return;
                }
                if (!(objKg instanceof byte[])) {
                    if (objKg instanceof Bitmap) {
                        yws.fxn((Runnable) new tw("ug_load_bitmap") { // from class: com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.3
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap((Bitmap) objKg);
                            }
                        });
                    }
                } else {
                    if (dgxVar.rb()) {
                        if (Build.VERSION.SDK_INT <= 30) {
                            this.kg.fxn((byte[]) objKg, imageView);
                            return;
                        } else {
                            this.kg.fxn(imageView, (byte[]) objKg, this.gff, this.hm);
                            return;
                        }
                    }
                    if (this.kg.fxn((byte[]) objKg)) {
                        this.kg.fxn(imageView, (byte[]) objKg, this.gff, this.hm);
                        return;
                    }
                    final Bitmap bitmapFxn = new com.bytedance.sdk.component.rb.hm.gff.kg.kg(this.gff, this.hm, imageView.getScaleType(), Bitmap.Config.RGB_565, this.gff, this.hm).fxn((byte[]) objKg);
                    if (bitmapFxn != null) {
                        yws.fxn((Runnable) new tw("load_static_img") { // from class: com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.2
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap(bitmapFxn);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                dx.gff("ImageLoaderProvider", th.getMessage());
            }
        }
    }

    private void kg(final ImageView imageView, byte[] bArr, int i, int i2) {
        final Bitmap bitmapFxn = new com.bytedance.sdk.component.rb.hm.gff.kg.kg(i, i2, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i, i2).fxn(bArr);
        if (bitmapFxn != null) {
            yws.fxn((Runnable) new tw("loadStaticImage") { // from class: com.bytedance.sdk.openadsdk.core.dgx.fxn.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(bitmapFxn);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable kg(byte[] bArr) {
        FileOutputStream fileOutputStream;
        File fileFxn;
        try {
            boolean zGff = com.bytedance.sdk.openadsdk.multipro.kg.gff();
            fileFxn = sg.fxn(rmu.fxn(), zGff, zGff ? "UGEN_GIF_AD_CACHE/" : "/UGEN_GIF_CACHE/", "TT_UGEN_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileFxn);
        } catch (Throwable th) {
            th = th;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.write(bArr, 0, bArr.length);
            if (Build.VERSION.SDK_INT >= 28) {
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileFxn));
                try {
                    fileOutputStream.close();
                } catch (Throwable unused) {
                }
                return drawableDecodeDrawable;
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(rmu.fxn().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            try {
                fileOutputStream.close();
            } catch (Throwable unused2) {
            }
            return bitmapDrawable;
        } catch (Throwable th2) {
            th = th2;
            try {
                dx.fxn("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                }
                return null;
            } catch (Throwable th3) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th3;
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.fxn
    public void fxn(com.bytedance.adsdk.ugeno.core.dgx dgxVar, String str, ImageView imageView, int i, int i2, fxn.InterfaceC0134fxn interfaceC0134fxn) {
        String strFxn = gff.fxn(str);
        hie hieVarGff = com.bytedance.sdk.openadsdk.jq.hm.fxn(strFxn).gff(1);
        fxn(dgxVar, hieVarGff, strFxn);
        hieVarGff.fxn(new kg(imageView, this, i, i2), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(final ImageView imageView, byte[] bArr, int i, int i2) throws IOException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                final Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
                if (drawableDecodeDrawable != null) {
                    yws.fxn((Runnable) new tw("loadAnimatedDrawable") { // from class: com.bytedance.sdk.openadsdk.core.dgx.fxn.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Drawable drawable = drawableDecodeDrawable;
                            if (C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
                                C1419oOooooOooo.m3993oOooOoOooO(drawable).start();
                            }
                            imageView.setImageDrawable(drawableDecodeDrawable);
                        }
                    });
                    return;
                }
                return;
            } catch (IOException e) {
                dx.gff("ImageLoaderProvider", e.getMessage());
                return;
            }
        }
        kg(imageView, bArr, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(byte[] bArr, final ImageView imageView) {
        try {
            fxn(bArr, new InterfaceC0181fxn() { // from class: com.bytedance.sdk.openadsdk.core.dgx.fxn.3
                @Override // com.bytedance.sdk.openadsdk.core.dgx.fxn.InterfaceC0181fxn
                public void fxn(final Drawable drawable) {
                    yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgx.fxn.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Drawable drawable2 = drawable;
                                if (C1418oOooOoOooO.m3992oOooOoOooO(drawable2)) {
                                    C1419oOooooOooo.m3993oOooOoOooO(drawable2).start();
                                }
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e) {
            dx.gff("ImageLoaderProvider", e.getMessage());
        }
    }

    private void fxn(final byte[] bArr, final InterfaceC0181fxn interfaceC0181fxn) {
        yws.kg(new tw("pag_animation_drawable") { // from class: com.bytedance.sdk.openadsdk.core.dgx.fxn.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawableKg = fxn.this.kg(bArr);
                InterfaceC0181fxn interfaceC0181fxn2 = interfaceC0181fxn;
                if (interfaceC0181fxn2 != null) {
                    interfaceC0181fxn2.fxn(drawableKg);
                }
            }
        });
    }

    public boolean fxn(byte[] bArr) {
        return com.bytedance.sdk.component.utils.dgx.fxn(bArr, 0);
    }

    public void kg(com.bytedance.adsdk.ugeno.core.dgx dgxVar, String str, final fxn.InterfaceC0134fxn interfaceC0134fxn) {
        hie hieVarGff = com.bytedance.sdk.openadsdk.jq.hm.fxn(str).gff(2);
        fxn(dgxVar, hieVarGff, str);
        hieVarGff.fxn(new xdg() { // from class: com.bytedance.sdk.openadsdk.core.dgx.fxn.5
            @Override // com.bytedance.sdk.component.rb.xdg
            public void fxn(dgx dgxVar2) {
                if (dgxVar2 == null) {
                    interfaceC0134fxn.fxn(null);
                    return;
                }
                if (interfaceC0134fxn != null) {
                    Object objKg = dgxVar2.kg();
                    if (objKg instanceof Bitmap) {
                        interfaceC0134fxn.fxn((Bitmap) objKg);
                        return;
                    }
                    if (dgxVar2.kg() instanceof byte[]) {
                        try {
                            interfaceC0134fxn.fxn(BitmapFactory.decodeByteArray((byte[]) dgxVar2.kg(), 0, ((byte[]) dgxVar2.kg()).length));
                            return;
                        } catch (Throwable unused) {
                        }
                    }
                    interfaceC0134fxn.fxn(null);
                }
            }

            @Override // com.bytedance.sdk.component.rb.xdg
            public void fxn(int i, String str2, Throwable th) {
                fxn.InterfaceC0134fxn interfaceC0134fxn2 = interfaceC0134fxn;
                if (interfaceC0134fxn2 != null) {
                    interfaceC0134fxn2.fxn(null);
                }
            }
        }, 4);
    }

    @Override // com.bytedance.adsdk.ugeno.fxn
    public void fxn(com.bytedance.adsdk.ugeno.core.dgx dgxVar, String str, fxn.InterfaceC0134fxn interfaceC0134fxn) {
        kg(dgxVar, gff.fxn(str), interfaceC0134fxn);
    }

    private void fxn(com.bytedance.adsdk.ugeno.core.dgx dgxVar, @NonNull hie hieVar, String str) {
        Map<String, Object> mapKg;
        if (dgxVar == null || (mapKg = dgxVar.kg()) == null) {
            return;
        }
        Object obj = mapKg.get("image_info");
        if (obj instanceof Map) {
            hieVar.fxn((String) ((Map) obj).get(str));
        }
        String str2 = (String) mapKg.get(TextureRenderKeys.KEY_IS_BMF_VQSCORE_CACHE_DIR);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        hieVar.kg(str2);
    }
}
