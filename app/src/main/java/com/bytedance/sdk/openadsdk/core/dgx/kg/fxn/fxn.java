package com.bytedance.sdk.openadsdk.core.dgx.kg.fxn;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.kg.hie;
import com.bytedance.adsdk.kg.hm;
import com.bytedance.adsdk.ugeno.fxn;
import com.bytedance.adsdk.ugeno.kg.gff;
import com.bytedance.adsdk.ugeno.rb;
import com.bytedance.adsdk.ugeno.sg.tw;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class fxn extends gff<kg> {
    protected HashMap<String, Bitmap> bmc;
    private boolean cj;
    protected String fxn;
    private boolean jch;
    private String jt;
    private float lu;
    protected ImageView.ScaleType oox;
    private boolean op;
    private float opx;
    private boolean qx;
    protected ImageView.ScaleType vkm;
    private int zc;

    /* renamed from: com.bytedance.sdk.openadsdk.core.dgx.kg.fxn.fxn$1, reason: invalid class name */
    public class AnonymousClass1 implements hm {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.adsdk.kg.hm
        public Bitmap fxn(final hie hieVar) {
            final String strFxn;
            if (hieVar == null) {
                return null;
            }
            String strHie = hieVar.hie();
            String strJq = hieVar.jq();
            if (!TextUtils.isEmpty(strHie) && TextUtils.isEmpty(strJq)) {
                strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(strHie, ((gff) fxn.this).hm);
            } else if (!TextUtils.isEmpty(strJq) && TextUtils.isEmpty(strHie)) {
                strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(strJq, ((gff) fxn.this).hm);
            } else if (TextUtils.isEmpty(strJq) || TextUtils.isEmpty(strHie)) {
                strFxn = null;
            } else {
                strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(strHie, ((gff) fxn.this).hm) + com.bytedance.adsdk.ugeno.gff.kg.fxn(strJq, ((gff) fxn.this).hm);
            }
            if (TextUtils.isEmpty(strFxn)) {
                return null;
            }
            Bitmap bitmap = fxn.this.bmc.get(strFxn);
            if (bitmap != null) {
                return bitmap;
            }
            rb.fxn().kg().fxn(((gff) fxn.this).jq, strFxn, new fxn.InterfaceC0134fxn() { // from class: com.bytedance.sdk.openadsdk.core.dgx.kg.fxn.fxn.1.1
                @Override // com.bytedance.adsdk.ugeno.fxn.InterfaceC0134fxn
                public void fxn(Bitmap bitmap2) {
                    if (bitmap2 != null) {
                        final Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, hieVar.fxn(), hieVar.kg(), false);
                        fxn.this.bmc.put(strFxn, bitmapCreateScaledBitmap);
                        tw.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgx.kg.fxn.fxn.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((kg) ((gff) fxn.this).rb).fxn(hieVar.tw(), bitmapCreateScaledBitmap);
                            }
                        });
                    }
                }
            });
            return fxn.this.bmc.get(strFxn);
        }
    }

    public fxn(Context context) {
        super(context);
        this.jt = "images";
        this.jch = true;
        this.opx = 1.0f;
        this.vkm = ImageView.ScaleType.FIT_CENTER;
        this.oox = ImageView.ScaleType.FIT_XY;
        this.bmc = new HashMap<>();
    }

    private String dgx(String str) {
        return (!TextUtils.isEmpty(str) && str.contains("local")) ? str.contains("shake_phone") ? "lottie_json/shake_phone.json" : str.contains("swipe_right") ? "lottie_json/swipe_right.json" : "" : "";
    }

    private ImageView.ScaleType mvp(String str) {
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
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    private ImageView.ScaleType rlu(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        switch (str) {
            case "center":
            case "none":
                return ImageView.ScaleType.CENTER;
            case "fit":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    /* renamed from: gff, reason: merged with bridge method [inline-methods] */
    public kg fxn() {
        kg kgVar = new kg(this.kg);
        kgVar.fxn(this);
        return kgVar;
    }

    public void hm() {
        T t = this.rb;
        if (t != 0) {
            ((kg) t).fxn();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException {
        super.kg();
        ((kg) this.rb).setProgress(this.lu);
        if (this.opx <= 0.0f) {
            this.opx = 1.0f;
        }
        ((kg) this.rb).setSpeed(this.opx);
        if (this.fxn.startsWith("local")) {
            ((kg) this.rb).setAnimation(dgx(this.fxn));
            ((kg) this.rb).setImageAssetsFolder(this.jt);
        } else {
            ((kg) this.rb).setAnimationFromUrl(this.fxn);
        }
        ((kg) this.rb).setImageAssetDelegate(new AnonymousClass1());
        if (ci()) {
            ((kg) this.rb).setScaleType(this.oox);
        } else {
            ((kg) this.rb).setScaleType(this.vkm);
        }
        if (ci()) {
            ((kg) this.rb).setRepeatCount(this.zc);
        } else {
            ((kg) this.rb).fxn(this.op);
        }
        if (!ci()) {
            T t = this.rb;
            if (t != 0) {
                ((kg) t).fxn();
                return;
            }
            return;
        }
        T t2 = this.rb;
        if (t2 == 0 || !this.jch) {
            return;
        }
        ((kg) t2).fxn();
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
                this.oox = rlu(str2);
                break;
            case "scaleType":
                this.vkm = mvp(str2);
                break;
            case "progress":
                this.lu = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case "imagePath":
                this.jt = str2;
                break;
            case "autoReverse":
                this.cj = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, false);
                break;
            case "src":
                this.fxn = com.bytedance.sdk.openadsdk.core.dgx.gff.fxn(str2);
                break;
            case "loop":
                if (ci()) {
                    this.zc = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0);
                    break;
                } else {
                    this.op = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, false);
                    break;
                }
            case "speed":
                this.opx = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 1.0f);
                break;
            case "autoPlay":
                this.qx = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, false);
                break;
            case "autoplay":
                this.jch = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, true);
                break;
        }
    }

    public void fxn(AnimatorListenerAdapter animatorListenerAdapter) {
        ((kg) this.rb).fxn(animatorListenerAdapter);
    }
}
