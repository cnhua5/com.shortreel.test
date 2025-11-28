package com.chartboost.heliumsdk.controllers;

import android.content.Context;
import android.util.Size;
import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.domain.Metrics;
import com.chartboost.heliumsdk.domain.MetricsManager;
import com.chartboost.heliumsdk.domain.PartnerAd;
import com.chartboost.heliumsdk.domain.PartnerAdLoadRequest;
import com.chartboost.heliumsdk.domain.PartnerAdapter;
import com.chartboost.heliumsdk.network.Endpoints;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$routeLoad$job$2", f = "PartnerController.kt", i = {}, l = {472}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class PartnerController$routeLoad$job$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $auctionId;
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $isMediation;
    final /* synthetic */ String $lineItemId;
    final /* synthetic */ Set<Metrics> $loadMetricsSet;
    final /* synthetic */ String $placementType;
    final /* synthetic */ PartnerAdLoadRequest $request;
    final /* synthetic */ Ref.ObjectRef<Result<PartnerAd>> $result;
    int label;
    final /* synthetic */ PartnerController this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$routeLoad$job$2$1", f = "PartnerController.kt", i = {0}, l = {473}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nPartnerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$routeLoad$job$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,969:1\n1#2:970\n*E\n"})
    /* renamed from: com.chartboost.heliumsdk.controllers.PartnerController$routeLoad$job$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $auctionId;
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $isMediation;
        final /* synthetic */ String $lineItemId;
        final /* synthetic */ Set<Metrics> $loadMetricsSet;
        final /* synthetic */ String $placementType;
        final /* synthetic */ PartnerAdLoadRequest $request;
        final /* synthetic */ Ref.ObjectRef<Result<PartnerAd>> $result;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PartnerController this$0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$routeLoad$job$2$1$1", f = "PartnerController.kt", i = {0, 0}, l = {TTVideoEngineInterface.PLAYER_OPTION_LAZY_SEEK}, m = "invokeSuspend", n = {"metrics", "start$iv"}, s = {"L$0", "J$0"})
        @SourceDebugExtension({"SMAP\nPartnerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$routeLoad$job$2$1$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,969:1\n17#2,6:970\n1#3:976\n*S KotlinDebug\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$routeLoad$job$2$1$1\n*L\n497#1:970,6\n*E\n"})
        /* renamed from: com.chartboost.heliumsdk.controllers.PartnerController$routeLoad$job$2$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
            final /* synthetic */ String $auctionId;
            final /* synthetic */ Context $context;
            final /* synthetic */ boolean $isMediation;
            final /* synthetic */ String $lineItemId;
            final /* synthetic */ Set<Metrics> $loadMetricsSet;
            final /* synthetic */ String $placementType;
            final /* synthetic */ PartnerAdLoadRequest $request;
            final /* synthetic */ Ref.ObjectRef<Result<PartnerAd>> $result;
            long J$0;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PartnerController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02441(PartnerController partnerController, PartnerAdLoadRequest partnerAdLoadRequest, Set<Metrics> set, String str, String str2, boolean z, String str3, Context context, Ref.ObjectRef<Result<PartnerAd>> objectRef, Continuation<? super C02441> continuation) {
                super(2, continuation);
                this.this$0 = partnerController;
                this.$request = partnerAdLoadRequest;
                this.$loadMetricsSet = set;
                this.$auctionId = str;
                this.$lineItemId = str2;
                this.$isMediation = z;
                this.$placementType = str3;
                this.$context = context;
                this.$result = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                C02441 c02441 = new C02441(this.this$0, this.$request, this.$loadMetricsSet, this.$auctionId, this.$lineItemId, this.$isMediation, this.$placementType, this.$context, this.$result, continuation);
                c02441.L$0 = obj;
                return c02441;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
                return invoke2(coroutineScope, (Continuation<Object>) continuation);
            }

            /* JADX WARN: Type inference failed for: r2v10, types: [T, java.lang.Object] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws IllegalArgumentException {
                long j;
                Metrics metrics;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PartnerAdapter partnerAdapter = this.this$0.getAdapters().get(this.$request.getPartnerId());
                    if (partnerAdapter == null) {
                        PartnerAdLoadRequest partnerAdLoadRequest = this.$request;
                        String str = this.$auctionId;
                        String str2 = this.$placementType;
                        Ref.ObjectRef<Result<PartnerAd>> objectRef = this.$result;
                        MetricsManager metricsManager = MetricsManager.INSTANCE;
                        String partnerId = partnerAdLoadRequest.getPartnerId();
                        Endpoints.Sdk.Event event = Endpoints.Sdk.Event.LOAD;
                        ChartboostMediationError chartboostMediationError = ChartboostMediationError.CM_LOAD_FAILURE_ADAPTER_NOT_FOUND;
                        String message = chartboostMediationError.getMessage();
                        String identifier = partnerAdLoadRequest.getIdentifier();
                        Size size = partnerAdLoadRequest.getSize();
                        if (size == null || !Intrinsics.areEqual(str2, "adaptive_banner")) {
                            size = null;
                        }
                        metricsManager.postMetricsDataForFailedEvent(partnerId, event, str, chartboostMediationError, message, (14336 & 32) != 0 ? null : str2, (14336 & 64) != 0 ? null : size, (14336 & 128) != 0 ? null : null, (14336 & 256) != 0 ? null : null, (14336 & 512) != 0 ? null : identifier, (14336 & 1024) != 0 ? null : null, (14336 & 2048) != 0 ? null : null, (14336 & 4096) != 0 ? null : null, (14336 & 8192) != 0 ? null : null);
                        Result.Companion companion = Result.INSTANCE;
                        objectRef.element = Result.m14000constructorimpl(ResultKt.createFailure(new ChartboostMediationAdException(chartboostMediationError)));
                        return Unit.INSTANCE;
                    }
                    Set<Metrics> set = this.$loadMetricsSet;
                    String str3 = this.$auctionId;
                    String str4 = this.$lineItemId;
                    boolean z = this.$isMediation;
                    PartnerAdLoadRequest partnerAdLoadRequest2 = this.$request;
                    String str5 = this.$placementType;
                    Context context = this.$context;
                    PartnerController partnerController = this.this$0;
                    Ref.ObjectRef<Result<PartnerAd>> objectRef2 = this.$result;
                    Metrics metrics2 = new Metrics(partnerAdapter.getPartnerId(), Endpoints.Sdk.Event.LOAD);
                    set.add(metrics2);
                    metrics2.setAuctionId(str3);
                    metrics2.setLineItemId(str4);
                    metrics2.setNetworkType(Metrics.NetworkType.INSTANCE.getType(z));
                    metrics2.setPartnerPlacement(partnerAdLoadRequest2.getPartnerPlacement());
                    metrics2.setPlacementType(str5);
                    if (Intrinsics.areEqual(str5, "adaptive_banner") && partnerAdLoadRequest2.getSize() != null) {
                        metrics2.setSize(new Size(partnerAdLoadRequest2.getSize().getWidth(), partnerAdLoadRequest2.getSize().getHeight()));
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    PartnerController$routeLoad$job$2$1$1$1$1$1 partnerController$routeLoad$job$2$1$1$1$1$1 = new PartnerController$routeLoad$job$2$1$1$1$1$1(metrics2, partnerAdapter, context, partnerAdLoadRequest2, partnerController, str3, objectRef2, null);
                    this.L$0 = metrics2;
                    this.J$0 = jCurrentTimeMillis;
                    this.label = 1;
                    if (BuildersKt.withContext(main, partnerController$routeLoad$job$2$1$1$1$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j = jCurrentTimeMillis;
                    metrics = metrics2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = this.J$0;
                    metrics = (Metrics) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                metrics.setDuration(Boxing.boxLong(jCurrentTimeMillis2));
                return Boxing.boxLong(jCurrentTimeMillis2);
            }

            @Nullable
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<Object> continuation) {
                return ((C02441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PartnerController partnerController, PartnerAdLoadRequest partnerAdLoadRequest, Set<Metrics> set, String str, String str2, boolean z, String str3, Context context, Ref.ObjectRef<Result<PartnerAd>> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = partnerController;
            this.$request = partnerAdLoadRequest;
            this.$loadMetricsSet = set;
            this.$auctionId = str;
            this.$lineItemId = str2;
            this.$isMediation = z;
            this.$placementType = str3;
            this.$context = context;
            this.$result = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$request, this.$loadMetricsSet, this.$auctionId, this.$lineItemId, this.$isMediation, this.$placementType, this.$context, this.$result, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Type inference failed for: r2v9, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws IllegalArgumentException {
            Object objWithTimeoutOrNull;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                long loadTimeoutMs = this.this$0.getLoadTimeoutMs(this.$request.getFormat());
                C02441 c02441 = new C02441(this.this$0, this.$request, this.$loadMetricsSet, this.$auctionId, this.$lineItemId, this.$isMediation, this.$placementType, this.$context, this.$result, null);
                this.L$0 = coroutineScope;
                this.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(loadTimeoutMs, c02441, this);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objWithTimeoutOrNull = obj;
            }
            if (objWithTimeoutOrNull == null) {
                PartnerAdLoadRequest partnerAdLoadRequest = this.$request;
                boolean z = this.$isMediation;
                String str = this.$auctionId;
                String str2 = this.$placementType;
                String str3 = this.$lineItemId;
                Ref.ObjectRef<Result<PartnerAd>> objectRef = this.$result;
                MetricsManager metricsManager = MetricsManager.INSTANCE;
                String partnerId = partnerAdLoadRequest.getPartnerId();
                Endpoints.Sdk.Event event = Endpoints.Sdk.Event.LOAD;
                ChartboostMediationError chartboostMediationError = ChartboostMediationError.CM_LOAD_FAILURE_TIMEOUT;
                String message = chartboostMediationError.getMessage();
                String identifier = partnerAdLoadRequest.getIdentifier();
                Size size = partnerAdLoadRequest.getSize();
                if (size == null || !Intrinsics.areEqual(str2, "adaptive_banner")) {
                    size = null;
                }
                metricsManager.postMetricsDataForFailedEvent(partnerId, event, str, chartboostMediationError, message, (14336 & 32) != 0 ? null : str2, (14336 & 64) != 0 ? null : size, (14336 & 128) != 0 ? null : null, (14336 & 256) != 0 ? null : null, (14336 & 512) != 0 ? null : identifier, (14336 & 1024) != 0 ? null : null, (14336 & 2048) != 0 ? null : Metrics.NetworkType.INSTANCE.getType(z), (14336 & 4096) != 0 ? null : str3, (14336 & 8192) != 0 ? null : partnerAdLoadRequest.getPartnerPlacement());
                Result.Companion companion = Result.INSTANCE;
                objectRef.element = Result.m14000constructorimpl(ResultKt.createFailure(new ChartboostMediationAdException(chartboostMediationError)));
                Unit unit = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartnerController$routeLoad$job$2(PartnerController partnerController, PartnerAdLoadRequest partnerAdLoadRequest, Set<Metrics> set, String str, String str2, boolean z, String str3, Context context, Ref.ObjectRef<Result<PartnerAd>> objectRef, Continuation<? super PartnerController$routeLoad$job$2> continuation) {
        super(2, continuation);
        this.this$0 = partnerController;
        this.$request = partnerAdLoadRequest;
        this.$loadMetricsSet = set;
        this.$auctionId = str;
        this.$lineItemId = str2;
        this.$isMediation = z;
        this.$placementType = str3;
        this.$context = context;
        this.$result = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PartnerController$routeLoad$job$2(this.this$0, this.$request, this.$loadMetricsSet, this.$auctionId, this.$lineItemId, this.$isMediation, this.$placementType, this.$context, this.$result, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$request, this.$loadMetricsSet, this.$auctionId, this.$lineItemId, this.$isMediation, this.$placementType, this.$context, this.$result, null);
            this.label = 1;
            if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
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
        return ((PartnerController$routeLoad$job$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
