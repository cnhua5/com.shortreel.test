package com.bytedance.sdk.openadsdk.hm;

import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class bh extends fxn {
    public static final SimpleDateFormat gff = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    public bh(String str, JSONObject jSONObject) {
        super(str, jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.hm.fxn
    public JSONObject gff() {
        return this.kg;
    }
}
