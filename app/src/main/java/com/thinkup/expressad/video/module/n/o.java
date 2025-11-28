package com.thinkup.expressad.video.module.n;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.on.om.m0.m;
import com.thinkup.expressad.out.nn;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o extends com.thinkup.expressad.foundation.on.om.m0.o {
    public o(Context context) {
        super(context);
    }

    @Override // com.thinkup.expressad.foundation.on.om.m0.o
    public final void o(String str, m mVar) {
        super.o(str, mVar);
        mVar.o("platform", "1");
        mVar.o("os_version", Build.VERSION.RELEASE);
        mVar.o("package_name", nm.mo(this.o));
        mVar.o(com.thinkup.expressad.foundation.on.o.on0m, nm.oo(this.o));
        StringBuilder sb = new StringBuilder();
        sb.append(nm.o0(this.o));
        mVar.o("app_version_code", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(nm.n(this.o));
        mVar.o("orientation", sb2.toString());
        mVar.o("gaid", "");
        mVar.o("sdk_version", nn.o);
        com.thinkup.expressad.om.m.o();
        com.thinkup.expressad.foundation.m.m.n().om();
        if (com.thinkup.expressad.om.m.m() != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (TextUtils.isEmpty(jSONObject.toString())) {
                    return;
                }
                String strO = com.thinkup.core.express.o.o.o(jSONObject.toString());
                if (TextUtils.isEmpty(strO)) {
                    return;
                }
                mVar.o("dvi", strO);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
