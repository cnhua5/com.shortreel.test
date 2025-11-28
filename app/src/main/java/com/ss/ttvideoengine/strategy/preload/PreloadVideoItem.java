package com.ss.ttvideoengine.strategy.preload;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes7.dex */
public class PreloadVideoItem implements PreloadItem {
    public final int index;
    public final StrategySource source;
    private final String string;

    public PreloadVideoItem(int i, StrategySource strategySource) {
        this.index = i;
        this.source = strategySource;
        this.string = i + " " + strategySource.vid();
    }

    public static String indexes(List<PreloadVideoItem> list) {
        if (list == null || list.isEmpty()) {
            return "[]";
        }
        int[] iArr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            iArr[i] = list.get(i).index;
        }
        return Arrays.toString(iArr);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof PreloadVideoItem) {
            return TextUtils.equals(this.string, ((PreloadVideoItem) obj).string);
        }
        return false;
    }

    public int hashCode() {
        return this.string.hashCode();
    }

    @NonNull
    public String toString() {
        return this.string;
    }
}
