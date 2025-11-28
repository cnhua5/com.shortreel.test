package com.chartboost.heliumsdk.controllers;

import com.chartboost.heliumsdk.domain.Bids;
import com.chartboost.heliumsdk.domain.CachedAd;
import com.chartboost.heliumsdk.network.ChartboostMediationNetworking;
import com.chartboost.heliumsdk.utils.Environment;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.AdController$createInteractionListener$1$onImpressionTracked$1", f = "AdController.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class AdController$createInteractionListener$1$onImpressionTracked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bids $bids;
    final /* synthetic */ CachedAd $cachedAd;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdController$createInteractionListener$1$onImpressionTracked$1(Bids bids, CachedAd cachedAd, Continuation<? super AdController$createInteractionListener$1$onImpressionTracked$1> continuation) {
        super(2, continuation);
        this.$bids = bids;
        this.$cachedAd = cachedAd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdController$createInteractionListener$1$onImpressionTracked$1(this.$bids, this.$cachedAd, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ChartboostMediationNetworking chartboostMediationNetworking = ChartboostMediationNetworking.INSTANCE;
            String appSetId = Environment.INSTANCE.getAppSetId();
            String auctionId = this.$bids.getAuctionId();
            String loadId = this.$cachedAd.getLoadId();
            this.label = 1;
            if (chartboostMediationNetworking.trackPartnerImpression(appSetId, auctionId, loadId, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AdController$createInteractionListener$1$onImpressionTracked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
