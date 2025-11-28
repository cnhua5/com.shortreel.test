package com.ss.ttvideoengine;

import androidx.annotation.NonNull;
import com.ss.ttvideoengine.model.VideoInfo;

/* loaded from: classes7.dex */
public interface CacheFilePathListener {
    @NonNull
    String cacheFilePath(String str, VideoInfo videoInfo);
}
