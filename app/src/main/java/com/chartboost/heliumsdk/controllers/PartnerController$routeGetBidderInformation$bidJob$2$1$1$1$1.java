package com.chartboost.heliumsdk.controllers;

import android.content.Context;
import com.chartboost.heliumsdk.domain.Metrics;
import com.chartboost.heliumsdk.domain.PreBidRequest;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$bidJob$2$1$1$1$1", f = "PartnerController.kt", i = {0}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL}, m = "invokeSuspend", n = {"start$iv"}, s = {"J$0"})
@SourceDebugExtension({"SMAP\nPartnerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$routeGetBidderInformation$bidJob$2$1$1$1$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,969:1\n17#2,6:970\n*S KotlinDebug\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$routeGetBidderInformation$bidJob$2$1$1$1$1\n*L\n373#1:970,6\n*E\n"})
/* loaded from: classes4.dex */
public final class PartnerController$routeGetBidderInformation$bidJob$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    final /* synthetic */ ConcurrentHashMap<String, Map<String, String>> $bidTokens;
    final /* synthetic */ Context $context;
    final /* synthetic */ Metrics $metrics;
    final /* synthetic */ String $partnerId;
    final /* synthetic */ PreBidRequest $request;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PartnerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartnerController$routeGetBidderInformation$bidJob$2$1$1$1$1(PartnerController partnerController, String str, Metrics metrics, ConcurrentHashMap<String, Map<String, String>> concurrentHashMap, Context context, PreBidRequest preBidRequest, Continuation<? super PartnerController$routeGetBidderInformation$bidJob$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = partnerController;
        this.$partnerId = str;
        this.$metrics = metrics;
        this.$bidTokens = concurrentHashMap;
        this.$context = context;
        this.$request = preBidRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PartnerController$routeGetBidderInformation$bidJob$2$1$1$1$1(this.this$0, this.$partnerId, this.$metrics, this.$bidTokens, this.$context, this.$request, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L27
            if (r1 != r2) goto L1f
            long r0 = r11.J$0
            java.lang.Object r3 = r11.L$2
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r4 = r11.L$1
            com.chartboost.heliumsdk.domain.Metrics r4 = (com.chartboost.heliumsdk.domain.Metrics) r4
            java.lang.Object r5 = r11.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L1d
            goto L63
        L1d:
            r12 = move-exception
            goto L77
        L1f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L27:
            kotlin.ResultKt.throwOnFailure(r12)
            com.chartboost.heliumsdk.controllers.PartnerController r12 = r11.this$0
            java.lang.String r5 = r11.$partnerId
            com.chartboost.heliumsdk.domain.Metrics r4 = r11.$metrics
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.Map<java.lang.String, java.lang.String>> r3 = r11.$bidTokens
            android.content.Context r1 = r11.$context
            com.chartboost.heliumsdk.domain.PreBidRequest r6 = r11.$request
            long r7 = java.lang.System.currentTimeMillis()
            java.util.Map r12 = r12.getAdapters()
            java.lang.Object r12 = r12.get(r5)
            com.chartboost.heliumsdk.domain.PartnerAdapter r12 = (com.chartboost.heliumsdk.domain.PartnerAdapter) r12
            if (r12 == 0) goto Lab
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r9)
            r4.setStart(r9)
            r11.L$0 = r5     // Catch: java.lang.Exception -> L75
            r11.L$1 = r4     // Catch: java.lang.Exception -> L75
            r11.L$2 = r3     // Catch: java.lang.Exception -> L75
            r11.J$0 = r7     // Catch: java.lang.Exception -> L75
            r11.label = r2     // Catch: java.lang.Exception -> L75
            java.lang.Object r12 = r12.fetchBidderInformation(r1, r6, r11)     // Catch: java.lang.Exception -> L75
            if (r12 != r0) goto L62
            return r0
        L62:
            r0 = r7
        L63:
            java.util.Map r12 = (java.util.Map) r12     // Catch: java.lang.Exception -> L1d
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L1d
            java.lang.Long r6 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r6)     // Catch: java.lang.Exception -> L1d
            r4.setEnd(r6)     // Catch: java.lang.Exception -> L1d
            r4.setSuccess(r2)     // Catch: java.lang.Exception -> L1d
        L73:
            r7 = r0
            goto La8
        L75:
            r12 = move-exception
            r0 = r7
        L77:
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r6)
            r4.setEnd(r2)
            r2 = 0
            r4.setSuccess(r2)
            boolean r2 = r12 instanceof com.chartboost.heliumsdk.domain.ChartboostMediationAdException
            if (r2 == 0) goto L8e
            r2 = r12
            com.chartboost.heliumsdk.domain.ChartboostMediationAdException r2 = (com.chartboost.heliumsdk.domain.ChartboostMediationAdException) r2
            goto L8f
        L8e:
            r2 = 0
        L8f:
            if (r2 == 0) goto L97
            com.chartboost.heliumsdk.domain.ChartboostMediationError r2 = r2.getChartboostMediationError()
            if (r2 != 0) goto L99
        L97:
            com.chartboost.heliumsdk.domain.ChartboostMediationError r2 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_PREBID_FAILURE_EXCEPTION
        L99:
            r4.setChartboostMediationError(r2)
            java.lang.String r12 = r12.getMessage()
            r4.setChartboostMediationErrorMessage(r12)
            java.util.Map r12 = kotlin.collections.MapsKt.emptyMap()
            goto L73
        La8:
            r3.put(r5, r12)
        Lab:
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r7
            java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            com.chartboost.heliumsdk.domain.Metrics r0 = r11.$metrics
            long r1 = r12.longValue()
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r1)
            r0.setDuration(r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$bidJob$2$1$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Long> continuation) {
        return ((PartnerController$routeGetBidderInformation$bidJob$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
