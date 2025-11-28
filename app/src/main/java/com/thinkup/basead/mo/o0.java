package com.thinkup.basead.mo;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n0.nn;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.core.common.ooo.no;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o0 extends com.thinkup.core.common.n0.o {
    String m;
    String[] m0;
    int mm;
    String mn;
    int mo;
    String n;
    String n0 = "OnlineOfferLoader";
    String o;
    int o0;
    int om;
    int on;
    int oo;

    public o0(oom oomVar, int i, int i2, String[] strArr, String str) {
        this.o = oomVar.o0;
        this.m = oomVar.m;
        this.n = oomVar.n;
        this.mo = oomVar.oo;
        this.om = i;
        this.on = i2;
        this.m0 = strArr;
        this.o0 = oomVar.m0;
        this.oo = oomVar.mo;
        this.mm = oomVar.mm;
        this.mn = str;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mm() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> mn() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context mo() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Content-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int n0() {
        return 130;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 1;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        try {
            return on().getBytes(com.thinkup.expressad.foundation.on.o.moo0);
        } catch (Exception unused) {
            return on().getBytes();
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject om() {
        return super.om();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.thinkup.core.common.n0.o
    public final String on() {
        HashMap map = new HashMap();
        String strO = mn.o(oo().toString());
        String strO2 = mn.o(om().toString());
        map.put("p", strO);
        map.put(com.thinkup.core.common.n0.oo.n0o, strO2);
        map.put("request_id", this.o);
        map.put("ad_source_id", Integer.valueOf(Integer.parseInt(this.n)));
        map.put("ad_num", Integer.valueOf(this.mo));
        String[] strArr = this.m0;
        if (strArr != null && strArr.length > 0) {
            JSONArray jSONArray = new JSONArray();
            for (String str : this.m0) {
                jSONArray.put(str);
            }
            map.put("exclude_offers", jSONArray);
        }
        if (o0n.m().n0() != null) {
            map.put(com.thinkup.core.m.o.o.n, mn.o(o0n.m().n0().toString()));
        }
        int i = this.om;
        if (i > 0 && this.on > 0) {
            map.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, Integer.valueOf(i));
            map.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, Integer.valueOf(this.on));
        }
        JSONObject jSONObject = new JSONObject(map);
        try {
            String strValueOf = String.valueOf(this.mm);
            switch (strValueOf.hashCode()) {
                case 49:
                    if (strValueOf.equals("1")) {
                        jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_TYPE, new JSONArray(TUAdConst.AD_SUPPORT_TYPE_ARRAY));
                        jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_VAST_VER, new JSONArray(TUAdConst.AD_SUPPORT_VAST_VERSION_ARRAY));
                        break;
                    }
                    break;
                case 50:
                    if (strValueOf.equals("2")) {
                        jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_TYPE, new JSONArray(TUAdConst.AD_SUPPORT_TYPE_ARRAY));
                        jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_VAST_VER, new JSONArray(TUAdConst.AD_SUPPORT_VAST_VERSION_ARRAY));
                        break;
                    }
                    break;
                case 51:
                    if (strValueOf.equals("3")) {
                        jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_TYPE, new JSONArray(TUAdConst.AD_SUPPORT_TYPE_ARRAY));
                        jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_VAST_VER, new JSONArray(TUAdConst.AD_SUPPORT_VAST_VERSION_ARRAY));
                        break;
                    }
                    break;
                case 52:
                    if (strValueOf.equals("4")) {
                        jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_TYPE, new JSONArray(TUAdConst.AD_SUPPORT_TYPE_ARRAY));
                        jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_VAST_VER, new JSONArray(TUAdConst.AD_SUPPORT_VAST_VERSION_ARRAY));
                        break;
                    }
                    break;
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject oo() throws JSONException {
        JSONObject jSONObjectOo = super.oo();
        try {
            jSONObjectOo.put("app_id", o0n.m().o00());
            jSONObjectOo.put(com.thinkup.core.common.n0.oo.onoo, this.m);
            jSONObjectOo.put("session_id", o0n.m().on(this.m));
            jSONObjectOo.put("t_g_id", this.o0);
            jSONObjectOo.put("gro_id", this.oo);
            String strOno = o0n.m().ono();
            if (!TextUtils.isEmpty(strOno)) {
                jSONObjectOo.put("sy_id", strOno);
            }
            String strOnm = o0n.m().onm();
            if (TextUtils.isEmpty(strOnm)) {
                o0n.m().mn(o0n.m().on0());
                jSONObjectOo.put("bk_id", o0n.m().on0());
            } else {
                jSONObjectOo.put("bk_id", strOnm);
            }
            jSONObjectOo.put("deny", no.o0o(o0n.m().on()));
            JSONObject jSONObjectO = com.thinkup.core.common.n0.oo.o(this.m);
            if (jSONObjectO != null) {
                jSONObjectOo.put("customs", jSONObjectO);
            }
            com.thinkup.core.common.n0.oo.o(jSONObjectOo);
        } catch (Exception unused) {
        }
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        mo.o();
        return mo.om();
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return obj;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i, Object obj) {
        if (obj == null) {
            o(i, -10001, "Return Empty Ad.", ErrorCode.getErrorCode(ErrorCode.noADError, "", ""));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(obj.toString());
            if (TextUtils.isEmpty(jSONObject.optString("data"))) {
                o(i, -10002, obj.toString(), ErrorCode.getErrorCode(ErrorCode.noADError, "", obj.toString()));
            } else {
                super.o(i, jSONObject);
            }
        } catch (Throwable unused) {
            o(i, nn.nn, obj.toString(), ErrorCode.getErrorCode(ErrorCode.noADError, "", obj.toString()));
        }
    }
}
