package com.thinkup.core.common.ooo.o;

import android.view.View;

/* loaded from: classes7.dex */
public interface m {
    int getImpressionMinPercentageViewed();

    int getImpressionMinTimeViewed();

    Integer getImpressionMinVisiblePx();

    boolean isImpressionRecorded();

    void recordImpression(View view);

    void setImpressionRecorded();
}
