package com.thinkup.basead.n0;

import android.text.TextUtils;
import android.util.Log;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.on.oom;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public class n {
    private static final String m = "n";
    public static final int o = 5;
    private int m0;
    private JSONArray mm;
    private boolean mn;
    private List<String> mo;
    private oom n;
    private final o0o n0;
    private final com.thinkup.basead.n0.o o0;
    private com.thinkup.basead.n0.m.m om;
    private com.thinkup.basead.n0.m.m on;
    private final o oo;

    public interface o {
        void o(int i, String str);

        void o(com.thinkup.basead.n0.m.o[] oVarArr, JSONArray jSONArray);
    }

    public n(oom oomVar, o oVar) {
        this(oomVar, false, oVar);
    }

    private void m() {
        com.thinkup.basead.n0.o oVar = this.o0;
        if (oVar != null) {
            oVar.m();
        }
    }

    private void n(String str) {
        this.oo.o(-1, "Invalid ad response: ".concat(String.valueOf(str)));
    }

    public n(oom oomVar, boolean z, o oVar) {
        this.n0 = new o0o() { // from class: com.thinkup.basead.n0.n.1
            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadCanceled(int i) {
                n.m(n.this, "onLoadCanceled");
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadError(int i, String str, AdError adError) {
                n.m(n.this, str + "," + adError.toString());
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadFinish(int i, Object obj) {
                if (obj == null || !(obj instanceof String)) {
                    n.m(n.this, "onLoadFinish but empty result");
                } else {
                    n.this.m(obj.toString());
                }
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadStart(int i) {
            }
        };
        this.n = oomVar;
        this.mn = z;
        this.oo = oVar;
        this.o0 = new com.thinkup.basead.n0.o(oomVar);
        this.mo = new ArrayList();
        this.mm = new JSONArray();
    }

    public final void o(String str) {
        m(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str) {
        if (!oo.o(str)) {
            this.oo.o(-3, "VAST schema validation error.");
            return;
        }
        try {
            this.mm.put(str);
        } catch (Throwable unused) {
        }
        this.m0++;
        try {
            com.thinkup.basead.n0.m.m mVar = new com.thinkup.basead.n0.m.m(str);
            if (this.om == null) {
                this.om = mVar;
            } else {
                this.on.on(mVar);
            }
            this.on = mVar;
            String strO0 = mVar.o0();
            if (!TextUtils.isEmpty(strO0)) {
                if (this.m0 >= 5) {
                    this.oo.o(-2, "Wrapper limit reached, as defined by the video player. Too many Wrapper responses have been received with no InLine response.");
                    this.m0 = 0;
                    return;
                } else {
                    this.mo.add(strO0);
                    if (this.mn) {
                        return;
                    }
                    this.o0.o(strO0, this.n0);
                    return;
                }
            }
            this.oo.o(new com.thinkup.basead.n0.m.o[]{this.om, this.on}, this.mm);
        } catch (m e) {
            Log.getStackTraceString(e);
            this.oo.o(-3, "AdResponseParserVast creation failed: " + e.getMessage());
        }
    }

    public final void o(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            jSONArray.length();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    m(jSONArray.getString(i));
                } catch (Throwable unused) {
                    this.oo.o(-3, "VAST extractByLocalData error with error.");
                    return;
                }
            }
            return;
        }
        this.oo.o(-3, "VAST extractByLocalData error with empty data.");
    }

    public final List<String> o() {
        return this.mo;
    }

    public static /* synthetic */ void m(n nVar, String str) {
        nVar.oo.o(-1, "Invalid ad response: ".concat(String.valueOf(str)));
    }
}
