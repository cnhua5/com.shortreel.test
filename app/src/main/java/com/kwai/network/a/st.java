package com.kwai.network.a;

import com.kwai.network.library.crash.config.BlockConfig;
import com.kwai.network.library.crash.config.FeatureConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class st implements b9<BlockConfig> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        BlockConfig blockConfig = (BlockConfig) a9Var;
        if (jSONObject == null) {
            return;
        }
        blockConfig.f13310oOOoooOOoo = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("systemFilterList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                blockConfig.f13310oOOoooOOoo.add((String) jSONArrayOptJSONArray.opt(i));
            }
        }
        blockConfig.f13301O000oO000o = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sdkFilterList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                blockConfig.f13301O000oO000o.add((String) jSONArrayOptJSONArray2.opt(i2));
            }
        }
        blockConfig.f13302O00ooO00oo = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("matrixPrinterNameList");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                blockConfig.f13302O00ooO00oo.add((String) jSONArrayOptJSONArray3.opt(i3));
            }
        }
        blockConfig.f13303O0O0oO0O0o = new ArrayList();
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("commonPrinterNameList");
        if (jSONArrayOptJSONArray4 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                blockConfig.f13303O0O0oO0O0o.add((String) jSONArrayOptJSONArray4.opt(i4));
            }
        }
        blockConfig.f13304O0OOoO0OOo = new ArrayList();
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("featureConfigList");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray5.length(); i5++) {
                FeatureConfig featureConfig = new FeatureConfig();
                featureConfig.parseJson(jSONArrayOptJSONArray5.optJSONObject(i5));
                blockConfig.f13304O0OOoO0OOo.add(featureConfig);
            }
        }
        blockConfig.f13306O0OooO0Ooo = jSONObject.optInt("afterFilterSystemCheckNum", new Integer("5").intValue());
        blockConfig.f13307O0o00O0o00 = jSONObject.optInt("batchNum", new Integer("10").intValue());
        blockConfig.f13308O0o0OO0o0O = jSONObject.optDouble("ratio", new Double("0.01").doubleValue());
        blockConfig.f13309O0o0oO0o0o = jSONObject.optInt("monitorSwitch");
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        BlockConfig blockConfig = (BlockConfig) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f.a(jSONObject, "systemFilterList", (List<?>) blockConfig.f13310oOOoooOOoo);
        f.a(jSONObject, "sdkFilterList", (List<?>) blockConfig.f13301O000oO000o);
        f.a(jSONObject, "matrixPrinterNameList", (List<?>) blockConfig.f13302O00ooO00oo);
        f.a(jSONObject, "commonPrinterNameList", (List<?>) blockConfig.f13303O0O0oO0O0o);
        f.a(jSONObject, "featureConfigList", (List<?>) blockConfig.f13304O0OOoO0OOo);
        f.a(jSONObject, "afterFilterSystemCheckNum", blockConfig.f13306O0OooO0Ooo);
        f.a(jSONObject, "batchNum", blockConfig.f13307O0o00O0o00);
        f.a(jSONObject, "ratio", blockConfig.f13308O0o0OO0o0O);
        int i = blockConfig.f13309O0o0oO0o0o;
        if (i != 0) {
            f.a(jSONObject, "monitorSwitch", i);
        }
        return jSONObject;
    }
}
