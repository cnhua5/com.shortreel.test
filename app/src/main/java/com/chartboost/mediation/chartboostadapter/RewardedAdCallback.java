package com.chartboost.mediation.chartboostadapter;

import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import com.chartboost.heliumsdk.domain.PartnerAd;
import com.chartboost.heliumsdk.domain.PartnerAdListener;
import com.chartboost.heliumsdk.domain.PartnerAdLoadRequest;
import com.chartboost.heliumsdk.utils.PartnerLogController;
import com.chartboost.mediation.chartboostadapter.ChartboostAdapter;
import com.chartboost.sdk.callbacks.RewardedCallback;
import com.chartboost.sdk.events.CacheError;
import com.chartboost.sdk.events.CacheEvent;
import com.chartboost.sdk.events.ClickError;
import com.chartboost.sdk.events.ClickEvent;
import com.chartboost.sdk.events.DismissEvent;
import com.chartboost.sdk.events.ImpressionEvent;
import com.chartboost.sdk.events.RewardEvent;
import com.chartboost.sdk.events.ShowError;
import com.chartboost.sdk.events.ShowEvent;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u0007¢\u0006\u0002\u0010\u000bJ\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u001eH\u0016R \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/chartboost/mediation/chartboostadapter/RewardedAdCallback;", "Lcom/chartboost/sdk/callbacks/RewardedCallback;", "request", "Lcom/chartboost/heliumsdk/domain/PartnerAdLoadRequest;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/chartboost/heliumsdk/domain/PartnerAdListener;", "continuationRef", "Ljava/lang/ref/WeakReference;", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlin/Result;", "Lcom/chartboost/heliumsdk/domain/PartnerAd;", "(Lcom/chartboost/heliumsdk/domain/PartnerAdLoadRequest;Lcom/chartboost/heliumsdk/domain/PartnerAdListener;Ljava/lang/ref/WeakReference;)V", "onAdClicked", "", "event", "Lcom/chartboost/sdk/events/ClickEvent;", "error", "Lcom/chartboost/sdk/events/ClickError;", "onAdDismiss", "Lcom/chartboost/sdk/events/DismissEvent;", "onAdLoaded", "Lcom/chartboost/sdk/events/CacheEvent;", "Lcom/chartboost/sdk/events/CacheError;", "onAdRequestedToShow", "Lcom/chartboost/sdk/events/ShowEvent;", "onAdShown", "Lcom/chartboost/sdk/events/ShowError;", "onImpressionRecorded", "Lcom/chartboost/sdk/events/ImpressionEvent;", "onRewardEarned", "Lcom/chartboost/sdk/events/RewardEvent;", "ChartboostAdapter_remoteRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
final class RewardedAdCallback implements RewardedCallback {

    @NotNull
    private final WeakReference<CancellableContinuation<Result<PartnerAd>>> continuationRef;

    @NotNull
    private final PartnerAdListener listener;

    @NotNull
    private final PartnerAdLoadRequest request;

    public RewardedAdCallback(@NotNull PartnerAdLoadRequest request, @NotNull PartnerAdListener listener, @NotNull WeakReference<CancellableContinuation<Result<PartnerAd>>> continuationRef) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(continuationRef, "continuationRef");
        this.request = request;
        this.listener = listener;
        this.continuationRef = continuationRef;
    }

    @Override // com.chartboost.sdk.callbacks.AdCallback
    public void onAdClicked(@NotNull ClickEvent event, @Nullable ClickError error) {
        Intrinsics.checkNotNullParameter(event, "event");
        PartnerLogController.Companion.log$default(PartnerLogController.INSTANCE, PartnerLogController.PartnerAdapterEvents.DID_CLICK, null, 2, null);
        this.listener.onPartnerAdClicked(new PartnerAd(event.getAd(), MapsKt.emptyMap(), this.request));
    }

    @Override // com.chartboost.sdk.callbacks.DismissibleAdCallback
    public void onAdDismiss(@NotNull DismissEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PartnerLogController.Companion.log$default(PartnerLogController.INSTANCE, PartnerLogController.PartnerAdapterEvents.DID_DISMISS, null, 2, null);
        this.listener.onPartnerAdDismissed(new PartnerAd(event.getAd(), MapsKt.emptyMap(), this.request), null);
    }

    @Override // com.chartboost.sdk.callbacks.AdCallback
    public void onAdLoaded(@NotNull CacheEvent event, @Nullable CacheError error) {
        Unit unit;
        Unit unit2;
        Intrinsics.checkNotNullParameter(event, "event");
        Unit unit3 = null;
        if (error != null) {
            PartnerLogController.Companion companion = PartnerLogController.INSTANCE;
            companion.log(PartnerLogController.PartnerAdapterEvents.LOAD_FAILED, String.valueOf(error));
            CancellableContinuation<Result<PartnerAd>> cancellableContinuation = this.continuationRef.get();
            if (cancellableContinuation != null) {
                if (cancellableContinuation.isActive()) {
                    Intrinsics.checkNotNull(cancellableContinuation);
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m14000constructorimpl(Result.m13999boximpl(Result.m14000constructorimpl(ResultKt.createFailure(new ChartboostMediationAdException(ChartboostAdapter.INSTANCE.getChartboostMediationError$ChartboostAdapter_remoteRelease(error)))))));
                }
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                companion.log(PartnerLogController.PartnerAdapterEvents.CUSTOM, "Unable to resume continuation for onAdLoaded. Continuation is null.");
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            PartnerLogController.Companion companion3 = PartnerLogController.INSTANCE;
            PartnerLogController.Companion.log$default(companion3, PartnerLogController.PartnerAdapterEvents.LOAD_SUCCEEDED, null, 2, null);
            CancellableContinuation<Result<PartnerAd>> cancellableContinuation2 = this.continuationRef.get();
            if (cancellableContinuation2 != null) {
                if (cancellableContinuation2.isActive()) {
                    Intrinsics.checkNotNull(cancellableContinuation2);
                    Result.Companion companion4 = Result.INSTANCE;
                    cancellableContinuation2.resumeWith(Result.m14000constructorimpl(Result.m13999boximpl(Result.m14000constructorimpl(new PartnerAd(event.getAd(), MapsKt.emptyMap(), this.request)))));
                }
                unit3 = Unit.INSTANCE;
            }
            if (unit3 == null) {
                companion3.log(PartnerLogController.PartnerAdapterEvents.CUSTOM, "Unable to resume continuation for onAdLoaded. Continuation is null.");
            }
        }
    }

    @Override // com.chartboost.sdk.callbacks.AdCallback
    public void onAdRequestedToShow(@NotNull ShowEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.chartboost.sdk.callbacks.AdCallback
    public void onAdShown(@NotNull ShowEvent event, @Nullable ShowError error) {
        Unit unit;
        Intrinsics.checkNotNullParameter(event, "event");
        if (error != null) {
            ChartboostAdapter.Companion companion = ChartboostAdapter.INSTANCE;
            companion.getOnShowError$ChartboostAdapter_remoteRelease().invoke(event, error);
            companion.setOnShowError$ChartboostAdapter_remoteRelease(new Function2<ShowEvent, ShowError, Unit>() { // from class: com.chartboost.mediation.chartboostadapter.RewardedAdCallback$onAdShown$1$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ShowEvent showEvent, @NotNull ShowError showError) {
                    Intrinsics.checkNotNullParameter(showEvent, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(showError, "<anonymous parameter 1>");
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ShowEvent showEvent, ShowError showError) {
                    invoke2(showEvent, showError);
                    return Unit.INSTANCE;
                }
            });
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            ChartboostAdapter.Companion companion2 = ChartboostAdapter.INSTANCE;
            companion2.getOnShowSuccess$ChartboostAdapter_remoteRelease().invoke();
            companion2.setOnShowSuccess$ChartboostAdapter_remoteRelease(new Function0<Unit>() { // from class: com.chartboost.mediation.chartboostadapter.RewardedAdCallback$onAdShown$2$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.chartboost.sdk.callbacks.AdCallback
    public void onImpressionRecorded(@NotNull ImpressionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PartnerLogController.Companion.log$default(PartnerLogController.INSTANCE, PartnerLogController.PartnerAdapterEvents.DID_TRACK_IMPRESSION, null, 2, null);
        this.listener.onPartnerAdImpression(new PartnerAd(event.getAd(), MapsKt.emptyMap(), this.request));
    }

    @Override // com.chartboost.sdk.callbacks.RewardedCallback
    public void onRewardEarned(@NotNull RewardEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PartnerLogController.Companion.log$default(PartnerLogController.INSTANCE, PartnerLogController.PartnerAdapterEvents.DID_REWARD, null, 2, null);
        this.listener.onPartnerAdRewarded(new PartnerAd(event.getAd(), MapsKt.emptyMap(), this.request));
    }
}
