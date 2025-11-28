package com.bytedance.sdk.openadsdk.component.fxn;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.jq.jq;
import com.bytedance.sdk.openadsdk.core.jq.tw;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg;
import com.thinkup.basead.ui.improveclick.om;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class kg {
    public static fxn fxn(jz jzVar, Activity activity, com.bytedance.sdk.openadsdk.component.tw.fxn fxnVar) {
        fxn fxnVar2 = new fxn(activity.getApplicationContext(), jzVar, "open_ad", 4, fxnVar);
        fxnVar2.fxn(activity.findViewById(R.id.content));
        fxn(activity.getApplicationContext(), jzVar, fxnVar2);
        fxn(fxnVar2, jzVar);
        return fxnVar2;
    }

    public static tw kg(jz jzVar, Activity activity, final com.bytedance.sdk.openadsdk.component.tw.fxn fxnVar, com.bytedance.sdk.openadsdk.component.jq.kg kgVar) {
        tw twVar = new tw(activity.getApplicationContext(), jzVar, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.fxn.kg.2
            @Override // com.bytedance.sdk.openadsdk.core.gff.fxn, com.bytedance.sdk.openadsdk.core.gff.kg, com.bytedance.sdk.openadsdk.core.gff.gff
            public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(fxnVar.gff()));
                fxn(map);
                super.fxn(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        twVar.fxn((View) kgVar);
        fxn(activity.getApplicationContext(), jzVar, twVar);
        fxn(twVar, jzVar);
        return twVar;
    }

    public static jq fxn(jz jzVar, Activity activity, final com.bytedance.sdk.openadsdk.component.tw.fxn fxnVar, com.bytedance.sdk.openadsdk.component.jq.kg kgVar) {
        jq jqVar = new jq(activity, jzVar, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.fxn.kg.1
            @Override // com.bytedance.sdk.openadsdk.core.gff.kg, com.bytedance.sdk.openadsdk.core.gff.gff
            public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(fxnVar.gff()));
                fxn(map);
                super.fxn(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        jqVar.fxn(kgVar);
        fxn(activity.getApplicationContext(), jzVar, jqVar);
        fxn(jqVar, jzVar);
        return jqVar;
    }

    public static void fxn(com.bytedance.sdk.openadsdk.core.gff.kg kgVar, jz jzVar) {
        HashMap map = new HashMap();
        map.put(om.o.on, Integer.valueOf(jzVar.xtn()));
        map.put("openad_creative_type", jz.rb(jzVar) ? "video_normal_ad" : "image_normal_ad");
        map.put("click_scence", Integer.valueOf(ggo.gff(jzVar) ? 3 : 1));
        kgVar.fxn(map);
    }

    private static void fxn(Context context, jz jzVar, com.bytedance.sdk.openadsdk.core.gff.kg kgVar) {
        if (jzVar == null || jzVar.lu() != 4) {
            return;
        }
        kgVar.fxn(sg.fxn(context, "open_ad"));
    }
}
