package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public class hie {
    public static sg fxn(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar, com.bytedance.sdk.component.adexpress.dynamic.hm.hie hieVar, com.bytedance.sdk.component.adexpress.kg.rlu rluVar) {
        String strEi;
        String strBx;
        String str = null;
        if (context == null || rbVar == null || sgVar == null) {
            return null;
        }
        strEi = sgVar.ei();
        strBx = rluVar.bx();
        strEi.getClass();
        switch (strEi) {
            case "0":
                return new rb(context, rbVar, sgVar);
            case "1":
                return new gff(context, rbVar, sgVar);
            case "2":
                return new kg(context, rbVar, sgVar);
            case "5":
                return sgVar.ps() == 1 ? new rmu(context, rbVar, sgVar, sgVar.zz()) : new xdg(context, rbVar, sgVar);
            case "6":
            case "11":
                return new zu(context, rbVar, sgVar);
            case "7":
            case "14":
                return new mvp(context, rbVar, sgVar);
            case "8":
                return new rlu(context, rbVar, sgVar);
            case "9":
            case "16":
                return new ckl(context, rbVar, sgVar, strEi, hieVar.fxn(), hieVar.kg(), hieVar.hm(), hieVar.sg());
            case "10":
                return new hm(context, rbVar, sgVar);
            case "12":
                return new xdg(context, rbVar, sgVar);
            case "13":
                return new rmu(context, rbVar, sgVar);
            case "17":
            case "18":
                return new ud(context, rbVar, sgVar, strEi, hieVar);
            case "20":
                if (com.bytedance.sdk.component.adexpress.hm.kg()) {
                    return new dgx(context, rbVar, sgVar, strBx + "static/lotties/glass-swipe/glass-swipe.json", "20");
                }
                if (!TextUtils.isEmpty(strBx)) {
                    str = strBx + "brush_mask.json";
                }
                return new dgx(context, rbVar, sgVar, str, "20");
            case "22":
                if (!com.bytedance.sdk.component.adexpress.hm.kg()) {
                    return new je(context, rbVar, sgVar);
                }
                return new dgx(context, rbVar, sgVar, strBx + "static/lotties/202327swiper-up-star/index.json", "22");
            case "23":
                if (!com.bytedance.sdk.component.adexpress.hm.kg()) {
                    return null;
                }
                return new dgx(context, rbVar, sgVar, strBx + "static/lotties/202327swiper-up-star/click.json", "23");
            case "24":
                if (com.bytedance.sdk.component.adexpress.hm.kg()) {
                    return new fxn(context, rbVar, sgVar);
                }
                if (!TextUtils.isEmpty(strBx)) {
                    str = strBx + "swiper_up_star.json";
                }
                return new dgx(context, rbVar, sgVar, str, "24");
            case "25":
                if (!com.bytedance.sdk.component.adexpress.hm.kg()) {
                    return null;
                }
                return new dgx(context, rbVar, sgVar, strBx + "static/lotties/gesture-slide.json", "25");
            case "29":
                return new bh(context, rbVar, sgVar, hieVar.fxn(), hieVar.kg(), hieVar.hm(), hieVar.sg());
            default:
                return null;
        }
    }
}
