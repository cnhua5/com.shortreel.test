package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class bq implements kn {

    @NonNull
    public final kp a;
    public final String b;

    public bq(@NonNull kp kpVar, String str) {
        this.a = kpVar;
        this.b = str;
    }

    @Override // com.kwai.network.a.kn
    public void a(@NonNull String str, @NonNull JSONObject jSONObject) {
        if (!TextUtils.isEmpty(this.b)) {
            f.b(jSONObject, "template_name", this.b);
        }
        this.a.a(str, jSONObject);
    }
}
