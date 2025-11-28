package com.chartboost.heliumsdk.controllers;

import android.os.Handler;
import android.os.Looper;
import com.alex.AlexMaxConst;
import com.chartboost.heliumsdk.Ilrd;
import com.chartboost.heliumsdk.domain.AdFormat;
import com.chartboost.heliumsdk.domain.AdIdentifier;
import com.chartboost.heliumsdk.domain.AdInteractionListener;
import com.chartboost.heliumsdk.domain.Bids;
import com.chartboost.heliumsdk.domain.CachedAd;
import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.domain.LoadRateLimiter;
import com.chartboost.heliumsdk.domain.PartnerAd;
import com.chartboost.heliumsdk.network.ChartboostMediationNetworking;
import com.chartboost.heliumsdk.utils.BackgroundTimeMonitoring;
import com.chartboost.heliumsdk.utils.LogController;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.core.o0.n0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 =2\u00020\u0001:\u0001=B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010H\u0002J\r\u0010\u001f\u001a\u00020 H\u0000¢\u0006\u0002\b!J\u000e\u0010\"\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001cJ@\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*H\u0086@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010/\u001a\u000200H\u0002J\"\u00101\u001a\u00020 2\u0006\u00102\u001a\u0002032\u0006\u0010/\u001a\u0002002\b\u00104\u001a\u0004\u0018\u000100H\u0002J!\u00105\u001a\u0002062\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@ø\u0001\u0002¢\u0006\u0002\u00107J*\u00108\u001a\u00020 2\u0006\u00109\u001a\u0002002\u0018\u0010:\u001a\u0014\u0012\u0004\u0012\u000200\u0012\n\u0012\b\u0012\u0004\u0012\u0002000<0;H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006>"}, d2 = {"Lcom/chartboost/heliumsdk/controllers/AdController;", "", "bidController", "Lcom/chartboost/heliumsdk/controllers/BidController;", "partnerController", "Lcom/chartboost/heliumsdk/controllers/PartnerController;", "privacyController", "Lcom/chartboost/heliumsdk/controllers/PrivacyController;", "loadRateLimiter", "Lcom/chartboost/heliumsdk/domain/LoadRateLimiter;", "backgroundTimeMonitor", "Lcom/chartboost/heliumsdk/utils/BackgroundTimeMonitoring;", n0.o.mo, "Lcom/chartboost/heliumsdk/Ilrd;", "(Lcom/chartboost/heliumsdk/controllers/BidController;Lcom/chartboost/heliumsdk/controllers/PartnerController;Lcom/chartboost/heliumsdk/controllers/PrivacyController;Lcom/chartboost/heliumsdk/domain/LoadRateLimiter;Lcom/chartboost/heliumsdk/utils/BackgroundTimeMonitoring;Lcom/chartboost/heliumsdk/Ilrd;)V", "bannerImpressionDepth", "", "interstitialImpressionDepth", "mainHandler", "Landroid/os/Handler;", "rewardedImpressionDepth", "rewardedInterstitialImpressionDepth", "createInteractionListener", "Lcom/chartboost/heliumsdk/domain/AdInteractionListener;", "bids", "Lcom/chartboost/heliumsdk/domain/Bids;", "adInteractionListener", "cachedAd", "Lcom/chartboost/heliumsdk/domain/CachedAd;", "getImpressionDepth", "adType", "incrementBannerImpressionDepth", "", "incrementBannerImpressionDepth$Helium_release", "invalidate", "load", "Lkotlin/Result;", "context", "Landroid/content/Context;", "adLoadParams", "Lcom/chartboost/heliumsdk/domain/AdLoadParams;", "metricsSet", "", "Lcom/chartboost/heliumsdk/domain/Metrics;", "load-BWLJW6A", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/domain/AdLoadParams;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendAuctionWinnerRequest", "loadId", "", "sendLoadId", "adIdentifier", "Lcom/chartboost/heliumsdk/domain/AdIdentifier;", "queueId", "show", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationAdShowResult;", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/domain/CachedAd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateLoadRateLimiter", AlexMaxConst.KEY_PLACEMENT, IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS, "", "", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdController.kt\ncom/chartboost/heliumsdk/controllers/AdController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,443:1\n1#2:444\n*E\n"})
/* loaded from: classes4.dex */
public final class AdController {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final BackgroundTimeMonitoring backgroundTimeMonitor;
    private int bannerImpressionDepth;

    @NotNull
    private final BidController bidController;

    @NotNull
    private final Ilrd ilrd;
    private int interstitialImpressionDepth;

    @NotNull
    private final LoadRateLimiter loadRateLimiter;

    @NotNull
    private final Handler mainHandler;

    @NotNull
    private final PartnerController partnerController;

    @NotNull
    private final PrivacyController privacyController;
    private int rewardedImpressionDepth;
    private int rewardedInterstitialImpressionDepth;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/chartboost/heliumsdk/controllers/AdController$Companion;", "", "()V", "adTypeToAdFormat", "Lcom/chartboost/heliumsdk/domain/AdFormat;", "adType", "", "adTypeToAdFormat$Helium_release", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AdFormat adTypeToAdFormat$Helium_release(int adType) {
            if (adType == 0) {
                return AdFormat.INTERSTITIAL;
            }
            if (adType == 1) {
                return AdFormat.REWARDED;
            }
            if (adType == 2) {
                return AdFormat.BANNER;
            }
            if (adType == 3) {
                return AdFormat.REWARDED_INTERSTITIAL;
            }
            if (adType == 4) {
                return AdFormat.ADAPTIVE_BANNER;
            }
            throw new IllegalArgumentException("Unknown AdType value: " + adType);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/chartboost/heliumsdk/controllers/AdController$createInteractionListener$1", "Lcom/chartboost/heliumsdk/domain/AdInteractionListener;", "onClicked", "", "partnerAd", "Lcom/chartboost/heliumsdk/domain/PartnerAd;", "onDismissed", "error", "Lcom/chartboost/heliumsdk/domain/ChartboostMediationAdException;", "onExpired", "onImpressionTracked", "onRewarded", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.chartboost.heliumsdk.controllers.AdController$createInteractionListener$1 */
    public static final class AnonymousClass1 implements AdInteractionListener {
        final /* synthetic */ Bids $bids;
        final /* synthetic */ CachedAd $cachedAd;

        public AnonymousClass1(Bids bids, CachedAd cachedAd) {
            bids = bids;
            cachedAd = cachedAd;
        }

        @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
        public void onClicked(@NotNull PartnerAd partnerAd) {
            Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AdController$createInteractionListener$1$onClicked$1(bids, cachedAd, null), 3, null);
            adInteractionListener.onClicked(partnerAd);
        }

        @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
        public void onDismissed(@NotNull PartnerAd partnerAd, @Nullable ChartboostMediationAdException error) {
            Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
            adInteractionListener.onDismissed(partnerAd, error);
        }

        @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
        public void onExpired(@NotNull PartnerAd partnerAd) {
            Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
            adInteractionListener.onExpired(partnerAd);
        }

        @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
        public void onImpressionTracked(@NotNull PartnerAd partnerAd) {
            Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
            adInteractionListener.onImpressionTracked(partnerAd);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AdController$createInteractionListener$1$onImpressionTracked$1(bids, cachedAd, null), 3, null);
        }

        @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
        public void onRewarded(@NotNull PartnerAd partnerAd) {
            Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
            if (partnerAd.getRequest().getFormat() != AdFormat.REWARDED && partnerAd.getRequest().getFormat() != AdFormat.REWARDED_INTERSTITIAL) {
                LogController.INSTANCE.w("Received rewarded callback for non-rewarded placement. Ignoring.");
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AdController$createInteractionListener$1$onRewarded$1(bids, cachedAd, null), 3, null);
                adInteractionListener.onRewarded(partnerAd);
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.AdController$sendAuctionWinnerRequest$1", f = "AdController.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.controllers.AdController$sendAuctionWinnerRequest$1 */
    public static final class C27761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bids $bids;
        final /* synthetic */ String $loadId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27761(Bids bids, String str, Continuation<? super C27761> continuation) {
            super(2, continuation);
            this.$bids = bids;
            this.$loadId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C27761(this.$bids, this.$loadId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChartboostMediationNetworking chartboostMediationNetworking = ChartboostMediationNetworking.INSTANCE;
                Bids bids = this.$bids;
                String str = this.$loadId;
                this.label = 1;
                if (chartboostMediationNetworking.logAuctionWinner(bids, str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C27761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.AdController$sendLoadId$1", f = "AdController.kt", i = {}, l = {339}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.controllers.AdController$sendLoadId$1 */
    public static final class C27771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdIdentifier $adIdentifier;
        final /* synthetic */ String $loadId;
        final /* synthetic */ String $queueId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27771(AdIdentifier adIdentifier, String str, String str2, Continuation<? super C27771> continuation) {
            super(2, continuation);
            this.$adIdentifier = adIdentifier;
            this.$loadId = str;
            this.$queueId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C27771(this.$adIdentifier, this.$loadId, this.$queueId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChartboostMediationNetworking chartboostMediationNetworking = ChartboostMediationNetworking.INSTANCE;
                String placementName = this.$adIdentifier.getPlacementName();
                String placementType = this.$adIdentifier.getPlacementType();
                String str = this.$loadId;
                String str2 = this.$queueId;
                this.label = 1;
                if (chartboostMediationNetworking.trackAdLoad(placementName, placementType, str, str2, "new", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C27771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.AdController", f = "AdController.kt", i = {0, 0, 1, 1, 1, 1}, l = {355, 372}, m = "show", n = {"this", "cachedAd", "this", "cachedAd", "payloadJson", "partnerAd"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
    /* renamed from: com.chartboost.heliumsdk.controllers.AdController$show$1 */
    public static final class C27781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C27781(Continuation<? super C27781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdController.this.show(null, null, this);
        }
    }

    public AdController(@NotNull BidController bidController, @NotNull PartnerController partnerController, @NotNull PrivacyController privacyController, @NotNull LoadRateLimiter loadRateLimiter, @NotNull BackgroundTimeMonitoring backgroundTimeMonitor, @NotNull Ilrd ilrd) {
        Intrinsics.checkNotNullParameter(bidController, "bidController");
        Intrinsics.checkNotNullParameter(partnerController, "partnerController");
        Intrinsics.checkNotNullParameter(privacyController, "privacyController");
        Intrinsics.checkNotNullParameter(loadRateLimiter, "loadRateLimiter");
        Intrinsics.checkNotNullParameter(backgroundTimeMonitor, "backgroundTimeMonitor");
        Intrinsics.checkNotNullParameter(ilrd, "ilrd");
        this.bidController = bidController;
        this.partnerController = partnerController;
        this.privacyController = privacyController;
        this.loadRateLimiter = loadRateLimiter;
        this.backgroundTimeMonitor = backgroundTimeMonitor;
        this.ilrd = ilrd;
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    private final AdInteractionListener createInteractionListener(Bids bids, AdInteractionListener adInteractionListener, CachedAd cachedAd) {
        return new AdInteractionListener() { // from class: com.chartboost.heliumsdk.controllers.AdController.createInteractionListener.1
            final /* synthetic */ Bids $bids;
            final /* synthetic */ CachedAd $cachedAd;

            public AnonymousClass1(Bids bids2, CachedAd cachedAd2) {
                bids = bids2;
                cachedAd = cachedAd2;
            }

            @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
            public void onClicked(@NotNull PartnerAd partnerAd) {
                Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AdController$createInteractionListener$1$onClicked$1(bids, cachedAd, null), 3, null);
                adInteractionListener.onClicked(partnerAd);
            }

            @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
            public void onDismissed(@NotNull PartnerAd partnerAd, @Nullable ChartboostMediationAdException error) {
                Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                adInteractionListener.onDismissed(partnerAd, error);
            }

            @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
            public void onExpired(@NotNull PartnerAd partnerAd) {
                Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                adInteractionListener.onExpired(partnerAd);
            }

            @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
            public void onImpressionTracked(@NotNull PartnerAd partnerAd) {
                Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                adInteractionListener.onImpressionTracked(partnerAd);
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AdController$createInteractionListener$1$onImpressionTracked$1(bids, cachedAd, null), 3, null);
            }

            @Override // com.chartboost.heliumsdk.domain.AdInteractionListener
            public void onRewarded(@NotNull PartnerAd partnerAd) {
                Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                if (partnerAd.getRequest().getFormat() != AdFormat.REWARDED && partnerAd.getRequest().getFormat() != AdFormat.REWARDED_INTERSTITIAL) {
                    LogController.INSTANCE.w("Received rewarded callback for non-rewarded placement. Ignoring.");
                } else {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AdController$createInteractionListener$1$onRewarded$1(bids, cachedAd, null), 3, null);
                    adInteractionListener.onRewarded(partnerAd);
                }
            }
        };
    }

    public final int getImpressionDepth(int adType) {
        return adType != 0 ? adType != 1 ? adType != 2 ? adType != 3 ? adType != 4 ? this.bannerImpressionDepth : this.bannerImpressionDepth : this.rewardedInterstitialImpressionDepth : this.bannerImpressionDepth : this.rewardedImpressionDepth : this.interstitialImpressionDepth;
    }

    private final void sendAuctionWinnerRequest(Bids bids, String loadId) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C27761(bids, loadId, null), 3, null);
    }

    private final void sendLoadId(AdIdentifier adIdentifier, String loadId, String queueId) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C27771(adIdentifier, loadId, queueId, null), 3, null);
    }

    private final void updateLoadRateLimiter(String str, Map<String, ? extends List<String>> map) {
        String str2;
        List<String> list = map.get(ChartboostMediationNetworking.RATE_LIMIT_HEADER_KEY);
        if (list == null || (str2 = (String) CollectionsKt.firstOrNull((List) list)) == null) {
            return;
        }
        try {
            this.loadRateLimiter.setLoadRateLimit(str, Integer.parseInt(str2));
        } catch (NumberFormatException unused) {
            LogController.INSTANCE.w("Unable to retrieve rate limit on " + str + " due to number format exception.");
        }
    }

    public final void incrementBannerImpressionDepth$Helium_release() {
        this.bannerImpressionDepth++;
    }

    public final void invalidate(@NotNull CachedAd cachedAd) {
        Unit unit;
        Intrinsics.checkNotNullParameter(cachedAd, "cachedAd");
        PartnerAd partnerAd = cachedAd.getPartnerAd();
        if (partnerAd != null) {
            this.partnerController.routeInvalidate(partnerAd);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            LogController.INSTANCE.d(ChartboostMediationError.CM_INVALIDATE_FAILURE_AD_NOT_FOUND.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03c9  */
    @org.jetbrains.annotations.Nullable
    /* renamed from: load-BWLJW6A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7133loadBWLJW6A(@org.jetbrains.annotations.NotNull android.content.Context r38, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.AdLoadParams r39, @org.jetbrains.annotations.NotNull java.util.Set<com.chartboost.heliumsdk.domain.Metrics> r40, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<com.chartboost.heliumsdk.domain.CachedAd>> r41) throws java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1108
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.AdController.m7133loadBWLJW6A(android.content.Context, com.chartboost.heliumsdk.domain.AdLoadParams, java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0111  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object show(@org.jetbrains.annotations.NotNull android.content.Context r22, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.CachedAd r23, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.ad.ChartboostMediationAdShowResult> r24) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.AdController.show(android.content.Context, com.chartboost.heliumsdk.domain.CachedAd, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
