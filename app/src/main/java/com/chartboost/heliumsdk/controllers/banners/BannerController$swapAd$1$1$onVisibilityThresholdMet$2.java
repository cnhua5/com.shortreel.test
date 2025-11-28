package com.chartboost.heliumsdk.controllers.banners;

import android.view.View;
import com.chartboost.heliumsdk.ad.HeliumBannerAd;
import com.chartboost.heliumsdk.domain.CachedAd;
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
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.banners.BannerController$swapAd$1$1$onVisibilityThresholdMet$2", f = "BannerController.kt", i = {0, 1}, l = {679, 681, 716}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class BannerController$swapAd$1$1$onVisibilityThresholdMet$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HeliumBannerAd $heliumBannerAd;
    final /* synthetic */ CachedAd $nextAd;
    final /* synthetic */ View $nextBannerAdView;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BannerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerController$swapAd$1$1$onVisibilityThresholdMet$2(CachedAd cachedAd, BannerController bannerController, View view, HeliumBannerAd heliumBannerAd, Continuation<? super BannerController$swapAd$1$1$onVisibilityThresholdMet$2> continuation) {
        super(2, continuation);
        this.$nextAd = cachedAd;
        this.this$0 = bannerController;
        this.$nextBannerAdView = view;
        this.$heliumBannerAd = heliumBannerAd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        BannerController$swapAd$1$1$onVisibilityThresholdMet$2 bannerController$swapAd$1$1$onVisibilityThresholdMet$2 = new BannerController$swapAd$1$1$onVisibilityThresholdMet$2(this.$nextAd, this.this$0, this.$nextBannerAdView, this.$heliumBannerAd, continuation);
        bannerController$swapAd$1$1$onVisibilityThresholdMet$2.L$0 = obj;
        return bannerController$swapAd$1$1$onVisibilityThresholdMet$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0122, code lost:
    
        if (r7.trackAdaptiveBannerSize(r8, r9, r12) == r0) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.banners.BannerController$swapAd$1$1$onVisibilityThresholdMet$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((BannerController$swapAd$1$1$onVisibilityThresholdMet$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
