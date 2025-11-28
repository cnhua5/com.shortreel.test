package com.mbridge.msdk.foundation.same.report.campaignreport;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.h;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.tracker.e;
import com.thinkup.expressad.foundation.o0.nm;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a {
    protected Context a;
    protected h b;

    public a(h hVar) {
        this.b = hVar;
        Context contextD = c.m().d();
        this.a = contextD;
        if (this.b == null || contextD == null) {
            return;
        }
        int iS = l0.s(contextD);
        this.b.c(iS);
        this.b.a(l0.a(this.a, iS));
    }

    public void a() {
        if (this.b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("time", this.b.f());
                jSONObject.put("hb", this.b.i());
                jSONObject.put(nm.om, this.b.b());
                jSONObject.put(nm.o0, this.b.e());
                jSONObject.put("ad_source_id", this.b.a());
                jSONObject.put("timeout", this.b.g());
                jSONObject.put("unit_id", this.b.h());
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", this.b.d());
                    jSONObject.put("network_str", this.b.c());
                }
                e eVar = new e(nm.mm);
                eVar.a(0);
                eVar.b(0);
                eVar.a(jSONObject);
                eVar.a(com.mbridge.msdk.foundation.same.report.c.d());
                d.b().d().d(eVar);
            } catch (Throwable unused) {
            }
        }
    }

    public void b(int i) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.a(i);
        }
    }

    public void c(int i) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.b(i);
        }
    }

    public void b(String str) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.c(str);
        }
    }

    public void a(int i) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.d(i);
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b.b(str);
    }
}
