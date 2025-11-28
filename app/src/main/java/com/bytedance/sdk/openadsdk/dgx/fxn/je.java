package com.bytedance.sdk.openadsdk.dgx.fxn;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.swx;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class je extends com.bytedance.sdk.component.fxn.je<JSONObject, JSONObject> {
    public static final HashSet<String> fxn = new HashSet<>(Arrays.asList("setStorageItem", "getStorageItem", "removeAllStorage", "removeStorageItem"));
    private jz kg;

    public je(jz jzVar) {
        this.kg = jzVar;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, jz jzVar) {
        cklVar.fxn(fxn, new je(jzVar));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.sdk.component.fxn.hm
    public JSONObject fxn(String str, JSONObject jSONObject, com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        String strClb;
        jz jzVar = this.kg;
        if (jzVar == null || (strClb = jzVar.clb()) == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1166163208:
                if (str.equals("getStorageItem")) {
                    c = 0;
                    break;
                }
                break;
            case 541948222:
                if (str.equals("removeAllStorage")) {
                    c = 1;
                    break;
                }
                break;
            case 1357067884:
                if (str.equals("setStorageItem")) {
                    c = 2;
                    break;
                }
                break;
            case 1498706186:
                if (str.equals("removeStorageItem")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                String strOptString = jSONObject.optString("key");
                if (!TextUtils.isEmpty(strOptString) && swx.fxn().kg(strClb, strOptString)) {
                    jSONObject2.put("value", swx.fxn().fxn(strClb, strOptString));
                    jSONObject2.put("code", "0");
                    break;
                } else {
                    jSONObject2.put("code", "1");
                    break;
                }
                break;
            case 1:
                swx.fxn().fxn(strClb);
                jSONObject2.put("code", "0");
                break;
            case 2:
                String strOptString2 = jSONObject.optString("key");
                String strOptString3 = jSONObject.optString("value");
                if (strOptString2 != null) {
                    swx.fxn().fxn(strClb, strOptString2, strOptString3);
                    jSONObject2.put("code", "0");
                    break;
                } else {
                    jSONObject2.put("code", "1");
                    break;
                }
            case 3:
                String strOptString4 = jSONObject.optString("key");
                if (!TextUtils.isEmpty(strOptString4)) {
                    jSONObject2.put("code", swx.fxn().gff(strClb, strOptString4) ? "0" : "1");
                    break;
                } else {
                    jSONObject2.put("code", "1");
                    break;
                }
        }
        return null;
    }
}
