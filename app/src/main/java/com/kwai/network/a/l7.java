package com.kwai.network.a;

import com.kwai.network.library.base.constants.CleanablePaths;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class l7 {

    @NotNull
    public static final l7 a = new l7();

    public final boolean a() {
        try {
            return o8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG, "net_sp_key_sig_config", false);
        } catch (Exception e) {
            nd.b("NetSignStore", "readSigConfig error", e);
            return false;
        }
    }
}
