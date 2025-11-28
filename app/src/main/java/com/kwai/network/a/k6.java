package com.kwai.network.a;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.e0;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNData;
import com.kwai.network.framework.adRequest.info.Impression;
import com.kwai.network.library.base.constants.CleanablePaths;
import com.kwai.network.sdk.event.AllianceConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p122Oo0oOo0o.AbstractC1223oOooooOooo;
import p272oOOoOO.oOoOoOoO;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00152\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001d\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010!\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b!\u0010\"J7\u0010$\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020#2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010)¨\u0006+"}, d2 = {"Lcom/kwai/network/framework/adRequest/impl/InterstitialRewardAdNetFetcher;", "", "<init>", "()V", "", "trackId", "LOo0oʿOo0oഁʿ/oOoooĚoOoooюĚ;", "adRequest", "", "isReward", "Lkotlin/Function1;", "LoOOʳoOOཏʳ/oOoOŞoOoO๓Ş;", "", "failedCallback", "Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;", "buildAdFetchRequest", "(Ljava/lang/String;LOo0oʿOo0oഁʿ/oOoooĚoOoooюĚ;ZLkotlin/jvm/functions/Function1;)Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;", "", "Lcom/kwai/network/framework/adRequest/info/Impression;", "impressionList", "id", "", "buildRequestBodyMap", "(Ljava/util/List;ZLjava/lang/String;LOo0oʿOo0oഁʿ/oOoooĚoOoooюĚ;)Ljava/util/Map;", "getTrackId", "(LOo0oʿOo0oഁʿ/oOoooĚoOoooюĚ;)Ljava/lang/String;", "Lcom/kwai/network/library/base/functions/Consumer;", "Lcom/kwai/network/framework/adCommon/model/KNAdInfo;", "requestCallback", "requestAd", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Lcom/kwai/network/library/base/functions/Consumer;Lkotlin/jvm/functions/Function1;)V", "LOOO0ʴOOO0३ʴ/oOoOŞoOoO๓Ş;", "successCallback", "requestInterstitialAd", "(LOOO0ʴOOO0३ʴ/oOoOŞoOoO๓Ş;Lcom/kwai/network/library/base/functions/Consumer;Lkotlin/jvm/functions/Function1;)V", "LOOoOʹOOoO༡ʹ/oOoOŞoOoO๓Ş;", "requestRewardAd", "(LOOoOʹOOoO༡ʹ/oOoOŞoOoO๓Ş;Lcom/kwai/network/library/base/functions/Consumer;Lkotlin/jvm/functions/Function1;)V", "saveTrackId", "(Ljava/lang/String;LOo0oʿOo0oഁʿ/oOoooĚoOoooюĚ;)V", "PARAM_KEY_AD_TYPE", "Ljava/lang/String;", "TAG", "adRequest_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class k6 {

    @NotNull
    public static final k6 a = new k6();

    public static final class a extends e0.a<KNData> {
        public final /* synthetic */ e8 b;
        public final /* synthetic */ Function1 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e8 e8Var, Function1 function1, Class cls) {
            super(cls);
            this.b = e8Var;
            this.c = function1;
        }

        @Override // com.kwai.network.a.e0.b
        public void a(@Nullable e0.c cVar, @Nullable Exception exc, @NotNull e0.b.a httpResponse) {
            Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
            x8.c.b("ad_net_request");
            StringBuilder sb = new StringBuilder();
            sb.append("onFailure ");
            sb.append(httpResponse.a);
            sb.append(';');
            sb.append(exc != null ? exc.getMessage() : null);
            sb.append(';');
            sb.append(httpResponse.b);
            nd.d("InterstitialRewardAdNet", sb.toString());
            this.c.invoke(f6.a(httpResponse.a, httpResponse.b));
        }

        @Override // com.kwai.network.a.e0.b
        public /* bridge */ /* synthetic */ void a(e0.c cVar, Object obj, e0.b.a aVar) {
            a((KNData) obj, aVar);
        }

        public void a(@Nullable KNData kNData, @NotNull e0.b.a httpResponse) {
            List<KNAdInfo> list;
            KNAdInfo kNAdInfo;
            Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
            StringBuilder sb = new StringBuilder();
            sb.append("onResponse : ");
            sb.append(kNData != null ? kNData.b : null);
            nd.d("InterstitialRewardAdNet", sb.toString());
            x8.c.b("ad_net_request");
            if (kNData == null || (list = kNData.c) == null || (kNAdInfo = (KNAdInfo) CollectionsKt.firstOrNull((List) list)) == null) {
                return;
            }
            j6 j6Var = new j6(kNAdInfo);
            Intrinsics.checkNotNullParameter("knAdInfo", "dataType");
            y yVar = (y) ServiceManager.get(y.class);
            if (yVar != null) {
                yVar.a(kNAdInfo, "knAdInfo", j6Var);
            }
            kNAdInfo.llsid = kNData.b;
            this.b.a(kNAdInfo);
        }
    }

    @NotNull
    public final String a(@NotNull AbstractC1223oOooooOooo adRequest) {
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        String str = (String) adRequest.f3387oOooooOooo.get(String.valueOf(adRequest.hashCode()));
        return str != null ? str : "";
    }

    public final e0.c a(String str, AbstractC1223oOooooOooo abstractC1223oOooooOooo, boolean z, Function1<? super oOoOoOoO, Unit> function1) {
        Object objM14000constructorimpl;
        Impression impression = new Impression();
        impression.f13293oOOoooOOoo = abstractC1223oOooooOooo.f3386oOooOoOooO;
        String str2 = (String) abstractC1223oOooooOooo.f3387oOooooOooo.get(AllianceConstants.Request.BID_FLOOR_CURRENCY);
        if (str2 != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                impression.f13292O00ooO00oo = str2;
            }
        }
        String str3 = (String) abstractC1223oOooooOooo.f3387oOooooOooo.get("bidfloor");
        if (str3 != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    impression.f13291O000oO000o = Double.parseDouble(str3);
                    objM14000constructorimpl = Result.m14000constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m14003exceptionOrNullimpl(objM14000constructorimpl) != null) {
                    impression.f13291O000oO000o = AudioStats.AUDIO_AMPLITUDE_NONE;
                    function1.invoke(oOoOoOoO.BID_FLOOR_ERROR);
                    return null;
                }
            }
        }
        Unit unit = Unit.INSTANCE;
        List listListOf = CollectionsKt.listOf(impression);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> mapA = l6.a(listListOf, str, abstractC1223oOooooOooo);
        Intrinsics.checkNotNullExpressionValue(mapA, "ParamsHelper.buildCommon…ssionList, id, adRequest)");
        linkedHashMap.putAll(mapA);
        linkedHashMap.put("adType", z ? "KN_REWARD_VIDEO" : "KN_INTERSTITIAL");
        o6 o6Var = new o6();
        o6Var.d = r6.a;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                o6Var.c.put((String) entry.getKey(), entry.getValue());
            }
        }
        return o6Var;
    }

    public final void a(e0.c cVar, e8<KNAdInfo> e8Var, Function1<? super oOoOoOoO, Unit> function1) {
        if (cVar != null) {
            String strC = cVar.c();
            nd.a("UnCatchCrashMonitor", "logCrashStart Key:ad_net_request Msg:" + strC + " Count:" + x8.b);
            if (strC != null && strC.length() != 0) {
                if (x8.a) {
                    x8.b++;
                    try {
                        o8.b(CleanablePaths.SharedPreferencePath.SP_CONFIG, "ad_net_request", strC);
                        o8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG, "time_ad_net_request", System.currentTimeMillis());
                        nd.a("UnCatchCrashMonitor", "updateCrashData Key:ad_net_request Count:" + x8.b);
                    } catch (Exception e) {
                        nd.b("UnCatchCrashMonitor", "updateCrashData error", e);
                    }
                } else {
                    nd.a("UnCatchCrashMonitor", "logCrashStart: not init");
                }
            }
            e0 e0Var = (e0) ServiceManager.get(e0.class);
            if (e0Var != null) {
                e0Var.a(cVar, new a(e8Var, function1, KNData.class));
            }
        }
    }
}
