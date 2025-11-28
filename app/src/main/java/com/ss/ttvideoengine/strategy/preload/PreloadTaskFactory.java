package com.ss.ttvideoengine.strategy.preload;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVidSubtitleItem;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.SubDesInfoModelProvider;
import com.ss.ttvideoengine.SubModelProvider;
import com.ss.ttvideoengine.cache.SubMDLCacheKeyGenerator;
import com.ss.ttvideoengine.source.DirectUrlSource;
import com.ss.ttvideoengine.source.VidPlayAuthTokenSource;
import com.ss.ttvideoengine.source.VideoModelSource;
import java.util.List;

/* loaded from: classes7.dex */
public interface PreloadTaskFactory {

    public static class Default implements PreloadTaskFactory {
    }

    @Nullable
    default PreloaderURLItem createSubtitleUrlItem(DirectUrlSource directUrlSource, long j) {
        SubDesInfoModelProvider subDesInfoModelProviderSubtitleModel;
        if (directUrlSource == null || (subDesInfoModelProviderSubtitleModel = directUrlSource.subtitleModel()) == null) {
            return null;
        }
        SubModelProvider subModelProviderFindSubModel = directUrlSource.subtitleId() != null ? subDesInfoModelProviderSubtitleModel.findSubModel(directUrlSource.subtitleId().intValue()) : null;
        if (subModelProviderFindSubModel == null) {
            List<SubModelProvider> subModelList = subDesInfoModelProviderSubtitleModel.getSubModelList();
            subModelProviderFindSubModel = (subModelList == null || subModelList.isEmpty()) ? null : subModelList.get(0);
        }
        if (subModelProviderFindSubModel == null) {
            return null;
        }
        String urlString = subModelProviderFindSubModel.getUrlString();
        String cacheKey = subModelProviderFindSubModel.getCacheKey();
        if (TextUtils.isEmpty(cacheKey)) {
            cacheKey = new SubMDLCacheKeyGenerator().generateCacheKey(urlString);
        }
        return new PreloaderURLItem(cacheKey, directUrlSource.vid(), j, new String[]{urlString});
    }

    default PreloaderVidSubtitleItem createSubtitleVidItem(VidPlayAuthTokenSource vidPlayAuthTokenSource, long j) {
        return new PreloaderVidSubtitleItem(vidPlayAuthTokenSource, j);
    }

    default PreloaderURLItem createUrlItem(DirectUrlSource directUrlSource, long j) {
        return new PreloaderURLItem(directUrlSource, j);
    }

    default PreloaderVidItem createVidItem(VidPlayAuthTokenSource vidPlayAuthTokenSource, long j) {
        return new PreloaderVidItem(vidPlayAuthTokenSource, j);
    }

    default PreloaderVideoModelItem createVideoModelItem(VideoModelSource videoModelSource, long j) {
        return new PreloaderVideoModelItem(videoModelSource, j);
    }
}
