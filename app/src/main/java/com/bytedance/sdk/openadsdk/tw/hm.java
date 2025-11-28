package com.bytedance.sdk.openadsdk.tw;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.ij;
import com.thinkup.expressad.foundation.o0.on;
import java.util.Map;

/* loaded from: classes4.dex */
public final class hm extends fxn {
    public static gff fxn;

    public static String fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, String str) {
        gff gffVarFxn;
        Map map;
        if (!ij.gff() || (gffVarFxn = kg.fxn("net")) == null || (map = (Map) gffVarFxn.fxn(1, str)) == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get(on.mm);
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                gffVar.kg(str3, (String) map2.get(str3));
            }
        }
        return str;
    }
}
