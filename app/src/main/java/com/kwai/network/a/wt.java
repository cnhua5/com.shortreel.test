package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import com.kwai.network.library.datamonitor.bean.ReportCheckDataRule;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class wt implements b9<CheckPointRuleMap> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        CheckPointRuleMap checkPointRuleMap = (CheckPointRuleMap) a9Var;
        if (jSONObject == null) {
            return;
        }
        checkPointRuleMap.f13337oOOoooOOoo = jSONObject.optDouble("checkRate", new Double("1.0").doubleValue());
        checkPointRuleMap.f13335O000oO000o = jSONObject.optString("appendScript");
        if (JSONObject.NULL.toString().equals(checkPointRuleMap.f13335O000oO000o)) {
            checkPointRuleMap.f13335O000oO000o = "";
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ruleMap");
        checkPointRuleMap.f13336O00ooO00oo = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                ReportCheckDataRule reportCheckDataRule = new ReportCheckDataRule();
                reportCheckDataRule.parseJson(jSONObjectOptJSONObject.optJSONObject(next));
                checkPointRuleMap.f13336O00ooO00oo.put(next, reportCheckDataRule);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        CheckPointRuleMap checkPointRuleMap = (CheckPointRuleMap) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f.a(jSONObject, "checkRate", checkPointRuleMap.f13337oOOoooOOoo);
        String str = checkPointRuleMap.f13335O000oO000o;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "appendScript", checkPointRuleMap.f13335O000oO000o);
        }
        f.a(jSONObject, "ruleMap", (Map) checkPointRuleMap.f13336O00ooO00oo);
        return jSONObject;
    }
}
