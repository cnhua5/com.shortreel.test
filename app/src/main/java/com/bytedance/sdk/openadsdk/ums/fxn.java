package com.bytedance.sdk.openadsdk.ums;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.ke;
import com.bytedance.sdk.component.utils.tw;
import com.bytedance.sdk.openadsdk.core.bx;
import com.bytedance.sdk.openadsdk.core.hie.kg;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.dgx;
import com.bytedance.sdk.openadsdk.core.settings.rlu;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.iwp.gff;
import com.bytedance.sdk.openadsdk.iwp.hm;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.ums;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.mbridge.msdk.foundation.download.Command;
import com.pgl.ssdk.ces.out.PglSSConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    public static final ConcurrentHashMap<String, Object> fxn = new ConcurrentHashMap<>();
    private static volatile gff gff;
    public static String kg;

    /* renamed from: com.bytedance.sdk.openadsdk.ums.fxn$1 */
    public static class AnonymousClass1 implements hm {
        final /* synthetic */ Context fxn;
        final /* synthetic */ String kg;

        public AnonymousClass1(Context context, String str) {
            context = context;
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.hm
        public JSONObject bh() {
            try {
                JSONObject jSONObjectFxn = dgx.fxn(ke.fxn(rmu.fxn(), 0L));
                if (!jSONObjectFxn.has("app_id")) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONObjectFxn.put("app_id", str);
                    } else {
                        if (TextUtils.isEmpty(jq.kg().hm())) {
                            return null;
                        }
                        jSONObjectFxn.put("app_id", jq.kg().hm());
                    }
                }
                return com.bytedance.sdk.component.utils.fxn.fxn(jSONObjectFxn);
            } catch (Throwable th) {
                dx.gff("StrategyUtils", th.getMessage());
                return null;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.hm
        public ExecutorService fxn() {
            return yws.rb();
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.hm
        public String gff() {
            return "pag_adn_strategy_center";
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.hm
        public Handler hm() {
            return zu.kg();
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.hm
        public Context kg() {
            Context context = context;
            return context != null ? context : rmu.fxn();
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.hm
        public String rb() {
            String strFxn = qhf.fxn("/api/ad/union/sdk/strategies/adn", false, true);
            fxn.kg = strFxn;
            return strFxn;
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.hm
        public Map<String, String> sg() throws JSONException {
            HashMap map = new HashMap();
            map.put(Command.HTTP_HEADER_USER_AGENT, qhf.hm());
            String strKg = com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
            if (!strKg.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ipv6", strKg);
                } catch (JSONException unused) {
                }
                JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new bx(PangleEncryptConstant.CryptDataScene.UNKNOWN));
                if (jSONObjectEncryptType4 != null) {
                    map.put("transfer-param", jSONObjectEncryptType4.optString(PglCryptUtils.KEY_MESSAGE));
                    if (jSONObjectEncryptType4.optInt("cypher") == 4) {
                        map.put("cypher", "4");
                    } else {
                        map.put("cypher", "3");
                    }
                }
            }
            try {
                map.put("x-pangle-target-idc", rlu.jt().vkm());
            } catch (Throwable unused2) {
            }
            return map;
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.hm
        public JSONObject fxn(JSONObject jSONObject) {
            int iOptInt = jSONObject.optInt("cypher", -1);
            if (iOptInt != -1 && iOptInt == 3) {
                String strGff = com.bytedance.sdk.component.utils.fxn.gff(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
                if (!TextUtils.isEmpty(strGff)) {
                    try {
                        return new JSONObject(strGff);
                    } catch (Throwable unused) {
                    }
                }
            }
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.hm
        public HandlerThread fxn(String str, int i) {
            return tw.fxn(str, i);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ums.fxn$2 */
    public static class AnonymousClass2 implements com.bytedance.sdk.openadsdk.iwp.fxn {

        /* renamed from: com.bytedance.sdk.openadsdk.ums.fxn$2$1 */
        public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("strategy_fetch");
                return fxnVar;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.ums.fxn$2$2 */
        public class C02292 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public C02292() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("strategy_fetch");
                return fxnVar;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.ums.fxn$2$3 */
        public class AnonymousClass3 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass3() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("strategy_fetch");
                return fxnVar;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.fxn
        public void fxn() {
            com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.ums.fxn.2.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("strategy_fetch");
                    return fxnVar;
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.fxn
        public void kg() {
            com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.ums.fxn.2.2
                public C02292() {
                }

                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("strategy_fetch");
                    return fxnVar;
                }
            });
            com.bytedance.sdk.openadsdk.bh.fxn.fxn().kg();
            com.bytedance.sdk.openadsdk.dx.fxn.gff.fxn().kg();
            ums.kg();
            HashMap map = new HashMap();
            String strFxn = fxn.fxn(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, "");
            if (!TextUtils.isEmpty(strFxn)) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, strFxn);
            }
            kg.kg().fxn(map);
        }

        @Override // com.bytedance.sdk.openadsdk.iwp.fxn
        public void fxn(int i, String str) {
            com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.ums.fxn.2.3
                public AnonymousClass3() {
                }

                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("strategy_fetch");
                    return fxnVar;
                }
            });
            ums.fxn(fxn.kg);
        }
    }

    public static int bh() {
        if (kg()) {
            return fxn("ad_load_and_render_opt", "webview_preload_cache_v3", 0);
        }
        return 0;
    }

    public static gff fxn(Context context, String str) {
        if (gff == null) {
            synchronized (fxn.class) {
                try {
                    if (gff == null) {
                        try {
                            gff gffVar = new gff(new hm() { // from class: com.bytedance.sdk.openadsdk.ums.fxn.1
                                final /* synthetic */ Context fxn;
                                final /* synthetic */ String kg;

                                public AnonymousClass1(Context context2, String str2) {
                                    context = context2;
                                    str = str2;
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.hm
                                public JSONObject bh() {
                                    try {
                                        JSONObject jSONObjectFxn = dgx.fxn(ke.fxn(rmu.fxn(), 0L));
                                        if (!jSONObjectFxn.has("app_id")) {
                                            if (!TextUtils.isEmpty(str)) {
                                                jSONObjectFxn.put("app_id", str);
                                            } else {
                                                if (TextUtils.isEmpty(jq.kg().hm())) {
                                                    return null;
                                                }
                                                jSONObjectFxn.put("app_id", jq.kg().hm());
                                            }
                                        }
                                        return com.bytedance.sdk.component.utils.fxn.fxn(jSONObjectFxn);
                                    } catch (Throwable th) {
                                        dx.gff("StrategyUtils", th.getMessage());
                                        return null;
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.hm
                                public ExecutorService fxn() {
                                    return yws.rb();
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.hm
                                public String gff() {
                                    return "pag_adn_strategy_center";
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.hm
                                public Handler hm() {
                                    return zu.kg();
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.hm
                                public Context kg() {
                                    Context context2 = context;
                                    return context2 != null ? context2 : rmu.fxn();
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.hm
                                public String rb() {
                                    String strFxn = qhf.fxn("/api/ad/union/sdk/strategies/adn", false, true);
                                    fxn.kg = strFxn;
                                    return strFxn;
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.hm
                                public Map<String, String> sg() throws JSONException {
                                    HashMap map = new HashMap();
                                    map.put(Command.HTTP_HEADER_USER_AGENT, qhf.hm());
                                    String strKg = com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
                                    if (!strKg.isEmpty()) {
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("ipv6", strKg);
                                        } catch (JSONException unused) {
                                        }
                                        JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new bx(PangleEncryptConstant.CryptDataScene.UNKNOWN));
                                        if (jSONObjectEncryptType4 != null) {
                                            map.put("transfer-param", jSONObjectEncryptType4.optString(PglCryptUtils.KEY_MESSAGE));
                                            if (jSONObjectEncryptType4.optInt("cypher") == 4) {
                                                map.put("cypher", "4");
                                            } else {
                                                map.put("cypher", "3");
                                            }
                                        }
                                    }
                                    try {
                                        map.put("x-pangle-target-idc", rlu.jt().vkm());
                                    } catch (Throwable unused2) {
                                    }
                                    return map;
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.hm
                                public JSONObject fxn(JSONObject jSONObject) {
                                    int iOptInt = jSONObject.optInt("cypher", -1);
                                    if (iOptInt != -1 && iOptInt == 3) {
                                        String strGff = com.bytedance.sdk.component.utils.fxn.gff(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
                                        if (!TextUtils.isEmpty(strGff)) {
                                            try {
                                                return new JSONObject(strGff);
                                            } catch (Throwable unused) {
                                            }
                                        }
                                    }
                                    return jSONObject;
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.hm
                                public HandlerThread fxn(String str2, int i) {
                                    return tw.fxn(str2, i);
                                }
                            });
                            gff = gffVar;
                            gffVar.fxn(new com.bytedance.sdk.openadsdk.iwp.fxn() { // from class: com.bytedance.sdk.openadsdk.ums.fxn.2

                                /* renamed from: com.bytedance.sdk.openadsdk.ums.fxn$2$1 */
                                public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
                                    public AnonymousClass1() {
                                    }

                                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                        fxnVar.kg("strategy_fetch");
                                        return fxnVar;
                                    }
                                }

                                /* renamed from: com.bytedance.sdk.openadsdk.ums.fxn$2$2 */
                                public class C02292 implements com.bytedance.sdk.openadsdk.rmu.hm {
                                    public C02292() {
                                    }

                                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                        fxnVar.kg("strategy_fetch");
                                        return fxnVar;
                                    }
                                }

                                /* renamed from: com.bytedance.sdk.openadsdk.ums.fxn$2$3 */
                                public class AnonymousClass3 implements com.bytedance.sdk.openadsdk.rmu.hm {
                                    public AnonymousClass3() {
                                    }

                                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                        fxnVar.kg("strategy_fetch");
                                        return fxnVar;
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.fxn
                                public void fxn() {
                                    com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.ums.fxn.2.1
                                        public AnonymousClass1() {
                                        }

                                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                            fxnVar.kg("strategy_fetch");
                                            return fxnVar;
                                        }
                                    });
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.fxn
                                public void kg() {
                                    com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.ums.fxn.2.2
                                        public C02292() {
                                        }

                                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                            fxnVar.kg("strategy_fetch");
                                            return fxnVar;
                                        }
                                    });
                                    com.bytedance.sdk.openadsdk.bh.fxn.fxn().kg();
                                    com.bytedance.sdk.openadsdk.dx.fxn.gff.fxn().kg();
                                    ums.kg();
                                    HashMap map = new HashMap();
                                    String strFxn = fxn.fxn(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, "");
                                    if (!TextUtils.isEmpty(strFxn)) {
                                        map.put(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, strFxn);
                                    }
                                    kg.kg().fxn(map);
                                }

                                @Override // com.bytedance.sdk.openadsdk.iwp.fxn
                                public void fxn(int i, String str2) {
                                    com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.ums.fxn.2.3
                                        public AnonymousClass3() {
                                        }

                                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                            fxnVar.kg("strategy_fetch");
                                            return fxnVar;
                                        }
                                    });
                                    ums.fxn(fxn.kg);
                                }
                            });
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return gff;
    }

    public static boolean gff() {
        return kg() && fxn("ad_load_and_render_opt", "thread_switch_opt", 0) == 1;
    }

    public static boolean hm() {
        return kg() && fxn("ad_load_and_render_opt", "sync_barrier_switch_opt", 0) == 1;
    }

    public static boolean kg() {
        return fxn("ad_load_and_render_opt", "enable", 0) == 1;
    }

    public static int rb() {
        if (kg()) {
            return fxn("ad_load_and_render_opt", "webview_preload_cache", 0);
        }
        return 0;
    }

    public static boolean sg() {
        return fxn("jsb_opt_enable", 0) == 1;
    }

    private static gff tw() {
        return fxn(rmu.fxn(), jq.kg().hm());
    }

    public static int fxn(String str, int i) {
        gff gffVarTw = tw();
        return gffVarTw != null ? gffVarTw.fxn(str, i) : i;
    }

    public static boolean fxn(String str, boolean z) {
        gff gffVarTw = tw();
        return gffVarTw != null ? gffVarTw.fxn(str, z) : z;
    }

    public static String fxn(String str, String str2) {
        gff gffVarTw = tw();
        return gffVarTw != null ? gffVarTw.fxn(str, str2) : str2;
    }

    public static int fxn(String str, String str2, int i) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str3 = str + "_" + str2;
            ConcurrentHashMap<String, Object> concurrentHashMap = fxn;
            Object obj = concurrentHashMap.get(str3);
            if (obj != null && (obj instanceof Integer)) {
                return ((Integer) obj).intValue();
            }
            try {
                String strFxn = tw().fxn(str, "");
                if (!TextUtils.isEmpty(strFxn)) {
                    int iOptInt = new JSONObject(strFxn).optInt(str2, i);
                    concurrentHashMap.put(str3, Integer.valueOf(iOptInt));
                    return iOptInt;
                }
            } catch (Throwable th) {
                dx.gff("StrategyUtils", th.getMessage());
            }
        }
        return i;
    }

    public static String fxn(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str4 = str + "_" + str2;
            ConcurrentHashMap<String, Object> concurrentHashMap = fxn;
            Object obj = concurrentHashMap.get(str4);
            if (obj != null && (obj instanceof String)) {
                return (String) obj;
            }
            try {
                String strFxn = tw().fxn(str, "");
                if (!TextUtils.isEmpty(strFxn)) {
                    String strOptString = new JSONObject(strFxn).optString(str2, str3);
                    concurrentHashMap.put(str4, strOptString);
                    return strOptString;
                }
            } catch (Throwable th) {
                dx.gff("StrategyUtils", th.getMessage());
            }
        }
        return str3;
    }

    public static void fxn() {
        gff gffVarTw = tw();
        if (gffVarTw != null) {
            gffVarTw.fxn();
        }
    }
}
