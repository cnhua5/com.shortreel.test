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
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.BidController", f = "BidController.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {46}, m = "loadBids-hUnOzRk", n = {"this", "context", "bids", "bannerSize", "adInteractionListener", "loadMetricsSet", "activeBid"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes4.dex */
public final class BidController$loadBids$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BidController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BidController$loadBids$1(BidController bidController, Continuation<? super BidController$loadBids$1> continuation) {
        super(continuation);
        this.this$0 = bidController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM7134loadBidshUnOzRk = this.this$0.m7134loadBidshUnOzRk(null, null, null, null, null, this);
        return objM7134loadBidshUnOzRk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM7134loadBidshUnOzRk : Result.m13999boximpl(objM7134loadBidshUnOzRk);
    }
}
