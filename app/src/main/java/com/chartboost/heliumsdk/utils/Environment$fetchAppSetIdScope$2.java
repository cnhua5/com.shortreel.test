package com.chartboost.heliumsdk.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.utils.Environment$fetchAppSetIdScope$2", f = "Environment.kt", i = {0, 1}, l = {696, 550}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
@SourceDebugExtension({"SMAP\nEnvironment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Environment.kt\ncom/chartboost/heliumsdk/utils/Environment$fetchAppSetIdScope$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,690:1\n107#2,10:691\n*S KotlinDebug\n*F\n+ 1 Environment.kt\ncom/chartboost/heliumsdk/utils/Environment$fetchAppSetIdScope$2\n*L\n547#1:691,10\n*E\n"})
/* loaded from: classes4.dex */
public final class Environment$fetchAppSetIdScope$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    public Environment$fetchAppSetIdScope$2(Continuation<? super Environment$fetchAppSetIdScope$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new Environment$fetchAppSetIdScope$2(continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        if (r3.updateAppSetIdAndScope(r1, r6) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L17
            goto L5d
        L17:
            r7 = move-exception
            goto L65
        L19:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L21:
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r1
            goto L3c
        L2a:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.Mutex r7 = com.chartboost.heliumsdk.utils.Environment.access$getAppSetIdMutex$p()
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r1 = r7.lock(r4, r6)
            if (r1 != r0) goto L3c
            goto L56
        L3c:
            java.lang.Integer r1 = com.chartboost.heliumsdk.utils.Environment.access$get_appSetIdScope$p()     // Catch: java.lang.Throwable -> L57
            if (r1 != 0) goto L5c
            com.chartboost.heliumsdk.HeliumSdk$Companion r1 = com.chartboost.heliumsdk.HeliumSdk.INSTANCE     // Catch: java.lang.Throwable -> L57
            android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto L5c
            com.chartboost.heliumsdk.utils.Environment r3 = com.chartboost.heliumsdk.utils.Environment.INSTANCE     // Catch: java.lang.Throwable -> L57
            r6.L$0 = r7     // Catch: java.lang.Throwable -> L57
            r6.label = r2     // Catch: java.lang.Throwable -> L57
            java.lang.Object r1 = com.chartboost.heliumsdk.utils.Environment.access$updateAppSetIdAndScope(r3, r1, r6)     // Catch: java.lang.Throwable -> L57
            if (r1 != r0) goto L5c
        L56:
            return r0
        L57:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
            goto L65
        L5c:
            r0 = r7
        L5d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L17
            r0.unlock(r4)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L65:
            r0.unlock(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.utils.Environment$fetchAppSetIdScope$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((Environment$fetchAppSetIdScope$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
