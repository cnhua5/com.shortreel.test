package com.bytedance.sdk.openadsdk.multipro.hm;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.bh.fxn.bh;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.rmu;
import java.util.HashSet;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public class fxn {
    public static HashSet<String> fxn = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.multipro.hm.fxn.1
        public AnonymousClass1() {
            add("app_id");
            add("tt_gdpr");
            add("extra_data");
            add("sdk_app_sha1");
            add("uuid");
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.multipro.hm.fxn$1 */
    public static class AnonymousClass1 extends HashSet<String> {
        public AnonymousClass1() {
            add("app_id");
            add("tt_gdpr");
            add("extra_data");
            add("sdk_app_sha1");
            add("uuid");
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    }

    public static boolean fxn() {
        return rmu.fxn() != null;
    }

    private static Context gff() {
        return rmu.fxn();
    }

    private static String hm() {
        return com.bytedance.sdk.openadsdk.multipro.hm.kg + "/t_sp/";
    }

    private static bh kg() {
        try {
            if (fxn()) {
                return com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(rmu.fxn());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static synchronized void fxn(String str, String str2, Boolean bool) {
        if (fxn()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    kg.fxn(gff(), str, str2, bool);
                    return;
                }
                bh bhVarKg = kg();
                if (bhVarKg != null) {
                    Uri uri = Uri.parse(hm() + "boolean/" + str2 + kg(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", bool);
                    bhVarKg.fxn(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static String kg(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "?sp_file_name=".concat(String.valueOf(str));
    }

    public static String kg(String str, String str2, String str3) {
        if (fxn()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    return fxn(gff(), str, str2, str3);
                }
                bh bhVarKg = kg();
                if (bhVarKg != null) {
                    String strFxn = bhVarKg.fxn(Uri.parse(hm() + "string/" + str2 + kg(str)));
                    if (strFxn != null && !strFxn.equals(AbstractJsonLexerKt.NULL)) {
                        return strFxn;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return str3;
    }

    public static void kg(String str, String str2) {
        if (fxn()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    kg.kg(gff(), str, str2);
                    return;
                }
                bh bhVarKg = kg();
                if (bhVarKg != null) {
                    bhVarKg.fxn(Uri.parse(hm() + "long/" + str2 + kg(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void fxn(String str, String str2, String str3) {
        if (fxn()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    kg.fxn(gff(), str, str2, str3);
                    return;
                }
                bh bhVarKg = kg();
                if (bhVarKg != null) {
                    Uri uri = Uri.parse(hm() + "string/" + str2 + kg(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", str3);
                    bhVarKg.fxn(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void fxn(String str, String str2, Integer num) {
        if (fxn()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    kg.fxn(gff(), str, str2, num);
                    return;
                }
                bh bhVarKg = kg();
                if (bhVarKg != null) {
                    Uri uri = Uri.parse(hm() + "int/" + str2 + kg(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", num);
                    bhVarKg.fxn(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void fxn(String str, String str2, Long l) {
        if (fxn()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    kg.fxn(gff(), str, str2, l);
                    return;
                }
                bh bhVarKg = kg();
                if (bhVarKg != null) {
                    Uri uri = Uri.parse(hm() + "long/" + str2 + kg(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", l);
                    bhVarKg.fxn(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static String fxn(Context context, String str, String str2, String str3) {
        String strFxn = fxn(str, str2);
        if (jq.sg(strFxn)) {
            return com.bytedance.sdk.component.fxn.fxn(context, strFxn).fxn(str2, str3);
        }
        SharedPreferences sharedPreferencesFxn = kg.fxn(context, strFxn);
        return sharedPreferencesFxn == null ? str3 : sharedPreferencesFxn.getString(str2, str3);
    }

    public static String fxn(String str, String str2) {
        return fxn.contains(str2) ? "pag_sp_bad_par" : str;
    }

    public static int fxn(String str, String str2, int i) {
        if (fxn()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    return fxn(gff(), str, str2, i);
                }
                bh bhVarKg = kg();
                if (bhVarKg != null) {
                    String strFxn = bhVarKg.fxn(Uri.parse(hm() + "int/" + str2 + kg(str)));
                    if (strFxn != null && !strFxn.equals(AbstractJsonLexerKt.NULL)) {
                        return Integer.parseInt(strFxn);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return i;
    }

    public static int fxn(Context context, String str, String str2, int i) {
        String strFxn = fxn(str, str2);
        if (jq.sg(strFxn)) {
            return com.bytedance.sdk.component.fxn.fxn(context, strFxn).fxn(str2, i);
        }
        SharedPreferences sharedPreferencesFxn = kg.fxn(context, strFxn);
        return sharedPreferencesFxn == null ? i : sharedPreferencesFxn.getInt(str2, i);
    }

    public static float fxn(Context context, String str, String str2, float f) {
        String strFxn = fxn(str, str2);
        if (jq.sg(strFxn)) {
            return com.bytedance.sdk.component.fxn.fxn(context, strFxn).fxn(str2, f);
        }
        SharedPreferences sharedPreferencesFxn = kg.fxn(context, strFxn);
        return sharedPreferencesFxn == null ? f : sharedPreferencesFxn.getFloat(str2, f);
    }

    public static boolean fxn(String str, String str2, boolean z) {
        if (fxn()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    return fxn(gff(), str, str2, z);
                }
                bh bhVarKg = kg();
                if (bhVarKg != null) {
                    String strFxn = bhVarKg.fxn(Uri.parse(hm() + "boolean/" + str2 + kg(str)));
                    if (strFxn != null && !strFxn.equals(AbstractJsonLexerKt.NULL)) {
                        return Boolean.parseBoolean(strFxn);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    public static boolean fxn(Context context, String str, String str2, boolean z) {
        String strFxn = fxn(str, str2);
        if (jq.sg(strFxn)) {
            return com.bytedance.sdk.component.fxn.fxn(context, strFxn).fxn(str2, z);
        }
        SharedPreferences sharedPreferencesFxn = kg.fxn(context, strFxn);
        return sharedPreferencesFxn == null ? z : sharedPreferencesFxn.getBoolean(str2, z);
    }

    public static long fxn(String str, String str2, long j) {
        if (fxn()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    return fxn(gff(), str, str2, j);
                }
                bh bhVarKg = kg();
                if (bhVarKg != null) {
                    String strFxn = bhVarKg.fxn(Uri.parse(hm() + "long/" + str2 + kg(str)));
                    if (strFxn != null && !strFxn.equals(AbstractJsonLexerKt.NULL)) {
                        return Long.parseLong(strFxn);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return j;
    }

    public static long fxn(Context context, String str, String str2, long j) {
        String strFxn = fxn(str, str2);
        if (jq.sg(strFxn)) {
            return com.bytedance.sdk.component.fxn.fxn(context, strFxn).fxn(str2, j);
        }
        SharedPreferences sharedPreferencesFxn = kg.fxn(context, strFxn);
        return sharedPreferencesFxn == null ? j : sharedPreferencesFxn.getLong(str2, j);
    }

    public static void fxn(String str) {
        if (fxn()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    kg.kg(gff(), str);
                    return;
                }
                bh bhVarKg = kg();
                if (bhVarKg != null) {
                    bhVarKg.fxn(Uri.parse(hm() + "clean" + kg(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
