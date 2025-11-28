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
@DebugMetadata(c = "com.chartboost.mediation.chartboostadapter.ChartboostAdapter", f = "ChartboostAdapter.kt", i = {0, 0, 0}, l = {959}, m = "loadInterstitialAd-0E7RQCE", n = {"this", "request", "partnerAdListener"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes4.dex */
public final class ChartboostAdapter$loadInterstitialAd$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChartboostAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartboostAdapter$loadInterstitialAd$1(ChartboostAdapter chartboostAdapter, Continuation<? super ChartboostAdapter$loadInterstitialAd$1> continuation) {
        super(continuation);
        this.this$0 = chartboostAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM7152loadInterstitialAd0E7RQCE = this.this$0.m7152loadInterstitialAd0E7RQCE(null, null, this);
        return objM7152loadInterstitialAd0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM7152loadInterstitialAd0E7RQCE : Result.m13999boximpl(objM7152loadInterstitialAd0E7RQCE);
    }
}
