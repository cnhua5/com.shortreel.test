package com.chartboost.heliumsdk;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.ChartboostMediationInternal", f = "ChartboostMediationInternal.kt", i = {}, l = {72}, m = "initialize-yxL6bBk$Helium_release", n = {}, s = {})
/* loaded from: classes4.dex */
public final class ChartboostMediationInternal$initialize$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChartboostMediationInternal this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartboostMediationInternal$initialize$1(ChartboostMediationInternal chartboostMediationInternal, Continuation<? super ChartboostMediationInternal$initialize$1> continuation) {
        super(continuation);
        this.this$0 = chartboostMediationInternal;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM7129initializeyxL6bBk$Helium_release = this.this$0.m7129initializeyxL6bBk$Helium_release(null, null, null, null, this);
        return objM7129initializeyxL6bBk$Helium_release == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM7129initializeyxL6bBk$Helium_release : Result.m13999boximpl(objM7129initializeyxL6bBk$Helium_release);
    }
}
