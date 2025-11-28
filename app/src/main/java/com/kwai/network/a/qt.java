package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class qt implements b9<AllianceSwitchModel> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        AllianceSwitchModel allianceSwitchModel = (AllianceSwitchModel) a9Var;
        if (jSONObject == null) {
            return;
        }
        AllianceColdConfig allianceColdConfig = new AllianceColdConfig();
        allianceSwitchModel.a = allianceColdConfig;
        allianceColdConfig.parseJson(jSONObject.optJSONObject(com.thinkup.expressad.foundation.on.on.o.m.nno));
        allianceSwitchModel.b = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("switches");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                AllianceSwitchModel.SwitchItemWrap switchItemWrap = new AllianceSwitchModel.SwitchItemWrap();
                switchItemWrap.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                allianceSwitchModel.b.add(switchItemWrap);
            }
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        AllianceSwitchModel allianceSwitchModel = (AllianceSwitchModel) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f.a(jSONObject, com.thinkup.expressad.foundation.on.on.o.m.nno, (a9) allianceSwitchModel.a);
        f.a(jSONObject, "switches", (List<?>) allianceSwitchModel.b);
        return jSONObject;
    }
}
