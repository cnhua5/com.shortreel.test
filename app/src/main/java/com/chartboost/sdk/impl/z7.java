package com.chartboost.sdk.impl;

import android.os.Build;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.sdk.impl.u;
import com.chartboost.sdk.privacy.model.COPPA;
import com.chartboost.sdk.privacy.model.DataUseConsent;
import com.chartboost.sdk.privacy.model.GDPR;
import com.kwai.network.sdk.event.AllianceConstants;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.ttvideoengine.net.DNSParser;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.thinkup.core.common.n0.oo;
import com.thinkup.network.kwai.KwaiTUInitManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class z7 {
    public static Integer j;
    public static final String k = Build.VERSION.RELEASE;
    public final JSONObject a;
    public final JSONObject b;
    public final JSONArray c;
    public final JSONObject d;
    public final JSONObject e;
    public final JSONObject f;
    public final f9 g;
    public final AdParameters h;
    public final t7 i;

    public z7(f9 f9Var, AdParameters adParameters, t7 t7Var) throws JSONException {
        j = f9Var.e();
        this.g = f9Var;
        this.h = adParameters;
        this.i = t7Var;
        this.b = new JSONObject();
        this.c = new JSONArray();
        this.d = new JSONObject();
        this.e = new JSONObject();
        this.f = new JSONObject();
        this.a = new JSONObject();
        q();
        n();
        o();
        m();
        p();
        r();
    }

    public final JSONObject a(IdentityBodyFields identityBodyFields, t7 t7Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (identityBodyFields.getSetId() != null) {
            z1.a(jSONObject, "appsetid", identityBodyFields.getSetId());
        }
        if (identityBodyFields.getSetIdScope() != null) {
            z1.a(jSONObject, "appsetidscope", identityBodyFields.getSetIdScope());
        }
        f8 f8VarC = t7Var.c();
        if (t7Var.g() && f8VarC != null) {
            z1.a(jSONObject, "omidpn", f8VarC.a());
            z1.a(jSONObject, "omidpv", f8VarC.b());
        }
        return jSONObject;
    }

    public final Integer b() {
        f9 f9Var = this.g;
        if (f9Var != null) {
            return f9Var.f().getOpenRtbCoppa();
        }
        return null;
    }

    public final int c() {
        f9 f9Var = this.g;
        if (f9Var == null || f9Var.f().getOpenRtbConsent() == null) {
            return 0;
        }
        return this.g.f().getOpenRtbConsent().intValue();
    }

    public final Collection<DataUseConsent> d() {
        f9 f9Var = this.g;
        return f9Var != null ? f9Var.f().i() : new ArrayList();
    }

    public final int e() {
        f9 f9Var = this.g;
        if (f9Var == null || f9Var.f().getOpenRtbGdpr() == null) {
            return 0;
        }
        return this.g.f().getOpenRtbGdpr().intValue();
    }

    public final String f() {
        f9 f9Var = this.g;
        if (f9Var != null) {
            return f9Var.f().getGppSid();
        }
        return null;
    }

    public final String g() {
        f9 f9Var = this.g;
        if (f9Var != null) {
            return f9Var.f().getGppString();
        }
        return null;
    }

    public JSONObject h() {
        return this.a;
    }

    public final int i() {
        return this.g.g().getOpenRTBConnectionType().getValue();
    }

    public final String j() {
        if (this.h.getAdType() == u.b.g) {
            b7.b("INTERSTITIAL NOT COMPATIBLE WITH OPENRTB", null);
        } else if (this.h.getAdType() == u.c.g) {
            b7.b("REWARDED_VIDEO NOT COMPATIBLE WITH OPENRTB", null);
        }
        return this.h.getAdType().getName().toLowerCase(Locale.ROOT);
    }

    public final String k() {
        f9 f9Var = this.g;
        if (f9Var != null) {
            return f9Var.f().getTcfString();
        }
        return null;
    }

    public final Integer l() {
        return Integer.valueOf(this.h.getAdType().getIsFullScreen() ? 1 : 0);
    }

    public final void m() throws JSONException {
        z1.a(this.d, "id", this.g.h);
        JSONObject jSONObject = this.d;
        Object obj = JSONObject.NULL;
        z1.a(jSONObject, "name", obj);
        z1.a(this.d, "bundle", this.g.f);
        z1.a(this.d, "storeurl", obj);
        JSONObject jSONObject2 = new JSONObject();
        z1.a(jSONObject2, "id", obj);
        z1.a(jSONObject2, "name", obj);
        z1.a(this.d, "publisher", jSONObject2);
        z1.a(this.d, "cat", obj);
        z1.a(this.a, "app", this.d);
    }

    public final void n() throws JSONException {
        IdentityBodyFields identityBodyFieldsC = this.g.c();
        z1.a(this.b, "devicetype", j);
        z1.a(this.b, SRStrategy.MEDIAINFO_KEY_WIDTH, Integer.valueOf(this.g.b().getDeviceWidth()));
        z1.a(this.b, CmcdData.STREAMING_FORMAT_HLS, Integer.valueOf(this.g.b().getDeviceHeight()));
        z1.a(this.b, "ifa", identityBodyFieldsC.getGaid());
        z1.a(this.b, "osv", k);
        z1.a(this.b, "lmt", Integer.valueOf(identityBodyFieldsC.getTrackingState().getValue()));
        z1.a(this.b, "connectiontype", Integer.valueOf(i()));
        z1.a(this.b, "os", "Android");
        z1.a(this.b, "geo", a());
        z1.a(this.b, DNSParser.DNS_RESULT_IP, JSONObject.NULL);
        z1.a(this.b, "language", this.g.d);
        z1.a(this.b, "ua", ab.b.a());
        z1.a(this.b, "make", this.g.k);
        z1.a(this.b, "model", this.g.a);
        z1.a(this.b, "carrier", this.g.n);
        z1.a(this.b, "ext", a(identityBodyFieldsC, this.i));
        z1.a(this.a, "device", this.b);
    }

    public final void o() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Object obj = JSONObject.NULL;
        z1.a(jSONObject, "id", obj);
        JSONObject jSONObject2 = new JSONObject();
        z1.a(jSONObject2, SRStrategy.MEDIAINFO_KEY_WIDTH, this.h.getWidth());
        z1.a(jSONObject2, CmcdData.STREAMING_FORMAT_HLS, this.h.getHeight());
        z1.a(jSONObject2, "btype", obj);
        z1.a(jSONObject2, "battr", obj);
        z1.a(jSONObject2, "pos", obj);
        z1.a(jSONObject2, "topframe", obj);
        z1.a(jSONObject2, "api", obj);
        JSONObject jSONObject3 = new JSONObject();
        z1.a(jSONObject3, "placementtype", j());
        z1.a(jSONObject3, "playableonly", obj);
        z1.a(jSONObject3, "allowscustomclosebutton", obj);
        z1.a(jSONObject2, "ext", jSONObject3);
        z1.a(jSONObject, "banner", jSONObject2);
        z1.a(jSONObject, "instl", l());
        z1.a(jSONObject, KwaiTUInitManager.TAG_ID_KEY, this.h.getLocation());
        z1.a(jSONObject, "displaymanager", "Chartboost-Android-SDK");
        z1.a(jSONObject, "displaymanagerver", this.g.g);
        z1.a(jSONObject, "bidfloor", obj);
        z1.a(jSONObject, AllianceConstants.Request.BID_FLOOR_CURRENCY, "USD");
        z1.a(jSONObject, "secure", 1);
        this.c.put(jSONObject);
        z1.a(this.a, "imp", this.c);
    }

    public final void p() throws JSONException {
        Integer numB = b();
        if (numB != null) {
            z1.a(this.e, COPPA.COPPA_STANDARD, numB);
        }
        JSONObject jSONObject = new JSONObject();
        z1.a(jSONObject, GDPR.GDPR_STANDARD, Integer.valueOf(e()));
        z1.a(jSONObject, "gpp", g());
        z1.a(jSONObject, "gpp_sid", f());
        for (DataUseConsent dataUseConsent : d()) {
            if (!dataUseConsent.getPrivacyStandardName().equals(COPPA.COPPA_STANDARD)) {
                z1.a(jSONObject, dataUseConsent.getPrivacyStandardName(), dataUseConsent.getConsent());
            }
        }
        z1.a(this.e, "ext", jSONObject);
        z1.a(this.a, "regs", this.e);
    }

    public final void q() throws JSONException {
        JSONObject jSONObject = this.a;
        Object obj = JSONObject.NULL;
        z1.a(jSONObject, "id", obj);
        z1.a(this.a, "test", obj);
        z1.a(this.a, BidResponsed.KEY_CUR, new JSONArray().put("USD"));
        z1.a(this.a, "at", 2);
    }

    public final void r() throws JSONException {
        z1.a(this.f, "id", JSONObject.NULL);
        z1.a(this.f, "geo", a());
        String strK = k();
        if (strK != null) {
            z1.a(this.f, "consent", strK);
        }
        JSONObject jSONObject = new JSONObject();
        z1.a(jSONObject, "consent", Integer.valueOf(c()));
        z1.a(jSONObject, "impdepth", Integer.valueOf(this.h.getImpDepth()));
        z1.a(this.f, "ext", jSONObject);
        z1.a(this.a, "user", this.f);
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Object obj = JSONObject.NULL;
        z1.a(jSONObject, "lat", obj);
        z1.a(jSONObject, oo.onm, obj);
        z1.a(jSONObject, "country", this.g.c);
        z1.a(jSONObject, "type", 2);
        return jSONObject;
    }
}
