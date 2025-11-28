package com.chartboost.heliumsdk.ad;

import com.chartboost.heliumsdk.utils.LogController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$startAdFetchJob$2$1$1", f = "ChartboostMediationFullscreenAdQueue.kt", i = {0}, l = {384}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes4.dex */
public final class ChartboostMediationFullscreenAdQueue$startAdFetchJob$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChartboostMediationFullscreenAd $ad;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChartboostMediationFullscreenAdQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartboostMediationFullscreenAdQueue$startAdFetchJob$2$1$1(ChartboostMediationFullscreenAdQueue chartboostMediationFullscreenAdQueue, ChartboostMediationFullscreenAd chartboostMediationFullscreenAd, Continuation<? super ChartboostMediationFullscreenAdQueue$startAdFetchJob$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = chartboostMediationFullscreenAdQueue;
        this.$ad = chartboostMediationFullscreenAd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChartboostMediationFullscreenAdQueue$startAdFetchJob$2$1$1 chartboostMediationFullscreenAdQueue$startAdFetchJob$2$1$1 = new ChartboostMediationFullscreenAdQueue$startAdFetchJob$2$1$1(this.this$0, this.$ad, continuation);
        chartboostMediationFullscreenAdQueue$startAdFetchJob$2$1$1.L$0 = obj;
        return chartboostMediationFullscreenAdQueue$startAdFetchJob$2$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Unit unit;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            long j = this.this$0.queuedAdTtlMs;
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ChartboostMediationFullscreenAdListener listener = this.$ad.getListener();
        if (listener != null) {
            listener.onAdExpired(this.$ad);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            ChartboostMediationFullscreenAdQueue chartboostMediationFullscreenAdQueue = this.this$0;
            LogController.INSTANCE.w("The fullscreen ad queue for: " + chartboostMediationFullscreenAdQueue.getPlacementName() + " has ad listener is null. Cannot expire ad.");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ChartboostMediationFullscreenAdQueue$startAdFetchJob$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
