package com.ss.ttvideoengine;

import java.util.List;

/* loaded from: classes7.dex */
public interface TTVideoEnginePreloadHLSChooseUrlCallbackV2 {

    public static class TTVideoEnginePreloadUrlInfoV2 {
        public long preloadSize;
        public String uri;
    }

    List<TTVideoEnginePreloadUrlInfoV2> chooseUrls(TTVideoEngineMasterPlaylist tTVideoEngineMasterPlaylist);
}
