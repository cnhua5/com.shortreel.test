package com.tramini.plugin.m;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tramini.plugin.o.m.o;
import com.tramini.plugin.o.m0.mo;
import com.tramini.plugin.o.m0.on;
import com.tramini.plugin.o.oo.o0;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n {
    private static volatile n m = null;
    private static m n = null;
    public static final String o = "n";
    private Context o0;
    private long om = -1;
    private boolean oo = false;

    private n(Context context) {
        this.o0 = context;
    }

    public final synchronized m m() {
        try {
            if (n == null) {
                try {
                    if (this.o0 == null) {
                        this.o0 = com.tramini.plugin.o.m.n.o().m();
                    }
                    n = m(this.o0);
                } catch (Exception unused) {
                }
                com.tramini.plugin.o.m.n.o().o(n);
            }
        } catch (Throwable th) {
            throw th;
        }
        return n;
    }

    public static n o(Context context) {
        if (m == null) {
            synchronized (n.class) {
                try {
                    if (m == null) {
                        m = new n(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public static m m(Context context) {
        String strM = mo.m(context, "tramini", o.o0.o, "");
        if (TextUtils.isEmpty(strM)) {
            return null;
        }
        return m.o(com.tramini.plugin.o.m0.n.o(strM));
    }

    public final boolean o() {
        if (this.om <= 0) {
            this.om = mo.o(this.o0, "tramini", o.o0.m, (Long) 0L).longValue();
        }
        m mVarM = m();
        if (mVarM != null) {
            return this.om + mVarM.o0() <= System.currentTimeMillis();
        }
        return true;
    }

    private void o(com.tramini.plugin.o.oo.m mVar) {
        if (this.oo || TextUtils.isEmpty(com.tramini.plugin.o.m0.n.o)) {
            return;
        }
        new o0().o(0, mVar);
    }

    public final void o(final com.tramini.plugin.o.oo.n nVar) {
        com.tramini.plugin.o.oo.m mVar = new com.tramini.plugin.o.oo.m() { // from class: com.tramini.plugin.m.n.1
            @Override // com.tramini.plugin.o.oo.m
            public final void m() {
                n.this.oo = false;
            }

            @Override // com.tramini.plugin.o.oo.m
            public final void o() {
                n.this.oo = true;
            }

            @Override // com.tramini.plugin.o.oo.m
            public final void o(Object obj) throws Throwable {
                n.this.oo = false;
                if (obj != null) {
                    String string = obj.toString();
                    m mVarM = n.this.m();
                    if (mVarM != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(com.tramini.plugin.o.m0.n.o(string));
                            mVarM.o(jSONObject);
                            string = com.tramini.plugin.o.m0.n.m(jSONObject.toString());
                        } catch (Throwable unused) {
                        }
                    }
                    mo.o(n.this.o0, "tramini", o.o0.o, string);
                    n.this.om = System.currentTimeMillis();
                    Context context = n.this.o0;
                    long j = n.this.om;
                    if (context != null) {
                        try {
                            SharedPreferences.Editor editorEdit = context.getSharedPreferences("tramini", 0).edit();
                            editorEdit.putLong(o.o0.m, j);
                            editorEdit.apply();
                        } catch (Error | Exception unused2) {
                        }
                    }
                    m mVarO = m.o(com.tramini.plugin.o.m0.n.o(string));
                    if (mVarO != null) {
                        m unused3 = n.n = mVarO;
                        com.tramini.plugin.o.on.o.o().o(on.o(mVarO), mVarO.n());
                        com.tramini.plugin.o.m.n.o().o(mVarO);
                        com.tramini.plugin.o.oo.n nVar2 = nVar;
                        if (nVar2 != null) {
                            nVar2.o(mVarO);
                        }
                    }
                }
            }
        };
        if (this.oo || TextUtils.isEmpty(com.tramini.plugin.o.m0.n.o)) {
            return;
        }
        new o0().o(0, mVar);
    }
}
