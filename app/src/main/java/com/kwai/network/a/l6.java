package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.framework.adRequest.info.AppInfo;
import com.kwai.network.framework.adRequest.info.DeviceInfo;
import com.kwai.network.framework.adRequest.info.ExtInfo;
import com.kwai.network.framework.adRequest.info.Impression;
import com.kwai.network.framework.adRequest.info.UserInfo;
import com.kwai.network.sdk.event.AllianceConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p122Oo0oOo0o.AbstractC1223oOooooOooo;

/* loaded from: classes6.dex */
public class l6 {
    public static Map<String, JSONObject> a = null;
    public static volatile boolean b = false;
    public static boolean c = false;

    public static Map<String, Object> a(@Nullable List<Impression> list, @Nullable String str, @Nullable AbstractC1223oOooooOooo abstractC1223oOooooOooo) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            if (list.size() > 0) {
                Iterator<Impression> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().toJson());
                }
            }
            map.put("imp", jSONArray);
        }
        ExtInfo extInfo = new ExtInfo();
        if (abstractC1223oOooooOooo != null) {
            String str2 = (String) abstractC1223oOooooOooo.f3387oOooooOooo.get(AllianceConstants.Request.MEDIATION_TYPE);
            if (!TextUtils.isEmpty(str2)) {
                extInfo.f13284O00ooO00oo = v8.a(str2);
            }
            g0 g0Var = (g0) ServiceManager.get(g0.class);
            int iA = g0Var != null ? g0Var.a((j0) v5.SWITCH_REQUEST_EXT_LIMIT_LENGTH, 2048) : 0;
            String str3 = (String) abstractC1223oOooooOooo.f3387oOooooOooo.get(AllianceConstants.Request.MEDIATION_EXT_INFO);
            if (!TextUtils.isEmpty(str3) && str3.length() < iA) {
                extInfo.f13285O0O0oO0O0o = str3;
            }
        }
        map.put("knExtInfo", extInfo.toJson());
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        map.put("id", str);
        return map;
    }

    public static Map<String, JSONObject> a() {
        if (!b) {
            synchronized (l6.class) {
                try {
                    if (!b) {
                        a = new HashMap(32);
                        JSONObject jSONObjectM11887oOooOoOooO = AppInfo.m11887oOooOoOooO();
                        if (jSONObjectM11887oOooOoOooO != null) {
                            a.put("app", jSONObjectM11887oOooOoOooO);
                        }
                        JSONObject json = new UserInfo().toJson();
                        if (json != null) {
                            a.put("user", json);
                        }
                        JSONObject json2 = DeviceInfo.m11888oOooOoOooO().toJson();
                        if (json2 != null) {
                            a.put("device", json2);
                        }
                        b = true;
                    }
                } finally {
                }
            }
        }
        return a;
    }
}
