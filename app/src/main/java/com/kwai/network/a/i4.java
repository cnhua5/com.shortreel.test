package com.kwai.network.a;

import com.kwai.network.sdk.api.SdkConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p067OOO0OOO0.C1084oOooooOooo;
import p067OOO0OOO0.oOooOoOooO;
import p122Oo0oOo0o.AbstractC1223oOooooOooo;
import p287oOoooOoo.oOoOoOoO;

/* loaded from: classes6.dex */
public final class i4 implements oOoOoOoO {
    public String a;
    public oOooOoOooO b;

    @NotNull
    public final en c;
    public final C1084oOooooOooo d;

    public i4(@NotNull C1084oOooooOooo adConfig) {
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        this.d = adConfig;
        this.c = new en();
    }

    @Override // p287oOoooOoo.oOoOoOoO
    public void loadAd(AbstractC1223oOooooOooo abstractC1223oOooooOooo) throws JSONException {
        p067OOO0OOO0.oOoOoOoO adRequest = (p067OOO0OOO0.oOoOoOoO) abstractC1223oOooooOooo;
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        String str = this.a;
        if (str != null && str.length() != 0) {
            j4 j4Var = j4.a;
            String str2 = this.a;
            StringBuilder sb = new StringBuilder();
            sb.append("loadAd error:");
            p272oOOoOO.oOoOoOoO oooooooo = p272oOOoOO.oOoOoOoO.REQUEST_TIMES_ERROR;
            sb.append(oooooooo.m18117oOooooOooo());
            j4Var.a(str2, sb.toString());
            this.d.m2773oOooOoOooO().onAdLoadFailed(this.a, oooooooo);
            return;
        }
        this.a = i6.a.a(adRequest.f3386oOooOoOooO);
        this.d.m2773oOooOoOooO().onAdLoadStart(this.a);
        String str3 = this.a;
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Map map = adRequest.f3387oOooooOooo;
        Intrinsics.checkNotNullExpressionValue(map, "adRequest.extParams");
        String strValueOf = String.valueOf(adRequest.hashCode());
        if (str3 == null) {
            str3 = "";
        }
        map.put(strValueOf, str3);
        j4.a.b(this.a, "interstitial start loadAd");
        String str4 = this.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str4);
        SdkConfig sdkConfig = f.b;
        jSONObject.put("enable_coppa", sdkConfig != null ? Boolean.valueOf(sdkConfig.enableCoppaMode) : null);
        Map<String, JSONObject> mapA = l6.a();
        Intrinsics.checkNotNullExpressionValue(mapA, "ParamsHelper.getCommonParams()");
        jSONObject.put("request_params", f.b(mapA));
        ((ja) ia.c).a("alliance_request_start", jSONObject);
        k6 k6Var = k6.a;
        g4 successCallback = new g4(this, adRequest);
        h4 failedCallback = new h4(this);
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        k6Var.a(k6Var.a(k6Var.a(adRequest), adRequest, false, failedCallback), successCallback, failedCallback);
    }

    @Override // p287oOoooOoo.oOoOoOoO
    public void release() {
        oOooOoOooO oooooooooo = this.b;
        x5.a(String.valueOf(oooooooooo != null ? oooooooooo.hashCode() : 0), k4.class);
    }
}
