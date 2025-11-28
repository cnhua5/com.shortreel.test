package com.mbridge.msdk.splash.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.g;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.expressad.foundation.o0.oo0;
import com.thinkup.expressad.mbbanner.o.m.n;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a {
    public static void a(CampaignEx campaignEx, String str, String str2) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(str2) || !campaignEx.isMraid()) {
                    return;
                }
                new h(c.m().d()).a(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), str, str2, campaignEx.isBidCampaign());
            } catch (Exception e) {
                p0.b("SplashReport", e.getMessage());
            }
        }
    }

    public static void b(String str, CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", n.o);
                jSONObject.put("unit_id", str);
                jSONObject.put("cid", campaignEx.getId());
                jSONObject.put("rid", campaignEx.getRequestId());
                jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                jSONObject.put("creative_id", campaignEx.getCreativeId());
                jSONObject.put("hb", campaignEx.isBidCampaign() ? 1 : 0);
                jSONObject.put("network_type", l0.s(c.m().d()));
                d.b().a(jSONObject);
            } catch (Throwable th) {
                p0.b("SplashReport", th.getMessage());
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (campaignEx.isMraid()) {
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                    nVar.n(campaignEx.getRequestId());
                    nVar.o(campaignEx.getRequestIdNotice());
                    nVar.b(campaignEx.getId());
                    nVar.b(campaignEx.isMraid() ? com.mbridge.msdk.foundation.entity.n.N : com.mbridge.msdk.foundation.entity.n.O);
                    g.d(nVar, context.getApplicationContext(), str);
                }
            } catch (Exception e) {
                p0.b("SplashReport", e.getMessage());
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, long j, int i) {
        if (campaignEx != null) {
            try {
                if (campaignEx.isMraid()) {
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                    nVar.n(campaignEx.getRequestId());
                    nVar.o(campaignEx.getRequestIdNotice());
                    nVar.b(campaignEx.getId());
                    nVar.d(i);
                    nVar.e(String.valueOf(System.currentTimeMillis() - j));
                    nVar.g("");
                    nVar.m(str2);
                    nVar.a("6");
                    nVar.b(com.mbridge.msdk.foundation.entity.n.N);
                    g.b(nVar, str, campaignEx);
                }
            } catch (Exception e) {
                p0.b("SplashReport", e.getMessage());
            }
        }
    }

    public static void a(String str, CampaignEx campaignEx) {
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n(oo0.o0o, campaignEx.getId(), campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), str, l0.s(c.m().d()));
        nVar.b(com.mbridge.msdk.foundation.entity.n.N);
        g.b(nVar, c.m().d(), str);
    }

    public static void a(String str, CampaignEx campaignEx, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (campaignEx.isBidCampaign()) {
                jSONObject.put("hb", 1);
            }
            jSONObject.put("key", "2000070");
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("cid", campaignEx.getId());
            jSONObject.put("unit_id", str);
            jSONObject.put("click_url", str2);
            jSONObject.put("network_type", String.valueOf(l0.s(c.m().d())));
            d.b().a(jSONObject);
        } catch (Exception e) {
            p0.b("SplashReport", e.getMessage());
        }
    }

    public static void a(int i, String str, String str2, CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", n.m);
                jSONObject.put("unit_id", str2);
                jSONObject.put("cid", campaignEx.getId());
                jSONObject.put("rid", campaignEx.getRequestId());
                jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                jSONObject.put("creative_id", campaignEx.getCreativeId());
                jSONObject.put("hb", campaignEx.isBidCampaign() ? 1 : 0);
                jSONObject.put("network_type", l0.s(c.m().d()));
                jSONObject.put("result", i);
                jSONObject.put("reason", str);
                d.b().a(jSONObject);
            } catch (Throwable th) {
                p0.b("SplashReport", th.getMessage());
            }
        }
    }

    public static void a(String str, int i, CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", n.n);
                jSONObject.put("unit_id", str);
                jSONObject.put("cid", campaignEx.getId());
                jSONObject.put("rid", campaignEx.getRequestId());
                jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                jSONObject.put("creative_id", campaignEx.getCreativeId());
                jSONObject.put("hb", campaignEx.isBidCampaign() ? 1 : 0);
                jSONObject.put("network_type", l0.s(c.m().d()));
                jSONObject.put("close_type", i);
                d.b().a(jSONObject);
            } catch (Throwable th) {
                p0.b("SplashReport", th.getMessage());
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().d() == null) {
            return;
        }
        com.mbridge.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().d(), false, false);
    }

    public static void a(CampaignEx campaignEx, String str, int i, int i2, int i3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("flb_size", i2);
                jSONObject.put(TextureRenderKeys.KEY_IS_X, i);
                jSONObject.put("flb_type", i3);
            } catch (JSONException e) {
                p0.b("SplashReport", "e:" + e.getMessage());
            }
            j.b(c.m().d(), campaignEx, str, jSONObject.toString());
        } catch (Exception e2) {
            p0.b("SplashReport", e2.getMessage());
        }
    }

    public static void a(CampaignEx campaignEx, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "2000092");
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("cid", campaignEx.getId());
            jSONObject.put("unit_id", str);
            jSONObject.put("network_type", String.valueOf(l0.s(c.m().d())));
            d.b().a(jSONObject);
        } catch (Exception e) {
            p0.b("SplashReport", e.getMessage());
        }
    }

    public static void a(CampaignEx campaignEx, String str, int i) {
        try {
            a(str, i, campaignEx);
        } catch (Exception e) {
            p0.b("SplashReport", e.getMessage());
        }
    }

    public static void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar, CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            d.b().a(str, cVar, campaignEx, context, aVar);
        } catch (Exception e) {
            p0.b("SplashReport", e.getMessage());
        }
    }
}
