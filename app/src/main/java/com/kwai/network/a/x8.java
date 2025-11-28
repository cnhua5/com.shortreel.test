package com.kwai.network.a;

import android.content.SharedPreferences;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.library.base.constants.CleanablePaths;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class x8 {
    public static boolean a;
    public static int b;

    @NotNull
    public static final x8 c = new x8();

    public final void a(String str) {
        try {
            o8.b(CleanablePaths.SharedPreferencePath.SP_CONFIG, str, "");
            o8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG, "time_" + str, 0L);
            nd.a("UnCatchCrashMonitor", "clearCrashData key:" + str + " :Count:" + b);
        } catch (Exception e) {
            nd.b("UnCatchCrashMonitor", "clearCrashData key:" + str + " error", e);
        }
    }

    public final void b(@Nullable String str) {
        nd.a("UnCatchCrashMonitor", "logCrashEnd key:" + str + " :Count:" + b);
        if (str == null || str.length() == 0) {
            return;
        }
        if (!a) {
            nd.a("UnCatchCrashMonitor", "logCrashStart: not init");
            return;
        }
        int i = b;
        if (i <= 0) {
            a(str);
        } else {
            b = i - 1;
        }
    }

    public final Pair<Long, String> c(String str) {
        SharedPreferences sharedPreferencesA;
        try {
            String message = o8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG, str, "");
            long j = (ServiceManager.getContext() == null || (sharedPreferencesA = t8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG)) == null) ? 0L : sharedPreferencesA.getLong("time_" + str, 0L);
            nd.a("UnCatchCrashMonitor", "readCrashData key:" + str + ",time:" + j + ",message:" + message);
            Intrinsics.checkNotNullExpressionValue(message, "message");
            if (message.length() <= 0 || j <= 0) {
                return null;
            }
            return new Pair<>(Long.valueOf(j), message);
        } catch (Exception e) {
            nd.b("UnCatchCrashMonitor", "readCrashData error", e);
            return null;
        }
    }

    public final void a(@NotNull String monitorKey, @NotNull Function1<? super Pair<Long, String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        nd.a("UnCatchCrashMonitor", "initAndReportCacheData:" + monitorKey);
        if (a) {
            nd.a("UnCatchCrashMonitor", "initAndReportCacheData: already inited");
            return;
        }
        a = true;
        try {
            Pair<Long, String> pairC = c(monitorKey);
            if (pairC != null) {
                try {
                    o8.b(CleanablePaths.SharedPreferencePath.SP_CONFIG, monitorKey, "");
                    o8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG, "time_" + monitorKey, 0L);
                    nd.a("UnCatchCrashMonitor", "clearCrashData key:" + monitorKey + " :Count:" + b);
                } catch (Exception e) {
                    nd.b("UnCatchCrashMonitor", "clearCrashData key:" + monitorKey + " error", e);
                }
                callback.invoke(pairC);
            }
        } catch (Exception e2) {
            nd.c(e2);
        }
    }
}
