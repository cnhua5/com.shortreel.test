package sg.bigo.ads.controller.a;

import android.text.TextUtils;
import android.util.Patterns;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes6.dex */
public final class d {
    public static String a(String str, String str2) {
        try {
            URL url = new URL(str);
            StringBuilder sb = new StringBuilder(str);
            String authority = url.getAuthority();
            int iLastIndexOf = str.lastIndexOf(authority);
            if (iLastIndexOf >= 0) {
                sb.replace(iLastIndexOf, authority.length() + iLastIndexOf, str2);
            }
            return sb.toString();
        } catch (Exception e) {
            sg.bigo.ads.common.t.a.a(0, "AntiBanUtils", "replaceHost error： " + e.getMessage());
            return str;
        }
    }

    @Nullable
    public static Map<String, String> b(String str) {
        JSONArray jSONArray;
        HashMap map = new HashMap();
        if (!q.a((CharSequence) str)) {
            try {
                jSONArray = new JSONArray(str);
            } catch (JSONException unused) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("country", "all");
                        String strOptString2 = jSONObjectOptJSONObject.optString(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, "");
                        if (a(strOptString2)) {
                            map.put(strOptString, strOptString2);
                        }
                    }
                }
            }
        }
        return map;
    }

    public static boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            int iIndexOf = str.indexOf(":");
            if (iIndexOf != -1) {
                str = str.substring(0, iIndexOf);
            }
            return Patterns.DOMAIN_NAME.matcher(str).matches();
        }
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBanUtils", "\"" + str + "\" is invalid host");
        return false;
    }
}
