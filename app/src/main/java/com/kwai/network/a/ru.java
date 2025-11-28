package com.kwai.network.a;

import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ru implements b9<AllianceSwitchModel.SwitchItemWrap> {
    @Override // com.kwai.network.a.b9
    public void a(AllianceSwitchModel.SwitchItemWrap switchItemWrap, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        switchItemWrap.a = jSONObject.optString("biz");
        if (JSONObject.NULL.toString().equals(switchItemWrap.a)) {
            switchItemWrap.a = "";
        }
        switchItemWrap.b = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                AllianceSwitchModel.SwitchItemModel switchItemModel = new AllianceSwitchModel.SwitchItemModel();
                switchItemModel.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                switchItemWrap.b.add(switchItemModel);
            }
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(AllianceSwitchModel.SwitchItemWrap switchItemWrap, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = switchItemWrap.a;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "biz", switchItemWrap.a);
        }
        f.a(jSONObject, "values", (List<?>) switchItemWrap.b);
        return jSONObject;
    }
}
