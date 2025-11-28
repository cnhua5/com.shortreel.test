package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.sdk.api.KwaiAdLoaderManager;
import p067OOO0OOO0.C1084oOooooOooo;
import p088OOoOOOoO.C1123oOooooOooo;
import p269oOOooOOo.oOooOoOooO;
import p287oOoooOoo.oOoOoOoO;

/* loaded from: classes6.dex */
public class tx implements KwaiAdLoaderManager {
    public final boolean a(@NonNull g0 g0Var, @NonNull j0 j0Var) {
        boolean zA = g0Var.a(j0Var, true);
        nd.a("KwaiAdLoaderManagerImpl", "Service：" + j0Var.a() + " :" + zA);
        return zA;
    }

    @Override // com.kwai.network.sdk.api.KwaiAdLoaderManager
    @NonNull
    public oOoOoOoO buildInterstitialAdLoader(@NonNull C1084oOooooOooo c1084oOooooOooo) {
        oOooOoOooO oooooooooo = (oOooOoOooO) ServiceManager.get(oOooOoOooO.class);
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        if (oooooooooo != null && g0Var != null) {
            if (a(g0Var, v5.SWITCH_ENABLE_FEATURE_INTERSTITIAL)) {
                nd.d("Interstitial", "get interstitial loader.");
                return oooooooooo.createKwaiAdLoaderInstance(c1084oOooooOooo);
            }
            nd.d("Interstitial", "interstitial not available.");
            return new sx(c1084oOooooOooo, p272oOOoOO.oOoOoOoO.FEATURE_DISABLE);
        }
        nd.d("Interstitial", "Please initialize SDK.");
        nd.a("KwaiAdLoaderManagerImpl", "interstitialAdService:" + oooooooooo + "switchService:" + g0Var);
        return new sx(c1084oOooooOooo, p272oOOoOO.oOoOoOoO.FEATURE_INIT_ERROR);
    }

    @Override // com.kwai.network.sdk.api.KwaiAdLoaderManager
    @NonNull
    public oOoOoOoO buildRewardAdLoader(@NonNull C1123oOooooOooo c1123oOooooOooo) {
        p111Oo0OOo0O.oOooOoOooO oooooooooo = (p111Oo0OOo0O.oOooOoOooO) ServiceManager.get(p111Oo0OOo0O.oOooOoOooO.class);
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        if (oooooooooo != null && g0Var != null) {
            if (a(g0Var, v5.SWITCH_ENABLE_FEATURE_REWARD)) {
                nd.d("Reward", "get reward loader.");
                return oooooooooo.createKwaiAdLoaderInstance(c1123oOooooOooo);
            }
            nd.d("Reward", "reward not available.");
            return new sx(c1123oOooooOooo, p272oOOoOO.oOoOoOoO.FEATURE_DISABLE);
        }
        nd.d("Reward", "Please initialize SDK.");
        nd.a("KwaiAdLoaderManagerImpl", "rewardAdService:" + oooooooooo + "switchService:" + g0Var);
        return new sx(c1123oOooooOooo, p272oOOoOO.oOoOoOoO.FEATURE_INIT_ERROR);
    }
}
