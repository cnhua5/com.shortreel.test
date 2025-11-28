package com.tramini.plugin.o.on;

import com.tramini.plugin.o.m.n;
import com.tramini.plugin.o.oo.m;
import com.tramini.plugin.o.oo.oo;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o {
    public static final int m = 0;
    public static final int n = 1;
    public static final String o = "o";
    public static final int o0 = 3;
    private static o oo;

    /* renamed from: com.tramini.plugin.o.on.o$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ JSONObject m;
        final /* synthetic */ JSONObject n;
        final /* synthetic */ String o;
        final /* synthetic */ int o0;

        /* renamed from: com.tramini.plugin.o.on.o$1$1 */
        public class C06451 implements m {
            public C06451() {
            }

            @Override // com.tramini.plugin.o.oo.m
            public final void m() {
                n.o().m(n.o().m());
            }

            @Override // com.tramini.plugin.o.oo.m
            public final void o() {
            }

            @Override // com.tramini.plugin.o.oo.m
            public final void o(Object obj) {
                n.o().m(n.o().m());
            }
        }

        public AnonymousClass1(String str, JSONObject jSONObject, JSONObject jSONObject2, int i) {
            this.o = str;
            this.m = jSONObject;
            this.n = jSONObject2;
            this.o0 = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            new oo(n.o().m(), this.o, this.m, this.n).o(this.o0, new m() { // from class: com.tramini.plugin.o.on.o.1.1
                public C06451() {
                }

                @Override // com.tramini.plugin.o.oo.m
                public final void m() {
                    n.o().m(n.o().m());
                }

                @Override // com.tramini.plugin.o.oo.m
                public final void o() {
                }

                @Override // com.tramini.plugin.o.oo.m
                public final void o(Object obj) {
                    n.o().m(n.o().m());
                }
            });
        }
    }

    private o() {
    }

    public static o o() {
        if (oo == null) {
            oo = new o();
        }
        return oo;
    }

    public final synchronized void o(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        o(1, str, jSONObject, jSONObject2);
    }

    private synchronized void o(int i, String str, JSONObject jSONObject, JSONObject jSONObject2) throws Throwable {
        Throwable th;
        int iNextInt;
        try {
            try {
                com.tramini.plugin.m.m mVarM = com.tramini.plugin.m.n.o(n.o().m()).m();
                if (mVarM == null) {
                    return;
                }
                if (i == 1) {
                    try {
                        if (n.o().n()) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                com.tramini.plugin.o.o0.n nVar = mVarM.om().get(str);
                if (nVar != null) {
                    iNextInt = nVar.m;
                    int i2 = nVar.n;
                    if (iNextInt == 0 && i2 == 0) {
                        iNextInt = 0;
                    } else if (iNextInt != i2) {
                        iNextInt += new Random().nextInt(i2 - iNextInt);
                    }
                } else {
                    iNextInt = 5000;
                }
                n.o().o(new AnonymousClass1(str, jSONObject, jSONObject2, i), iNextInt);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public final void o(String str, String str2) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 14);
            jSONObject.put("setting_id", str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        o(0, str, (JSONObject) null, jSONObject);
    }

    public final void o(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) throws Throwable {
        try {
            jSONObject2.put("sdk_time", System.currentTimeMillis());
            jSONObject2.put("type", 17);
            jSONObject2.put("setting_id", str2);
        } catch (Throwable unused) {
        }
        o(3, str, jSONObject, jSONObject2);
    }

    private void o(int i, String str, JSONObject jSONObject, JSONObject jSONObject2, int i2) {
        n.o().o(new AnonymousClass1(str, jSONObject, jSONObject2, i), i2);
    }
}
