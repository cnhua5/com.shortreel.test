package com.ss.mediakit.net;

import android.os.Handler;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLNetClient;
import java.lang.reflect.Method;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class HTTPDNS extends BaseDNS {
    private static final String TAG = "HTTPDNS";
    private static String mGoogleDNSServer = "/resolve?name=";
    private static String mTTDNSServer = "/q?host=";
    private int mHttpDNSType;
    private Object mSource;
    private long mSourceId;

    /* renamed from: com.ss.mediakit.net.HTTPDNS$1 */
    public class AnonymousClass1 implements AVMDLNetClient.CompletionListener {
        public AnonymousClass1() {
        }

        @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
        public void onCompletion(JSONObject jSONObject, Error error) {
            HTTPDNS.this._handleResponse(jSONObject, error);
        }
    }

    /* renamed from: com.ss.mediakit.net.HTTPDNS$2 */
    public class AnonymousClass2 implements AVMDLNetClient.CompletionListener {
        public AnonymousClass2() {
        }

        @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
        public void onCompletion(JSONObject jSONObject, Error error) {
            HTTPDNS.this._handleResponse(jSONObject, error);
        }
    }

    public HTTPDNS(String str, AVMDLNetClient aVMDLNetClient, int i, Handler handler, int i2) {
        super(str, aVMDLNetClient, handler, i2);
        this.mHttpDNSType = i;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static /* synthetic */ String m13145O0O0oO0O0o(HTTPDNS httpdns) {
        httpdns.getClass();
        return String.format(Locale.US, "****http dns id:%s type:%d host:%s", httpdns.mId, Integer.valueOf(httpdns.mHttpDNSType), httpdns.mHostname);
    }

    private String _getURL() {
        StringBuilder sb = new StringBuilder();
        boolean zIsIPv4Reachable = AVMDLMultiNetwork.isIPv4Reachable();
        boolean zIsIPv4Reachable2 = AVMDLMultiNetwork.isIPv4Reachable();
        int i = this.mHttpDNSType;
        if (i == 2 || i == 1 || i == 5) {
            sb.append("https://" + AVMDLDNSParser.mGlobalOwnDNSParseHost + mTTDNSServer);
        } else if (i == 3) {
            sb.append("https://" + AVMDLDNSParser.mGlobalGoogleDNSParseHost + mGoogleDNSServer);
        }
        sb.append(this.mHostname);
        int i2 = this.mHttpDNSType;
        if (i2 == 2 || i2 == 1 || i2 == 5) {
            sb.append("&source=vod");
            AVMDLDataLoaderConfigure config = AVMDLDataLoader.getInstance().getConfig();
            if (config != null && config.mEnableNetworkChangeNotify == 1) {
                if (zIsIPv4Reachable && zIsIPv4Reachable2) {
                    sb.append("&f=0");
                } else if (zIsIPv4Reachable) {
                    sb.append("&f=1");
                } else if (zIsIPv4Reachable2) {
                    sb.append("&f=2");
                }
            }
        }
        if (this.mHttpDNSType == 5) {
            sb.append("&needweight=true");
        }
        return sb.toString();
    }

    public void _handleResponse(JSONObject jSONObject, Error error) {
        AVMDLDNSInfo aVMDLDNSInfo;
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOooǭoOooୢǭ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return HTTPDNS.m13145O0O0oO0O0o(this.f14899oOooOoOooO);
            }
        });
        AVMDLDNSInfo aVMDLDNSInfo2 = new AVMDLDNSInfo(this.mHttpDNSType, this.mHostname, (String) null, 0L, this.mId, this.mTaskType);
        if (error != null) {
            aVMDLDNSInfo2.mErrorStr = error.errStr;
            if (AVMDLLog.isLogLevelEnabled(1)) {
                final String str = error.errStr;
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oo00Ǯoo00ൾǮ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "handle response receive err:%s", str);
                    }
                });
            }
        } else if (jSONObject == null || jSONObject.length() == 0) {
            int i = this.mHttpDNSType;
            new Error(i, this.mHostname, this.mId, String.format(Locale.US, "HTTP dns empty, type:%d", Integer.valueOf(i)));
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oo00Oǯoo00Oڻǯ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "json null err", new Object[0]);
                }
            });
        } else {
            try {
                aVMDLDNSInfo = parserResult(jSONObject);
            } catch (Throwable th) {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oo00oǰoo00o݂ǰ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "handle response exception:%s", th.toString());
                    }
                });
                aVMDLDNSInfo = null;
            }
            if (aVMDLDNSInfo != null) {
                final String str2 = aVMDLDNSInfo.mIpList;
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oo0Oǳoo0Oಪǳ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return HTTPDNS.m13148oOOoooOOoo(this.f14906oOooOoOooO, str2);
                    }
                });
                IPCache.getInstance().put(this.mHostname, aVMDLDNSInfo);
                notifySuccess(aVMDLDNSInfo);
                return;
            }
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oo0O0ǲoo0O0෯ǲ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "info null err", new Object[0]);
                }
            });
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oo0OOǴoo0OOݷǴ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return HTTPDNS.m13150oOooOoOooO(this.f14904oOooOoOooO);
            }
        });
        notifyError(aVMDLDNSInfo2);
    }

    /* renamed from: oOOooşoOOooವş */
    public static /* synthetic */ String m13148oOOoooOOoo(HTTPDNS httpdns, String str) {
        httpdns.getClass();
        return String.format(Locale.US, "****parse suc for host:%s iplist:%s", httpdns.mHostname, str);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ String m13150oOooOoOooO(HTTPDNS httpdns) {
        httpdns.getClass();
        return String.format(Locale.US, "****parse failed for host:%s", httpdns.mHostname);
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.ss.mediakit.net.AVMDLDNSInfo parserResult(org.json.JSONObject r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.net.HTTPDNS.parserResult(org.json.JSONObject):com.ss.mediakit.net.AVMDLDNSInfo");
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        this.mNetClient.cancel();
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void start() throws SecurityException {
        String str_getURL = _getURL();
        AVMDLLog.d(TAG, "http dns url:" + str_getURL);
        for (Method method : this.mNetClient.getClass().getDeclaredMethods()) {
            if (method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                this.mNetClient.startTask(str_getURL, null, null, 0, new AVMDLNetClient.CompletionListener() { // from class: com.ss.mediakit.net.HTTPDNS.1
                    public AnonymousClass1() {
                    }

                    @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
                    public void onCompletion(JSONObject jSONObject, Error error) {
                        HTTPDNS.this._handleResponse(jSONObject, error);
                    }
                });
                return;
            }
        }
        this.mNetClient.startTask(str_getURL, null, new AVMDLNetClient.CompletionListener() { // from class: com.ss.mediakit.net.HTTPDNS.2
            public AnonymousClass2() {
            }

            @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject, Error error) {
                HTTPDNS.this._handleResponse(jSONObject, error);
            }
        });
    }
}
