package com.ss.ttvideoengine.configcenter;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.GmsVersion;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class EngineConfig implements IEngineConfig {
    private static final String TAG = "EngineConfig";
    private static final Map<Integer, Object> defaultValueMap;
    private final ConfigItemFactory configItemFactory;
    private final boolean enableDiffCheck;
    private final Map<Integer, ConfigItem> itemMap;

    public final class Builder {
        private final Map<Integer, ConfigItem> builderMap = new HashMap();

        public Builder() {
        }

        public EngineConfig build() {
            return new EngineConfig(this.builderMap);
        }

        public Builder setFloatOption(int i, float f) {
            this.builderMap.put(Integer.valueOf(i), EngineConfig.this.configItemFactory.createFloatOption(i, f));
            return this;
        }

        public Builder setIntOption(int i, int i2) {
            this.builderMap.put(Integer.valueOf(i), EngineConfig.this.configItemFactory.createIntOption(i, i2));
            return this;
        }

        public Builder setLongOption(int i, int i2) {
            this.builderMap.put(Integer.valueOf(i), EngineConfig.this.configItemFactory.createIntOption(i, i2));
            return this;
        }

        public Builder setStringOption(int i, String str) {
            this.builderMap.put(Integer.valueOf(i), EngineConfig.this.configItemFactory.createStringOption(i, str));
            return this;
        }
    }

    static {
        HashMap map = new HashMap();
        defaultValueMap = map;
        map.put(963, 1);
        map.put(5, 3);
        map.put(11, 30);
        Integer numValueOf = Integer.valueOf(GmsVersion.VERSION_LONGHORN);
        map.put(12, numValueOf);
        map.put(612, 1);
        map.put(85, -1);
        map.put(28, 30);
        map.put(100, 1);
        map.put(160, Integer.valueOf(EngineGlobalConfig.getInstance().isOnlyUseMediaLoader() ? 1 : 0));
        map.put(110, -1);
        map.put(310, -1);
        map.put(675, -1);
        map.put(956, -1);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_EXTERN_VOICE_OUTPUT_FORMAT), -1);
        map.put(183, 1);
        map.put(184, 1);
        map.put(201, 500);
        map.put(202, 5000);
        map.put(851, 10);
        map.put(852, 300);
        map.put(853, 3);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_HW_DYNAMIC_FRAME_DROPPING_MULTIPLE), 10);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_HW_DYNAMIC_FRAME_DROPPING_CHECK_PERIOD), 300);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_HW_DYNAMIC_FRAME_DROPPING_CHECK_COUNT), 3);
        map.put(950, 500);
        map.put(207, 2);
        map.put(208, 1);
        map.put(215, 1);
        map.put(414, 3);
        map.put(37, 1);
        map.put(417, 1);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_LAZY_SEEK), 1);
        map.put(422, 1048576);
        map.put(423, Integer.valueOf(TTVideoEngineInterface.DEFAULT_AUDIO_RANGE_SIZE));
        map.put(474, 5000);
        map.put(475, 10000);
        map.put(424, 2);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_HIJACK_RETRY), 1);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_SET_VOICE), -1);
        map.put(476, 2);
        map.put(500, 500);
        map.put(504, 1);
        map.put(574, 4);
        map.put(506, 2);
        Resolution resolution = Resolution.Undefine;
        map.put(502, Integer.valueOf(resolution.getIndex()));
        map.put(544, Integer.valueOf(resolution.getIndex()));
        Resolution resolution2 = Resolution.SuperHigh;
        map.put(536, Integer.valueOf(resolution2.getIndex()));
        map.put(537, Integer.valueOf(resolution2.getIndex()));
        map.put(334, -1);
        map.put(335, -1);
        map.put(341, -1);
        map.put(342, -1);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_SET_NETSPEED_LEVEL), -1);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_SEGMENT_FORMAT_FLAG), 2);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_PREPARE_CACHE_MS), 1000);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_USE_FALLBACK_API), 1);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_UPDATE_TIMESTAMP_MODE), 1);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_OPEN_TIMEOUT), 1);
        map.put(568, -1);
        map.put(517, -3);
        map.put(607, numValueOf);
        map.put(610, 1);
        map.put(657, 300);
        map.put(558, 1);
        map.put(670, 1);
        map.put(255, 3);
        map.put(700, -1);
        map.put(572, 1);
        map.put(721, 1);
        map.put(578, 1);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_GET_PLAYER_REQ_OFFSET), 1);
        map.put(801, -1);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_SET_AUDIOTRACK_CONTENTTYPE), -1);
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_METRICS_INTERVAL), 60);
        map.put(325, Float.valueOf(0.25f));
        map.put(326, Float.valueOf(-18.0f));
        map.put(327, Float.valueOf(8.0f));
        map.put(328, Float.valueOf(0.007f));
        map.put(348, Float.valueOf(200.0f));
        map.put(349, Float.valueOf(3.0f));
        map.put(359, Float.valueOf(50.0f));
        map.put(526, Float.valueOf(0.9f));
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER), Float.valueOf(9.0f));
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_ABR_SWITCH_PENALTY_PARAMETER), Float.valueOf(2.0f));
        map.put(Integer.valueOf(TTVideoEngineInterface.PLAYER_OPTION_ABR_BANDWIDTH_PARAMETER), Float.valueOf(1.0f));
        map.put(531, "");
        map.put(355, "");
        map.put(532, "");
        map.put(546, "");
        map.put(547, "");
        map.put(1000, "h264");
        map.put(4024, 4);
        map.put(571, 1);
    }

    public EngineConfig(boolean z, Map<Integer, ConfigItem> map) {
        this.configItemFactory = new ConfigItemFactory();
        this.enableDiffCheck = z;
        this.itemMap = map;
    }

    private Object getConfigItemValueOrDefault(int i) {
        try {
            return this.itemMap.containsKey(Integer.valueOf(i)) ? this.itemMap.get(Integer.valueOf(i)).getValue() : defaultValueMap.get(Integer.valueOf(i));
        } catch (Exception e) {
            TTVideoEngineLog.e(TAG, e.getMessage());
            return null;
        }
    }

    private boolean isSameString(String str, String str2) {
        return Objects.equals(str, str2);
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    public float getFloatOption(int i) {
        Object configItemValueOrDefault = getConfigItemValueOrDefault(i);
        if (configItemValueOrDefault == null) {
            return 0.0f;
        }
        try {
            return ((Float) configItemValueOrDefault).floatValue();
        } catch (Exception e) {
            TTVideoEngineLog.e(TAG, "key: " + i + ", " + e.getMessage());
            return 0.0f;
        }
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    public int getIntOption(int i) {
        Object configItemValueOrDefault = getConfigItemValueOrDefault(i);
        if (configItemValueOrDefault == null) {
            return 0;
        }
        try {
            return ((Integer) configItemValueOrDefault).intValue();
        } catch (Exception e) {
            TTVideoEngineLog.e(TAG, "key: " + i + ", " + e.getMessage());
            return 0;
        }
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    public Map<Integer, ConfigItem> getItemMap() {
        return this.itemMap;
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    public long getLongOption(int i) {
        Object configItemValueOrDefault = getConfigItemValueOrDefault(i);
        if (configItemValueOrDefault == null) {
            return 0L;
        }
        try {
            return ((Long) configItemValueOrDefault).longValue();
        } catch (Exception e) {
            TTVideoEngineLog.e(TAG, "key: " + i + ", " + e.getMessage());
            return 0L;
        }
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    public ConfigItem getOption(int i) {
        return this.itemMap.get(Integer.valueOf(i));
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    public String getStringOption(int i) {
        Object configItemValueOrDefault = getConfigItemValueOrDefault(i);
        if (configItemValueOrDefault == null) {
            return "";
        }
        try {
            return (String) configItemValueOrDefault;
        } catch (Exception e) {
            TTVideoEngineLog.e(TAG, "key: " + i + ", " + e.getMessage());
            return null;
        }
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    public boolean isKeySet(int i) {
        return this.itemMap.containsKey(Integer.valueOf(i));
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    public void remove(int i) {
        this.itemMap.remove(Integer.valueOf(i));
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    public void reset() {
        this.itemMap.clear();
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    @Nullable
    public ConfigItem setFloatOption(int i, float f) {
        if (this.enableDiffCheck && f == getFloatOption(i)) {
            TTVideoEngineLog.i(TAG, "option value not changed");
            return null;
        }
        ConfigItem configItemCreateFloatOption = this.configItemFactory.createFloatOption(i, f);
        if (configItemCreateFloatOption != null) {
            this.itemMap.put(Integer.valueOf(i), configItemCreateFloatOption);
        }
        return configItemCreateFloatOption;
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    @Nullable
    public ConfigItem setIntOption(int i, int i2) {
        if (this.enableDiffCheck && i2 == getIntOption(i)) {
            TTVideoEngineLog.i(TAG, "option value not changed");
            return null;
        }
        ConfigItem configItemCreateIntOption = this.configItemFactory.createIntOption(i, i2);
        if (configItemCreateIntOption != null) {
            this.itemMap.put(Integer.valueOf(i), configItemCreateIntOption);
        }
        return configItemCreateIntOption;
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    @Nullable
    public ConfigItem setLongOption(int i, long j) {
        if (this.enableDiffCheck && j == getLongOption(i)) {
            TTVideoEngineLog.i(TAG, "option value not changed");
            return null;
        }
        ConfigItem configItemCreateLongOption = this.configItemFactory.createLongOption(i, j);
        if (configItemCreateLongOption != null) {
            this.itemMap.put(Integer.valueOf(i), configItemCreateLongOption);
        }
        return configItemCreateLongOption;
    }

    @Override // com.ss.ttvideoengine.configcenter.IEngineConfig
    @Nullable
    public ConfigItem setStringOption(int i, String str) {
        if (this.enableDiffCheck && isSameString(str, getStringOption(i))) {
            TTVideoEngineLog.i(TAG, "option value not changed");
            return null;
        }
        ConfigItem configItemCreateStringOption = this.configItemFactory.createStringOption(i, str);
        if (configItemCreateStringOption != null) {
            this.itemMap.put(Integer.valueOf(i), configItemCreateStringOption);
        }
        return configItemCreateStringOption;
    }

    public EngineConfig(Map<Integer, ConfigItem> map) {
        this(false, map);
    }
}
