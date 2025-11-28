package com.thinkup.core.m;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.on.mnn;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.on.om0;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.ooo.onn;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class o {
    protected boolean m;
    protected o0om o;
    protected long o0;
    private final String oo = getClass().getSimpleName() + ":";
    protected AtomicBoolean n = new AtomicBoolean(false);

    public o(o0om o0omVar) {
        this.o = o0omVar;
    }

    public static JSONArray m(List<JSONObject> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        try {
            for (JSONObject jSONObject : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("network_firm_id", 67);
                if (jSONObject.has("unit_ids")) {
                    jSONObject2.put("unit_ids", jSONObject.get("unit_ids"));
                }
                jSONArray.put(jSONObject2);
            }
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    public abstract void m();

    public abstract void o(o0mm o0mmVar, om0 om0Var, long j);

    public abstract void o(com.thinkup.core.m.m.m mVar);

    public void o(boolean z) {
        this.m = z;
    }

    public final boolean o() {
        return this.n.get();
    }

    public static JSONArray o(List<o0mm> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        try {
            for (o0mm o0mmVar : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("network_firm_id", o0mmVar.n0());
                jSONObject.put("ad_source_id", o0mmVar.onn());
                jSONObject.put("content", o0mmVar.o00());
                if (!TextUtils.isEmpty(o0mmVar.moo())) {
                    jSONObject.put("error", o0mmVar.moo());
                }
                jSONArray.put(jSONObject);
            }
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    private void m(on0 on0Var, o0mm o0mmVar) {
        mnn mnnVar = new mnn(9, o0mmVar, this.o.o0n, on0Var.getSortPrice());
        o(mnnVar, o0mmVar);
        com.thinkup.core.m.o0.n.o(on0Var, mnnVar, true, 33);
    }

    public static void o(o0mm o0mmVar, String str, long j, int i) {
        o0mmVar.oo(j);
        o0mmVar.m(AudioStats.AUDIO_AMPLITUDE_NONE);
        o0mmVar.oo(AudioStats.AUDIO_AMPLITUDE_NONE);
        o0mmVar.mm(i);
        o0mmVar.mn();
        if (TextUtils.isEmpty(str)) {
            o0mmVar.m0("bid error");
        } else {
            o0mmVar.m0(str);
        }
    }

    public static boolean o(boolean z, o0mm o0mmVar, om0 om0Var) {
        double dO0mn = o0mmVar.o0mn();
        boolean z2 = false;
        if (z && dO0mn > AudioStats.AUDIO_AMPLITUDE_NONE) {
            om0Var.getPrice();
            if (om0Var.getPrice() < dO0mn) {
                z2 = true;
            }
        }
        if (z2) {
            o0mmVar.nmm(1);
        }
        return z2;
    }

    private void o(on0 on0Var, o0mm o0mmVar) {
        mnn mnnVar = new mnn(6, o0mmVar, this.o.o0n, on0Var.getSortPrice());
        o(mnnVar, o0mmVar);
        com.thinkup.core.m.o0.n.o(on0Var, mnnVar, true, 23);
    }

    private static void o(mnn mnnVar, o0mm o0mmVar) {
        if (o0mmVar != null) {
            int iM0o0 = o0mmVar.m0o0();
            if (iM0o0 == 1) {
                mnnVar.o0(o0mmVar.o0mn());
            } else if (iM0o0 == 2) {
                mnnVar.m(o0mmVar.m0om());
                mnnVar.o0(o0mmVar.m0oo());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.thinkup.core.common.on.o0mm r13, com.thinkup.core.common.on.on0 r14) {
        /*
            r12 = this;
            if (r14 != 0) goto L4
            goto Lc9
        L4:
            com.thinkup.core.common.on.o0om r0 = r12.o
            java.lang.String r0 = r0.o0
            r14.m(r0)
            com.thinkup.core.common.on.o0om r0 = r12.o
            java.lang.String r0 = r0.o0
            r14.setOriginRequestId(r0)
            com.thinkup.core.m.n r0 = com.thinkup.core.m.n.o()
            com.thinkup.core.common.on.o0om r1 = r12.o
            java.lang.String r1 = r1.oo
            com.thinkup.core.common.on.on0 r1 = r0.o(r1, r13)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L5c
            boolean r0 = r1.o()
            if (r0 != 0) goto L3c
            double r4 = r14.getSortPrice()
            double r6 = r1.getSortPrice()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L35
            goto L3c
        L35:
            double r4 = r1.getSortPrice()
            r6 = r13
            r13 = r2
            goto L5a
        L3c:
            double r10 = r14.getSortPrice()
            if (r0 == 0) goto L57
            com.thinkup.core.common.on.mnn r6 = new com.thinkup.core.common.on.mnn
            com.thinkup.core.common.on.o0om r0 = r12.o
            com.thinkup.core.common.on.n0 r9 = r0.o0n
            r7 = 1
            r8 = r13
            r6.<init>(r7, r8, r9, r10)
            r13 = r6
            r6 = r8
            r0 = 25
            com.thinkup.core.m.o0.n.o(r1, r13, r3, r0)
        L54:
            r13 = r3
            r8 = r10
            goto L62
        L57:
            r6 = r13
            r13 = r3
            r4 = r10
        L5a:
            r8 = r4
            goto L62
        L5c:
            r6 = r13
            double r10 = r14.getSortPrice()
            goto L54
        L62:
            if (r13 == 0) goto Lb1
            if (r1 == 0) goto L7b
            com.thinkup.core.common.on.mnn r4 = new com.thinkup.core.common.on.mnn     // Catch: java.lang.Throwable -> L76
            com.thinkup.core.common.on.o0om r13 = r12.o     // Catch: java.lang.Throwable -> L76
            com.thinkup.core.common.on.n0 r7 = r13.o0n     // Catch: java.lang.Throwable -> L76
            r5 = 2
            r4.<init>(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L76
            r13 = 26
            com.thinkup.core.m.o0.n.o(r1, r4, r3, r13)     // Catch: java.lang.Throwable -> L76
            goto L7b
        L76:
            r0 = move-exception
            r13 = r0
            r13.printStackTrace()
        L7b:
            r13 = 2
            r6.o(r14, r13, r2, r3)
            int r0 = r6.mnn()
            if (r0 == r13) goto Lc9
            com.thinkup.core.m.n r13 = com.thinkup.core.m.n.o()
            com.thinkup.core.common.on.o0om r0 = r12.o
            java.lang.String r0 = r0.oo
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.thinkup.core.common.on.on0> r13 = r13.o
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r2 = r14.mn
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r13.put(r1, r14)
            boolean r13 = r6.o0om()
            if (r13 == 0) goto Lc9
            com.thinkup.core.common.o.o r13 = com.thinkup.core.common.o.o.o()
            r13.o(r0, r14)
            goto Lc9
        Lb1:
            com.thinkup.core.common.on.mnn r4 = new com.thinkup.core.common.on.mnn     // Catch: java.lang.Throwable -> Lc1
            com.thinkup.core.common.on.o0om r13 = r12.o     // Catch: java.lang.Throwable -> Lc1
            com.thinkup.core.common.on.n0 r7 = r13.o0n     // Catch: java.lang.Throwable -> Lc1
            r5 = 2
            r4.<init>(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lc1
            r13 = 27
            com.thinkup.core.m.o0.n.o(r14, r4, r2, r13)     // Catch: java.lang.Throwable -> Lc1
            goto Lc6
        Lc1:
            r0 = move-exception
            r13 = r0
            r13.printStackTrace()
        Lc6:
            r6.o(r1, r3, r2, r3)
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.m.o.o(com.thinkup.core.common.on.o0mm, com.thinkup.core.common.on.on0):void");
    }

    public final boolean o(o0mm o0mmVar, String str, int i) {
        return o(o0mmVar, str, i, 0);
    }

    public final boolean o(o0mm o0mmVar, String str, int i, int i2) {
        if (onn.o(0, this.o.o0n, o0mmVar, (om0) null) != null) {
            return false;
        }
        on0 on0VarO = n.o().o(this.o.oo, o0mmVar);
        if (on0VarO != null && !on0VarO.o()) {
            o0mmVar.o(on0VarO, 0, i, i2);
            o0mmVar.m0(str);
            return true;
        }
        if (on0VarO != null) {
            try {
                n0 n0VarNmm = this.o.o0n.nmm();
                n0VarNmm.moo(on0VarO.n());
                n0VarNmm.onn(on0VarO.om0());
                n0VarNmm.mon(on0VarO.getOriginRequestId());
                com.thinkup.core.m.o0.n.o(on0VarO, new mnn(1, o0mmVar, n0VarNmm), true, 25);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r7, com.thinkup.core.common.on.om0 r8, double r9, boolean r11) {
        /*
            r6 = this;
            r0 = 28
            if (r7 == r0) goto L5
            goto L71
        L5:
            com.thinkup.core.common.on.o0om r0 = r6.o
            com.thinkup.core.common.on.oo00 r0 = r0.nm
            com.thinkup.core.o0.n0 r0 = r0.o()
            org.json.JSONObject r0 = r0.ono()
            if (r0 == 0) goto L28
            java.lang.String r7 = java.lang.String.valueOf(r7)
            double r0 = r0.optDouble(r7)
            r2 = 0
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 <= 0) goto L28
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 > 0) goto L28
            goto L2d
        L28:
            r0 = 4606732058837280358(0x3fee666666666666, double:0.95)
        L2d:
            double r2 = r8.originPrice
            double r2 = r2 * r0
            com.thinkup.core.common.on.o0om r7 = r6.o
            com.thinkup.core.common.oom.mo r7 = r7.omo
            if (r7 == 0) goto L3b
            java.util.List r7 = r7.o()
            goto L3c
        L3b:
            r7 = 0
        L3c:
            if (r7 == 0) goto L5c
            java.util.Iterator r7 = r7.iterator()
        L42:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r7.next()
            com.thinkup.core.common.on.o0mm r0 = (com.thinkup.core.common.on.o0mm) r0
            double r0 = com.thinkup.core.common.ooo.o00.o(r0)
            double r4 = r8.originPrice
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L42
            double r2 = java.lang.Math.max(r2, r0)
        L5c:
            double r9 = java.lang.Math.max(r2, r9)
            double r0 = r8.originPrice
            double r0 = r0 - r9
            double r2 = java.lang.Math.random()
            double r2 = r2 * r0
            double r9 = r9 + r2
            r8.setPrice(r9)
            if (r11 == 0) goto L71
            r8.setSortPrice(r9)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.m.o.o(int, com.thinkup.core.common.on.om0, double, boolean):void");
    }

    public final double o(o0mm o0mmVar) {
        if (o0mmVar.o0mo() == null) {
            return 1.0d;
        }
        double dO = o(this.o.nm.o(), o0mmVar.o0mo());
        o0mmVar.no();
        return dO;
    }

    private double o(double d, TUAdConst.CURRENCY currency) {
        if (currency == null) {
            return d;
        }
        double dO = o(this.o.nm.o(), currency);
        String.valueOf(d);
        String.valueOf(dO);
        double d2 = d * dO;
        String.valueOf(d2);
        return d2;
    }

    private static double o(com.thinkup.core.o0.n0 n0Var, TUAdConst.CURRENCY currency) {
        if (n0Var == null) {
            return 1.0d;
        }
        if (currency == TUAdConst.CURRENCY.RMB_CENT) {
            return (1.0d / n0Var.mom()) * 100.0d;
        }
        if (currency == TUAdConst.CURRENCY.RMB) {
            return 1.0d / n0Var.mom();
        }
        return 1.0d;
    }

    public final double o(double d, o0mm o0mmVar) {
        double dMom;
        if (o0mmVar.o0mo() != null) {
            com.thinkup.core.o0.n0 n0VarO = this.o.nm.o();
            if (o0mmVar.o0mo() == TUAdConst.CURRENCY.RMB) {
                dMom = n0VarO.mom();
            } else if (o0mmVar.o0mo() == TUAdConst.CURRENCY.RMB_CENT) {
                d /= 100.0d;
                dMom = n0VarO.mom();
            }
            return d * dMom;
        }
        return d;
    }

    public final void o(long j) {
        this.o0 = j;
    }
}
