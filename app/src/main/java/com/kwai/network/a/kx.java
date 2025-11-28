package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.library.base.constants.CleanablePaths;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@tw({EnumC1054oOooooOooo.MAX, EnumC1054oOooooOooo.SAFE})
/* loaded from: classes6.dex */
public class kx extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002003;
    }

    @Override // com.kwai.network.a.bx
    public String b() {
        return "KSwitchInitTask";
    }

    @Override // com.kwai.network.a.bx
    public String a(@Nullable Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("开关系统初始化异常。t = ");
        sb.append(th != null ? th.toString() : "");
        return sb.toString();
    }

    @Override // com.kwai.network.a.bx
    public void a(Context context) {
        ServiceManager.register(g0.class, new gw());
        ServiceManager.register(x.class, new fw());
        fr frVar = fr.b;
        frVar.getClass();
        nd.d("AllianceSwitchConfigManager", "init ");
        try {
            String strA = o8.a(CleanablePaths.SharedPreferencePath.SP_SWITCH, "key_alliance_sp_switch_biz", "");
            nd.a("AllianceSwitchConfigManager", "readFromSP bizStr" + strA);
            if (!TextUtils.isEmpty(strA)) {
                ArrayList<String> arrayList = new ArrayList();
                if (!TextUtils.isEmpty(strA)) {
                    try {
                        JSONArray jSONArray = new JSONArray(strA);
                        ArrayList arrayList2 = new ArrayList();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            try {
                                Object obj = jSONArray.get(i);
                                if (obj != null) {
                                    arrayList2.add(obj);
                                }
                            } catch (Throwable th) {
                                nd.b(th);
                            }
                        }
                        arrayList = arrayList2;
                    } catch (Throwable th2) {
                        nd.b(th2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    for (String str : arrayList) {
                        AllianceSwitchModel.SwitchItemWrap switchItemWrap = new AllianceSwitchModel.SwitchItemWrap();
                        String strA2 = o8.a(CleanablePaths.SharedPreferencePath.SP_SWITCH, str, "");
                        if (!TextUtils.isEmpty(strA2)) {
                            nd.a("AllianceSwitchConfigManager", "readFromSP biz:" + str + " switchItemJson:" + strA2);
                            try {
                                JSONObject jSONObject = new JSONObject(strA2);
                                switchItemWrap.a = jSONObject.optString("biz");
                                if (JSONObject.NULL.toString().equals(switchItemWrap.a)) {
                                    switchItemWrap.a = "";
                                }
                                switchItemWrap.b = new ArrayList();
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
                                if (jSONArrayOptJSONArray != null) {
                                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                        AllianceSwitchModel.SwitchItemModel switchItemModel = new AllianceSwitchModel.SwitchItemModel();
                                        switchItemModel.parseJson(jSONArrayOptJSONArray.optJSONObject(i2));
                                        switchItemWrap.b.add(switchItemModel);
                                    }
                                }
                                frVar.a(switchItemWrap);
                            } catch (JSONException e) {
                                nd.d(e);
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            nd.b("AllianceSwitchConfigManager", "readFromSP error", e2);
        }
        frVar.a();
    }
}
