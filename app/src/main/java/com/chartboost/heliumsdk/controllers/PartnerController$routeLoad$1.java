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
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController", f = "PartnerController.kt", i = {0}, l = {567}, m = "routeLoad-eH_QyT8$Helium_release", n = {"result"}, s = {"L$0"})
/* loaded from: classes4.dex */
public final class PartnerController$routeLoad$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PartnerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartnerController$routeLoad$1(PartnerController partnerController, Continuation<? super PartnerController$routeLoad$1> continuation) {
        super(continuation);
        this.this$0 = partnerController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws IllegalArgumentException {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM7135routeLoadeH_QyT8$Helium_release = this.this$0.m7135routeLoadeH_QyT8$Helium_release(null, null, null, false, null, null, null, this);
        return objM7135routeLoadeH_QyT8$Helium_release == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM7135routeLoadeH_QyT8$Helium_release : Result.m13999boximpl(objM7135routeLoadeH_QyT8$Helium_release);
    }
}
