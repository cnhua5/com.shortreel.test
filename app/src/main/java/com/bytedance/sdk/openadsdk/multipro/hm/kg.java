package com.bytedance.sdk.openadsdk.multipro.hm;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.fxn;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.jq;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
class kg {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> fxn;

    @Nullable
    public static SharedPreferences fxn(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(fxn(str), 0);
        } catch (Throwable th) {
            dx.gff("SPMultiHelperImpl", "getSharedPreferences error ", th.getMessage());
            return null;
        }
    }

    public static Map<String, ?> gff(Context context, String str) {
        SharedPreferences sharedPreferencesFxn = fxn(context, str);
        if (sharedPreferencesFxn == null) {
            return null;
        }
        return sharedPreferencesFxn.getAll();
    }

    private static void kg(String str) {
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = fxn;
        if (softReference == null || softReference.get() == null || (map = fxn.get().get(fxn(str))) == null) {
            return;
        }
        map.clear();
    }

    private static String fxn(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    private static Object fxn(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = fxn;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(fxn(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    private static Object kg(Context context, String str, String str2, String str3) {
        String strFxn = fxn(str);
        if (!fxn(context, strFxn, str2)) {
            return null;
        }
        if (str3.equalsIgnoreCase("string")) {
            return fxn.fxn(context, strFxn, str2, (String) null);
        }
        if (str3.equalsIgnoreCase(TypedValues.Custom.S_BOOLEAN)) {
            return Boolean.valueOf(fxn.fxn(context, strFxn, str2, false));
        }
        if (str3.equalsIgnoreCase("int")) {
            return Integer.valueOf(fxn.fxn(context, strFxn, str2, 0));
        }
        if (str3.equalsIgnoreCase(Constants.LONG)) {
            return Long.valueOf(fxn.fxn(context, strFxn, str2, 0L));
        }
        if (str3.equalsIgnoreCase(TypedValues.Custom.S_FLOAT)) {
            return Float.valueOf(fxn.fxn(context, strFxn, str2, 0.0f));
        }
        if (str3.equalsIgnoreCase("string_set")) {
            return fxn.fxn(context, strFxn, str2, (String) null);
        }
        return null;
    }

    private static void fxn(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = fxn;
        if (softReference == null || softReference.get() == null) {
            fxn = new SoftReference<>(new ConcurrentHashMap());
        }
        String strFxn = fxn(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = fxn.get();
        if (concurrentHashMap.get(strFxn) == null) {
            concurrentHashMap.put(strFxn, new HashMap());
        }
        concurrentHashMap.get(strFxn).put(str2, obj);
    }

    public static synchronized <T> void fxn(Context context, String str, String str2, T t) {
        String strFxn = fxn.fxn(str, str2);
        if (jq.sg(strFxn)) {
            com.bytedance.sdk.component.fxn fxnVarFxn = com.bytedance.sdk.component.fxn.fxn(context, strFxn);
            if (t.equals(fxn(strFxn, str2))) {
                return;
            }
            fxn.gff gffVarKg = fxnVarFxn.kg();
            fxn(gffVarKg, str2, (Object) t);
            gffVarKg.apply();
            fxn(strFxn, str2, t);
            return;
        }
        SharedPreferences sharedPreferencesFxn = fxn(context, strFxn);
        if (sharedPreferencesFxn == null) {
            return;
        }
        if (t.equals(fxn(strFxn, str2))) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesFxn.edit();
        fxn(editorEdit, str2, t);
        editorEdit.apply();
        fxn(strFxn, str2, t);
    }

    public static void kg(Context context, String str, String str2) {
        try {
            String strFxn = fxn.fxn(str, str2);
            if (jq.sg(strFxn)) {
                com.bytedance.sdk.component.fxn.fxn(context, strFxn).kg().remove(str2).apply();
                return;
            }
            SharedPreferences sharedPreferencesFxn = fxn(context, strFxn);
            if (sharedPreferencesFxn == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesFxn.edit();
            editorEdit.remove(str2);
            editorEdit.apply();
            SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = fxn;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            Map<String, Object> map = fxn.get().get(fxn(strFxn));
            if (map != null && map.size() != 0) {
                map.remove(str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void kg(Context context, String str) {
        if (jq.sg(str)) {
            com.bytedance.sdk.component.fxn.fxn(context, str).kg().clear().apply();
            kg(str);
            return;
        }
        SharedPreferences sharedPreferencesFxn = fxn(context, str);
        if (sharedPreferencesFxn == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesFxn.edit();
        editorEdit.clear();
        editorEdit.apply();
        kg(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void fxn(SharedPreferences.Editor editor, String str, T t) {
        if (t instanceof Integer) {
            editor.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            editor.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            editor.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            editor.putString(str, (String) t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void fxn(fxn.gff gffVar, String str, T t) {
        if (t instanceof Integer) {
            gffVar.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            gffVar.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            gffVar.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            gffVar.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            gffVar.putString(str, (String) t);
        }
    }

    public static String fxn(Context context, String str, String str2, String str3) {
        Object objFxn = fxn(str, str2);
        if (objFxn != null) {
            return String.valueOf(objFxn);
        }
        Object objKg = kg(context, str, str2, str3);
        fxn(str, str2, objKg);
        return String.valueOf(objKg);
    }

    public static boolean fxn(Context context, String str, String str2) {
        String strFxn = fxn.fxn(str, str2);
        if (jq.sg(strFxn)) {
            return com.bytedance.sdk.component.fxn.fxn(context, strFxn).fxn(str2);
        }
        SharedPreferences sharedPreferencesFxn = fxn(context, strFxn);
        return sharedPreferencesFxn != null && sharedPreferencesFxn.contains(str2);
    }
}
