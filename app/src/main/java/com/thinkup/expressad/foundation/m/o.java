package com.thinkup.expressad.foundation.m;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n.oo0;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.oo0;
import com.thinkup.expressad.out.nn;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class o {
    private static volatile o m0 = null;
    private static final String on = "SDKController";
    private Context mo;
    private int nm;
    private String no;
    private String mm = "";
    private String mn = "";
    private boolean n0 = false;
    public final int o = 1;
    public final int m = 2;
    public final int n = 3;
    public final int o0 = 4;
    public final int oo = 5;
    public final int om = 6;

    /* renamed from: com.thinkup.expressad.foundation.m.o$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context o;

        public AnonymousClass1(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            nm.mm(context);
        }
    }

    private o() {
    }

    private static String m() {
        return nn.o;
    }

    private void n() throws JSONException {
        m.n().m(this.mm);
        m.n().n(this.mn);
        m.n().o0();
        o(this.mo.getApplicationContext());
        oo0.o(this.mo);
        this.n0 = true;
    }

    public static o o() {
        if (m0 == null) {
            synchronized (o.class) {
                try {
                    if (m0 == null) {
                        m0 = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m0;
    }

    private static void o0() {
    }

    private void oo() throws JSONException {
        m.n().m(this.mm);
        m.n().n(this.mn);
        m.n().o0();
    }

    public final void o(Map map, Context context) throws JSONException {
        if (context != null) {
            this.mo = context.getApplicationContext();
            m.n().o(this.mo);
            try {
                com.thinkup.expressad.foundation.on.om.nm.o(this.mo);
            } catch (Exception unused) {
            }
            o0n.m().o(new Runnable() { // from class: com.thinkup.expressad.foundation.m.o.1
                final /* synthetic */ Context o;

                public AnonymousClass1(Context context2) {
                    context = context2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    nm.mm(context);
                }
            }, 300L);
            if (map != null) {
                if (map.containsKey(com.thinkup.expressad.m.o0)) {
                    this.mm = (String) map.get(com.thinkup.expressad.m.o0);
                }
                if (map.containsKey(com.thinkup.expressad.m.oo)) {
                    this.mn = (String) map.get(com.thinkup.expressad.m.oo);
                }
                m.n().m(this.mm);
                m.n().n(this.mn);
                m.n().o0();
                o(this.mo.getApplicationContext());
                oo0.o(this.mo);
                this.n0 = true;
            }
        }
    }

    private static void o(Context context) {
        String string;
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(oo0.m.on, 0);
            String str = "";
            if (sharedPreferences != null) {
                String string2 = sharedPreferences.getString(oo0.o.omn, "");
                string = sharedPreferences.getString(oo0.o.on0, "");
                str = string2;
            } else {
                string = "";
            }
            if (TextUtils.isEmpty(com.thinkup.expressad.foundation.on.o.mmnn) && TextUtils.isEmpty(com.thinkup.expressad.foundation.on.o.mn00)) {
                com.thinkup.expressad.foundation.on.o.mmnn = str;
                com.thinkup.expressad.foundation.on.o.mn00 = string;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
