package com.chartboost.heliumsdk.controllers;

import android.content.Context;
import com.chartboost.heliumsdk.domain.Metrics;
import com.chartboost.heliumsdk.domain.PartnerAd;
import com.chartboost.heliumsdk.domain.PartnerAdapter;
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
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$routeShow$partnerShowJob$2$1$1", f = "PartnerController.kt", i = {0}, l = {660}, m = "invokeSuspend", n = {"start$iv"}, s = {"J$0"})
@SourceDebugExtension({"SMAP\nPartnerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$routeShow$partnerShowJob$2$1$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,969:1\n17#2,6:970\n*S KotlinDebug\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$routeShow$partnerShowJob$2$1$1\n*L\n658#1:970,6\n*E\n"})
/* loaded from: classes4.dex */
public final class PartnerController$routeShow$partnerShowJob$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    final /* synthetic */ PartnerAdapter $adapter;
    final /* synthetic */ Context $context;
    final /* synthetic */ Metrics $metrics;
    final /* synthetic */ PartnerAd $partnerAd;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PartnerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartnerController$routeShow$partnerShowJob$2$1$1(Metrics metrics, PartnerController partnerController, PartnerAdapter partnerAdapter, Context context, PartnerAd partnerAd, Continuation<? super PartnerController$routeShow$partnerShowJob$2$1$1> continuation) {
        super(2, continuation);
        this.$metrics = metrics;
        this.this$0 = partnerController;
        this.$adapter = partnerAdapter;
        this.$context = context;
        this.$partnerAd = partnerAd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PartnerController$routeShow$partnerShowJob$2$1$1(this.$metrics, this.this$0, this.$adapter, this.$context, this.$partnerAd, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 1
            if (r1 == 0) goto L29
            if (r1 != r2) goto L21
            long r0 = r8.J$0
            java.lang.Object r2 = r8.L$1
            com.chartboost.heliumsdk.controllers.PartnerController r2 = (com.chartboost.heliumsdk.controllers.PartnerController) r2
            java.lang.Object r3 = r8.L$0
            com.chartboost.heliumsdk.domain.Metrics r3 = (com.chartboost.heliumsdk.domain.Metrics) r3
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L1f
            kotlin.Result r9 = (kotlin.Result) r9     // Catch: java.lang.Exception -> L1f
            java.lang.Object r9 = r9.getValue()     // Catch: java.lang.Exception -> L1f
            goto L5a
        L1f:
            r9 = move-exception
            goto L61
        L21:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L29:
            kotlin.ResultKt.throwOnFailure(r9)
            com.chartboost.heliumsdk.domain.Metrics r9 = r8.$metrics
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r3)
            r9.setStart(r1)
            com.chartboost.heliumsdk.controllers.PartnerController r9 = r8.this$0
            com.chartboost.heliumsdk.domain.PartnerAdapter r1 = r8.$adapter
            android.content.Context r3 = r8.$context
            com.chartboost.heliumsdk.domain.PartnerAd r4 = r8.$partnerAd
            com.chartboost.heliumsdk.domain.Metrics r5 = r8.$metrics
            long r6 = java.lang.System.currentTimeMillis()
            r8.L$0 = r5     // Catch: java.lang.Exception -> L5e
            r8.L$1 = r9     // Catch: java.lang.Exception -> L5e
            r8.J$0 = r6     // Catch: java.lang.Exception -> L5e
            r8.label = r2     // Catch: java.lang.Exception -> L5e
            java.lang.Object r1 = r1.mo7143show0E7RQCE(r3, r4, r8)     // Catch: java.lang.Exception -> L5e
            if (r1 != r0) goto L56
            return r0
        L56:
            r2 = r9
            r9 = r1
            r3 = r5
            r0 = r6
        L5a:
            com.chartboost.heliumsdk.controllers.PartnerController.access$handleShowResult(r2, r9, r3)     // Catch: java.lang.Exception -> L1f
            goto L82
        L5e:
            r9 = move-exception
            r3 = r5
            r0 = r6
        L61:
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r4)
            r3.setEnd(r2)
            r2 = 0
            r3.setSuccess(r2)
            com.chartboost.heliumsdk.domain.ChartboostMediationError r2 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_SHOW_FAILURE_EXCEPTION
            r3.setChartboostMediationError(r2)
            java.lang.String r9 = r9.getMessage()
            if (r9 != 0) goto L7f
            java.lang.String r9 = r2.getMessage()
        L7f:
            r3.setChartboostMediationErrorMessage(r9)
        L82:
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r0
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r2)
            com.chartboost.heliumsdk.domain.Metrics r0 = r8.$metrics
            long r1 = r9.longValue()
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r1)
            r0.setDuration(r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.PartnerController$routeShow$partnerShowJob$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Long> continuation) {
        return ((PartnerController$routeShow$partnerShowJob$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
