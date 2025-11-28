package com.chartboost.heliumsdk.ad;

import android.content.Context;
import com.chartboost.heliumsdk.HeliumSdk;
import com.chartboost.heliumsdk.controllers.AdController;
import com.chartboost.heliumsdk.domain.AdFormat;
import com.chartboost.heliumsdk.domain.AdIdentifier;
import com.chartboost.heliumsdk.domain.AdInteractionListener;
import com.chartboost.heliumsdk.domain.AdLoadParams;
import com.chartboost.heliumsdk.domain.AppConfigStorage;
import com.chartboost.heliumsdk.domain.CachedAd;
import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.domain.Metrics;
import com.chartboost.heliumsdk.domain.MetricsManager;
import com.chartboost.heliumsdk.domain.PartnerAd;
import com.chartboost.heliumsdk.network.Endpoints;
import com.chartboost.heliumsdk.network.model.MetricsRequestBody;
import com.chartboost.heliumsdk.utils.Environment;
import com.chartboost.heliumsdk.utils.HeliumJsonKt;
import com.chartboost.heliumsdk.utils.JsonTranslatorKt;
import com.chartboost.heliumsdk.utils.LogController;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.internal.TreeJsonEncoderKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 :2\u00020\u0001:\u0001:BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0012\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002J\u0006\u0010-\u001a\u00020.J\b\u0010/\u001a\u000200H\u0002J\u0019\u00101\u001a\u00020*2\u0006\u00102\u001a\u000203H\u0086@ø\u0001\u0000¢\u0006\u0002\u00104J!\u00105\u001a\u00020*2\u0006\u00102\u001a\u0002032\u0006\u00106\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0002\u00107J\u0016\u00108\u001a\u00020.2\u0006\u00102\u001a\u0002032\u0006\u0010\u0004\u001a\u000209R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006;"}, d2 = {"Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd;", "", "cachedAd", "Lcom/chartboost/heliumsdk/domain/CachedAd;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdListener;", "request", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationAdLoadRequest;", "loadId", "", "winningBidInfo", "", "adController", "Lcom/chartboost/heliumsdk/controllers/AdController;", "(Lcom/chartboost/heliumsdk/domain/CachedAd;Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdListener;Lcom/chartboost/heliumsdk/ad/ChartboostMediationAdLoadRequest;Ljava/lang/String;Ljava/util/Map;Lcom/chartboost/heliumsdk/controllers/AdController;)V", "getCachedAd", "()Lcom/chartboost/heliumsdk/domain/CachedAd;", "setCachedAd", "(Lcom/chartboost/heliumsdk/domain/CachedAd;)V", "value", "customData", "getCustomData", "()Ljava/lang/String;", "setCustomData", "(Ljava/lang/String;)V", "getListener", "()Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdListener;", "setListener", "(Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdListener;)V", "getLoadId", "setLoadId", "getRequest", "()Lcom/chartboost/heliumsdk/ad/ChartboostMediationAdLoadRequest;", "setRequest", "(Lcom/chartboost/heliumsdk/ad/ChartboostMediationAdLoadRequest;)V", "showRequest", "Lkotlinx/coroutines/Job;", "getWinningBidInfo", "()Ljava/util/Map;", "setWinningBidInfo", "(Ljava/util/Map;)V", "createFailureShowResult", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationAdShowResult;", "error", "Lcom/chartboost/heliumsdk/domain/ChartboostMediationError;", "invalidate", "", "isShowInProgress", "", "show", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showAd", "showingAd", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/domain/CachedAd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showFullscreenAdFromJava", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdShowListener;", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChartboostMediationFullscreenAd.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartboostMediationFullscreenAd.kt\ncom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n49#2,4:389\n1#3:393\n*S KotlinDebug\n*F\n+ 1 ChartboostMediationFullscreenAd.kt\ncom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd\n*L\n332#1:389,4\n*E\n"})
/* loaded from: classes4.dex */
public final class ChartboostMediationFullscreenAd {
    private static final int CUSTOM_DATA_MAX_CHAR = 1000;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final AdController adController;

    @Nullable
    private CachedAd cachedAd;

    @Nullable
    private String customData;

    @Nullable
    private ChartboostMediationFullscreenAdListener listener;

    @NotNull
    private String loadId;

    @NotNull
    private ChartboostMediationAdLoadRequest request;

    @Nullable
    private Job showRequest;

    @NotNull
    private Map<String, String> winningBidInfo;

    @Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000*\u0001\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\tJ2\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J,\u0010\u0013\u001a\u00020\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J*\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0016\u0010\u001e\u001a\u00020\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\b\u0010\"\u001a\u00020\u000fH\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\rH\u0002J\u001b\u0010$\u001a\u00020%2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010'H\u0002ø\u0001\u0000J\u001d\u0010(\u001a\u0004\u0018\u00010\u00182\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010'H\u0002ø\u0001\u0000JA\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020+2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0080@ø\u0001\u0000¢\u0006\u0004\b,\u0010-JH\u0010.\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 \u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010'0/2\u0006\u0010*\u001a\u00020+2\u0006\u00100\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0082@ø\u0001\u0000ø\u0001\u0000¢\u0006\u0002\u00101J,\u00102\u001a\u000203*\u00020\b2\u0006\u0010\u0007\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd$Companion;", "", "()V", "CUSTOM_DATA_MAX_CHAR", "", "createAdInteractionListener", "com/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd$Companion$createAdInteractionListener$1", "ad", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd;", "(Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd;)Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd$Companion$createAdInteractionListener$1;", "createAdLoadParams", "Lcom/chartboost/heliumsdk/domain/AdLoadParams;", "request", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationAdLoadRequest;", "loadId", "", "queueId", "adFormat", "Lcom/chartboost/heliumsdk/domain/AdFormat;", "createAdLoadResult", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdLoadResult;", "payloadJson", "Lorg/json/JSONObject;", "error", "Lcom/chartboost/heliumsdk/domain/ChartboostMediationError;", "createChartboostMediationFullscreenAd", "adController", "Lcom/chartboost/heliumsdk/controllers/AdController;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdListener;", "createPayloadJson", "metricsSet", "", "Lcom/chartboost/heliumsdk/domain/Metrics;", "generateLoadId", "getAdFormat", "getCachedAd", "Lcom/chartboost/heliumsdk/domain/CachedAd;", "loadResult", "Lkotlin/Result;", "getError", "loadFullscreenAd", "context", "Landroid/content/Context;", "loadFullscreenAd$Helium_release", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/ad/ChartboostMediationAdLoadRequest;Lcom/chartboost/heliumsdk/controllers/AdController;Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdListener;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performAdLoad", "Lkotlin/Pair;", "adLoadParams", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/domain/AdLoadParams;Lcom/chartboost/heliumsdk/controllers/AdController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAdDetails", "", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nChartboostMediationFullscreenAd.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartboostMediationFullscreenAd.kt\ncom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd$Companion\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n49#2,4:389\n1#3:393\n*S KotlinDebug\n*F\n+ 1 ChartboostMediationFullscreenAd.kt\ncom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd$Companion\n*L\n139#1:389,4\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$createAdInteractionListener$1] */
        private final ChartboostMediationFullscreenAd$Companion$createAdInteractionListener$1 createAdInteractionListener(final ChartboostMediationFullscreenAd ad) {
            return new AdInteractionListener() { // from class: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$createAdInteractionListener$1
                @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
                public void onClicked(@NotNull PartnerAd partnerAd) {
                    Unit unit;
                    Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                    ChartboostMediationFullscreenAdListener listener = ad.getListener();
                    if (listener != null) {
                        listener.onAdClicked(ad);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        LogController.INSTANCE.e("Unable to notify onAdClicked() because listener is null");
                    }
                }

                @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
                public void onDismissed(@NotNull PartnerAd partnerAd, @Nullable ChartboostMediationAdException error) {
                    Unit unit;
                    Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                    HeliumSdk.INSTANCE.getChartboostMediationInternal$Helium_release().getFullscreenAdShowingState().notifyFullscreenAdClosed();
                    ChartboostMediationFullscreenAdListener listener = ad.getListener();
                    if (listener != null) {
                        listener.onAdClosed(ad, error);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        LogController.INSTANCE.e("Unable to notify onAdClosed() because listener is null");
                    }
                    ad.showRequest = null;
                    ad.invalidate();
                }

                @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
                public void onExpired(@NotNull PartnerAd partnerAd) {
                    Unit unit;
                    Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                    ChartboostMediationFullscreenAdListener listener = ad.getListener();
                    if (listener != null) {
                        listener.onAdExpired(ad);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        LogController.INSTANCE.e("Unable to notify onAdExpired() because listener is null");
                    }
                    ad.showRequest = null;
                    ad.invalidate();
                }

                @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
                public void onImpressionTracked(@NotNull PartnerAd partnerAd) {
                    Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                }

                @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
                public void onRewarded(@NotNull PartnerAd partnerAd) {
                    Unit unit;
                    Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                    ChartboostMediationFullscreenAdListener listener = ad.getListener();
                    if (listener != null) {
                        listener.onAdRewarded(ad);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        LogController.INSTANCE.e("Unable to notify onAdRewarded() because listener is null");
                    }
                }
            };
        }

        public final AdLoadParams createAdLoadParams(ChartboostMediationFullscreenAd ad, ChartboostMediationAdLoadRequest request, String loadId, String queueId, AdFormat adFormat) {
            return new AdLoadParams(new AdIdentifier(AdFormat.INSTANCE.toAdType(adFormat), request.getPlacementName()), request.getKeywords(), loadId, queueId, null, createAdInteractionListener(ad));
        }

        public final ChartboostMediationFullscreenAdLoadResult createAdLoadResult(ChartboostMediationFullscreenAd ad, String loadId, JSONObject payloadJson, ChartboostMediationError error) {
            return new ChartboostMediationFullscreenAdLoadResult(ad, loadId, payloadJson, error);
        }

        public final ChartboostMediationFullscreenAd createChartboostMediationFullscreenAd(String loadId, ChartboostMediationAdLoadRequest request, AdController adController, ChartboostMediationFullscreenAdListener chartboostMediationFullscreenAdListener) {
            return new ChartboostMediationFullscreenAd(null, chartboostMediationFullscreenAdListener, request, loadId, null, adController, 16, null);
        }

        public final JSONObject createPayloadJson(Set<Metrics> metricsSet) {
            return JsonTranslatorKt.toJSONObject(JsonElementKt.getJsonObject(TreeJsonEncoderKt.writeJson(HeliumJsonKt.getHeliumJson(), MetricsManager.INSTANCE.buildMetricsDataRequestBody$Helium_release(metricsSet, (126 & 2) != 0 ? "" : null, (126 & 4) != 0 ? null : null, (126 & 8) != 0 ? null : null, (126 & 16) != 0 ? null : null, (126 & 32) != 0 ? null : null, (126 & 64) != 0 ? null : null), MetricsRequestBody.INSTANCE.serializer())));
        }

        public final String generateLoadId() {
            return Environment.INSTANCE.getSessionId$Helium_release() + System.currentTimeMillis();
        }

        public final AdFormat getAdFormat(ChartboostMediationAdLoadRequest request) {
            Map<String, AdFormat> placementsToAdFormats = AppConfigStorage.INSTANCE.getPlacementsToAdFormats();
            if (placementsToAdFormats != null) {
                return placementsToAdFormats.get(request.getPlacementName());
            }
            return null;
        }

        public final CachedAd getCachedAd(Result<CachedAd> loadResult) throws ChartboostMediationAdException {
            if (loadResult != null) {
                Object value = loadResult.getValue();
                if (Result.m14006isFailureimpl(value)) {
                    value = null;
                }
                CachedAd cachedAd = (CachedAd) value;
                if (cachedAd != null) {
                    return cachedAd;
                }
            }
            throw new ChartboostMediationAdException(ChartboostMediationError.CM_LOAD_FAILURE_CHARTBOOST_MEDIATION_NOT_INITIALIZED);
        }

        public final ChartboostMediationError getError(Result<CachedAd> loadResult) {
            if (loadResult == null) {
                return ChartboostMediationError.CM_LOAD_FAILURE_CHARTBOOST_MEDIATION_NOT_INITIALIZED;
            }
            Object value = loadResult.getValue();
            Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(value);
            if (thM14003exceptionOrNullimpl != null) {
                return thM14003exceptionOrNullimpl instanceof ChartboostMediationAdException ? ((ChartboostMediationAdException) thM14003exceptionOrNullimpl).getChartboostMediationError() : ChartboostMediationError.CM_LOAD_FAILURE_EXCEPTION;
            }
            return null;
        }

        public static /* synthetic */ Object loadFullscreenAd$Helium_release$default(Companion companion, Context context, ChartboostMediationAdLoadRequest chartboostMediationAdLoadRequest, AdController adController, ChartboostMediationFullscreenAdListener chartboostMediationFullscreenAdListener, String str, Continuation continuation, int i, Object obj) {
            if ((i & 16) != 0) {
                str = null;
            }
            return companion.loadFullscreenAd$Helium_release(context, chartboostMediationAdLoadRequest, adController, chartboostMediationFullscreenAdListener, str, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object performAdLoad(android.content.Context r19, com.chartboost.heliumsdk.domain.AdLoadParams r20, com.chartboost.heliumsdk.controllers.AdController r21, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.util.Set<com.chartboost.heliumsdk.domain.Metrics>, kotlin.Result<com.chartboost.heliumsdk.domain.CachedAd>>> r22) {
            /*
                r18 = this;
                r0 = r22
                boolean r1 = r0 instanceof com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$performAdLoad$1
                if (r1 == 0) goto L17
                r1 = r0
                com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$performAdLoad$1 r1 = (com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$performAdLoad$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L17
                int r2 = r2 - r3
                r1.label = r2
                r2 = r18
                goto L1e
            L17:
                com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$performAdLoad$1 r1 = new com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$performAdLoad$1
                r2 = r18
                r1.<init>(r2, r0)
            L1e:
                java.lang.Object r0 = r1.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r1.label
                r5 = 1
                if (r4 == 0) goto L43
                if (r4 != r5) goto L3b
                java.lang.Object r3 = r1.L$2
                kotlinx.coroutines.Job r3 = (kotlinx.coroutines.Job) r3
                java.lang.Object r3 = r1.L$1
                kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref.ObjectRef) r3
                java.lang.Object r1 = r1.L$0
                java.util.Set r1 = (java.util.Set) r1
                kotlin.ResultKt.throwOnFailure(r0)
                goto L87
            L3b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L43:
                kotlin.ResultKt.throwOnFailure(r0)
                java.util.LinkedHashSet r11 = new java.util.LinkedHashSet
                r11.<init>()
                kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
                r7.<init>()
                kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
                kotlinx.coroutines.CoroutineScope r0 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
                kotlinx.coroutines.CoroutineExceptionHandler$Key r4 = kotlinx.coroutines.CoroutineExceptionHandler.INSTANCE
                com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$performAdLoad$lambda$2$$inlined$CoroutineExceptionHandler$1 r13 = new com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$performAdLoad$lambda$2$$inlined$CoroutineExceptionHandler$1
                r13.<init>(r4, r7)
                com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$performAdLoad$2$2 r15 = new com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$performAdLoad$2$2
                r12 = 0
                r9 = r19
                r10 = r20
                r8 = r21
                r6 = r15
                r6.<init>(r7, r8, r9, r10, r11, r12)
                r16 = 2
                r17 = 0
                r14 = 0
                r12 = r0
                kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r12, r13, r14, r15, r16, r17)
                r1.L$0 = r11
                r1.L$1 = r7
                r1.L$2 = r0
                r1.label = r5
                java.lang.Object r0 = r0.join(r1)
                if (r0 != r3) goto L85
                return r3
            L85:
                r3 = r7
                r1 = r11
            L87:
                kotlin.Pair r0 = new kotlin.Pair
                T r3 = r3.element
                r0.<init>(r1, r3)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd.Companion.performAdLoad(android.content.Context, com.chartboost.heliumsdk.domain.AdLoadParams, com.chartboost.heliumsdk.controllers.AdController, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final void updateAdDetails(ChartboostMediationFullscreenAd chartboostMediationFullscreenAd, CachedAd cachedAd, String str, ChartboostMediationFullscreenAdListener chartboostMediationFullscreenAdListener, ChartboostMediationAdLoadRequest chartboostMediationAdLoadRequest) {
            chartboostMediationFullscreenAd.setCachedAd(cachedAd);
            chartboostMediationFullscreenAd.setLoadId(str);
            chartboostMediationFullscreenAd.setListener(chartboostMediationFullscreenAdListener);
            chartboostMediationFullscreenAd.setRequest(chartboostMediationAdLoadRequest);
            chartboostMediationFullscreenAd.setWinningBidInfo(cachedAd.getWinningBidInfo());
            chartboostMediationFullscreenAd.setCustomData(cachedAd.getCustomData());
        }

        @Nullable
        public final Object loadFullscreenAd$Helium_release(@NotNull Context context, @NotNull ChartboostMediationAdLoadRequest chartboostMediationAdLoadRequest, @Nullable AdController adController, @NotNull ChartboostMediationFullscreenAdListener chartboostMediationFullscreenAdListener, @Nullable String str, @NotNull Continuation<? super ChartboostMediationFullscreenAdLoadResult> continuation) {
            return BuildersKt.withContext(Dispatchers.getMain(), new ChartboostMediationFullscreenAd$Companion$loadFullscreenAd$2(chartboostMediationAdLoadRequest, adController, chartboostMediationFullscreenAdListener, str, context, null), continuation);
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd", f = "ChartboostMediationFullscreenAd.kt", i = {0}, l = {356}, m = "showAd", n = {"showResult"}, s = {"L$0"})
    /* renamed from: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showAd$1 */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChartboostMediationFullscreenAd.this.showAd(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showAd$3", f = "ChartboostMediationFullscreenAd.kt", i = {0, 1}, l = {345, TTVideoEngineInterface.PLAYER_OPTION_AE_LU_RANG}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nChartboostMediationFullscreenAd.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartboostMediationFullscreenAd.kt\ncom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd$showAd$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n1#2:389\n*E\n"})
    /* renamed from: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showAd$3 */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Ref.ObjectRef<ChartboostMediationAdShowResult> $showResult;
        final /* synthetic */ CachedAd $showingAd;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ ChartboostMediationFullscreenAd this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(CachedAd cachedAd, ChartboostMediationFullscreenAd chartboostMediationFullscreenAd, Ref.ObjectRef<ChartboostMediationAdShowResult> objectRef, Context context, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$showingAd = cachedAd;
            this.this$0 = chartboostMediationFullscreenAd;
            this.$showResult = objectRef;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$showingAd, this.this$0, this.$showResult, this.$context, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v10 */
        /* JADX WARN: Type inference failed for: r14v11 */
        /* JADX WARN: Type inference failed for: r14v13 */
        /* JADX WARN: Type inference failed for: r14v9, types: [com.chartboost.heliumsdk.ad.ChartboostMediationAdShowResult] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Ref.ObjectRef<ChartboostMediationAdShowResult> objectRef;
            CoroutineScope coroutineScope;
            Ref.ObjectRef<ChartboostMediationAdShowResult> objectRef2;
            ChartboostMediationAdShowResult chartboostMediationAdShowResult;
            T tCreateFailureShowResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                CachedAd cachedAd = this.$showingAd;
                String customData = this.this$0.getCustomData();
                if (customData == null) {
                    customData = "";
                }
                cachedAd.setCustomData(customData);
                objectRef = this.$showResult;
                AdController adController = this.this$0.adController;
                if (adController != null) {
                    Context context = this.$context;
                    CachedAd cachedAd2 = this.$showingAd;
                    this.L$0 = coroutineScope2;
                    this.L$1 = objectRef;
                    this.label = 1;
                    Object objShow = adController.show(context, cachedAd2, this);
                    if (objShow != coroutine_suspended) {
                        coroutineScope = coroutineScope2;
                        obj = objShow;
                    }
                    return coroutine_suspended;
                }
                ChartboostMediationFullscreenAd chartboostMediationFullscreenAd = this.this$0;
                chartboostMediationFullscreenAd.invalidate();
                tCreateFailureShowResult = chartboostMediationFullscreenAd.createFailureShowResult(ChartboostMediationError.CM_SHOW_FAILURE_NOT_INITIALIZED);
                objectRef.element = tCreateFailureShowResult;
                return Unit.INSTANCE;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) this.L$3;
                chartboostMediationAdShowResult = (ChartboostMediationAdShowResult) this.L$1;
                ResultKt.throwOnFailure(obj);
                tCreateFailureShowResult = chartboostMediationAdShowResult;
                objectRef = objectRef2;
                if (tCreateFailureShowResult == 0) {
                    ChartboostMediationFullscreenAd chartboostMediationFullscreenAd2 = this.this$0;
                    chartboostMediationFullscreenAd2.invalidate();
                    tCreateFailureShowResult = chartboostMediationFullscreenAd2.createFailureShowResult(ChartboostMediationError.CM_SHOW_FAILURE_NOT_INITIALIZED);
                }
                objectRef.element = tCreateFailureShowResult;
                return Unit.INSTANCE;
            }
            objectRef = (Ref.ObjectRef) this.L$1;
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            ChartboostMediationAdShowResult chartboostMediationAdShowResult2 = (ChartboostMediationAdShowResult) obj;
            if (chartboostMediationAdShowResult2 != null) {
                ChartboostMediationFullscreenAd chartboostMediationFullscreenAd3 = this.this$0;
                ChartboostMediationError error = chartboostMediationAdShowResult2.getError();
                tCreateFailureShowResult = chartboostMediationAdShowResult2;
                if (error == null) {
                    Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ChartboostMediationFullscreenAd$showAd$3$1$1(chartboostMediationFullscreenAd3, null), 3, null);
                    this.L$0 = coroutineScope;
                    this.L$1 = chartboostMediationAdShowResult2;
                    this.L$2 = jobLaunch$default;
                    this.L$3 = objectRef;
                    this.label = 2;
                    if (jobLaunch$default.join(this) != coroutine_suspended) {
                        objectRef2 = objectRef;
                        chartboostMediationAdShowResult = chartboostMediationAdShowResult2;
                        tCreateFailureShowResult = chartboostMediationAdShowResult;
                        objectRef = objectRef2;
                    }
                    return coroutine_suspended;
                }
                if (tCreateFailureShowResult == 0) {
                }
                objectRef.element = tCreateFailureShowResult;
                return Unit.INSTANCE;
            }
            ChartboostMediationFullscreenAd chartboostMediationFullscreenAd22 = this.this$0;
            chartboostMediationFullscreenAd22.invalidate();
            tCreateFailureShowResult = chartboostMediationFullscreenAd22.createFailureShowResult(ChartboostMediationError.CM_SHOW_FAILURE_NOT_INITIALIZED);
            objectRef.element = tCreateFailureShowResult;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showFullscreenAdFromJava$1", f = "ChartboostMediationFullscreenAd.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showFullscreenAdFromJava$1 */
    public static final class C27741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ ChartboostMediationFullscreenAdShowListener $listener;
        Object L$0;
        int label;
        final /* synthetic */ ChartboostMediationFullscreenAd this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27741(ChartboostMediationFullscreenAdShowListener chartboostMediationFullscreenAdShowListener, ChartboostMediationFullscreenAd chartboostMediationFullscreenAd, Context context, Continuation<? super C27741> continuation) {
            super(2, continuation);
            this.$listener = chartboostMediationFullscreenAdShowListener;
            this.this$0 = chartboostMediationFullscreenAd;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C27741(this.$listener, this.this$0, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ChartboostMediationFullscreenAdShowListener chartboostMediationFullscreenAdShowListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChartboostMediationFullscreenAdShowListener chartboostMediationFullscreenAdShowListener2 = this.$listener;
                ChartboostMediationFullscreenAd chartboostMediationFullscreenAd = this.this$0;
                Context context = this.$context;
                this.L$0 = chartboostMediationFullscreenAdShowListener2;
                this.label = 1;
                Object objShow = chartboostMediationFullscreenAd.show(context, this);
                if (objShow == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chartboostMediationFullscreenAdShowListener = chartboostMediationFullscreenAdShowListener2;
                obj = objShow;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                chartboostMediationFullscreenAdShowListener = (ChartboostMediationFullscreenAdShowListener) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            chartboostMediationFullscreenAdShowListener.onAdShown((ChartboostMediationAdShowResult) obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C27741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ChartboostMediationFullscreenAd(@Nullable CachedAd cachedAd, @Nullable ChartboostMediationFullscreenAdListener chartboostMediationFullscreenAdListener, @NotNull ChartboostMediationAdLoadRequest request, @NotNull String loadId, @NotNull Map<String, String> winningBidInfo, @Nullable AdController adController) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(loadId, "loadId");
        Intrinsics.checkNotNullParameter(winningBidInfo, "winningBidInfo");
        this.cachedAd = cachedAd;
        this.listener = chartboostMediationFullscreenAdListener;
        this.request = request;
        this.loadId = loadId;
        this.winningBidInfo = winningBidInfo;
        this.adController = adController;
    }

    public final ChartboostMediationAdShowResult createFailureShowResult(ChartboostMediationError error) {
        Metrics metrics = new Metrics(null, Endpoints.Sdk.Event.SHOW);
        metrics.setStart(Long.valueOf(System.currentTimeMillis()));
        metrics.setEnd(Long.valueOf(System.currentTimeMillis()));
        metrics.setDuration(0L);
        metrics.setSuccess(false);
        metrics.setChartboostMediationError(error);
        metrics.setChartboostMediationErrorMessage(error != null ? error.getMessage() : null);
        return new ChartboostMediationAdShowResult(JsonTranslatorKt.toJSONObject(JsonElementKt.getJsonObject(TreeJsonEncoderKt.writeJson(HeliumJsonKt.getHeliumJson(), MetricsManager.INSTANCE.buildMetricsDataRequestBody$Helium_release(SetsKt.setOf(metrics), (126 & 2) != 0 ? "" : null, (126 & 4) != 0 ? null : null, (126 & 8) != 0 ? null : null, (126 & 16) != 0 ? null : null, (126 & 32) != 0 ? null : null, (126 & 64) != 0 ? null : null), MetricsRequestBody.INSTANCE.serializer()))), error);
    }

    private final boolean isShowInProgress() {
        return this.showRequest != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0015  */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.chartboost.heliumsdk.ad.ChartboostMediationAdShowResult] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object showAd(android.content.Context r16, com.chartboost.heliumsdk.domain.CachedAd r17, kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.ad.ChartboostMediationAdShowResult> r18) {
        /*
            r15 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r0
            com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showAd$1 r1 = (com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showAd$1 r1 = new com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showAd$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L3f
            if (r3 != r4) goto L37
            java.lang.Object r2 = r1.L$2
            com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd r2 = (com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd) r2
            java.lang.Object r3 = r1.L$1
            kotlinx.coroutines.Job r3 = (kotlinx.coroutines.Job) r3
            java.lang.Object r1 = r1.L$0
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            kotlin.ResultKt.throwOnFailure(r0)
            goto L84
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            com.chartboost.heliumsdk.domain.ChartboostMediationError r0 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_SHOW_FAILURE_UNKNOWN
            com.chartboost.heliumsdk.ad.ChartboostMediationAdShowResult r0 = r15.createFailureShowResult(r0)
            r8.element = r0
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.CoroutineScope r0 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            kotlinx.coroutines.CoroutineExceptionHandler$Key r3 = kotlinx.coroutines.CoroutineExceptionHandler.INSTANCE
            com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showAd$$inlined$CoroutineExceptionHandler$1 r11 = new com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showAd$$inlined$CoroutineExceptionHandler$1
            r11.<init>(r3, r8, r15)
            com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showAd$3 r12 = new com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$showAd$3
            r10 = 0
            r7 = r15
            r9 = r16
            r6 = r17
            r5 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r13 = 2
            r14 = 0
            r10 = r11
            r11 = 0
            r9 = r0
            kotlinx.coroutines.Job r3 = kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
            r1.L$0 = r8
            r1.L$1 = r3
            r1.L$2 = r15
            r1.label = r4
            java.lang.Object r0 = r3.join(r1)
            if (r0 != r2) goto L82
            return r2
        L82:
            r2 = r15
            r1 = r8
        L84:
            r2.showRequest = r3
            T r0 = r1.element
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd.showAd(android.content.Context, com.chartboost.heliumsdk.domain.CachedAd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final CachedAd getCachedAd() {
        return this.cachedAd;
    }

    @Nullable
    public final String getCustomData() {
        return this.customData;
    }

    @Nullable
    public final ChartboostMediationFullscreenAdListener getListener() {
        return this.listener;
    }

    @NotNull
    public final String getLoadId() {
        return this.loadId;
    }

    @NotNull
    public final ChartboostMediationAdLoadRequest getRequest() {
        return this.request;
    }

    @NotNull
    public final Map<String, String> getWinningBidInfo() {
        return this.winningBidInfo;
    }

    public final void invalidate() {
        if (isShowInProgress()) {
            LogController.INSTANCE.d("Unable to invalidate ad because it is currently showing.");
            return;
        }
        this.listener = null;
        this.cachedAd = null;
        Job job = this.showRequest;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.showRequest = null;
    }

    public final void setCachedAd(@Nullable CachedAd cachedAd) {
        this.cachedAd = cachedAd;
    }

    public final void setCustomData(@Nullable String str) {
        if (str == null || str.length() <= 1000) {
            if (str != null) {
                CachedAd cachedAd = this.cachedAd;
                if (cachedAd != null) {
                    cachedAd.setCustomData(str);
                }
            }
            this.customData = str;
        }
        LogController.INSTANCE.w("Failed to set custom data. It is longer than the maximum limit of 1000 characters.");
        str = null;
        this.customData = str;
    }

    public final void setListener(@Nullable ChartboostMediationFullscreenAdListener chartboostMediationFullscreenAdListener) {
        this.listener = chartboostMediationFullscreenAdListener;
    }

    public final void setLoadId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadId = str;
    }

    public final void setRequest(@NotNull ChartboostMediationAdLoadRequest chartboostMediationAdLoadRequest) {
        Intrinsics.checkNotNullParameter(chartboostMediationAdLoadRequest, "<set-?>");
        this.request = chartboostMediationAdLoadRequest;
    }

    public final void setWinningBidInfo(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.winningBidInfo = map;
    }

    @Nullable
    public final Object show(@NotNull Context context, @NotNull Continuation<? super ChartboostMediationAdShowResult> continuation) {
        if (isShowInProgress()) {
            return createFailureShowResult(ChartboostMediationError.CM_SHOW_FAILURE_SHOW_IN_PROGRESS);
        }
        CachedAd cachedAd = this.cachedAd;
        if (cachedAd != null) {
            return showAd(context, cachedAd, continuation);
        }
        invalidate();
        return createFailureShowResult(ChartboostMediationError.CM_SHOW_FAILURE_AD_NOT_READY);
    }

    public final void showFullscreenAdFromJava(@NotNull Context context, @NotNull ChartboostMediationFullscreenAdShowListener chartboostMediationFullscreenAdShowListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chartboostMediationFullscreenAdShowListener, "listener");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C27741(chartboostMediationFullscreenAdShowListener, this, context, null), 3, null);
    }

    public /* synthetic */ ChartboostMediationFullscreenAd(CachedAd cachedAd, ChartboostMediationFullscreenAdListener chartboostMediationFullscreenAdListener, ChartboostMediationAdLoadRequest chartboostMediationAdLoadRequest, String str, Map map, AdController adController, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cachedAd, chartboostMediationFullscreenAdListener, chartboostMediationAdLoadRequest, str, (i & 16) != 0 ? MapsKt.emptyMap() : map, adController);
    }
}
