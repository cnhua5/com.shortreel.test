package com.thinkup.core.o0;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUCustomAdapterConfig;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.mm0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.omo;
import com.thinkup.core.o0.n0;
import com.thinkup.network.kwai.KwaiTUInitManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ooo {
    private static final String[] o = {"unit_id", "unitid", "slot_id", "placement_id", "zone_id", "ad_place_id", "position_id", "pos_id", "placement_name", "spot_id", "ad_tag", "ad_id", "plid", "space_id", "location", KwaiTUInitManager.TAG_ID_KEY, "adslot_id", TUAdConst.NETWORK_REQUEST_PARAMS_KEY.INSTANCE_ID, "pid"};

    public static List<o0mm> m(n0 n0Var) throws JSONException {
        List<o0mm> listO = o(n0Var, n0Var.o0nm(), 0, 1);
        listO.addAll(o(n0Var, n0Var.o0nn(), 4, 6));
        Collections.sort(listO);
        return listO;
    }

    public static List<o0mm> n(n0 n0Var) {
        return o(n0Var, n0Var.mo0(), 8, 10);
    }

    private static String o(String str, o0mm o0mmVar) {
        int iOom;
        try {
            iOom = o0mmVar.oom();
        } catch (Throwable unused) {
        }
        if (iOom != 3 && iOom != 7 && o0mmVar.n0() != 35) {
            Map<String, Object> mapO0o = o0mmVar.o0o();
            for (String str2 : o) {
                String strO = com.thinkup.core.common.ooo.o0o.o(mapO0o, str2, "");
                if (!TextUtils.isEmpty(strO)) {
                    return strO;
                }
            }
            return "";
        }
        return str;
    }

    public static List<o0mm> o0(n0 n0Var) {
        return o(n0Var, n0Var.onmn(), 2, 12);
    }

    public static List<o0mm> oo(n0 n0Var) {
        return o(n0Var, n0Var.onn0(), 1, 13);
    }

    public static void o(n0 n0Var, Map<String, o0mm> map, List<o0mm> list) {
        o(n0Var, map, list, n0Var.o0nm(), 0, 1);
        o(n0Var, map, list, n0Var.o0nn(), 0, 6);
        o(n0Var, map, list, n0Var.oo00(), 1, 3);
        o(n0Var, map, list, n0Var.n0n(), 3, 4);
        o(n0Var, map, list, n0Var.oo0o(), 2, 2);
        o(n0Var, map, list, n0Var.n0o(), 5, 7);
        o(n0Var, map, list, n0Var.mmo(), 6, 11);
        o(n0Var, map, list, n0Var.ooon(), 7, 8);
        o(n0Var, map, list, n0Var.oom0(), 3, 5);
        o(n0Var, map, list, n0Var.mo0(), 8, 10);
        o(n0Var, map, list, n0Var.onmn(), 2, 12);
        o(n0Var, map, list, n0Var.onn0(), 1, 13);
    }

    private static void o(n0 n0Var, Map<String, o0mm> map, List<o0mm> list, JSONArray jSONArray, int i, int i2) {
        try {
            com.thinkup.core.common.on.nn nnVarOmnm = n0Var.omnm();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    o0mm o0mmVarO = o(i2, i, jSONObjectOptJSONObject, n0Var);
                    map.put(o0mmVarO.onn(), o0mmVarO);
                    if (o0mmVarO.n0() == 35) {
                        list.add(o0mmVarO);
                    }
                    o(n0Var, o0mmVarO);
                    if (nnVarOmnm != null && o0mmVarO.n0() == 2) {
                        if (i == 0) {
                            nnVarOmnm.o = true;
                        }
                        if (i == 1) {
                            nnVarOmnm.m = true;
                        }
                    }
                    if (n0Var.onom() == null && o0mmVarO.oo0() && o0mmVarO.omom() == 1) {
                        n0Var.o(Boolean.TRUE);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void o(n0 n0Var, o0mm o0mmVar) {
        if (o0mmVar.o0mn() > AudioStats.AUDIO_AMPLITUDE_NONE || n0Var == null) {
            return;
        }
        double dOomn = n0Var.oomn();
        if (dOomn > AudioStats.AUDIO_AMPLITUDE_NONE) {
            o0mmVar.o0(dOomn);
        }
    }

    public static List<o0mm> o(n0 n0Var) {
        List<o0mm> listO = o(n0Var, n0Var.oo00(), 1, 3);
        List<o0mm> listO2 = o(n0Var, n0Var.n0n(), 3, 4);
        List<o0mm> listO3 = o(n0Var, n0Var.oo0o(), 2, 2);
        List<o0mm> listO4 = o(n0Var, n0Var.n0o(), 5, 7);
        List<o0mm> listO5 = o(n0Var, n0Var.mmo(), 6, 11);
        List<o0mm> listO6 = o(n0Var, n0Var.ooon(), 7, 8);
        List<o0mm> listO7 = o(n0Var, n0Var.oom0(), 3, 5);
        listO.addAll(listO2);
        listO.addAll(listO3);
        listO.addAll(listO4);
        listO.addAll(listO5);
        listO.addAll(listO6);
        listO.addAll(listO7);
        return listO;
    }

    public static List<o0mm> o(n0 n0Var, JSONArray jSONArray) {
        return o(n0Var, jSONArray, 3, 4);
    }

    private static List<o0mm> o(n0 n0Var, JSONArray jSONArray, int i, int i2) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                if (jSONObject != null) {
                    o0mm o0mmVarO = o(i2, i, jSONObject, n0Var);
                    o(n0Var, o0mmVarO);
                    arrayList.add(o0mmVarO);
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    private static o0mm o(int i, int i2, JSONObject jSONObject, n0 n0Var) {
        long j;
        omo omoVarO;
        TUCustomAdapterConfig tUCustomAdapterConfigM;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        int i3 = (i2 == 0 || i2 == 4 || i2 == 8) ? 0 : 1;
        o0mm o0mmVar = new o0mm(i);
        o0mmVar.m0(i2);
        o0mmVar.on(i3);
        if (jSONObject.isNull(com.thinkup.core.common.mn.onm)) {
            o0mmVar.n("");
        } else {
            o0mmVar.n(jSONObject.optString(com.thinkup.core.common.mn.onm));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.omn)) {
            o0mmVar.oo(-1);
        } else {
            o0mmVar.oo(jSONObject.optInt(com.thinkup.core.common.mn.omn));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.on0)) {
            o0mmVar.om(-1);
        } else {
            o0mmVar.om(jSONObject.optInt(com.thinkup.core.common.mn.on0));
        }
        if (jSONObject.isNull("nw_firm_id")) {
            o0mmVar.o0(-1);
        } else {
            o0mmVar.o0(jSONObject.optInt("nw_firm_id"));
        }
        if (jSONObject.isNull("content")) {
            o0mmVar.m("");
            o0mmVar.o(new HashMap());
        } else {
            String strOptString = jSONObject.optString("content");
            Map<String, Object> mapN = com.thinkup.core.common.ooo.o0o.n(strOptString);
            if (o0mmVar.n0() == 22 && com.thinkup.core.common.ooo.o0o.o(mapN, "unit_type", 0) == 1) {
                mapN.put("render_type", 1);
            }
            o0mmVar.m(strOptString);
            o0mmVar.o(mapN);
            o0mmVar.mm(o(n0Var.mo(), o0mmVar));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.omm)) {
            o0mmVar.o("");
        } else {
            o0mmVar.o(jSONObject.optString(com.thinkup.core.common.mn.omm));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.onn)) {
            o0mmVar.o0("unknown");
        } else {
            o0mmVar.o0(jSONObject.optString(com.thinkup.core.common.mn.onn));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.om0)) {
            o0mmVar.on(0L);
        } else {
            o0mmVar.on(jSONObject.optInt(com.thinkup.core.common.mn.om0));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.oom)) {
            o0mmVar.m0(0L);
        } else {
            o0mmVar.m0(jSONObject.optInt(com.thinkup.core.common.mn.oom));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.oon)) {
            o0mmVar.mn(1);
        } else {
            o0mmVar.mn(jSONObject.optInt(com.thinkup.core.common.mn.oon));
        }
        if (jSONObject.isNull("pacing")) {
            o0mmVar.mo(-1L);
        } else {
            o0mmVar.mo(jSONObject.optLong("pacing"));
        }
        if (jSONObject.isNull("unit_id")) {
            o0mmVar.oo("");
        } else {
            o0mmVar.oo(jSONObject.optString("unit_id"));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.m0m)) {
            o0mmVar.m(AudioStats.AUDIO_AMPLITUDE_NONE);
        } else {
            o0mmVar.m(jSONObject.optDouble(com.thinkup.core.common.mn.m0m, AudioStats.AUDIO_AMPLITUDE_NONE));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.m0n)) {
            o0mmVar.mm(2000L);
        } else {
            o0mmVar.mm(jSONObject.optInt(com.thinkup.core.common.mn.m0n));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.moo)) {
            o0mmVar.om("");
        } else {
            o0mmVar.om(jSONObject.optString(com.thinkup.core.common.mn.moo));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.mom)) {
            o0mmVar.n0(0);
        } else {
            o0mmVar.n0(jSONObject.optInt(com.thinkup.core.common.mn.mom));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.mon)) {
            o0mmVar.no(3000);
        } else {
            o0mmVar.no(jSONObject.optInt(com.thinkup.core.common.mn.mon));
        }
        if (jSONObject.isNull("payload")) {
            o0mmVar.on("");
        } else {
            o0mmVar.on(jSONObject.optString("payload"));
        }
        if (jSONObject.isNull("error")) {
            o0mmVar.m0("");
        } else {
            o0mmVar.m0(jSONObject.optString("error"));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.mm0)) {
            o0mmVar.mn(1800000L);
        } else {
            o0mmVar.mn(jSONObject.optLong(com.thinkup.core.common.mn.mm0));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.mmo)) {
            o0mmVar.n0(-1L);
        } else {
            o0mmVar.n0(jSONObject.optLong(com.thinkup.core.common.mn.mmo));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.mmm)) {
            o0mmVar.om(1800000L);
        } else {
            o0mmVar.om(jSONObject.optLong(com.thinkup.core.common.mn.mmm));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.o00o)) {
            o0mmVar.mm(i3 ^ 1);
        } else {
            o0mmVar.mm(jSONObject.optInt(com.thinkup.core.common.mn.o00o));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.mmn)) {
            o0mmVar.nm(1);
        } else {
            o0mmVar.nm(jSONObject.optInt(com.thinkup.core.common.mn.mmn));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.mn0)) {
            o0mmVar.nn(1);
        } else {
            o0mmVar.nn(jSONObject.optInt(com.thinkup.core.common.mn.mn0));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.mno)) {
            o0mmVar.o00(-1);
        } else {
            o0mmVar.o00(jSONObject.optInt(com.thinkup.core.common.mn.mno));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.mnm)) {
            o0mmVar.mo("publisher_defined");
        } else {
            o0mmVar.mo(jSONObject.optString(com.thinkup.core.common.mn.mnm));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.mnn)) {
            j = 0;
            o0mmVar.no(0L);
        } else {
            j = 0;
            o0mmVar.no(jSONObject.optLong(com.thinkup.core.common.mn.mnn));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.n00)) {
            o0mmVar.nm(j);
        } else {
            o0mmVar.nm(jSONObject.optLong(com.thinkup.core.common.mn.n00));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.n0o)) {
            o0mmVar.n(AudioStats.AUDIO_AMPLITUDE_NONE);
        } else {
            o0mmVar.n(jSONObject.optDouble(com.thinkup.core.common.mn.n0o, AudioStats.AUDIO_AMPLITUDE_NONE));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.n0m)) {
            o0mmVar.o0o(1);
        } else {
            o0mmVar.o0o(jSONObject.optInt(com.thinkup.core.common.mn.n0m));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.n0n)) {
            o0mmVar.o0m(1);
        } else {
            o0mmVar.o0m(jSONObject.optInt(com.thinkup.core.common.mn.n0n));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.no0)) {
            o0mmVar.o0n(2);
        } else {
            o0mmVar.o0n(jSONObject.optInt(com.thinkup.core.common.mn.no0));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.noo)) {
            o0mmVar.mo(1);
        } else {
            o0mmVar.mo(jSONObject.optInt(com.thinkup.core.common.mn.noo));
        }
        if (jSONObject.isNull("s2s_sw")) {
            o0mmVar.oo0(2);
        } else {
            o0mmVar.oo0(jSONObject.optInt("s2s_sw"));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.nom)) {
            o0mmVar.oom(2);
        } else {
            o0mmVar.oom(jSONObject.optInt(com.thinkup.core.common.mn.nom));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.non)) {
            o0mmVar.ooo(0);
        } else {
            o0mmVar.ooo(jSONObject.optInt(com.thinkup.core.common.mn.non));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.nmo)) {
            o0mmVar.oon(1);
        } else {
            o0mmVar.oon(jSONObject.optInt(com.thinkup.core.common.mn.nmo));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.nn0)) {
            o0mmVar.mn("");
        } else {
            o0mmVar.mn(jSONObject.optString(com.thinkup.core.common.mn.nn0));
        }
        if (i2 == 7) {
            com.thinkup.core.common.oo.n.o(com.thinkup.core.common.n.o0n.m().on()).o(o0mmVar.onn(), o0mmVar.nn0());
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.nmm)) {
            o0mmVar.om0(2);
        } else {
            o0mmVar.om0(jSONObject.optInt(com.thinkup.core.common.mn.nmm));
        }
        if (jSONObject.isNull("ad_type")) {
            o0mmVar.omo(-1);
        } else {
            o0mmVar.omo(jSONObject.optInt("ad_type", -1));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.nno)) {
            o0mmVar.omm(-1);
        } else {
            o0mmVar.omm(jSONObject.optInt(com.thinkup.core.common.mn.nno, -1));
        }
        if (o0mmVar.oom() == 2 && o0mmVar.n0() == 22) {
            o0mmVar.o(TUAdConst.CURRENCY.RMB_CENT);
        } else {
            o0mmVar.o(TUAdConst.CURRENCY.USD);
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.nnm)) {
            o0mmVar.m0o(0);
        } else {
            o0mmVar.m0o(jSONObject.optInt(com.thinkup.core.common.mn.nnm, 0));
        }
        if (jSONObject.isNull("bid_floor")) {
            o0mmVar.o0(AudioStats.AUDIO_AMPLITUDE_NONE);
        } else {
            o0mmVar.o0(jSONObject.optDouble("bid_floor", AudioStats.AUDIO_AMPLITUDE_NONE));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.o00n)) {
            o0mmVar.m0m(-1);
        } else {
            o0mmVar.m0m(jSONObject.optInt(com.thinkup.core.common.mn.o00n, -1));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.o0o0)) {
            o0mmVar.oo(o0mmVar.m0n());
        } else {
            o0mmVar.oo(jSONObject.optDouble(com.thinkup.core.common.mn.o0o0, o0mmVar.m0n()));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.o0oo)) {
            o0mmVar.no(mo.mm.m);
        } else {
            o0mmVar.no(jSONObject.optString(com.thinkup.core.common.mn.o0oo, mo.mm.m));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.o0om)) {
            o0mmVar.m0n(2);
        } else {
            o0mmVar.m0n(jSONObject.optInt(com.thinkup.core.common.mn.o0om, 2));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.o0on)) {
            o0mmVar.mom(1);
        } else {
            o0mmVar.mom(jSONObject.optInt(com.thinkup.core.common.mn.o0on));
        }
        if (jSONObject.isNull(com.thinkup.core.common.mn.o0m0)) {
            o0mmVar.mon(2);
        } else {
            o0mmVar.mon(jSONObject.optInt(com.thinkup.core.common.mn.o0m0, 2));
        }
        if (!jSONObject.has(com.thinkup.core.common.mn.o0mo)) {
            o0mmVar.nm("TopOn");
        } else {
            o0mmVar.nm(jSONObject.optString(com.thinkup.core.common.mn.o0mo));
        }
        o0mmVar.o00(jSONObject.optLong(com.thinkup.core.common.mn.o0mm, 15000L));
        int[] iArr = null;
        if (!jSONObject.isNull(n0.o.o0om) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(n0.o.o0om)) != null && jSONArrayOptJSONArray.length() > 0) {
            try {
                iArr = new int[jSONArrayOptJSONArray.length()];
                for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                    iArr[i4] = jSONArrayOptJSONArray.getInt(i4);
                }
            } catch (Exception unused) {
            }
        }
        o0mmVar.o(iArr);
        o0mmVar.mm0(jSONObject.optInt(com.thinkup.core.common.mn.o0mn, 1));
        o0mmVar.mmo(jSONObject.optInt(com.thinkup.core.common.mn.o0n0, 1));
        if (!jSONObject.isNull(com.thinkup.core.common.mn.o0no)) {
            o0mmVar.o(jSONObject.optJSONArray(com.thinkup.core.common.mn.o0no));
        }
        if (!jSONObject.isNull(com.thinkup.core.common.mn.o0nm)) {
            o0mmVar.mmm(jSONObject.optInt(com.thinkup.core.common.mn.o0nm));
        }
        if (!jSONObject.isNull("ad_s_reqf_mode")) {
            o0mmVar.mmn(jSONObject.optInt("ad_s_reqf_mode"));
        }
        o0mmVar.mno(jSONObject.optInt("unit_type", 0));
        o0mmVar.mnm(jSONObject.optInt(com.thinkup.core.common.mn.oo0o, 0));
        o0mmVar.mn0(jSONObject.optInt("network_id"));
        o0mmVar.mnn(jSONObject.optInt(com.thinkup.core.common.mn.oo0n, 2));
        o0mmVar.m0(jSONObject.optDouble(com.thinkup.core.common.mn.oon0, AudioStats.AUDIO_AMPLITUDE_NONE));
        o0mmVar.on(jSONObject.optDouble(com.thinkup.core.common.mn.oono, AudioStats.AUDIO_AMPLITUDE_NONE));
        o0mmVar.o(jSONObject.optJSONObject(com.thinkup.core.common.mn.oonm));
        o0mmVar.n00(jSONObject.optInt(com.thinkup.core.common.mn.oonn));
        o0mmVar.n0o(jSONObject.optInt(com.thinkup.core.common.mn.om00, 1));
        mm0 mm0VarOn0o = n0Var.on0o();
        if (mm0VarOn0o != null) {
            mm0 mm0Var = new mm0();
            mm0Var.m(mm0VarOn0o.oo());
            mm0Var.o(mm0VarOn0o.o0());
            mm0Var.o(mm0VarOn0o.o());
            String strOptString2 = jSONObject.optString(com.thinkup.core.common.mn.om0o);
            if (!TextUtils.isEmpty(strOptString2)) {
                mm0Var.m(strOptString2);
            }
            String strOptString3 = jSONObject.optString(com.thinkup.core.common.mn.om0m);
            if (!TextUtils.isEmpty(strOptString3)) {
                mm0Var.o0(strOptString3);
            }
            o0mmVar.o(mm0Var);
        }
        o0mmVar.o(jSONObject.optDouble(com.thinkup.core.common.mn.om0n, AudioStats.AUDIO_AMPLITUDE_NONE));
        o0mmVar.n0m(jSONObject.optInt(com.thinkup.core.common.mn.omo0, 2));
        o0mmVar.n0n(jSONObject.optInt(com.thinkup.core.common.mn.omoo, 1));
        o0mmVar.o0o(jSONObject.optLong(com.thinkup.core.common.mn.omom, 500L));
        String strOptString4 = jSONObject.optString(com.thinkup.core.common.mn.omon);
        if (!TextUtils.isEmpty(strOptString4)) {
            try {
                omoVarO = omo.o(strOptString4);
            } catch (Throwable unused2) {
            }
        } else {
            omoVarO = o0mmVar.n0() == 2 ? omo.o() : null;
        }
        o0mmVar.o(omoVarO);
        o0mmVar.no0(jSONObject.optInt(com.thinkup.core.common.mn.omm0, 0));
        o0mmVar.o0m(jSONObject.optLong(com.thinkup.core.common.mn.ommo, 0L));
        o0mmVar.noo(n0Var.o0oo());
        JSONObject jSONObjectM00m = n0Var.m00m();
        if (jSONObjectM00m != null && (jSONObjectOptJSONObject = jSONObjectM00m.optJSONObject(String.valueOf(o0mmVar.n0()))) != null) {
            o0mmVar.nom(jSONObjectOptJSONObject.optInt(com.thinkup.core.common.mn.ommm, 2));
            o0mmVar.nn(jSONObjectOptJSONObject.optString(com.thinkup.core.common.mn.ommn, ""));
            o0mmVar.om(jSONObjectOptJSONObject.optJSONArray(com.thinkup.core.common.mn.omn0));
            o0mmVar.m(jSONObjectOptJSONObject.optJSONArray(com.thinkup.core.common.mn.omno));
            o0mmVar.n(jSONObjectOptJSONObject.optJSONArray(com.thinkup.core.common.mn.omnm));
            o0mmVar.non(jSONObjectOptJSONObject.optInt(com.thinkup.core.common.mn.onmm, 2));
            o0mmVar.o0(jSONObjectOptJSONObject.optJSONArray(com.thinkup.core.common.mn.onmn));
            o0mmVar.oo(jSONObjectOptJSONObject.optJSONArray(com.thinkup.core.common.mn.onn0));
        }
        o0mmVar.nm0(jSONObject.optInt(com.thinkup.core.common.mn.omnn));
        o0mmVar.o0n(jSONObject.optLong(com.thinkup.core.common.mn.on00));
        o0mmVar.oo0(jSONObject.optLong(com.thinkup.core.common.mn.on0o));
        o0mmVar.mo(jSONObject.optDouble(com.thinkup.core.common.mn.on0m, AudioStats.AUDIO_AMPLITUDE_NONE));
        o0mmVar.omn(jSONObject.optInt(com.thinkup.core.common.mn.on0n, 2));
        o0mmVar.on0(jSONObject.optInt(com.thinkup.core.common.mn.ono0, 2));
        o0mmVar.ono(jSONObject.optInt(com.thinkup.core.common.mn.onoo, 0));
        JSONObject jSONObjectM0on = n0Var.m0on();
        if (jSONObjectM0on != null) {
            o0mmVar.n0(jSONObjectM0on.optString(com.thinkup.core.common.mn.onom, ""));
        }
        o0mmVar.onm(jSONObject.optInt(com.thinkup.core.common.mn.onon, 2));
        o0mmVar.nmo(jSONObject.optInt(com.thinkup.core.common.mn.onm0, 1));
        o0mmVar.onn(jSONObject.optInt(com.thinkup.core.common.mn.onmo, 2));
        TUAdRequest tUAdRequest = n0Var.mo;
        if (tUAdRequest != null) {
            o0mmVar.o(tUAdRequest);
        }
        o0mmVar.o(com.thinkup.core.common.on.mm.o(jSONObject.optJSONObject(com.thinkup.core.common.mn.onno)));
        o0mmVar.m(jSONObject.optInt(com.thinkup.core.common.mn.onnm, 2));
        o0mmVar.o(jSONObject.optInt(com.thinkup.core.common.mn.onnn, 2));
        o0mmVar.o0(jSONObject.optLong(com.thinkup.core.common.mn.m000, 0L));
        o0mmVar.n(jSONObject.optInt(com.thinkup.core.common.mn.m00o, 2));
        if (o0mmVar.n0() >= 100000 && (tUCustomAdapterConfigM = com.thinkup.core.common.n.o0n.m().m(o0mmVar.o0m())) != null) {
            o0mmVar.mo(tUCustomAdapterConfigM.isRealTimeBidSwitch() ? 2 : 1);
            o0mmVar.on(tUCustomAdapterConfigM.getAdCacheTime());
            if (tUCustomAdapterConfigM.getLossNoticePostion() > 0) {
                o0mmVar.m0m(tUCustomAdapterConfigM.getLossNoticePostion());
            }
        }
        return o0mmVar;
    }

    private static void o(Map<String, Object> map, int i) {
        if (map != null && i == 22 && com.thinkup.core.common.ooo.o0o.o(map, "unit_type", 0) == 1) {
            map.put("render_type", 1);
        }
    }
}
