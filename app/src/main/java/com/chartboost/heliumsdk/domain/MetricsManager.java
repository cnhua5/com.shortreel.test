package com.chartboost.heliumsdk.domain;

import android.util.Size;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import com.chartboost.heliumsdk.HeliumSdk;
import com.chartboost.heliumsdk.PartnerInitializationResultsData;
import com.chartboost.heliumsdk.domain.EventResult;
import com.chartboost.heliumsdk.domain.MetricsEvent;
import com.chartboost.heliumsdk.network.ChartboostMediationNetworking;
import com.chartboost.heliumsdk.network.Endpoints;
import com.chartboost.heliumsdk.network.model.BannerAdDimensions;
import com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult;
import com.chartboost.heliumsdk.network.model.MetricsData;
import com.chartboost.heliumsdk.network.model.MetricsRequestBody;
import com.chartboost.heliumsdk.utils.HeliumJsonKt;
import com.chartboost.heliumsdk.utils.JsonTranslatorKt;
import com.chartboost.heliumsdk.utils.LogController;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.core.express.m.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.internal.TreeJsonEncoderKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Je\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u000f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u0005J\u0016\u0010\u001f\u001a\u00020\u00192\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u0016\u0010 \u001a\u00020\u00192\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002JU\u0010!\u001a\u00020\u00162\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010%J¥\u0001\u0010&\u001a\u00020\u00162\b\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020\u001b2\b\u0010,\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0002J\u0016\u0010\r\u001a\u00020\u00052\u0006\u00105\u001a\u0002062\u0006\u0010'\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/chartboost/heliumsdk/domain/MetricsManager;", "", "()V", "eventsInProgress", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/chartboost/heliumsdk/domain/MetricsEvent;", "buildMetricsDataRequestBody", "Lcom/chartboost/heliumsdk/network/model/MetricsRequestBody;", "data", "", "Lcom/chartboost/heliumsdk/domain/Metrics;", "queueId", "start", "", "end", "duration", "backgroundDuration", "eventResult", "Lcom/chartboost/heliumsdk/domain/EventResult;", "buildMetricsDataRequestBody$Helium_release", "(Ljava/util/Set;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/chartboost/heliumsdk/domain/EventResult;)Lcom/chartboost/heliumsdk/network/model/MetricsRequestBody;", "", "id", "isSuccess", "", "error", "Lcom/chartboost/heliumsdk/domain/ChartboostMediationError;", "getBannerAdDimensions", "Lcom/chartboost/heliumsdk/network/model/BannerAdDimensions;", "getEventInProgress", "metricsDataBelongsToSameEvent", "metricsDataIsValid", "postMetricsData", "loadId", "loadStart", "backgroundDurationMs", "(Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lcom/chartboost/heliumsdk/domain/EventResult;)V", "postMetricsDataForFailedEvent", "partner", "event", "Lcom/chartboost/heliumsdk/network/Endpoints$Sdk$Event;", "auctionIdentifier", "chartboostMediationError", "chartboostMediationErrorMessage", o.o, "size", "Landroid/util/Size;", "networkType", "lineItemId", "partnerPlacement", "(Ljava/lang/String;Lcom/chartboost/heliumsdk/network/Endpoints$Sdk$Event;Ljava/lang/String;Lcom/chartboost/heliumsdk/domain/ChartboostMediationError;Ljava/lang/String;Ljava/lang/String;Landroid/util/Size;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/chartboost/heliumsdk/domain/EventResult;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "shouldPostMetricsData", "eventType", "Lcom/chartboost/heliumsdk/domain/MetricsEvent$EventType;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetricsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricsManager.kt\ncom/chartboost/heliumsdk/domain/MetricsManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,432:1\n1549#2:433\n1620#2,3:434\n1549#2:437\n1620#2,3:438\n1549#2:441\n1620#2,3:442\n1549#2:445\n1620#2,3:446\n1549#2:449\n1620#2,3:450\n1549#2:453\n1620#2,3:454\n1726#2,3:457\n*S KotlinDebug\n*F\n+ 1 MetricsManager.kt\ncom/chartboost/heliumsdk/domain/MetricsManager\n*L\n300#1:433\n300#1:434,3\n307#1:437\n307#1:438,3\n322#1:441\n322#1:442,3\n338#1:445\n338#1:446,3\n365#1:449\n365#1:450,3\n388#1:453\n388#1:454,3\n403#1:457,3\n*E\n"})
/* loaded from: classes4.dex */
public final class MetricsManager {

    @NotNull
    public static final MetricsManager INSTANCE = new MetricsManager();

    @NotNull
    private static final ConcurrentHashMap<String, MetricsEvent> eventsInProgress = new ConcurrentHashMap<>();

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Endpoints.Sdk.Event.values().length];
            try {
                iArr[Endpoints.Sdk.Event.INITIALIZATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.domain.MetricsManager$postMetricsData$2", f = "MetricsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.domain.MetricsManager$postMetricsData$2 */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ JSONObject $payload;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(JSONObject jSONObject, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$payload = jSONObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$payload, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HeliumSdk.INSTANCE.getChartboostMediationInternal$Helium_release().getPartnerInitializationResults().onResultsReceived(new PartnerInitializationResultsData(this.$payload));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.domain.MetricsManager$postMetricsData$3", f = "MetricsManager.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.domain.MetricsManager$postMetricsData$3 */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Endpoints.Sdk.Event $event;
        final /* synthetic */ String $loadId;
        final /* synthetic */ MetricsRequestBody $metricsRequestBody;
        final /* synthetic */ String $queueId;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "com.chartboost.heliumsdk.domain.MetricsManager$postMetricsData$3$1", f = "MetricsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.chartboost.heliumsdk.domain.MetricsManager$postMetricsData$3$1 */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Endpoints.Sdk.Event $event;
            final /* synthetic */ ChartboostMediationNetworkingResult<Unit> $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ChartboostMediationNetworkingResult<Unit> chartboostMediationNetworkingResult, Endpoints.Sdk.Event event, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$result = chartboostMediationNetworkingResult;
                this.$event = event;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$result, this.$event, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ChartboostMediationNetworkingResult<Unit> chartboostMediationNetworkingResult = this.$result;
                if (chartboostMediationNetworkingResult instanceof ChartboostMediationNetworkingResult.Success) {
                    LogController.INSTANCE.i("Successfully posted metrics data for the " + this.$event + " lifecycle event");
                } else if (chartboostMediationNetworkingResult instanceof ChartboostMediationNetworkingResult.JsonParsingFailure) {
                    LogController.INSTANCE.e("Failed to post metrics data for the " + this.$event + " lifecycle event: " + ((ChartboostMediationNetworkingResult.JsonParsingFailure) this.$result).getError());
                } else if (chartboostMediationNetworkingResult instanceof ChartboostMediationNetworkingResult.Failure) {
                    LogController.INSTANCE.e("Failed to post metrics data for the " + this.$event + " lifecycle event: " + ((ChartboostMediationNetworkingResult.Failure) this.$result).getError());
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Endpoints.Sdk.Event event, String str, String str2, MetricsRequestBody metricsRequestBody, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$event = event;
            this.$loadId = str;
            this.$queueId = str2;
            this.$metricsRequestBody = metricsRequestBody;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass3(this.$event, this.$loadId, this.$queueId, this.$metricsRequestBody, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            AnonymousClass3 anonymousClass3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChartboostMediationNetworking chartboostMediationNetworking = ChartboostMediationNetworking.INSTANCE;
                Endpoints.Sdk.Event event = this.$event;
                String str = this.$loadId;
                String str2 = this.$queueId;
                MetricsRequestBody metricsRequestBody = this.$metricsRequestBody;
                this.label = 1;
                anonymousClass3 = this;
                obj = chartboostMediationNetworking.trackEvent(event, str, str2, metricsRequestBody, anonymousClass3);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                anonymousClass3 = this;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1((ChartboostMediationNetworkingResult) obj, anonymousClass3.$event, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private MetricsManager() {
    }

    public static /* synthetic */ void end$default(MetricsManager metricsManager, String str, boolean z, ChartboostMediationError chartboostMediationError, int i, Object obj) {
        if ((i & 4) != 0) {
            chartboostMediationError = null;
        }
        metricsManager.end(str, z, chartboostMediationError);
    }

    private final BannerAdDimensions getBannerAdDimensions(Set<Metrics> data) {
        Size size;
        Metrics metrics = (Metrics) CollectionsKt.firstOrNull(data);
        if (metrics == null || (size = metrics.getSize()) == null) {
            return null;
        }
        return new BannerAdDimensions(size);
    }

    private final boolean metricsDataBelongsToSameEvent(Set<Metrics> data) {
        Set<Metrics> set = data;
        if ((set instanceof Collection) && set.isEmpty()) {
            return true;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            Endpoints.Sdk.Event event = ((Metrics) it.next()).getEvent();
            Metrics metrics = (Metrics) CollectionsKt.firstOrNull(set);
            if (event != (metrics != null ? metrics.getEvent() : null)) {
                return false;
            }
        }
        return true;
    }

    private final boolean metricsDataIsValid(Set<Metrics> data) {
        if (data.isEmpty()) {
            LogController.INSTANCE.d("Failed to post metrics data to the server. Data set is empty.");
            return false;
        }
        if (metricsDataBelongsToSameEvent(data)) {
            return true;
        }
        LogController.INSTANCE.d("Failed to post metrics data to the server. Data set contains metrics data for multiple events.");
        return false;
    }

    public static /* synthetic */ void postMetricsData$default(MetricsManager metricsManager, Set set, String str, String str2, Long l, Long l2, EventResult eventResult, int i, Object obj) throws IllegalArgumentException {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        if ((i & 16) != 0) {
            l2 = null;
        }
        if ((i & 32) != 0) {
            eventResult = null;
        }
        metricsManager.postMetricsData(set, str, str2, l, l2, eventResult);
    }

    private final boolean shouldPostMetricsData(Endpoints.Sdk.Event event) {
        return AppConfigStorage.INSTANCE.getMetricsEvents().contains(event);
    }

    @NotNull
    public final MetricsRequestBody buildMetricsDataRequestBody$Helium_release(@NotNull Set<Metrics> data, @Nullable String queueId, @Nullable Long start, @Nullable Long end, @Nullable Long duration, @Nullable Long backgroundDuration, @Nullable EventResult eventResult) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (eventResult instanceof EventResult.SdkInitializationResult.InitResult1A) {
            String initResultCode = ((EventResult.SdkInitializationResult.InitResult1A) eventResult).getInitResultCode();
            Set<Metrics> set = data;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(new MetricsData((Metrics) it.next()));
            }
            return new MetricsRequestBody((String) null, (String) null, (String) null, (BannerAdDimensions) null, (Long) null, (Long) null, (Long) null, (Long) null, initResultCode, CollectionsKt.toSet(arrayList), (MetricsError) null, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, (DefaultConstructorMarker) null);
        }
        if (eventResult instanceof EventResult.SdkInitializationResult.InitResult2A) {
            String initResultCode2 = ((EventResult.SdkInitializationResult.InitResult2A) eventResult).getInitResultCode();
            Set<Metrics> set2 = data;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
            Iterator<T> it2 = set2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new MetricsData((Metrics) it2.next()));
            }
            return new MetricsRequestBody((String) null, (String) null, (String) null, (BannerAdDimensions) null, (Long) null, (Long) null, (Long) null, (Long) null, initResultCode2, CollectionsKt.toSet(arrayList2), (MetricsError) null, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, (DefaultConstructorMarker) null);
        }
        if (eventResult instanceof EventResult.SdkInitializationResult.InitResult1B) {
            EventResult.SdkInitializationResult.InitResult1B initResult1B = (EventResult.SdkInitializationResult.InitResult1B) eventResult;
            return new MetricsRequestBody((String) null, (String) null, (String) null, (BannerAdDimensions) null, (Long) null, (Long) null, (Long) null, (Long) null, initResult1B.getInitResultCode(), SetsKt.emptySet(), initResult1B.getJsonParseError(), 255, (DefaultConstructorMarker) null);
        }
        if (eventResult instanceof EventResult.SdkInitializationResult.InitResult2B) {
            EventResult.SdkInitializationResult.InitResult2B initResult2B = (EventResult.SdkInitializationResult.InitResult2B) eventResult;
            String initResultCode3 = initResult2B.getInitResultCode();
            Set<Metrics> set3 = data;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set3, 10));
            Iterator<T> it3 = set3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(new MetricsData((Metrics) it3.next()));
            }
            return new MetricsRequestBody((String) null, (String) null, (String) null, (BannerAdDimensions) null, (Long) null, (Long) null, (Long) null, (Long) null, initResultCode3, CollectionsKt.toSet(arrayList3), initResult2B.getJsonParseError(), 255, (DefaultConstructorMarker) null);
        }
        if (eventResult instanceof EventResult.AdLoadResult.AdLoadSuccess) {
            Set<Metrics> set4 = data;
            Metrics metrics = (Metrics) CollectionsKt.firstOrNull(set4);
            String auctionId = metrics != null ? metrics.getAuctionId() : null;
            Metrics metrics2 = (Metrics) CollectionsKt.firstOrNull(set4);
            String placementType = metrics2 != null ? metrics2.getPlacementType() : null;
            BannerAdDimensions bannerAdDimensions = getBannerAdDimensions(data);
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set4, 10));
            Iterator<T> it4 = set4.iterator();
            while (it4.hasNext()) {
                arrayList4.add(new MetricsData((Metrics) it4.next()));
            }
            return new MetricsRequestBody(auctionId, queueId, placementType, bannerAdDimensions, start, end, duration, backgroundDuration, (String) null, CollectionsKt.toSet(arrayList4), (MetricsError) null, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER, (DefaultConstructorMarker) null);
        }
        if (eventResult instanceof EventResult.AdLoadResult.AdLoadJsonFailure) {
            Set<Metrics> set5 = data;
            Metrics metrics3 = (Metrics) CollectionsKt.firstOrNull(set5);
            String auctionId2 = metrics3 != null ? metrics3.getAuctionId() : null;
            Metrics metrics4 = (Metrics) CollectionsKt.firstOrNull(set5);
            return new MetricsRequestBody(auctionId2, (String) null, metrics4 != null ? metrics4.getPlacementType() : null, getBannerAdDimensions(data), start, end, duration, backgroundDuration, (String) null, SetsKt.emptySet(), ((EventResult.AdLoadResult.AdLoadJsonFailure) eventResult).getJsonParseError(), 258, (DefaultConstructorMarker) null);
        }
        if (eventResult instanceof EventResult.AdLoadResult.AdLoadPartnerFailure) {
            Set<Metrics> set6 = data;
            Metrics metrics5 = (Metrics) CollectionsKt.firstOrNull(set6);
            String auctionId3 = metrics5 != null ? metrics5.getAuctionId() : null;
            Metrics metrics6 = (Metrics) CollectionsKt.firstOrNull(set6);
            String placementType2 = metrics6 != null ? metrics6.getPlacementType() : null;
            BannerAdDimensions bannerAdDimensions2 = getBannerAdDimensions(data);
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set6, 10));
            Iterator<T> it5 = set6.iterator();
            while (it5.hasNext()) {
                arrayList5.add(new MetricsData((Metrics) it5.next()));
            }
            return new MetricsRequestBody(auctionId3, (String) null, placementType2, bannerAdDimensions2, start, end, duration, backgroundDuration, (String) null, CollectionsKt.toSet(arrayList5), ((EventResult.AdLoadResult.AdLoadPartnerFailure) eventResult).getMetricsError(), 258, (DefaultConstructorMarker) null);
        }
        if (eventResult instanceof EventResult.AdLoadResult.AdLoadUnspecifiedFailure) {
            Set<Metrics> set7 = data;
            Metrics metrics7 = (Metrics) CollectionsKt.firstOrNull(set7);
            String auctionId4 = metrics7 != null ? metrics7.getAuctionId() : null;
            Metrics metrics8 = (Metrics) CollectionsKt.firstOrNull(set7);
            return new MetricsRequestBody(auctionId4, (String) null, metrics8 != null ? metrics8.getPlacementType() : null, getBannerAdDimensions(data), start, end, duration, backgroundDuration, (String) null, SetsKt.emptySet(), ((EventResult.AdLoadResult.AdLoadUnspecifiedFailure) eventResult).getMetricsError(), 258, (DefaultConstructorMarker) null);
        }
        Set<Metrics> set8 = data;
        Metrics metrics9 = (Metrics) CollectionsKt.firstOrNull(set8);
        String auctionId5 = metrics9 != null ? metrics9.getAuctionId() : null;
        Metrics metrics10 = (Metrics) CollectionsKt.firstOrNull(set8);
        String placementType3 = metrics10 != null ? metrics10.getPlacementType() : null;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set8, 10));
        Iterator<T> it6 = set8.iterator();
        while (it6.hasNext()) {
            arrayList6.add(new MetricsData((Metrics) it6.next()));
        }
        return new MetricsRequestBody(auctionId5, (String) null, placementType3, getBannerAdDimensions(data), (Long) null, (Long) null, (Long) null, (Long) null, (String) null, CollectionsKt.toSet(arrayList6), (MetricsError) null, 1522, (DefaultConstructorMarker) null);
    }

    public final void end(@NotNull String id, boolean isSuccess, @Nullable ChartboostMediationError error) {
        Intrinsics.checkNotNullParameter(id, "id");
        ConcurrentHashMap<String, MetricsEvent> concurrentHashMap = eventsInProgress;
        MetricsEvent metricsEvent = concurrentHashMap.get(id);
        if (metricsEvent != null) {
            metricsEvent.setEndTimestamp(System.currentTimeMillis());
            metricsEvent.setSuccess(isSuccess);
            metricsEvent.setError(error);
            concurrentHashMap.remove(id);
        }
    }

    @Nullable
    public final MetricsEvent getEventInProgress(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return eventsInProgress.get(id);
    }

    public final void postMetricsData(@NotNull Set<Metrics> data, @Nullable String loadId, @Nullable String queueId, @Nullable Long loadStart, @Nullable Long backgroundDurationMs, @Nullable EventResult eventResult) throws IllegalArgumentException {
        Long l;
        Long l2;
        MetricsManager metricsManager;
        String str;
        Long l3;
        Long l4;
        EventResult eventResult2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (metricsDataIsValid(data)) {
            if (loadStart != null) {
                long jLongValue = loadStart.longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                Long lValueOf2 = Long.valueOf(jCurrentTimeMillis - jLongValue);
                l = lValueOf;
                l2 = lValueOf2;
                l3 = loadStart;
                l4 = backgroundDurationMs;
                eventResult2 = eventResult;
                metricsManager = this;
                str = queueId;
            } else {
                l = null;
                l2 = null;
                metricsManager = this;
                str = queueId;
                l3 = loadStart;
                l4 = backgroundDurationMs;
                eventResult2 = eventResult;
            }
            MetricsRequestBody metricsRequestBodyBuildMetricsDataRequestBody$Helium_release = metricsManager.buildMetricsDataRequestBody$Helium_release(data, str, l3, l, l2, l4, eventResult2);
            Endpoints.Sdk.Event event = ((Metrics) CollectionsKt.first(data)).getEvent();
            JSONObject jSONObject = JsonTranslatorKt.toJSONObject(JsonElementKt.getJsonObject(TreeJsonEncoderKt.writeJson(HeliumJsonKt.getHeliumJson(), metricsRequestBodyBuildMetricsDataRequestBody$Helium_release, MetricsRequestBody.INSTANCE.serializer())));
            LogController.INSTANCE.d("Metrics data for the " + event + " lifecycle event: " + jSONObject);
            if (WhenMappings.$EnumSwitchMapping$0[event.ordinal()] == 1) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(jSONObject, null), 3, null);
            }
            if (shouldPostMetricsData(event)) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass3(event, loadId, queueId, metricsRequestBodyBuildMetricsDataRequestBody$Helium_release, null), 3, null);
            }
        }
    }

    public final void postMetricsDataForFailedEvent(@Nullable String partner, @NotNull Endpoints.Sdk.Event event, @Nullable String auctionIdentifier, @NotNull ChartboostMediationError chartboostMediationError, @Nullable String chartboostMediationErrorMessage, @Nullable String str, @Nullable Size size, @Nullable Long loadStart, @Nullable Long backgroundDuration, @Nullable String loadId, @Nullable EventResult eventResult, @Nullable String networkType, @Nullable String lineItemId, @Nullable String partnerPlacement) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(chartboostMediationError, "chartboostMediationError");
        Metrics metrics = new Metrics(partner, event);
        metrics.setStart(Long.valueOf(System.currentTimeMillis()));
        metrics.setEnd(Long.valueOf(System.currentTimeMillis()));
        metrics.setDuration(0L);
        metrics.setAuctionId(auctionIdentifier);
        metrics.setPlacementType(str);
        metrics.setNetworkType(networkType);
        metrics.setLineItemId(lineItemId);
        metrics.setPartnerPlacement(partnerPlacement);
        metrics.setSize(size);
        metrics.setSuccess(false);
        metrics.setChartboostMediationError(chartboostMediationError);
        metrics.setChartboostMediationErrorMessage(chartboostMediationErrorMessage);
        postMetricsData$default(this, SetsKt.setOf(metrics), loadId, null, loadStart, backgroundDuration, eventResult, 4, null);
    }

    @NotNull
    public final String start(@NotNull MetricsEvent.EventType eventType, @NotNull String partner) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(partner, "partner");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        eventsInProgress.put(string, new MetricsEvent(eventType, partner));
        return string;
    }
}
