package com.shortreel.drama.work.cg;

import androidx.annotation.Keep;
import com.shortreel.drama.work.mainP.TabModel;
import java.util.HashMap;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes6.dex */
public class ConfigsAppModel {
    public int adjustAd;
    public float adratio;
    public boolean checkVpn;
    public String coldSplashAd;
    public boolean configHasComplete;
    public int delayConfigTime;
    public HashMap<String, String> eventTokenMap;
    public boolean firstOpenSplash;
    public String hotSplashAd;
    public String intstAsReward;
    public double intstRate;
    public String mInterstitialAd;
    public String mRewardAd;
    public int retryGetConfig;
    public String secondSplashCode;
    public int splashIntervalTime;
    public List<TabModel> tabsV2;

    public String toString() {
        return "ConfigsAppModel{coldSplashAd=" + this.coldSplashAd + ", hotSplashAd=" + this.hotSplashAd + ", firstOpenSplash=" + this.firstOpenSplash + ", mRewardAd=" + this.mRewardAd + ", mInterstitialAd=" + this.mInterstitialAd + ", secondSplashCode=" + this.secondSplashCode + ", configHasComplete=" + this.configHasComplete + ", splashIntervalTime=" + this.splashIntervalTime + ", tabsV2=" + this.tabsV2 + ", eventTokenMap=" + this.eventTokenMap + AbstractJsonLexerKt.END_OBJ;
    }
}
