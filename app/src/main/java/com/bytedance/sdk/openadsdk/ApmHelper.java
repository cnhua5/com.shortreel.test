package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.CustomRequestHeader;
import com.apm.insight.MonitorCrash;
import com.apm.insight.Npth;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.bx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.bh;
import com.bytedance.sdk.openadsdk.multipro.hm.hm;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.foundation.o0.on;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ApmHelper {
    private static fxn bh = null;
    private static volatile boolean fxn = false;
    private static String gff;
    private static boolean hm;
    private static final AtomicBoolean kg = new AtomicBoolean(false);
    private static kg rb;

    public static class fxn {
        public final String fxn;
        public final Throwable gff;
        public final String kg;

        public fxn(String str, String str2, Throwable th) {
            this.fxn = str;
            this.kg = str2;
            this.gff = th;
        }
    }

    public interface kg {
        void fxn(String str, String str2, Throwable th);
    }

    @NonNull
    public static Pair<String, String> generateRequestHeader() throws JSONException {
        String string = "";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("gaid", com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().kg());
            jSONObject.put("ipv6", hm.kg("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, ""));
            jSONObject.put("region", rmu.hm().ils());
        } catch (JSONException unused) {
        }
        JSONObject jSONObjectEncryptType4WithNoWrapBase64 = PangleEncryptManager.encryptType4WithNoWrapBase64(jSONObject, new bx(PangleEncryptConstant.CryptDataScene.UNKNOWN));
        String str = "0";
        if (jSONObjectEncryptType4WithNoWrapBase64 != null) {
            int iOptInt = jSONObjectEncryptType4WithNoWrapBase64.optInt("cypher");
            if (iOptInt == 4) {
                string = jSONObjectEncryptType4WithNoWrapBase64.optString(PglCryptUtils.KEY_MESSAGE);
                str = "4";
            } else if (iOptInt == 3) {
                string = jSONObjectEncryptType4WithNoWrapBase64.optString(PglCryptUtils.KEY_MESSAGE);
                str = "3";
            } else {
                string = jSONObject.toString();
            }
        }
        return new Pair<>(str, string);
    }

    public static void initApm(final Context context, final InitConfig initConfig) {
        if (kg.compareAndSet(false, true) && !fxn) {
            yws.fxn(new tw("init-apm") { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!ApmHelper.fxn) {
                        bh bhVarHm = rmu.hm();
                        boolean unused = ApmHelper.hm = bhVarHm.wc();
                        String strJe = qhf.je();
                        if (ApmHelper.hm && !TextUtils.isEmpty(strJe)) {
                            String unused2 = ApmHelper.gff = initConfig.getAppId();
                            String[] strArr = {"com.bytedance.sdk.component", "com.bytedance.sdk.mediation", BuildConfig.LIBRARY_PACKAGE_NAME, "com.com.bytedance.overseas.sdk", "com.pgl.ssdk", "com.bykv.vk", "com.iab.omid.library.bytedance2", "com.bytedance.adsdk"};
                            String strFxn = mvp.fxn(context);
                            try {
                                Npth.setCrashWaitTime(com.bytedance.sdk.openadsdk.ums.fxn.fxn("apm_crash_wait_time", 10000));
                                Npth.enableLoopMonitor(false);
                                Npth.enableAnrInfo(false);
                                Npth.enableNativeDump(false);
                                Npth.enableActivityDump(false);
                                Npth.enableMessageDump(false);
                                MonitorCrash.setCustomRequestHeaderCallback(new CustomRequestHeader() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.1
                                    @Override // com.apm.insight.CustomRequestHeader
                                    public void addRequestHeader(HttpURLConnection httpURLConnection) throws JSONException {
                                        Pair<String, String> pairGenerateRequestHeader = ApmHelper.generateRequestHeader();
                                        httpURLConnection.setRequestProperty("cypher", (String) pairGenerateRequestHeader.first);
                                        httpURLConnection.setRequestProperty("transfer-param", (String) pairGenerateRequestHeader.second);
                                        httpURLConnection.setRequestProperty("x-pangle-target-idc", rmu.hm().vkm());
                                    }
                                });
                                final MonitorCrash monitorCrashInitSDK = MonitorCrash.initSDK(context, "10000001", 7602L, BuildConfig.VERSION_NAME, strArr);
                                monitorCrashInitSDK.setCustomDataCallback(new AttachUserData() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.2
                                    @Override // com.apm.insight.AttachUserData
                                    @Nullable
                                    public Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                                        Map<? extends String, ? extends String> mapTw = ApmHelper.tw();
                                        if (mapTw.containsKey("render_type")) {
                                            monitorCrashInitSDK.addTags("render_type", mapTw.get("render_type"));
                                            return mapTw;
                                        }
                                        monitorCrashInitSDK.addTags("render_type", PerfUtils.RANDOM_ID);
                                        return mapTw;
                                    }
                                });
                                if (bhVarHm.kwn()) {
                                    monitorCrashInitSDK.config().setSoList(new String[]{"libnms.so", "libtobEmbedPagEncrypt.so", "tt_ugen_layout.so"});
                                }
                                monitorCrashInitSDK.config().setDeviceId(strFxn);
                                monitorCrashInitSDK.setReportUrl(strJe);
                                monitorCrashInitSDK.addTags("host_appid", ApmHelper.gff);
                                monitorCrashInitSDK.addTags("sdk_version", BuildConfig.VERSION_NAME);
                                kg unused3 = ApmHelper.rb = new kg() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.3
                                    @Override // com.bytedance.sdk.openadsdk.ApmHelper.kg
                                    public void fxn(String str, String str2, Throwable th) {
                                        monitorCrashInitSDK.reportCustomErr(str, str2, th);
                                    }
                                };
                                boolean unused4 = ApmHelper.fxn = true;
                                ApmHelper.gff(strFxn, strJe);
                                fxn fxnVar = ApmHelper.bh;
                                fxn unused5 = ApmHelper.bh = null;
                                if (fxnVar != null) {
                                    ApmHelper.rb.fxn(fxnVar.fxn, fxnVar.kg, fxnVar.gff);
                                }
                            } catch (Throwable unused6) {
                                boolean unused7 = ApmHelper.fxn = false;
                            }
                        }
                    }
                    ApmHelper.kg.set(false);
                }
            });
        }
    }

    public static boolean isIsInit() {
        return fxn;
    }

    public static void reportCustomError(String str, String str2, Throwable th) {
        kg kgVar = rb;
        if (kgVar != null) {
            kgVar.fxn(str, str2, th);
        } else {
            bh = new fxn(str, str2, th);
        }
    }

    public static void reportPvFromBackGround() throws JSONException {
        if (hm) {
            kg(mvp.fxn(rmu.fxn()), qhf.je());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> tw() {
        HashMap map = new HashMap();
        jz jzVarKg = com.bytedance.sdk.openadsdk.utils.kg.kg();
        if (jzVarKg != null) {
            map.put("adType", String.valueOf(jzVarKg.va()));
            map.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, String.valueOf(jzVarKg.sp()));
            map.put("cid", jzVarKg.gq());
            map.put("reqId", jzVarKg.etc());
            map.put("rit", jzVarKg.ci(PerfUtils.NATIVE_SECURITY_SESSION_ID));
            int iBfa = jzVarKg.bfa();
            if (jzVarKg.qn() != 2) {
                iBfa = -1;
            }
            map.put("render_type", String.valueOf(iBfa));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void gff(String str, String str2) throws JSONException {
        kg(str, str2);
    }

    private static void kg(String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        rmu.gff().fxn(kg(str), "https://" + str2 + "/monitor/collect/c/session?version_code=7602&device_platform=android&aid=10000001");
    }

    private static JSONObject kg(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject3.put("host_app_id", gff);
            jSONObject2.putOpt("custom", jSONObject3);
            jSONObject2.put("os", "Android");
            jSONObject2.put("os_version", Build.VERSION.RELEASE);
            jSONObject2.put("device_model", Build.MODEL);
            jSONObject2.put("device_brand", Build.BRAND);
            jSONObject2.put("sdk_version_name", "0.0.5");
            jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, "10000001");
            jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, BuildConfig.VERSION_CODE);
            jSONObject2.put("bd_did", str);
            jSONObject.putOpt("apm_id", "20000001");
            jSONObject.putOpt(on.mm, jSONObject2);
            jSONObject.putOpt("local_time", Long.valueOf(System.currentTimeMillis()));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject().put("local_time_ms", System.currentTimeMillis()));
            jSONObject.putOpt("launch", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            dx.gff("ApmHelper", e.getMessage());
            return jSONObject;
        }
    }
}
