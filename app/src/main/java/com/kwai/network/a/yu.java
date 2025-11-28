package com.kwai.network.a;

import android.text.TextUtils;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class yu {
    public String a;
    public JSONObject b;

    @NotNull
    public String c;

    @NotNull
    public String d;

    public yu(@NotNull String str, @NotNull String str2) {
        this.a = UUID.randomUUID().toString();
        this.c = str;
        this.d = str2;
        JSONObject jSONObject = new JSONObject();
        f.b(jSONObject, "custom_stat_key", str);
        f.b(jSONObject, "custom_stat_value", str2);
        this.b = jSONObject;
    }

    public boolean a() {
        return TextUtils.isEmpty(this.c) || TextUtils.isEmpty(this.d) || this.b == null;
    }

    public yu(@NotNull String str, @NotNull JSONObject jSONObject) {
        this.a = str;
        this.b = jSONObject;
        this.c = f.a(jSONObject, "custom_stat_key", "");
        this.d = f.a(jSONObject, "custom_stat_value", "");
    }
}
