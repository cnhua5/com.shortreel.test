package com.ss.ttvideoengine.strategy.refresh;

import androidx.annotation.NonNull;
import com.ss.mediakit.fetcher.AVMDLURLFetcherInterface;
import com.ss.mediakit.fetcher.AVMDLURLFetcherListener;
import com.ss.ttvideoengine.strategy.refresh.TTVideoEngineFetcher;
import com.ss.ttvideoengine.strategy.refresh.TTVideoEngineUrlFetcher;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* loaded from: classes7.dex */
class MDLURLFetcher implements AVMDLURLFetcherInterface {
    private static final int CALLBACK_RESULT_ERROR = -1;
    private static final int CALLBACK_RESULT_SUCCESS = 0;
    private static final int FETCHER_STATE_ERROR = 3;
    private static final int FETCHER_STATE_INIT = 0;
    private static final int FETCHER_STATE_RELEASED = 4;
    private static final int FETCHER_STATE_STARTED = 1;
    private static final int FETCHER_STATE_SUCCESS = 2;
    private static final int RESULT_ASYNC_CALLBACK = 0;
    private static final int RESULT_SYNC_ERROR = -1;
    private static final int RESULT_SYNC_GET = 1;
    private SourceRefreshFetcher mFetcher;
    private final String mLogcatTag;
    private int mState;
    private final TTVideoEngineSourceRefreshStrategy mStrategy;

    public MDLURLFetcher(TTVideoEngineSourceRefreshStrategy tTVideoEngineSourceRefreshStrategy) {
        this.mStrategy = tTVideoEngineSourceRefreshStrategy;
        String str = tTVideoEngineSourceRefreshStrategy.logcatTag() + ".MDLURLFetcher@" + Integer.toHexString(hashCode());
        this.mLogcatTag = str;
        TTVideoEngineLog.d(str, "construction");
    }

    private int _start(String str, String str2, String str3, final AVMDLURLFetcherListener aVMDLURLFetcherListener) {
        synchronized (this) {
            try {
                if (this.mState != 0) {
                    return -1;
                }
                if (aVMDLURLFetcherListener == null || this.mStrategy.isReleased() || TTVideoEngineSourceRefreshStrategy.getUrlFetcherFactory() == null) {
                    return -1;
                }
                synchronized (this) {
                    setState(1);
                    this.mFetcher = new SourceRefreshFetcher(this.mStrategy);
                }
                final TTVideoEngineUrlFetcher.UrlRequest urlRequest = new TTVideoEngineUrlFetcher.UrlRequest(str, str2, str3);
                this.mFetcher.fetch(urlRequest, new TTVideoEngineFetcher.Callback<TTVideoEngineUrlFetcher.UrlResult>() { // from class: com.ss.ttvideoengine.strategy.refresh.MDLURLFetcher.1
                    @Override // com.ss.ttvideoengine.strategy.refresh.TTVideoEngineFetcher.Callback
                    public void onError(int i, String str4) {
                        MDLURLFetcher.this.notifyError(aVMDLURLFetcherListener, urlRequest, i, str4);
                    }

                    @Override // com.ss.ttvideoengine.strategy.refresh.TTVideoEngineFetcher.Callback
                    public void onSuccess(@NonNull TTVideoEngineUrlFetcher.UrlResult urlResult) {
                        MDLURLFetcher.this.notifySuccess(aVMDLURLFetcherListener, urlRequest, urlResult);
                    }
                });
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String mapResult(int i) {
        if (i == -1) {
            return "sync_error";
        }
        if (i == 0) {
            return "async_callback";
        }
        if (i == 1) {
            return "sync_get";
        }
        throw new IllegalArgumentException("result:" + i);
    }

    private static String mapState(int i) {
        if (i == 0) {
            return "init";
        }
        if (i == 1) {
            return "started";
        }
        if (i == 2) {
            return "success";
        }
        if (i == 3) {
            return "error";
        }
        if (i == 4) {
            return "released";
        }
        throw new IllegalArgumentException("state:" + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyError(@NonNull AVMDLURLFetcherListener aVMDLURLFetcherListener, @NonNull TTVideoEngineUrlFetcher.UrlRequest urlRequest, int i, String str) {
        synchronized (this) {
            try {
                if (this.mState != 1) {
                    return;
                }
                TTVideoEngineLog.d(this.mLogcatTag, "notifyError vid:" + urlRequest.vid + " cacheKey:" + urlRequest.cacheKey + " oldUrl:" + urlRequest.url + " errorCode:" + i + " errorMsg:" + str);
                aVMDLURLFetcherListener.onCompletion(-1, urlRequest.vid, urlRequest.cacheKey, null);
                synchronized (this) {
                    setState(3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifySuccess(@NonNull AVMDLURLFetcherListener aVMDLURLFetcherListener, @NonNull TTVideoEngineUrlFetcher.UrlRequest urlRequest, @NonNull TTVideoEngineUrlFetcher.UrlResult urlResult) {
        synchronized (this) {
            try {
                if (this.mState != 1) {
                    return;
                }
                TTVideoEngineLog.d(this.mLogcatTag, "notifySuccess vid:" + urlRequest.vid + " cacheKey:" + urlRequest.cacheKey + " oldUrl:" + urlRequest.url + " newUrl:" + urlResult.url + " expireTime:" + urlResult.expireTimeInMS);
                aVMDLURLFetcherListener.onCompletion(0, urlRequest.vid, urlRequest.cacheKey, new String[]{urlResult.url});
                synchronized (this) {
                    setState(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void setState(int i) {
        int i2 = this.mState;
        this.mState = i;
        TTVideoEngineLog.d(this.mLogcatTag, "setState " + mapState(i2) + " -> " + mapState(this.mState));
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public void close() {
        synchronized (this) {
            try {
                if (this.mState != 1) {
                    return;
                }
                SourceRefreshFetcher sourceRefreshFetcher = this.mFetcher;
                TTVideoEngineLog.d(this.mLogcatTag, "close " + mapState(this.mState));
                if (sourceRefreshFetcher != null) {
                    sourceRefreshFetcher.cancel();
                }
                synchronized (this) {
                    setState(4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public String[] getURLs() {
        TTVideoEngineLog.e(this.mLogcatTag, "getURLs null " + mapState(this.mState));
        return null;
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public int start(String str, String str2, String str3, AVMDLURLFetcherListener aVMDLURLFetcherListener) {
        TTVideoEngineLog.d(this.mLogcatTag, "start start " + str + " -> " + str2 + " -> " + str3);
        int i_start = _start(str, str2, str3, aVMDLURLFetcherListener);
        TTVideoEngineLog.d(this.mLogcatTag, "start return " + mapResult(i_start) + " -> " + str + " -> " + str2 + " -> " + str3);
        return i_start;
    }
}
