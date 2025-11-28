package com.chartboost.heliumsdk;

import com.chartboost.heliumsdk.HeliumSdk;
import com.thinkup.expressad.foundation.o0.on;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", on.mo, "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 HeliumSdk.kt\ncom/chartboost/heliumsdk/HeliumSdk$Companion\n*L\n1#1,110:1\n85#2,2:111\n*E\n"})
/* loaded from: classes4.dex */
public final class HeliumSdk$Companion$start$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    final /* synthetic */ HeliumSdk.HeliumSdkListener $heliumSdkListener$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeliumSdk$Companion$start$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Companion companion, HeliumSdk.HeliumSdkListener heliumSdkListener) {
        super(companion);
        this.$heliumSdkListener$inlined = heliumSdkListener;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(@NotNull CoroutineContext context, @NotNull Throwable th) {
        HeliumSdk.HeliumSdkListener heliumSdkListener = this.$heliumSdkListener$inlined;
        if (heliumSdkListener != null) {
            heliumSdkListener.didInitialize(new Error("Failed to initialize Chartboost Mediation: " + th + AbstractJsonLexerKt.END_OBJ));
        }
    }
}
