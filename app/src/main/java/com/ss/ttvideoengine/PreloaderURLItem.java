package com.ss.ttvideoengine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.source.DirectUrlSource;
import com.ss.ttvideoengine.source.strategy.CodecStrategy;
import com.ss.ttvideoengine.source.strategy.CodecStrategyAdapter;
import com.ss.ttvideoengine.utils.EngineException;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class PreloaderURLItem {
    private static final String TAG = "PreloaderURLItem";
    public CodecStrategyAdapter mAdapter;

    @Nullable
    private IPreLoaderItemCallBackListener mCallBackListener;
    private int mCdnType;
    private boolean mEnableHlsProxy;

    @Nullable
    private String mFilePath;
    private String mFormatType;
    private String mGroupId;

    @Nullable
    private HashMap<String, String> mHeaders;
    private String mItemHash;

    @Nullable
    private String mKey;
    private int mPlayIndexGap;
    private long mPreloadFooterSize;
    private long mPreloadSize;
    private int mPriorityLevel;

    @Nullable
    private DataLoaderResourceProvider mProvider;
    public long mStartTimestamp;
    private String mSubTag;
    private String mTag;
    private String[] mUrlExpireTimes;

    @Nullable
    private String[] mUrls;
    private int mUseOriginalUrlEncode;

    @Nullable
    private String mVideoId;

    public PreloaderURLItem(String str, @Nullable String str2, long j, String[] strArr, String str3) {
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mGroupId = "";
        this.mPreloadFooterSize = 0L;
        this.mStartTimestamp = 0L;
        this.mPriorityLevel = 0;
        this.mUseOriginalUrlEncode = -1;
        this.mUrlExpireTimes = null;
        this.mProvider = null;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mEnableHlsProxy = false;
        this.mCallBackListener = null;
        this.mHeaders = null;
        this.mKey = str;
        this.mVideoId = str2;
        this.mPreloadSize = j;
        this.mUrls = strArr;
        this.mFilePath = str3;
    }

    public HashMap<String, String> customHeaders() {
        return this.mHeaders;
    }

    @Nullable
    public IPreLoaderItemCallBackListener getCallBackListener() {
        return this.mCallBackListener;
    }

    public int getCdnType() {
        return this.mCdnType;
    }

    public boolean getEnableHlsProxy() {
        return this.mEnableHlsProxy;
    }

    @Nullable
    public String getFilePath() {
        return this.mFilePath;
    }

    public String getFormatType() {
        return this.mFormatType;
    }

    public String getGroupId() {
        return this.mGroupId;
    }

    public synchronized String getHash() {
        try {
            if (this.mItemHash == null) {
                this.mItemHash = String.valueOf(hashCode());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mItemHash;
    }

    @Nullable
    public String getKey() {
        return this.mKey;
    }

    public int getPlayIndexGap() {
        return this.mPlayIndexGap;
    }

    public long getPreloadFooterSize() {
        return this.mPreloadFooterSize;
    }

    public long getPreloadSize() {
        return this.mPreloadSize;
    }

    public int getPriorityLevel() {
        return this.mPriorityLevel;
    }

    @Nullable
    public DataLoaderResourceProvider getProvider() {
        return this.mProvider;
    }

    public long getStartTimestamp() {
        return this.mStartTimestamp;
    }

    public String getSubTag() {
        return this.mSubTag;
    }

    public String getTag() {
        return this.mTag;
    }

    public String[] getUrlExpireTimes() {
        return this.mUrlExpireTimes;
    }

    @Nullable
    public String[] getUrls() {
        return this.mUrls;
    }

    public int getUseOriginalUrlEncode() {
        return this.mUseOriginalUrlEncode;
    }

    @Nullable
    public String getVideoId() {
        return this.mVideoId;
    }

    public void setCallBackListener(@Nullable IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener) {
        this.mCallBackListener = iPreLoaderItemCallBackListener;
    }

    public void setCdnType(int i) {
        if (FeatureManager.hasPermission("pcdn")) {
            this.mCdnType = i;
        }
    }

    public void setCustomHeader(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mHeaders == null) {
            this.mHeaders = new HashMap<>();
        }
        this.mHeaders.put(str.substring(0, 1).toUpperCase() + str.substring(1), str2);
    }

    public void setEnableHlsProxy(boolean z) {
        this.mEnableHlsProxy = z;
    }

    public void setFormatType(String str) {
        this.mFormatType = str;
    }

    public void setGroupId(String str) {
        this.mGroupId = str;
    }

    public void setKey(@Nullable String str) {
        this.mKey = str;
    }

    public void setPlayIndexGap(int i) {
        this.mPlayIndexGap = i;
    }

    public void setPreloadFooterSize(long j) {
        this.mPreloadFooterSize = j;
    }

    public void setPriorityLevel(int i) {
        this.mPriorityLevel = i;
    }

    public void setProvider(@Nullable DataLoaderResourceProvider dataLoaderResourceProvider) {
        this.mProvider = dataLoaderResourceProvider;
    }

    public void setStartTimestamp(long j) {
        this.mStartTimestamp = j;
    }

    public void setSubTag(String str) {
        this.mSubTag = str;
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    public void setUseOriginalUrlEncode(int i) {
        this.mUseOriginalUrlEncode = i;
    }

    public PreloaderURLItem(String str, @Nullable String str2, long j, String[] strArr) {
        this.mFilePath = null;
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mGroupId = "";
        this.mPreloadFooterSize = 0L;
        this.mStartTimestamp = 0L;
        this.mPriorityLevel = 0;
        this.mUseOriginalUrlEncode = -1;
        this.mUrlExpireTimes = null;
        this.mProvider = null;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mEnableHlsProxy = false;
        this.mCallBackListener = null;
        this.mHeaders = null;
        this.mKey = str;
        this.mVideoId = str2;
        this.mPreloadSize = j;
        this.mUrls = strArr;
    }

    public PreloaderURLItem(@Nullable String str, long j, String[] strArr, String str2) {
        this.mKey = null;
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mGroupId = "";
        this.mPreloadFooterSize = 0L;
        this.mStartTimestamp = 0L;
        this.mPriorityLevel = 0;
        this.mUseOriginalUrlEncode = -1;
        this.mUrlExpireTimes = null;
        this.mProvider = null;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mEnableHlsProxy = false;
        this.mCallBackListener = null;
        this.mHeaders = null;
        this.mFilePath = str2;
        this.mVideoId = str;
        this.mPreloadSize = j;
        this.mUrls = strArr;
    }

    public PreloaderURLItem(@NonNull DirectUrlSource directUrlSource, long j) {
        this.mKey = null;
        this.mFilePath = null;
        this.mVideoId = null;
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mGroupId = "";
        this.mPreloadSize = 0L;
        this.mPreloadFooterSize = 0L;
        this.mStartTimestamp = 0L;
        this.mPriorityLevel = 0;
        this.mUseOriginalUrlEncode = -1;
        this.mUrls = null;
        this.mUrlExpireTimes = null;
        this.mProvider = null;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mEnableHlsProxy = false;
        this.mCallBackListener = null;
        this.mHeaders = null;
        this.mVideoId = directUrlSource.vid();
        this.mPreloadSize = j;
        CodecStrategyAdapter codecStrategyAdapter = new CodecStrategyAdapter(new CodecStrategyAdapter.PreloadSourceSetter() { // from class: com.ss.ttvideoengine.PreloaderURLItem.1
            @Override // com.ss.ttvideoengine.source.strategy.CodecStrategyAdapter.PreloadSourceSetter, com.ss.ttvideoengine.source.strategy.CodecStrategyAdapter.SourceSetter
            public void setDirectUrl(String str, DirectUrlSource.UrlItem urlItem, @Nullable CodecStrategy.Dimension dimension, boolean z) {
                super.setDirectUrl(str, urlItem, dimension, z);
                PreloaderURLItem.this.mKey = urlItem.getCacheKey();
                PreloaderURLItem.this.mUrls = urlItem.getUrls();
                PreloaderURLItem.this.mUrlExpireTimes = urlItem.getUrlExpires();
            }
        });
        this.mAdapter = codecStrategyAdapter;
        try {
            codecStrategyAdapter.setStrategySource(directUrlSource);
        } catch (EngineException e) {
            e.printStackTrace();
        }
    }

    public PreloaderURLItem(String str, @Nullable String str2, long j, DataLoaderResourceProvider dataLoaderResourceProvider, String str3) {
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mGroupId = "";
        this.mPreloadFooterSize = 0L;
        this.mStartTimestamp = 0L;
        this.mPriorityLevel = 0;
        this.mUseOriginalUrlEncode = -1;
        this.mUrls = null;
        this.mUrlExpireTimes = null;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mEnableHlsProxy = false;
        this.mCallBackListener = null;
        this.mHeaders = null;
        this.mProvider = dataLoaderResourceProvider;
        this.mVideoId = str2;
        this.mPreloadSize = j;
        this.mKey = str;
        this.mFilePath = str3;
    }
}
