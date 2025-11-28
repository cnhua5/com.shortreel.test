package com.bytedance.vcloud.cacheModule;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class CacheFileManager {
    private static final String TAG = "CacheFileManager";

    public enum CacheFileType {
        Unkown,
        Preload,
        Download
    }

    public static class HLSCacheInfo {
        public String filePath;
        public String key;
        public List<HLSCacheInfo> subM3u8CacheInfo;
        public List<String> subTsUrlCachedKeys;
        public int subUrlsCount;

        public static HLSCacheInfo fromJson(String str) {
            JSONObject jSONObject;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception unused) {
                jSONObject = null;
            }
            if (jSONObject == null) {
                return null;
            }
            HLSCacheInfo hLSCacheInfo = new HLSCacheInfo();
            hLSCacheInfo.key = jSONObject.optString("key", "");
            hLSCacheInfo.filePath = jSONObject.optString("file_path", "");
            hLSCacheInfo.subUrlsCount = jSONObject.optInt("sub_urls_count", 0);
            hLSCacheInfo.subTsUrlCachedKeys = null;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sub_ts_urls_cached_keys");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                hLSCacheInfo.subTsUrlCachedKeys = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    hLSCacheInfo.subTsUrlCachedKeys.add(jSONArrayOptJSONArray.optString(i, ""));
                }
            }
            hLSCacheInfo.subM3u8CacheInfo = null;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sub_m3u8_cache_info");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                hLSCacheInfo.subM3u8CacheInfo = new ArrayList();
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    HLSCacheInfo hLSCacheInfoFromJson = fromJson(jSONArrayOptJSONArray2.optString(i2));
                    if (hLSCacheInfoFromJson != null) {
                        hLSCacheInfo.subM3u8CacheInfo.add(hLSCacheInfoFromJson);
                    }
                }
            }
            return hLSCacheInfo;
        }
    }

    public static class HlsCacheNodeInfo {
        public int version = 1;
        public String fileKey = null;
        public int cacheStatus = NodeStatus.Cached.ordinal();
        public long expireTime = 0;
        public String redirectUrl = null;
        public String cacheFilePath = null;
        public int subUrlCount = 0;
    }

    public enum NodeStatus {
        Cached,
        Caching
    }

    public static class TsCacheNodeInfo {
        public static final int KEY_TYPE_M3U8 = 1;
        public static final int KEY_TYPE_TS = 2;
        public static final int KEY_TYPE_UNKNOWN = 0;
        public int version = 1;
        public String fileKey = null;
        public int keyType = 0;
        public int cacheStatus = NodeStatus.Cached.ordinal();
    }

    static {
        CacheModuleLoader.loadLibrary();
    }

    @Deprecated
    private static native long _getAllHlsCacheSizeWithoutTs();

    private static native long _getAllHlsCacheSizeWithoutTs(int i);

    private static native String _getHLSCacheInfo(String str, int i);

    @Deprecated
    private static native long _getHlsCacheSizeWithoutTs(String str);

    private static native long _getHlsCacheSizeWithoutTs(String str, int i);

    @Deprecated
    private static native Object[] _getTsCacheInfos(String str);

    private static native Object[] _getTsCacheInfos(String str, int i);

    @Deprecated
    private static native boolean _isCacheKey(String str);

    private static native boolean _isCacheKey(String str, int i);

    @Deprecated
    private static native void _removeAllHlsCacheWithoutTs();

    private static native void _removeAllHlsCacheWithoutTs(int i);

    @Deprecated
    private static native void _removeHlsCacheWithoutTs(String str);

    private static native void _removeHlsCacheWithoutTs(String str, int i);

    public static void clearAllPlaylistCache(CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                _removeAllHlsCacheWithoutTs(cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                Log.w(TAG, "api-native not match: " + e.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        _removeAllHlsCacheWithoutTs();
                    } catch (UnsatisfiedLinkError e2) {
                        Log.w(TAG, "api-native not match: " + e2.getMessage());
                    }
                }
            }
        }
    }

    private static TsCacheNodeInfo[] filterSameKey(TsCacheNodeInfo[] tsCacheNodeInfoArr) {
        if (tsCacheNodeInfoArr == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (TsCacheNodeInfo tsCacheNodeInfo : tsCacheNodeInfoArr) {
            if (!map.containsKey(tsCacheNodeInfo.fileKey)) {
                map.put(tsCacheNodeInfo.fileKey, tsCacheNodeInfo);
            }
        }
        return (TsCacheNodeInfo[]) map.values().toArray(new TsCacheNodeInfo[0]);
    }

    @SuppressLint({"DefaultLocale"})
    public static String formatCacheInfoString(HLSCacheInfo hLSCacheInfo) {
        float cachedPercent;
        if (hLSCacheInfo == null) {
            return null;
        }
        List<HLSCacheInfo> list = hLSCacheInfo.subM3u8CacheInfo;
        if (list == null || list.isEmpty()) {
            cachedPercent = getCachedPercent(hLSCacheInfo, 100.0f);
        } else {
            float f = 99.5f / hLSCacheInfo.subUrlsCount;
            Iterator<HLSCacheInfo> it = hLSCacheInfo.subM3u8CacheInfo.iterator();
            cachedPercent = 0.5f;
            while (it.hasNext()) {
                cachedPercent += getCachedPercent(it.next(), f);
            }
        }
        return String.format("%d,%d,%s,%s", Integer.valueOf((int) cachedPercent), 10000, hLSCacheInfo.key, hLSCacheInfo.filePath);
    }

    public static long getAllPlaylistCacheSize(CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return _getAllHlsCacheSizeWithoutTs(cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                Log.w(TAG, "api-native not match: " + e.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return _getAllHlsCacheSizeWithoutTs();
                    } catch (UnsatisfiedLinkError e2) {
                        Log.w(TAG, "api-native not match: " + e2.getMessage());
                    }
                }
            }
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[PHI: r6
  0x003e: PHI (r6v3 long) = (r6v2 long), (r6v5 long) binds: [B:17:0x003c, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long getCacheSize(java.lang.String r9, com.bytedance.vcloud.cacheModule.CacheFileManager.CacheFileType r10) {
        /*
            long r0 = getHlsCacheSizeWithoutTs(r9, r10)
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto Lb
            goto Ld
        Lb:
            r0 = -1
        Ld:
            com.bytedance.vcloud.cacheModule.CacheFileManager$TsCacheNodeInfo[] r9 = getTsCacheInfos(r9, r10)
            com.bytedance.vcloud.cacheModule.CacheFileManager$TsCacheNodeInfo[] r9 = filterSameKey(r9)
            if (r9 != 0) goto L18
            return r0
        L18:
            int r4 = r9.length
            r5 = 0
        L1a:
            if (r5 >= r4) goto L42
            r6 = r9[r5]
            int r7 = getKeyType(r6)
            r8 = 1
            if (r7 != r8) goto L30
            java.lang.String r6 = r6.fileKey
            long r6 = getCacheSize(r6, r10)
            int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r8 <= 0) goto L3f
            goto L3e
        L30:
            com.ss.mediakit.medialoader.AVMDLDataLoader r7 = com.ss.mediakit.medialoader.AVMDLDataLoader.getInstance()
            java.lang.String r6 = r6.fileKey
            long r6 = r7.getCacheSize(r6)
            int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r8 <= 0) goto L3f
        L3e:
            long r0 = r0 + r6
        L3f:
            int r5 = r5 + 1
            goto L1a
        L42:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.vcloud.cacheModule.CacheFileManager.getCacheSize(java.lang.String, com.bytedance.vcloud.cacheModule.CacheFileManager$CacheFileType):long");
    }

    private static float getCachedPercent(HLSCacheInfo hLSCacheInfo, float f) {
        List<String> list;
        float f2 = 0.5f;
        if (hLSCacheInfo.subUrlsCount > 0 && (list = hLSCacheInfo.subTsUrlCachedKeys) != null && !list.isEmpty()) {
            Iterator<String> it = hLSCacheInfo.subTsUrlCachedKeys.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (!TextUtils.isEmpty(AVMDLDataLoader.getInstance().getStringCacheInfo(it.next()))) {
                    i++;
                }
            }
            f2 = 0.5f + ((i * 99.5f) / hLSCacheInfo.subUrlsCount);
        }
        return f2 * f;
    }

    public static HLSCacheInfo getHLSCacheInfo(String str) {
        String str_getHLSCacheInfo = _getHLSCacheInfo(str, CacheFileType.Download.ordinal());
        if (TextUtils.isEmpty(str_getHLSCacheInfo)) {
            return null;
        }
        return HLSCacheInfo.fromJson(str_getHLSCacheInfo);
    }

    public static long getHlsCacheSizeWithoutTs(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return _getHlsCacheSizeWithoutTs(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                Log.w(TAG, "api-native not match: " + e.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return _getHlsCacheSizeWithoutTs(str);
                    } catch (UnsatisfiedLinkError e2) {
                        Log.w(TAG, "api-native not match: " + e2.getMessage());
                    }
                }
            }
        }
        return 0L;
    }

    private static int getKeyType(TsCacheNodeInfo tsCacheNodeInfo) {
        if (tsCacheNodeInfo.version >= 2) {
            return tsCacheNodeInfo.keyType;
        }
        return 0;
    }

    public static TsCacheNodeInfo[] getTsCacheInfos(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return (TsCacheNodeInfo[]) _getTsCacheInfos(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                Log.w(TAG, "api-native not match: " + e.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return (TsCacheNodeInfo[]) _getTsCacheInfos(str);
                    } catch (UnsatisfiedLinkError e2) {
                        Log.w(TAG, "api-native not match: " + e2.getMessage());
                    }
                }
            }
        }
        return null;
    }

    public static boolean isCacheKey(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return _isCacheKey(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                Log.w(TAG, "api-native not match: " + e.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return _isCacheKey(str);
                    } catch (UnsatisfiedLinkError e2) {
                        Log.w(TAG, "api-native not match: " + e2.getMessage());
                    }
                }
            }
        }
        return false;
    }

    public static void removeFileCache(String str, CacheFileType cacheFileType) {
        TsCacheNodeInfo[] tsCacheNodeInfoArrFilterSameKey = filterSameKey(getTsCacheInfos(str, cacheFileType));
        removeHlsCacheWithoutTs(str, cacheFileType);
        if (tsCacheNodeInfoArrFilterSameKey == null) {
            return;
        }
        for (TsCacheNodeInfo tsCacheNodeInfo : tsCacheNodeInfoArrFilterSameKey) {
            if (getKeyType(tsCacheNodeInfo) == 1) {
                removeFileCache(tsCacheNodeInfo.fileKey, cacheFileType);
            } else {
                AVMDLDataLoader.getInstance().removeFileCache(tsCacheNodeInfo.fileKey);
            }
        }
    }

    private static void removeHlsCacheWithoutTs(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                _removeHlsCacheWithoutTs(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                Log.w(TAG, "api-native not match: " + e.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        _removeHlsCacheWithoutTs(str);
                    } catch (UnsatisfiedLinkError e2) {
                        Log.w(TAG, "api-native not match: " + e2.getMessage());
                    }
                }
            }
        }
    }
}
