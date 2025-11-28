package com.chartboost.heliumsdk;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.ChartboostMediationInternal$initialize$2", f = "ChartboostMediationInternal.kt", i = {0, 1}, l = {136, 143}, m = "invokeSuspend", n = {"localPrivacyController", "localPrivacyController"}, s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class ChartboostMediationInternal$initialize$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ String $appId;
    final /* synthetic */ String $appSignature;
    final /* synthetic */ Context $context;
    final /* synthetic */ HeliumInitializationOptions $options;
    Object L$0;
    int label;
    final /* synthetic */ ChartboostMediationInternal this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartboostMediationInternal$initialize$2(Context context, ChartboostMediationInternal chartboostMediationInternal, String str, String str2, HeliumInitializationOptions heliumInitializationOptions, Continuation<? super ChartboostMediationInternal$initialize$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.this$0 = chartboostMediationInternal;
        this.$appId = str;
        this.$appSignature = str2;
        this.$options = heliumInitializationOptions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ChartboostMediationInternal$initialize$2(this.$context, this.this$0, this.$appId, this.$appSignature, this.$options, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x019f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) throws java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.ChartboostMediationInternal$initialize$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Result<Unit>> continuation) {
        return ((ChartboostMediationInternal$initialize$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
