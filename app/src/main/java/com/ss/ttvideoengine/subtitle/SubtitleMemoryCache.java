package com.ss.ttvideoengine.subtitle;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.fetcher.SubInfoFetcher;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.HttpUrl;

/* loaded from: classes7.dex */
public class SubtitleMemoryCache {
    private static final String TAG = "SubtitleMemoryCache";
    private static SubtitleMemoryCache sInstance;
    private final Map<String, MemoryCacheItem> sCacheMap = new ConcurrentHashMap();
    private static Map<String, String> sKeyMap = new ConcurrentHashMap();
    private static final List<String> TOB_SUBTITLE_KEYS = Arrays.asList("Vid", TTVideoEngineInterface.PLAY_API_KEY_ACTION, "Version", "FileIds", "Languages", "Formats", "LanguageIds", "SubtitleIds", "Status", "Title", "Tag", "Offset", "PageSize", "Ssl");

    public static class MemoryCacheItem {

        @NonNull
        public final SubInfoFetcher.SubResult result;
        public final long time;

        public MemoryCacheItem(@NonNull SubInfoFetcher.SubResult subResult, long j) {
            this.result = subResult;
            this.time = j;
        }
    }

    @NonNull
    public static String generateKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = sKeyMap.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        HttpUrl httpUrl = HttpUrl.parse(str);
        if (httpUrl == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String str3 = null;
        for (String str4 : TOB_SUBTITLE_KEYS) {
            String strQueryParameter = httpUrl.queryParameter(str4);
            if (TextUtils.equals(str4, "Vid")) {
                str3 = strQueryParameter;
            } else if (!TextUtils.isEmpty(strQueryParameter)) {
                sb.append(str2);
                sb.append("=");
                sb.append(strQueryParameter);
                sb.append("&");
            }
        }
        String str5 = str3 + "_" + TTVideoEngine.computeMD5(sb.toString());
        sKeyMap.put(str, str5);
        return str5;
    }

    public static SubtitleMemoryCache memoryCache() {
        if (sInstance == null) {
            synchronized (SubtitleMemoryCache.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new SubtitleMemoryCache();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void clear() {
        if (TTVideoEngineLog.d()) {
            TTVideoEngineLog.d(TAG, "clear");
        }
        this.sCacheMap.clear();
    }

    public MemoryCacheItem get(String str) {
        String strGenerateKey = generateKey(str);
        MemoryCacheItem memoryCacheItem = this.sCacheMap.get(strGenerateKey);
        if (TTVideoEngineLog.d()) {
            TTVideoEngineLog.d(TAG, "[subtitle][cache] get " + strGenerateKey + " " + memoryCacheItem);
        }
        return memoryCacheItem;
    }

    public void put(String str, MemoryCacheItem memoryCacheItem) {
        String strGenerateKey = generateKey(str);
        if (TTVideoEngineLog.d()) {
            TTVideoEngineLog.d(TAG, "[subtitle][cache] put " + strGenerateKey + " " + memoryCacheItem);
        }
        this.sCacheMap.put(strGenerateKey, memoryCacheItem);
    }
}
