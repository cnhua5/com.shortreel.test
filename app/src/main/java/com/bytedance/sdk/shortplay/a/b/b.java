package com.bytedance.sdk.shortplay.a.b;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.a.g;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class b {
    public final String a;
    private final JSONObject b;
    private String c;

    public b(String str, JSONObject jSONObject) {
        this.a = str;
        this.b = jSONObject;
    }

    @Nullable
    public final String a() throws UnsupportedEncodingException {
        if (this.c == null) {
            JSONObject jSONObject = this.b;
            if (jSONObject == null) {
                return null;
            }
            String string = jSONObject.toString();
            if (string.isEmpty()) {
                return null;
            }
            String strC = g.c(string);
            if (TextUtils.isEmpty(strC)) {
                return null;
            }
            this.c = this.a + strC;
        }
        return this.c;
    }
}
