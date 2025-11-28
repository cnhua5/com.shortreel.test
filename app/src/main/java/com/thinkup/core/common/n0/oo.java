package com.thinkup.core.common.n0;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.api.TUUserDeviceInfo;
import com.thinkup.core.common.on.o0no;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class oo {
    public static final String m = "os_vn";
    public static final String m0 = "model";
    public static final String m00 = "mini_sdk";
    public static final String m000 = "bil_deny";
    public static final String m00m = "accessibility_status";
    public static final String m00n = "volume_status";
    public static final String m00o = "app_info";
    public static final String m0m = "device_set";
    public static final String m0n = "gdpr_cs";
    public static final String m0o = "ms_type";
    public static final String m0o0 = "build_info";
    public static final String m0om = "sys_ua";
    public static final String m0on = "sp_nw";
    public static final String m0oo = "properties_info";
    public static final String mm = "network_type";
    public static final String mm0 = "is_ofm";
    public static final String mmm = "api_ver";
    public static final String mmn = "custom";
    public static final String mmo = "app_id";
    public static final String mn = "mnc";
    public static final String mn0 = "data";
    public static final String mnm = "ofl";
    public static final String mnn = "tcp_rate";
    public static final String mno = "tcp_tk_da_type";
    public static final String mo = "screen";
    public static final String mo0 = "abtest_id";
    public static final String mom = "days_from_first_init";
    public static final String mon = "cs_cl";
    public static final String moo = "first_init_time";
    public static final String n = "os_vc";
    public static final String n0 = "mcc";
    public static final String n00 = "p";
    public static final String n0m = "sign";
    public static final String n0n = "common";
    public static final String n0o = "p2";
    public static final String nm = "timezone";
    public static final String nm0 = "sp_http";
    public static final String nmm = "is_test";
    public static final String nmn = "user_num";
    public static final String nmo = "os_fw";
    public static final String nn = "sdk_ver";
    public static final String nn0 = "cp_device_id";
    public static int nnm = -1;
    public static int nnn = -1;
    public static final String nno = "cp_pl_id";
    public static final String no = "language";
    public static final int no0 = 1;
    public static final int nom = 3;
    public static final String non = "area_type";
    public static final int noo = 2;
    public static final String o = "platform";
    public static final String o0 = "package_name";
    public static final String o00 = "gp_ver";
    public static final String o000 = "al_it_apil";
    public static final String o00m = "cached";
    public static final String o00n = "cached";
    public static final String o00o = "wx_data";
    public static final String o0m = "ua";
    public static final String o0m0 = "amazon_id";
    public static final String o0mm = "t_mem";
    public static final String o0mn = "c_num";
    public static final String o0mo = "amazon_lat";
    public static final String o0n = "orient";
    public static final String o0n0 = "t_store";
    public static final String o0nm = "u_a";
    public static final String o0nn = "b_p";
    public static final String o0no = "s_c";
    public static final String o0o = "nw_ver";
    public static final String o0o0 = "n_cache";
    public static final String o0om = "value_d";
    public static final String o0on = "pl_type";
    public static final String o0oo = "get_1st_rl";
    public static final String om = "app_vc";
    public static final String om0 = "channel";
    public static final String om00 = "bld_type";
    public static final String om0m = "bld_user";
    public static final String om0n = "bld_radio";
    public static final String om0o = "bld_tags";
    public static final String omm = "upid";
    public static final String omm0 = "bld_incremental";
    public static final String ommm = "bld_display";
    public static final String ommn = "bld_version_codes";
    public static final String ommo = "bld_serial";
    public static final String omn = "ps_id";
    public static final String omn0 = "bld_board";
    public static final String omnm = "pm";
    public static final String omnn = "is_s";
    public static final String omno = "ps";
    public static final String omo = "sub_channel";
    public static final String omo0 = "bld_bootloader";
    public static final String omom = "bld_host";
    public static final String omon = "bld_codename";
    public static final String omoo = "bld_hardware";
    public static final String on = "brand";
    public static final String on0 = "it_src";
    public static final String on00 = "m_data";
    public static final String on0m = "pil_s_fu";
    public static final String on0n = "al_it_apil_t";
    public static final String on0o = "sdk_ext";
    public static final String onm = "lon";
    public static final String onm0 = "wf";
    public static final String onmm = "channel_from";
    public static final String onmn = "is_fdevice";
    public static final String onmo = "u_t";
    public static final String onn = "inst_wx";
    public static final String onn0 = "d_r_ls";
    public static final String onnm = "device_minor_data_deny";
    public static final String onnn = "ail_deny";
    public static final String onno = "sensor_deny";
    public static final String ono = "lat";
    public static final String ono0 = "demand_ids";
    public static final String onom = "session_id";
    public static final String onon = "debug_key";
    public static final String onoo = "pl_id";
    public static final String oo = "app_vn";
    public static final String oo0 = "system";
    public static final String oo00 = "d_s";
    public static final String oo0m = "a_cl";
    public static final String oo0n = "http_type";
    public static final String oo0o = "s_d";
    public static final String oom = "android_id";
    public static final String oom0 = "isroot";
    public static final String oomm = "is_sim";
    public static final String oomn = "is_mul";
    public static final String oomo = "isagent";
    public static final String oon = "gaid";
    public static final String oon0 = "is_vpn";
    public static final String oonm = "battery";
    public static final String oonn = "http_able";
    public static final String oono = "is_charge";
    public static final String ooo = "oaid";
    public static final String ooo0 = "ip_v4";
    public static final String ooom = "test_mode";
    public static final String ooon = "cpu";
    public static final String oooo = "ip_v6";

    public static JSONObject m(int i) {
        return m(i, null);
    }

    public static JSONObject o(int i) {
        return o(i, (List<String>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0044  */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.thinkup.core.common.n.o0m] */
    /* JADX WARN: Type inference failed for: r2v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject m(int r10, java.util.List<java.lang.String> r11) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n0.oo.m(int, java.util.List):org.json.JSONObject");
    }

    public static JSONObject o(int i, List<String> list) throws JSONException {
        JSONObject jSONObjectOmoo;
        com.thinkup.core.common.ooo.no.o0n(com.thinkup.core.common.n.o0n.m().on());
        JSONObject jSONObject = new JSONObject();
        Context contextOn = com.thinkup.core.common.n.o0n.m().on();
        try {
            jSONObject.put("cpu", com.thinkup.core.common.ooo.no.o0o());
            jSONObject.put("platform", 1);
            jSONObject.put("os_vn", com.thinkup.core.common.ooo.no.oo());
            jSONObject.put("os_vc", com.thinkup.core.common.ooo.no.o0());
            jSONObject.put("package_name", com.thinkup.core.common.ooo.no.no(contextOn));
            jSONObject.put("app_vn", com.thinkup.core.common.ooo.no.mo(contextOn));
            jSONObject.put("app_vc", com.thinkup.core.common.ooo.no.m0(contextOn));
            jSONObject.put("brand", com.thinkup.core.common.ooo.no.m());
            jSONObject.put("model", com.thinkup.core.common.ooo.no.o());
            jSONObject.put("screen", com.thinkup.core.common.ooo.no.n0(contextOn));
            jSONObject.put("network_type", com.thinkup.core.common.ooo.no.nn(contextOn));
            jSONObject.put("mnc", com.thinkup.core.common.ooo.no.n(contextOn));
            jSONObject.put("mcc", com.thinkup.core.common.ooo.no.m(contextOn));
            jSONObject.put("language", com.thinkup.core.common.ooo.no.oo(contextOn));
            jSONObject.put("timezone", com.thinkup.core.common.ooo.no.n());
            jSONObject.put("sdk_ver", com.thinkup.core.common.ooo.o00.o());
            jSONObject.put("gp_ver", com.thinkup.core.common.ooo.no.o00(contextOn));
            jSONObject.put("ua", com.thinkup.core.common.ooo.no.m0());
            jSONObject.put("orient", com.thinkup.core.common.ooo.no.om(contextOn));
            jSONObject.put("system", 1);
            if (!TextUtils.isEmpty(com.thinkup.core.common.n.o0n.m().nm())) {
                jSONObject.put("channel", com.thinkup.core.common.n.o0n.m().nm());
            }
            if (!TextUtils.isEmpty(com.thinkup.core.common.n.o0n.m().nn())) {
                jSONObject.put("sub_channel", com.thinkup.core.common.n.o0n.m().nn());
            }
            String strMon = "";
            jSONObject.put("upid", com.thinkup.core.common.n.oom.o(contextOn).m() ? com.thinkup.core.common.n.o0n.m().on0() : "");
            jSONObject.put("ps_id", com.thinkup.core.common.n.o0n.m().o0m());
            com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(contextOn).m(com.thinkup.core.common.n.o0n.m().o00());
            if (mVarM != null) {
                if (!TextUtils.isEmpty(mVarM.mon())) {
                    strMon = mVarM.mon();
                }
                jSONObject.put(mo0, strMon);
            }
            jSONObject.put(moo, com.thinkup.core.common.n.o0n.m().m0());
            jSONObject.put(mom, com.thinkup.core.common.n.o0n.m().mo());
            StringBuilder sb = new StringBuilder();
            sb.append(com.thinkup.core.common.n.o0n.m().oo());
            sb.append(com.thinkup.core.common.n.oom.o(contextOn).o());
            jSONObject.put(m0n, sb.toString());
            jSONObject.put(mon, "300000001");
            if (com.thinkup.core.common.n.o0n.m().mm() == 1) {
                jSONObject.put(mm0, 1);
            }
            jSONObject.put(m0on, 1);
            jSONObject.put(nm0, com.thinkup.core.common.n.o0n.m().moo() ? com.thinkup.core.common.n.o0n.m().mom() ? "1" : "3" : com.thinkup.core.common.n.o0n.m().mom() ? "2" : "4");
            com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
            if (o0mVarN != null) {
                o0mVarN.fillRequestDeviceData(jSONObject, i);
            }
            String strMn = com.thinkup.core.common.ooo.no.mn();
            if (!TextUtils.isEmpty(strMn)) {
                jSONObject.put(nmo, Integer.parseInt(strMn));
            }
            if ((i & 4) == 4) {
                try {
                    com.thinkup.core.o0.m mVarM2 = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
                    if (mVarM2 != null && (jSONObjectOmoo = mVarM2.omoo()) != null) {
                        jSONObject.put("a_c", jSONObjectOmoo);
                    }
                } catch (Exception unused) {
                }
            }
            if ((i & 16) == 16) {
                List<com.thinkup.core.common.m.n> listO0 = com.thinkup.core.common.m.m.o().o0();
                if (listO0.size() > 0) {
                    for (int i2 = 0; i2 < listO0.size(); i2++) {
                        com.thinkup.core.common.m.n nVar = listO0.get(i2);
                        if (nVar != null && !TextUtils.isEmpty(nVar.om()) && !TextUtils.isEmpty(nVar.o0())) {
                            jSONObject.put(nVar.om(), nVar.o0());
                        }
                    }
                }
            }
            if ((i & 64) == 64) {
                jSONObject.put("isroot", com.thinkup.core.common.ooo.no.o0m());
                jSONObject.put("isagent", com.thinkup.core.common.ooo.no.oom(contextOn));
                jSONObject.put(oomm, com.thinkup.core.common.ooo.no.om0(contextOn));
                jSONObject.put(oomn, com.thinkup.core.common.ooo.no.omo(contextOn));
                jSONObject.put(oon0, com.thinkup.core.common.ooo.no.oon(contextOn));
                jSONObject.put(oono, com.thinkup.core.common.ooo.no.omm(contextOn));
                jSONObject.put("battery", com.thinkup.core.common.ooo.no.omn(contextOn));
                jSONObject.put(oonn, com.thinkup.core.common.ooo.no.o0n());
            }
            if ((i & 128) == 128) {
                JSONArray[] jSONArrayArrN = com.thinkup.core.common.m.m.o().n();
                JSONArray jSONArray = jSONArrayArrN[0];
                if (jSONArray != null && jSONArray.length() > 0) {
                    jSONObject.put(o000, jSONArray);
                }
                JSONArray jSONArray2 = jSONArrayArrN[1];
                if (jSONArray2 != null && jSONArray2.length() > 0) {
                    jSONObject.put(on0n, jSONArray2);
                }
            }
            jSONObject.put(omno, com.thinkup.core.common.ooo.nn.m(com.thinkup.core.common.ooo.no.n(contextOn, omno)));
            jSONObject.put(omnm, com.thinkup.core.common.ooo.nn.m(com.thinkup.core.common.ooo.no.o0(contextOn, omnm)));
            if (mVarM != null && list != null && list.contains("http_type") && mVarM.om0m() == 2) {
                jSONObject.put("http_type", 1);
            }
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    private static void o(Context context, JSONObject jSONObject) throws JSONException {
        int i = nnm;
        if (i == -1) {
            boolean zN = com.thinkup.core.common.ooo.o00.n(context);
            boolean zM = com.thinkup.core.common.ooo.o00.m(context);
            int i2 = zM ? 2 : zN ? 1 : 0;
            if (zN && zM) {
                i2 = 3;
            }
            if (i2 > 0) {
                jSONObject.put(m0o, i2);
            }
            nnm = i2;
        } else if (i > 0) {
            jSONObject.put(m0o, i);
        }
        int i3 = nnn;
        if (i3 != -1) {
            if (i3 == 1) {
                jSONObject.put(m00, i3);
            }
        } else {
            boolean zN2 = com.thinkup.core.common.ooo.o00.n();
            if (zN2) {
                jSONObject.put(m00, 1);
            }
            nnn = zN2 ? 1 : 0;
        }
    }

    public static void o(JSONObject jSONObject) {
        try {
            o0no o0noVarMn0 = com.thinkup.core.common.n.o0n.m().mn0();
            JSONObject jSONObject2 = new JSONObject();
            int i = 1;
            if (o0noVarMn0.m() != 1) {
                i = 0;
            }
            jSONObject2.put("has_sdk", i);
            jSONObject2.put("sdk_ver", String.valueOf(o0noVarMn0.n()));
            jSONObject2.put("sdk_api_ver", String.valueOf(o0noVarMn0.o0()));
            jSONObject2.put("open_app_id", com.thinkup.core.common.ooo.no.no());
            jSONObject.put(o00o, jSONObject2);
        } catch (Throwable unused) {
        }
    }

    public static JSONObject o() {
        return o(com.thinkup.core.common.n.o0n.m().no());
    }

    public static JSONObject o(String str) {
        return o(com.thinkup.core.common.n.o0n.m().o0(str));
    }

    public static JSONObject o(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                for (String str : map.keySet()) {
                    Object obj = map.get(str);
                    if (obj != null) {
                        try {
                            jSONObject.put(str, obj.toString());
                        } catch (Throwable unused) {
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
            return jSONObject;
        } catch (Throwable unused3) {
            return null;
        }
    }

    private static void m(JSONObject jSONObject) throws JSONException {
        TUUserDeviceInfo tUUserDeviceInfoMmn = com.thinkup.core.common.n.o0n.m().mmn();
        if (tUUserDeviceInfoMmn != null) {
            String devGaid = tUUserDeviceInfoMmn.getDevGaid();
            String devImei = tUUserDeviceInfoMmn.getDevImei();
            String devOaid = tUUserDeviceInfoMmn.getDevOaid();
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(devGaid)) {
                jSONObject2.put("set_gaid", devGaid);
            }
            if (!TextUtils.isEmpty(devImei)) {
                jSONObject2.put("set_imei", devImei);
            }
            if (!TextUtils.isEmpty(devOaid)) {
                jSONObject2.put("set_oaid", devOaid);
            }
            jSONObject.put(m0m, jSONObject2);
            String devUID2Token = tUUserDeviceInfoMmn.getDevUID2Token();
            if (TextUtils.isEmpty(devUID2Token)) {
                return;
            }
            jSONObject.put(onmo, devUID2Token);
        }
    }
}
