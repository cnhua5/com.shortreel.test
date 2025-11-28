package com.chartboost.heliumsdk.ad;

import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.thinkup.expressad.foundation.o0.on;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", on.mo, "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 ChartboostMediationFullscreenAd.kt\ncom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd\n*L\n1#1,110:1\n333#2,10:111\n*E\n"})
/* loaded from: classes4.dex */
public final class ChartboostMediationFullscreenAd$showAd$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    final /* synthetic */ Ref.ObjectRef $showResult$inlined;
    final /* synthetic */ ChartboostMediationFullscreenAd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartboostMediationFullscreenAd$showAd$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Companion companion, Ref.ObjectRef objectRef, ChartboostMediationFullscreenAd chartboostMediationFullscreenAd) {
        super(companion);
        this.$showResult$inlined = objectRef;
        this.this$0 = chartboostMediationFullscreenAd;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [T, com.chartboost.heliumsdk.ad.ChartboostMediationAdShowResult] */
    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
        this.$showResult$inlined.element = this.this$0.createFailureShowResult(exception instanceof ChartboostMediationAdException ? ((ChartboostMediationAdException) exception).getChartboostMediationError() : ChartboostMediationError.CM_SHOW_FAILURE_EXCEPTION);
        this.this$0.invalidate();
    }
}
