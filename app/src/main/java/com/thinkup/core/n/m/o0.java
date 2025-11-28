package com.thinkup.core.n.m;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.common.mn;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0mo;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.on.oo0m;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.o0.n0;
import com.thinkup.core.o0.nm;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o0 implements m {
    private static final String m = "PlacementStatisticRecord";
    private final nm n = nm.o(o0n.m().on());
    o o;
    private final oo o0;
    private final ConcurrentHashMap<String, com.thinkup.core.n.o.m> om;
    private final ConcurrentHashMap<String, Boolean> on;
    private final om oo;

    public o0() {
        oo ooVarO = oo.o();
        this.o0 = ooVarO;
        this.oo = new om(ooVarO);
        this.om = new ConcurrentHashMap<>();
        this.on = new ConcurrentHashMap<>();
        this.o = new o(ooVarO);
    }

    private com.thinkup.core.n.o.m n(String str) {
        n0 n0VarM = this.n.m(str);
        com.thinkup.core.n.o.m mVar = this.om.get(str);
        if (mVar == null) {
            mVar = new com.thinkup.core.n.o.m();
            String strN = m00.n(o0n.m().on(), oo0.m.n, str, "");
            if (!TextUtils.isEmpty(strN)) {
                try {
                    mVar.o(Double.parseDouble(strN));
                } catch (Exception e) {
                    e.getMessage();
                }
            }
            this.om.put(str, mVar);
        }
        if (n0VarM != null) {
            mVar.o(n0VarM.omo0());
            mVar.o(n0VarM.omon());
            mVar.m(n0VarM.omom());
            mVar.n(n0VarM.ommo());
            mVar.o0(n0VarM.mm() != null ? 1 : 2);
        }
        return mVar;
    }

    private void o0(final String str) {
        com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.n.m.o0.1
            @Override // java.lang.Runnable
            public final void run() {
                o0.this.om.remove(str);
                o0.this.o0.o(str);
            }
        }, 13);
    }

    @Override // com.thinkup.core.n.m.m
    public final void m(String str) throws JSONException {
        o(str, n(str));
    }

    @Override // com.thinkup.core.n.m.m
    public final void o(String str, String str2, int i, TUAdRequest tUAdRequest, o0mm o0mmVar) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ((o0mmVar == null || !o0mmVar.onnn()) && m(str, 10)) {
            com.thinkup.core.n.o.o oVar = new com.thinkup.core.n.o.o();
            if (o0mmVar != null) {
                oVar.m(o0mmVar.onn());
                on0 on0VarN0o = o0mmVar.n0o();
                if (on0VarN0o != null) {
                    oo0m oo0mVar = on0VarN0o.oom;
                    oVar.n(oo0mVar != null ? oo0mVar.om() : "");
                }
                oVar.o(o0mmVar.m0n());
                oVar.m(o0mmVar.n0());
            }
            oVar.o(str2);
            oVar.o0(o0n.m().o0m());
            oVar.o(System.currentTimeMillis());
            oVar.oo(str);
            oVar.n(10);
            oVar.o(i);
            if (o0mmVar != null) {
                com.thinkup.core.n.o.n nVar = this.o.o.get(str);
                oVar.o();
                oVar.toString();
                if (nVar != null) {
                    nVar.o(oVar);
                }
            }
            o(oVar, tUAdRequest);
        }
    }

    private boolean m(String str, int i) {
        com.thinkup.core.n.o.m mVarN = n(str);
        boolean z = mVarN.n() || mVarN.m0();
        Boolean bool = this.on.get(str);
        if (bool != null) {
            boolean zEquals = Boolean.TRUE.equals(bool);
            if (!z && zEquals) {
                o0(str);
            }
        } else if (!z) {
            o0(str);
        }
        this.on.put(str, Boolean.valueOf(z));
        return i == 4 ? mVarN.n() : z;
    }

    private JSONArray m(int i, String str, int i2) {
        List<com.thinkup.core.n.o.o> listO = o(i, str, i2);
        if (listO == null || listO.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<com.thinkup.core.n.o.o> it = listO.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().mo());
        }
        return jSONArray;
    }

    private static com.thinkup.core.n.o.o m(o0mo o0moVar, o0mm o0mmVar) {
        com.thinkup.core.n.o.o oVar = new com.thinkup.core.n.o.o();
        if (o0moVar != null) {
            oVar.o(o0moVar.oomn());
            oVar.oo(o0moVar.oomm());
            if (o0moVar instanceof com.thinkup.core.common.on.n0) {
                oVar.o(((com.thinkup.core.common.on.n0) o0moVar).no0());
            }
        }
        if (o0mmVar != null) {
            oVar.m(o0mmVar.onn());
            on0 on0VarN0o = o0mmVar.n0o();
            if (on0VarN0o != null) {
                oo0m oo0mVar = on0VarN0o.oom;
                oVar.n(oo0mVar != null ? oo0mVar.om() : "");
            }
            oVar.o(o0mmVar.ooom() > AudioStats.AUDIO_AMPLITUDE_NONE ? o0mmVar.ooom() : o0mmVar.m0n());
            oVar.m(o0mmVar.n0());
        }
        oVar.o0(o0n.m().o0m());
        oVar.o(System.currentTimeMillis());
        oVar.n(4);
        return oVar;
    }

    @Override // com.thinkup.core.n.m.m
    public final void o(o0mo o0moVar, o0mm o0mmVar) throws JSONException {
        TUAdRequest tUAdRequestO;
        if (o0moVar == null || o0mmVar == null || o0mmVar.onnn()) {
            return;
        }
        String strOomm = o0moVar.oomm();
        if (!TextUtils.isEmpty(strOomm) && m(strOomm, 4)) {
            try {
                tUAdRequestO = ((com.thinkup.core.common.on.n0) o0moVar).o();
            } catch (Exception unused) {
                tUAdRequestO = null;
            }
            com.thinkup.core.n.o.o oVar = new com.thinkup.core.n.o.o();
            oVar.o(o0moVar.oomn());
            oVar.oo(o0moVar.oomm());
            if (o0moVar instanceof com.thinkup.core.common.on.n0) {
                oVar.o(((com.thinkup.core.common.on.n0) o0moVar).no0());
            }
            oVar.m(o0mmVar.onn());
            on0 on0VarN0o = o0mmVar.n0o();
            if (on0VarN0o != null) {
                oo0m oo0mVar = on0VarN0o.oom;
                oVar.n(oo0mVar != null ? oo0mVar.om() : "");
            }
            oVar.o(o0mmVar.ooom() > AudioStats.AUDIO_AMPLITUDE_NONE ? o0mmVar.ooom() : o0mmVar.m0n());
            oVar.m(o0mmVar.n0());
            oVar.o0(o0n.m().o0m());
            oVar.o(System.currentTimeMillis());
            oVar.n(4);
            o(oVar, tUAdRequestO);
        }
    }

    @Override // com.thinkup.core.n.m.m
    public final List<com.thinkup.core.n.o.o> o(int i, String str, int i2) {
        oo ooVar = this.o0;
        if (ooVar != null) {
            return ooVar.o(i, str, i2);
        }
        return null;
    }

    @Override // com.thinkup.core.n.m.m
    public final JSONObject o(String str) {
        return o(str, 0);
    }

    @Override // com.thinkup.core.n.m.m
    public final JSONObject o(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.thinkup.core.n.o.m mVarN = n(str);
        if (mVarN.m()) {
            return o(str, i, mVarN.o());
        }
        return null;
    }

    @Override // com.thinkup.core.n.m.m
    public final JSONObject o(String str, int i, int i2) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (i == 4) {
                JSONArray jSONArrayM = m(4, str, i2);
                if (jSONArrayM != null) {
                    jSONObject.put("imp", jSONArrayM);
                }
            } else if (i == 10) {
                JSONArray jSONArrayM2 = m(10, str, i2);
                if (jSONArrayM2 != null) {
                    jSONObject.put("fill", jSONArrayM2);
                }
            } else {
                JSONArray jSONArrayM3 = m(10, str, i2);
                if (jSONArrayM3 != null) {
                    jSONObject.put("fill", jSONArrayM3);
                }
                JSONArray jSONArrayM4 = m(4, str, i2);
                if (jSONArrayM4 != null) {
                    jSONObject.put("imp", jSONArrayM4);
                }
                jSONObject.put("def_ecpm", String.valueOf(o(str, jSONArrayM4)));
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    @Override // com.thinkup.core.n.m.m
    public final com.thinkup.core.n.o.o0 o(String str, int i, com.thinkup.core.o0.om omVar) {
        o oVar = this.o;
        com.thinkup.core.n.o.n nVar = oVar.o.get(str);
        int i2 = omVar.o() == 1 ? i : -1;
        if (nVar != null && nVar.m(omVar) && nVar.o(i2) != null) {
            nVar.n(i);
        } else {
            nVar = new com.thinkup.core.n.o.n();
            nVar.o(omVar);
            int iN = omVar.n();
            long jCurrentTimeMillis = System.currentTimeMillis() - ((omVar.m() * 86400) * 1000);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jCurrentTimeMillis);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            nVar.o(i2, oVar.m.o(str, i2, calendar.getTimeInMillis(), iN));
            oVar.o.put(str, nVar);
        }
        return nVar.m(i2);
    }

    private void o(com.thinkup.core.n.o.o oVar, TUAdRequest tUAdRequest) throws JSONException {
        oVar.toString();
        String strMm = oVar.mm();
        com.thinkup.core.n.o.m mVarN = n(strMm);
        oo ooVar = this.o0;
        if (ooVar != null) {
            ooVar.o(oVar);
        }
        if (oVar.mn() == 4) {
            o(strMm, mVarN, tUAdRequest);
        }
    }

    private double o(String str, JSONArray jSONArray) {
        com.thinkup.core.n.o.m mVarN = n(str);
        if (!mVarN.oo()) {
            mVarN.on();
            return mVarN.on();
        }
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    return jSONArray.getJSONObject(0).getDouble(mn.m0m);
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return -1.0d;
    }

    private void o(String str, com.thinkup.core.n.o.m mVar, TUAdRequest tUAdRequest) throws JSONException {
        double[][] dArrOm;
        if (mVar == null || (dArrOm = mVar.om()) == null) {
            return;
        }
        if (mVar.oo()) {
            o(str, tUAdRequest);
            return;
        }
        double[] dArrO = o(str, mVar);
        double d = dArrO[0];
        double d2 = dArrO[1];
        if (d == d2) {
            return;
        }
        double[] dArrO2 = d > AudioStats.AUDIO_AMPLITUDE_NONE ? o(dArrOm, d) : null;
        double[] dArrO3 = d2 > AudioStats.AUDIO_AMPLITUDE_NONE ? o(dArrOm, d2) : null;
        if (dArrO2 == null) {
            if (dArrO3 == null) {
                return;
            }
        } else if (dArrO3 != null && dArrO2[0] == dArrO3[0] && dArrO2[1] == dArrO3[1]) {
            return;
        }
        o(str, tUAdRequest);
    }

    private static com.thinkup.core.n.o.o o(String str, String str2, int i, o0mm o0mmVar) {
        com.thinkup.core.n.o.o oVar = new com.thinkup.core.n.o.o();
        if (o0mmVar != null) {
            oVar.m(o0mmVar.onn());
            on0 on0VarN0o = o0mmVar.n0o();
            if (on0VarN0o != null) {
                oo0m oo0mVar = on0VarN0o.oom;
                oVar.n(oo0mVar != null ? oo0mVar.om() : "");
            }
            oVar.o(o0mmVar.m0n());
            oVar.m(o0mmVar.n0());
        }
        oVar.o(str);
        oVar.o0(o0n.m().o0m());
        oVar.o(System.currentTimeMillis());
        oVar.oo(str2);
        oVar.n(10);
        oVar.o(i);
        return oVar;
    }

    private double[] o(String str, com.thinkup.core.n.o.m mVar) throws JSONException {
        if (mVar != null && !mVar.oo()) {
            double dO = this.oo.o(mVar.o0(), str);
            double dOn = mVar.on();
            if (dOn != dO) {
                mVar.o(dO);
                this.om.put(str, mVar);
                m00.m(o0n.m().on(), oo0.m.n, str, String.valueOf(dO));
            }
            return new double[]{dO, dOn};
        }
        return new double[]{-1.0d, -1.0d};
    }

    private static double[] o(double[][] dArr, double d) {
        for (double[] dArr2 : dArr) {
            if (dArr2.length == 2) {
                double d2 = dArr2[0];
                double d3 = dArr2[1];
                if (d >= d2 && d <= d3) {
                    return dArr2;
                }
            }
        }
        return null;
    }

    private void o(String str, TUAdRequest tUAdRequest) {
        o0n o0nVarM = o0n.m();
        this.n.o(this.n.oo(str), o0nVarM.o00(), o0nVarM.o0o(), str, null, null, 2, true, tUAdRequest);
    }
}
