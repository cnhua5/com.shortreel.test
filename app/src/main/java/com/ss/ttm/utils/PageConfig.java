package com.ss.ttm.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public class PageConfig extends ReuseConfig {
    public PageConfig(@Nullable UserConfig userConfig) {
        super(userConfig, 0);
    }

    public PageConfig copy() {
        return new PageConfig(this);
    }

    private PageConfig(@NonNull PageConfig pageConfig) {
        super(pageConfig, 1);
    }
}
