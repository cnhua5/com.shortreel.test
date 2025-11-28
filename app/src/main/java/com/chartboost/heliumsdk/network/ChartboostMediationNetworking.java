package com.chartboost.heliumsdk.network;

import androidx.annotation.VisibleForTesting;
import androidx.browser.trusted.sharing.ShareTarget;
import com.chartboost.heliumsdk.domain.AppConfig;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult;
import com.chartboost.heliumsdk.utils.HeliumJsonKt;
import com.chartboost.heliumsdk.utils.LogController;
import com.jakewharton.retrofit2.converter.kotlinx.serialization.KotlinSerializationConverterFactory;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoRef;
import com.thinkup.expressad.videocommon.oo.m;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.UnknownHostException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.internal.platform.Platform;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Converter;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J1\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0,2\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u00101J)\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u00107Ja\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001090,2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u001e\u0010@\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040A0A2\u0006\u0010B\u001a\u00020\u00042\u0006\u0010C\u001a\u00020DH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010EJM\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u00042\u0006\u0010J\u001a\u00020D2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010D2\u0006\u0010L\u001a\u00020D2\u0006\u0010M\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010NJ1\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u00042\u0006\u0010S\u001a\u00020TH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010UJG\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001HW0,\"\u0006\b\u0000\u0010W\u0018\u00012$\b\u0004\u0010X\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040[0Z\u0012\u0006\u0012\u0004\u0018\u00010\u00010YH\u0081Hø\u0001\u0000¢\u0006\u0002\u0010\\JE\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,2\u0006\u0010I\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00042\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u00042\u0006\u0010_\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010`J+\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,2\b\u00106\u001a\u0004\u0018\u00010\u00042\u0006\u0010b\u001a\u00020cH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010dJ+\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,2\b\u0010f\u001a\u0004\u0018\u00010\u00042\u0006\u00106\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010gJ)\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,2\u0006\u0010i\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010gJ=\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,2\u0006\u0010k\u001a\u00020l2\b\u00106\u001a\u0004\u0018\u00010\u00042\b\u0010M\u001a\u0004\u0018\u00010\u00042\u0006\u0010m\u001a\u00020nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010oJ3\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,2\u0006\u00100\u001a\u00020\u00042\b\u0010f\u001a\u0004\u0018\u00010\u00042\u0006\u00106\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u00101J)\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,2\u0006\u0010i\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010gR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R)\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u0014\u0010\u0002\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b$\u0010\u0002R!\u0010%\u001a\u00020&8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b*\u0010\u0018\u0012\u0004\b'\u0010\u0002\u001a\u0004\b(\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006s"}, d2 = {"Lcom/chartboost/heliumsdk/network/ChartboostMediationNetworking;", "", "()V", "APP_SET_ID_HEADER_KEY", "", "AUCTION_ID_HEADER_KEY", "DEBUG_HEADER_KEY", "DEVICE_OS_HEADER_KEY", "DEVICE_OS_VERSION_HEADER_KEY", "INIT_HASH_HEADER_KEY", "MEDIATION_LOAD_ID_HEADER_KEY", "QUEUE_ID_HEADER_KEY", "RATE_LIMIT_HEADER_KEY", "REWARDED_CALLBACK_DELAY_MS", "", "SDK_VERSION_HEADER_KEY", "SESSION_ID_HEADER_KEY", "api", "Lcom/chartboost/heliumsdk/network/ChartboostMediationApi;", "kotlin.jvm.PlatformType", "getApi$annotations", "getApi", "()Lcom/chartboost/heliumsdk/network/ChartboostMediationApi;", "api$delegate", "Lkotlin/Lazy;", "client", "Lokhttp3/OkHttpClient;", "getClient", "()Lokhttp3/OkHttpClient;", "client$delegate", "customInterceptor", "Lokhttp3/Interceptor;", "defaultInterceptor", "Lokhttp3/logging/HttpLoggingInterceptor;", "jsonConverter", "Lretrofit2/Converter$Factory;", "getJsonConverter$annotations", "retrofitInstance", "Lretrofit2/Retrofit;", "getRetrofitInstance$annotations", "getRetrofitInstance", "()Lretrofit2/Retrofit;", "retrofitInstance$delegate", "getAppConfig", "Lcom/chartboost/heliumsdk/network/model/ChartboostMediationNetworkingResult;", "Lcom/chartboost/heliumsdk/domain/AppConfig;", m.ooo, "initHash", "appSetId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logAuctionWinner", "", "bids", "Lcom/chartboost/heliumsdk/domain/Bids;", "loadId", "(Lcom/chartboost/heliumsdk/domain/Bids;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makeBidRequest", "Lcom/chartboost/heliumsdk/domain/BidsResponse;", "privacyController", "Lcom/chartboost/heliumsdk/controllers/PrivacyController;", "partnerController", "Lcom/chartboost/heliumsdk/controllers/PartnerController;", "adLoadParams", "Lcom/chartboost/heliumsdk/domain/AdLoadParams;", "bidTokens", "", "rateLimitHeaderValue", "impressionDepth", "", "(Lcom/chartboost/heliumsdk/controllers/PrivacyController;Lcom/chartboost/heliumsdk/controllers/PartnerController;Lcom/chartboost/heliumsdk/domain/AdLoadParams;Ljava/util/Map;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makeQueueRequest", "isRunning", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "queueCapacity", "actualMaxQueueSize", "queueDepth", "queueId", "(ZLjava/lang/String;ILjava/lang/Integer;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makeRewardedCallbackRequest", "activeBid", "Lcom/chartboost/heliumsdk/domain/Bid;", "customData", "rewardedCallbackData", "Lcom/chartboost/heliumsdk/domain/RewardedCallbackData;", "(Lcom/chartboost/heliumsdk/domain/Bid;Ljava/lang/String;Lcom/chartboost/heliumsdk/domain/RewardedCallbackData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "safeApiCall", "T", "apiCall", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lretrofit2/Response;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackAdLoad", "adType", "status", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackAdaptiveBannerSize", "bannerSizeBody", "Lcom/chartboost/heliumsdk/network/model/BannerSizeBody;", "(Ljava/lang/String;Lcom/chartboost/heliumsdk/network/model/BannerSizeBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackChartboostImpression", "auctionID", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackClick", "auctionId", "trackEvent", "event", "Lcom/chartboost/heliumsdk/network/Endpoints$Sdk$Event;", "metricsRequestBody", "Lcom/chartboost/heliumsdk/network/model/MetricsRequestBody;", "(Lcom/chartboost/heliumsdk/network/Endpoints$Sdk$Event;Ljava/lang/String;Ljava/lang/String;Lcom/chartboost/heliumsdk/network/model/MetricsRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackPartnerImpression", "trackReward", "Method", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChartboostMediationNetworking.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartboostMediationNetworking.kt\ncom/chartboost/heliumsdk/network/ChartboostMediationNetworking\n*L\n1#1,404:1\n379#1:405\n379#1:406\n379#1:407\n379#1:408\n379#1:409\n379#1:410\n379#1:411\n379#1:412\n379#1:413\n379#1:414\n379#1:415\n379#1:416\n*S KotlinDebug\n*F\n+ 1 ChartboostMediationNetworking.kt\ncom/chartboost/heliumsdk/network/ChartboostMediationNetworking\n*L\n117#1:405\n133#1:406\n150#1:407\n167#1:408\n187#1:409\n206#1:410\n221#1:411\n236#1:412\n277#1:413\n317#1:414\n341#1:415\n367#1:416\n*E\n"})
/* loaded from: classes4.dex */
public final class ChartboostMediationNetworking {

    @NotNull
    public static final String APP_SET_ID_HEADER_KEY = "x-mediation-idfv";

    @NotNull
    public static final String AUCTION_ID_HEADER_KEY = "x-mediation-auction-id";

    @NotNull
    public static final String DEBUG_HEADER_KEY = "X-Helium-Debug";

    @NotNull
    public static final String DEVICE_OS_HEADER_KEY = "X-Helium-Device-OS";

    @NotNull
    public static final String DEVICE_OS_VERSION_HEADER_KEY = "X-Helium-Device-OS-Version";

    @NotNull
    public static final String INIT_HASH_HEADER_KEY = "x-helium-sdk-init-hash";

    @NotNull
    public static final String MEDIATION_LOAD_ID_HEADER_KEY = "X-Mediation-Load-ID";

    @NotNull
    public static final String QUEUE_ID_HEADER_KEY = "X-Mediation-Queue-ID";

    @NotNull
    public static final String RATE_LIMIT_HEADER_KEY = "X-Helium-Ratelimit-Reset";
    private static final long REWARDED_CALLBACK_DELAY_MS = 1000;

    @NotNull
    public static final String SDK_VERSION_HEADER_KEY = "X-Helium-SDK-Version";

    @NotNull
    public static final String SESSION_ID_HEADER_KEY = "X-Helium-SessionID";

    /* renamed from: api$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy api;

    /* renamed from: client$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy client;

    @Nullable
    private static Interceptor customInterceptor;

    @NotNull
    private static final HttpLoggingInterceptor defaultInterceptor;

    /* renamed from: retrofitInstance$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy retrofitInstance;

    @NotNull
    public static final ChartboostMediationNetworking INSTANCE = new ChartboostMediationNetworking();

    @NotNull
    private static final Converter.Factory jsonConverter = KotlinSerializationConverterFactory.create(HeliumJsonKt.getHeliumJson(), MediaType.INSTANCE.get("application/json; charset=utf-8"));

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/chartboost/heliumsdk/network/ChartboostMediationNetworking$Method;", "", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Method {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/chartboost/heliumsdk/network/ChartboostMediationNetworking$Method$Companion;", "", "()V", ShareTarget.METHOD_GET, "", "getGET", "()Ljava/lang/String;", "setGET", "(Ljava/lang/String;)V", ShareTarget.METHOD_POST, "getPOST", "setPOST", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            @NotNull
            private static String GET = ShareTarget.METHOD_GET;

            @NotNull
            private static String POST = ShareTarget.METHOD_POST;

            private Companion() {
            }

            @NotNull
            public final String getGET() {
                return GET;
            }

            @NotNull
            public final String getPOST() {
                return POST;
            }

            public final void setGET(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                GET = str;
            }

            public final void setPOST(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                POST = str;
            }
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.network.ChartboostMediationNetworking", f = "ChartboostMediationNetworking.kt", i = {0, 0, 0}, l = {VideoRef.VALUE_VIDEO_REF_ORIGINAL_AUDIO_INFO_LIST, 405}, m = "logAuctionWinner", n = {"this", "bids", "loadId"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$logAuctionWinner$1 */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChartboostMediationNetworking.this.logAuctionWinner(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.network.ChartboostMediationNetworking", f = "ChartboostMediationNetworking.kt", i = {0, 0, 0, 0}, l = {315, 405}, m = "makeBidRequest", n = {"this", "adLoadParams", "rateLimitHeaderValue", "bidRequestBody"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* renamed from: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeBidRequest$1 */
    public static final class C27871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C27871(Continuation<? super C27871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChartboostMediationNetworking.this.makeBidRequest(null, null, null, null, null, 0, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.network.ChartboostMediationNetworking", f = "ChartboostMediationNetworking.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {339, 405}, m = "makeQueueRequest", n = {"this", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "actualMaxQueueSize", "queueId", "isRunning", "queueCapacity", "queueDepth"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1"})
    /* renamed from: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeQueueRequest$1 */
    public static final class C27881 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C27881(Continuation<? super C27881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChartboostMediationNetworking.this.makeQueueRequest(false, null, 0, null, 0, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.network.ChartboostMediationNetworking", f = "ChartboostMediationNetworking.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {405, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPEN_TIMEOUT}, m = "makeRewardedCallbackRequest", n = {"this", "rewardedCallbackData", "macroHelper", "url", "remainingRetries", "this", "rewardedCallbackData", "macroHelper", "url", "result", "remainingRetries"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
    /* renamed from: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeRewardedCallbackRequest$1 */
    public static final class C27891 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C27891(Continuation<? super C27891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChartboostMediationNetworking.this.makeRewardedCallbackRequest(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/chartboost/heliumsdk/network/model/ChartboostMediationNetworkingResult;", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 176)
    @DebugMetadata(c = "com.chartboost.heliumsdk.network.ChartboostMediationNetworking$safeApiCall$2", f = "ChartboostMediationNetworking.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nChartboostMediationNetworking.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartboostMediationNetworking.kt\ncom/chartboost/heliumsdk/network/ChartboostMediationNetworking$safeApiCall$2\n+ 2 ChartboostMediationNetworkingResult.kt\ncom/chartboost/heliumsdk/network/model/ChartboostMediationNetworkingResult$Companion\n*L\n1#1,404:1\n54#2,39:405\n*S KotlinDebug\n*F\n+ 1 ChartboostMediationNetworking.kt\ncom/chartboost/heliumsdk/network/ChartboostMediationNetworking$safeApiCall$2\n*L\n383#1:405,39\n*E\n"})
    /* renamed from: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$safeApiCall$2 */
    public static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChartboostMediationNetworkingResult<? extends T>>, Object> {
        final /* synthetic */ Function1<Continuation<? super Response<String>>, Object> $apiCall;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super Continuation<? super Response<String>>, ? extends Object> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$apiCall = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$apiCall, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objDecodeFromString;
            ChartboostMediationError chartboostMediationError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super Response<String>>, Object> function1 = this.$apiCall;
                    this.label = 1;
                    obj = function1.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Response<T> response = (Response) obj;
                ChartboostMediationNetworkingResult.Companion companion = ChartboostMediationNetworkingResult.INSTANCE;
                NetworkError networkErrorTransform = NetworkErrorTransformer.INSTANCE.transform(response);
                if (!response.isSuccessful()) {
                    int iCode = response.code();
                    Headers headers = response.headers();
                    if (networkErrorTransform == null || (chartboostMediationError = networkErrorTransform.getChartboostMediationError()) == null) {
                        chartboostMediationError = ChartboostMediationError.CM_INTERNAL_ERROR;
                    }
                    return new ChartboostMediationNetworkingResult.Failure(iCode, headers, chartboostMediationError, null, 8, null);
                }
                try {
                    int iCode2 = response.code();
                    Headers headers2 = response.headers();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers()");
                    if (response.code() == 200) {
                        Json heliumJson = HeliumJsonKt.getHeliumJson();
                        Intrinsics.reifiedOperationMarker(6, "T?");
                        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.simple");
                        KSerializer<Object> kSerializerSerializer = SerializersKt.serializer((KType) null);
                        String str = (String) response.body();
                        if (str == null) {
                            str = "";
                        }
                        Intrinsics.checkNotNullExpressionValue(str, "response.body() ?: \"\"");
                        objDecodeFromString = heliumJson.decodeFromString(kSerializerSerializer, str);
                    } else {
                        objDecodeFromString = null;
                    }
                    return new ChartboostMediationNetworkingResult.Success(iCode2, headers2, objDecodeFromString);
                } catch (SerializationException e) {
                    Headers headers3 = response.headers();
                    Intrinsics.checkNotNullExpressionValue(headers3, "response.headers()");
                    return new ChartboostMediationNetworkingResult.JsonParsingFailure(-1, headers3, ChartboostMediationError.CM_INTERNAL_ERROR, e);
                } catch (Throwable th) {
                    return new ChartboostMediationNetworkingResult.Failure(-1, response.headers(), ChartboostMediationError.CM_INTERNAL_ERROR, th);
                }
            } catch (Throwable th2) {
                LogController.INSTANCE.e("Error making network request: " + th2.getMessage());
                return new ChartboostMediationNetworkingResult.Failure(-1, null, th2 instanceof UnknownHostException ? ChartboostMediationError.CM_NO_CONNECTIVITY : ChartboostMediationError.CM_UNKNOWN_ERROR, th2);
            }
        }

        @Nullable
        public final Object invokeSuspend$$forInline(@NotNull Object obj) {
            Object objDecodeFromString;
            ChartboostMediationError chartboostMediationError;
            try {
                Response<T> response = (Response) this.$apiCall.invoke(this);
                ChartboostMediationNetworkingResult.Companion companion = ChartboostMediationNetworkingResult.INSTANCE;
                NetworkError networkErrorTransform = NetworkErrorTransformer.INSTANCE.transform(response);
                if (!response.isSuccessful()) {
                    int iCode = response.code();
                    Headers headers = response.headers();
                    if (networkErrorTransform == null || (chartboostMediationError = networkErrorTransform.getChartboostMediationError()) == null) {
                        chartboostMediationError = ChartboostMediationError.CM_INTERNAL_ERROR;
                    }
                    return new ChartboostMediationNetworkingResult.Failure(iCode, headers, chartboostMediationError, null, 8, null);
                }
                try {
                    try {
                        int iCode2 = response.code();
                        Headers headers2 = response.headers();
                        Intrinsics.checkNotNullExpressionValue(headers2, "response.headers()");
                        if (response.code() == 200) {
                            Json heliumJson = HeliumJsonKt.getHeliumJson();
                            Intrinsics.reifiedOperationMarker(6, "T?");
                            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.simple");
                            KSerializer<Object> kSerializerSerializer = SerializersKt.serializer((KType) null);
                            String str = (String) response.body();
                            if (str == null) {
                                str = "";
                            }
                            Intrinsics.checkNotNullExpressionValue(str, "response.body() ?: \"\"");
                            objDecodeFromString = heliumJson.decodeFromString(kSerializerSerializer, str);
                        } else {
                            objDecodeFromString = null;
                        }
                        return new ChartboostMediationNetworkingResult.Success(iCode2, headers2, objDecodeFromString);
                    } catch (Throwable th) {
                        return new ChartboostMediationNetworkingResult.Failure(-1, response.headers(), ChartboostMediationError.CM_INTERNAL_ERROR, th);
                    }
                } catch (SerializationException e) {
                    Headers headers3 = response.headers();
                    Intrinsics.checkNotNullExpressionValue(headers3, "response.headers()");
                    return new ChartboostMediationNetworkingResult.JsonParsingFailure(-1, headers3, ChartboostMediationError.CM_INTERNAL_ERROR, e);
                }
            } catch (Throwable th2) {
                LogController.INSTANCE.e("Error making network request: " + th2.getMessage());
                return new ChartboostMediationNetworkingResult.Failure(-1, null, th2 instanceof UnknownHostException ? ChartboostMediationError.CM_NO_CONNECTIVITY : ChartboostMediationError.CM_UNKNOWN_ERROR, th2);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super ChartboostMediationNetworkingResult<? extends T>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.network.ChartboostMediationNetworking", f = "ChartboostMediationNetworking.kt", i = {0, 0, 0, 0, 0, 0}, l = {185, 405}, m = "trackAdLoad", n = {"this", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "adType", "loadId", "queueId", "status"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    /* renamed from: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdLoad$1 */
    public static final class C27901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C27901(Continuation<? super C27901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChartboostMediationNetworking.this.trackAdLoad(null, null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.network.ChartboostMediationNetworking", f = "ChartboostMediationNetworking.kt", i = {0, 0, 0}, l = {219, 405}, m = "trackAdaptiveBannerSize", n = {"this", "loadId", "bannerSizeBody"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdaptiveBannerSize$1 */
    public static final class C27911 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C27911(Continuation<? super C27911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChartboostMediationNetworking.this.trackAdaptiveBannerSize(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.network.ChartboostMediationNetworking", f = "ChartboostMediationNetworking.kt", i = {0, 0, 0}, l = {115, 405}, m = "trackChartboostImpression", n = {"this", "auctionID", "loadId"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackChartboostImpression$1 */
    public static final class C27921 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C27921(Continuation<? super C27921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChartboostMediationNetworking.this.trackChartboostImpression(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.network.ChartboostMediationNetworking", f = "ChartboostMediationNetworking.kt", i = {0, 0, 0}, l = {148, 405}, m = "trackClick", n = {"this", "auctionId", "loadId"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackClick$1 */
    public static final class C27931 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C27931(Continuation<? super C27931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChartboostMediationNetworking.this.trackClick(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.network.ChartboostMediationNetworking", f = "ChartboostMediationNetworking.kt", i = {0, 0, 0, 0, 0}, l = {204, 405}, m = "trackEvent", n = {"this", "event", "loadId", "queueId", "metricsRequestBody"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    /* renamed from: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackEvent$1 */
    public static final class C27941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C27941(Continuation<? super C27941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChartboostMediationNetworking.this.trackEvent(null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.network.ChartboostMediationNetworking", f = "ChartboostMediationNetworking.kt", i = {0, 0, 0}, l = {165, 405}, m = "trackReward", n = {"this", "auctionId", "loadId"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackReward$1 */
    public static final class C27951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C27951(Continuation<? super C27951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChartboostMediationNetworking.this.trackReward(null, null, this);
        }
    }

    static {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: com.chartboost.heliumsdk.network.oOooOęoOooOၑę
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public final void log(String str) {
                ChartboostMediationNetworking.defaultInterceptor$lambda$0(str);
            }
        });
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        defaultInterceptor = httpLoggingInterceptor;
        client = LazyKt.lazy(new Function0<OkHttpClient>() { // from class: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$client$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final OkHttpClient invoke() {
                OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().addInterceptor(ChartboostMediationNetworking.defaultInterceptor);
                Interceptor interceptor = ChartboostMediationNetworking.customInterceptor;
                if (interceptor != null) {
                    builderAddInterceptor.addInterceptor(interceptor);
                }
                return builderAddInterceptor.build();
            }
        });
        retrofitInstance = LazyKt.lazy(new Function0<Retrofit>() { // from class: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$retrofitInstance$2
            @Override // kotlin.jvm.functions.Function0
            public final Retrofit invoke() {
                return new Retrofit.Builder().baseUrl(Endpoints.BASE_DOMAIN).client(ChartboostMediationNetworking.INSTANCE.getClient()).addConverterFactory(ScalarsConverterFactory.create()).addConverterFactory(ChartboostMediationNetworking.jsonConverter).build();
            }
        });
        api = LazyKt.lazy(new Function0<ChartboostMediationApi>() { // from class: com.chartboost.heliumsdk.network.ChartboostMediationNetworking$api$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ChartboostMediationApi invoke() {
                return (ChartboostMediationApi) ChartboostMediationNetworking.INSTANCE.getRetrofitInstance().create(ChartboostMediationApi.class);
            }
        });
    }

    private ChartboostMediationNetworking() {
    }

    public static final void defaultInterceptor$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (LogController.INSTANCE.getLogLevel().getValue() < LogController.LogLevel.INFO.getValue()) {
            return;
        }
        Platform.log$default(Platform.INSTANCE.get(), it, 0, null, 6, null);
    }

    @VisibleForTesting
    public static /* synthetic */ void getApi$annotations() {
    }

    public final OkHttpClient getClient() {
        return (OkHttpClient) client.getValue();
    }

    private static /* synthetic */ void getJsonConverter$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getRetrofitInstance$annotations() {
    }

    public static /* synthetic */ Object makeQueueRequest$default(ChartboostMediationNetworking chartboostMediationNetworking, boolean z, String str, int i, Integer num, int i2, String str2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            num = null;
        }
        return chartboostMediationNetworking.makeQueueRequest(z, str, i, num, i2, str2, continuation);
    }

    public static /* synthetic */ Object trackAdLoad$default(ChartboostMediationNetworking chartboostMediationNetworking, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        return chartboostMediationNetworking.trackAdLoad(str, str2, str3, str4, str5, continuation);
    }

    public final ChartboostMediationApi getApi() {
        return (ChartboostMediationApi) api.getValue();
    }

    @Nullable
    public final Object getAppConfig(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super ChartboostMediationNetworkingResult<AppConfig>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ChartboostMediationNetworking$getAppConfig$$inlined$safeApiCall$1(null, str, str2, str3), continuation);
    }

    @NotNull
    public final Retrofit getRetrofitInstance() {
        Object value = retrofitInstance.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-retrofitInstance>(...)");
        return (Retrofit) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object logAuctionWinner(@org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.Bids r7, @org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult<kotlin.Unit>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.chartboost.heliumsdk.network.ChartboostMediationNetworking.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$logAuctionWinner$1 r0 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$logAuctionWinner$1 r0 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$logAuctionWinner$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            return r9
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$2
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.L$1
            com.chartboost.heliumsdk.domain.Bids r7 = (com.chartboost.heliumsdk.domain.Bids) r7
            java.lang.Object r2 = r0.L$0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking r2 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L45:
            kotlin.ResultKt.throwOnFailure(r9)
            com.chartboost.heliumsdk.utils.Environment r9 = com.chartboost.heliumsdk.utils.Environment.INSTANCE
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r9 = r9.fetchAppSetId$Helium_release(r0)
            if (r9 != r1) goto L59
            goto L73
        L59:
            java.lang.String r9 = (java.lang.String) r9
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$logAuctionWinner$$inlined$safeApiCall$1 r4 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$logAuctionWinner$$inlined$safeApiCall$1
            r5 = 0
            r4.<init>(r5, r7, r8, r9)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r7 != r1) goto L74
        L73:
            return r1
        L74:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.ChartboostMediationNetworking.logAuctionWinner(com.chartboost.heliumsdk.domain.Bids, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0015  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object makeBidRequest(@org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.controllers.PrivacyController r14, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.controllers.PartnerController r15, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.AdLoadParams r16, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, java.lang.String>> r17, @org.jetbrains.annotations.NotNull java.lang.String r18, int r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult<com.chartboost.heliumsdk.domain.BidsResponse>> r20) {
        /*
            r13 = this;
            r0 = r20
            boolean r1 = r0 instanceof com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27871
            if (r1 == 0) goto L15
            r1 = r0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeBidRequest$1 r1 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27871) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeBidRequest$1 r1 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeBidRequest$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L4e
            if (r3 == r5) goto L36
            if (r3 != r4) goto L2e
            kotlin.ResultKt.throwOnFailure(r0)
            return r0
        L2e:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L36:
            java.lang.Object r14 = r1.L$3
            com.chartboost.heliumsdk.network.model.BidRequestBody r14 = (com.chartboost.heliumsdk.network.model.BidRequestBody) r14
            java.lang.Object r3 = r1.L$2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r5 = r1.L$1
            com.chartboost.heliumsdk.domain.AdLoadParams r5 = (com.chartboost.heliumsdk.domain.AdLoadParams) r5
            java.lang.Object r6 = r1.L$0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking r6 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking) r6
            kotlin.ResultKt.throwOnFailure(r0)
            r8 = r3
            r3 = r0
            r0 = r8
            r8 = r5
            goto L75
        L4e:
            kotlin.ResultKt.throwOnFailure(r0)
            com.chartboost.heliumsdk.network.model.BidRequestBody r7 = new com.chartboost.heliumsdk.network.model.BidRequestBody
            r10 = r14
            r9 = r15
            r8 = r16
            r12 = r17
            r11 = r19
            r7.<init>(r8, r9, r10, r11, r12)
            com.chartboost.heliumsdk.utils.Environment r14 = com.chartboost.heliumsdk.utils.Environment.INSTANCE
            r1.L$0 = r13
            r1.L$1 = r8
            r0 = r18
            r1.L$2 = r0
            r1.L$3 = r7
            r1.label = r5
            java.lang.Object r14 = r14.fetchAppSetId$Helium_release(r1)
            if (r14 != r2) goto L73
            goto L9e
        L73:
            r3 = r14
            r14 = r7
        L75:
            java.lang.String r3 = (java.lang.String) r3
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeBidRequest$$inlined$safeApiCall$1 r6 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeBidRequest$$inlined$safeApiCall$1
            r7 = 0
            r20 = r14
            r17 = r0
            r19 = r3
            r15 = r6
            r16 = r7
            r18 = r8
            r15.<init>(r16, r17, r18, r19, r20)
            r14 = r15
            r0 = 0
            r1.L$0 = r0
            r1.L$1 = r0
            r1.L$2 = r0
            r1.L$3 = r0
            r1.label = r4
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r5, r14, r1)
            if (r14 != r2) goto L9f
        L9e:
            return r2
        L9f:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.ChartboostMediationNetworking.makeBidRequest(com.chartboost.heliumsdk.controllers.PrivacyController, com.chartboost.heliumsdk.controllers.PartnerController, com.chartboost.heliumsdk.domain.AdLoadParams, java.util.Map, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0015  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object makeQueueRequest(boolean r15, @org.jetbrains.annotations.NotNull java.lang.String r16, int r17, @org.jetbrains.annotations.Nullable java.lang.Integer r18, int r19, @org.jetbrains.annotations.NotNull java.lang.String r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult<kotlin.Unit>> r21) {
        /*
            r14 = this;
            r0 = r21
            boolean r1 = r0 instanceof com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27881
            if (r1 == 0) goto L15
            r1 = r0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeQueueRequest$1 r1 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27881) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeQueueRequest$1 r1 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeQueueRequest$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L57
            if (r3 == r5) goto L36
            if (r3 != r4) goto L2e
            kotlin.ResultKt.throwOnFailure(r0)
            return r0
        L2e:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L36:
            int r15 = r1.I$1
            int r3 = r1.I$0
            boolean r5 = r1.Z$0
            java.lang.Object r6 = r1.L$3
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r1.L$2
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.Object r8 = r1.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r1.L$0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking r9 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking) r9
            kotlin.ResultKt.throwOnFailure(r0)
            r9 = r8
            r8 = r7
            r7 = r9
            r10 = r15
            r9 = r3
            r12 = r5
            r11 = r6
            goto L83
        L57:
            kotlin.ResultKt.throwOnFailure(r0)
            com.chartboost.heliumsdk.utils.Environment r0 = com.chartboost.heliumsdk.utils.Environment.INSTANCE
            r1.L$0 = r14
            r3 = r16
            r1.L$1 = r3
            r6 = r18
            r1.L$2 = r6
            r7 = r20
            r1.L$3 = r7
            r1.Z$0 = r15
            r8 = r17
            r1.I$0 = r8
            r9 = r19
            r1.I$1 = r9
            r1.label = r5
            java.lang.Object r0 = r0.fetchAppSetId$Helium_release(r1)
            if (r0 != r2) goto L7d
            goto La1
        L7d:
            r12 = r15
            r11 = r7
            r10 = r9
            r7 = r3
            r9 = r8
            r8 = r6
        L83:
            r13 = r0
            java.lang.String r13 = (java.lang.String) r13
            kotlinx.coroutines.CoroutineDispatcher r15 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeQueueRequest$$inlined$safeApiCall$1 r5 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$makeQueueRequest$$inlined$safeApiCall$1
            r6 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            r0 = 0
            r1.L$0 = r0
            r1.L$1 = r0
            r1.L$2 = r0
            r1.L$3 = r0
            r1.label = r4
            java.lang.Object r15 = kotlinx.coroutines.BuildersKt.withContext(r15, r5, r1)
            if (r15 != r2) goto La2
        La1:
            return r2
        La2:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.ChartboostMediationNetworking.makeQueueRequest(boolean, java.lang.String, int, java.lang.Integer, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ae, code lost:
    
        r0 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f8  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object makeRewardedCallbackRequest(@org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.Bid r22, @org.jetbrains.annotations.NotNull java.lang.String r23, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.RewardedCallbackData r24, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult<kotlin.Unit>> r25) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.ChartboostMediationNetworking.makeRewardedCallbackRequest(com.chartboost.heliumsdk.domain.Bid, java.lang.String, com.chartboost.heliumsdk.domain.RewardedCallbackData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @PublishedApi
    public final /* synthetic */ <T> Object safeApiCall(Function1<? super Continuation<? super Response<String>>, ? extends Object> function1, Continuation<? super ChartboostMediationNetworkingResult<? extends T>> continuation) {
        CoroutineDispatcher io2 = Dispatchers.getIO();
        Intrinsics.needClassReification();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(function1, null);
        InlineMarker.mark(0);
        Object objWithContext = BuildersKt.withContext(io2, anonymousClass2, continuation);
        InlineMarker.mark(1);
        return objWithContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0015  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object trackAdLoad(@org.jetbrains.annotations.NotNull java.lang.String r14, @org.jetbrains.annotations.NotNull java.lang.String r15, @org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.Nullable java.lang.String r17, @org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult<kotlin.Unit>> r19) {
        /*
            r13 = this;
            r0 = r19
            boolean r1 = r0 instanceof com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27901
            if (r1 == 0) goto L15
            r1 = r0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdLoad$1 r1 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27901) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdLoad$1 r1 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdLoad$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L57
            if (r3 == r5) goto L36
            if (r3 != r4) goto L2e
            kotlin.ResultKt.throwOnFailure(r0)
            return r0
        L2e:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L36:
            java.lang.Object r14 = r1.L$5
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r15 = r1.L$4
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r3 = r1.L$3
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r5 = r1.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r1.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r1.L$0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking r7 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking) r7
            kotlin.ResultKt.throwOnFailure(r0)
            r11 = r14
            r10 = r15
            r8 = r5
            r7 = r6
        L55:
            r9 = r3
            goto L7c
        L57:
            kotlin.ResultKt.throwOnFailure(r0)
            com.chartboost.heliumsdk.utils.Environment r0 = com.chartboost.heliumsdk.utils.Environment.INSTANCE
            r1.L$0 = r13
            r1.L$1 = r14
            r1.L$2 = r15
            r3 = r16
            r1.L$3 = r3
            r6 = r17
            r1.L$4 = r6
            r7 = r18
            r1.L$5 = r7
            r1.label = r5
            java.lang.Object r0 = r0.fetchAppSetId$Helium_release(r1)
            if (r0 != r2) goto L77
            goto L9e
        L77:
            r8 = r15
            r10 = r6
            r11 = r7
            r7 = r14
            goto L55
        L7c:
            r12 = r0
            java.lang.String r12 = (java.lang.String) r12
            kotlinx.coroutines.CoroutineDispatcher r14 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdLoad$$inlined$safeApiCall$1 r5 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdLoad$$inlined$safeApiCall$1
            r6 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r15 = 0
            r1.L$0 = r15
            r1.L$1 = r15
            r1.L$2 = r15
            r1.L$3 = r15
            r1.L$4 = r15
            r1.L$5 = r15
            r1.label = r4
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r5, r1)
            if (r14 != r2) goto L9f
        L9e:
            return r2
        L9f:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.ChartboostMediationNetworking.trackAdLoad(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object trackAdaptiveBannerSize(@org.jetbrains.annotations.Nullable java.lang.String r7, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.network.model.BannerSizeBody r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult<kotlin.Unit>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27911
            if (r0 == 0) goto L13
            r0 = r9
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdaptiveBannerSize$1 r0 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27911) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdaptiveBannerSize$1 r0 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdaptiveBannerSize$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            return r9
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$2
            r8 = r7
            com.chartboost.heliumsdk.network.model.BannerSizeBody r8 = (com.chartboost.heliumsdk.network.model.BannerSizeBody) r8
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking r2 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L45:
            kotlin.ResultKt.throwOnFailure(r9)
            com.chartboost.heliumsdk.utils.Environment r9 = com.chartboost.heliumsdk.utils.Environment.INSTANCE
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r9 = r9.fetchAppSetId$Helium_release(r0)
            if (r9 != r1) goto L59
            goto L73
        L59:
            java.lang.String r9 = (java.lang.String) r9
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdaptiveBannerSize$$inlined$safeApiCall$1 r4 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackAdaptiveBannerSize$$inlined$safeApiCall$1
            r5 = 0
            r4.<init>(r5, r7, r9, r8)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r7 != r1) goto L74
        L73:
            return r1
        L74:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.ChartboostMediationNetworking.trackAdaptiveBannerSize(java.lang.String, com.chartboost.heliumsdk.network.model.BannerSizeBody, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object trackChartboostImpression(@org.jetbrains.annotations.Nullable java.lang.String r7, @org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult<kotlin.Unit>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27921
            if (r0 == 0) goto L13
            r0 = r9
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackChartboostImpression$1 r0 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27921) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackChartboostImpression$1 r0 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackChartboostImpression$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            return r9
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$2
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking r2 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L45:
            kotlin.ResultKt.throwOnFailure(r9)
            com.chartboost.heliumsdk.utils.Environment r9 = com.chartboost.heliumsdk.utils.Environment.INSTANCE
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r9 = r9.fetchAppSetId$Helium_release(r0)
            if (r9 != r1) goto L59
            goto L73
        L59:
            java.lang.String r9 = (java.lang.String) r9
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackChartboostImpression$$inlined$safeApiCall$1 r4 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackChartboostImpression$$inlined$safeApiCall$1
            r5 = 0
            r4.<init>(r5, r7, r8, r9)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r7 != r1) goto L74
        L73:
            return r1
        L74:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.ChartboostMediationNetworking.trackChartboostImpression(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object trackClick(@org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult<kotlin.Unit>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27931
            if (r0 == 0) goto L13
            r0 = r9
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackClick$1 r0 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27931) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackClick$1 r0 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackClick$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            return r9
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$2
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking r2 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L45:
            kotlin.ResultKt.throwOnFailure(r9)
            com.chartboost.heliumsdk.utils.Environment r9 = com.chartboost.heliumsdk.utils.Environment.INSTANCE
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r9 = r9.fetchAppSetId$Helium_release(r0)
            if (r9 != r1) goto L59
            goto L73
        L59:
            java.lang.String r9 = (java.lang.String) r9
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackClick$$inlined$safeApiCall$1 r4 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackClick$$inlined$safeApiCall$1
            r5 = 0
            r4.<init>(r5, r7, r8, r9)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r7 != r1) goto L74
        L73:
            return r1
        L74:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.ChartboostMediationNetworking.trackClick(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0015  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object trackEvent(@org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.network.Endpoints.Sdk.Event r13, @org.jetbrains.annotations.Nullable java.lang.String r14, @org.jetbrains.annotations.Nullable java.lang.String r15, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.network.model.MetricsRequestBody r16, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult<kotlin.Unit>> r17) {
        /*
            r12 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27941
            if (r1 == 0) goto L15
            r1 = r0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackEvent$1 r1 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27941) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackEvent$1 r1 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackEvent$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L53
            if (r3 == r5) goto L36
            if (r3 != r4) goto L2e
            kotlin.ResultKt.throwOnFailure(r0)
            return r0
        L2e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L36:
            java.lang.Object r13 = r1.L$4
            com.chartboost.heliumsdk.network.model.MetricsRequestBody r13 = (com.chartboost.heliumsdk.network.model.MetricsRequestBody) r13
            java.lang.Object r14 = r1.L$3
            r15 = r14
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r14 = r1.L$2
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r3 = r1.L$1
            com.chartboost.heliumsdk.network.Endpoints$Sdk$Event r3 = (com.chartboost.heliumsdk.network.Endpoints.Sdk.Event) r3
            java.lang.Object r5 = r1.L$0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking r5 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking) r5
            kotlin.ResultKt.throwOnFailure(r0)
            r11 = r13
            r7 = r3
        L50:
            r8 = r14
            r10 = r15
            goto L70
        L53:
            kotlin.ResultKt.throwOnFailure(r0)
            com.chartboost.heliumsdk.utils.Environment r0 = com.chartboost.heliumsdk.utils.Environment.INSTANCE
            r1.L$0 = r12
            r1.L$1 = r13
            r1.L$2 = r14
            r1.L$3 = r15
            r3 = r16
            r1.L$4 = r3
            r1.label = r5
            java.lang.Object r0 = r0.fetchAppSetId$Helium_release(r1)
            if (r0 != r2) goto L6d
            goto L90
        L6d:
            r7 = r13
            r11 = r3
            goto L50
        L70:
            r9 = r0
            java.lang.String r9 = (java.lang.String) r9
            kotlinx.coroutines.CoroutineDispatcher r13 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackEvent$$inlined$safeApiCall$1 r5 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackEvent$$inlined$safeApiCall$1
            r6 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r14 = 0
            r1.L$0 = r14
            r1.L$1 = r14
            r1.L$2 = r14
            r1.L$3 = r14
            r1.L$4 = r14
            r1.label = r4
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r13, r5, r1)
            if (r13 != r2) goto L91
        L90:
            return r2
        L91:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.ChartboostMediationNetworking.trackEvent(com.chartboost.heliumsdk.network.Endpoints$Sdk$Event, java.lang.String, java.lang.String, com.chartboost.heliumsdk.network.model.MetricsRequestBody, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object trackPartnerImpression(@NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull Continuation<? super ChartboostMediationNetworkingResult<Unit>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ChartboostMediationNetworking$trackPartnerImpression$$inlined$safeApiCall$1(null, str2, str3, str), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object trackReward(@org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.network.model.ChartboostMediationNetworkingResult<kotlin.Unit>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27951
            if (r0 == 0) goto L13
            r0 = r9
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackReward$1 r0 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking.C27951) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackReward$1 r0 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackReward$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            return r9
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$2
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking r2 = (com.chartboost.heliumsdk.network.ChartboostMediationNetworking) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L45:
            kotlin.ResultKt.throwOnFailure(r9)
            com.chartboost.heliumsdk.utils.Environment r9 = com.chartboost.heliumsdk.utils.Environment.INSTANCE
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r9 = r9.fetchAppSetId$Helium_release(r0)
            if (r9 != r1) goto L59
            goto L73
        L59:
            java.lang.String r9 = (java.lang.String) r9
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackReward$$inlined$safeApiCall$1 r4 = new com.chartboost.heliumsdk.network.ChartboostMediationNetworking$trackReward$$inlined$safeApiCall$1
            r5 = 0
            r4.<init>(r5, r7, r8, r9)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r7 != r1) goto L74
        L73:
            return r1
        L74:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.ChartboostMediationNetworking.trackReward(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
