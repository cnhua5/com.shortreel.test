package com.kwai.network.a;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class q7 {
    public static boolean a;
    public static boolean b;

    @NotNull
    public static final q7 c = new q7();

    @JvmStatic
    public static final void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        nd.a("AdSafeModeManager", "recoverNormalMode");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("safe_mode_sp", 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("safe_mode_crash_count", 0);
            editorEdit.commit();
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context, @NotNull s7 enterSafeModeListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterSafeModeListener, "enterSafeModeListener");
        if (a) {
            return;
        }
        a = true;
        nd.a("AdSafeModeManager", "startSafeModeMonitor");
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("safe_mode_sp", 0);
        if (sharedPreferences != null ? sharedPreferences.getBoolean("safe_mode_safe_flg", false) : false) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("safe_mode_sp", 0);
            int i = sharedPreferences2 != null ? sharedPreferences2.getInt("safe_mode_crash_count", 0) : 0;
            StringBuilder sb = new StringBuilder();
            sb.append("find safe flag.crashCount:");
            int i2 = i + 1;
            sb.append(i2);
            nd.a("AdSafeModeManager", sb.toString());
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("safe_mode_sp", 0);
            if (sharedPreferences3 != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences3.edit();
                editorEdit.putInt("safe_mode_crash_count", i2);
                editorEdit.commit();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences4 = context.getSharedPreferences("safe_mode_sp", 0);
            if (sharedPreferences4 != null) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences4.edit();
                editorEdit2.putBoolean("safe_mode_safe_flg", false);
                editorEdit2.commit();
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences5 = context.getSharedPreferences("safe_mode_sp", 0);
        int i3 = sharedPreferences5 != null ? sharedPreferences5.getInt("safe_mode_crash_count", 0) : 0;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("needEnterSafeMode,crashCount:");
        sb2.append(i3);
        sb2.append(" ,");
        sb2.append("safeModeState:");
        sb2.append(i3 >= 2);
        nd.a("AdSafeModeManager", sb2.toString());
        if (i3 >= 2) {
            nd.a("AdSafeModeManager", "onEnterSafeMode");
            enterSafeModeListener.a();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences6 = context.getSharedPreferences("safe_mode_sp", 0);
        if (sharedPreferences6 != null) {
            SharedPreferences.Editor editorEdit3 = sharedPreferences6.edit();
            editorEdit3.putBoolean("safe_mode_safe_flg", true);
            editorEdit3.commit();
        }
        nd.a("AdSafeModeManager", "startCounting");
        new Handler(Looper.getMainLooper()).postDelayed(new p7(context), 10000L);
        nd.a("AdSafeModeManager", "startAppBackGroundMonitor");
        Context applicationContext = context;
        while (applicationContext != null && !(applicationContext instanceof Application)) {
            applicationContext = applicationContext.getApplicationContext();
        }
        Application application = (Application) applicationContext;
        if (application != null) {
            new Handler(Looper.getMainLooper()).post(new o7(application, context));
        }
    }
}
