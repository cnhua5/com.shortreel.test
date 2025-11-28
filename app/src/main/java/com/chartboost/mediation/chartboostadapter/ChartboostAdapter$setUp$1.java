package com.chartboost.mediation.chartboostadapter;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.mediation.chartboostadapter.ChartboostAdapter", f = "ChartboostAdapter.kt", i = {}, l = {148}, m = "setUp-0E7RQCE", n = {}, s = {})
/* loaded from: classes4.dex */
public final class ChartboostAdapter$setUp$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChartboostAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartboostAdapter$setUp$1(ChartboostAdapter chartboostAdapter, Continuation<? super ChartboostAdapter$setUp$1> continuation) {
        super(continuation);
        this.this$0 = chartboostAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7142setUp0E7RQCE = this.this$0.mo7142setUp0E7RQCE(null, null, this);
        return objMo7142setUp0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7142setUp0E7RQCE : Result.m13999boximpl(objMo7142setUp0E7RQCE);
    }
}
