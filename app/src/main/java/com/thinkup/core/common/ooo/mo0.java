package com.thinkup.core.common.ooo;

import android.content.Context;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.mbridge.msdk.MBridgeConstans;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.basead.adx.api.TUAdxSetting;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.mm0;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.o00o;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.oo00;
import com.thinkup.core.o0.n0;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class mo0 {
    public static com.thinkup.core.common.on.n0 o(String str, String str2, com.thinkup.core.o0.n0 n0Var, int i, int i2, Map<String, Object> map, com.thinkup.core.common.on.m mVar, int i3, TUAdRequest tUAdRequest) {
        com.thinkup.core.common.on.n0 n0Var2 = new com.thinkup.core.common.on.n0();
        n0Var2.mo0(str2);
        n0Var2.moo(str);
        n0Var2.ono(i);
        n0Var2.onm(i);
        n0Var2.onn(com.thinkup.core.common.ooo.o().oo(str2) ? 1 : 2);
        n0Var2.ooo = 0;
        n0Var2.oo0 = 2;
        n0Var2.oom = 0;
        o(n0Var2, n0Var);
        n0Var2.oooo();
        n0Var2.o00m(com.thinkup.core.common.n.o0n.m().mm());
        n0Var2.o00n(i2);
        if (n0Var != null) {
            n0Var2.o000(n0Var.o00());
        } else {
            n0Var2.o000(2);
        }
        o(map, n0Var2);
        n0Var2.o(mVar);
        n0Var2.n(TUAdxSetting.getInstance().isAdxNetworkMode(str2));
        n0Var2.nm0(i3);
        n0Var2.o(tUAdRequest);
        return n0Var2;
    }

    public static void o(Map<String, Object> map, com.thinkup.core.common.on.n0 n0Var) {
        if (map != null) {
            Object obj = map.get(TUAdConst.KEY.CP_PLACEMENT_ID);
            if (obj != null) {
                n0Var.m0o(obj.toString());
            }
            Object obj2 = map.get(TUAdConst.KEY.CP_LOAD_MODE);
            if (obj2 instanceof Integer) {
                n0Var.o00o(Integer.parseInt(obj2.toString()));
            }
            Object obj3 = map.get(com.thinkup.core.common.oo.m);
            if (obj3 != null) {
                n0Var.o(obj3);
            }
            JSONObject jSONObjectO = m0n.o(map);
            if (jSONObjectO != null) {
                n0Var.o(jSONObjectO);
            }
        }
    }

    public static void o(String str, com.thinkup.core.o0.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2) {
        if (n0Var == null || n0Var2 == null) {
            return;
        }
        com.thinkup.core.common.on.m mVar = new com.thinkup.core.common.on.m();
        mVar.o(str, n0Var.o0no(), n0Var.nno());
        n0Var2.o(mVar);
    }

    public static void o(String str, com.thinkup.core.common.on.n0 n0Var) {
        com.thinkup.core.o0.n0 n0VarO;
        if (n0Var == null || TextUtils.isEmpty(str) || (n0VarO = com.thinkup.core.o0.nm.o(com.thinkup.core.common.n.o0n.m().on()).o(str)) == null || !n0VarO.onoo()) {
            return;
        }
        o(str, n0VarO, n0Var);
    }

    public static com.thinkup.core.common.on.n0 o(TUBaseAdAdapter tUBaseAdAdapter, com.thinkup.core.common.on.n0 n0Var, o0mm o0mmVar) {
        com.thinkup.core.common.on.on0 on0VarN0o = o0mmVar.n0o();
        if (on0VarN0o != null) {
            n0Var.n0(o0mmVar.omo0());
            n0Var.no(on0VarN0o.originPrice);
        }
        tUBaseAdAdapter.setUnitGroupInfo(o0mmVar);
        tUBaseAdAdapter.setRefresh(n0Var.mnn() == 1);
        try {
            n0Var.om0 = tUBaseAdAdapter.getInternalNetworkSDKVersion();
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(n0Var.ooon())) {
            n0Var.m0m(tUBaseAdAdapter.getInternalNetworkName());
        }
        n0Var.mn(tUBaseAdAdapter.getClass().getName());
        tUBaseAdAdapter.setTrackingInfo(n0Var);
        return n0Var;
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, o0mm o0mmVar, int i, boolean z) {
        com.thinkup.core.common.on.on0 on0VarN0o;
        n0o n0oVarM;
        String str;
        o00o.o oVarO = z ? com.thinkup.core.o.o.o(com.thinkup.core.common.n.o0n.m().on()).o(n0Var.oomm(), o0mmVar.onn(), Integer.parseInt(n0Var.oon0())) : null;
        n0Var.mm(o0mmVar.mo());
        n0Var.mo(o0mmVar.oom());
        n0Var.m00(o0mmVar.n0());
        n0Var.o0m(o0mmVar.onn());
        n0Var.ooo(o0mmVar.mm0());
        n0Var.oom(o0mmVar.mmo());
        n0Var.no(o0mmVar.nmm());
        n0Var.om0(i);
        n0Var.oo0(o0mmVar.o00());
        n0Var.omm(oVarO != null ? oVarO.oo : 0);
        n0Var.omn(oVarO != null ? oVarO.o0 : 0);
        if (o0mmVar.n00()) {
            n0Var.mm(o0mmVar.m0n());
            n0Var.om(o0mmVar.o0no());
            n0Var.mn(o0mmVar.m0());
        } else {
            n0Var.mm(AudioStats.AUDIO_AMPLITUDE_NONE);
            n0Var.om(AudioStats.AUDIO_AMPLITUDE_NONE);
            n0Var.mn(AudioStats.AUDIO_AMPLITUDE_NONE);
        }
        n0Var.o(o0mmVar.ooo0());
        if (o0mmVar.oo0()) {
            if (o0mmVar.nmn() != 2) {
                com.thinkup.core.common.on.on0 on0VarN0o2 = o0mmVar.n0o();
                if (on0VarN0o2 == null) {
                    str = "";
                } else if (on0VarN0o2.oo0() == 3) {
                    str = "ecpm_api";
                } else {
                    str = on0VarN0o2.o0o;
                }
                if (TextUtils.isEmpty(str)) {
                    str = "exact";
                }
                n0Var.nn(str);
                if (!o0mmVar.o0on()) {
                    n0Var.on(o0mmVar.m0n() * n0Var.ooo());
                    n0Var.m0(o0mmVar.m0());
                } else if (on0VarN0o2 != null) {
                    n0Var.on(on0VarN0o2.nn * n0Var.ooo());
                    n0Var.m0(on0VarN0o2.getRmbPrice());
                }
            }
            n0Var.n(o0mmVar.o0mn() * n0Var.ooo());
        } else {
            n0Var.on(o0mmVar.mnm());
            n0Var.m0(o0mmVar.m0());
            String strMmn = o0mmVar.mmn();
            if (TextUtils.isEmpty(strMmn)) {
                strMmn = "publisher_defined";
            }
            n0Var.nn(strMmn);
        }
        n0Var.oon(o0mmVar.o0n());
        n0Var.n0(o0mmVar.mo0());
        n0Var.om0m = o0mmVar.m00();
        n0Var.om0n = o0mmVar.m0o();
        n0Var.omo0 = o0mmVar.m0m();
        n0Var.o0n(o0mmVar.mmm());
        n0Var.n0(o0mmVar.nmn());
        try {
            Map<String, Object> mapO0o = o0mmVar.o0o();
            JSONObject jSONObject = new JSONObject();
            if (35 == o0mmVar.n0()) {
                String strO = o0o.o(mapO0o, "my_oid");
                com.thinkup.core.o0.n0 n0VarO = com.thinkup.core.o0.nm.o(com.thinkup.core.common.n.o0n.m().on()).o(n0Var.oomm());
                if (n0VarO != null && (n0oVarM = n0VarO.m(strO)) != null) {
                    jSONObject.put("o_id", strO);
                    jSONObject.put(n0.o.oo0n, n0oVarM.oon());
                }
            }
            if ("0".equals(n0Var.oon0()) && (3 == o0mmVar.oom() || 7 == o0mmVar.oom())) {
                String strO2 = o0o.o(mapO0o, MBridgeConstans.PROPERTIES_LAYOUT_TYPE);
                if (TextUtils.isEmpty(strO2) || strO2.equals("0")) {
                    strO2 = "2";
                }
                jSONObject.put("tpl_type", strO2);
            }
            if (28 == o0mmVar.n0()) {
                com.thinkup.core.common.on.on0 on0VarN0o3 = o0mmVar.n0o();
                if (on0VarN0o3 != null) {
                    jSONObject.put("origin_price", on0VarN0o3.originPrice);
                }
            } else if (22 == o0mmVar.n0() && (on0VarN0o = o0mmVar.n0o()) != null) {
                jSONObject.put("en_p", on0VarN0o.getExtra());
            }
            n0Var.oom(jSONObject.toString());
            n0Var.n0m(o0o.o(mapO0o, "render_type", 0));
            n0Var.n0n(o0o.o(mapO0o, mo.oon.m00, 0));
        } catch (Throwable unused) {
        }
        com.thinkup.core.common.on.on0 on0VarN0o4 = o0mmVar.n0o();
        n0Var.om(on0VarN0o4 != null ? on0VarN0o4.on : "");
        n0Var.m0m(o0mmVar.nnm());
        n0Var.m0m(o0mmVar.no());
        n0Var.o0(o0mmVar.om00());
        mm0 mm0VarOmmm = o0mmVar.ommm();
        if (mm0VarOmmm != null) {
            n0Var.on(mm0VarOmmm.m());
            n0Var.m0(mm0VarOmmm.om());
            if (o0mmVar.omm0()) {
                n0Var.nm(mm0VarOmmm.oo());
            } else {
                n0Var.nm(mm0VarOmmm.o0());
            }
            n0Var.mo(mm0VarOmmm.o());
            o0mmVar.onn();
        }
        n0Var.o(o0mmVar.omnn());
        n0Var.nmo(o0mmVar.oo0n());
        n0Var.nmm(o0mmVar.on0o());
        n0Var.nm(o0mmVar.onno());
        n0Var.omm(o0mmVar.onnm());
        if (on0VarN0o4 != null) {
            if (on0VarN0o4.oo0() > 0) {
                n0Var.on0(on0VarN0o4.ooo());
            }
            n0Var.ono(on0VarN0o4.oom());
            n0Var.onn(on0VarN0o4.om0());
            n0Var.mon(on0VarN0o4.getOriginRequestId());
        }
        n0Var.nnn(o0mmVar.o0oo());
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, com.thinkup.core.o0.n0 n0Var2) {
        if (n0Var == null || n0Var2 == null) {
            return;
        }
        if (n0Var2.o0oo() == Integer.parseInt("1")) {
            n0Var.ooo("1");
        } else {
            n0Var.ooo("0");
        }
        n0Var.o0o0(n0Var2.nno());
        n0Var.m0n(n0Var2.o00m());
        n0Var.m0o(n0Var2.o0no());
        n0Var.mom(String.valueOf(n0Var2.o0oo()));
        n0Var.o00(n0Var2.nmo());
        n0Var.o0o(n0Var2.nm0());
        n0Var.mo(n0Var2.mnm());
        n0Var.mm(n0Var2.mnn());
        n0Var.n(n0Var2.non());
        n0Var.o(n0Var2.nmm());
        n0Var.o0(n0Var2.nmn());
        n0Var.on(n0Var2.m0o());
        n0Var.m0(n0Var2.m0m());
        n0Var.m00(n0Var2.omn());
        JSONObject jSONObjectOonn = n0Var2.oonn();
        if (jSONObjectOonn != null) {
            n0Var.m(jSONObjectOonn);
        }
        n0Var.o000(n0Var2.o00());
        if (com.thinkup.core.common.oon.o().o(n0Var.oomm())) {
            n0Var.om(2);
        } else {
            n0Var.om(1);
        }
        n0Var.mmn(n0Var2.omn0());
        n0Var.nnm(n0Var2.m0o0());
    }

    private static void o(com.thinkup.core.common.on.n0 n0Var, oo00 oo00Var) {
        if (n0Var != null) {
            n0Var.on(oo00Var.oo());
            n0Var.m0(oo00Var.om());
        }
    }

    public static void o(Context context, com.thinkup.core.common.on.n0 n0Var) throws NumberFormatException {
        System.currentTimeMillis();
        int i = Integer.parseInt(n0Var.oon0());
        int[] iArrO = com.thinkup.core.o.o.o(context).o(Integer.parseInt(n0Var.oon0()));
        int i2 = iArrO[0];
        int i3 = iArrO[1];
        o00o o00oVarO = com.thinkup.core.o.o.o(context).o(n0Var.oomm(), i);
        n0Var.nn(i2 + 1);
        n0Var.o00(i3 + 1);
        n0Var.o0o((o00oVarO != null ? o00oVarO.n : 0) + 1);
        n0Var.o0m((o00oVarO != null ? o00oVarO.o0 : 0) + 1);
        System.currentTimeMillis();
    }

    private static void o(com.thinkup.core.common.on.n0 n0Var, o0mm o0mmVar) {
        mm0 mm0VarOmmm = o0mmVar.ommm();
        if (mm0VarOmmm == null) {
            return;
        }
        n0Var.on(mm0VarOmmm.m());
        n0Var.m0(mm0VarOmmm.om());
        if (o0mmVar.omm0()) {
            n0Var.nm(mm0VarOmmm.oo());
        } else {
            n0Var.nm(mm0VarOmmm.o0());
        }
        n0Var.mo(mm0VarOmmm.o());
        o0mmVar.onn();
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var) {
        if (n0Var != null) {
            n0Var.mm(AudioStats.AUDIO_AMPLITUDE_NONE);
            n0Var.om(AudioStats.AUDIO_AMPLITUDE_NONE);
            n0Var.on(AudioStats.AUDIO_AMPLITUDE_NONE);
            n0Var.m0(AudioStats.AUDIO_AMPLITUDE_NONE);
        }
    }
}
