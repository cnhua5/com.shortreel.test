package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.kuaishou.security.kste.logic.util.RomUtils;
import com.thinkup.expressad.foundation.o0.oo0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes3.dex */
public class bh extends rb {
    private static String dx = "";
    private Runnable fxn;
    private Runnable kg;
    protected com.bytedance.sdk.component.adexpress.dynamic.gff.jq ud;
    private volatile boolean ums;

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ View fxn;

        public AnonymousClass1(View view) {
            view = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (bh.this.mvp.ij() > 0) {
                    bh bhVar = bh.this;
                    Drawable drawableGff = bhVar.gff(bhVar.zu.getBgMaterialCenterCalcColor().get(Integer.valueOf(bh.this.mvp.ij())));
                    if (drawableGff == null) {
                        bh bhVar2 = bh.this;
                        drawableGff = bhVar2.fxn(true, bhVar2.zu.getBgMaterialCenterCalcColor().get(Integer.valueOf(bh.this.mvp.ij())));
                    }
                    if (drawableGff != null) {
                        view.setBackground(drawableGff);
                        return;
                    }
                    View view = view;
                    bh bhVar3 = bh.this;
                    view.setBackground(bhVar3.fxn(true, bhVar3.zu.getBgColor()));
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bh.this.setVisibility(8);
        }
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ View fxn;

        public AnonymousClass3(View view) {
            view = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (bh.this.rlu.hie().rb().jt() != null) {
                return;
            }
            view.setVisibility(0);
            bh.this.setVisibility(0);
        }
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DynamicRootView dynamicRootView = bh.this.zu;
            if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                bh bhVar = bh.this;
                bh bhVar2 = bh.this;
                bhVar.ud = new com.bytedance.sdk.component.adexpress.dynamic.gff.jq(bhVar2.dgx, bhVar2, bhVar2.mvp);
            } else {
                com.bytedance.sdk.component.adexpress.kg.rlu renderRequest = bh.this.zu.getRenderRequest();
                com.bytedance.sdk.component.adexpress.dynamic.hm.hie hieVar = new com.bytedance.sdk.component.adexpress.dynamic.hm.hie();
                hieVar.fxn(renderRequest.ckl());
                hieVar.kg(renderRequest.xdg());
                hieVar.gff(renderRequest.rmu());
                hieVar.fxn(renderRequest.je());
                hieVar.kg(renderRequest.ud());
                hieVar.gff(renderRequest.dx());
                hieVar.hm(renderRequest.ums());
                hieVar.rb(renderRequest.iwp());
                bh bhVar3 = bh.this;
                bh bhVar4 = bh.this;
                bhVar3.ud = new com.bytedance.sdk.component.adexpress.dynamic.gff.jq(bhVar4.dgx, bhVar4, bhVar4.mvp, hieVar, renderRequest);
            }
            bh bhVar5 = bh.this;
            bhVar5.kg(bhVar5.ud);
            if (bh.this.getParent() instanceof ViewGroup) {
                ((ViewGroup) bh.this.getParent()).setClipChildren(false);
            }
            bh.this.setClipChildren(false);
            bh.this.ud.setTag(2);
            bh bhVar6 = bh.this;
            bhVar6.fxn((ViewGroup) bhVar6);
            bh bhVar7 = bh.this;
            bhVar7.addView(bhVar7.ud, new FrameLayout.LayoutParams(-1, -1));
            bh.this.ud.gff();
        }
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh$5 */
    public class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bh bhVar = bh.this;
            if (bhVar.ud != null) {
                bhVar.ums = false;
                bh.this.ud.hm();
                bh.this.ud.setVisibility(4);
                bh bhVar2 = bh.this;
                bhVar2.removeView(bhVar2.ud);
            }
        }
    }

    public static class fxn implements com.bytedance.sdk.component.rb.xdg {
        private final WeakReference<View> fxn;
        private final com.bytedance.sdk.component.adexpress.dynamic.hm.tw gff;
        private final WeakReference<DynamicRootView> kg;

        public fxn(View view, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
            this.fxn = new WeakReference<>(view);
            this.kg = new WeakReference<>(dynamicRootView);
            this.gff = twVar;
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
            Drawable bitmapDrawable;
            View view = this.fxn.get();
            Object objKg = dgxVar.kg();
            if (objKg instanceof Bitmap) {
                bitmapDrawable = new BitmapDrawable((Bitmap) objKg);
            } else if (objKg instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(objKg)) {
                    C1419oOooooOooo.m3993oOooOoOooO(objKg).start();
                }
                bitmapDrawable = (Drawable) objKg;
            } else {
                bitmapDrawable = null;
            }
            if (!com.bytedance.sdk.component.adexpress.hm.kg()) {
                DynamicRootView dynamicRootView = this.kg.get();
                if (dynamicRootView == null) {
                    return;
                }
                if ("open_ad".equals(dynamicRootView.getRenderRequest().hm()) || "splash_ad".equals(dynamicRootView.getRenderRequest().hm())) {
                    view.setBackground(bitmapDrawable);
                    return;
                } else {
                    view.setBackground(bitmapDrawable);
                    return;
                }
            }
            if (view == null) {
                return;
            }
            view.setBackground(bitmapDrawable);
            com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar = this.gff;
            if (twVar == null || twVar.hie() == null || 6 != this.gff.hie().fxn() || view.getBackground() == null) {
                return;
            }
            view.getBackground().setAutoMirrored(true);
        }
    }

    public static class gff implements com.bytedance.sdk.component.rb.tw {
        private final WeakReference<Context> fxn;
        private final int kg;

        public gff(Context context, int i) {
            this.fxn = new WeakReference<>(context);
            this.kg = i;
        }

        @Override // com.bytedance.sdk.component.rb.tw
        public Bitmap fxn(Bitmap bitmap) {
            Context context = this.fxn.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.hm.fxn.fxn(context, bitmap, this.kg);
            }
            return null;
        }
    }

    public static class kg implements com.bytedance.sdk.component.rb.xdg {
        private final WeakReference<View> fxn;
        private final WeakReference<rb> kg;

        public kg(View view, rb rbVar) {
            this.fxn = new WeakReference<>(view);
            this.kg = new WeakReference<>(rbVar);
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
            Object objKg;
            rb rbVar;
            View view = this.fxn.get();
            if (view == null || (objKg = dgxVar.kg()) == null || dgxVar.gff() == null || (rbVar = this.kg.get()) == null || !(objKg instanceof Bitmap)) {
                return;
            }
            view.setBackground(rbVar.fxn((Bitmap) objKg));
        }
    }

    public bh(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        this.ums = true;
        setTag(Integer.valueOf(getClickArea()));
        String strKg = twVar.hie().kg();
        if ("logo-union".equals(strKg)) {
            dynamicRootView.setLogoUnionHeight(this.tw - ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, this.mvp.kg() + this.mvp.fxn())));
        } else if ("scoreCountWithIcon".equals(strKg)) {
            dynamicRootView.setScoreCountWithIcon(this.tw - ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, this.mvp.kg() + this.mvp.fxn())));
        }
    }

    private static String getBuildModel() {
        try {
            dx = com.bytedance.sdk.component.utils.uhw.fxn();
        } catch (Throwable unused) {
            dx = Build.MODEL;
        }
        if (TextUtils.isEmpty(dx)) {
            dx = Build.MODEL;
        }
        return dx;
    }

    public Drawable gff(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            String string = "";
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getString(i).startsWith("#")) {
                    arrayList.add(jSONArray.getString(i));
                } else if (jSONArray.getString(i).endsWith("deg")) {
                    string = jSONArray.getString(i);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = com.bytedance.sdk.component.adexpress.dynamic.hm.sg.fxn(((String) arrayList.get(i2)).substring(0, 7));
            }
            GradientDrawable gradientDrawableFxn = fxn(fxn(string), iArr);
            gradientDrawableFxn.setShape(0);
            gradientDrawableFxn.setCornerRadius(com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.ckl()));
            return gradientDrawableFxn;
        } catch (Throwable unused) {
            return null;
        }
    }

    private String kg(String str) {
        try {
            Map<String, String> mapDgx = this.zu.getRenderRequest().dgx();
            if (mapDgx != null && mapDgx.size() > 0) {
                return mapDgx.get(str);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.f19960sg, this.tw);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        int iCkl;
        int iXdg;
        Drawable backgroundDrawable;
        DynamicRootView dynamicRootView;
        JSONObject jSONObjectOptJSONObject;
        View view = this.ckl;
        if (view == null) {
            view = this;
        }
        setContentDescription(this.rlu.fxn(this.mvp.mve()));
        String strGs = this.mvp.gs();
        String strBx = null;
        String strFxn = (TextUtils.isEmpty(strGs) || (dynamicRootView = this.zu) == null || dynamicRootView.getRenderRequest() == null || this.zu.getRenderRequest().gff() == null || (jSONObjectOptJSONObject = this.zu.getRenderRequest().gff().optJSONObject(oo0.oo0m)) == null) ? null : fxn(jSONObjectOptJSONObject.opt(strGs));
        if (TextUtils.isEmpty(strFxn)) {
            strFxn = this.mvp.ums();
        }
        com.bytedance.sdk.component.adexpress.fxn.fxn.gff gffVarGff = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff();
        if (gffVarGff != null) {
            iCkl = gffVarGff.ckl();
            iXdg = gffVarGff.xdg();
        } else {
            iCkl = 0;
            iXdg = 0;
        }
        if (this.mvp.dx()) {
            int iUd = this.mvp.ud();
            String str = this.mvp.kg;
            com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().rb().fxn(str).fxn(this.f19960sg).kg(this.tw).hm(iCkl).rb(iXdg).fxn(kg(str)).gff(2).fxn(new gff(this.dgx, iUd)).fxn(new kg(view, this));
        } else if (!TextUtils.isEmpty(strFxn)) {
            if (!strFxn.startsWith("http:") && !strFxn.startsWith("https:")) {
                DynamicRootView dynamicRootView2 = this.zu;
                if (dynamicRootView2 != null && dynamicRootView2.getRenderRequest() != null) {
                    strBx = this.zu.getRenderRequest().bx();
                }
                strFxn = com.bytedance.sdk.component.adexpress.dynamic.rb.jq.kg(strFxn, strBx);
            }
            com.bytedance.sdk.component.rb.hie hieVarGff = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().rb().fxn(strFxn).fxn(this.f19960sg).kg(this.tw).hm(iCkl).rb(iXdg).fxn(kg(strFxn)).gff(1);
            fxn(hieVarGff);
            hieVarGff.fxn(new fxn(view, this.zu, this.rlu));
        }
        if (getBackground() == null && (backgroundDrawable = getBackgroundDrawable()) != null) {
            view.setBackground(backgroundDrawable);
        }
        if (this.mvp.ggo() > AudioStats.AUDIO_AMPLITUDE_NONE) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh.1
                final /* synthetic */ View fxn;

                public AnonymousClass1(View view2) {
                    view = view2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (bh.this.mvp.ij() > 0) {
                            bh bhVar = bh.this;
                            Drawable drawableGff = bhVar.gff(bhVar.zu.getBgMaterialCenterCalcColor().get(Integer.valueOf(bh.this.mvp.ij())));
                            if (drawableGff == null) {
                                bh bhVar2 = bh.this;
                                drawableGff = bhVar2.fxn(true, bhVar2.zu.getBgMaterialCenterCalcColor().get(Integer.valueOf(bh.this.mvp.ij())));
                            }
                            if (drawableGff != null) {
                                view.setBackground(drawableGff);
                                return;
                            }
                            View view2 = view;
                            bh bhVar3 = bh.this;
                            view2.setBackground(bhVar3.fxn(true, bhVar3.zu.getBgColor()));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, (long) (this.mvp.ggo() * 1000.0d));
        }
        View view2 = this.ckl;
        if (view2 != null) {
            view2.setPadding((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.gff()), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.kg()), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.hm()), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.fxn()));
        }
        if (this.xdg || this.mvp.zu() > AudioStats.AUDIO_AMPLITUDE_NONE) {
            setShouldInvisible(true);
            view2.setVisibility(4);
            setVisibility(4);
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View view = this.ckl;
        if (view == null) {
            view = this;
        }
        double dDx = this.rlu.hie().rb().dx();
        if (dDx < 90.0d && dDx > AudioStats.AUDIO_AMPLITUDE_NONE) {
            com.bytedance.sdk.component.utils.jq.kg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh.this.setVisibility(8);
                }
            }, (long) (dDx * 1000.0d));
        }
        fxn(this.rlu.hie().rb().ud(), view);
        if (!TextUtils.isEmpty(this.mvp.ei())) {
            fxn();
        }
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            removeCallbacks(this.fxn);
            removeCallbacks(this.kg);
        } catch (Exception unused) {
        }
    }

    private String fxn(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof JSONArray) {
            return fxn(((JSONArray) obj).opt(0));
        }
        if (obj instanceof JSONObject) {
            return fxn((Object) ((JSONObject) obj).optString("url"));
        }
        return null;
    }

    private static void fxn(com.bytedance.sdk.component.rb.hie hieVar) {
        if (RomUtils.ROM_SMARTISAN.equals(Build.BRAND) && "SM901".equals(getBuildModel())) {
            hieVar.fxn(Bitmap.Config.ARGB_8888);
        }
    }

    private void fxn(double d, View view) {
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            com.bytedance.sdk.component.utils.jq.kg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh.3
                final /* synthetic */ View fxn;

                public AnonymousClass3(View view2) {
                    view = view2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (bh.this.rlu.hie().rb().jt() != null) {
                        return;
                    }
                    view.setVisibility(0);
                    bh.this.setVisibility(0);
                }
            }, (long) (d * 1000.0d));
        }
    }

    public void fxn(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) instanceof com.bytedance.sdk.component.adexpress.dynamic.gff.jq) {
                viewGroup.removeViewAt(i);
            }
        }
    }

    private void fxn() {
        if (this.ums) {
            int iPjf = this.mvp.pjf();
            int iXtn = this.mvp.xtn();
            AnonymousClass4 anonymousClass4 = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh.4
                public AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    DynamicRootView dynamicRootView = bh.this.zu;
                    if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                        bh bhVar = bh.this;
                        bh bhVar2 = bh.this;
                        bhVar.ud = new com.bytedance.sdk.component.adexpress.dynamic.gff.jq(bhVar2.dgx, bhVar2, bhVar2.mvp);
                    } else {
                        com.bytedance.sdk.component.adexpress.kg.rlu renderRequest = bh.this.zu.getRenderRequest();
                        com.bytedance.sdk.component.adexpress.dynamic.hm.hie hieVar = new com.bytedance.sdk.component.adexpress.dynamic.hm.hie();
                        hieVar.fxn(renderRequest.ckl());
                        hieVar.kg(renderRequest.xdg());
                        hieVar.gff(renderRequest.rmu());
                        hieVar.fxn(renderRequest.je());
                        hieVar.kg(renderRequest.ud());
                        hieVar.gff(renderRequest.dx());
                        hieVar.hm(renderRequest.ums());
                        hieVar.rb(renderRequest.iwp());
                        bh bhVar3 = bh.this;
                        bh bhVar4 = bh.this;
                        bhVar3.ud = new com.bytedance.sdk.component.adexpress.dynamic.gff.jq(bhVar4.dgx, bhVar4, bhVar4.mvp, hieVar, renderRequest);
                    }
                    bh bhVar5 = bh.this;
                    bhVar5.kg(bhVar5.ud);
                    if (bh.this.getParent() instanceof ViewGroup) {
                        ((ViewGroup) bh.this.getParent()).setClipChildren(false);
                    }
                    bh.this.setClipChildren(false);
                    bh.this.ud.setTag(2);
                    bh bhVar6 = bh.this;
                    bhVar6.fxn((ViewGroup) bhVar6);
                    bh bhVar7 = bh.this;
                    bhVar7.addView(bhVar7.ud, new FrameLayout.LayoutParams(-1, -1));
                    bh.this.ud.gff();
                }
            };
            this.fxn = anonymousClass4;
            postDelayed(anonymousClass4, iPjf * 1000);
            if (this.mvp.fsb() || iXtn >= Integer.MAX_VALUE || iPjf >= iXtn) {
                return;
            }
            AnonymousClass5 anonymousClass5 = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh.5
                public AnonymousClass5() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh bhVar = bh.this;
                    if (bhVar.ud != null) {
                        bhVar.ums = false;
                        bh.this.ud.hm();
                        bh.this.ud.setVisibility(4);
                        bh bhVar2 = bh.this;
                        bhVar2.removeView(bhVar2.ud);
                    }
                }
            };
            this.kg = anonymousClass5;
            postDelayed(anonymousClass5, iXtn * 1000);
        }
    }
}
