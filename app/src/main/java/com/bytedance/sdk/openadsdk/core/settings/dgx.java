package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.ke;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.ci;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ggo;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.ums;
import com.chartboost.sdk.privacy.model.GDPR;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.foundation.download.Command;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class dgx extends com.bytedance.sdk.component.tw.tw {
    private final fxn fxn;
    private final Set<rb> gff;
    private final hie kg;

    public interface fxn {
        void fxn(boolean z);
    }

    public dgx(fxn fxnVar, hie hieVar, rb... rbVarArr) {
        super("SetF");
        HashSet hashSet = new HashSet();
        this.gff = hashSet;
        this.fxn = fxnVar;
        this.kg = hieVar;
        hashSet.addAll(Arrays.asList(rbVarArr));
    }

    private JSONObject kg(JSONObject jSONObject) {
        return com.bytedance.sdk.component.utils.fxn.fxn(jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        Log.d("TTAD.SdkSettingsFetch", "Start Try");
        int iFxn = ke.fxn(rmu.fxn(), 0L);
        if (iFxn == 0) {
            Log.d("TTAD.SdkSettingsFetch", "No net");
            this.fxn.fxn(false);
            return;
        }
        JSONObject jSONObjectFxn = fxn(iFxn);
        com.bytedance.sdk.component.sg.kg.hm hmVarKg = com.bytedance.sdk.openadsdk.je.kg.kg().gff().kg();
        try {
            hmVarKg.kg(com.bytedance.sdk.openadsdk.tw.hm.fxn(hmVarKg, qhf.fxn("/api/ad/union/sdk/settings/", false, true)));
            hmVarKg.kg(Command.HTTP_HEADER_USER_AGENT, qhf.hm());
        } catch (Exception unused) {
        }
        String string = kg(jSONObjectFxn).toString();
        if (rmu.hm().kee() && ci.fxn().hm() == 1) {
            qhf.fxn("Pangle_Debug_Mode", string, rmu.fxn());
        }
        hmVarKg.fxn(string, rmu.hm().ckl());
        hmVarKg.fxn(6);
        hmVarKg.fxn("setting");
        com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.settings.dgx.1
            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("settings_fetch");
                return fxnVar;
            }
        });
        hmVarKg.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.settings.dgx.2
            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                JSONObject jSONObject;
                int iOptInt;
                int iFxn2 = kgVar.fxn();
                String strHm = kgVar.hm();
                if (rmu.hm().kee() && ci.fxn().hm() == 1) {
                    qhf.fxn("Pangle_Debug_Mode", strHm, rmu.fxn());
                }
                if (!kgVar.bh() || TextUtils.isEmpty(strHm)) {
                    com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.settings.dgx.2.2
                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar.kg("settings_fetch");
                            return fxnVar;
                        }
                    });
                    if (gffVar != null) {
                        ums.fxn(gffVar.hm());
                    }
                } else {
                    String strGff = null;
                    try {
                        jSONObject = new JSONObject(strHm);
                    } catch (JSONException unused2) {
                        jSONObject = null;
                    }
                    if (jSONObject != null && (iOptInt = jSONObject.optInt("cypher", -1)) != -1) {
                        if (iOptInt == 3) {
                            strGff = com.bytedance.sdk.component.utils.fxn.gff(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
                            if (!TextUtils.isEmpty(strGff)) {
                                try {
                                    jSONObject = new JSONObject(strGff);
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                        try {
                            dgx.this.fxn(strGff, kgVar.gff());
                        } catch (Throwable unused4) {
                        }
                        try {
                            dgx.this.fxn(jSONObject);
                            rmu.hm().fxn(System.currentTimeMillis());
                            com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.settings.dgx.2.1
                                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                    fxnVar.kg("settings_fetch");
                                    return fxnVar;
                                }
                            });
                            ums.kg();
                        } catch (Throwable unused5) {
                        }
                        dgx.this.fxn.fxn(true);
                        return;
                    }
                }
                if (!kgVar.bh()) {
                    com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("settings_fetch", gffVar.hm(), iFxn2, kgVar.kg());
                }
                dgx.this.fxn.fxn(false);
            }

            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                dgx.this.fxn.fxn(false);
                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.settings.dgx.2.3
                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("settings_fetch");
                        return fxnVar;
                    }
                });
                if (gffVar != null) {
                    ums.fxn(gffVar.hm());
                    com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("settings_fetch", gffVar.hm(), -1, iOException != null ? iOException.getMessage() : null);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.dgx.kg(com.bytedance.sdk.openadsdk.core.mvp.fxn(rmu.fxn()));
        DeviceUtils.mvp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(String str, Map<String, String> map) {
        int i = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                HashMap map2 = new HashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        map2.put(key.toLowerCase(Locale.US), entry.getValue());
                    }
                }
                String str2 = (String) map2.get("active-control");
                if (str2 != null) {
                    int i2 = Integer.parseInt(str2);
                    String str3 = (String) map2.get("ts");
                    if (str3 != null) {
                        long j = Long.parseLong(str3);
                        String str4 = (String) map2.get(t.s);
                        String strFxn = com.bykv.vk.openvk.fxn.fxn.fxn.sg.kg.fxn(str + i2 + j);
                        if (strFxn != null) {
                            if (strFxn.equalsIgnoreCase(str4)) {
                                i = i2;
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        jq.fxn(i);
    }

    public static JSONObject fxn(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            bh bhVarHm = rmu.hm();
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("device_city", qhf.jz());
            com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().fxn(jSONObject);
            jSONObject.put(GDPR.GDPR_STANDARD, com.bytedance.sdk.openadsdk.core.jq.kg().hie());
            jSONObject.put("pa_consent", com.bytedance.sdk.openadsdk.core.jq.kg().dgx());
            if (bhVarHm.ke("mcc")) {
                jSONObject.put("mcc", ggo.kg());
            }
            Context contextFxn = rmu.fxn();
            jSONObject.put("conn_type", qhf.sg(i));
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("language", com.bytedance.sdk.openadsdk.core.mvp.kg());
            jSONObject.put("time_zone", qhf.ke());
            jSONObject.put("package_name", qhf.bh());
            jSONObject.put(m.nom, qhf.fxn() ? 1 : 2);
            jSONObject.put("app_version", qhf.tw());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.mvp.gff(contextFxn));
            String strHm = com.bytedance.sdk.openadsdk.core.jq.kg().hm();
            if (strHm != null) {
                jSONObject.put("app_id", strHm);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (strHm != null) {
                strConcat = strHm.concat(String.valueOf(jCurrentTimeMillis)).concat(BuildConfig.VERSION_NAME);
            }
            jSONObject.put("req_sign", com.bytedance.sdk.component.utils.rb.fxn(strConcat));
            jSONObject.put("tcstring", rlu.gff(contextFxn));
            jSONObject.put("tcf_gdpr", rlu.kg(contextFxn));
            jSONObject.put("lmt", DeviceUtils.gff());
            jSONObject.put("locale_language", DeviceUtils.hm());
            jSONObject.put("channel", "main");
            JSONObject jSONObjectRb = bhVarHm.rb();
            if (jSONObjectRb != null) {
                jSONObject.put("digest", jSONObjectRb);
            }
            jSONObject.put("data_time", bhVarHm.bh());
            jSONObject.put("app_set_id_scope", hm.kg());
            jSONObject.put("app_set_id", hm.gff());
            jSONObject.put("installed_source", hm.hm());
            if (bhVarHm.ke("gaid")) {
                jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, com.bytedance.sdk.openadsdk.core.mvp.fxn(rmu.fxn()));
            }
            jSONObject.put("gaid", com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().kg());
            String strSg = com.bytedance.sdk.openadsdk.core.jq.kg().sg();
            if (!TextUtils.isEmpty(strSg)) {
                jSONObject.put("mediation", strSg);
            }
            jSONObject.put("device", DeviceUtils.fxn(contextFxn, true));
            jSONObject.put("adx_id", com.bytedance.sdk.openadsdk.core.jq.kg().bx());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public boolean fxn(@NonNull JSONObject jSONObject) throws Throwable {
        this.kg.fxn(jSONObject);
        for (rb rbVar : this.gff) {
            if (rbVar != null) {
                rbVar.fxn(jSONObject);
            }
        }
        return this.kg.gff;
    }

    public static boolean fxn() {
        return BinderPoolService.fxn;
    }
}
