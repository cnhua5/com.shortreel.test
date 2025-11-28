package com.ss.ttm.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public class OnceConfig extends InitConfig {
    public OnceConfig(@Nullable ReuseConfig reuseConfig) {
        super(reuseConfig == null ? 0L : reuseConfig.nativeHandle(), 0);
    }

    @Override // com.ss.ttm.utils.InitConfig
    public void commit() {
    }

    public OnceConfig copy() {
        return new OnceConfig(this);
    }

    private OnceConfig(@NonNull OnceConfig onceConfig) {
        super(onceConfig.nativeHandle(), 1);
    }
}
