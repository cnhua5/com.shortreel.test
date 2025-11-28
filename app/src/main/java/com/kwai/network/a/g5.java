package com.kwai.network.a;

import com.kwai.network.sdk.api.SdkConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p088OOoOOOoO.C1123oOooooOooo;
import p122Oo0oOo0o.AbstractC1223oOooooOooo;
import p287oOoooOoo.oOoOoOoO;

/* loaded from: classes6.dex */
public final class g5 implements oOoOoOoO {
    public o4 a;
    public String b;

    @NotNull
    public final en c;
    public final C1123oOooooOooo d;

    public g5(@NotNull C1123oOooooOooo adConfig) {
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        this.d = adConfig;
        this.c = new en();
    }

    @Override // p287oOoooOoo.oOoOoOoO
    public void loadAd(AbstractC1223oOooooOooo abstractC1223oOooooOooo) throws JSONException {
        p088OOoOOOoO.oOoOoOoO adRequest = (p088OOoOOOoO.oOoOoOoO) abstractC1223oOooooOooo;
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        String str = this.b;
        if (str != null && str.length() != 0) {
            h5 h5Var = h5.a;
            String str2 = this.b;
            p272oOOoOO.oOoOoOoO oooooooo = p272oOOoOO.oOoOoOoO.REQUEST_TIMES_ERROR;
            h5Var.a(str2, oooooooo.m18117oOooooOooo());
            this.d.m2773oOooOoOooO().onAdLoadFailed(this.b, oooooooo);
            return;
        }
        this.b = i6.a.a(adRequest.f3386oOooOoOooO);
        this.d.m2773oOooOoOooO().onAdLoadStart(this.b);
        String str3 = this.b;
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Map map = adRequest.f3387oOooooOooo;
        Intrinsics.checkNotNullExpressionValue(map, "adRequest.extParams");
        String strValueOf = String.valueOf(adRequest.hashCode());
        if (str3 == null) {
            str3 = "";
        }
        map.put(strValueOf, str3);
        h5.a.b(this.b, "reward start loadAd");
        String str4 = this.b;
        JSONObject jSONObject = new JSONObject();
        if (str4 != null) {
            jSONObject.put("track_id", str4);
        }
        SdkConfig sdkConfig = f.b;
        jSONObject.put("enable_coppa", sdkConfig != null ? Boolean.valueOf(sdkConfig.enableCoppaMode) : null);
        Map<String, JSONObject> mapA = l6.a();
        Intrinsics.checkNotNullExpressionValue(mapA, "ParamsHelper.getCommonParams()");
        jSONObject.put("request_params", f.b(mapA));
        ((ja) ia.b).a("alliance_request_start", jSONObject);
        k6 k6Var = k6.a;
        e5 successCallback = new e5(this, adRequest);
        f5 failedCallback = new f5(this);
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        k6Var.a(k6Var.a(k6Var.a(adRequest), adRequest, true, failedCallback), successCallback, failedCallback);
    }

    @Override // p287oOoooOoo.oOoOoOoO
    public void release() {
        o4 o4Var = this.a;
        i5 i5Var = (i5) x5.a(String.valueOf(o4Var != null ? o4Var.hashCode() : 0), i5.class);
        h5.a.b(i5Var != null ? i5Var.c : null, "release rewardAd");
    }
}
