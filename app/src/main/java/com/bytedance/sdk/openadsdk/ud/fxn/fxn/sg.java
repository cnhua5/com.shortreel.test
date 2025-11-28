package com.bytedance.sdk.openadsdk.ud.fxn.fxn;

import android.content.Context;
import com.bytedance.sdk.openadsdk.utils.qhf;

/* loaded from: classes4.dex */
public class sg {
    public static bh fxn(Context context, String str) {
        return gff.fxn() ? new rb(context, str) : qhf.hm(context) ? new hm(context, str) : new fxn(context, str);
    }
}
