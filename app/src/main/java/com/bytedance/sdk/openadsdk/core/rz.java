package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rz implements ax {
    private static final Map<Integer, String> gff = new HashMap<Integer, String>(12) { // from class: com.bytedance.sdk.openadsdk.core.rz.1
        {
            put(1, "abtest");
            put(2, "user_data");
            put(3, "gaid");
            put(4, "apk-sign");
            put(5, "screen_scale");
            put(6, "app_set_id_scope");
            put(7, "app_set_id");
            put(8, "installed_source");
            put(9, "app_running_time");
            put(10, "vendor");
            put(11, "model");
            put(12, "user_agent_device");
            put(13, "user_agent_webview");
            put(14, "sys_compiling_time");
            put(15, "sec_did");
            put(16, "url");
            put(17, "X-Argus");
            put(18, "X-Ladon");
            put(19, "X-Khronos");
            put(20, "X-Gorgon");
            put(21, "pangle_m");
            put(22, "screen_height");
            put(23, "screen_width");
            put(24, "rom_version");
            put(25, "carrier_name");
            put(26, "os_version");
            put(27, "conn_type");
            put(28, "boot");
            put(29, "feature_data");
            put(30, "t_ver");
            put(31, "aab");
            put(32, "w_ver");
            put(33, "is_fold");
            put(34, "abi");
            put(35, "is_multi");
        }
    };
    String fxn = "com.union_test.internationad";
    String kg = "8025677";
    private int hm = 0;

    public static void bh() {
        try {
            com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.rz.2
                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("bidding_token");
                    return fxnVar;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("TTAdManagerImpl", th.getMessage());
        }
    }

    private boolean jq() {
        return "TX".equals(com.bytedance.sdk.openadsdk.core.settings.rlu.jt().ils()) || TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.rlu.jt().ils());
    }

    public static void sg() {
        try {
            com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.rz.3
                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("bidding_token");
                    return fxnVar;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("TTAdManagerImpl", th.getMessage());
        }
    }

    public static void tw() {
        try {
            com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.rz.4
                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("bidding_token");
                    return fxnVar;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("TTAdManagerImpl", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public String gff() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    /* renamed from: hm, reason: merged with bridge method [inline-methods] */
    public rz fxn(String str) throws JSONException {
        jq.kg().fxn(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    /* renamed from: rb, reason: merged with bridge method [inline-methods] */
    public rz kg(String str) {
        jq.kg().gff(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public ax fxn(int i) {
        jq.kg().bh(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public ax gff(int i) {
        this.hm = i;
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public int hm() {
        return this.hm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public ax kg(int i) {
        jq.kg().hm(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public ax rb(int i) {
        jq.kg().rb(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public ax fxn() {
        com.bytedance.sdk.component.utils.ckl.fxn("PangleSDK-7602");
        com.bykv.vk.openvk.fxn.fxn.fxn.sg.gff.fxn("PangleSDK-7602");
        com.bytedance.sdk.component.utils.dx.fxn("PangleSDK-7602");
        com.bytedance.sdk.component.utils.ckl.kg();
        com.bytedance.sdk.component.sg.fxn.fxn();
        com.bykv.vk.openvk.fxn.fxn.fxn.sg.gff.fxn();
        com.bytedance.sdk.component.utils.dx.fxn();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public ax gff(String str) {
        jq.kg().tw(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public ax hm(int i) {
        jq.kg().gff(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public int kg() {
        return jq.kg().hie();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public int rb() {
        return jq.kg().dgx();
    }

    private JSONObject kg(PAGBiddingRequest pAGBiddingRequest) {
        try {
            PAGBannerSize bannerSize = pAGBiddingRequest.getBannerSize();
            if (bannerSize != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("width", bannerSize.getWidth());
                if (bannerSize.getType() == 3) {
                    jSONObject.put("height", bannerSize.getMaxHeight());
                } else {
                    jSONObject.put("height", bannerSize.getHeight());
                }
                jSONObject.put("type", bannerSize.getType());
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        if (com.bytedance.sdk.openadsdk.core.rmu.hm().zn(r4) == false) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[Catch: all -> 0x02b9, TryCatch #0 {all -> 0x02b9, blocks: (B:3:0x0008, B:5:0x0015, B:7:0x001b, B:9:0x0021, B:11:0x002f, B:18:0x004a, B:20:0x004e, B:22:0x0058, B:24:0x005c, B:27:0x007e, B:28:0x0092, B:30:0x00ad, B:34:0x00cc, B:33:0x00bb, B:35:0x00d3, B:37:0x00eb, B:41:0x0102, B:43:0x011f, B:45:0x012c, B:46:0x0135, B:48:0x0205, B:49:0x0215, B:52:0x0231, B:54:0x023c, B:55:0x024e, B:57:0x025b, B:61:0x026a, B:63:0x0270, B:65:0x027d, B:66:0x0293, B:68:0x0299, B:69:0x029c, B:71:0x02a2, B:72:0x02ae, B:38:0x00f1, B:40:0x00fd, B:14:0x003a, B:16:0x0040), top: B:76:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[Catch: all -> 0x02b9, TryCatch #0 {all -> 0x02b9, blocks: (B:3:0x0008, B:5:0x0015, B:7:0x001b, B:9:0x0021, B:11:0x002f, B:18:0x004a, B:20:0x004e, B:22:0x0058, B:24:0x005c, B:27:0x007e, B:28:0x0092, B:30:0x00ad, B:34:0x00cc, B:33:0x00bb, B:35:0x00d3, B:37:0x00eb, B:41:0x0102, B:43:0x011f, B:45:0x012c, B:46:0x0135, B:48:0x0205, B:49:0x0215, B:52:0x0231, B:54:0x023c, B:55:0x024e, B:57:0x025b, B:61:0x026a, B:63:0x0270, B:65:0x027d, B:66:0x0293, B:68:0x0299, B:69:0x029c, B:71:0x02a2, B:72:0x02ae, B:38:0x00f1, B:40:0x00fd, B:14:0x003a, B:16:0x0040), top: B:76:0x0008 }] */
    @Override // com.bytedance.sdk.openadsdk.core.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String fxn(com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest r15) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.rz.fxn(com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest):java.lang.String");
    }

    private JSONObject fxn(JSONObject jSONObject, boolean z) {
        JSONObject jSONObjectFxn;
        if (z) {
            jSONObjectFxn = PangleEncryptManager.encryptType4(jSONObject, new bx(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN));
            uhw.fxn(jSONObjectFxn);
        } else {
            jSONObjectFxn = com.bytedance.sdk.component.utils.fxn.fxn(jSONObject);
        }
        return jSONObjectFxn != null ? jSONObjectFxn : new JSONObject();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax
    public boolean fxn(String str, int i, String str2, String str3, String str4) {
        if (!this.fxn.equals(rmu.fxn().getPackageName()) || !this.kg.equals(jq.kg().hm()) || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            com.bytedance.sdk.openadsdk.component.reward.hie.fxn(str, i, str2, str3, str4);
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }
}
