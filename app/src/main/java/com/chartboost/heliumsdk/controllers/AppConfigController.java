package com.chartboost.heliumsdk.controllers;

import android.content.Context;
import android.content.SharedPreferences;
import com.chartboost.heliumsdk.domain.AppConfig;
import com.chartboost.heliumsdk.domain.AppConfigStorage;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.utils.LogController;
import com.thinkup.expressad.foundation.o0.on;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010H\u0002J\u0011\u0010\u0011\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0014H\u0002J\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lcom/chartboost/heliumsdk/controllers/AppConfigController;", "", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "value", "", "initHash", "setInitHash", "(Ljava/lang/String;)V", "failServerConfig", "", "error", "Lcom/chartboost/heliumsdk/domain/ChartboostMediationError;", on.mo, "Ljava/lang/Exception;", "Lkotlin/Exception;", "get", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalConfig", "Lcom/chartboost/heliumsdk/domain/AppConfig;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getServerConfig", "", "(Landroid/content/SharedPreferences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processConfig", "appConfig", "processServerConfig", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AppConfigController {

    @NotNull
    private static final String HELIUM_CONFIG_IDENTIFIER = "HELIUM_CONFIG_IDENTIFIER";

    @NotNull
    private static final String INIT_HASH_KEY = "INIT_HASH";

    @NotNull
    private final Context appContext;

    @NotNull
    private String initHash;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.AppConfigController", f = "AppConfigController.kt", i = {0, 0}, l = {76}, m = "get", n = {"this", "localConfig"}, s = {"L$0", "L$1"})
    /* renamed from: com.chartboost.heliumsdk.controllers.AppConfigController$get$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return AppConfigController.this.get(this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.AppConfigController$getServerConfig$2", f = "AppConfigController.kt", i = {}, l = {114, 118}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.controllers.AppConfigController$getServerConfig$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ SharedPreferences $sharedPreferences;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SharedPreferences sharedPreferences, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$sharedPreferences = sharedPreferences;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AppConfigController.this.new AnonymousClass2(this.$sharedPreferences, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
        
            if (r14 == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 258
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.AppConfigController.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AppConfigController(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        String string = appContext.getSharedPreferences(HELIUM_CONFIG_IDENTIFIER, 0).getString(INIT_HASH_KEY, "");
        this.initHash = string != null ? string : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failServerConfig(ChartboostMediationError error, Exception exception) {
        String message;
        if (error != ChartboostMediationError.CM_INITIALIZATION_FAILURE_INTERNAL_ERROR) {
            LogController.INSTANCE.d("Failed to retrieve config from server with error: " + error + ". This is normal when no updates to the config are necessary.");
            return;
        }
        LogController logController = LogController.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("Failed to parse retrieved config with error: ");
        sb.append(error);
        sb.append(" due to ");
        if (exception == null || (message = exception.getMessage()) == null) {
            message = "<no message provided>";
        }
        sb.append(message);
        logController.d(sb.toString());
    }

    public static /* synthetic */ void failServerConfig$default(AppConfigController appConfigController, ChartboostMediationError chartboostMediationError, Exception exc, int i, Object obj) {
        if ((i & 2) != 0) {
            exc = null;
        }
        appConfigController.failServerConfig(chartboostMediationError, exc);
    }

    private final AppConfig getLocalConfig(SharedPreferences sharedPreferences) {
        AppConfig appConfigFromJsonString;
        try {
            String string = sharedPreferences.getString(HELIUM_CONFIG_IDENTIFIER, null);
            if (string != null && (appConfigFromJsonString = AppConfig.INSTANCE.fromJsonString(string)) != null) {
                return appConfigFromJsonString;
            }
            AppConfigStorage.INSTANCE.setValidCachedConfigExists(false);
            return new AppConfig((String) null, (Set) null, 0, 0, 0L, (EnumSet) null, 0, 0, 0, 0, 0, 0L, false, 0, 0, 0L, 0, (JsonObject) null, (List) null, (String) null, 0, 0L, 0, 8388607, (DefaultConstructorMarker) null);
        } catch (SerializationException e) {
            LogController.INSTANCE.e("Exception raised parsing local config: " + e.getMessage());
            setInitHash("");
            AppConfigStorage.INSTANCE.setValidCachedConfigExists(false);
            return new AppConfig((String) null, (Set) null, 0, 0, 0L, (EnumSet) null, 0, 0, 0, 0, 0, 0L, false, 0, 0, 0L, 0, (JsonObject) null, (List) null, (String) null, 0, 0L, 0, 8388607, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getServerConfig(SharedPreferences sharedPreferences, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(sharedPreferences, null), continuation);
    }

    private final void processConfig(AppConfig appConfig) {
        AppConfigStorage appConfigStorage = AppConfigStorage.INSTANCE;
        appConfigStorage.updateFields(appConfig);
        if (appConfigStorage.getParsingError() != null) {
            setInitHash("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processServerConfig(SharedPreferences sharedPreferences, AppConfig appConfig) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(HELIUM_CONFIG_IDENTIFIER, appConfig.toJsonString());
        editorEdit.apply();
        processConfig(appConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInitHash(String str) {
        this.initHash = str;
        this.appContext.getSharedPreferences(HELIUM_CONFIG_IDENTIFIER, 0).edit().putString(INIT_HASH_KEY, str).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object get(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.chartboost.heliumsdk.controllers.AppConfigController.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.chartboost.heliumsdk.controllers.AppConfigController$get$1 r0 = (com.chartboost.heliumsdk.controllers.AppConfigController.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.heliumsdk.controllers.AppConfigController$get$1 r0 = new com.chartboost.heliumsdk.controllers.AppConfigController$get$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r1 = r0.L$1
            com.chartboost.heliumsdk.domain.AppConfig r1 = (com.chartboost.heliumsdk.domain.AppConfig) r1
            java.lang.Object r0 = r0.L$0
            com.chartboost.heliumsdk.controllers.AppConfigController r0 = (com.chartboost.heliumsdk.controllers.AppConfigController) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6e
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            android.content.Context r6 = r5.appContext
            java.lang.String r2 = "HELIUM_CONFIG_IDENTIFIER"
            r4 = 0
            android.content.SharedPreferences r6 = r6.getSharedPreferences(r2, r4)
            java.lang.String r2 = "sharedPreferences"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
            com.chartboost.heliumsdk.domain.AppConfig r2 = r5.getLocalConfig(r6)
            boolean r4 = r2.hasMinimumAdapters()
            if (r4 == 0) goto L5a
            boolean r4 = r2.hasMinimumCredentials()
            if (r4 != 0) goto L5f
        L5a:
            java.lang.String r4 = ""
            r5.setInitHash(r4)
        L5f:
            r0.L$0 = r5
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r6 = r5.getServerConfig(r6, r0)
            if (r6 != r1) goto L6c
            return r1
        L6c:
            r0 = r5
            r1 = r2
        L6e:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L79
            r0.processConfig(r1)
        L79:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.AppConfigController.get(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
