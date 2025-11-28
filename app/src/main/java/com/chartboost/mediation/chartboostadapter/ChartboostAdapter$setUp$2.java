package com.chartboost.mediation.chartboostadapter;

import android.content.Context;
import com.chartboost.heliumsdk.HeliumSdk;
import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.domain.PartnerConfiguration;
import com.chartboost.heliumsdk.utils.PartnerLogController;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.LoggingLevel;
import com.chartboost.sdk.callbacks.StartCallback;
import com.chartboost.sdk.events.StartError;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.mediation.chartboostadapter.ChartboostAdapter$setUp$2", f = "ChartboostAdapter.kt", i = {0}, l = {959}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nChartboostAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartboostAdapter.kt\ncom/chartboost/mediation/chartboostadapter/ChartboostAdapter$setUp$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 Json.kt\nkotlinx/serialization/json/JsonKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,958:1\n310#2,9:959\n319#2,2:970\n222#3:968\n1#4:969\n*S KotlinDebug\n*F\n+ 1 ChartboostAdapter.kt\ncom/chartboost/mediation/chartboostadapter/ChartboostAdapter$setUp$2\n*L\n151#1:959,9\n151#1:970,2\n158#1:968\n*E\n"})
/* loaded from: classes4.dex */
public final class ChartboostAdapter$setUp$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ PartnerConfiguration $partnerConfiguration;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartboostAdapter$setUp$2(PartnerConfiguration partnerConfiguration, Context context, Continuation<? super ChartboostAdapter$setUp$2> continuation) {
        super(2, continuation);
        this.$partnerConfiguration = partnerConfiguration;
        this.$context = context;
    }

    public static final void invokeSuspend$lambda$5$resumeOnce(CancellableContinuation<? super Result<Unit>> cancellableContinuation, Object obj) {
        if (cancellableContinuation.isActive()) {
            cancellableContinuation.resumeWith(Result.m14000constructorimpl(Result.m13999boximpl(obj)));
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChartboostAdapter$setUp$2 chartboostAdapter$setUp$2 = new ChartboostAdapter$setUp$2(this.$partnerConfiguration, this.$context, continuation);
        chartboostAdapter$setUp$2.L$0 = obj;
        return chartboostAdapter$setUp$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        PartnerLogController.Companion companion = PartnerLogController.INSTANCE;
        Unit unit = null;
        PartnerLogController.Companion.log$default(companion, PartnerLogController.PartnerAdapterEvents.SETUP_STARTED, null, 2, null);
        PartnerConfiguration partnerConfiguration = this.$partnerConfiguration;
        Context context = this.$context;
        this.L$0 = coroutineScope;
        this.L$1 = partnerConfiguration;
        this.L$2 = context;
        this.label = 1;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        Json.Companion companion2 = Json.INSTANCE;
        JsonObject credentials = partnerConfiguration.getCredentials();
        Intrinsics.checkNotNull(credentials, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        JsonElement jsonElement = (JsonElement) MapsKt.getValue(credentials, "app_id");
        companion2.getSerializersModule();
        String string = StringsKt.trim((CharSequence) companion2.decodeFromJsonElement(StringSerializer.INSTANCE, jsonElement)).toString();
        if (string.length() <= 0) {
            string = null;
        }
        if (string != null) {
            String appSignature = HeliumSdk.getAppSignature();
            if (appSignature != null) {
                Chartboost.setLoggingLevel(LoggingLevel.ALL);
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Intrinsics.checkNotNull(appSignature);
                Chartboost.startWithAppId(applicationContext, string, appSignature, new StartCallback() { // from class: com.chartboost.mediation.chartboostadapter.ChartboostAdapter$setUp$2$1$2$1$1
                    @Override // com.chartboost.sdk.callbacks.StartCallback
                    public final void onStartCompleted(@Nullable StartError startError) {
                        Unit unit2;
                        if (startError != null) {
                            CancellableContinuation<Result<Unit>> cancellableContinuation = cancellableContinuationImpl;
                            PartnerLogController.INSTANCE.log(PartnerLogController.PartnerAdapterEvents.SETUP_FAILED, String.valueOf(startError.getCode()));
                            Result.Companion companion3 = Result.INSTANCE;
                            ChartboostAdapter$setUp$2.invokeSuspend$lambda$5$resumeOnce(cancellableContinuation, Result.m14000constructorimpl(ResultKt.createFailure(new ChartboostMediationAdException(ChartboostAdapter.INSTANCE.getChartboostMediationError$ChartboostAdapter_remoteRelease(startError)))));
                            unit2 = Unit.INSTANCE;
                        } else {
                            unit2 = null;
                        }
                        if (unit2 == null) {
                            CancellableContinuation<Result<Unit>> cancellableContinuation2 = cancellableContinuationImpl;
                            PartnerLogController.Companion companion4 = PartnerLogController.INSTANCE;
                            PartnerLogController.PartnerAdapterEvents partnerAdapterEvents = PartnerLogController.PartnerAdapterEvents.SETUP_SUCCEEDED;
                            PartnerLogController.Companion.log$default(companion4, partnerAdapterEvents, null, 2, null);
                            Result.Companion companion5 = Result.INSTANCE;
                            PartnerLogController.Companion.log$default(companion4, partnerAdapterEvents, null, 2, null);
                            ChartboostAdapter$setUp$2.invokeSuspend$lambda$5$resumeOnce(cancellableContinuation2, Result.m14000constructorimpl(Unit.INSTANCE));
                        }
                    }
                });
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                companion.log(PartnerLogController.PartnerAdapterEvents.SETUP_FAILED, "Missing application signature.");
                Result.Companion companion3 = Result.INSTANCE;
                invokeSuspend$lambda$5$resumeOnce(cancellableContinuationImpl, Result.m14000constructorimpl(ResultKt.createFailure(new ChartboostMediationAdException(ChartboostMediationError.CM_INITIALIZATION_FAILURE_INVALID_CREDENTIALS))));
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            companion.log(PartnerLogController.PartnerAdapterEvents.SETUP_FAILED, "Missing application ID.");
            Result.Companion companion4 = Result.INSTANCE;
            invokeSuspend$lambda$5$resumeOnce(cancellableContinuationImpl, Result.m14000constructorimpl(ResultKt.createFailure(new ChartboostMediationAdException(ChartboostMediationError.CM_INITIALIZATION_FAILURE_INVALID_CREDENTIALS))));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    @Nullable
    /* renamed from: invoke */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Result<Unit>> continuation) {
        return ((ChartboostAdapter$setUp$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
