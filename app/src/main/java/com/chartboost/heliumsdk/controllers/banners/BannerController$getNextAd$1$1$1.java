package com.chartboost.heliumsdk.controllers.banners;

import com.chartboost.heliumsdk.ad.HeliumBannerAd;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.banners.BannerController$getNextAd$1$1$1", f = "BannerController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class BannerController$getNextAd$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Throwable $error;
    final /* synthetic */ HeliumBannerAd $heliumBannerAd;
    final /* synthetic */ String $loadId;
    int label;
    final /* synthetic */ BannerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerController$getNextAd$1$1$1(HeliumBannerAd heliumBannerAd, String str, Throwable th, BannerController bannerController, Continuation<? super BannerController$getNextAd$1$1$1> continuation) {
        super(2, continuation);
        this.$heliumBannerAd = heliumBannerAd;
        this.$loadId = str;
        this.$error = th;
        this.this$0 = bannerController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BannerController$getNextAd$1$1$1(this.$heliumBannerAd, this.$loadId, this.$error, this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            if (r0 != 0) goto L6a
            kotlin.ResultKt.throwOnFailure(r9)
            com.chartboost.heliumsdk.ad.HeliumBannerAd r9 = r8.$heliumBannerAd
            com.chartboost.heliumsdk.ad.HeliumBannerAdListener r0 = r9.getHeliumBannerAdListener()
            if (r0 == 0) goto L67
            com.chartboost.heliumsdk.ad.HeliumBannerAd r9 = r8.$heliumBannerAd
            java.lang.String r1 = r9.getPlacementName()
            java.lang.String r2 = r8.$loadId
            java.util.Map r3 = kotlin.collections.MapsKt.emptyMap()
            java.lang.Throwable r9 = r8.$error
            boolean r4 = r9 instanceof com.chartboost.heliumsdk.domain.ChartboostMediationAdException
            if (r4 == 0) goto L28
            com.chartboost.heliumsdk.domain.ChartboostMediationAdException r9 = (com.chartboost.heliumsdk.domain.ChartboostMediationAdException) r9
        L26:
            r4 = r9
            goto L30
        L28:
            com.chartboost.heliumsdk.domain.ChartboostMediationAdException r9 = new com.chartboost.heliumsdk.domain.ChartboostMediationAdException
            com.chartboost.heliumsdk.domain.ChartboostMediationError r4 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_UNKNOWN_ERROR
            r9.<init>(r4)
            goto L26
        L30:
            com.chartboost.heliumsdk.controllers.banners.BannerController r9 = r8.this$0
            com.chartboost.heliumsdk.domain.CachedAd r9 = com.chartboost.heliumsdk.controllers.banners.BannerController.access$getCurrentlyShowingAd$p(r9)
            if (r9 == 0) goto L5b
            com.chartboost.heliumsdk.domain.PartnerAd r9 = r9.getPartnerAd()
            if (r9 == 0) goto L5b
            com.chartboost.heliumsdk.domain.PartnerAdUtils r5 = com.chartboost.heliumsdk.domain.PartnerAdUtils.INSTANCE
            com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r6 = r9.getRequest()
            android.util.Size r6 = r6.getSize()
            if (r6 != 0) goto L52
            com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize$Companion r6 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.INSTANCE
            com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize r7 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.STANDARD
            android.util.Size r6 = r6.asSize(r7)
        L52:
            android.util.Size r9 = r5.getCreativeSizeFromPartnerAdDetails(r9, r6)
            if (r9 != 0) goto L59
            goto L5b
        L59:
            r5 = r9
            goto L64
        L5b:
            com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize$Companion r9 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.INSTANCE
            com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize r5 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.STANDARD
            android.util.Size r9 = r9.asSize(r5)
            goto L59
        L64:
            r0.onAdCached(r1, r2, r3, r4, r5)
        L67:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L6a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.banners.BannerController$getNextAd$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((BannerController$getNextAd$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
