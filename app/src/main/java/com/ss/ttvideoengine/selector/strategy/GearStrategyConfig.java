package com.ss.ttvideoengine.selector.strategy;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class GearStrategyConfig {
    private String mParsedStrategyConfigString;
    private IGearStrategyListener mGearStrategyListener = null;
    private Object mUserData = null;
    private String mExtraConfig = "";
    private final Map<Integer, Object> mConfigValue = Collections.synchronizedMap(new HashMap());
    private final Map<String, String> mParam = new HashMap();

    public double getDoubleValue(int i) {
        return getDoubleValue(i, -1.0d);
    }

    public String getExtraConfig() {
        return this.mExtraConfig;
    }

    public float getFloatValue(int i) {
        return getFloatValue(i, -1.0f);
    }

    public IGearStrategyListener getGearStrategyListener() {
        return this.mGearStrategyListener;
    }

    public int getIntValue(int i) {
        return getIntValue(i, -1);
    }

    public <T> T getObjectValue(int i) {
        return (T) getObjectValue(i, null);
    }

    public Map<String, String> getParam() {
        return this.mParam;
    }

    public String getStringValue(int i) {
        return getStringValue(i, null);
    }

    public Object getUserData() {
        return this.mUserData;
    }

    public void parse() {
        JSONObject jSONObjectOptJSONObject = null;
        String stringValue = getStringValue(3, null, false);
        if (TextUtils.isEmpty(stringValue)) {
            return;
        }
        synchronized (GearStrategyConfig.class) {
            try {
                GearStrategyConfig globalConfig = GearStrategy.getGlobalConfig();
                if (stringValue != null && TextUtils.equals(stringValue, globalConfig.mParsedStrategyConfigString)) {
                    TTVideoEngineLog.d(GearStrategy.TAG, "global parsed already");
                    return;
                }
                if (TextUtils.equals(this.mParsedStrategyConfigString, stringValue)) {
                    TTVideoEngineLog.d(GearStrategy.TAG, "parsed already");
                    return;
                }
                this.mParsedStrategyConfigString = stringValue;
                try {
                    jSONObjectOptJSONObject = new JSONObject(stringValue).optJSONObject(GearStrategyConsts.GEAR_STRATEGY_CONFIG_NAME);
                    TTVideoEngineLog.d(GearStrategy.TAG, "parse success " + stringValue);
                } catch (JSONException e) {
                    e.printStackTrace();
                    TTVideoEngineLog.d(GearStrategy.TAG, "parse error " + stringValue);
                }
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
                if (jSONObjectOptJSONObject.has(GearStrategy.GEAR_STRATEGY_KEY_STRATEGY_TYPE)) {
                    setIntValue(1, jSONObjectOptJSONObject.optInt(GearStrategy.GEAR_STRATEGY_KEY_STRATEGY_TYPE, -1));
                }
                if (jSONObjectOptJSONObject.has(GearStrategy.GEAR_STRATEGY_KEY_STRATEGY_MODULE)) {
                    setIntValue(2, jSONObjectOptJSONObject.optInt(GearStrategy.GEAR_STRATEGY_KEY_STRATEGY_MODULE, -1));
                }
                if (jSONObjectOptJSONObject.has("switch_cs_model")) {
                    setIntValue(44, jSONObjectOptJSONObject.optInt("switch_cs_model", 1));
                }
                if (jSONObjectOptJSONObject.has("fixed_level")) {
                    setIntValue(45, jSONObjectOptJSONObject.optInt("fixed_level", 2));
                }
                if (jSONObjectOptJSONObject.has("startup_model")) {
                    setIntValue(46, jSONObjectOptJSONObject.optInt("startup_model", 0));
                }
                if (jSONObjectOptJSONObject.has("startup_bandwidth_parameter")) {
                    setFloatValue(47, TTHelper.safeParseFloat(jSONObjectOptJSONObject, "startup_bandwidth_parameter", 0.9f));
                }
                if (jSONObjectOptJSONObject.has("startup_first_param_str")) {
                    setDoubleValue(48, TTHelper.safeParseDouble(jSONObjectOptJSONObject, "startup_first_param_str", AudioStats.AUDIO_AMPLITUDE_NONE));
                }
                if (jSONObjectOptJSONObject.has("startup_second_param_str")) {
                    setDoubleValue(49, TTHelper.safeParseDouble(jSONObjectOptJSONObject, "startup_second_param_str", 2.67952228E-5d));
                }
                if (jSONObjectOptJSONObject.has("startup_third_param_str")) {
                    setDoubleValue(50, TTHelper.safeParseDouble(jSONObjectOptJSONObject, "startup_third_param_str", 0.151840652d));
                }
                if (jSONObjectOptJSONObject.has("startup_fourth_param_str")) {
                    setDoubleValue(51, TTHelper.safeParseDouble(jSONObjectOptJSONObject, "startup_fourth_param_str", 69.0106422d));
                }
                if (jSONObjectOptJSONObject.has("startup_use_cache")) {
                    setIntValue(52, jSONObjectOptJSONObject.optInt("startup_use_cache", 0));
                }
                if (jSONObjectOptJSONObject.has("flow_json")) {
                    setStringValue(53, jSONObjectOptJSONObject.optString("flow_json"));
                }
                if (jSONObjectOptJSONObject.has("preload_json")) {
                    setStringValue(54, jSONObjectOptJSONObject.optString("preload_json"));
                }
                if (jSONObjectOptJSONObject.has("startup_json")) {
                    setStringValue(55, jSONObjectOptJSONObject.optString("startup_json"));
                }
                if (jSONObjectOptJSONObject.has("abr_pool_enable")) {
                    setIntValue(56, jSONObjectOptJSONObject.optInt("abr_pool_enable", 0));
                }
                if (jSONObjectOptJSONObject.has("startup_algo_type")) {
                    setIntValue(16, jSONObjectOptJSONObject.optInt("startup_algo_type", 0));
                }
                if (jSONObjectOptJSONObject.has("startup_speed_type")) {
                    setIntValue(9, jSONObjectOptJSONObject.optInt("startup_speed_type", 4));
                }
                if (jSONObjectOptJSONObject.has("wifi_default_resolution_index")) {
                    setIntValue(17, jSONObjectOptJSONObject.optInt("wifi_default_resolution_index", -1));
                }
                if (jSONObjectOptJSONObject.has("wifi_max_resolution_index")) {
                    setIntValue(21, jSONObjectOptJSONObject.optInt("wifi_max_resolution_index", -1));
                }
                if (jSONObjectOptJSONObject.has("cellular_max_resolution_index")) {
                    setIntValue(19, jSONObjectOptJSONObject.optInt("cellular_max_resolution_index", -1));
                }
                if (jSONObjectOptJSONObject.has("wifi_default_resolution_quality")) {
                    setStringValue(18, jSONObjectOptJSONObject.optString("wifi_default_resolution_quality"));
                }
                if (jSONObjectOptJSONObject.has("wifi_max_resolution_quality")) {
                    setStringValue(22, jSONObjectOptJSONObject.optString("wifi_max_resolution_quality"));
                }
                if (jSONObjectOptJSONObject.has("cellular_max_resolution_quality")) {
                    setStringValue(20, jSONObjectOptJSONObject.optString("cellular_max_resolution_quality"));
                }
                if (jSONObjectOptJSONObject.has("startup_narrow_screen_use_width")) {
                    setIntValue(31, jSONObjectOptJSONObject.optInt("startup_narrow_screen_use_width", 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public GearStrategyConfig setDoubleValue(int i, double d) {
        this.mConfigValue.put(Integer.valueOf(i), Double.valueOf(d));
        return this;
    }

    public GearStrategyConfig setExtraConfig(String str) {
        this.mExtraConfig = str;
        return this;
    }

    public GearStrategyConfig setFloatValue(int i, float f) {
        this.mConfigValue.put(Integer.valueOf(i), Float.valueOf(f));
        return this;
    }

    public GearStrategyConfig setGearStrategyListener(IGearStrategyListener iGearStrategyListener) {
        this.mGearStrategyListener = iGearStrategyListener;
        return this;
    }

    public GearStrategyConfig setIntValue(int i, int i2) {
        this.mConfigValue.put(Integer.valueOf(i), Integer.valueOf(i2));
        return this;
    }

    public GearStrategyConfig setIntValueIfNotExist(int i, int i2) {
        if (!this.mConfigValue.containsKey(Integer.valueOf(i))) {
            this.mConfigValue.put(Integer.valueOf(i), Integer.valueOf(i2));
        }
        return this;
    }

    public GearStrategyConfig setObjectValue(int i, Object obj) {
        this.mConfigValue.put(Integer.valueOf(i), obj);
        return this;
    }

    public GearStrategyConfig setObjectValueIfNotExist(int i, Object obj) {
        if (!this.mConfigValue.containsKey(Integer.valueOf(i))) {
            this.mConfigValue.put(Integer.valueOf(i), obj);
        }
        return this;
    }

    public GearStrategyConfig setStringValue(int i, String str) {
        this.mConfigValue.put(Integer.valueOf(i), str);
        return this;
    }

    public GearStrategyConfig setStringValueIfNotExist(int i, String str) {
        if (!this.mConfigValue.containsKey(Integer.valueOf(i))) {
            this.mConfigValue.put(Integer.valueOf(i), str);
        }
        return this;
    }

    public GearStrategyConfig setUserData(Object obj) {
        this.mUserData = obj;
        return this;
    }

    public double getDoubleValue(int i, double d) {
        return getDoubleValue(i, d, true);
    }

    public float getFloatValue(int i, float f) {
        return getFloatValue(i, f, true);
    }

    public int getIntValue(int i, int i2) {
        return getIntValue(i, i2, true);
    }

    public <T> T getObjectValue(int i, T t) {
        return (T) getObjectValue(i, t, true);
    }

    public String getStringValue(int i, String str) {
        return getStringValue(i, str, true);
    }

    public double getDoubleValue(int i, double d, boolean z) {
        GearStrategyConfig globalConfig;
        Object obj = this.mConfigValue.get(Integer.valueOf(i));
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        return (!z || (globalConfig = GearStrategy.getGlobalConfig()) == this) ? d : globalConfig.getDoubleValue(i, d, false);
    }

    public float getFloatValue(int i, float f, boolean z) {
        GearStrategyConfig globalConfig;
        Object obj = this.mConfigValue.get(Integer.valueOf(i));
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        return (!z || (globalConfig = GearStrategy.getGlobalConfig()) == this) ? f : globalConfig.getFloatValue(i, f, false);
    }

    public int getIntValue(int i, int i2, boolean z) {
        GearStrategyConfig globalConfig;
        Object obj = this.mConfigValue.get(Integer.valueOf(i));
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return (!z || (globalConfig = GearStrategy.getGlobalConfig()) == this) ? i2 : globalConfig.getIntValue(i, i2, false);
    }

    public <T> T getObjectValue(int i, T t, boolean z) {
        GearStrategyConfig globalConfig;
        T t2 = (T) this.mConfigValue.get(Integer.valueOf(i));
        return t2 != null ? t2 : (!z || (globalConfig = GearStrategy.getGlobalConfig()) == this) ? t : (T) globalConfig.getObjectValue(i, t, false);
    }

    public String getStringValue(int i, String str, boolean z) {
        GearStrategyConfig globalConfig;
        Object obj = this.mConfigValue.get(Integer.valueOf(i));
        if (obj instanceof String) {
            return (String) obj;
        }
        return (!z || (globalConfig = GearStrategy.getGlobalConfig()) == this) ? str : globalConfig.getStringValue(i, str, false);
    }
}
