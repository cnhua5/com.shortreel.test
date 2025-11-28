package com.thinkup.core.common.n0;

import com.thinkup.core.api.AdError;

/* loaded from: classes7.dex */
public interface o0o {
    void onLoadCanceled(int i);

    void onLoadError(int i, String str, AdError adError);

    void onLoadFinish(int i, Object obj);

    void onLoadStart(int i);
}
