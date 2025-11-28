package com.bytedance.sdk.component.adexpress.bh;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class hie extends com.bytedance.adsdk.kg.bh {
    private Map<String, Bitmap> fxn;
    private String kg;

    public static class fxn implements com.bytedance.sdk.component.rb.xdg {
        private final WeakReference<hie> fxn;
        private final String gff;
        private final Map<String, Bitmap> hm;
        private final com.bytedance.adsdk.kg.hie kg;

        public fxn(hie hieVar, com.bytedance.adsdk.kg.hie hieVar2, String str, Map<String, Bitmap> map) {
            this.fxn = new WeakReference<>(hieVar);
            this.kg = hieVar2;
            this.gff = str;
            this.hm = map;
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
            Object objKg = dgxVar.kg();
            if (objKg instanceof Bitmap) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap((Bitmap) objKg, this.kg.fxn(), this.kg.kg(), false);
                this.hm.put(this.gff, bitmapCreateScaledBitmap);
                hie hieVar = this.fxn.get();
                if (hieVar != null) {
                    hieVar.fxn(this.kg.tw(), bitmapCreateScaledBitmap);
                }
            }
        }
    }

    public hie(Context context) {
        super(context);
        this.fxn = new HashMap();
    }

    public void setAnimationsLoop(boolean z) {
    }

    public void setData(Map<String, String> map) {
    }

    public void setImageLottieTosPath(String str) {
        this.kg = str;
    }

    public void setLottieAdDescMaxLength(int i) {
    }

    public void setLottieAdTitleMaxLength(int i) {
    }

    public void setLottieAppNameMaxLength(int i) {
    }

    public void tw() {
        if (TextUtils.isEmpty(this.kg)) {
            return;
        }
        setProgress(0.0f);
        fxn(true);
        setAnimationFromUrl(this.kg);
        setImageAssetDelegate(new com.bytedance.adsdk.kg.hm() { // from class: com.bytedance.sdk.component.adexpress.bh.hie.1
            @Override // com.bytedance.adsdk.kg.hm
            public Bitmap fxn(final com.bytedance.adsdk.kg.hie hieVar) {
                final String strTw = hieVar.tw();
                String strHie = hieVar.hie();
                String strJq = hieVar.jq();
                if (TextUtils.equals(strTw, "image_0") && TextUtils.equals(strJq, "Lark20201123-180048_2.png")) {
                    strJq = "hand.png";
                }
                Bitmap bitmap = (Bitmap) hie.this.fxn.get(strTw);
                if (bitmap != null) {
                    return bitmap;
                }
                if (TextUtils.isEmpty(strHie) || !TextUtils.isEmpty(strJq)) {
                    if (!TextUtils.isEmpty(strJq) && TextUtils.isEmpty(strHie)) {
                        strHie = strJq;
                    } else if (TextUtils.isEmpty(strJq) || TextUtils.isEmpty(strHie)) {
                        strHie = "";
                    } else {
                        strHie = strHie + strJq;
                    }
                }
                if (TextUtils.isEmpty(strHie)) {
                    return null;
                }
                com.bytedance.sdk.component.rb.hie hieVarFxn = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().rb().fxn(strHie).gff(2).fxn(new com.bytedance.sdk.component.rb.tw() { // from class: com.bytedance.sdk.component.adexpress.bh.hie.1.1
                    @Override // com.bytedance.sdk.component.rb.tw
                    public Bitmap fxn(Bitmap bitmap2) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, hieVar.fxn(), hieVar.kg(), false);
                        hie.this.fxn.put(strTw, bitmapCreateScaledBitmap);
                        return bitmapCreateScaledBitmap;
                    }
                });
                hie hieVar2 = hie.this;
                hieVarFxn.fxn(new fxn(hieVar2, hieVar, strTw, hieVar2.fxn));
                return (Bitmap) hie.this.fxn.get(strTw);
            }
        });
        fxn();
    }
}
