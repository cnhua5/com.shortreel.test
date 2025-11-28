package com.chartboost.heliumsdk.controllers;

import android.content.Context;
import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.domain.Metrics;
import com.chartboost.heliumsdk.domain.PartnerAd;
import com.chartboost.heliumsdk.domain.PartnerAdListener;
import com.chartboost.heliumsdk.domain.PartnerAdLoadRequest;
import com.chartboost.heliumsdk.domain.PartnerAdapter;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$routeLoad$job$2$1$1$1$1$1", f = "PartnerController.kt", i = {}, l = {502}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class PartnerController$routeLoad$job$2$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PartnerAdapter $adapter;
    final /* synthetic */ String $auctionId;
    final /* synthetic */ Context $context;
    final /* synthetic */ Metrics $metrics;
    final /* synthetic */ PartnerAdLoadRequest $request;
    final /* synthetic */ Ref.ObjectRef<Result<PartnerAd>> $result;
    int label;
    final /* synthetic */ PartnerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartnerController$routeLoad$job$2$1$1$1$1$1(Metrics metrics, PartnerAdapter partnerAdapter, Context context, PartnerAdLoadRequest partnerAdLoadRequest, PartnerController partnerController, String str, Ref.ObjectRef<Result<PartnerAd>> objectRef, Continuation<? super PartnerController$routeLoad$job$2$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$metrics = metrics;
        this.$adapter = partnerAdapter;
        this.$context = context;
        this.$request = partnerAdLoadRequest;
        this.this$0 = partnerController;
        this.$auctionId = str;
        this.$result = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PartnerController$routeLoad$job$2$1$1$1$1$1(this.$metrics, this.$adapter, this.$context, this.$request, this.this$0, this.$auctionId, this.$result, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ChartboostMediationError chartboostMediationError;
        T value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$metrics.setStart(Boxing.boxLong(System.currentTimeMillis()));
                PartnerAdapter partnerAdapter = this.$adapter;
                Context context = this.$context;
                PartnerAdLoadRequest partnerAdLoadRequest = this.$request;
                PartnerAdListener partnerAdListenerCreatePartnerAdListener = this.this$0.createPartnerAdListener(partnerAdLoadRequest.getAdInteractionListener(), this.$auctionId);
                this.label = 1;
                Object objMo7141loadBWLJW6A = partnerAdapter.mo7141loadBWLJW6A(context, partnerAdLoadRequest, partnerAdListenerCreatePartnerAdListener, this);
                value = objMo7141loadBWLJW6A;
                if (objMo7141loadBWLJW6A == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                value = ((Result) obj).getValue();
            }
            PartnerController partnerController = this.this$0;
            Metrics metrics = this.$metrics;
            Ref.ObjectRef<Result<PartnerAd>> objectRef = this.$result;
            partnerController.handleLoadResult(value, metrics);
            objectRef.element = value;
        } catch (Exception e) {
            this.$metrics.setEnd(Boxing.boxLong(System.currentTimeMillis()));
            this.$metrics.setSuccess(false);
            Metrics metrics2 = this.$metrics;
            ChartboostMediationAdException chartboostMediationAdException = e instanceof ChartboostMediationAdException ? (ChartboostMediationAdException) e : null;
            if (chartboostMediationAdException == null || (chartboostMediationError = chartboostMediationAdException.getChartboostMediationError()) == null) {
                chartboostMediationError = ChartboostMediationError.CM_LOAD_FAILURE_EXCEPTION;
            }
            metrics2.setChartboostMediationError(chartboostMediationError);
            this.$metrics.setChartboostMediationErrorMessage(e.getMessage());
            Ref.ObjectRef<Result<PartnerAd>> objectRef2 = this.$result;
            Result.Companion companion = Result.INSTANCE;
            objectRef2.element = Result.m14000constructorimpl(ResultKt.createFailure(new ChartboostMediationAdException(ChartboostMediationError.CM_LOAD_FAILURE_EXCEPTION)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PartnerController$routeLoad$job$2$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
