package com.chartboost.heliumsdk.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import androidx.core.content.ContextCompat;
import com.chartboost.heliumsdk.HeliumSdk;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.kuaishou.weapon.p0.g;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import j$.time.OffsetTime;
import j$.time.ZoneId;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001^B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010H\u001a\u0004\u0018\u00010IH\u0002J\n\u0010J\u001a\u0004\u0018\u00010KH\u0002J\u0013\u0010L\u001a\u00020\u0004H\u0080@ø\u0001\u0000¢\u0006\u0004\bM\u0010NJ\u0013\u0010O\u001a\u00020\tH\u0080@ø\u0001\u0000¢\u0006\u0004\bP\u0010NJ\b\u0010Q\u001a\u0004\u0018\u00010\u0004J\u0006\u0010R\u001a\u00020SJ\b\u0010T\u001a\u00020\u0004H\u0002J\u000e\u0010U\u001a\u00020S2\u0006\u0010V\u001a\u00020WJ\u0019\u0010X\u001a\u00020S2\u0006\u0010V\u001a\u00020WH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010YJ!\u0010Z\u001a\u0002H[\"\u0004\b\u0000\u0010[*\b\u0012\u0004\u0012\u0002H[0\\H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010]R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00048F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR$\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00048F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0011\u0010\u001a\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014R&\u0010\u001c\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t8F@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b \u0010\u0014R\u0011\u0010!\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0014R$\u0010#\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00048F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\rR$\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00048F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\rR&\u0010'\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t8F@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b(\u0010\u001eR\u0011\u0010)\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b*\u0010\rR\u0015\u0010+\u001a\u0004\u0018\u00010\u00048F¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\rR\u0011\u0010-\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b.\u0010\rR\u0014\u0010/\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\rR\u0011\u00101\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b2\u0010\rR\u0010\u00103\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R&\u00105\u001a\u0004\u0018\u0001042\b\u0010\u0015\u001a\u0004\u0018\u0001048F@BX\u0086\u000e¢\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107R\u001e\u00109\u001a\u0004\u0018\u00010\u00048@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\r\"\u0004\b;\u0010<R\u0012\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0004\n\u0002\u0010?R\u0011\u0010@\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bA\u0010\u0014R\u0013\u0010B\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\bC\u0010\rR\u0011\u0010D\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bE\u0010\rR\u0011\u0010F\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bG\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006_"}, d2 = {"Lcom/chartboost/heliumsdk/utils/Environment;", "", "()V", "HELIUM_ENV_SHARED_PREFS_KEY", "", "HELIUM_UA_IDENTIFIER_KEY", "TC_STRING", "_appSetId", "_appSetIdScope", "", "Ljava/lang/Integer;", "appBundle", "getAppBundle", "()Ljava/lang/String;", "appSetId", "getAppSetId", "appSetIdMutex", "Lkotlinx/coroutines/sync/Mutex;", "appSetIdScope", "getAppSetIdScope", "()I", "<set-?>", "appVersionName", "getAppVersionName", "carrierName", "getCarrierName", "connectionType", "getConnectionType", "deviceType", "getDeviceType", "()Ljava/lang/Integer;", "displayHeight", "getDisplayHeight", "displayWidth", "getDisplayWidth", "ifa", "getIfa", "language", "getLanguage", "lmt", "getLmt", "manufacturer", "getManufacturer", "mccmnc", "getMccmnc", "model", "getModel", "operatingSystem", "getOperatingSystem", "operatingSystemVersion", "getOperatingSystemVersion", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "", "pxRatio", "getPxRatio", "()Ljava/lang/Float;", "Ljava/lang/Float;", JsonStorageKeyNames.SESSION_ID_KEY, "getSessionId$Helium_release", "setSessionId$Helium_release", "(Ljava/lang/String;)V", "sessionStart", "", "Ljava/lang/Long;", "sessionTimeSeconds", "getSessionTimeSeconds", "tcString", "getTcString", "userAgent", "getUserAgent", "utcOffsetTime", "getUtcOffsetTime", "advertisingIdClient", "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;", "advertisingIdNonGooglePlay", "Lcom/chartboost/heliumsdk/utils/Environment$NonGooglePlayAdvertisingClient;", "fetchAppSetId", "fetchAppSetId$Helium_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAppSetIdScope", "fetchAppSetIdScope$Helium_release", "fetchSessionId", "fetchUserAgent", "", "generateSessionId", "startSession", "context", "Landroid/content/Context;", "updateAppSetIdAndScope", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "await", "T", "Lcom/google/android/gms/tasks/Task;", "(Lcom/google/android/gms/tasks/Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "NonGooglePlayAdvertisingClient", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnvironment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Environment.kt\ncom/chartboost/heliumsdk/utils/Environment\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,690:1\n49#2,4:691\n314#3,11:695\n1#4:706\n*S KotlinDebug\n*F\n+ 1 Environment.kt\ncom/chartboost/heliumsdk/utils/Environment\n*L\n456#1:691,4\n573#1:695,11\n*E\n"})
/* loaded from: classes4.dex */
public final class Environment {

    @NotNull
    private static final String HELIUM_ENV_SHARED_PREFS_KEY = "com.chartboost.helium";

    @NotNull
    private static final String HELIUM_UA_IDENTIFIER_KEY = "HELIUM_UA_IDENTIFIER";

    @NotNull
    private static final String TC_STRING = "IABTCF_TCString";

    @Nullable
    private static String _appSetId;

    @Nullable
    private static Integer _appSetIdScope;

    @Nullable
    private static String appVersionName;

    @Nullable
    private static String carrierName;

    @Nullable
    private static Integer deviceType;

    @Nullable
    private static String ifa;

    @Nullable
    private static String language;

    @Nullable
    private static Integer lmt;

    @Nullable
    private static final String mccmnc = null;

    @Nullable
    private static String packageName;

    @Nullable
    private static Float pxRatio;

    @Nullable
    private static String sessionId;

    @Nullable
    private static Long sessionStart;

    @NotNull
    public static final Environment INSTANCE = new Environment();

    @NotNull
    private static final String operatingSystem = "Android";

    @NotNull
    private static final Mutex appSetIdMutex = MutexKt.Mutex$default(false, 1, null);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/chartboost/heliumsdk/utils/Environment$NonGooglePlayAdvertisingClient;", "", "id", "", "lmt", "", "(Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getLmt", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class NonGooglePlayAdvertisingClient {

        @Nullable
        private final String id;
        private final int lmt;

        public NonGooglePlayAdvertisingClient(@Nullable String str, int i) {
            this.id = str;
            this.lmt = i;
        }

        public static /* synthetic */ NonGooglePlayAdvertisingClient copy$default(NonGooglePlayAdvertisingClient nonGooglePlayAdvertisingClient, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = nonGooglePlayAdvertisingClient.id;
            }
            if ((i2 & 2) != 0) {
                i = nonGooglePlayAdvertisingClient.lmt;
            }
            return nonGooglePlayAdvertisingClient.copy(str, i);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final int getLmt() {
            return this.lmt;
        }

        @NotNull
        public final NonGooglePlayAdvertisingClient copy(@Nullable String id, int lmt) {
            return new NonGooglePlayAdvertisingClient(id, lmt);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NonGooglePlayAdvertisingClient)) {
                return false;
            }
            NonGooglePlayAdvertisingClient nonGooglePlayAdvertisingClient = (NonGooglePlayAdvertisingClient) other;
            return Intrinsics.areEqual(this.id, nonGooglePlayAdvertisingClient.id) && this.lmt == nonGooglePlayAdvertisingClient.lmt;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        public final int getLmt() {
            return this.lmt;
        }

        public int hashCode() {
            String str = this.id;
            return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.lmt);
        }

        @NotNull
        public String toString() {
            return "NonGooglePlayAdvertisingClient(id=" + this.id + ", lmt=" + this.lmt + ')';
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.utils.Environment$fetchUserAgent$2", f = "Environment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.utils.Environment$fetchUserAgent$2 */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = HeliumSdk.INSTANCE.getContext();
            if (context != null) {
                WebView webView = new WebView(context);
                String userAgent = webView.getSettings().getUserAgentString();
                webView.destroy();
                if (userAgent != null) {
                    Intrinsics.checkNotNullExpressionValue(userAgent, "userAgent");
                    context.getSharedPreferences(Environment.HELIUM_UA_IDENTIFIER_KEY, 0).edit().putString(Environment.HELIUM_UA_IDENTIFIER_KEY, userAgent).apply();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.utils.Environment$startSession$1", f = "Environment.kt", i = {0, 1}, l = {696, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_DIRECT_URL_BASH}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nEnvironment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Environment.kt\ncom/chartboost/heliumsdk/utils/Environment$startSession$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,690:1\n107#2,10:691\n*S KotlinDebug\n*F\n+ 1 Environment.kt\ncom/chartboost/heliumsdk/utils/Environment$startSession$1\n*L\n492#1:691,10\n*E\n"})
    /* renamed from: com.chartboost.heliumsdk.utils.Environment$startSession$1 */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Mutex mutex;
            Context context;
            Mutex mutex2;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = Environment.appSetIdMutex;
                    context = this.$context;
                    this.L$0 = mutex;
                    this.L$1 = context;
                    this.label = 1;
                    if (mutex.lock(null, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                context = (Context) this.L$1;
                Mutex mutex3 = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                Environment environment = Environment.INSTANCE;
                this.L$0 = mutex;
                this.L$1 = null;
                this.label = 2;
                if (environment.updateAppSetIdAndScope(context, this) != coroutine_suspended) {
                    mutex2 = mutex;
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                mutex2 = mutex;
                th = th3;
                mutex2.unlock(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.utils.Environment$updateAppSetIdAndScope$2", f = "Environment.kt", i = {}, l = {562}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.utils.Environment$updateAppSetIdAndScope$2 */
    public static final class C27972 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27972(Context context, Continuation<? super C27972> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C27972(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Environment environment = Environment.INSTANCE;
                    Task<AppSetIdInfo> appSetIdInfo = AppSet.getClient(this.$context.getApplicationContext()).getAppSetIdInfo();
                    Intrinsics.checkNotNullExpressionValue(appSetIdInfo, "getClient(context.applicationContext).appSetIdInfo");
                    this.label = 1;
                    obj = environment.await(appSetIdInfo, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                AppSetIdInfo appSetIdInfo2 = (AppSetIdInfo) obj;
                Environment environment2 = Environment.INSTANCE;
                Environment._appSetIdScope = Boxing.boxInt(appSetIdInfo2.getScope());
                Environment._appSetId = appSetIdInfo2.getId();
            } catch (Exception e) {
                LogController.INSTANCE.e("Exception raised while retrieving AppSet ID: " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C27972) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private Environment() {
    }

    private final AdvertisingIdClient.Info advertisingIdClient() {
        Context context = HeliumSdk.INSTANCE.getContext();
        if (context == null) {
            return null;
        }
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(context.getApplicationContext());
        } catch (Exception e) {
            LogController.INSTANCE.e("Exception raised while retrieving adInfo: " + e.getMessage());
            return null;
        }
    }

    private final NonGooglePlayAdvertisingClient advertisingIdNonGooglePlay() throws Settings.SettingNotFoundException {
        ContentResolver contentResolver;
        try {
            Context context = HeliumSdk.INSTANCE.getContext();
            if (context != null && (contentResolver = context.getContentResolver()) != null) {
                Intrinsics.checkNotNullExpressionValue(contentResolver, "contentResolver");
                try {
                    int i = Settings.Secure.getInt(contentResolver, "limit_ad_tracking");
                    String string = Settings.Secure.getString(contentResolver, "advertising_id");
                    if (string != null) {
                        Intrinsics.checkNotNullExpressionValue(string, "getString(it, \"advertising_id\")");
                        return new NonGooglePlayAdvertisingClient(string, i);
                    }
                } catch (Settings.SettingNotFoundException e) {
                    LogController.INSTANCE.e("Exception raised while retrieving lmt " + e.getMessage());
                    return null;
                }
            }
        } catch (RuntimeException e2) {
            LogController.INSTANCE.e("Exception raised while retrieving ad information: " + e2.getMessage());
        }
        return null;
    }

    public final <T> Object await(Task<T> task, Continuation<? super T> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final Function1<T, Unit> function1 = new Function1<T, Unit>() { // from class: com.chartboost.heliumsdk.utils.Environment$await$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2((Environment$await$2$1<T>) obj);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(T t) {
                Environment.await$lambda$30$resumeOnce(cancellableContinuationImpl, Result.m14000constructorimpl(t));
            }
        };
        task.addOnSuccessListener(new OnSuccessListener(function1) { // from class: com.chartboost.heliumsdk.utils.Environment$sam$com_google_android_gms_tasks_OnSuccessListener$0
            private final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.function = function1;
            }

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final /* synthetic */ void onSuccess(Object obj) {
                this.function.invoke(obj);
            }
        });
        task.addOnFailureListener(new OnFailureListener() { // from class: com.chartboost.heliumsdk.utils.Environment$await$2$2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(@NotNull Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                CancellableContinuation<T> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                Environment.await$lambda$30$resumeOnce(cancellableContinuation, Result.m14000constructorimpl(ResultKt.createFailure(exception)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final <T> void await$lambda$30$resumeOnce(CancellableContinuation<? super T> cancellableContinuation, Object obj) {
        if (cancellableContinuation.isActive()) {
            if (Result.m14007isSuccessimpl(obj)) {
                cancellableContinuation.resumeWith(Result.m14000constructorimpl(obj));
            }
            Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(obj);
            if (thM14003exceptionOrNullimpl != null) {
                cancellableContinuation.resumeWith(Result.m14000constructorimpl(ResultKt.createFailure(thM14003exceptionOrNullimpl)));
            }
        }
    }

    private final String generateSessionId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        return string;
    }

    public final Object updateAppSetIdAndScope(Context context, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C27972(context, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object fetchAppSetId$Helium_release(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.chartboost.heliumsdk.utils.Environment$fetchAppSetId$1
            if (r0 == 0) goto L13
            r0 = r6
            com.chartboost.heliumsdk.utils.Environment$fetchAppSetId$1 r0 = (com.chartboost.heliumsdk.utils.Environment$fetchAppSetId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.heliumsdk.utils.Environment$fetchAppSetId$1 r0 = new com.chartboost.heliumsdk.utils.Environment$fetchAppSetId$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.String r6 = com.chartboost.heliumsdk.utils.Environment._appSetId
            if (r6 != 0) goto L4b
            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.heliumsdk.utils.Environment$fetchAppSetId$2 r2 = new com.chartboost.heliumsdk.utils.Environment$fetchAppSetId$2
            r4 = 0
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            java.lang.String r6 = com.chartboost.heliumsdk.utils.Environment._appSetId
            if (r6 != 0) goto L51
            java.lang.String r6 = ""
        L51:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.utils.Environment.fetchAppSetId$Helium_release(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object fetchAppSetIdScope$Helium_release(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Integer> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.chartboost.heliumsdk.utils.Environment$fetchAppSetIdScope$1
            if (r0 == 0) goto L13
            r0 = r6
            com.chartboost.heliumsdk.utils.Environment$fetchAppSetIdScope$1 r0 = (com.chartboost.heliumsdk.utils.Environment$fetchAppSetIdScope$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.heliumsdk.utils.Environment$fetchAppSetIdScope$1 r0 = new com.chartboost.heliumsdk.utils.Environment$fetchAppSetIdScope$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Integer r6 = com.chartboost.heliumsdk.utils.Environment._appSetIdScope
            if (r6 != 0) goto L4b
            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.heliumsdk.utils.Environment$fetchAppSetIdScope$2 r2 = new com.chartboost.heliumsdk.utils.Environment$fetchAppSetIdScope$2
            r4 = 0
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            java.lang.Integer r6 = com.chartboost.heliumsdk.utils.Environment._appSetIdScope
            if (r6 == 0) goto L54
            int r6 = r6.intValue()
            goto L55
        L54:
            r6 = 0
        L55:
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.utils.Environment.fetchAppSetIdScope$Helium_release(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final String fetchSessionId() {
        if (getSessionId$Helium_release() == null) {
            sessionId = generateSessionId();
        }
        return getSessionId$Helium_release();
    }

    public final void fetchUserAgent() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), new Environment$fetchUserAgent$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE), null, new AnonymousClass2(null), 2, null);
    }

    @Nullable
    public final String getAppBundle() {
        Context context = HeliumSdk.INSTANCE.getContext();
        if (context != null) {
            packageName = context.getPackageName();
        }
        return packageName;
    }

    @NotNull
    public final String getAppSetId() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new Environment$appSetId$1(null), 3, null);
        String str = _appSetId;
        return str == null ? "" : str;
    }

    public final int getAppSetIdScope() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new Environment$appSetIdScope$1(null), 3, null);
        Integer num = _appSetIdScope;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Nullable
    public final String getAppVersionName() {
        Context context = HeliumSdk.INSTANCE.getContext();
        if (context != null) {
            try {
                PackageManager packageManager = context.getApplicationContext().getPackageManager();
                String packageName2 = context.getPackageName();
                if (packageManager != null && packageName2 != null) {
                    PackageInfo packageInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(packageName2, PackageManager.PackageInfoFlags.of(0L)) : packageManager.getPackageInfo(packageName2, 0);
                    if (packageInfo != null) {
                        Intrinsics.checkNotNullExpressionValue(packageInfo, "packageInfo");
                        appVersionName = packageInfo.versionName;
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                LogController.INSTANCE.e("Exception raised while retrieving appVersionName: " + e.getMessage());
            }
        }
        return appVersionName;
    }

    @Nullable
    public final String getCarrierName() {
        String networkOperatorName;
        Context context = HeliumSdk.INSTANCE.getContext();
        if (context != null) {
            Object systemService = context.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager != null && (networkOperatorName = telephonyManager.getNetworkOperatorName()) != null) {
                Intrinsics.checkNotNullExpressionValue(networkOperatorName, "networkOperatorName");
                carrierName = networkOperatorName;
            }
        }
        return carrierName;
    }

    public final int getConnectionType() {
        ConnectivityManager connectivityManager;
        HeliumSdk.Companion companion = HeliumSdk.INSTANCE;
        Context context = companion.getContext();
        if (context != null && (connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService(ConnectivityManager.class)) != null) {
            Intrinsics.checkNotNullExpressionValue(connectivityManager, "connectivityManager");
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                if (networkCapabilities.hasTransport(3)) {
                    return 1;
                }
                if (networkCapabilities.hasTransport(1)) {
                    return 2;
                }
            }
        }
        Context context2 = companion.getContext();
        int dataNetworkType = 0;
        if (context2 != null && ContextCompat.checkSelfPermission(context2, g.c) == 0) {
            Object systemService = context2.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager != null) {
                dataNetworkType = telephonyManager.getDataNetworkType();
            }
        }
        switch (dataNetworkType) {
            case 0:
                return 3;
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return 4;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return 5;
            case 13:
                return 6;
            case 18:
                return 2;
            case 19:
            default:
                return 3;
            case 20:
                return 7;
        }
    }

    @Nullable
    public final Integer getDeviceType() {
        Resources resources;
        Context context = HeliumSdk.INSTANCE.getContext();
        if (context != null && (resources = context.getResources()) != null) {
            Intrinsics.checkNotNullExpressionValue(resources, "resources");
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            float f = displayMetrics.heightPixels / displayMetrics.ydpi;
            float f2 = displayMetrics.widthPixels / displayMetrics.xdpi;
            deviceType = Math.sqrt((double) ((f2 * f2) + (f * f))) >= 6.5d ? 5 : 4;
        }
        return deviceType;
    }

    public final int getDisplayHeight() {
        Resources resources;
        Context context = HeliumSdk.INSTANCE.getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return 0;
        }
        Intrinsics.checkNotNullExpressionValue(resources, "resources");
        return resources.getDisplayMetrics().heightPixels;
    }

    public final int getDisplayWidth() {
        Resources resources;
        Context context = HeliumSdk.INSTANCE.getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return 0;
        }
        Intrinsics.checkNotNullExpressionValue(resources, "resources");
        return resources.getDisplayMetrics().widthPixels;
    }

    @Nullable
    public final String getIfa() throws Settings.SettingNotFoundException {
        AdvertisingIdClient.Info infoAdvertisingIdClient = advertisingIdClient();
        if (infoAdvertisingIdClient != null) {
            return infoAdvertisingIdClient.getId();
        }
        NonGooglePlayAdvertisingClient nonGooglePlayAdvertisingClientAdvertisingIdNonGooglePlay = advertisingIdNonGooglePlay();
        if (nonGooglePlayAdvertisingClientAdvertisingIdNonGooglePlay != null) {
            return nonGooglePlayAdvertisingClientAdvertisingIdNonGooglePlay.getId();
        }
        return null;
    }

    @Nullable
    public final String getLanguage() {
        return Locale.getDefault().getLanguage();
    }

    @Nullable
    public final Integer getLmt() throws Settings.SettingNotFoundException {
        AdvertisingIdClient.Info infoAdvertisingIdClient = advertisingIdClient();
        if (infoAdvertisingIdClient != null) {
            return infoAdvertisingIdClient.isLimitAdTrackingEnabled() ? 1 : 0;
        }
        NonGooglePlayAdvertisingClient nonGooglePlayAdvertisingClientAdvertisingIdNonGooglePlay = advertisingIdNonGooglePlay();
        if (nonGooglePlayAdvertisingClientAdvertisingIdNonGooglePlay != null) {
            return Integer.valueOf(nonGooglePlayAdvertisingClientAdvertisingIdNonGooglePlay.getLmt());
        }
        return null;
    }

    @NotNull
    public final String getManufacturer() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        return MANUFACTURER;
    }

    @Nullable
    public final String getMccmnc() {
        Context context = HeliumSdk.INSTANCE.getContext();
        if (context != null && ContextCompat.checkSelfPermission(context, g.c) == 0) {
            Object systemService = context.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager != null && telephonyManager.getSimState() == 5) {
                String netOp = telephonyManager.getSimOperator();
                if (netOp == null) {
                    return null;
                }
                Intrinsics.checkNotNullExpressionValue(netOp, "netOp");
                return new StringBuffer(netOp).insert(3, "-").toString();
            }
        }
        return mccmnc;
    }

    @NotNull
    public final String getModel() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        return MODEL;
    }

    @NotNull
    public final String getOperatingSystem() {
        return operatingSystem;
    }

    @NotNull
    public final String getOperatingSystemVersion() {
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        return RELEASE;
    }

    @Nullable
    public final Float getPxRatio() {
        Context context = HeliumSdk.INSTANCE.getContext();
        if (context != null) {
            pxRatio = Float.valueOf(context.getResources().getDisplayMetrics().density);
        }
        return pxRatio;
    }

    @Nullable
    public final String getSessionId$Helium_release() {
        if (sessionId == null) {
            sessionId = generateSessionId();
        }
        return sessionId;
    }

    public final int getSessionTimeSeconds() {
        Long l = sessionStart;
        if (l == null) {
            return 0;
        }
        return (int) ((SystemClock.uptimeMillis() / 1000) - l.longValue());
    }

    @Nullable
    public final String getTcString() {
        Context context = HeliumSdk.INSTANCE.getContext();
        if (context == null) {
            LogController.INSTANCE.w("null TC String because context is null");
            return null;
        }
        return context.getSharedPreferences(context.getPackageName() + "_preferences", 0).getString("IABTCF_TCString", null);
    }

    @NotNull
    public final String getUserAgent() {
        String string;
        Context context = HeliumSdk.INSTANCE.getContext();
        return (context == null || (string = context.getSharedPreferences(HELIUM_UA_IDENTIFIER_KEY, 0).getString(HELIUM_UA_IDENTIFIER_KEY, "")) == null) ? "" : string;
    }

    public final int getUtcOffsetTime() {
        if (Build.VERSION.SDK_INT >= 26) {
            return OffsetTime.now(ZoneId.systemDefault()).getOffset().getTotalSeconds() / 60;
        }
        Calendar calendar = Calendar.getInstance(Locale.getDefault());
        return (calendar.get(15) + calendar.get(16)) / 60000;
    }

    public final void setSessionId$Helium_release(@Nullable String str) {
        sessionId = str;
    }

    public final void startSession(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (getSessionId$Helium_release() == null) {
            sessionId = generateSessionId();
        }
        if (sessionStart == null) {
            sessionStart = Long.valueOf(SystemClock.uptimeMillis() / 1000);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(context, null), 3, null);
    }
}
