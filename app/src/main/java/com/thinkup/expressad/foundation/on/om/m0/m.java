package com.thinkup.expressad.foundation.on.om.m0;

import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.Typography;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m {
    public static String m = "d";
    public static String n = "e";
    public static String o = "a";
    public static String o0 = "coppa";
    private static final String oo = "m";
    private Map<String, String> om = new LinkedHashMap();
    private Map<String, com.thinkup.expressad.foundation.on.om.n.m> on = new LinkedHashMap();

    public m() {
    }

    private JSONObject n() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : this.om.entrySet()) {
                jSONObject.put(URLEncoder.encode(entry.getKey(), "UTF-8"), URLEncoder.encode(entry.getValue(), "UTF-8"));
            }
            for (Map.Entry<String, com.thinkup.expressad.foundation.on.om.n.m> entry2 : this.on.entrySet()) {
                jSONObject.put(URLEncoder.encode(entry2.getKey(), "UTF-8"), URLEncoder.encode("FILE_NAME_" + entry2.getValue().m().getName(), "UTF-8"));
            }
        } catch (UnsupportedEncodingException unused) {
        } catch (JSONException e) {
            e.getMessage();
        }
        return jSONObject;
    }

    public final Map<String, String> m() {
        return this.om;
    }

    public final void o(String str, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        this.om.put(str, str2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(28);
        try {
            for (Map.Entry<String, String> entry : this.om.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(Typography.amp);
                }
                sb.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                sb.append('=');
                sb.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
            }
            for (Map.Entry<String, com.thinkup.expressad.foundation.on.om.n.m> entry2 : this.on.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(Typography.amp);
                }
                sb.append(URLEncoder.encode(entry2.getKey(), "UTF-8"));
                sb.append('=');
                sb.append(URLEncoder.encode("FILE_NAME_" + entry2.getValue().m().getName(), "UTF-8"));
            }
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
        }
        return sb.toString();
    }

    private void o(String str, File file, String str2, String str3) throws FileNotFoundException {
        if (file != null && file.exists()) {
            if (TextUtils.isEmpty(str2)) {
                str2 = file.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.on.put(str, new com.thinkup.expressad.foundation.on.om.n.m(str2, file, str2, str3));
            return;
        }
        throw new FileNotFoundException();
    }

    private m(String str, String str2) {
        this.om.put(str, str2);
    }

    public m(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                o(entry.getKey(), entry.getValue());
            }
        }
    }

    private void o(Map<String, ?> map) throws FileNotFoundException {
        if (map != null) {
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    o(entry.getKey(), (String) entry.getValue());
                } else if (value instanceof File) {
                    String key = entry.getKey();
                    File file = (File) entry.getValue();
                    if (file != null && file.exists()) {
                        String name = TextUtils.isEmpty(null) ? file.getName() : null;
                        if (!TextUtils.isEmpty(key)) {
                            this.on.put(key, new com.thinkup.expressad.foundation.on.om.n.m(name, file, name, null));
                        }
                    } else {
                        throw new FileNotFoundException();
                    }
                } else {
                    continue;
                }
            }
        }
    }

    private m(String... strArr) {
        int length = strArr.length;
        if (length % 2 != 0) {
            throw new IllegalArgumentException("Supplied arguments must be even");
        }
        for (int i = 0; i < length; i += 2) {
            o(strArr[i], strArr[i + 1]);
        }
    }

    public final String o() {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : this.om.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(Typography.amp);
                }
                sb.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                sb.append("=");
                sb.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    private void o(String str) {
        this.om.remove(str);
        this.on.remove(str);
    }

    private void o(String str, File file) throws FileNotFoundException {
        if (file != null && file.exists()) {
            String name = TextUtils.isEmpty(null) ? file.getName() : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.on.put(str, new com.thinkup.expressad.foundation.on.om.n.m(name, file, name, null));
            return;
        }
        throw new FileNotFoundException();
    }

    private void o(String str, File file, String str2) throws FileNotFoundException {
        if (file != null && file.exists()) {
            if (TextUtils.isEmpty(str2)) {
                str2 = file.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.on.put(str, new com.thinkup.expressad.foundation.on.om.n.m(str2, file, str2, null));
            return;
        }
        throw new FileNotFoundException();
    }
}
