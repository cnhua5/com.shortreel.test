package com.thinkup.core.o0;

import android.content.Context;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.on.n00;
import com.thinkup.core.o0.m0;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class mo {
    private static volatile mo m = null;
    public static final String o = "mo";
    private Context n;

    /* renamed from: com.thinkup.core.o0.mo$1 */
    public class AnonymousClass1 implements com.thinkup.core.common.n0.o0o {
        final /* synthetic */ o o;

        public AnonymousClass1(o oVar) {
            oVar = oVar;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadCanceled(int i) {
            o oVar = oVar;
            if (oVar != null) {
                oVar.o("Request cancel");
            }
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadError(int i, String str, AdError adError) {
            String str2 = mo.o;
            o oVar = oVar;
            if (oVar != null) {
                if (str == null) {
                    str = "Request Strategy error.";
                }
                oVar.o(str);
            }
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadFinish(int i, Object obj) {
            Context unused = mo.this.n;
            mo.o(obj, oVar);
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadStart(int i) {
        }
    }

    public interface o {
        void o(String str);

        void o(JSONObject jSONObject);
    }

    private mo(Context context) {
        this.n = context.getApplicationContext();
    }

    private static void m(Object obj, o oVar) {
        if (!(obj instanceof JSONObject)) {
            if (oVar != null) {
                oVar.o("get mediation adapter Strategy error");
            }
        } else {
            JSONObject jSONObject = (JSONObject) obj;
            o(jSONObject);
            if (oVar != null) {
                oVar.o(jSONObject);
            }
        }
    }

    public static mo o(Context context) {
        if (m == null) {
            synchronized (mo.class) {
                try {
                    if (m == null) {
                        m = new mo(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private static m0 o(JSONObject jSONObject) {
        try {
            jSONObject.put(m0.m.m, System.currentTimeMillis());
        } catch (Throwable unused) {
        }
        return m0.o(jSONObject);
    }

    public final synchronized void o(n00 n00Var, o oVar) {
        new com.thinkup.core.common.n0.no(this.n, n00Var).o(0, (com.thinkup.core.common.n0.o0o) new com.thinkup.core.common.n0.o0o() { // from class: com.thinkup.core.o0.mo.1
            final /* synthetic */ o o;

            public AnonymousClass1(o oVar2) {
                oVar = oVar2;
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadCanceled(int i) {
                o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.o("Request cancel");
                }
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadError(int i, String str, AdError adError) {
                String str2 = mo.o;
                o oVar2 = oVar;
                if (oVar2 != null) {
                    if (str == null) {
                        str = "Request Strategy error.";
                    }
                    oVar2.o(str);
                }
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadFinish(int i, Object obj) {
                Context unused = mo.this.n;
                mo.o(obj, oVar);
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadStart(int i) {
            }
        });
    }

    public static /* synthetic */ void o(Object obj, o oVar) {
        if (!(obj instanceof JSONObject)) {
            if (oVar != null) {
                oVar.o("get mediation adapter Strategy error");
            }
        } else {
            JSONObject jSONObject = (JSONObject) obj;
            o(jSONObject);
            if (oVar != null) {
                oVar.o(jSONObject);
            }
        }
    }
}
