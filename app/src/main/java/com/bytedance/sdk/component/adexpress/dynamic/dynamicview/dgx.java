package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes3.dex */
public class dgx extends bh {
    private String fxn;

    public static class fxn implements com.bytedance.sdk.component.rb.tw {
        private final WeakReference<Context> fxn;

        public fxn(Context context) {
            this.fxn = new WeakReference<>(context);
        }

        @Override // com.bytedance.sdk.component.rb.tw
        public Bitmap fxn(Bitmap bitmap) {
            Context context = this.fxn.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.hm.fxn.fxn(context, bitmap, 25);
            }
            return null;
        }
    }

    public static class kg implements com.bytedance.sdk.component.rb.xdg {
        private WeakReference<View> fxn;
        private Resources kg;

        public kg(View view, Resources resources) {
            this.fxn = new WeakReference<>(view);
            this.kg = resources;
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
            Object objKg;
            View view = this.fxn.get();
            if (view == null || (objKg = dgxVar.kg()) == null || dgxVar.gff() == null) {
                return;
            }
            if (objKg instanceof Bitmap) {
                view.setBackground(new BitmapDrawable(this.kg, (Bitmap) objKg));
            } else if (objKg instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(objKg)) {
                    C1419oOooooOooo.m3993oOooOoOooO(objKg).start();
                }
                view.setBackground((Drawable) objKg);
            }
        }
    }

    public dgx(Context context, @NonNull DynamicRootView dynamicRootView, @NonNull com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        if (!TextUtils.isEmpty(this.mvp.rns()) && twVar.ud()) {
            com.bytedance.sdk.component.adexpress.bh.hie hieVar = new com.bytedance.sdk.component.adexpress.bh.hie(context);
            hieVar.setAnimationsLoop(this.mvp.ncz());
            hieVar.setImageLottieTosPath(this.mvp.rns());
            hieVar.setLottieAppNameMaxLength(this.mvp.ig());
            hieVar.setLottieAdTitleMaxLength(this.mvp.bgy());
            hieVar.setLottieAdDescMaxLength(this.mvp.bfa());
            hieVar.setData(twVar.dx());
            this.ckl = hieVar;
        } else if (this.mvp.ckl() > 0.0f) {
            com.bytedance.sdk.component.adexpress.bh.uhw uhwVar = new com.bytedance.sdk.component.adexpress.bh.uhw(context);
            this.ckl = uhwVar;
            uhwVar.setXRound((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, this.mvp.ckl()));
            ((com.bytedance.sdk.component.adexpress.bh.uhw) this.ckl).setYRound((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, this.mvp.ckl()));
        } else if (!tw() && "arrowButton".equals(twVar.hie().kg())) {
            com.bytedance.sdk.component.adexpress.dynamic.animation.view.kg kgVar = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.kg(context);
            kgVar.setBrickNativeValue(this.mvp);
            this.ckl = kgVar;
        } else if (com.bytedance.sdk.component.adexpress.hm.jq.kg(this.mvp.dgx())) {
            this.ckl = new com.bytedance.sdk.component.adexpress.bh.rlu(context);
        } else {
            this.ckl = new ImageView(context);
        }
        this.fxn = getImageKey();
        this.ckl.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(twVar.hie().kg())) {
            if (this.mvp.kg() > 0 || this.mvp.fxn() > 0) {
                int iMin = Math.min(this.f19960sg, this.tw);
                this.f19960sg = iMin;
                this.tw = Math.min(iMin, this.tw);
                this.jq = (int) (this.jq + com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, this.mvp.kg() + (this.mvp.fxn() / 2) + 0.5f));
            } else {
                int iMax = Math.max(this.f19960sg, this.tw);
                this.f19960sg = iMax;
                this.tw = Math.max(iMax, this.tw);
            }
            this.mvp.fxn(this.f19960sg / 2);
        }
        addView(this.ckl, new FrameLayout.LayoutParams(this.f19960sg, this.tw));
    }

    private boolean fxn() {
        String strMvp = this.mvp.mvp();
        if (this.mvp.dx()) {
            return true;
        }
        if (TextUtils.isEmpty(strMvp)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strMvp);
            return Math.abs((((float) this.f19960sg) / (((float) this.tw) * 1.0f)) - (((float) jSONObject.optInt("width")) / (((float) jSONObject.optInt("height")) * 1.0f))) > 0.01f;
        } catch (JSONException unused) {
            return false;
        }
    }

    private String getImageKey() {
        Map<String, String> mapDgx = this.zu.getRenderRequest().dgx();
        if (mapDgx == null || mapDgx.size() <= 0) {
            return null;
        }
        return mapDgx.get(this.mvp.dgx());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        int iXdg;
        super.jq();
        if (!TextUtils.isEmpty(this.mvp.rns())) {
            ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.CENTER_CROP);
            return true;
        }
        int iCkl = 0;
        if ("arrowButton".equals(this.rlu.hie().kg())) {
            ((ImageView) this.ckl).setImageResource(com.bytedance.sdk.component.utils.jz.hm(this.dgx, "tt_white_righterbackicon_titlebar"));
            if (((ImageView) this.ckl).getDrawable() != null) {
                ((ImageView) this.ckl).getDrawable().setAutoMirrored(true);
            }
            this.ckl.setPadding(0, 0, 0, 0);
            ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.ckl.setBackgroundColor(this.mvp.zn());
        String strGff = this.rlu.hie().gff();
        if ("user".equals(strGff)) {
            ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.ckl).setColorFilter(this.mvp.sg());
            ((ImageView) this.ckl).setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(getContext(), "tt_user"));
            ImageView imageView = (ImageView) this.ckl;
            int i = this.f19960sg;
            imageView.setPadding(i / 10, this.tw / 5, i / 10, 0);
        } else if (strGff != null && strGff.startsWith("@")) {
            try {
                ((ImageView) this.ckl).setImageResource(Integer.parseInt(strGff.substring(1)));
            } catch (Exception unused) {
            }
        }
        com.bytedance.sdk.component.rb.ckl cklVarRb = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().rb();
        String strDgx = this.mvp.dgx();
        if (!TextUtils.isEmpty(strDgx) && !strDgx.startsWith("http:") && !strDgx.startsWith("https:")) {
            DynamicRootView dynamicRootView = this.zu;
            strDgx = com.bytedance.sdk.component.adexpress.dynamic.rb.jq.kg(strDgx, (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) ? null : this.zu.getRenderRequest().bx());
        }
        com.bytedance.sdk.component.adexpress.fxn.fxn.gff gffVarGff = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff();
        if (gffVarGff != null) {
            iCkl = gffVarGff.ckl();
            iXdg = gffVarGff.xdg();
        } else {
            iXdg = 0;
        }
        com.bytedance.sdk.component.rb.hie hieVarRb = cklVarRb.fxn(strDgx).fxn(this.fxn).fxn(this.f19960sg).kg(this.tw).hm(iCkl).rb(iXdg);
        String strZu = this.zu.getRenderRequest().zu();
        if (!TextUtils.isEmpty(strZu)) {
            hieVarRb.kg(strZu);
        }
        if (fxn()) {
            ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.FIT_CENTER);
            hieVarRb.fxn(Bitmap.Config.ARGB_4444).gff(2).fxn(new fxn(this.dgx)).fxn(new kg(this.ckl, getResources()));
        } else {
            if (com.bytedance.sdk.component.adexpress.hm.kg()) {
                hieVarRb.gff(1).fxn((ImageView) this.ckl);
            }
            ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((this.ckl instanceof ImageView) && "cover".equals(getImageObjectFit())) {
            ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = ((ImageView) this.ckl).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
            return;
        }
        C1419oOooooOooo.m3993oOooOoOooO(drawable).start();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = ((ImageView) this.ckl).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
            return;
        }
        C1419oOooooOooo.m3993oOooOoOooO(drawable).stop();
    }
}
