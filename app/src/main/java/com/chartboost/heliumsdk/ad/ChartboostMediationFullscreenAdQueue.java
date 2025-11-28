package com.chartboost.heliumsdk.ad;

import android.content.Context;
import com.chartboost.heliumsdk.HeliumSdk;
import com.chartboost.heliumsdk.domain.AppConfigStorage;
import com.chartboost.heliumsdk.domain.CachedAd;
import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.domain.Keywords;
import com.chartboost.heliumsdk.domain.LoadRateLimiter;
import com.chartboost.heliumsdk.domain.Metrics;
import com.chartboost.heliumsdk.domain.MetricsManager;
import com.chartboost.heliumsdk.domain.PartnerAd;
import com.chartboost.heliumsdk.domain.PartnerAdLoadRequest;
import com.chartboost.heliumsdk.domain.PlacementStorage;
import com.chartboost.heliumsdk.network.ChartboostMediationNetworking;
import com.chartboost.heliumsdk.network.Endpoints;
import com.chartboost.heliumsdk.utils.Environment;
import com.chartboost.heliumsdk.utils.LogController;
import com.ss.ttm.player.MediaPlayer;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0016\u0018\u0000 L2\u00020\u0001:\u0001LB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010?\u001a\u00020=2\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010B\u001a\u00020=2\u0006\u0010C\u001a\u00020DH\u0002J\u0006\u0010E\u001a\u00020\u001cJ\u0019\u0010F\u001a\u00020D2\u0006\u0010\u0002\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010GJ\u0006\u0010H\u001a\u00020=J\u0012\u0010I\u001a\u00020=2\b\b\u0002\u0010J\u001a\u00020\u001cH\u0002J\u0006\u0010K\u001a\u00020=R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001eR\u001e\u0010#\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001c@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\u00020-X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u00100\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R$\u00106\u001a\u00020+2\u0006\u00105\u001a\u00020+@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00102\"\u0004\b8\u00109R\u000e\u0010:\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006M"}, d2 = {"Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueue;", "", "context", "Landroid/content/Context;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "", "(Landroid/content/Context;Ljava/lang/String;)V", "adQueueListener", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueueListener;", "getAdQueueListener", "()Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueueListener;", "setAdQueueListener", "(Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueueListener;)V", "getContext", "()Landroid/content/Context;", "delayFetchRateMs", "", "getDelayFetchRateMs", "()J", "fetchAdJob", "Lkotlinx/coroutines/Job;", "fullscreenAdQueueAdExpiredListener", "com/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueue$fullscreenAdQueueAdExpiredListener$1", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueue$fullscreenAdQueueAdExpiredListener$1;", "fullscreenAdsQueued", "", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd;", "isPaused", "", "isPaused$Helium_release", "()Z", "setPaused$Helium_release", "(Z)V", "isQueueFetchInProgress", "<set-?>", "isRunning", "keywords", "Lcom/chartboost/heliumsdk/domain/Keywords;", "getKeywords", "()Lcom/chartboost/heliumsdk/domain/Keywords;", "setKeywords", "(Lcom/chartboost/heliumsdk/domain/Keywords;)V", "maxQueueSize", "", "notifyQueueToAutoStart", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueueNotifyOnAutoQueue;", "getNotifyQueueToAutoStart$Helium_release", "()Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueueNotifyOnAutoQueue;", "numberOfAdsReady", "getNumberOfAdsReady", "()I", "getPlacementName", "()Ljava/lang/String;", "value", "queueCapacity", "getQueueCapacity", "setQueueCapacity", "(I)V", "queueId", "queuedAdTtlMs", "cancelAllJobs", "", "getNextAd", "handleAdFetchLoadResultException", "error", "", "handleAdFetchLoadResultNoAd", "loadResult", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdLoadResult;", "hasNextAd", "loadFullscreenAd", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "startAdFetchJob", "isDelayed", "stop", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChartboostMediationFullscreenAdQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartboostMediationFullscreenAdQueue.kt\ncom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueue\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,478:1\n49#2,4:479\n*S KotlinDebug\n*F\n+ 1 ChartboostMediationFullscreenAdQueue.kt\ncom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueue\n*L\n354#1:479,4\n*E\n"})
/* loaded from: classes4.dex */
public final class ChartboostMediationFullscreenAdQueue {

    @NotNull
    private static final String LOG_PREFIX = "The fullscreen ad queue for:";
    private static final int MINIMUM_QUEUE_SIZE = 1;

    @Nullable
    private ChartboostMediationFullscreenAdQueueListener adQueueListener;

    @NotNull
    private final Context context;

    @Nullable
    private Job fetchAdJob;

    @NotNull
    private final ChartboostMediationFullscreenAdQueue$fullscreenAdQueueAdExpiredListener$1 fullscreenAdQueueAdExpiredListener;

    @NotNull
    private final List<ChartboostMediationFullscreenAd> fullscreenAdsQueued;
    private boolean isPaused;
    private boolean isRunning;

    @NotNull
    private Keywords keywords;
    private int maxQueueSize;

    @NotNull
    private final ChartboostMediationFullscreenAdQueueNotifyOnAutoQueue notifyQueueToAutoStart;

    @NotNull
    private final String placementName;
    private int queueCapacity;

    @NotNull
    private String queueId;
    private long queuedAdTtlMs;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$start$1", f = "ChartboostMediationFullscreenAdQueue.kt", i = {}, l = {299}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$start$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ChartboostMediationFullscreenAdQueue.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChartboostMediationNetworking chartboostMediationNetworking = ChartboostMediationNetworking.INSTANCE;
                boolean isRunning = ChartboostMediationFullscreenAdQueue.this.getIsRunning();
                String placementName = ChartboostMediationFullscreenAdQueue.this.getPlacementName();
                int queueCapacity = ChartboostMediationFullscreenAdQueue.this.getQueueCapacity();
                Integer numBoxInt = Boxing.boxInt(ChartboostMediationFullscreenAdQueue.this.maxQueueSize);
                int numberOfAdsReady = ChartboostMediationFullscreenAdQueue.this.getNumberOfAdsReady();
                String str = ChartboostMediationFullscreenAdQueue.this.queueId;
                this.label = 1;
                if (chartboostMediationNetworking.makeQueueRequest(isRunning, placementName, queueCapacity, numBoxInt, numberOfAdsReady, str, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$startAdFetchJob$2", f = "ChartboostMediationFullscreenAdQueue.kt", i = {0, 1}, l = {359, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    /* renamed from: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$startAdFetchJob$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isDelayed;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ChartboostMediationFullscreenAdQueue this$0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$startAdFetchJob$2$3", f = "ChartboostMediationFullscreenAdQueue.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$startAdFetchJob$2$3, reason: invalid class name */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ChartboostMediationFullscreenAdLoadResult $loadResult;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ChartboostMediationFullscreenAdQueue this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ChartboostMediationFullscreenAdQueue chartboostMediationFullscreenAdQueue, ChartboostMediationFullscreenAdLoadResult chartboostMediationFullscreenAdLoadResult, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = chartboostMediationFullscreenAdQueue;
                this.$loadResult = chartboostMediationFullscreenAdLoadResult;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, this.$loadResult, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Unit unit;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ChartboostMediationFullscreenAdQueueListener adQueueListener = this.this$0.getAdQueueListener();
                if (adQueueListener != null) {
                    ChartboostMediationFullscreenAdQueue chartboostMediationFullscreenAdQueue = this.this$0;
                    adQueueListener.onFullScreenAdQueueUpdated(chartboostMediationFullscreenAdQueue, this.$loadResult, chartboostMediationFullscreenAdQueue.getNumberOfAdsReady());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    ChartboostMediationFullscreenAdQueue chartboostMediationFullscreenAdQueue2 = this.this$0;
                    LogController.INSTANCE.w("The fullscreen ad queue for: " + chartboostMediationFullscreenAdQueue2.getPlacementName() + " has its FullscreenAdQueueAdExpiredListener null.");
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, ChartboostMediationFullscreenAdQueue chartboostMediationFullscreenAdQueue, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$isDelayed = z;
            this.this$0 = chartboostMediationFullscreenAdQueue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$isDelayed, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00f0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 289
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$stop$1", f = "ChartboostMediationFullscreenAdQueue.kt", i = {}, l = {321}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$stop$1, reason: invalid class name and case insensitive filesystem */
    public static final class C27751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C27751(Continuation<? super C27751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ChartboostMediationFullscreenAdQueue.this.new C27751(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChartboostMediationNetworking chartboostMediationNetworking = ChartboostMediationNetworking.INSTANCE;
                boolean isRunning = ChartboostMediationFullscreenAdQueue.this.getIsRunning();
                String placementName = ChartboostMediationFullscreenAdQueue.this.getPlacementName();
                int queueCapacity = ChartboostMediationFullscreenAdQueue.this.getQueueCapacity();
                int numberOfAdsReady = ChartboostMediationFullscreenAdQueue.this.getNumberOfAdsReady();
                String str = ChartboostMediationFullscreenAdQueue.this.queueId;
                this.label = 1;
                if (ChartboostMediationNetworking.makeQueueRequest$default(chartboostMediationNetworking, isRunning, placementName, queueCapacity, null, numberOfAdsReady, str, this, 8, null) == coroutine_suspended) {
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
            return ((C27751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$fullscreenAdQueueAdExpiredListener$1] */
    public ChartboostMediationFullscreenAdQueue(@NotNull Context context, @NotNull String placementName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        this.context = context;
        this.placementName = placementName;
        this.notifyQueueToAutoStart = new ChartboostMediationFullscreenAdQueueNotifyOnAutoQueue() { // from class: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$notifyQueueToAutoStart$1
            @Override // com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueueNotifyOnAutoQueue
            public void onSdkInitAutoQueue(boolean isSdkInitialized) {
                if (!isSdkInitialized) {
                    LogController.INSTANCE.w("Cannot auto start queuing due to the Chartboost Mediation SDK failing to initialize. Stopping the queue.");
                    this.this$0.stop();
                } else {
                    ChartboostMediationFullscreenAdQueue chartboostMediationFullscreenAdQueue = this.this$0;
                    chartboostMediationFullscreenAdQueue.setQueueCapacity(PlacementStorage.INSTANCE.getQueueSize(chartboostMediationFullscreenAdQueue.getPlacementName()));
                    this.this$0.start();
                }
            }
        };
        this.fullscreenAdQueueAdExpiredListener = new ChartboostMediationFullscreenAdQueueAdExpiredListener() { // from class: com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdQueue$fullscreenAdQueueAdExpiredListener$1
            @Override // com.chartboost.heliumsdk.ad.ChartboostMediationFullscreenAdListener
            public void onAdExpired(@NotNull ChartboostMediationFullscreenAd ad) throws IllegalArgumentException {
                PartnerAd partnerAd;
                PartnerAdLoadRequest request;
                Intrinsics.checkNotNullParameter(ad, "ad");
                MetricsManager metricsManager = MetricsManager.INSTANCE;
                CachedAd cachedAd = ad.getCachedAd();
                Metrics metrics = new Metrics((cachedAd == null || (partnerAd = cachedAd.getPartnerAd()) == null || (request = partnerAd.getRequest()) == null) ? null : request.getPartnerId(), Endpoints.Sdk.Event.EXPIRATION);
                CachedAd cachedAd2 = ad.getCachedAd();
                metrics.setAuctionId(cachedAd2 != null ? cachedAd2.getAuctionId() : null);
                metrics.setSuccess(true);
                MetricsManager.postMetricsData$default(metricsManager, SetsKt.setOf(metrics), null, null, null, null, null, 62, null);
                LogController.INSTANCE.d("The fullscreen ad queue for: " + ad.getRequest().getPlacementName() + " has an expired ad. Will be removed from the queue.");
                ad.invalidate();
                this.this$0.fullscreenAdsQueued.remove(ad);
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ChartboostMediationFullscreenAdQueue$fullscreenAdQueueAdExpiredListener$1$onAdExpired$2(this.this$0, null), 3, null);
                ChartboostMediationFullscreenAdQueue.startAdFetchJob$default(this.this$0, false, 1, null);
            }
        };
        this.fullscreenAdsQueued = new ArrayList();
        AppConfigStorage appConfigStorage = AppConfigStorage.INSTANCE;
        this.queuedAdTtlMs = appConfigStorage.getQueueAdTtlSeconds() * 1000;
        this.maxQueueSize = appConfigStorage.getMaxQueueSize();
        this.queueId = "";
        this.queueCapacity = PlacementStorage.INSTANCE.getQueueSize(placementName);
        this.keywords = new Keywords();
    }

    private final void cancelAllJobs() {
        this.isRunning = false;
        this.isPaused = false;
        Job job = this.fetchAdJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.fetchAdJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getDelayFetchRateMs() {
        return Math.max(AppConfigStorage.INSTANCE.getFullscreenLoadTimeoutSeconds(), new LoadRateLimiter().getLoadRateLimitSeconds(this.placementName)) * 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAdFetchLoadResultException(Throwable error) {
        LogController logController = LogController.INSTANCE;
        logController.e(error instanceof ChartboostMediationAdException ? ((ChartboostMediationAdException) error).getMessage() : ChartboostMediationError.CM_INTERNAL_ERROR.getMessage());
        this.fetchAdJob = null;
        logController.w("The fullscreen ad queue for: " + this.placementName + " encountered an error during ad fetch. The next fetch request has been delayed for " + (getDelayFetchRateMs() / 1000) + " seconds to prevent unnecessary requests from being made.");
        startAdFetchJob(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAdFetchLoadResultNoAd(ChartboostMediationFullscreenAdLoadResult loadResult) {
        String string;
        LogController logController = LogController.INSTANCE;
        logController.w("The fullscreen ad queue for: " + this.placementName + " failed to load ad. The next fetch request has been delayed for " + (getDelayFetchRateMs() / 1000) + " seconds to prevent unnecessary requests from being made.");
        StringBuilder sb = new StringBuilder();
        sb.append("The fullscreen ad queue for: ");
        sb.append(this.placementName);
        sb.append(" failed to queue ad with loadId: ");
        sb.append(loadResult.getLoadId());
        sb.append(" and error: ");
        ChartboostMediationError error = loadResult.getError();
        if (error == null || (string = error.toString()) == null) {
            string = "";
        }
        sb.append(string);
        logController.i(sb.toString());
    }

    private final boolean isQueueFetchInProgress() {
        return this.fetchAdJob != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadFullscreenAd(Context context, Continuation<? super ChartboostMediationFullscreenAdLoadResult> continuation) {
        return ChartboostMediationFullscreenAd.INSTANCE.loadFullscreenAd$Helium_release(context, new ChartboostMediationAdLoadRequest(this.placementName, this.keywords), HeliumSdk.INSTANCE.getChartboostMediationInternal$Helium_release().getAdController(), this.fullscreenAdQueueAdExpiredListener, this.queueId, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAdFetchJob(boolean isDelayed) {
        if (!this.isRunning) {
            LogController.INSTANCE.d("The fullscreen ad queue for: " + this.placementName + " is no longer running. Waiting for the queue to start running.");
            return;
        }
        if (this.fullscreenAdsQueued.size() >= this.queueCapacity) {
            LogController.INSTANCE.d("The fullscreen ad queue for: " + this.placementName + " is already full. Waiting until next queue fetch job.");
            return;
        }
        if (!isQueueFetchInProgress()) {
            this.fetchAdJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), new ChartboostMediationFullscreenAdQueue$startAdFetchJob$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE, this), null, new AnonymousClass2(isDelayed, this, null), 2, null);
            return;
        }
        LogController.INSTANCE.d("The fullscreen ad queue for: " + this.placementName + " already has a queue fetch job in progress.");
    }

    public static /* synthetic */ void startAdFetchJob$default(ChartboostMediationFullscreenAdQueue chartboostMediationFullscreenAdQueue, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        chartboostMediationFullscreenAdQueue.startAdFetchJob(z);
    }

    @Nullable
    public final ChartboostMediationFullscreenAdQueueListener getAdQueueListener() {
        if (this.adQueueListener == null) {
            LogController.INSTANCE.w("Ad queue listener is null on FullscreenAdQueueListener");
        }
        return this.adQueueListener;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final Keywords getKeywords() {
        return this.keywords;
    }

    @Nullable
    public final ChartboostMediationFullscreenAd getNextAd() {
        ChartboostMediationFullscreenAd chartboostMediationFullscreenAd = (ChartboostMediationFullscreenAd) CollectionsKt.removeFirstOrNull(this.fullscreenAdsQueued);
        startAdFetchJob$default(this, false, 1, null);
        if (chartboostMediationFullscreenAd == null) {
            return chartboostMediationFullscreenAd;
        }
        chartboostMediationFullscreenAd.setListener(null);
        return chartboostMediationFullscreenAd;
    }

    @NotNull
    /* renamed from: getNotifyQueueToAutoStart$Helium_release, reason: from getter */
    public final ChartboostMediationFullscreenAdQueueNotifyOnAutoQueue getNotifyQueueToAutoStart() {
        return this.notifyQueueToAutoStart;
    }

    public final int getNumberOfAdsReady() {
        return this.fullscreenAdsQueued.size();
    }

    @NotNull
    public final String getPlacementName() {
        return this.placementName;
    }

    public final int getQueueCapacity() {
        return this.queueCapacity;
    }

    public final boolean hasNextAd() {
        return !this.fullscreenAdsQueued.isEmpty();
    }

    /* renamed from: isPaused$Helium_release, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    /* renamed from: isRunning, reason: from getter */
    public final boolean getIsRunning() {
        return this.isRunning;
    }

    public final void setAdQueueListener(@Nullable ChartboostMediationFullscreenAdQueueListener chartboostMediationFullscreenAdQueueListener) {
        this.adQueueListener = chartboostMediationFullscreenAdQueueListener;
    }

    public final void setKeywords(@NotNull Keywords keywords) {
        Intrinsics.checkNotNullParameter(keywords, "<set-?>");
        this.keywords = keywords;
    }

    public final void setPaused$Helium_release(boolean z) {
        this.isPaused = z;
    }

    public final void setQueueCapacity(int i) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.maxQueueSize, 1);
        int iCoerceIn = RangesKt.coerceIn(i, 1, iCoerceAtLeast);
        if (i != iCoerceIn) {
            LogController.INSTANCE.e("Queue capacity adjusted to be within valid range: " + iCoerceIn);
        }
        PlacementStorage.INSTANCE.addQueueSize(this.placementName, iCoerceIn, iCoerceAtLeast);
        this.queueCapacity = iCoerceIn;
    }

    public final void start() {
        if (HeliumSdk.INSTANCE.getChartboostMediationInternal$Helium_release().getInitializationStatus() != HeliumSdk.ChartboostMediationInitializationStatus.INITIALIZED) {
            LogController.INSTANCE.d("The fullscreen ad queue for: " + this.placementName + " the Chartboost Mediation SDK has not initialized. Cannot start the queue. Waiting until the Chartboost Mediation SDK has started before queuing.");
            this.isRunning = true;
            this.isPaused = true;
            return;
        }
        if (this.isRunning && !this.isPaused) {
            LogController.INSTANCE.d("The fullscreen ad queue for: " + this.placementName + " is already running");
            return;
        }
        this.isRunning = true;
        this.isPaused = false;
        this.queueId = Environment.INSTANCE.getSessionId$Helium_release() + System.currentTimeMillis();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(null), 3, null);
        startAdFetchJob$default(this, false, 1, null);
    }

    public final void stop() {
        cancelAllJobs();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C27751(null), 3, null);
    }
}
