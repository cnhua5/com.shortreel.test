package com.ss.ttvideoengine.strategy.common;

import android.annotation.SuppressLint;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.strategy.StrategySettings;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import org.json.JSONObject;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes7.dex */
public class StrategyStatic {
    private static final String BUFFERING_DATA = "buffering_data";
    private static final String BUFFERING_TIMEOUT = "buffering_timeout";
    public static final int INT_NULL = -100;
    private static final String MAX_BUFFERING_DATA = "max_buffering_data";
    private static final String NETWORK_TIMEOUT = "network_timeout";
    private static final String NOTIFY_BUFFERING_DIRECTLY = "notify_buffering_directly";
    private static final String P_UPDATE_INR = "p_update_inr";
    private static final String P_UPDATE_INR_TH = "p_update_inr_th";
    private static final String TAG = "Strategy Static";
    private final int mScene;
    private JSONObject mStaticConfig;
    private int mNetworkTimeout = -100;
    private int mBufferingTimeout = -100;
    private int mNotifyBufferingDirectly = -100;
    private int mBufferingData = -100;
    private int mMaxBufferingData = -100;
    private int mPUpdateInr = -100;
    private int mPUpdateInrTh = -100;

    public StrategyStatic(int i) {
        this.mScene = i;
        updateConfig();
    }

    public void engineCreate(TTVideoEngine tTVideoEngine) {
        if (tTVideoEngine == null || this.mStaticConfig == null) {
            return;
        }
        TTVideoEngineLog.d(TAG, "engineCreate " + tTVideoEngine);
        int i = this.mNetworkTimeout;
        if (i != -100) {
            tTVideoEngine.setIntOption(12, i);
        }
        int i2 = this.mBufferingTimeout;
        if (i2 != -100) {
            tTVideoEngine.setIntOption(11, i2);
        }
        int i3 = this.mNotifyBufferingDirectly;
        if (i3 != -100) {
            tTVideoEngine.setIntOption(322, i3);
        }
        int i4 = this.mBufferingData;
        if (i4 != -100) {
            tTVideoEngine.setIntOption(118, i4);
        }
        int i5 = this.mMaxBufferingData;
        if (i5 != -100) {
            tTVideoEngine.setIntOption(202, i5);
        }
    }

    public void onPrepared(TTVideoEngine tTVideoEngine) {
        if (tTVideoEngine == null || this.mStaticConfig == null) {
            return;
        }
        TTVideoEngineLog.d(TAG, String.format("onPrepared %d %s %s", Integer.valueOf(StrategyManager.instance().getPlayIndex()), tTVideoEngine.getVideoID(), tTVideoEngine));
        if (this.mPUpdateInr == -100 || this.mPUpdateInrTh == -100 || tTVideoEngine.getDuration() < this.mPUpdateInrTh * 1000) {
            return;
        }
        tTVideoEngine.setIntOption(602, this.mPUpdateInr);
    }

    public void updateConfig() {
        this.mStaticConfig = StrategySettings.getInstance().getStatic(this.mScene);
        TTVideoEngineLog.d(TAG, "updateConfig " + this.mStaticConfig);
        JSONObject jSONObject = this.mStaticConfig;
        if (jSONObject == null) {
            return;
        }
        this.mNetworkTimeout = jSONObject.optInt("network_timeout", -100);
        this.mBufferingTimeout = this.mStaticConfig.optInt(BUFFERING_TIMEOUT, -100);
        this.mNotifyBufferingDirectly = this.mStaticConfig.optInt(NOTIFY_BUFFERING_DIRECTLY, -100);
        this.mBufferingData = this.mStaticConfig.optInt(BUFFERING_DATA, -100);
        this.mMaxBufferingData = this.mStaticConfig.optInt(MAX_BUFFERING_DATA, -100);
        this.mPUpdateInr = this.mStaticConfig.optInt(P_UPDATE_INR, -100);
        this.mPUpdateInrTh = this.mStaticConfig.optInt(P_UPDATE_INR_TH, -100);
    }
}
