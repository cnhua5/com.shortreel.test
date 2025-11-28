package com.bytedance.sdk.openadsdk.component.hm;

import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.ckl.fxn.hm;
import com.bytedance.sdk.openadsdk.ckl.gff;
import com.bytedance.sdk.openadsdk.ckl.kg;
import com.bytedance.sdk.openadsdk.core.model.ci;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.swx;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    public static void fxn(final int i, final int i2) {
        gff.fxn("openad_load_ad_timeout", false, new kg() { // from class: com.bytedance.sdk.openadsdk.component.hm.fxn.1
            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i);
                jSONObject.put("user_timeout_time", i2);
                return hm.kg().fxn("openad_load_ad_timeout").kg(jSONObject.toString());
            }
        });
    }

    public static void kg(jz jzVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", jz.rb(jzVar) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e) {
            dx.fxn("TTAppOpenAdReport", "reportCacheLoss json error", e);
        }
        com.bytedance.sdk.openadsdk.hm.gff.gff(jzVar, "cache_loss", jSONObject);
    }

    public static void fxn(jz jzVar, int i, int i2, float f) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            fxn(jSONObject, jzVar);
            jSONObject.put("openad_creative_type", jz.rb(jzVar) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("total_time", f);
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jSONObject, i2, i);
        } catch (JSONException e) {
            dx.fxn("TTAppOpenAdReport", "reportSkip json error", e);
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "skip", i, jSONObject);
    }

    public static void kg(jz jzVar, long j, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("size", jzVar.zc().rb());
            jSONObject.put("video_duration", jzVar.zc().bh());
            jSONObject.put("order", z ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "download_video_duration", j, jSONObject);
    }

    public static void fxn(jz jzVar, long j, float f, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            fxn(jSONObject, jzVar);
            jSONObject.put("openad_creative_type", jz.rb(jzVar) ? "video_normal_ad" : "image_normal_ad");
            if (z) {
                double d = f;
                jSONObject.put("video_duration", d);
                jSONObject.put("video_percent", (int) (((j * 1.0d) / 10.0d) / d));
            } else {
                jSONObject.put("image_duration", f);
            }
        } catch (JSONException e) {
            dx.fxn("TTAppOpenAdReport", "reportDestroy json error", e);
        }
        com.bytedance.sdk.openadsdk.hm.gff.gff(jzVar, "destroy", jSONObject);
    }

    public static void fxn(jz jzVar) {
        com.bytedance.sdk.openadsdk.hm.gff.gff(jzVar, "cache_expire", (JSONObject) null);
    }

    public static void fxn(jz jzVar, long j, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order", z ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "download_image_duration", j, jSONObject);
    }

    public static void fxn(jz jzVar, int i, ci ciVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        long jBh = 0;
        try {
            jSONObject.put("openad_creative_type", jz.rb(jzVar) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i);
            if (ciVar != null) {
                ciVar.kg(swx.kg());
                fxn(jSONObject, jzVar);
                jSONObject.put("client_start_time", ciVar.kg());
                jSONObject.put("sever_time", ciVar.hm());
                jSONObject.put("network_time", ciVar.gff());
                jSONObject.put("client_end_time", ciVar.rb());
                jSONObject.put("download_resource_duration", ciVar.sg());
                jSONObject.put("resource_source", ciVar.tw());
                jSONObject.put("is_bidding", ciVar.fxn ? 1 : 0);
                if (ciVar.fxn) {
                    jSONObject.put("load_wait_time", ciVar.kg);
                }
                jBh = ciVar.bh();
            }
        } catch (JSONException e) {
            dx.fxn("TTAppOpenAdReport", "reportLoadNetDuration json error", e);
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "load_net_duration", jBh, jSONObject);
    }

    public static void fxn(jz jzVar, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            fxn(jSONObject, jzVar);
            jSONObject.put("openad_creative_type", jz.rb(jzVar) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException unused) {
            dx.gff("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "load_cache_duration", j, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void fxn(org.json.JSONObject r1, com.bytedance.sdk.openadsdk.core.model.jz r2) throws org.json.JSONException {
        /*
            java.lang.String r0 = "is_icon_only"
            if (r2 == 0) goto Lc
            boolean r2 = r2.ke()     // Catch: org.json.JSONException -> L11
            if (r2 == 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L11
            return
        L11:
            r1 = move-exception
            java.lang.String r2 = "TTAppOpenAdReport"
            java.lang.String r1 = r1.getMessage()
            com.bytedance.sdk.component.utils.dx.gff(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(org.json.JSONObject, com.bytedance.sdk.openadsdk.core.model.jz):void");
    }
}
