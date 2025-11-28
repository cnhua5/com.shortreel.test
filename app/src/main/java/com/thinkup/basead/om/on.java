package com.thinkup.basead.om;

import android.app.Activity;
import android.content.Context;
import com.thinkup.basead.om.n;
import com.thinkup.core.common.on.oom;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class on extends n {
    public static final String mo = "on";

    public on(Context context, n.m mVar, oom oomVar) {
        super(context, mVar, oomVar);
    }

    @Override // com.thinkup.basead.om.n
    public final void m() {
        super.m();
        this.oo = null;
    }

    public final void o(Activity activity, Map<String, Object> map) {
        String string;
        String str = "";
        try {
            if (!n()) {
                com.thinkup.basead.on.o oVar = this.oo;
                if (oVar != null) {
                    oVar.onShowFailed(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mo, com.thinkup.basead.o0.on.onm));
                }
                this.o0 = null;
                return;
            }
            try {
                Object obj = map.get("extra_scenario");
                string = obj != null ? obj.toString() : "";
            } catch (Throwable unused) {
                string = "";
            }
            int iIntValue = ((Integer) map.get(com.thinkup.basead.m0.n.mm)).intValue();
            String strO = o(this.o0);
            HashMap map2 = new HashMap(2);
            o(map2);
            if (this.m != null) {
                str = this.m.o0 + this.m.n;
            }
            this.m0.o(activity, map2, iIntValue, strO, string, str);
        } catch (Exception e) {
            e.printStackTrace();
            com.thinkup.basead.on.o oVar2 = this.oo;
            if (oVar2 != null) {
                oVar2.onShowFailed(com.thinkup.basead.o0.on.o("-9999", e.getMessage()));
            }
            this.o0 = null;
        }
    }
}
