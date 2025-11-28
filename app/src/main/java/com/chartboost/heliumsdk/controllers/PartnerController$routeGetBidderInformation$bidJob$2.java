package com.chartboost.heliumsdk.controllers;

import android.content.Context;
import com.chartboost.heliumsdk.domain.Metrics;
import com.chartboost.heliumsdk.domain.MetricsManager;
import com.chartboost.heliumsdk.domain.PreBidRequest;
import com.chartboost.heliumsdk.network.Endpoints;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$bidJob$2", f = "PartnerController.kt", i = {0}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DECODE_TIME}, m = "invokeSuspend", n = {"metricsDataSet"}, s = {"L$0"})
/* loaded from: classes4.dex */
public final class PartnerController$routeGetBidderInformation$bidJob$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ConcurrentHashMap<String, Map<String, String>> $bidTokens;
    final /* synthetic */ Context $context;
    final /* synthetic */ PreBidRequest $request;
    Object L$0;
    int label;
    final /* synthetic */ PartnerController this$0;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$bidJob$2$1", f = "PartnerController.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$bidJob$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Long>>, Object> {
        final /* synthetic */ ConcurrentHashMap<String, Map<String, String>> $bidTokens;
        final /* synthetic */ Context $context;
        final /* synthetic */ Set<Metrics> $metricsDataSet;
        final /* synthetic */ PreBidRequest $request;
        int label;
        final /* synthetic */ PartnerController this$0;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$bidJob$2$1$1", f = "PartnerController.kt", i = {}, l = {403}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nPartnerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$routeGetBidderInformation$bidJob$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,969:1\n1549#2:970\n1620#2,3:971\n*S KotlinDebug\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$routeGetBidderInformation$bidJob$2$1$1\n*L\n368#1:970\n368#1:971,3\n*E\n"})
        /* renamed from: com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$bidJob$2$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Long>>, Object> {
            final /* synthetic */ ConcurrentHashMap<String, Map<String, String>> $bidTokens;
            final /* synthetic */ Context $context;
            final /* synthetic */ Set<Metrics> $metricsDataSet;
            final /* synthetic */ PreBidRequest $request;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PartnerController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02431(PartnerController partnerController, Set<Metrics> set, ConcurrentHashMap<String, Map<String, String>> concurrentHashMap, Context context, PreBidRequest preBidRequest, Continuation<? super C02431> continuation) {
                super(2, continuation);
                this.this$0 = partnerController;
                this.$metricsDataSet = set;
                this.$bidTokens = concurrentHashMap;
                this.$context = context;
                this.$request = preBidRequest;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                C02431 c02431 = new C02431(this.this$0, this.$metricsDataSet, this.$bidTokens, this.$context, this.$request, continuation);
                c02431.L$0 = obj;
                return c02431;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Long>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super List<Long>>) continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Set<String> setKeySet = this.this$0.getAdapters().keySet();
                Set<Metrics> set = this.$metricsDataSet;
                PartnerController partnerController = this.this$0;
                ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = this.$bidTokens;
                Context context = this.$context;
                PreBidRequest preBidRequest = this.$request;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setKeySet, 10));
                for (String str : setKeySet) {
                    Metrics metrics = new Metrics(str, Endpoints.Sdk.Event.PREBID);
                    set.add(metrics);
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new PartnerController$routeGetBidderInformation$bidJob$2$1$1$1$1(partnerController, str, metrics, concurrentHashMap, context, preBidRequest, null), 3, null));
                    partnerController = partnerController;
                    concurrentHashMap = concurrentHashMap;
                    context = context;
                    preBidRequest = preBidRequest;
                }
                this.label = 1;
                Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
                return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
            }

            @Nullable
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<Long>> continuation) {
                return ((C02431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PartnerController partnerController, Set<Metrics> set, ConcurrentHashMap<String, Map<String, String>> concurrentHashMap, Context context, PreBidRequest preBidRequest, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = partnerController;
            this.$metricsDataSet = set;
            this.$bidTokens = concurrentHashMap;
            this.$context = context;
            this.$request = preBidRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$metricsDataSet, this.$bidTokens, this.$context, this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Long>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Long>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            long prebidFetchTimeoutMs = this.this$0.getPrebidFetchTimeoutMs();
            C02431 c02431 = new C02431(this.this$0, this.$metricsDataSet, this.$bidTokens, this.$context, this.$request, null);
            this.label = 1;
            Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(prebidFetchTimeoutMs, c02431, this);
            return objWithTimeoutOrNull == coroutine_suspended ? coroutine_suspended : objWithTimeoutOrNull;
        }

        @Nullable
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<Long>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartnerController$routeGetBidderInformation$bidJob$2(PreBidRequest preBidRequest, PartnerController partnerController, ConcurrentHashMap<String, Map<String, String>> concurrentHashMap, Context context, Continuation<? super PartnerController$routeGetBidderInformation$bidJob$2> continuation) {
        super(2, continuation);
        this.$request = preBidRequest;
        this.this$0 = partnerController;
        this.$bidTokens = concurrentHashMap;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PartnerController$routeGetBidderInformation$bidJob$2(this.$request, this.this$0, this.$bidTokens, this.$context, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.Set] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws IllegalArgumentException {
        LinkedHashSet linkedHashSet;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, linkedHashSet2, this.$bidTokens, this.$context, this.$request, null);
            this.L$0 = linkedHashSet2;
            this.label = 1;
            if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            linkedHashSet = linkedHashSet2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r1 = (Set) this.L$0;
            ResultKt.throwOnFailure(obj);
            linkedHashSet = r1;
        }
        MetricsManager.postMetricsData$default(MetricsManager.INSTANCE, linkedHashSet, this.$request.getLoadId(), null, null, null, null, 60, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PartnerController$routeGetBidderInformation$bidJob$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
