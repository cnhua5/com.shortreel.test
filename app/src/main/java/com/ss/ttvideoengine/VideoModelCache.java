package com.ss.ttvideoengine;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.ttvideoengine.model.SubInfo;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.HttpUrl;

/* loaded from: classes7.dex */
public class VideoModelCache {
    public static final int CACHE_NB = 100;
    private static final int TIME_OUT = 3600;
    private static final List<String> TOB_VIDEO_MODEL_KEYS = Arrays.asList(TTVideoEngineInterface.PLAY_API_KEY_ACTION, "Version", "Vid", SubInfo.KEY_FORMAT, "Codec", "Definition", "Quality", "FileType", "Ssl", "NeedThumbs", "NeedBarrageMask", "HDRDefinition", "UnionInfo", "DrmExpireTimestamp", "PlayScene");
    private static int mCacheNB = 100;
    private static VideoModelCache mInstance = null;
    private static int mTimeOutSetByUser = -1;
    private ConcurrentHashMap<String, VideoModelCacheInfo> mVideoModelCache = new ConcurrentHashMap<>();

    public static class VideoModelCacheInfo {
        public VideoModel model = null;
        public long modelGotTime = 0;
        public boolean isExpired = false;
    }

    public static VideoModelCache getInstance() {
        if (mInstance == null) {
            synchronized (VideoModelCache.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new VideoModelCache();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    private String getVideoModelCacheKey(String str, String str2) {
        return InfoWrapper.isEnableVideoModelCacheKeyOpt() ? getVideoModelCacheKeyForTob(str, str2) : getVideoModelCacheKeyForInner(str, str2);
    }

    private String getVideoModelCacheKeyForInner(String str, String str2) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        String strSubstring4;
        String strSubstring5;
        String strSubstring6;
        String strSubstring7;
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        String strSubstring8 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = str2.split("[?]");
        if (strArrSplit.length >= 2) {
            strSubstring2 = null;
            strSubstring3 = null;
            strSubstring4 = null;
            strSubstring5 = null;
            strSubstring6 = null;
            strSubstring7 = null;
            strSubstring = null;
            for (String str3 : strArrSplit[1].split("&")) {
                int iIndexOf = str3.indexOf(TTVideoEngineInterface.PLAY_API_KEY_CODEC);
                if (iIndexOf == 0) {
                    strSubstring8 = str3.substring(iIndexOf + 11);
                } else {
                    int iIndexOf2 = str3.indexOf("CodecType");
                    if (iIndexOf2 == 0) {
                        strSubstring8 = str3.substring(iIndexOf2 + 10);
                    } else {
                        int iIndexOf3 = str3.indexOf("Codec");
                        if (iIndexOf3 == 0) {
                            strSubstring8 = str3.substring(iIndexOf3 + 6);
                        } else {
                            int iIndexOf4 = str3.indexOf("format_type");
                            if (iIndexOf4 == 0) {
                                strSubstring = str3.substring(iIndexOf4 + 12);
                            } else {
                                int iIndexOf5 = str3.indexOf("FormatType");
                                if (iIndexOf5 == 0) {
                                    strSubstring = str3.substring(iIndexOf5 + 11);
                                } else {
                                    int iIndexOf6 = str3.indexOf(SubInfo.KEY_FORMAT);
                                    if (iIndexOf6 == 0) {
                                        strSubstring = str3.substring(iIndexOf6 + 7);
                                    } else {
                                        int iIndexOf7 = str3.indexOf(TTVideoEngineInterface.PLAY_API_KEY_PTOKEN);
                                        if (iIndexOf7 == 0) {
                                            strSubstring2 = str3.substring(iIndexOf7 + 7);
                                        } else {
                                            int iIndexOf8 = str3.indexOf("PToken");
                                            if (iIndexOf8 == 0) {
                                                strSubstring2 = str3.substring(iIndexOf8 + 7);
                                            } else {
                                                int iIndexOf9 = str3.indexOf(TTVideoEngineInterface.PLAY_API_KEY_SSL);
                                                if (iIndexOf9 == 0) {
                                                    strSubstring3 = str3.substring(iIndexOf9 + 4);
                                                } else {
                                                    int iIndexOf10 = str3.indexOf("Ssl");
                                                    if (iIndexOf10 == 0) {
                                                        strSubstring3 = str3.substring(iIndexOf10 + 4);
                                                    } else {
                                                        int iIndexOf11 = str3.indexOf("HDRDefinition");
                                                        if (iIndexOf11 == 0) {
                                                            strSubstring4 = str3.substring(iIndexOf11 + 14);
                                                        } else {
                                                            int iIndexOf12 = str3.indexOf("FileType");
                                                            if (iIndexOf12 == 0) {
                                                                strSubstring5 = str3.substring(iIndexOf12 + 9);
                                                            } else if (str3.indexOf("UnionInfo") == 0) {
                                                                strSubstring6 = str3.substring(10);
                                                            } else if (str3.indexOf("DrmExpireTimestamp") == 0) {
                                                                strSubstring7 = str3.substring(19);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            strSubstring = null;
            strSubstring2 = null;
            strSubstring3 = null;
            strSubstring4 = null;
            strSubstring5 = null;
            strSubstring6 = null;
            strSubstring7 = null;
        }
        sb.append(str);
        if (!TextUtils.isEmpty(strSubstring8)) {
            sb.append(String.format("/%s", strSubstring8));
        }
        if (!TextUtils.isEmpty(strSubstring)) {
            sb.append(String.format("/%s", strSubstring));
        }
        if (!TextUtils.isEmpty(strSubstring2)) {
            sb.append(String.format("/%s", strSubstring2));
        }
        if (!TextUtils.isEmpty(strSubstring3)) {
            sb.append(String.format("/%s", strSubstring3));
        }
        if (!TextUtils.isEmpty(strSubstring4)) {
            sb.append(String.format("/%s", "hdr_" + strSubstring4));
        }
        if (!TextUtils.isEmpty(strSubstring5)) {
            sb.append(String.format("/%s", strSubstring5));
        }
        if (!TextUtils.isEmpty(strSubstring6)) {
            sb.append(String.format("/%s", strSubstring6));
        }
        if (!TextUtils.isEmpty(strSubstring7)) {
            sb.append(String.format("/%s", strSubstring7));
        }
        return sb.toString();
    }

    private String getVideoModelCacheKeyForTob(String str, String str2) {
        HttpUrl httpUrl;
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        if (TextUtils.isEmpty(str) || (httpUrl = HttpUrl.parse(str2)) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str3 : TOB_VIDEO_MODEL_KEYS) {
            String strQueryParameter = httpUrl.queryParameter(str3);
            if (!TextUtils.isEmpty(strQueryParameter)) {
                sb.append(str3);
                sb.append("=");
                sb.append(strQueryParameter);
                sb.append("&");
            }
        }
        return sb.toString();
    }

    public synchronized void clear() {
        mTimeOutSetByUser = -1;
        mCacheNB = 100;
        ConcurrentHashMap<String, VideoModelCacheInfo> concurrentHashMap = this.mVideoModelCache;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
    }

    public synchronized VideoModelCacheInfo get(String str, String str2) {
        try {
            if (this.mVideoModelCache != null) {
                String videoModelCacheKey = getVideoModelCacheKey(str, str2);
                if (TextUtils.isEmpty(videoModelCacheKey)) {
                    return null;
                }
                VideoModelCacheInfo videoModelCacheInfo = this.mVideoModelCache.get(videoModelCacheKey);
                if (videoModelCacheInfo != null) {
                    int videoRefInt = mTimeOutSetByUser;
                    if (videoRefInt <= 0) {
                        VideoModel videoModel = videoModelCacheInfo.model;
                        videoRefInt = videoModel != null ? videoModel.getVideoRefInt(3) + 3300 : 3600;
                    }
                    if (SystemClock.elapsedRealtime() - videoModelCacheInfo.modelGotTime > videoRefInt * 1000) {
                        videoModelCacheInfo.isExpired = true;
                    } else {
                        videoModelCacheInfo.isExpired = false;
                    }
                    return videoModelCacheInfo;
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void put(String str, String str2, VideoModel videoModel) {
        if (this.mVideoModelCache != null && str != null && str2 != null) {
            VideoModelCacheInfo videoModelCacheInfo = new VideoModelCacheInfo();
            videoModelCacheInfo.model = videoModel;
            videoModelCacheInfo.modelGotTime = SystemClock.elapsedRealtime();
            put(str, str2, videoModelCacheInfo);
        }
    }

    public synchronized void remove(String str, String str2) {
        if (this.mVideoModelCache != null) {
            String videoModelCacheKey = getVideoModelCacheKey(str, str2);
            if (TextUtils.isEmpty(videoModelCacheKey)) {
            } else {
                this.mVideoModelCache.remove(videoModelCacheKey);
            }
        }
    }

    public void setCacheNb(int i) {
        mCacheNB = i;
    }

    public void setTimeOutInSec(int i) {
        mTimeOutSetByUser = i;
    }

    public synchronized void put(String str, String str2, VideoModelCacheInfo videoModelCacheInfo) {
        try {
            String videoModelCacheKey = getVideoModelCacheKey(str, str2);
            if (TextUtils.isEmpty(videoModelCacheKey)) {
                return;
            }
            this.mVideoModelCache.put(videoModelCacheKey, videoModelCacheInfo);
            if (this.mVideoModelCache.size() > mCacheNB) {
                long j = Long.MAX_VALUE;
                String key = null;
                for (Map.Entry<String, VideoModelCacheInfo> entry : this.mVideoModelCache.entrySet()) {
                    long j2 = entry.getValue().modelGotTime;
                    if (j2 < j) {
                        key = entry.getKey();
                        j = j2;
                    }
                }
                if (key != null) {
                    this.mVideoModelCache.remove(key);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
