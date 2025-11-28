package com.chartboost.heliumsdk.controllers;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.AdController", f = "AdController.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {104, 145}, m = "load-BWLJW6A", n = {"this", "context", "adLoadParams", "metricsSet", "backgroundMonitorOperation", "loadStart", "this", "adLoadParams", "metricsSet", "backgroundMonitorOperation", "auctionResult", "cachedAd", "loadStart"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
/* loaded from: classes4.dex */
public final class AdController$load$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdController$load$1(AdController adController, Continuation<? super AdController$load$1> continuation) {
        super(continuation);
        this.this$0 = adController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws IllegalArgumentException {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM7133loadBWLJW6A = this.this$0.m7133loadBWLJW6A(null, null, null, this);
        return objM7133loadBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM7133loadBWLJW6A : Result.m13999boximpl(objM7133loadBWLJW6A);
    }
}
