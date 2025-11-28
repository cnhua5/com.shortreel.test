package com.bytedance.vcloud.cacheModule;

import com.bytedance.vcloud.cacheModule.utils.CmLog;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class CacheSettings {
    private static final String TAG = "CacheSettings";
    private IExchangeUrlCallback mExchangeUrlCallback;
    private IExchangeUrlCallbackV2 mExchangeUrlCallbackV2;
    private IGenerateFileKeyCallback mGenerateFileKeyCallback;
    private final Map<OptionKey, String> mStrOptionMap;

    public static class CacheSettingsHandler {
        public static CacheSettings sInstance = new CacheSettings();

        private CacheSettingsHandler() {
        }
    }

    public static class DstExchangeUrlInfo {
        public boolean keyChanged = false;
        public String keyTagLine = null;
        public String url;
    }

    public static class ExchangeUrlInfo {
        public static int UrlType_Hls = 0;
        public static int UrlType_Key = 2;
        public static int UrlType_Ts = 1;
        public String id;
        public boolean tsEncrypted;
        public int tsUrlIndex;
        public String url;
        public int urlType;
    }

    @Deprecated
    public interface IExchangeUrlCallback {
        String exchangeUrl(String str);
    }

    public interface IGenerateFileKeyCallback {
        String generateFileKey(String str, String str2, Map<String, String> map);
    }

    public static class OptionKey {
        private int mValue;
        public static final OptionKey CACHE_DIR = new OptionKey(0);
        public static final OptionKey DOWNLOAD_DIR = new OptionKey(1);
        public static final OptionKey ENABLE_PRELOAD_FIRST_TS = new OptionKey(2);
        public static final OptionKey ENABLE_PRELOAD_ALL_TS = new OptionKey(3);

        private OptionKey(int i) {
            this.mValue = i;
        }

        public int value() {
            return this.mValue;
        }
    }

    static {
        CacheModuleLoader.loadLibrary();
    }

    private native void _setExchangeUrlCb(boolean z);

    private native void _setGenerateFileKeyCb(boolean z);

    private native void _setStringOption(int i, String str);

    @CalledByNative
    private static String exchangeUrlCB(String str) {
        IExchangeUrlCallback iExchangeUrlCallback = getInstance().mExchangeUrlCallback;
        if (iExchangeUrlCallback == null) {
            return null;
        }
        return iExchangeUrlCallback.exchangeUrl(str);
    }

    @CalledByNative
    private static String exchangeUrlCBInfo(Object obj) {
        IExchangeUrlCallback iExchangeUrlCallback;
        ExchangeUrlInfo exchangeUrlInfo = (ExchangeUrlInfo) obj;
        if (exchangeUrlInfo == null || (iExchangeUrlCallback = getInstance().mExchangeUrlCallback) == null) {
            return null;
        }
        return iExchangeUrlCallback.exchangeUrl(exchangeUrlInfo.url);
    }

    @CalledByNative
    private static Object exchangeUrlCBInfoV2(Object obj) {
        ExchangeUrlInfo exchangeUrlInfo = (ExchangeUrlInfo) obj;
        if (exchangeUrlInfo == null) {
            return null;
        }
        CacheSettings cacheSettings = getInstance();
        IExchangeUrlCallbackV2 iExchangeUrlCallbackV2 = cacheSettings.mExchangeUrlCallbackV2;
        if (iExchangeUrlCallbackV2 != null) {
            if (iExchangeUrlCallbackV2.mExchangeUrlVer == 2) {
                return cacheSettings.mExchangeUrlCallbackV2.exchangeUrl2(exchangeUrlInfo);
            }
            DstExchangeUrlInfo dstExchangeUrlInfo = new DstExchangeUrlInfo();
            dstExchangeUrlInfo.url = cacheSettings.mExchangeUrlCallbackV2.exchangeUrl(exchangeUrlInfo);
            return dstExchangeUrlInfo;
        }
        if (cacheSettings.mExchangeUrlCallback == null) {
            return null;
        }
        DstExchangeUrlInfo dstExchangeUrlInfo2 = new DstExchangeUrlInfo();
        dstExchangeUrlInfo2.url = cacheSettings.mExchangeUrlCallback.exchangeUrl(exchangeUrlInfo.url);
        return dstExchangeUrlInfo2;
    }

    @CalledByNative
    public static String generateFileKeyCB(String str, String str2, Object obj) {
        IGenerateFileKeyCallback iGenerateFileKeyCallback = getInstance().mGenerateFileKeyCallback;
        if (iGenerateFileKeyCallback == null) {
            return null;
        }
        return iGenerateFileKeyCallback.generateFileKey(str, str2, (Map) obj);
    }

    public static CacheSettings getInstance() {
        return CacheSettingsHandler.sInstance;
    }

    public String getStringOption(OptionKey optionKey) {
        return this.mStrOptionMap.get(optionKey);
    }

    @Deprecated
    public void setExchangeUrlCallback(IExchangeUrlCallback iExchangeUrlCallback) {
        this.mExchangeUrlCallback = iExchangeUrlCallback;
        if (CacheModuleLoader.inited) {
            try {
                _setExchangeUrlCb(this.mExchangeUrlCallback != null);
            } catch (UnsatisfiedLinkError e) {
                CmLog.w(TAG, "api-native not match: " + e.getMessage());
            }
        }
    }

    public void setGenerateFileKeyCallback(IGenerateFileKeyCallback iGenerateFileKeyCallback) {
        this.mGenerateFileKeyCallback = iGenerateFileKeyCallback;
        if (CacheModuleLoader.inited) {
            try {
                _setGenerateFileKeyCb(this.mGenerateFileKeyCallback != null);
            } catch (UnsatisfiedLinkError e) {
                CmLog.w(TAG, "api-native not match: " + e.getMessage());
            }
        }
    }

    public void setStringOption(OptionKey optionKey, String str) {
        this.mStrOptionMap.put(optionKey, str);
        if (CacheModuleLoader.inited) {
            try {
                _setStringOption(optionKey.value(), str);
            } catch (UnsatisfiedLinkError e) {
                CmLog.w(TAG, "api-native not match: " + e.getMessage());
            }
        }
    }

    public static class IExchangeUrlCallbackV2 {
        private int mExchangeUrlVer;

        @Deprecated
        public IExchangeUrlCallbackV2() {
            this.mExchangeUrlVer = 1;
        }

        public String exchangeUrl(ExchangeUrlInfo exchangeUrlInfo) {
            return null;
        }

        public DstExchangeUrlInfo exchangeUrl2(ExchangeUrlInfo exchangeUrlInfo) {
            return null;
        }

        public IExchangeUrlCallbackV2(int i) {
            this.mExchangeUrlVer = i;
        }
    }

    private CacheSettings() {
        this.mStrOptionMap = new HashMap();
        this.mGenerateFileKeyCallback = null;
        this.mExchangeUrlCallback = null;
        this.mExchangeUrlCallbackV2 = null;
    }

    public void setExchangeUrlCallback(IExchangeUrlCallbackV2 iExchangeUrlCallbackV2) {
        this.mExchangeUrlCallbackV2 = iExchangeUrlCallbackV2;
        if (CacheModuleLoader.inited) {
            try {
                _setExchangeUrlCb(this.mExchangeUrlCallbackV2 != null);
            } catch (UnsatisfiedLinkError e) {
                CmLog.w(TAG, "api-native not match: " + e.getMessage());
            }
        }
    }
}
