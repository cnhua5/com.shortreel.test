package com.chartboost.heliumsdk.ad;

import android.content.Context;
import com.chartboost.heliumsdk.controllers.AdController;
import com.chartboost.heliumsdk.domain.AdLoadParams;
import com.chartboost.heliumsdk.domain.CachedAd;
import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.domain.Metrics;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAd$Companion$performAdLoad$2$2", f = "ChartboostMediationFullscreenAd.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class ChartboostMediationFullscreenAd$Companion$performAdLoad$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AdController $adController;
    final /* synthetic */ AdLoadParams $adLoadParams;
    final /* synthetic */ Context $context;
    final /* synthetic */ Ref.ObjectRef<Result<CachedAd>> $loadResult;
    final /* synthetic */ Set<Metrics> $metricsSet;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartboostMediationFullscreenAd$Companion$performAdLoad$2$2(Ref.ObjectRef<Result<CachedAd>> objectRef, AdController adController, Context context, AdLoadParams adLoadParams, Set<Metrics> set, Continuation<? super ChartboostMediationFullscreenAd$Companion$performAdLoad$2$2> continuation) {
        super(2, continuation);
        this.$loadResult = objectRef;
        this.$adController = adController;
        this.$context = context;
        this.$adLoadParams = adLoadParams;
        this.$metricsSet = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ChartboostMediationFullscreenAd$Companion$performAdLoad$2$2(this.$loadResult, this.$adController, this.$context, this.$adLoadParams, this.$metricsSet, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws IllegalArgumentException {
        Ref.ObjectRef<Result<CachedAd>> objectRef;
        Ref.ObjectRef<Result<CachedAd>> objectRef2;
        Object value;
        T tM13999boximpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            objectRef = this.$loadResult;
            AdController adController = this.$adController;
            if (adController == null) {
                Result.Companion companion = Result.INSTANCE;
                tM13999boximpl = Result.m13999boximpl(Result.m14000constructorimpl(ResultKt.createFailure(new ChartboostMediationAdException(ChartboostMediationError.CM_LOAD_FAILURE_CHARTBOOST_MEDIATION_NOT_INITIALIZED))));
                objectRef.element = tM13999boximpl;
                return Unit.INSTANCE;
            }
            Context context = this.$context;
            AdLoadParams adLoadParams = this.$adLoadParams;
            Set<Metrics> set = this.$metricsSet;
            this.L$0 = objectRef;
            this.label = 1;
            Object objM7133loadBWLJW6A = adController.m7133loadBWLJW6A(context, adLoadParams, set, this);
            if (objM7133loadBWLJW6A == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef2 = objectRef;
            value = objM7133loadBWLJW6A;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            value = ((Result) obj).getValue();
        }
        Ref.ObjectRef<Result<CachedAd>> objectRef3 = objectRef2;
        tM13999boximpl = Result.m13999boximpl(value);
        objectRef = objectRef3;
        objectRef.element = tM13999boximpl;
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ChartboostMediationFullscreenAd$Companion$performAdLoad$2$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
