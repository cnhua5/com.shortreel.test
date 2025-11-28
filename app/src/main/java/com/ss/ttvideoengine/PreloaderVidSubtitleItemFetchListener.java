package com.ss.ttvideoengine;

import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;

/* loaded from: classes7.dex */
public interface PreloaderVidSubtitleItemFetchListener {
    void onGetPlayInfoResult(VideoModel videoModel, Error error);

    void onGetSubtitleInfoResult(SubDesInfoModel subDesInfoModel, Error error);
}
