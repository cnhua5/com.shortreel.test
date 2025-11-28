package com.chartboost.heliumsdk.controllers;

import android.content.Context;
import com.chartboost.heliumsdk.controllers.PartnerController;
import com.chartboost.heliumsdk.domain.AppConfigStorage;
import com.chartboost.heliumsdk.domain.Metrics;
import com.chartboost.heliumsdk.domain.MetricsManager;
import com.chartboost.heliumsdk.domain.PartnerAd;
import com.chartboost.heliumsdk.domain.PartnerAdapter;
import com.chartboost.heliumsdk.network.Endpoints;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$routeShow$partnerShowJob$2", f = "PartnerController.kt", i = {0}, l = {655}, m = "invokeSuspend", n = {"metricsDataSet"}, s = {"L$0"})
/* loaded from: classes4.dex */
public final class PartnerController$routeShow$partnerShowJob$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $auctionIdentifier;
    final /* synthetic */ Context $context;
    final /* synthetic */ Ref.ObjectRef<PartnerController.PartnerShowResult> $internalAdShowResult;
    final /* synthetic */ String $loadId;
    final /* synthetic */ PartnerAd $partnerAd;
    Object L$0;
    int label;
    final /* synthetic */ PartnerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartnerController$routeShow$partnerShowJob$2(PartnerAd partnerAd, PartnerController partnerController, Ref.ObjectRef<PartnerController.PartnerShowResult> objectRef, String str, String str2, Context context, Continuation<? super PartnerController$routeShow$partnerShowJob$2> continuation) {
        super(2, continuation);
        this.$partnerAd = partnerAd;
        this.this$0 = partnerController;
        this.$internalAdShowResult = objectRef;
        this.$loadId = str;
        this.$auctionIdentifier = str2;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PartnerController$routeShow$partnerShowJob$2(this.$partnerAd, this.this$0, this.$internalAdShowResult, this.$loadId, this.$auctionIdentifier, this.$context, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.chartboost.heliumsdk.controllers.PartnerController$PartnerShowResult] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.Set] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws IllegalArgumentException {
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            Metrics metrics = new Metrics(this.$partnerAd.getRequest().getPartnerId(), Endpoints.Sdk.Event.SHOW);
            linkedHashSet3.add(metrics);
            PartnerAdapter partnerAdapter = this.this$0.getAdapters().get(this.$partnerAd.getRequest().getPartnerId());
            if (partnerAdapter == null) {
                linkedHashSet = linkedHashSet3;
                this.$internalAdShowResult.element = new PartnerController.PartnerShowResult(this.$partnerAd, linkedHashSet);
                MetricsManager.postMetricsData$default(MetricsManager.INSTANCE, linkedHashSet, this.$loadId, null, null, null, null, 60, null);
                return Unit.INSTANCE;
            }
            String str = this.$auctionIdentifier;
            PartnerController partnerController = this.this$0;
            Context context = this.$context;
            PartnerAd partnerAd = this.$partnerAd;
            metrics.setAuctionId(str);
            PartnerController$routeShow$partnerShowJob$2$1$1 partnerController$routeShow$partnerShowJob$2$1$1 = new PartnerController$routeShow$partnerShowJob$2$1$1(metrics, partnerController, partnerAdapter, context, partnerAd, null);
            this.L$0 = linkedHashSet3;
            this.label = 1;
            Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(AppConfigStorage.INSTANCE.getShowTimeoutSeconds() * 1000, partnerController$routeShow$partnerShowJob$2$1$1, this);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            linkedHashSet2 = linkedHashSet3;
            obj = objWithTimeoutOrNull;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r0 = (Set) this.L$0;
            ResultKt.throwOnFailure(obj);
            linkedHashSet2 = r0;
        }
        linkedHashSet = linkedHashSet2;
        this.$internalAdShowResult.element = new PartnerController.PartnerShowResult(this.$partnerAd, linkedHashSet);
        MetricsManager.postMetricsData$default(MetricsManager.INSTANCE, linkedHashSet, this.$loadId, null, null, null, null, 60, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PartnerController$routeShow$partnerShowJob$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
