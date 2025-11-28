package com.ss.ttm.utils;

import com.ss.ttm.utils.InitConfig;

/* loaded from: classes7.dex */
public class ConfigFactoryImpl implements ConfigFactory {
    @Override // com.ss.ttm.utils.ConfigFactory
    public ConfigAPI createConfig(long j, @InitConfig.Type int i) {
        return new ConfigImpl(j, i);
    }
}
