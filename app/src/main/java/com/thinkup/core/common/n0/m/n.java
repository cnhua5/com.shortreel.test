package com.thinkup.core.common.n0.m;

import android.text.TextUtils;
import com.ss.ttvideoengine.net.DNSParser;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.no.o.mo;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n {
    private o m;
    private int o;

    public static class m {
        private final int m;
        private final long n;
        private final String o;

        public m(String str, int i, long j) {
            this.o = str;
            this.m = i;
            this.n = j;
        }

        public final int m() {
            return this.m;
        }

        public final long n() {
            return this.n;
        }

        public final String o() {
            return this.o;
        }
    }

    public static class o {
        private final long m;
        private final m[] n;
        private final int[] o;

        public o(int[] iArr, long j, m[] mVarArr) {
            this.o = iArr;
            this.m = j;
            this.n = mVarArr;
        }

        private long n() {
            return this.m;
        }

        public final m[] m() {
            return this.n;
        }

        public final int[] o() {
            return this.o;
        }
    }

    private n() {
    }

    public static n o(JSONObject jSONObject) {
        int[] iArr = null;
        if (jSONObject == null) {
            return null;
        }
        n nVar = new n();
        nVar.o = jSONObject.optInt("net_type", 1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("net_d");
        if (jSONObjectOptJSONObject != null) {
            long jOptLong = jSONObjectOptJSONObject.optLong("s_timeout", 500L);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("s_i");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("srv");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                iArr = new int[jSONArrayOptJSONArray.length()];
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    iArr[i] = jSONArrayOptJSONArray.optInt(i);
                }
            }
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString = jSONObjectOptJSONObject2.optString(DNSParser.DNS_RESULT_IP);
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList.add(new m(strOptString, jSONObjectOptJSONObject2.optInt("port", 57), jSONObjectOptJSONObject2.optLong("timeout", 500L)));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                nVar.m = new o(iArr, jOptLong, (m[]) arrayList.toArray(new m[0]));
            }
        }
        return nVar;
    }

    public final int m() {
        return this.o;
    }

    public final boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        o oVar = this.m;
        boolean z = (oVar == null || oVar.m() == null || this.m.m().length <= 0 || this.m.o() == null || this.m.o().length <= 0 || TUSDK.isCnSDK()) ? false : true;
        if (!z) {
            return z;
        }
        int[] iArrO = this.m.o();
        try {
            int iO = on.o(str);
            for (int i : iArrO) {
                if (iO == i) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final mo[] o() {
        o oVar = this.m;
        mo[] moVarArr = null;
        m[] mVarArrM = oVar != null ? oVar.m() : null;
        if (mVarArrM != null && mVarArrM.length != 0) {
            moVarArr = new mo[mVarArrM.length];
            for (int i = 0; i < mVarArrM.length; i++) {
                m mVar = mVarArrM[i];
                if (mVar != null) {
                    moVarArr[i] = new com.thinkup.core.common.no.o.on(mVar.o(), mVar.m(), mVar.n());
                }
            }
        }
        return moVarArr;
    }

    private void o(int i) {
        this.o = i;
    }

    private void o(o oVar) {
        this.m = oVar;
    }
}
