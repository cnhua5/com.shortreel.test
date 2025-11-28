package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.hm.sg;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class jq {
    public static rlu fxn = null;
    public static final Set<String> kg = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.jq.1
        public AnonymousClass1() {
            add("8025677");
            add("5001121");
        }
    };
    private static boolean rlu = false;

    @NonNull
    private String bh;
    private boolean ckl;
    private Integer dgx;
    private boolean gff;
    private Bitmap hie;

    @NonNull
    private String hm;
    private volatile ConcurrentHashMap<String, sg.fxn> je;
    private int jq;
    private int mvp;
    private String rb;
    private com.bytedance.sdk.openadsdk.core.rlu.gff.gff rmu;

    /* renamed from: sg */
    private int f20119sg;

    @Nullable
    private String tw;
    private String xdg;
    private String zu;

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq$1 */
    public static class AnonymousClass1 extends HashSet<String> {
        public AnonymousClass1() {
            add("8025677");
            add("5001121");
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Integer fxn;
        final /* synthetic */ int kg;

        public AnonymousClass2(Integer num, int i) {
            num = num;
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            jq.this.fxn(num, i);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String fxn;

        public AnonymousClass3(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            jq.this.jq(str);
        }
    }

    public static class fxn {
        private static final jq fxn = new jq();
    }

    public /* synthetic */ jq(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static int bh() {
        try {
            String strFxn = fxn("config_fail_times", Long.MAX_VALUE);
            if (TextUtils.isEmpty(strFxn)) {
                return 0;
            }
            return Integer.valueOf(strFxn).intValue();
        } catch (Throwable th) {
            th.getMessage();
            return 0;
        }
    }

    public static boolean iwp() {
        return rlu;
    }

    public static void jz() {
        if (Build.VERSION.SDK_INT == 26 && "MI 6".equals(Build.MODEL)) {
            rlu = true;
        }
    }

    @NonNull
    public static jq kg() {
        return fxn.fxn;
    }

    public static int rb() {
        try {
            String strFxn = fxn("domain_index", Long.MAX_VALUE);
            if (TextUtils.isEmpty(strFxn)) {
                return 0;
            }
            return Integer.valueOf(strFxn).intValue();
        } catch (Throwable th) {
            th.getMessage();
            return 0;
        }
    }

    public String bx() {
        return com.bytedance.sdk.openadsdk.multipro.kg.gff() ? com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("sp_global_file", "adx_id", "") : this.zu;
    }

    public boolean ckl() {
        return true;
    }

    public int dgx() {
        return this.mvp;
    }

    public String dx() {
        if (!TextUtils.isEmpty(this.xdg)) {
            return this.xdg;
        }
        String strFxn = com.bytedance.sdk.openadsdk.utils.mvp.fxn();
        this.xdg = strFxn;
        if (!TextUtils.isEmpty(strFxn)) {
            return this.xdg;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.utils.mvp.fxn(strValueOf);
        this.xdg = strValueOf;
        return strValueOf;
    }

    public boolean gff() {
        return com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_file", "sdk_activate_init", true);
    }

    public int hie() {
        Integer num = this.dgx;
        return num != null ? num.intValue() : com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_privacy", "tt_gdpr", -1);
    }

    @Nullable
    public String hm() {
        if (TextUtils.isEmpty(this.hm)) {
            String strFxn = fxn("app_id", Long.MAX_VALUE);
            if (!TextUtils.isEmpty(strFxn)) {
                this.hm = strFxn;
            }
        }
        return this.hm;
    }

    public boolean je() {
        return "5001121".contains(this.hm);
    }

    public int jq() {
        return com.bytedance.sdk.openadsdk.multipro.kg.gff() ? com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_icon_id", "icon_id", 0) : this.f20119sg;
    }

    public boolean mvp() {
        int i = this.mvp;
        return i < -1 || i > 1;
    }

    @Nullable
    public String rlu() {
        return com.bytedance.sdk.openadsdk.multipro.kg.gff() ? com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("sp_global_file", "extra_data", null) : this.tw;
    }

    public boolean rmu() {
        return kg.contains(this.hm);
    }

    public String sg() {
        String str = this.rb;
        if (str != null) {
            return str;
        }
        String strFxn = fxn("mediation_info", Long.MAX_VALUE);
        this.rb = strFxn;
        if (strFxn == null) {
            this.rb = "";
        }
        return this.rb;
    }

    @NonNull
    public String tw() {
        if (TextUtils.isEmpty(this.bh)) {
            this.bh = fxn(rmu.fxn());
        }
        return this.bh;
    }

    public boolean ud() {
        return "com.union_test.internationad".equals(com.bytedance.sdk.openadsdk.utils.qhf.bh());
    }

    public void ums() {
        try {
            if (this.je == null || this.je.size() != 0) {
                return;
            }
            this.je = null;
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public Bitmap xdg() {
        return com.bytedance.sdk.openadsdk.multipro.kg.gff() ? com.bytedance.sdk.component.utils.hm.fxn(com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("sp_global_file", "pause_icon", null)) : this.hie;
    }

    public com.bytedance.sdk.openadsdk.core.rlu.gff.gff zu() {
        if (this.rmu == null) {
            this.rmu = new com.bytedance.sdk.openadsdk.core.rlu.gff.gff(10, 8);
        }
        return this.rmu;
    }

    private jq() {
        this.gff = false;
        this.jq = 0;
        this.hie = null;
        this.dgx = null;
        this.mvp = -1;
        this.je = null;
    }

    private static void dgx(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 1000) {
            return;
        }
        rlu rluVar = fxn;
        if (rluVar != null) {
            rluVar.fail(4000, "Data is very long, the longest is 1000");
        }
        com.bytedance.sdk.component.utils.dx.gff("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
    }

    private static JSONObject mvp(String str) {
        String strKg = com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("sp_global_file", str, null);
        if (TextUtils.isEmpty(strKg)) {
            return null;
        }
        try {
            return new JSONObject(strKg);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.GlobalInfo", e.getMessage());
            return null;
        }
    }

    public void gff(int i) {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_icon_id", "icon_id", Integer.valueOf(i));
        }
        this.f20119sg = i;
    }

    public void kg(boolean z) {
        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_file", "sdk_activate_init", Boolean.valueOf(z));
    }

    public static void fxn(rlu rluVar) {
        fxn = rluVar;
    }

    public static void kg(int i) throws JSONException {
        if (i >= 0) {
            fxn("config_fail_times", String.valueOf(i));
        }
    }

    private static void hie(String str) {
        rlu rluVar;
        if (TextUtils.isEmpty(str) && (rluVar = fxn) != null) {
            rluVar.fail(4000, "appid cannot be empty");
        }
        com.bytedance.sdk.component.utils.dx.gff("TTAD.GlobalInfo", "appid cannot be empty");
    }

    public void jq(String str) {
        if (!TextUtils.isEmpty(this.tw)) {
            try {
                HashMap map = new HashMap();
                JSONArray jSONArray = new JSONArray(this.tw);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("name");
                        if (!TextUtils.isEmpty(strOptString)) {
                            map.put(strOptString, jSONObjectOptJSONObject);
                        }
                    }
                }
                JSONArray jSONArray2 = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString2 = jSONObjectOptJSONObject2.optString("name");
                        String strOptString3 = jSONObjectOptJSONObject2.optString("value");
                        if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                            map.put(strOptString2, jSONObjectOptJSONObject2);
                        }
                    }
                }
                Collection collectionValues = map.values();
                JSONArray jSONArray3 = new JSONArray();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    jSONArray3.put((JSONObject) it.next());
                }
                this.tw = jSONArray3.toString();
            } catch (Throwable th) {
                th.getMessage();
            }
        } else {
            this.tw = str;
        }
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_file", "extra_data", this.tw);
        }
    }

    public boolean fxn() {
        return this.ckl;
    }

    public void kg(String str) throws JSONException {
        this.rb = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        fxn("mediation_info", str);
    }

    public void tw(String str) {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_file", "adx_id", str);
        }
        this.zu = str;
    }

    public static boolean sg(String str) {
        return (TextUtils.isEmpty(str) || !com.bytedance.sdk.openadsdk.utils.ke.fxn || str.contains("sp_full_screen_video") || str.contains("sp_reward_video") || str.contains("tt_openad") || str.contains("pag_sp_bad_par")) ? false : true;
    }

    public void bh(int i) {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_file", "title_bar_theme", Integer.valueOf(i));
        }
        this.jq = i;
    }

    public void fxn(boolean z) {
        this.ckl = z;
    }

    public void gff(@Nullable String str) {
        dgx(str);
        if (com.bytedance.sdk.openadsdk.utils.yws.bh()) {
            zu.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.3
                final /* synthetic */ String fxn;

                public AnonymousClass3(String str2) {
                    str = str2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    jq.this.jq(str);
                }
            });
        } else {
            jq(str2);
        }
    }

    public void rb(int i) {
        this.mvp = i;
    }

    public static void fxn(int i) throws JSONException {
        if (i >= 0) {
            fxn("domain_index", String.valueOf(i));
        }
    }

    public void hm(int i) {
        if (i == 1) {
            i = 0;
        } else if (i == 0) {
            i = 1;
        }
        if (i == 0 || i == 1 || i == -1) {
            Integer num = this.dgx;
            if (num == null || num.intValue() != i) {
                this.dgx = Integer.valueOf(i);
                if (!com.bytedance.sdk.openadsdk.utils.yws.bh()) {
                    fxn(num, i);
                } else {
                    zu.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.2
                        final /* synthetic */ Integer fxn;
                        final /* synthetic */ int kg;

                        public AnonymousClass2(Integer num2, int i2) {
                            num = num2;
                            i = i2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            jq.this.fxn(num, i);
                        }
                    });
                }
            }
        }
    }

    public sg.fxn rb(String str) {
        try {
            if (this.je == null || str == null) {
                return null;
            }
            return this.je.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void fxn(@NonNull String str) throws JSONException {
        hie(str);
        this.hm = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        fxn("app_id", str);
        com.bytedance.sdk.openadsdk.core.settings.rlu.jt().hm(7);
    }

    public void bh(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                com.bytedance.sdk.openadsdk.gff.hie.fxn(6, str);
            } else if (this.je != null) {
                this.je.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    public void gff(boolean z) {
        this.gff = z;
    }

    private String fxn(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static Pair<String, Long> hm(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectMvp = mvp(str);
            if (jSONObjectMvp == null) {
                return null;
            }
            return new Pair<>(jSONObjectMvp.getString("value"), Long.valueOf(jSONObjectMvp.getLong("time")));
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.GlobalInfo", e.getMessage());
            return null;
        }
    }

    public void fxn(Integer num, int i) {
        if (num != null) {
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_privacy", "tt_gdpr", Integer.valueOf(i));
            com.bytedance.sdk.openadsdk.core.settings.rlu.jt().fxn(4, true);
        } else if (com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_privacy", "tt_gdpr", -1) != i) {
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_privacy", "tt_gdpr", Integer.valueOf(i));
            com.bytedance.sdk.openadsdk.core.settings.rlu.jt().fxn(4, true);
        }
    }

    public static void fxn(String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put("time", System.currentTimeMillis());
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("sp_global_file", str, jSONObject.toString());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.GlobalInfo", e.getMessage());
        }
    }

    public static String fxn(String str, long j) {
        JSONObject jSONObjectMvp;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            jSONObjectMvp = mvp(str);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.GlobalInfo", e.getMessage());
        }
        if (jSONObjectMvp == null) {
            return null;
        }
        if (System.currentTimeMillis() - jSONObjectMvp.getLong("time") <= j) {
            return jSONObjectMvp.getString("value");
        }
        return null;
    }

    public void fxn(String str, sg.fxn fxnVar) {
        try {
            if (TextUtils.isEmpty(str) || fxnVar == null) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                com.bytedance.sdk.openadsdk.gff.hie.fxn(6, str, fxnVar);
                return;
            }
            if (this.je == null) {
                synchronized (jq.class) {
                    try {
                        if (this.je == null) {
                            this.je = new ConcurrentHashMap<>();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (this.je != null) {
                this.je.put(str, fxnVar);
            }
        } catch (Throwable unused) {
        }
    }
}
