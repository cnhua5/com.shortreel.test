package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNPackInfo;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import p067OOO0OOO0.oOoOoOoO;

/* loaded from: classes6.dex */
public final class g4<T> implements e8<KNAdInfo> {
    public final /* synthetic */ i4 a;
    public final /* synthetic */ oOoOoOoO b;

    public g4(i4 i4Var, oOoOoOoO oooooooo) {
        this.a = i4Var;
        this.b = oooooooo;
    }

    @Override // com.kwai.network.a.e8
    public void a(KNAdInfo kNAdInfo) throws JSONException {
        KNPackInfo.VideoInfo videoInfo;
        KNPackInfo.VideoInfo.CDN cdn;
        KNAdInfo response = kNAdInfo;
        nd.a("KwaiInterstitialAdLoader", "loadAd finish" + response);
        KNPackInfo kNPackInfo = response.knPackInfo;
        String str = kNPackInfo != null ? kNPackInfo.riaidBase64Str : null;
        boolean z = str == null || str.length() == 0;
        boolean z2 = !z;
        String str2 = !z ? "load success" : "riaid is not valid，empty";
        n4 n4Var = n4.a;
        n4Var.a(this.a.a, Long.valueOf(response.creativeId), true, z2, str2);
        j4 j4Var = j4.a;
        j4Var.b(this.a.a, "interstitial request success");
        Intrinsics.checkNotNullExpressionValue(response, "response");
        k4 k4Var = new k4(response, this.a.d, this.b);
        i4 i4Var = this.a;
        s3 s3Var = new s3(k4Var);
        this.a.d.m2773oOooOoOooO().onAdLoadSuccess(s3Var.c.c, s3Var);
        Unit unit = Unit.INSTANCE;
        i4Var.b = s3Var;
        String str3 = this.a.a;
        long j = response.creativeId;
        KNPackInfo kNPackInfo2 = response.knPackInfo;
        String str4 = (kNPackInfo2 == null || (videoInfo = kNPackInfo2.videoInfo) == null || (cdn = videoInfo.cdn) == null) ? null : cdn.url;
        if (str4 == null || str4.length() == 0) {
            j4Var.a(str3, "video preload url is null or empty");
            n4Var.a(str3, Long.valueOf(j), str4, "url is Empty");
        } else {
            try {
                j4Var.b(str3, "tryPreloadVideo url = " + str4);
                c0 c0Var = (c0) ServiceManager.get(c0.class);
                if (c0Var != null) {
                    c0Var.a(ServiceManager.getContext(), str4, 0L);
                }
                n4Var.a(str3, Long.valueOf(j), str4, null);
            } catch (Exception e) {
                j4.a.a(str3, "tryPreloadVideo Fail", e);
                n4.a.a(str3, Long.valueOf(j), str4, "e: " + e.getMessage());
            }
        }
        i4 i4Var2 = this.a;
        e3 e3VarA = k4Var.a();
        i4Var2.getClass();
        en.b = true;
        if (e3VarA != null) {
            i4Var2.c.a(e3VarA);
        }
    }
}
