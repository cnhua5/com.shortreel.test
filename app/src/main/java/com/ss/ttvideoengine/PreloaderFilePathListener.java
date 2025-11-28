package com.ss.ttvideoengine;

import androidx.annotation.Nullable;
import com.ss.ttvideoengine.model.VideoInfo;

/* loaded from: classes7.dex */
public interface PreloaderFilePathListener {
    @Nullable
    String cacheFilePath(String str, VideoInfo videoInfo);
}
