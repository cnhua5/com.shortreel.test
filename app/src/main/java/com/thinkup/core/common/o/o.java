package com.thinkup.core.common.o;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.o0.o00;
import com.thinkup.core.common.on.nmo;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.on.onm;
import com.thinkup.core.common.ooo.m00;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o {
    private static volatile o m;
    private o00 n;
    ConcurrentHashMap<String, onm> o;

    private o() {
        if (o0n.m().on() != null) {
            this.n = o00.o(com.thinkup.core.common.o0.oo.o(o0n.m().on()));
        }
        this.o = new ConcurrentHashMap<>(3);
    }

    private static void m(on0 on0Var) {
        if (TextUtils.isEmpty(on0Var.mo)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(on0Var.mo);
            com.thinkup.core.common.on.o00 o00VarO = oo.o(on0Var.token, jSONObject, on0Var.o0, true);
            if (o00VarO == null) {
                on0Var.mo = "";
                return;
            }
            on0Var.mo = jSONObject.toString();
            o00VarO.o0(on0Var.om);
            if (on0Var.o0 == 67) {
                com.thinkup.core.common.oo.n.o(o0n.m().on()).o(o00VarO.oom(), o00VarO.o0nm());
                com.thinkup.core.common.oo.m.o(o0n.m().on()).o(o00VarO.oon(), o00VarO.o0nm());
            }
        } catch (Throwable unused) {
        }
    }

    public static void n(Context context, String str) {
        m00.o(context, oo0.m.mo, str + oo0.o.ono, 1);
    }

    private static boolean oo(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(oo0.o.ono);
        return m00.m(context, oo0.m.mo, sb.toString(), 0) == 1;
    }

    public final String o0(Context context, String str) {
        if (this.n == null) {
            this.n = o00.o(com.thinkup.core.common.o0.oo.o(context.getApplicationContext()));
        }
        return this.n.o0(str);
    }

    public static o o() {
        if (m == null) {
            synchronized (o.class) {
                try {
                    if (m == null) {
                        m = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final on0 o(String str, String str2) {
        onm onmVarM = this.o.get(str);
        if (onmVarM == null) {
            onmVarM = this.n.m(str);
            this.o.put(str, onmVarM);
        }
        return onmVarM.o(str2);
    }

    public final void m(final Context context, final String str) {
        com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.common.o.o.2
            @Override // java.lang.Runnable
            public final void run() {
                if (o.this.n == null) {
                    o.this.n = o00.o(com.thinkup.core.common.o0.oo.o(context.getApplicationContext()));
                }
                o.this.n.o(str);
            }
        }, 2);
        m00.o(context, oo0.m.mo, str + oo0.o.ono);
    }

    public final void o(String str, on0 on0Var) {
        if (this.n == null) {
            this.n = o00.o(com.thinkup.core.common.o0.oo.o(o0n.m().on()));
        }
        if (!TextUtils.isEmpty(on0Var.mo)) {
            try {
                JSONObject jSONObject = new JSONObject(on0Var.mo);
                com.thinkup.core.common.on.o00 o00VarO = oo.o(on0Var.token, jSONObject, on0Var.o0, true);
                if (o00VarO == null) {
                    on0Var.mo = "";
                } else {
                    on0Var.mo = jSONObject.toString();
                    o00VarO.o0(on0Var.om);
                    if (on0Var.o0 == 67) {
                        com.thinkup.core.common.oo.n.o(o0n.m().on()).o(o00VarO.oom(), o00VarO.o0nm());
                        com.thinkup.core.common.oo.m.o(o0n.m().on()).o(o00VarO.oon(), o00VarO.o0nm());
                    }
                }
            } catch (Throwable unused) {
            }
        }
        this.n.o(str, on0Var);
    }

    public final void o(final on0 on0Var) {
        com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.common.o.o.1
            @Override // java.lang.Runnable
            public final void run() {
                if (o.this.n == null) {
                    o.this.n = o00.o(com.thinkup.core.common.o0.oo.o(o0n.m().on()));
                }
                o.this.n.o(on0Var);
            }
        }, 2);
    }

    public final void o(Context context, String str, String str2, String str3) {
        if (this.n == null) {
            this.n = o00.o(com.thinkup.core.common.o0.oo.o(context.getApplicationContext()));
        }
        this.n.o(str, str2, str3);
    }

    public final nmo o(Context context, String str) {
        if (this.n == null) {
            this.n = o00.o(com.thinkup.core.common.o0.oo.o(context.getApplicationContext()));
        }
        return this.n.n(str);
    }

    public final void o(Context context, String str, String str2) {
        if (this.n == null) {
            this.n = o00.o(com.thinkup.core.common.o0.oo.o(context.getApplicationContext()));
        }
        this.n.o(str, str2);
    }
}
