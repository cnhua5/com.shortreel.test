package com.bytedance.adsdk.ugeno.jq.hm;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.core.bh;
import com.bytedance.adsdk.ugeno.core.dgx;
import com.bytedance.adsdk.ugeno.fxn;
import com.bytedance.adsdk.ugeno.rb;
import com.bytedance.adsdk.ugeno.sg.hm;
import com.bytedance.adsdk.ugeno.sg.tw;
import org.json.JSONException;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes3.dex */
public class gff extends com.bytedance.adsdk.ugeno.kg.gff<fxn> {
    protected ImageView.ScaleType bmc;
    private float cj;
    protected String fxn;
    private int jt;
    protected String oox;
    private float op;
    protected boolean vkm;

    /* renamed from: com.bytedance.adsdk.ugeno.jq.hm.gff$1 */
    public class AnonymousClass1 implements fxn.InterfaceC0134fxn {

        /* renamed from: com.bytedance.adsdk.ugeno.jq.hm.gff$1$1 */
        public class RunnableC01391 implements Runnable {
            final /* synthetic */ Bitmap fxn;

            public RunnableC01391(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setImageBitmap(bitmap);
            }
        }

        /* renamed from: com.bytedance.adsdk.ugeno.jq.hm.gff$1$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ Drawable fxn;

            public AnonymousClass2(Drawable drawable) {
                drawable = drawable;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setBackground(drawable);
            }
        }

        public AnonymousClass1() {
        }

        @Override // com.bytedance.adsdk.ugeno.fxn.InterfaceC0134fxn
        public void fxn(Bitmap bitmap) {
            if (bitmap == null) {
                if (((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz != null) {
                    bh unused = ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz;
                    return;
                }
                return;
            }
            if (((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz != null) {
                bh unused2 = ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz;
            }
            Bitmap bitmapFxn = tw.fxn(((com.bytedance.adsdk.ugeno.kg.gff) gff.this).kg, bitmap, (int) gff.this.cj);
            if (bitmapFxn != null) {
                tw.fxn(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jq.hm.gff.1.1
                    final /* synthetic */ Bitmap fxn;

                    public RunnableC01391(Bitmap bitmapFxn2) {
                        bitmap = bitmapFxn2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setImageBitmap(bitmap);
                    }
                });
            }
            gff gffVar = gff.this;
            if (gffVar.vkm || gffVar.op > 0.0f) {
                Bitmap bitmapFxn2 = tw.fxn(((com.bytedance.adsdk.ugeno.kg.gff) gff.this).kg, bitmap, gff.this.op > 0.0f ? (int) gff.this.op : 10);
                if (bitmapFxn2 != null) {
                    tw.fxn(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jq.hm.gff.1.2
                        final /* synthetic */ Drawable fxn;

                        public AnonymousClass2(Drawable drawable) {
                            drawable = drawable;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setBackground(drawable);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: com.bytedance.adsdk.ugeno.jq.hm.gff$2 */
    public class AnonymousClass2 implements fxn.InterfaceC0134fxn {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.adsdk.ugeno.fxn.InterfaceC0134fxn
        public void fxn(Bitmap bitmap) {
            if (bitmap == null) {
                if (((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz != null) {
                    bh unused = ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz;
                }
            } else if (((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz != null) {
                bh unused2 = ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz;
            }
        }
    }

    /* renamed from: com.bytedance.adsdk.ugeno.jq.hm.gff$3 */
    public class AnonymousClass3 implements fxn.InterfaceC0134fxn {

        /* renamed from: com.bytedance.adsdk.ugeno.jq.hm.gff$3$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap fxn;

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (bitmap != null) {
                    ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setBackground(new BitmapDrawable(((com.bytedance.adsdk.ugeno.kg.gff) gff.this).kg.getResources(), bitmap));
                }
            }
        }

        public AnonymousClass3() {
        }

        @Override // com.bytedance.adsdk.ugeno.fxn.InterfaceC0134fxn
        public void fxn(Bitmap bitmap) {
            if (bitmap == null) {
                return;
            }
            tw.fxn(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jq.hm.gff.3.1
                final /* synthetic */ Bitmap fxn;

                public AnonymousClass1(Bitmap bitmap2) {
                    bitmap = bitmap2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (bitmap != null) {
                        ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setBackground(new BitmapDrawable(((com.bytedance.adsdk.ugeno.kg.gff) gff.this).kg.getResources(), bitmap));
                    }
                }
            });
        }
    }

    /* renamed from: com.bytedance.adsdk.ugeno.jq.hm.gff$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Drawable drawable = ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).getDrawable();
            if (Build.VERSION.SDK_INT < 28 || !C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
                return;
            }
            C1419oOooooOooo.m3993oOooOoOooO(drawable).start();
        }
    }

    public gff(Context context) {
        super(context);
        this.bmc = ImageView.ScaleType.FIT_XY;
        this.jt = -1;
        this.cj = -1.0f;
        this.op = -1.0f;
    }

    private ImageView.ScaleType dgx(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    private void hie() {
        if (this.cj > 0.0f) {
            rb.fxn().kg().fxn(this.jq, this.fxn, new fxn.InterfaceC0134fxn() { // from class: com.bytedance.adsdk.ugeno.jq.hm.gff.1

                /* renamed from: com.bytedance.adsdk.ugeno.jq.hm.gff$1$1 */
                public class RunnableC01391 implements Runnable {
                    final /* synthetic */ Bitmap fxn;

                    public RunnableC01391(Bitmap bitmapFxn2) {
                        bitmap = bitmapFxn2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setImageBitmap(bitmap);
                    }
                }

                /* renamed from: com.bytedance.adsdk.ugeno.jq.hm.gff$1$2 */
                public class AnonymousClass2 implements Runnable {
                    final /* synthetic */ Drawable fxn;

                    public AnonymousClass2(Drawable drawable) {
                        drawable = drawable;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setBackground(drawable);
                    }
                }

                public AnonymousClass1() {
                }

                @Override // com.bytedance.adsdk.ugeno.fxn.InterfaceC0134fxn
                public void fxn(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz != null) {
                            bh unused = ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz;
                            return;
                        }
                        return;
                    }
                    if (((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz != null) {
                        bh unused2 = ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz;
                    }
                    Bitmap bitmapFxn2 = tw.fxn(((com.bytedance.adsdk.ugeno.kg.gff) gff.this).kg, bitmap, (int) gff.this.cj);
                    if (bitmapFxn2 != null) {
                        tw.fxn(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jq.hm.gff.1.1
                            final /* synthetic */ Bitmap fxn;

                            public RunnableC01391(Bitmap bitmapFxn22) {
                                bitmap = bitmapFxn22;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setImageBitmap(bitmap);
                            }
                        });
                    }
                    gff gffVar = gff.this;
                    if (gffVar.vkm || gffVar.op > 0.0f) {
                        Bitmap bitmapFxn22 = tw.fxn(((com.bytedance.adsdk.ugeno.kg.gff) gff.this).kg, bitmap, gff.this.op > 0.0f ? (int) gff.this.op : 10);
                        if (bitmapFxn22 != null) {
                            tw.fxn(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jq.hm.gff.1.2
                                final /* synthetic */ Drawable fxn;

                                public AnonymousClass2(Drawable drawable) {
                                    drawable = drawable;
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setBackground(drawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.fxn fxnVarKg = rb.fxn().kg();
        dgx dgxVar = this.jq;
        String str = this.fxn;
        T t = this.rb;
        fxnVarKg.fxn(dgxVar, str, (ImageView) t, ((fxn) t).getWidth(), ((fxn) this.rb).getHeight(), new fxn.InterfaceC0134fxn() { // from class: com.bytedance.adsdk.ugeno.jq.hm.gff.2
            public AnonymousClass2() {
            }

            @Override // com.bytedance.adsdk.ugeno.fxn.InterfaceC0134fxn
            public void fxn(Bitmap bitmap) {
                if (bitmap == null) {
                    if (((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz != null) {
                        bh unused = ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz;
                    }
                } else if (((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz != null) {
                    bh unused2 = ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).uz;
                }
            }
        });
        if (this.vkm || this.op > 0.0f) {
            rb.fxn().kg().fxn(this.jq, this.fxn, new fxn.InterfaceC0134fxn() { // from class: com.bytedance.adsdk.ugeno.jq.hm.gff.3

                /* renamed from: com.bytedance.adsdk.ugeno.jq.hm.gff$3$1 */
                public class AnonymousClass1 implements Runnable {
                    final /* synthetic */ Bitmap fxn;

                    public AnonymousClass1(Bitmap bitmap2) {
                        bitmap = bitmap2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (bitmap != null) {
                            ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setBackground(new BitmapDrawable(((com.bytedance.adsdk.ugeno.kg.gff) gff.this).kg.getResources(), bitmap));
                        }
                    }
                }

                public AnonymousClass3() {
                }

                @Override // com.bytedance.adsdk.ugeno.fxn.InterfaceC0134fxn
                public void fxn(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    tw.fxn(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jq.hm.gff.3.1
                        final /* synthetic */ Bitmap fxn;

                        public AnonymousClass1(Bitmap bitmap2) {
                            bitmap = bitmap2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (bitmap != null) {
                                ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).setBackground(new BitmapDrawable(((com.bytedance.adsdk.ugeno.kg.gff) gff.this).kg.getResources(), bitmap));
                            }
                        }
                    });
                }
            });
        }
    }

    private void jq() throws NumberFormatException {
        if (TextUtils.isEmpty(this.fxn)) {
            return;
        }
        ((fxn) this.rb).setImageDrawable(null);
        if (!this.fxn.startsWith("local://")) {
            if (!this.fxn.startsWith("@")) {
                hie();
                return;
            } else {
                ((fxn) this.rb).setImageResource(Integer.parseInt(this.fxn.substring(1)));
                return;
            }
        }
        try {
            String strReplace = this.fxn.replace("local://", "");
            if (TextUtils.equals(gff(), "raw")) {
                ((fxn) this.rb).setImageResource(hm.fxn(this.kg, strReplace));
            } else {
                ((fxn) this.rb).setImageResource(hm.kg(this.kg, strReplace));
            }
        } catch (Exception unused) {
        }
    }

    public String gff() {
        return this.oox;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    /* renamed from: hm */
    public fxn fxn() {
        fxn fxnVar = new fxn(this.kg);
        fxnVar.fxn(this);
        return fxnVar;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException, NumberFormatException {
        super.kg();
        jq();
        ((fxn) this.rb).setScaleType(this.bmc);
        ((fxn) this.rb).setBorderColor(this.kwn);
        ((fxn) this.rb).setCornerRadius(this.ps);
        ((fxn) this.rb).setBorderWidth(this.ln);
        int i = this.jt;
        if (i != -1) {
            ((fxn) this.rb).setColorFilter(i);
        }
    }

    public void mvp(String str) {
        this.fxn = str;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff, com.bytedance.adsdk.ugeno.hm
    public void sg() {
        super.sg();
        ((fxn) this.rb).post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jq.hm.gff.4
            public AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((fxn) ((com.bytedance.adsdk.ugeno.kg.gff) gff.this).rb).getDrawable();
                if (Build.VERSION.SDK_INT < 28 || !C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
                    return;
                }
                C1419oOooooOooo.m3993oOooOoOooO(drawable).start();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff, com.bytedance.adsdk.ugeno.hm
    public void tw() {
        super.tw();
        Drawable drawable = ((fxn) this.rb).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
            return;
        }
        C1419oOooooOooo.m3993oOooOoOooO(drawable).stop();
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.fxn(str, str2);
        str.getClass();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.bmc = dgx(str2);
                break;
            case "imageBlur":
                this.cj = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, -1.0f);
                break;
            case "isBgGaussianBlur":
                this.vkm = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, false);
                break;
            case "src":
                this.fxn = str2;
                break;
            case "tintColor":
                this.jt = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2);
                break;
            case "imageBgBlur":
                this.op = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, -1.0f);
                break;
        }
    }
}
