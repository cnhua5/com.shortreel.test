package com.ss.ttm.utils;

import androidx.annotation.NonNull;

/* loaded from: classes7.dex */
public class UserConfig extends ReuseConfig {
    public UserConfig() {
        super(null, 0);
    }

    public UserConfig copy() {
        return new UserConfig(this);
    }

    private UserConfig(@NonNull UserConfig userConfig) {
        super(userConfig, 1);
    }
}
