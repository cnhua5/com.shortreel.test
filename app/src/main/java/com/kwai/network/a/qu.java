package com.kwai.network.a;

import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class qu implements b9<AllianceSwitchModel.SwitchItemModel> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        AllianceSwitchModel.SwitchItemModel switchItemModel = (AllianceSwitchModel.SwitchItemModel) a9Var;
        if (jSONObject == null) {
            return;
        }
        switchItemModel.a = jSONObject.optString("key");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(switchItemModel.a)) {
            switchItemModel.a = "";
        }
        switchItemModel.b = jSONObject.optInt("policy");
        switchItemModel.c = jSONObject.optString("ver");
        if (obj.toString().equals(switchItemModel.c)) {
            switchItemModel.c = "";
        }
        switchItemModel.d = jSONObject.opt("value");
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        AllianceSwitchModel.SwitchItemModel switchItemModel = (AllianceSwitchModel.SwitchItemModel) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = switchItemModel.a;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "key", switchItemModel.a);
        }
        int i = switchItemModel.b;
        if (i != 0) {
            f.a(jSONObject, "policy", i);
        }
        String str2 = switchItemModel.c;
        if (str2 != null && !str2.equals("")) {
            f.b(jSONObject, "ver", switchItemModel.c);
        }
        Object obj = switchItemModel.d;
        if (obj != null) {
            f.a(jSONObject, "value", obj);
        }
        return jSONObject;
    }
}
