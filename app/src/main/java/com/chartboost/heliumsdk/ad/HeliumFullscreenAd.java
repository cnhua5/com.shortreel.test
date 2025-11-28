package com.chartboost.heliumsdk.ad;

import android.app.Activity;
import android.content.Context;
import com.chartboost.heliumsdk.HeliumSdk;
import com.chartboost.heliumsdk.domain.CachedAd;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.domain.Keywords;
import com.chartboost.heliumsdk.utils.Environment;
import com.chartboost.heliumsdk.utils.FullscreenAdShowingState;
import com.chartboost.heliumsdk.utils.LogController;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ss.ttm.player.MediaPlayer;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Deprecated(message = "Use ChartboostMediationFullscreenAd for the most comprehensive fullscreen ad experience.")
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010$\u001a\u00020%J\b\u0010&\u001a\u00020%H\u0016J\b\u0010'\u001a\u00020%H\u0016J\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020%R\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/chartboost/heliumsdk/ad/HeliumFullscreenAd;", "Lcom/chartboost/heliumsdk/ad/HeliumAd;", "context", "Landroid/content/Context;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "", "(Landroid/content/Context;Ljava/lang/String;)V", "appContext", "kotlin.jvm.PlatformType", "cachedAd", "Lcom/chartboost/heliumsdk/domain/CachedAd;", "getCachedAd", "()Lcom/chartboost/heliumsdk/domain/CachedAd;", "setCachedAd", "(Lcom/chartboost/heliumsdk/domain/CachedAd;)V", "fullscreenAdShowingState", "Lcom/chartboost/heliumsdk/utils/FullscreenAdShowingState;", "getFullscreenAdShowingState", "()Lcom/chartboost/heliumsdk/utils/FullscreenAdShowingState;", "inflightRequest", "Lkotlinx/coroutines/Job;", "keywords", "Lcom/chartboost/heliumsdk/domain/Keywords;", "getKeywords", "()Lcom/chartboost/heliumsdk/domain/Keywords;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/chartboost/heliumsdk/ad/HeliumFullscreenAdListener;", "getListener", "()Lcom/chartboost/heliumsdk/ad/HeliumFullscreenAdListener;", "setListener", "(Lcom/chartboost/heliumsdk/ad/HeliumFullscreenAdListener;)V", "getPlacementName", "()Ljava/lang/String;", "weakActivity", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "clearLoaded", "", "destroy", "load", "readyToShow", "", "show", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeliumFullscreenAd.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeliumFullscreenAd.kt\ncom/chartboost/heliumsdk/ad/HeliumFullscreenAd\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,258:1\n49#2,4:259\n49#2,4:263\n*S KotlinDebug\n*F\n+ 1 HeliumFullscreenAd.kt\ncom/chartboost/heliumsdk/ad/HeliumFullscreenAd\n*L\n61#1:259,4\n177#1:263,4\n*E\n"})
/* loaded from: classes4.dex */
public abstract class HeliumFullscreenAd implements HeliumAd {
    private final Context appContext;

    @Nullable
    private CachedAd cachedAd;

    @Nullable
    private Job inflightRequest;

    @NotNull
    private final Keywords keywords;

    @Nullable
    private HeliumFullscreenAdListener listener;

    @NotNull
    private final String placementName;

    @NotNull
    private final WeakReference<Activity> weakActivity;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.ad.HeliumFullscreenAd$load$1", f = "HeliumFullscreenAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.ad.HeliumFullscreenAd$load$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CachedAd $previousLoadedAd;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CachedAd cachedAd, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$previousLoadedAd = cachedAd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HeliumFullscreenAd.this.new AnonymousClass1(this.$previousLoadedAd, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HeliumFullscreenAdListener listener = HeliumFullscreenAd.this.getListener();
            if (listener != null) {
                listener.onAdCached(HeliumFullscreenAd.this.getPlacementName(), this.$previousLoadedAd.getLoadId(), this.$previousLoadedAd.getWinningBidInfo(), null);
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
    @DebugMetadata(c = "com.chartboost.heliumsdk.ad.HeliumFullscreenAd$load$3", f = "HeliumFullscreenAd.kt", i = {0}, l = {80}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.chartboost.heliumsdk.ad.HeliumFullscreenAd$load$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $loadId;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HeliumFullscreenAd this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Context context, HeliumFullscreenAd heliumFullscreenAd, String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$context = context;
            this.this$0 = heliumFullscreenAd;
            this.$loadId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$context, this.this$0, this.$loadId, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00d7  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) throws java.lang.IllegalArgumentException {
            /*
                Method dump skipped, instructions count: 249
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.ad.HeliumFullscreenAd.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.ad.HeliumFullscreenAd$show$2", f = "HeliumFullscreenAd.kt", i = {0}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_COUNT}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.chartboost.heliumsdk.ad.HeliumFullscreenAd$show$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ CachedAd $showingAd;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HeliumFullscreenAd this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, CachedAd cachedAd, HeliumFullscreenAd heliumFullscreenAd, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$showingAd = cachedAd;
            this.this$0 = heliumFullscreenAd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$context, this.$showingAd, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00a7  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L1c
                if (r1 != r2) goto L14
                java.lang.Object r0 = r10.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                kotlin.ResultKt.throwOnFailure(r11)
                goto L43
            L14:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1c:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                kotlinx.coroutines.CoroutineScope r11 = (kotlinx.coroutines.CoroutineScope) r11
                com.chartboost.heliumsdk.HeliumSdk$Companion r1 = com.chartboost.heliumsdk.HeliumSdk.INSTANCE
                com.chartboost.heliumsdk.ChartboostMediationInternal r1 = r1.getChartboostMediationInternal$Helium_release()
                com.chartboost.heliumsdk.controllers.AdController r1 = r1.getAdController()
                if (r1 == 0) goto L47
                android.content.Context r4 = r10.$context
                java.lang.String r5 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
                com.chartboost.heliumsdk.domain.CachedAd r5 = r10.$showingAd
                r10.L$0 = r11
                r10.label = r2
                java.lang.Object r11 = r1.show(r4, r5, r10)
                if (r11 != r0) goto L43
                return r0
            L43:
                com.chartboost.heliumsdk.ad.ChartboostMediationAdShowResult r11 = (com.chartboost.heliumsdk.ad.ChartboostMediationAdShowResult) r11
                if (r11 != 0) goto L88
            L47:
                org.json.JSONObject r11 = new org.json.JSONObject
                r11.<init>()
                com.chartboost.heliumsdk.domain.Metrics r0 = new com.chartboost.heliumsdk.domain.Metrics
                com.chartboost.heliumsdk.network.Endpoints$Sdk$Event r1 = com.chartboost.heliumsdk.network.Endpoints.Sdk.Event.SHOW
                r0.<init>(r3, r1)
                long r1 = java.lang.System.currentTimeMillis()
                java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r1)
                r0.setStart(r1)
                long r1 = java.lang.System.currentTimeMillis()
                java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r1)
                r0.setEnd(r1)
                r1 = 0
                java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r1)
                r0.setDuration(r1)
                r1 = 0
                r0.setSuccess(r1)
                com.chartboost.heliumsdk.domain.ChartboostMediationError r1 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_SHOW_FAILURE_NOT_INITIALIZED
                r0.setChartboostMediationError(r1)
                java.lang.String r2 = r1.getMessage()
                r0.setChartboostMediationErrorMessage(r2)
                com.chartboost.heliumsdk.ad.ChartboostMediationAdShowResult r0 = new com.chartboost.heliumsdk.ad.ChartboostMediationAdShowResult
                r0.<init>(r11, r1)
                r11 = r0
            L88:
                com.chartboost.heliumsdk.domain.ChartboostMediationError r11 = r11.getError()
                if (r11 == 0) goto La7
                com.chartboost.heliumsdk.ad.HeliumFullscreenAd r0 = r10.this$0
                kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
                kotlinx.coroutines.CoroutineScope r4 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r1)
                com.chartboost.heliumsdk.ad.HeliumFullscreenAd$show$2$1$1 r7 = new com.chartboost.heliumsdk.ad.HeliumFullscreenAd$show$2$1$1
                r7.<init>(r0, r11, r3)
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                kotlinx.coroutines.Job r11 = kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
                if (r11 != 0) goto Lbd
            La7:
                com.chartboost.heliumsdk.ad.HeliumFullscreenAd r11 = r10.this$0
                kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
                kotlinx.coroutines.CoroutineScope r4 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
                com.chartboost.heliumsdk.ad.HeliumFullscreenAd$show$2$2$1 r7 = new com.chartboost.heliumsdk.ad.HeliumFullscreenAd$show$2$2$1
                r7.<init>(r11, r3)
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            Lbd:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.ad.HeliumFullscreenAd.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public HeliumFullscreenAd(@NotNull Context context, @NotNull String placementName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        this.placementName = placementName;
        this.weakActivity = new WeakReference<>(context instanceof Activity ? (Activity) context : null);
        this.appContext = context.getApplicationContext();
        this.keywords = new Keywords();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FullscreenAdShowingState getFullscreenAdShowingState() {
        return HeliumSdk.INSTANCE.getChartboostMediationInternal$Helium_release().getFullscreenAdShowingState();
    }

    public final void clearLoaded() {
        Job job = this.inflightRequest;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.inflightRequest = null;
        this.cachedAd = null;
    }

    @Override // com.chartboost.heliumsdk.ad.HeliumAd
    public void destroy() {
        clearLoaded();
        this.listener = null;
        this.weakActivity.clear();
    }

    @Nullable
    public final CachedAd getCachedAd() {
        return this.cachedAd;
    }

    @Override // com.chartboost.heliumsdk.ad.HeliumAd
    @NotNull
    public Keywords getKeywords() {
        return this.keywords;
    }

    @Nullable
    public final HeliumFullscreenAdListener getListener() {
        return this.listener;
    }

    @Override // com.chartboost.heliumsdk.ad.HeliumAd
    @NotNull
    public String getPlacementName() {
        return this.placementName;
    }

    @Override // com.chartboost.heliumsdk.ad.HeliumAd
    public void load() {
        Activity activity = this.weakActivity.get();
        if (activity == null) {
            activity = this.appContext;
        }
        if (this.inflightRequest != null) {
            LogController.INSTANCE.d(ChartboostMediationError.CM_LOAD_FAILURE_LOAD_IN_PROGRESS.getMessage());
            return;
        }
        CachedAd cachedAd = this.cachedAd;
        if (cachedAd != null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(cachedAd, null), 3, null);
            return;
        }
        String str = Environment.INSTANCE.getSessionId$Helium_release() + System.currentTimeMillis();
        this.inflightRequest = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), new HeliumFullscreenAd$load$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE, this, str), null, new AnonymousClass3(activity, this, str, null), 2, null);
    }

    public final boolean readyToShow() {
        return this.cachedAd != null;
    }

    public final void setCachedAd(@Nullable CachedAd cachedAd) {
        this.cachedAd = cachedAd;
    }

    public final void setListener(@Nullable HeliumFullscreenAdListener heliumFullscreenAdListener) {
        this.listener = heliumFullscreenAdListener;
    }

    public final void show() {
        Activity activity = this.weakActivity.get();
        if (activity == null) {
            activity = this.appContext;
        }
        CachedAd cachedAd = this.cachedAd;
        if (cachedAd == null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new HeliumFullscreenAd$show$showingAd$1$1(this, null), 3, null);
        } else {
            this.cachedAd = null;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), new HeliumFullscreenAd$show$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE, this), null, new AnonymousClass2(activity, cachedAd, this, null), 2, null);
        }
    }
}
