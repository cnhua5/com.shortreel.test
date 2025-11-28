package com.bytedance.sdk.component.adexpress.dynamic.kg;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.hm.sg;
import com.thinkup.expressad.foundation.o0.oo0;

/* loaded from: classes3.dex */
public class fxn {
    public static int fxn(sg sgVar) {
        if (sgVar == null) {
            return 0;
        }
        String strSwx = sgVar.swx();
        String strBx = sgVar.bx();
        if (TextUtils.isEmpty(strBx) || TextUtils.isEmpty(strSwx) || !strBx.equals(oo0.oo0m)) {
            return 0;
        }
        if (strSwx.equals("shake")) {
            return 2;
        }
        if (strSwx.equals("twist")) {
            return 3;
        }
        return strSwx.equals("slide") ? 1 : 0;
    }
}
