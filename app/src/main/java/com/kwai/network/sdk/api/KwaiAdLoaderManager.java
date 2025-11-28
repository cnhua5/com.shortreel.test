package com.kwai.network.sdk.api;

import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.kwai.network.sdk.annotations.KwaiAdSdkApi;
import p067OOO0OOO0.C1084oOooooOooo;
import p088OOoOOOoO.C1123oOooooOooo;
import p287oOoooOoo.oOoOoOoO;

@Keep
@KwaiAdSdkApi
/* loaded from: classes6.dex */
public interface KwaiAdLoaderManager {
    @NonNull
    @Keep
    @KwaiAdSdkApi
    @MainThread
    oOoOoOoO buildInterstitialAdLoader(@NonNull C1084oOooooOooo c1084oOooooOooo);

    @NonNull
    @Keep
    @KwaiAdSdkApi
    @MainThread
    oOoOoOoO buildRewardAdLoader(@NonNull C1123oOooooOooo c1123oOooooOooo);
}
