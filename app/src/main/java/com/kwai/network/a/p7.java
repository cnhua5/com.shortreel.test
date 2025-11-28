package com.kwai.network.a;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class p7 implements Runnable {
    public final /* synthetic */ Context a;

    public p7(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nd.a("AdSafeModeManager", "time up release flag.");
        Context context = this.a;
        if (q7.b) {
            return;
        }
        q7.b = true;
        nd.a("AdSafeModeManager", "onAppStartSuccess");
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("safe_mode_sp", 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("safe_mode_safe_flg", false);
            editorEdit.commit();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("safe_mode_sp", 0);
        if (sharedPreferences2 != null) {
            SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
            editorEdit2.putInt("safe_mode_crash_count", 0);
            editorEdit2.commit();
        }
    }
}
