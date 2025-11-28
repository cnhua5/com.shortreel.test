package com.kwai.network.a;

import android.content.SharedPreferences;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.library.base.constants.CleanablePaths;

/* loaded from: classes6.dex */
public final class k7 implements Runnable {
    public final /* synthetic */ boolean a;

    public k7(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences sharedPreferencesA;
        try {
            boolean z = this.a;
            if (ServiceManager.getContext() == null || (sharedPreferencesA = t8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG)) == null) {
                return;
            }
            sharedPreferencesA.edit().putBoolean("net_sp_key_sig_config", z).apply();
        } catch (Exception e) {
            nd.b("NetSignStore", "setSigConfig error", e);
        }
    }
}
