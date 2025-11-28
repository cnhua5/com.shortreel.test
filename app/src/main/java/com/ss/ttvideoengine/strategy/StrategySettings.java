package com.ss.ttvideoengine.strategy;

import com.ss.ttvideoengine.setting.SettingsHelper;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class StrategySettings {
    public static final String COMMON = "recomm_default";
    public static final String PRELOAD = "strategy_preload";
    public static final String PRE_RENDER = "strategy_prerender";
    public static final String SHORT_VIDEO = "scene_short_video";
    public static final String SMALL_VIDEO = "scene_small_video";
    public static final String STATIC = "strategy_static";
    public static final String STRATEGY = "strategy_center_v1";
    private JSONObject mCommon;
    private JSONObject mShortStatic;
    private JSONObject mShortVideoPreload;
    private JSONObject mSmallStatic;
    private JSONObject mSmallVideoPreRender;
    private JSONObject mSmallVideoPreload;

    public static class Holder {
        private static final StrategySettings instance = new StrategySettings();

        private Holder() {
        }
    }

    public static StrategySettings getInstance() {
        return Holder.instance;
    }

    private void reset() {
        this.mCommon = null;
        this.mSmallVideoPreload = null;
        this.mSmallVideoPreRender = null;
        this.mSmallStatic = null;
        this.mShortVideoPreload = null;
        this.mShortStatic = null;
    }

    public JSONObject getCommon() {
        return this.mCommon;
    }

    public JSONObject getPreRender(int i) {
        return this.mSmallVideoPreRender;
    }

    public JSONObject getPreload(int i) {
        return i != 1 ? this.mSmallVideoPreload : this.mShortVideoPreload;
    }

    public JSONObject getStatic(int i) {
        if (i == 0) {
            return this.mSmallStatic;
        }
        if (i == 1) {
            return this.mShortStatic;
        }
        return null;
    }

    public void update() {
        reset();
        JSONObject vodJsonObject = SettingsHelper.helper().getVodJsonObject(STRATEGY);
        if (vodJsonObject == null) {
            return;
        }
        this.mCommon = vodJsonObject.optJSONObject(COMMON);
        JSONObject jSONObjectOptJSONObject = vodJsonObject.optJSONObject(SMALL_VIDEO);
        if (jSONObjectOptJSONObject != null) {
            this.mSmallVideoPreload = jSONObjectOptJSONObject.optJSONObject(PRELOAD);
            this.mSmallVideoPreRender = jSONObjectOptJSONObject.optJSONObject(PRE_RENDER);
            this.mSmallStatic = jSONObjectOptJSONObject.optJSONObject(STATIC);
        }
        JSONObject jSONObjectOptJSONObject2 = vodJsonObject.optJSONObject(SHORT_VIDEO);
        if (jSONObjectOptJSONObject2 != null) {
            this.mShortVideoPreload = jSONObjectOptJSONObject2.optJSONObject(PRELOAD);
            this.mShortStatic = jSONObjectOptJSONObject2.optJSONObject(STATIC);
        }
    }

    private StrategySettings() {
        update();
    }
}
