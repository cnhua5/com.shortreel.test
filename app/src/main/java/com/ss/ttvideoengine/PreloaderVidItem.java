package com.ss.ttvideoengine;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.source.VidPlayAuthTokenSource;
import com.ss.ttvideoengine.source.strategy.CodecStrategy;
import com.ss.ttvideoengine.source.strategy.CodecStrategyAdapter;
import com.ss.ttvideoengine.utils.EngineException;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class PreloaderVidItem {
    private static final String TAG = "PreloaderVidItem";
    public CodecStrategyAdapter mAdapter;
    public int mApiVersion;
    private String mAuthorization;
    public boolean mBoeEnable;

    @Nullable
    private IPreLoaderItemCallBackListener mCallBackListener;
    public int mCdnType;
    public String mCodecType;
    public boolean mDashEnable;
    public boolean mEncryptEnable;
    private PreloaderVidItemFetchListener mFetchEndListener;
    private PreloaderFilePathListener mFilePathListener;
    public boolean mForbidP2p;
    private String mFormatType;
    public int mGearStrategyEnabled;
    public Map<String, Object> mGearStrategyExtraParams;
    public boolean mHlsEnable;
    public boolean mHttpsEnable;
    private String mItemHash;
    public PreloaderVidItemListener mListener;
    private TTVNetClient mNetClient;
    private boolean mOnlyFetchVideoModel;
    public Map<Integer, String> mParams;
    private int mPlayIndexGap;
    public long mPreloadSize;
    public int mPriorityLevel;
    public Resolution mResolution;
    public HashMap<String, Resolution> mResolutionMap;
    public long mStartTimestamp;
    private String mSubTag;
    private String mTag;
    public String mVideoId;

    public PreloaderVidItem(String str, String str2, Resolution resolution, long j, boolean z) {
        this.mVideoId = null;
        Resolution resolution2 = Resolution.Undefine;
        this.mApiVersion = 0;
        this.mCodecType = "h264";
        this.mDashEnable = false;
        this.mHttpsEnable = false;
        this.mForbidP2p = false;
        this.mBoeEnable = false;
        this.mParams = null;
        this.mHlsEnable = false;
        this.mEncryptEnable = false;
        this.mGearStrategyEnabled = 0;
        this.mPriorityLevel = 0;
        this.mAuthorization = null;
        this.mOnlyFetchVideoModel = false;
        this.mNetClient = null;
        this.mListener = null;
        this.mFetchEndListener = null;
        this.mFilePathListener = null;
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mCallBackListener = null;
        this.mStartTimestamp = 0L;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mVideoId = str;
        this.mResolution = resolution;
        this.mPreloadSize = j;
        if (z) {
            this.mCodecType = "h265";
        }
        setAuthorization(str2);
    }

    public String getAuthorization() {
        return this.mAuthorization;
    }

    @Nullable
    public IPreLoaderItemCallBackListener getCallBackListener() {
        return this.mCallBackListener;
    }

    public int getCdnType() {
        return this.mCdnType;
    }

    public PreloaderVidItemFetchListener getFetchEndListener() {
        return this.mFetchEndListener;
    }

    public PreloaderFilePathListener getFilePathListener() {
        return this.mFilePathListener;
    }

    public String getFormatType() {
        return this.mFormatType;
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

    public PreloaderVidItemListener getListener() {
        return this.mListener;
    }

    public TTVNetClient getNetClient() {
        TTVNetClient tTVNetClient = this.mNetClient;
        if (tTVNetClient != null) {
            return tTVNetClient;
        }
        TTVNetClient tTVNetClient2 = TTVideoEngineConfig.gNetClient;
        if (tTVNetClient2 != null) {
            return tTVNetClient2;
        }
        return null;
    }

    public boolean getOnlyFetchVideoModel() {
        return this.mOnlyFetchVideoModel;
    }

    public int getPlayIndexGap() {
        return this.mPlayIndexGap;
    }

    public int getPriorityLevel() {
        return this.mPriorityLevel;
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

    public void setAuthorization(String str) {
        String strOptString;
        TTVideoEngineLog.d(TAG, "setAuthorization:" + str);
        String strBase64Decode = TTHelper.base64Decode(str);
        if (TextUtils.isEmpty(strBase64Decode)) {
            strOptString = "";
        } else {
            try {
                JSONObject jSONObject = new JSONObject(strBase64Decode);
                String strOptString2 = jSONObject.optString("GetPlayInfoToken");
                this.mAuthorization = strOptString2;
                if (TextUtils.isEmpty(strOptString2)) {
                    this.mAuthorization = strBase64Decode;
                }
                strOptString = jSONObject.optString("TokenVersion");
            } catch (JSONException e) {
                e.printStackTrace();
                this.mAuthorization = strBase64Decode;
            }
        }
        if (TextUtils.isEmpty(strOptString) || !strOptString.equals("V2")) {
            this.mApiVersion = 2;
        } else {
            this.mApiVersion = 4;
        }
    }

    public void setCallBackListener(@Nullable IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener) {
        this.mCallBackListener = iPreLoaderItemCallBackListener;
    }

    public void setCdnType(int i) {
        if (FeatureManager.hasPermission("pcdn")) {
            this.mCdnType = i;
        }
    }

    public void setFetchEndListener(PreloaderVidItemFetchListener preloaderVidItemFetchListener) {
        this.mFetchEndListener = preloaderVidItemFetchListener;
    }

    public void setFilePathListener(PreloaderFilePathListener preloaderFilePathListener) {
        this.mFilePathListener = preloaderFilePathListener;
    }

    public void setFormatType(String str) {
        this.mFormatType = str;
    }

    public void setListener(PreloaderVidItemListener preloaderVidItemListener) {
        this.mListener = preloaderVidItemListener;
    }

    public void setNetworkClient(TTVNetClient tTVNetClient) {
        this.mNetClient = tTVNetClient;
    }

    public void setOnlyFetchVideoModel(boolean z) {
        this.mOnlyFetchVideoModel = z;
    }

    public void setPlayIndexGap(int i) {
        this.mPlayIndexGap = i;
    }

    public void setPriorityLevel(int i) {
        this.mPriorityLevel = i;
    }

    public void setResolutionMap(HashMap<String, Resolution> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.mResolutionMap = map;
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

    public PreloaderVidItem(String str, String str2, Resolution resolution, long j, String str3) {
        this.mVideoId = null;
        Resolution resolution2 = Resolution.Undefine;
        this.mApiVersion = 0;
        this.mDashEnable = false;
        this.mHttpsEnable = false;
        this.mForbidP2p = false;
        this.mBoeEnable = false;
        this.mParams = null;
        this.mHlsEnable = false;
        this.mEncryptEnable = false;
        this.mGearStrategyEnabled = 0;
        this.mPriorityLevel = 0;
        this.mAuthorization = null;
        this.mOnlyFetchVideoModel = false;
        this.mNetClient = null;
        this.mListener = null;
        this.mFetchEndListener = null;
        this.mFilePathListener = null;
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mCallBackListener = null;
        this.mStartTimestamp = 0L;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mVideoId = str;
        this.mResolution = resolution;
        this.mPreloadSize = j;
        this.mCodecType = str3;
        setAuthorization(str2);
    }

    public PreloaderVidItem(String str, String str2, boolean z) {
        this.mVideoId = null;
        this.mResolution = Resolution.SuperHigh;
        this.mPreloadSize = 0L;
        this.mApiVersion = 0;
        this.mCodecType = "h264";
        this.mDashEnable = false;
        this.mHttpsEnable = false;
        this.mForbidP2p = false;
        this.mBoeEnable = false;
        this.mParams = null;
        this.mHlsEnable = false;
        this.mEncryptEnable = false;
        this.mGearStrategyEnabled = 0;
        this.mPriorityLevel = 0;
        this.mAuthorization = null;
        this.mOnlyFetchVideoModel = false;
        this.mNetClient = null;
        this.mListener = null;
        this.mFetchEndListener = null;
        this.mFilePathListener = null;
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mCallBackListener = null;
        this.mStartTimestamp = 0L;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mVideoId = str;
        setAuthorization(str2);
        this.mOnlyFetchVideoModel = z;
    }

    public PreloaderVidItem(VidPlayAuthTokenSource vidPlayAuthTokenSource, long j) {
        this.mVideoId = null;
        this.mResolution = Resolution.SuperHigh;
        this.mPreloadSize = 0L;
        this.mApiVersion = 0;
        this.mCodecType = "h264";
        this.mDashEnable = false;
        this.mHttpsEnable = false;
        this.mForbidP2p = false;
        this.mBoeEnable = false;
        this.mParams = null;
        this.mHlsEnable = false;
        this.mEncryptEnable = false;
        this.mGearStrategyEnabled = 0;
        this.mPriorityLevel = 0;
        this.mAuthorization = null;
        this.mOnlyFetchVideoModel = false;
        this.mNetClient = null;
        this.mListener = null;
        this.mFetchEndListener = null;
        this.mFilePathListener = null;
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mCallBackListener = null;
        this.mStartTimestamp = 0L;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mVideoId = vidPlayAuthTokenSource.vid();
        this.mResolution = vidPlayAuthTokenSource.resolution();
        this.mPreloadSize = j;
        CodecStrategyAdapter codecStrategyAdapter = new CodecStrategyAdapter(new CodecStrategyAdapter.PreloadSourceSetter() { // from class: com.ss.ttvideoengine.PreloaderVidItem.1
            @Override // com.ss.ttvideoengine.source.strategy.CodecStrategyAdapter.PreloadSourceSetter, com.ss.ttvideoengine.source.strategy.CodecStrategyAdapter.SourceSetter
            public void setVideoID(String str, String str2, Resolution resolution, @Nullable String str3, @Nullable CodecStrategy.Dimension dimension) {
                super.setVideoID(str, str2, resolution, str3, dimension);
                PreloaderVidItem preloaderVidItem = PreloaderVidItem.this;
                preloaderVidItem.mVideoId = str;
                preloaderVidItem.setAuthorization(str2);
                if (dimension != null) {
                    PreloaderVidItem.this.mCodecType = dimension.encodeType;
                } else if (str3 != null) {
                    PreloaderVidItem.this.mCodecType = str3;
                } else {
                    PreloaderVidItem.this.mCodecType = null;
                }
                if (resolution != null) {
                    PreloaderVidItem.this.mResolution = resolution;
                }
            }
        });
        this.mAdapter = codecStrategyAdapter;
        try {
            codecStrategyAdapter.setStrategySource(vidPlayAuthTokenSource);
        } catch (EngineException e) {
            e.printStackTrace();
        }
    }

    public PreloaderVidItem(String str, Resolution resolution, long j, boolean z) {
        this.mVideoId = null;
        Resolution resolution2 = Resolution.Undefine;
        this.mApiVersion = 0;
        this.mCodecType = "h264";
        this.mDashEnable = false;
        this.mHttpsEnable = false;
        this.mForbidP2p = false;
        this.mBoeEnable = false;
        this.mParams = null;
        this.mHlsEnable = false;
        this.mEncryptEnable = false;
        this.mGearStrategyEnabled = 0;
        this.mPriorityLevel = 0;
        this.mAuthorization = null;
        this.mOnlyFetchVideoModel = false;
        this.mNetClient = null;
        this.mListener = null;
        this.mFetchEndListener = null;
        this.mFilePathListener = null;
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mCallBackListener = null;
        this.mStartTimestamp = 0L;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mVideoId = str;
        this.mResolution = resolution;
        this.mPreloadSize = j;
        if (z) {
            this.mCodecType = "h265";
        }
    }

    public PreloaderVidItem(String str, Resolution resolution, long j, String str2) {
        this.mVideoId = null;
        Resolution resolution2 = Resolution.Undefine;
        this.mApiVersion = 0;
        this.mDashEnable = false;
        this.mHttpsEnable = false;
        this.mForbidP2p = false;
        this.mBoeEnable = false;
        this.mParams = null;
        this.mHlsEnable = false;
        this.mEncryptEnable = false;
        this.mGearStrategyEnabled = 0;
        this.mPriorityLevel = 0;
        this.mAuthorization = null;
        this.mOnlyFetchVideoModel = false;
        this.mNetClient = null;
        this.mListener = null;
        this.mFetchEndListener = null;
        this.mFilePathListener = null;
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mCallBackListener = null;
        this.mStartTimestamp = 0L;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mVideoId = str;
        this.mResolution = resolution;
        this.mPreloadSize = j;
        this.mCodecType = str2;
    }

    public PreloaderVidItem(String str, Resolution resolution, long j, boolean z, boolean z2) {
        this.mVideoId = null;
        Resolution resolution2 = Resolution.Undefine;
        this.mApiVersion = 0;
        this.mCodecType = "h264";
        this.mDashEnable = false;
        this.mHttpsEnable = false;
        this.mForbidP2p = false;
        this.mBoeEnable = false;
        this.mParams = null;
        this.mHlsEnable = false;
        this.mEncryptEnable = false;
        this.mGearStrategyEnabled = 0;
        this.mPriorityLevel = 0;
        this.mAuthorization = null;
        this.mOnlyFetchVideoModel = false;
        this.mNetClient = null;
        this.mListener = null;
        this.mFetchEndListener = null;
        this.mFilePathListener = null;
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mCallBackListener = null;
        this.mStartTimestamp = 0L;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mVideoId = str;
        this.mResolution = resolution;
        this.mPreloadSize = j;
        if (z) {
            this.mCodecType = "h265";
        }
        this.mForbidP2p = z2;
    }

    public PreloaderVidItem(String str, Resolution resolution, long j, String str2, boolean z) {
        this.mVideoId = null;
        Resolution resolution2 = Resolution.Undefine;
        this.mApiVersion = 0;
        this.mDashEnable = false;
        this.mHttpsEnable = false;
        this.mBoeEnable = false;
        this.mParams = null;
        this.mHlsEnable = false;
        this.mEncryptEnable = false;
        this.mGearStrategyEnabled = 0;
        this.mPriorityLevel = 0;
        this.mAuthorization = null;
        this.mOnlyFetchVideoModel = false;
        this.mNetClient = null;
        this.mListener = null;
        this.mFetchEndListener = null;
        this.mFilePathListener = null;
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mCallBackListener = null;
        this.mStartTimestamp = 0L;
        this.mItemHash = null;
        this.mFormatType = null;
        this.mVideoId = str;
        this.mResolution = resolution;
        this.mPreloadSize = j;
        this.mCodecType = str2;
        this.mForbidP2p = z;
    }
}
