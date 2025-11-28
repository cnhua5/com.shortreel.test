package com.mbridge.msdk.reward.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.d;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.thinkup.expressad.foundation.o0.oo0;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a {
    public static void a(Context context, String str) {
        if (context != null) {
            try {
                n nVarA = n.a(g.a(context));
                if (TextUtils.isEmpty(str) || nVarA == null || nVarA.a() <= 0) {
                    return;
                }
                List<com.mbridge.msdk.foundation.entity.n> listA = nVarA.a("m_download_end");
                List<com.mbridge.msdk.foundation.entity.n> listA2 = nVarA.a("2000021");
                List<com.mbridge.msdk.foundation.entity.n> listA3 = nVarA.a(oo0.mm);
                List<com.mbridge.msdk.foundation.entity.n> listA4 = nVarA.a("m_download_end");
                List<com.mbridge.msdk.foundation.entity.n> listA5 = nVarA.a("m_download_end");
                List<com.mbridge.msdk.foundation.entity.n> listA6 = nVarA.a(oo0.n0);
                o.e(listA2);
                o.a(listA);
                o.c(listA3);
                o.b(listA4);
                o.f(listA5);
                o.d(listA6);
            } catch (Exception e) {
                p0.b("RewardReport", e.getMessage());
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str) {
        int iA;
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", com.thinkup.expressad.foundation.on.on.o.n.onn);
            jSONObject.put("st", System.currentTimeMillis());
            jSONObject.put("cid", campaignEx.getId());
            jSONObject.put("network_type", l0.s(context));
            jSONObject.put("unit_id", str);
            if (u0.c(campaignEx)) {
                jSONObject.put("rtins_type", campaignEx.getRtinsType());
            }
            jSONObject.put("hb", campaignEx.isBidCampaign() ? 1 : 0);
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            jSONObject.put("adspace_t", campaignEx.getAdSpaceT());
            if (campaignEx.getRewardTemplateMode() != null && (iA = d.a(campaignEx, campaignEx.getRewardTemplateMode().e())) != -1) {
                jSONObject.put("dyview", iA);
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
        } catch (Throwable th) {
            p0.b("RewardReport", th.getMessage());
        }
    }
}
