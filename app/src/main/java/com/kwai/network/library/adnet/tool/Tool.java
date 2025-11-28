package com.kwai.network.library.adnet.tool;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Keep
/* loaded from: classes6.dex */
public class Tool {
    public static native String algorithm();

    public static native String inputContent(String str);

    public static String optJsonArrayString(@Nullable String str, @Nullable String str2) throws JSONException {
        String strOptString;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getString(i);
                        if (string == null || string.length() == 0 || str2 == null || str2.length() == 0) {
                            strOptString = "";
                        } else {
                            try {
                                strOptString = new JSONObject(string).optString(str2);
                                Intrinsics.checkNotNullExpressionValue(strOptString, "JSONObject(strContent).optString(key)");
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        if (!TextUtils.isEmpty(strOptString)) {
                            return strOptString;
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return "";
    }

    @NonNull
    public static String optString(@Nullable String str, @Nullable String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return "";
        }
        try {
            String strOptString = new JSONObject(str).optString(str2);
            Intrinsics.checkNotNullExpressionValue(strOptString, "JSONObject(strContent).optString(key)");
            return strOptString;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
