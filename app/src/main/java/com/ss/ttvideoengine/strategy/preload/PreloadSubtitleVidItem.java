package com.ss.ttvideoengine.strategy.preload;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.source.VidPlayAuthTokenSource;

/* loaded from: classes7.dex */
class PreloadSubtitleVidItem implements PreloadItem {
    private final String string;
    public final VidPlayAuthTokenSource vidSource;

    public PreloadSubtitleVidItem(PreloadVideoItem preloadVideoItem, VidPlayAuthTokenSource vidPlayAuthTokenSource) {
        this.vidSource = vidPlayAuthTokenSource;
        this.string = preloadVideoItem.toString() + "_subtitle";
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof PreloadSubtitleVidItem) {
            return TextUtils.equals(this.string, ((PreloadSubtitleVidItem) obj).string);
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
