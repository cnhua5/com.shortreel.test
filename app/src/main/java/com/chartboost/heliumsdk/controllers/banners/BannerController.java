package com.chartboost.heliumsdk.controllers.banners;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.chartboost.heliumsdk.HeliumSdk;
import com.chartboost.heliumsdk.Ilrd;
import com.chartboost.heliumsdk.ad.HeliumBannerAd;
import com.chartboost.heliumsdk.ad.HeliumBannerAdListener;
import com.chartboost.heliumsdk.controllers.AdController;
import com.chartboost.heliumsdk.domain.AppConfigStorage;
import com.chartboost.heliumsdk.domain.CachedAd;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.domain.Metrics;
import com.chartboost.heliumsdk.domain.MetricsManager;
import com.chartboost.heliumsdk.domain.PartnerAd;
import com.chartboost.heliumsdk.domain.PartnerAdUtils;
import com.chartboost.heliumsdk.domain.PlacementStorage;
import com.chartboost.heliumsdk.network.Endpoints;
import com.chartboost.heliumsdk.utils.Environment;
import com.chartboost.heliumsdk.utils.FullscreenAdShowingState;
import com.chartboost.heliumsdk.utils.LogController;
import com.thinkup.core.o0.n0;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0012*\u0001\u0011\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\b\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020.H\u0002J\u0006\u00100\u001a\u00020.J\u0006\u00101\u001a\u00020.J\b\u00102\u001a\u000203H\u0002J\u0017\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107H\u0000¢\u0006\u0002\b8J\u0012\u00109\u001a\u00020.2\b\b\u0002\u0010:\u001a\u00020\u0014H\u0002J\u0018\u0010;\u001a\u00020.2\u0006\u0010<\u001a\u0002032\u0006\u0010=\u001a\u00020>H\u0002J\u0018\u0010?\u001a\u00020.2\u0006\u0010@\u001a\u00020\r2\u0006\u0010<\u001a\u000203H\u0002J\u0012\u0010A\u001a\u00020.2\b\u0010@\u001a\u0004\u0018\u00010\rH\u0002J\u0006\u0010B\u001a\u00020.J\u0006\u0010C\u001a\u00020.J\u0006\u0010D\u001a\u00020.J\b\u0010E\u001a\u00020.H\u0002J\r\u0010F\u001a\u00020.H\u0000¢\u0006\u0002\bGJ\b\u0010H\u001a\u00020.H\u0002J\b\u0010I\u001a\u00020.H\u0002J\b\u0010J\u001a\u00020.H\u0002J(\u0010K\u001a\u00020.2\u0006\u0010L\u001a\u00020\u000b2\u0006\u0010M\u001a\u0002032\u0006\u0010N\u001a\u0002032\u0006\u0010<\u001a\u000203H\u0002J\b\u0010O\u001a\u00020.H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/chartboost/heliumsdk/controllers/banners/BannerController;", "", "heliumBannerAdRef", "Ljava/lang/ref/WeakReference;", "Lcom/chartboost/heliumsdk/ad/HeliumBannerAd;", "fullscreenAdShowingState", "Lcom/chartboost/heliumsdk/utils/FullscreenAdShowingState;", n0.o.mo, "Lcom/chartboost/heliumsdk/Ilrd;", "(Ljava/lang/ref/WeakReference;Lcom/chartboost/heliumsdk/utils/FullscreenAdShowingState;Lcom/chartboost/heliumsdk/Ilrd;)V", "bannerShownUptimeMillis", "", "currentlyShowingAd", "Lcom/chartboost/heliumsdk/domain/CachedAd;", "fetchAdJob", "Lkotlinx/coroutines/Job;", "fullscreenAdShowingStateObserver", "com/chartboost/heliumsdk/controllers/banners/BannerController$fullscreenAdShowingStateObserver$1", "Lcom/chartboost/heliumsdk/controllers/banners/BannerController$fullscreenAdShowingStateObserver$1;", "isAutoRefreshResumed", "", "isHeliumBannerAdReadyToRefresh", "isPublisherTriggeredLoad", "isShowingAd", "mainHandler", "Landroid/os/Handler;", "maxRefreshTime", "", "maxTriesUntilPenaltyTime", "nextAd", "nextAdJob", "refreshTimeMillis", "getRefreshTimeMillis", "()I", "refreshesFailed", "shouldAutoRefresh", "getShouldAutoRefresh", "()Z", "shownDurationMillis", "swapAdJob", "timeToVerifyAdSizeJobMillis", "getTimeToVerifyAdSizeJobMillis", "()J", "visibilityTracker", "Lcom/chartboost/heliumsdk/controllers/banners/VisibilityTracker;", "cancelAllJobs", "", "checkAndResumeRefresh", "clearAd", "destroy", "getBannerAdPlacementName", "", "getCreativeSizeDips", "Landroid/util/Size;", "bannerSize", "Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;", "getCreativeSizeDips$Helium_release", "getNextAd", "forceRefresh", "handleLoadFailure", "loadId", "error", "", "handleLoadSuccess", "cachedAd", "invalidateAd", "load", "onHeliumBannerAdPauseRefresh", "onHeliumBannerAdResumeRefresh", "pauseRefresh", "renewCachedAd", "renewCachedAd$Helium_release", "resetState", "scheduleAdSwap", "scheduleNextRefresh", "sendShowMetricsData", "startTime", HandleInvocationsFromAdViewer.KEY_OM_PARTNER, "auctionId", "swapAd", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBannerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerController.kt\ncom/chartboost/heliumsdk/controllers/banners/BannerController\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,810:1\n49#2,4:811\n*S KotlinDebug\n*F\n+ 1 BannerController.kt\ncom/chartboost/heliumsdk/controllers/banners/BannerController\n*L\n356#1:811,4\n*E\n"})
/* loaded from: classes4.dex */
public final class BannerController {
    private long bannerShownUptimeMillis;

    @Nullable
    private CachedAd currentlyShowingAd;

    @Nullable
    private Job fetchAdJob;

    @Nullable
    private final FullscreenAdShowingState fullscreenAdShowingState;

    @NotNull
    private final BannerController$fullscreenAdShowingStateObserver$1 fullscreenAdShowingStateObserver;

    @NotNull
    private final WeakReference<HeliumBannerAd> heliumBannerAdRef;

    @Nullable
    private final Ilrd ilrd;
    private boolean isAutoRefreshResumed;
    private boolean isHeliumBannerAdReadyToRefresh;
    private boolean isPublisherTriggeredLoad;
    private boolean isShowingAd;

    @NotNull
    private final Handler mainHandler;
    private final int maxRefreshTime;
    private final int maxTriesUntilPenaltyTime;

    @Nullable
    private CachedAd nextAd;

    @Nullable
    private Job nextAdJob;
    private int refreshesFailed;
    private long shownDurationMillis;

    @Nullable
    private Job swapAdJob;

    @Nullable
    private VisibilityTracker visibilityTracker;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.banners.BannerController$handleLoadFailure$1", f = "BannerController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.controllers.banners.BannerController$handleLoadFailure$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Throwable $error;
        final /* synthetic */ String $loadId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Throwable th, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadId = str;
            this.$error = th;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BannerController.this.new AnonymousClass1(this.$loadId, this.$error, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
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
                if (r0 != 0) goto L76
                kotlin.ResultKt.throwOnFailure(r9)
                com.chartboost.heliumsdk.controllers.banners.BannerController r9 = com.chartboost.heliumsdk.controllers.banners.BannerController.this
                java.lang.ref.WeakReference r9 = com.chartboost.heliumsdk.controllers.banners.BannerController.access$getHeliumBannerAdRef$p(r9)
                java.lang.Object r9 = r9.get()
                com.chartboost.heliumsdk.ad.HeliumBannerAd r9 = (com.chartboost.heliumsdk.ad.HeliumBannerAd) r9
                if (r9 == 0) goto L73
                com.chartboost.heliumsdk.ad.HeliumBannerAdListener r0 = r9.getHeliumBannerAdListener()
                if (r0 == 0) goto L73
                com.chartboost.heliumsdk.controllers.banners.BannerController r9 = com.chartboost.heliumsdk.controllers.banners.BannerController.this
                java.lang.String r1 = com.chartboost.heliumsdk.controllers.banners.BannerController.access$getBannerAdPlacementName(r9)
                java.lang.String r2 = r8.$loadId
                java.util.Map r3 = kotlin.collections.MapsKt.emptyMap()
                java.lang.Throwable r9 = r8.$error
                boolean r4 = r9 instanceof com.chartboost.heliumsdk.domain.ChartboostMediationAdException
                if (r4 == 0) goto L34
                com.chartboost.heliumsdk.domain.ChartboostMediationAdException r9 = (com.chartboost.heliumsdk.domain.ChartboostMediationAdException) r9
            L32:
                r4 = r9
                goto L3c
            L34:
                com.chartboost.heliumsdk.domain.ChartboostMediationAdException r9 = new com.chartboost.heliumsdk.domain.ChartboostMediationAdException
                com.chartboost.heliumsdk.domain.ChartboostMediationError r4 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_LOAD_FAILURE_UNKNOWN
                r9.<init>(r4)
                goto L32
            L3c:
                com.chartboost.heliumsdk.controllers.banners.BannerController r9 = com.chartboost.heliumsdk.controllers.banners.BannerController.this
                com.chartboost.heliumsdk.domain.CachedAd r9 = com.chartboost.heliumsdk.controllers.banners.BannerController.access$getCurrentlyShowingAd$p(r9)
                if (r9 == 0) goto L67
                com.chartboost.heliumsdk.domain.PartnerAd r9 = r9.getPartnerAd()
                if (r9 == 0) goto L67
                com.chartboost.heliumsdk.domain.PartnerAdUtils r5 = com.chartboost.heliumsdk.domain.PartnerAdUtils.INSTANCE
                com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r6 = r9.getRequest()
                android.util.Size r6 = r6.getSize()
                if (r6 != 0) goto L5e
                com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize$Companion r6 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.INSTANCE
                com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize r7 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.STANDARD
                android.util.Size r6 = r6.asSize(r7)
            L5e:
                android.util.Size r9 = r5.getCreativeSizeFromPartnerAdDetails(r9, r6)
                if (r9 != 0) goto L65
                goto L67
            L65:
                r5 = r9
                goto L70
            L67:
                com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize$Companion r9 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.INSTANCE
                com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize r5 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.STANDARD
                android.util.Size r9 = r9.asSize(r5)
                goto L65
            L70:
                r0.onAdCached(r1, r2, r3, r4, r5)
            L73:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            L76:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.banners.BannerController.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.banners.BannerController$handleLoadSuccess$1", f = "BannerController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.controllers.banners.BannerController$handleLoadSuccess$1, reason: invalid class name and case insensitive filesystem */
    public static final class C27821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CachedAd $cachedAd;
        final /* synthetic */ String $loadId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27821(String str, CachedAd cachedAd, Continuation<? super C27821> continuation) {
            super(2, continuation);
            this.$loadId = str;
            this.$cachedAd = cachedAd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BannerController.this.new C27821(this.$loadId, this.$cachedAd, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                if (r0 != 0) goto L67
                kotlin.ResultKt.throwOnFailure(r8)
                com.chartboost.heliumsdk.controllers.banners.BannerController r8 = com.chartboost.heliumsdk.controllers.banners.BannerController.this
                java.lang.ref.WeakReference r8 = com.chartboost.heliumsdk.controllers.banners.BannerController.access$getHeliumBannerAdRef$p(r8)
                java.lang.Object r8 = r8.get()
                com.chartboost.heliumsdk.ad.HeliumBannerAd r8 = (com.chartboost.heliumsdk.ad.HeliumBannerAd) r8
                if (r8 == 0) goto L64
                com.chartboost.heliumsdk.ad.HeliumBannerAdListener r0 = r8.getHeliumBannerAdListener()
                if (r0 == 0) goto L64
                com.chartboost.heliumsdk.controllers.banners.BannerController r8 = com.chartboost.heliumsdk.controllers.banners.BannerController.this
                java.lang.String r1 = com.chartboost.heliumsdk.controllers.banners.BannerController.access$getBannerAdPlacementName(r8)
                java.lang.String r2 = r7.$loadId
                com.chartboost.heliumsdk.domain.CachedAd r8 = r7.$cachedAd
                java.util.Map r3 = r8.getWinningBidInfo()
                com.chartboost.heliumsdk.controllers.banners.BannerController r8 = com.chartboost.heliumsdk.controllers.banners.BannerController.this
                com.chartboost.heliumsdk.domain.CachedAd r8 = com.chartboost.heliumsdk.controllers.banners.BannerController.access$getCurrentlyShowingAd$p(r8)
                if (r8 == 0) goto L57
                com.chartboost.heliumsdk.domain.PartnerAd r8 = r8.getPartnerAd()
                if (r8 == 0) goto L57
                com.chartboost.heliumsdk.domain.PartnerAdUtils r4 = com.chartboost.heliumsdk.domain.PartnerAdUtils.INSTANCE
                com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r5 = r8.getRequest()
                android.util.Size r5 = r5.getSize()
                if (r5 != 0) goto L4e
                com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize$Companion r5 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.INSTANCE
                com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize r6 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.STANDARD
                android.util.Size r5 = r5.asSize(r6)
            L4e:
                android.util.Size r8 = r4.getCreativeSizeFromPartnerAdDetails(r8, r5)
                if (r8 != 0) goto L55
                goto L57
            L55:
                r5 = r8
                goto L60
            L57:
                com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize$Companion r8 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.INSTANCE
                com.chartboost.heliumsdk.ad.HeliumBannerAd$HeliumBannerSize r4 = com.chartboost.heliumsdk.ad.HeliumBannerAd.HeliumBannerSize.STANDARD
                android.util.Size r8 = r8.asSize(r4)
                goto L55
            L60:
                r4 = 0
                r0.onAdCached(r1, r2, r3, r4, r5)
            L64:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L67:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.banners.BannerController.C27821.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C27821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.banners.BannerController$scheduleAdSwap$1", f = "BannerController.kt", i = {0}, l = {558}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.chartboost.heliumsdk.controllers.banners.BannerController$scheduleAdSwap$1, reason: invalid class name and case insensitive filesystem */
    public static final class C27831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.LongRef $timeToRefreshMillis;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.banners.BannerController$scheduleAdSwap$1$1", f = "BannerController.kt", i = {}, l = {559}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.chartboost.heliumsdk.controllers.banners.BannerController$scheduleAdSwap$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.LongRef $timeToRefreshMillis;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02451(Ref.LongRef longRef, Continuation<? super C02451> continuation) {
                super(2, continuation);
                this.$timeToRefreshMillis = longRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C02451(this.$timeToRefreshMillis, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.$timeToRefreshMillis.element;
                    this.label = 1;
                    if (DelayKt.delay(j, this) == coroutine_suspended) {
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
                return ((C02451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27831(Ref.LongRef longRef, Continuation<? super C27831> continuation) {
            super(2, continuation);
            this.$timeToRefreshMillis = longRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C27831 c27831 = BannerController.this.new C27831(this.$timeToRefreshMillis, continuation);
            c27831.L$0 = obj;
            return c27831;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C02451 c02451 = new C02451(this.$timeToRefreshMillis, null);
                this.L$0 = coroutineScope2;
                this.label = 1;
                if (BuildersKt.withContext(io2, c02451, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
                return Unit.INSTANCE;
            }
            BannerController.this.swapAd();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C27831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.banners.BannerController$scheduleNextRefresh$1", f = "BannerController.kt", i = {0}, l = {786}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.chartboost.heliumsdk.controllers.banners.BannerController$scheduleNextRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C27841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.LongRef $timeToRefreshMillis;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.banners.BannerController$scheduleNextRefresh$1$1", f = "BannerController.kt", i = {}, l = {787}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.chartboost.heliumsdk.controllers.banners.BannerController$scheduleNextRefresh$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.LongRef $timeToRefreshMillis;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02461(Ref.LongRef longRef, Continuation<? super C02461> continuation) {
                super(2, continuation);
                this.$timeToRefreshMillis = longRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C02461(this.$timeToRefreshMillis, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.$timeToRefreshMillis.element;
                    this.label = 1;
                    if (DelayKt.delay(j, this) == coroutine_suspended) {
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
                return ((C02461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27841(Ref.LongRef longRef, Continuation<? super C27841> continuation) {
            super(2, continuation);
            this.$timeToRefreshMillis = longRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C27841 c27841 = BannerController.this.new C27841(this.$timeToRefreshMillis, continuation);
            c27841.L$0 = obj;
            return c27841;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C02461 c02461 = new C02461(this.$timeToRefreshMillis, null);
                this.L$0 = coroutineScope2;
                this.label = 1;
                if (BuildersKt.withContext(io2, c02461, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
                return Unit.INSTANCE;
            }
            BannerController.getNextAd$default(BannerController.this, false, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C27841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.chartboost.heliumsdk.controllers.banners.BannerController$fullscreenAdShowingStateObserver$1] */
    public BannerController(@NotNull WeakReference<HeliumBannerAd> heliumBannerAdRef, @Nullable FullscreenAdShowingState fullscreenAdShowingState, @Nullable Ilrd ilrd) {
        Intrinsics.checkNotNullParameter(heliumBannerAdRef, "heliumBannerAdRef");
        this.heliumBannerAdRef = heliumBannerAdRef;
        this.fullscreenAdShowingState = fullscreenAdShowingState;
        this.ilrd = ilrd;
        PlacementStorage placementStorage = PlacementStorage.INSTANCE;
        this.maxRefreshTime = placementStorage.getMaxRefreshTime() * 1000;
        this.maxTriesUntilPenaltyTime = placementStorage.getMaxTriesUntilPenaltyTime();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.fullscreenAdShowingStateObserver = new FullscreenAdShowingState.FullscreenAdShowingStateObserver() { // from class: com.chartboost.heliumsdk.controllers.banners.BannerController$fullscreenAdShowingStateObserver$1
            @Override // com.chartboost.heliumsdk.utils.FullscreenAdShowingState.FullscreenAdShowingStateObserver
            public void onFullscreenAdDismissed() {
                this.this$0.checkAndResumeRefresh();
            }

            @Override // com.chartboost.heliumsdk.utils.FullscreenAdShowingState.FullscreenAdShowingStateObserver
            public void onFullscreenAdShown() {
                this.this$0.pauseRefresh();
            }
        };
        this.bannerShownUptimeMillis = SystemClock.uptimeMillis();
        this.isAutoRefreshResumed = true;
    }

    private final void cancelAllJobs() {
        Job job = this.fetchAdJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.nextAdJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.swapAdJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.fetchAdJob = null;
        this.nextAdJob = null;
        this.swapAdJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndResumeRefresh() {
        if (this.isHeliumBannerAdReadyToRefresh) {
            FullscreenAdShowingState fullscreenAdShowingState = this.fullscreenAdShowingState;
            if (fullscreenAdShowingState == null || !fullscreenAdShowingState.getIsFullscreenAdShowing()) {
                this.isAutoRefreshResumed = true;
                this.bannerShownUptimeMillis = SystemClock.uptimeMillis();
                if (this.nextAd != null) {
                    scheduleAdSwap();
                } else {
                    scheduleNextRefresh();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBannerAdPlacementName() {
        HeliumBannerAd heliumBannerAd = this.heliumBannerAdRef.get();
        return heliumBannerAd != null ? heliumBannerAd.getPlacementName() : "";
    }

    private final void getNextAd(boolean forceRefresh) {
        Unit unit;
        if (!forceRefresh && (this.nextAd != null || this.fetchAdJob != null)) {
            LogController.INSTANCE.i("Already loading an ad.");
            return;
        }
        HeliumBannerAd heliumBannerAd = this.heliumBannerAdRef.get();
        if (heliumBannerAd != null) {
            String str = Environment.INSTANCE.getSessionId$Helium_release() + System.currentTimeMillis();
            this.fetchAdJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), new BannerController$getNextAd$lambda$7$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE, this, heliumBannerAd, str), null, new BannerController$getNextAd$1$2(heliumBannerAd, str, this, forceRefresh, null), 2, null);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            LogController.INSTANCE.e("The Helium SDK Banner reference is missing on getNextAd()");
        }
        checkAndResumeRefresh();
    }

    public static /* synthetic */ void getNextAd$default(BannerController bannerController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        bannerController.getNextAd(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getRefreshTimeMillis() {
        return PlacementStorage.INSTANCE.getRefreshTime(getBannerAdPlacementName()) * 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getTimeToVerifyAdSizeJobMillis() {
        return AppConfigStorage.INSTANCE.getBannerSizeEventDelayMs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLoadFailure(String loadId, Throwable error) {
        this.refreshesFailed++;
        this.shownDurationMillis = 0L;
        scheduleNextRefresh();
        if (this.isPublisherTriggeredLoad) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(loadId, error, null), 3, null);
        }
        this.isPublisherTriggeredLoad = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLoadSuccess(CachedAd cachedAd, String loadId) {
        cachedAd.setLoadId(loadId);
        this.nextAd = cachedAd;
        this.refreshesFailed = 0;
        scheduleAdSwap();
        if (this.isPublisherTriggeredLoad) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C27821(loadId, cachedAd, null), 3, null);
        }
        this.isPublisherTriggeredLoad = false;
    }

    private final void invalidateAd(CachedAd cachedAd) {
        Unit unit;
        if (cachedAd != null) {
            AdController adController = HeliumSdk.INSTANCE.getChartboostMediationInternal$Helium_release().getAdController();
            if (adController != null) {
                adController.invalidate(cachedAd);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                LogController.INSTANCE.e("Failed to invalidate ad due to no ad controller.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void load$lambda$3$lambda$2$lambda$1(BannerController this$0, PartnerAd partnerAd, CachedAd heliumAd) {
        Unit unit;
        HeliumBannerAdListener heliumBannerAdListener;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(partnerAd, "$partnerAd");
        Intrinsics.checkNotNullParameter(heliumAd, "$heliumAd");
        HeliumBannerAd heliumBannerAd = this$0.heliumBannerAdRef.get();
        if (heliumBannerAd == null || (heliumBannerAdListener = heliumBannerAd.getHeliumBannerAdListener()) == null) {
            unit = null;
        } else {
            String chartboostPlacement = partnerAd.getRequest().getChartboostPlacement();
            String loadId = heliumAd.getLoadId();
            Map<String, String> winningBidInfo = heliumAd.getWinningBidInfo();
            PartnerAdUtils partnerAdUtils = PartnerAdUtils.INSTANCE;
            Size size = partnerAd.getRequest().getSize();
            if (size == null) {
                size = HeliumBannerAd.HeliumBannerSize.INSTANCE.asSize(HeliumBannerAd.HeliumBannerSize.STANDARD);
            }
            heliumBannerAdListener.onAdCached(chartboostPlacement, loadId, winningBidInfo, null, partnerAdUtils.getCreativeSizeFromPartnerAdDetails(partnerAd, size));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogController.INSTANCE.e("The Helium SDK Banner listener is detached on onHeliumAdLoaded for onAdCached.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pauseRefresh() {
        if (this.isAutoRefreshResumed) {
            this.isAutoRefreshResumed = false;
            this.shownDurationMillis += SystemClock.uptimeMillis() - this.bannerShownUptimeMillis;
            LogController.INSTANCE.d("Auto refresh paused. Already shown for " + this.shownDurationMillis + " millis");
            cancelAllJobs();
        }
    }

    private final void resetState() {
        this.isPublisherTriggeredLoad = false;
        this.isShowingAd = false;
        VisibilityTracker visibilityTracker = this.visibilityTracker;
        if (visibilityTracker != null) {
            visibilityTracker.destroy();
        }
        this.visibilityTracker = null;
        cancelAllJobs();
        invalidateAd(this.currentlyShowingAd);
        invalidateAd(this.nextAd);
        this.currentlyShowingAd = null;
        this.nextAd = null;
        HeliumBannerAd heliumBannerAd = this.heliumBannerAdRef.get();
        if (heliumBannerAd != null) {
            heliumBannerAd.removeAllViews();
        }
        FullscreenAdShowingState fullscreenAdShowingState = this.fullscreenAdShowingState;
        if (fullscreenAdShowingState != null) {
            fullscreenAdShowingState.unsubscribe(this.fullscreenAdShowingStateObserver);
        }
    }

    private final void scheduleAdSwap() {
        if (!this.isHeliumBannerAdReadyToRefresh) {
            LogController.INSTANCE.d("Waiting on ad swap since banner is offscreen.");
            return;
        }
        long jUptimeMillis = (SystemClock.uptimeMillis() - this.bannerShownUptimeMillis) + this.shownDurationMillis;
        if (!this.isShowingAd || jUptimeMillis > getRefreshTimeMillis() || !getShouldAutoRefresh()) {
            swapAd();
            return;
        }
        Ref.LongRef longRef = new Ref.LongRef();
        long refreshTimeMillis = getRefreshTimeMillis() - jUptimeMillis;
        longRef.element = refreshTimeMillis;
        if (refreshTimeMillis < 0) {
            longRef.element = 0L;
        }
        LogController.INSTANCE.d("Scheduling a banner ad swap in " + longRef.element + " millis.");
        Job job = this.swapAdJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.swapAdJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C27831(longRef, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleNextRefresh() {
        long refreshTimeMillis;
        long j;
        long j2;
        if (getShouldAutoRefresh()) {
            if (!this.isHeliumBannerAdReadyToRefresh) {
                LogController.INSTANCE.d("HeliumBannerAd is not on screen. Not refreshing.");
                return;
            }
            Ref.LongRef longRef = new Ref.LongRef();
            if (this.nextAd != null || this.refreshesFailed >= 1) {
                if (this.refreshesFailed >= this.maxTriesUntilPenaltyTime) {
                    refreshTimeMillis = this.maxRefreshTime;
                    j = this.shownDurationMillis;
                } else {
                    refreshTimeMillis = getRefreshTimeMillis();
                    j = this.shownDurationMillis;
                }
                j2 = refreshTimeMillis - j;
            } else {
                j2 = 0;
            }
            longRef.element = j2;
            if (j2 < 0) {
                longRef.element = 0L;
            }
            LogController.INSTANCE.d("Scheduling next banner refresh in " + longRef.element + " millis.");
            Job job = this.nextAdJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.nextAdJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C27841(longRef, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendShowMetricsData(long startTime, String partnerName, String auctionId, String loadId) throws IllegalArgumentException {
        Metrics metrics = new Metrics(partnerName, Endpoints.Sdk.Event.SHOW);
        HashSet hashSet = new HashSet();
        metrics.setAuctionId(auctionId);
        metrics.setStart(Long.valueOf(startTime));
        metrics.setEnd(Long.valueOf(System.currentTimeMillis()));
        metrics.setSuccess(true);
        hashSet.add(metrics);
        MetricsManager.postMetricsData$default(MetricsManager.INSTANCE, hashSet, loadId, null, null, null, null, 60, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void swapAd() {
        FrameLayout.LayoutParams layoutParams;
        HeliumBannerAd heliumBannerAd = this.heliumBannerAdRef.get();
        if (heliumBannerAd == null) {
            LogController.INSTANCE.d("Failed to swap ad because reference to HeliumBannerAd lost");
            return;
        }
        CachedAd cachedAd = this.nextAd;
        if (cachedAd == null) {
            LogController.INSTANCE.d("Attempting to swap ad with no loaded ad.");
            return;
        }
        PartnerAd partnerAd = cachedAd.getPartnerAd();
        if (partnerAd == null) {
            LogController.INSTANCE.d("Attempting to swap ad with no loaded partner ad. " + ChartboostMediationError.CM_LOAD_FAILURE_NO_FILL);
            return;
        }
        View inlineView = partnerAd.getInlineView();
        if (inlineView == null) {
            LogController.INSTANCE.d("Attempting to swap ad with no loaded ad view. " + ChartboostMediationError.CM_LOAD_FAILURE_NO_INLINE_VIEW);
            return;
        }
        LogController.INSTANCE.d("Showing banner.");
        CachedAd cachedAd2 = this.currentlyShowingAd;
        this.currentlyShowingAd = cachedAd;
        this.nextAd = null;
        ViewParent parent = inlineView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(inlineView);
        }
        ArrayList arrayList = new ArrayList();
        int childCount = heliumBannerAd.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = heliumBannerAd.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "heliumBannerAd.getChildAt(i)");
            arrayList.add(childAt);
        }
        HeliumBannerAd.HeliumBannerSize size = heliumBannerAd.getSize();
        double d = heliumBannerAd.getContext().getResources().getDisplayMetrics().density;
        if (size != null && size.isAdaptive()) {
            layoutParams = new FrameLayout.LayoutParams((int) (getCreativeSizeDips$Helium_release(size).getWidth() * d), (int) (getCreativeSizeDips$Helium_release(size).getHeight() * d));
        } else if (size != null) {
            layoutParams = new FrameLayout.LayoutParams((int) (size.getWidth() * d), (int) (size.getHeight() * d));
        } else {
            HeliumBannerAd.HeliumBannerSize heliumBannerSize = HeliumBannerAd.HeliumBannerSize.STANDARD;
            layoutParams = new FrameLayout.LayoutParams((int) (heliumBannerSize.getWidth() * d), (int) (heliumBannerSize.getHeight() * d));
        }
        layoutParams.gravity = 17;
        heliumBannerAd.addView(inlineView, layoutParams);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            heliumBannerAd.removeView((View) it.next());
        }
        this.isShowingAd = true;
        this.shownDurationMillis = 0L;
        this.bannerShownUptimeMillis = SystemClock.uptimeMillis();
        VisibilityTracker visibilityTracker = this.visibilityTracker;
        if (visibilityTracker != null) {
            visibilityTracker.destroy();
        }
        Context context = heliumBannerAd.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "heliumBannerAd.context");
        View topmostView = VisibilityTracker.INSTANCE.getTopmostView(heliumBannerAd.getContext(), heliumBannerAd);
        View view = topmostView == null ? heliumBannerAd : topmostView;
        AppConfigStorage appConfigStorage = AppConfigStorage.INSTANCE;
        VisibilityTracker visibilityTracker2 = new VisibilityTracker(context, inlineView, view, appConfigStorage.getBannerImpressionMinVisibleDips(), appConfigStorage.getBannerImpressionMinVisibleDurationMs(), appConfigStorage.getVisibilityTrackerPollIntervalMs(), appConfigStorage.getVisibilityTrackerTraversalLimit());
        visibilityTracker2.setVisibilityTrackerListener(new BannerController$swapAd$1$1(this, partnerAd, cachedAd, inlineView, heliumBannerAd));
        visibilityTracker2.start();
        this.visibilityTracker = visibilityTracker2;
        invalidateAd(cachedAd2);
    }

    public final void clearAd() {
        resetState();
    }

    public final void destroy() {
        resetState();
        this.heliumBannerAdRef.clear();
    }

    @NotNull
    public final Size getCreativeSizeDips$Helium_release(@Nullable HeliumBannerAd.HeliumBannerSize bannerSize) {
        CachedAd cachedAd;
        PartnerAd partnerAd;
        Size creativeSizeFromPartnerAdDetails = null;
        if (bannerSize != null) {
            try {
                if (bannerSize.isAdaptive() && (cachedAd = this.currentlyShowingAd) != null && (partnerAd = cachedAd.getPartnerAd()) != null) {
                    creativeSizeFromPartnerAdDetails = PartnerAdUtils.INSTANCE.getCreativeSizeFromPartnerAdDetails(partnerAd, HeliumBannerAd.HeliumBannerSize.INSTANCE.asSize(bannerSize));
                }
            } catch (Exception e) {
                LogController.INSTANCE.e("Encountered a problem getting the creative size: " + e.getMessage());
            }
        }
        if (creativeSizeFromPartnerAdDetails == null) {
            int width = bannerSize != null ? bannerSize.getWidth() : HeliumBannerAd.HeliumBannerSize.STANDARD.getWidth();
            if (bannerSize == null) {
                bannerSize = HeliumBannerAd.HeliumBannerSize.STANDARD;
            }
            creativeSizeFromPartnerAdDetails = new Size(width, bannerSize.getHeight());
        }
        return creativeSizeFromPartnerAdDetails;
    }

    public final boolean getShouldAutoRefresh() {
        return PlacementStorage.INSTANCE.shouldRefresh(getBannerAdPlacementName());
    }

    public final void load() {
        final PartnerAd partnerAd;
        if (this.isPublisherTriggeredLoad) {
            LogController.INSTANCE.w(ChartboostMediationError.CM_LOAD_FAILURE_LOAD_IN_PROGRESS.getMessage());
            return;
        }
        this.isPublisherTriggeredLoad = true;
        if (this.fetchAdJob != null) {
            LogController.INSTANCE.w(ChartboostMediationError.CM_LOAD_FAILURE_LOAD_IN_PROGRESS.getMessage() + " Treating the next load as a publisher initiated load.");
            return;
        }
        final CachedAd cachedAd = this.nextAd;
        if (cachedAd != null && (partnerAd = cachedAd.getPartnerAd()) != null) {
            LogController.INSTANCE.d("Returning cached ad.");
            if (partnerAd.getInlineView() != null) {
                this.mainHandler.post(new Runnable() { // from class: com.chartboost.heliumsdk.controllers.banners.oOoooĚoOoooюĚ
                    @Override // java.lang.Runnable
                    public final void run() {
                        BannerController.load$lambda$3$lambda$2$lambda$1(this.f8472oOOoooOOoo, partnerAd, cachedAd);
                    }
                });
                this.isPublisherTriggeredLoad = false;
                return;
            }
        }
        FullscreenAdShowingState fullscreenAdShowingState = this.fullscreenAdShowingState;
        if (fullscreenAdShowingState != null) {
            fullscreenAdShowingState.subscribe(this.fullscreenAdShowingStateObserver);
        }
        getNextAd$default(this, false, 1, null);
    }

    public final void onHeliumBannerAdPauseRefresh() {
        this.isHeliumBannerAdReadyToRefresh = false;
        pauseRefresh();
    }

    public final void onHeliumBannerAdResumeRefresh() {
        this.isHeliumBannerAdReadyToRefresh = true;
        checkAndResumeRefresh();
    }

    public final void renewCachedAd$Helium_release() {
        pauseRefresh();
        this.isPublisherTriggeredLoad = true;
        getNextAd(true);
    }

    public /* synthetic */ BannerController(WeakReference weakReference, FullscreenAdShowingState fullscreenAdShowingState, Ilrd ilrd, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(weakReference, (i & 2) != 0 ? HeliumSdk.INSTANCE.getChartboostMediationInternal$Helium_release().getFullscreenAdShowingState() : fullscreenAdShowingState, (i & 4) != 0 ? HeliumSdk.INSTANCE.getChartboostMediationInternal$Helium_release().getIlrd() : ilrd);
    }
}
