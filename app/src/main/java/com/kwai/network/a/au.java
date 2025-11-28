package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import com.kwai.network.library.datamonitor.bean.DataCheckRuleMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class au implements b9<DataCheckRuleMap> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        DataCheckRuleMap dataCheckRuleMap = (DataCheckRuleMap) a9Var;
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("commonRules");
        dataCheckRuleMap.f13339oOOoooOOoo = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                CheckPointRuleMap checkPointRuleMap = new CheckPointRuleMap();
                checkPointRuleMap.parseJson(jSONObjectOptJSONObject.optJSONObject(next));
                dataCheckRuleMap.f13339oOOoooOOoo.put(next, checkPointRuleMap);
            } catch (Exception unused) {
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("checkPoint");
        dataCheckRuleMap.f13338O000oO000o = new HashMap();
        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            try {
                CheckPointRuleMap checkPointRuleMap2 = new CheckPointRuleMap();
                checkPointRuleMap2.parseJson(jSONObjectOptJSONObject2.optJSONObject(next2));
                dataCheckRuleMap.f13338O000oO000o.put(next2, checkPointRuleMap2);
            } catch (Exception unused2) {
            }
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        DataCheckRuleMap dataCheckRuleMap = (DataCheckRuleMap) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f.a(jSONObject, "commonRules", (Map) dataCheckRuleMap.f13339oOOoooOOoo);
        f.a(jSONObject, "checkPoint", (Map) dataCheckRuleMap.f13338O000oO000o);
        return jSONObject;
    }
}
