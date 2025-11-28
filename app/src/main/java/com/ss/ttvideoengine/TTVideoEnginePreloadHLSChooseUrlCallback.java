package com.ss.ttvideoengine;

import java.util.List;

@Deprecated
/* loaded from: classes7.dex */
public interface TTVideoEnginePreloadHLSChooseUrlCallback {

    public static class TTVideoEnginePreloadUrlInfo {
        public int preloadSize;
        public String uri;
    }

    List<TTVideoEnginePreloadUrlInfo> chooseUrls(TTVideoEngineMasterPlaylist tTVideoEngineMasterPlaylist);
}
