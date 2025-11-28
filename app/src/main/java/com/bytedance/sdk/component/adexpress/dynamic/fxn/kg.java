package com.bytedance.sdk.component.adexpress.dynamic.fxn;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ax;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bx;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ci;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ckl;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.dgx;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.dx;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.gff;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ggo;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.hie;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.iwp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.je;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jq;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jz;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ke;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mve;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mvp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rmu;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rz;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.sg;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uhw;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ums;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.xdg;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zn;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zu;
import com.bytedance.sdk.component.adexpress.dynamic.hm.tw;
import com.bytedance.sdk.component.adexpress.hm;
import com.bytedance.sdk.component.adexpress.kg.rlu;

/* loaded from: classes3.dex */
public class kg {
    public static rb fxn(Context context, DynamicRootView dynamicRootView, tw twVar) {
        rlu renderRequest;
        if (context == null || dynamicRootView == null || twVar == null || twVar.hie() == null) {
            return null;
        }
        switch (twVar.hie().fxn()) {
            case -1:
                return new ax(context, dynamicRootView, twVar);
            case 0:
                return new uhw(context, dynamicRootView, twVar);
            case 1:
                return new dgx(context, dynamicRootView, twVar);
            case 2:
                return new sg(context, dynamicRootView, twVar);
            case 3:
                return new jq(context, dynamicRootView, twVar);
            case 4:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rlu(context, dynamicRootView, twVar);
            case 5:
                return new zu(context, dynamicRootView, twVar);
            case 6:
            case 9:
            case 17:
                return new bh(context, dynamicRootView, twVar);
            case 7:
                return new rz(context, dynamicRootView, twVar);
            case 8:
                return new je(context, dynamicRootView, twVar);
            case 10:
                return new xdg(context, dynamicRootView, twVar);
            case 11:
                return new bx(context, dynamicRootView, twVar);
            case 12:
                return new hie(context, dynamicRootView, twVar);
            case 13:
                return new ke(context, dynamicRootView, twVar);
            case 14:
                return new mve(context, dynamicRootView, twVar);
            case 15:
                return hm.kg() ? new zn(context, dynamicRootView, twVar) : new ggo(context, dynamicRootView, twVar);
            case 16:
                return new dgx(context, dynamicRootView, twVar);
            case 18:
                return new jz(context, dynamicRootView, twVar);
            case 19:
                return new iwp(context, dynamicRootView, twVar);
            case 20:
                return new dx(context, dynamicRootView, twVar);
            case 21:
                return new ums(context, dynamicRootView, twVar);
            case 22:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.tw(context, dynamicRootView, twVar);
            case 23:
                return new rmu(context, dynamicRootView, twVar);
            case 24:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.hm(context, dynamicRootView, twVar);
            case 25:
                return new mvp(context, dynamicRootView, twVar);
            case 26:
                return "vertical".equals(twVar.hie().rb().rrd()) ? new ci(context, dynamicRootView, twVar) : new gff(context, dynamicRootView, twVar);
            case 27:
                return new ggo(context, dynamicRootView, twVar);
            case 28:
                if (!hm.kg() || (renderRequest = dynamicRootView.getRenderRequest()) == null) {
                    return null;
                }
                return new ckl(context, dynamicRootView, twVar, renderRequest.bx());
            default:
                return null;
        }
    }
}
