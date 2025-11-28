package com.chartboost.heliumsdk.controllers;

import android.content.Context;
import com.chartboost.heliumsdk.domain.Metrics;
import com.chartboost.heliumsdk.domain.PartnerConfiguration;
import java.util.Map;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$setUpAdapters$3$3$1", f = "PartnerController.kt", i = {0}, l = {211}, m = "invokeSuspend", n = {"start$iv"}, s = {"J$0"})
@SourceDebugExtension({"SMAP\nPartnerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$setUpAdapters$3$3$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,969:1\n17#2,6:970\n*S KotlinDebug\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$setUpAdapters$3$3$1\n*L\n207#1:970,6\n*E\n"})
/* loaded from: classes4.dex */
public final class PartnerController$setUpAdapters$3$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Metrics $metrics;
    final /* synthetic */ Map<String, PartnerConfiguration> $partnerConfigurationMap;
    final /* synthetic */ String $partnerId;
    long J$0;
    int label;
    final /* synthetic */ PartnerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartnerController$setUpAdapters$3$3$1(PartnerController partnerController, String str, Map<String, PartnerConfiguration> map, Metrics metrics, Context context, Continuation<? super PartnerController$setUpAdapters$3$3$1> continuation) {
        super(2, continuation);
        this.this$0 = partnerController;
        this.$partnerId = str;
        this.$partnerConfigurationMap = map;
        this.$metrics = metrics;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PartnerController$setUpAdapters$3$3$1(this.this$0, this.$partnerId, this.$partnerConfigurationMap, this.$metrics, this.$context, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            long r0 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r12)
            r6 = r11
            goto L5e
        L12:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1a:
            kotlin.ResultKt.throwOnFailure(r12)
            com.chartboost.heliumsdk.controllers.PartnerController r1 = r11.this$0
            java.lang.String r12 = r11.$partnerId
            java.util.Map<java.lang.String, com.chartboost.heliumsdk.domain.PartnerConfiguration> r3 = r11.$partnerConfigurationMap
            com.chartboost.heliumsdk.domain.Metrics r5 = r11.$metrics
            r4 = r2
            android.content.Context r2 = r11.$context
            long r7 = java.lang.System.currentTimeMillis()
            java.util.Map r6 = r1.getAdapters()
            java.lang.Object r12 = r6.get(r12)
            com.chartboost.heliumsdk.domain.PartnerAdapter r12 = (com.chartboost.heliumsdk.domain.PartnerAdapter) r12
            if (r12 == 0) goto L60
            java.lang.String r6 = r12.getPartnerId()
            java.lang.Object r3 = r3.get(r6)
            com.chartboost.heliumsdk.domain.PartnerConfiguration r3 = (com.chartboost.heliumsdk.domain.PartnerConfiguration) r3
            if (r3 == 0) goto L60
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.Long r6 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r9)
            r5.setStart(r6)
            r11.J$0 = r7
            r11.label = r4
            r6 = r11
            r4 = r3
            r3 = r12
            java.lang.Object r12 = com.chartboost.heliumsdk.controllers.PartnerController.access$setUp(r1, r2, r3, r4, r5, r6)
            if (r12 != r0) goto L5d
            return r0
        L5d:
            r0 = r7
        L5e:
            r7 = r0
            goto L61
        L60:
            r6 = r11
        L61:
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r7
            java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            com.chartboost.heliumsdk.domain.Metrics r0 = r6.$metrics
            java.lang.String r1 = r6.$partnerId
            long r2 = r12.longValue()
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r2)
            r0.setDuration(r2)
            com.chartboost.heliumsdk.controllers.PartnerController$Companion r2 = com.chartboost.heliumsdk.controllers.PartnerController.INSTANCE
            java.util.Map r3 = r2.getAdapterInfo()
            java.lang.Object r3 = r3.get(r1)
            com.chartboost.heliumsdk.domain.AdapterInfo r3 = (com.chartboost.heliumsdk.domain.AdapterInfo) r3
            java.lang.String r4 = ""
            if (r3 == 0) goto L8f
            java.lang.String r3 = r3.getPartnerVersion()
            if (r3 != 0) goto L90
        L8f:
            r3 = r4
        L90:
            r0.setPartnerSdkVersion(r3)
            java.util.Map r2 = r2.getAdapterInfo()
            java.lang.Object r1 = r2.get(r1)
            com.chartboost.heliumsdk.domain.AdapterInfo r1 = (com.chartboost.heliumsdk.domain.AdapterInfo) r1
            if (r1 == 0) goto La7
            java.lang.String r1 = r1.getAdapterVersion()
            if (r1 != 0) goto La6
            goto La7
        La6:
            r4 = r1
        La7:
            r0.setPartnerAdapterVersion(r4)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.PartnerController$setUpAdapters$3$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Long> continuation) {
        return ((PartnerController$setUpAdapters$3$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
