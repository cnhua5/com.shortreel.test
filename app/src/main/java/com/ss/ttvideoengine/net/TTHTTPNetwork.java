package com.ss.ttvideoengine.net;

import android.os.SystemClock;
import com.applovin.sdk.AppLovinErrorCodes;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.thinkup.core.common.n0.o;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.ConnectionSpec;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TTHTTPNetwork extends TTVNetClient {
    private static final int HTTP_MAX_RETRY_TIME_OUT = 10;
    private static final int HTTP_TIME_OUT = 10;
    private static final int STATUS_CANCEL = 3;
    private static final int STATUS_FINISHED = 2;
    private static final int STATUS_RUNNING = 1;
    private static final int STATUS_UNKNOWN = 0;
    private static final String TAG = "TTHTTPNetwork";
    private static OkHttpClient mClient;
    private Call mCall;
    private long mStartTime;
    private int mStatus = 0;
    public static final MediaType JSON = MediaType.parse(o.o0o);
    private static boolean mIsRetryWhenFail = true;
    private static int mMaxRetryTimeOut = 10;
    private static boolean mTLSv1_2 = false;
    private static boolean mClientParamsChanged = false;

    /* renamed from: com.ss.ttvideoengine.net.TTHTTPNetwork$1 */
    public class AnonymousClass1 implements Callback {
        final /* synthetic */ TTVNetClient.CompletionListener val$listener;

        public AnonymousClass1(TTVNetClient.CompletionListener completionListener) {
            completionListener = completionListener;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            TTHTTPNetwork.this.mStatus = 2;
            completionListener.onCompletion(null, new Error("", Error.HTTPNotOK, iOException.toString()));
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws Throwable {
            ResponseBody responseBodyBody;
            Throwable th;
            int iCode;
            JSONObject jSONObject;
            try {
                responseBodyBody = response.body();
            } catch (Throwable th2) {
                responseBodyBody = null;
                th = th2;
            }
            try {
                try {
                    iCode = -1;
                    jSONObject = new JSONObject(responseBodyBody.string());
                    e = null;
                } catch (Exception e) {
                    e = e;
                    TTVideoEngineLog.d(e);
                    iCode = -9979;
                    jSONObject = null;
                }
                if (e == null && !response.getIsSuccessful()) {
                    e = new Exception("http fail");
                    iCode = response.code();
                }
                if (responseBodyBody != null) {
                    try {
                        responseBodyBody.close();
                    } catch (Exception unused) {
                    }
                }
                if (e == null) {
                    completionListener.onCompletion(jSONObject, null);
                } else {
                    completionListener.onCompletion(jSONObject, new Error("", iCode, e.toString()));
                }
            } catch (Throwable th3) {
                th = th3;
                if (responseBodyBody != null) {
                    try {
                        responseBodyBody.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        }
    }

    /* renamed from: com.ss.ttvideoengine.net.TTHTTPNetwork$2 */
    public class AnonymousClass2 implements Callback {
        final /* synthetic */ TTVNetClient.CompletionListener val$listener;

        public AnonymousClass2(TTVNetClient.CompletionListener completionListener) {
            completionListener = completionListener;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) throws InterruptedException {
            TTVideoEngineLog.d(TTHTTPNetwork.TAG, "onFailure:" + iOException.toString());
            synchronized (TTHTTPNetwork.class) {
                try {
                    if (TTHTTPNetwork.this.mStatus == 3) {
                        return;
                    }
                    TTHTTPNetwork.this.mStatus = 2;
                    TTHTTPNetwork.this._receivedError(call, iOException, completionListener);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:108:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0055 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #1 {all -> 0x0041, blocks: (B:71:0x001f, B:72:0x0028, B:81:0x004f, B:83:0x0055, B:80:0x0047), top: B:101:0x001f }] */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x006a  */
        @Override // okhttp3.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onResponse(okhttp3.Call r8, okhttp3.Response r9) throws java.lang.Throwable {
            /*
                r7 = this;
                java.lang.Class<com.ss.ttvideoengine.net.TTHTTPNetwork> r8 = com.ss.ttvideoengine.net.TTHTTPNetwork.class
                monitor-enter(r8)
                com.ss.ttvideoengine.net.TTHTTPNetwork r0 = com.ss.ttvideoengine.net.TTHTTPNetwork.this     // Catch: java.lang.Throwable -> Le
                int r0 = com.ss.ttvideoengine.net.TTHTTPNetwork.access$000(r0)     // Catch: java.lang.Throwable -> Le
                r1 = 3
                if (r0 != r1) goto L11
                monitor-exit(r8)     // Catch: java.lang.Throwable -> Le
                return
            Le:
                r9 = move-exception
                goto L80
            L11:
                com.ss.ttvideoengine.net.TTHTTPNetwork r0 = com.ss.ttvideoengine.net.TTHTTPNetwork.this     // Catch: java.lang.Throwable -> Le
                r1 = 2
                com.ss.ttvideoengine.net.TTHTTPNetwork.access$002(r0, r1)     // Catch: java.lang.Throwable -> Le
                monitor-exit(r8)     // Catch: java.lang.Throwable -> Le
                r8 = 0
                okhttp3.ResponseBody r0 = r9.body()     // Catch: java.lang.Throwable -> L77
                r1 = -9994(0xffffffffffffd8f6, float:NaN)
                java.lang.String r2 = r0.string()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L45
                org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L45
                r3.<init>(r2)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L45
                java.lang.String r4 = "TTHTTPNetwork"
                java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                r5.<init>()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                java.lang.String r6 = "startTask onResponse body:"
                r5.append(r6)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                r5.append(r2)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r4, r2)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                r2 = -1
                r4 = r8
                goto L4f
            L41:
                r8 = move-exception
                goto L7a
            L43:
                r2 = move-exception
                goto L47
            L45:
                r2 = move-exception
                r3 = r8
            L47:
                java.lang.String r4 = r2.toString()     // Catch: java.lang.Throwable -> L41
                r2.printStackTrace()     // Catch: java.lang.Throwable -> L41
                r2 = r1
            L4f:
                boolean r5 = r9.getIsSuccessful()     // Catch: java.lang.Throwable -> L41
                if (r5 != 0) goto L5d
                java.lang.String r4 = r9.message()     // Catch: java.lang.Throwable -> L41
                int r2 = r9.code()     // Catch: java.lang.Throwable -> L41
            L5d:
                if (r0 == 0) goto L62
                r0.close()     // Catch: java.lang.Exception -> L62
            L62:
                if (r4 != 0) goto L6a
                com.ss.ttvideoengine.net.TTVNetClient$CompletionListener r9 = r2
                r9.onCompletion(r3, r8)
                goto L76
            L6a:
                com.ss.ttvideoengine.net.TTVNetClient$CompletionListener r8 = r2
                com.ss.ttvideoengine.utils.Error r9 = new com.ss.ttvideoengine.utils.Error
                java.lang.String r0 = ""
                r9.<init>(r0, r1, r2, r4)
                r8.onCompletion(r3, r9)
            L76:
                return
            L77:
                r9 = move-exception
                r0 = r8
                r8 = r9
            L7a:
                if (r0 == 0) goto L7f
                r0.close()     // Catch: java.lang.Exception -> L7f
            L7f:
                throw r8
            L80:
                monitor-exit(r8)     // Catch: java.lang.Throwable -> Le
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.net.TTHTTPNetwork.AnonymousClass2.onResponse(okhttp3.Call, okhttp3.Response):void");
        }
    }

    /* renamed from: com.ss.ttvideoengine.net.TTHTTPNetwork$3 */
    public class AnonymousClass3 implements Callback {
        final /* synthetic */ TTVNetClient.RawCompletionListener val$listener;

        public AnonymousClass3(TTVNetClient.RawCompletionListener rawCompletionListener) {
            rawCompletionListener = rawCompletionListener;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            TTVideoEngineLog.d(TTHTTPNetwork.TAG, "startTask onFailure: " + iOException.toString());
            rawCompletionListener.onCompletion(null, new Error("", Error.HTTPNotOK, iOException.toString()));
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws Throwable {
            ResponseBody responseBodyBody;
            Throwable th;
            int iCode;
            String strMessage;
            try {
                responseBodyBody = response.body();
                try {
                    String strString = responseBodyBody.string();
                    TTVideoEngineLog.d(TTHTTPNetwork.TAG, "startTask onResponse body:" + strString);
                    if (response.getIsSuccessful()) {
                        iCode = -1;
                        strMessage = null;
                    } else {
                        strMessage = response.message();
                        iCode = response.code();
                    }
                    responseBodyBody.close();
                    if (strMessage == null) {
                        rawCompletionListener.onCompletion(strString, null);
                    } else if (iCode == -9979) {
                        rawCompletionListener.onCompletion(null, new Error("", Error.ParseJsonError, iCode, strMessage));
                    } else {
                        rawCompletionListener.onCompletion(strString, new Error("", Error.HTTPNotOK, iCode, strMessage));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (responseBodyBody != null) {
                        responseBodyBody.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                responseBodyBody = null;
                th = th3;
            }
        }
    }

    public TTHTTPNetwork() {
        if (mClient == null || mClientParamsChanged) {
            synchronized (TTHTTPNetwork.class) {
                setupClient();
            }
        }
    }

    public void _receivedError(Call call, IOException iOException, TTVNetClient.CompletionListener completionListener) throws InterruptedException {
        if (!mIsRetryWhenFail) {
            completionListener.onCompletion(null, new Error("", Error.HTTPNotOK, iOException.toString()));
            return;
        }
        Request request = call.request();
        if (SystemClock.elapsedRealtime() - this.mStartTime >= (mMaxRetryTimeOut * 1000) + AppLovinErrorCodes.INCENTIVIZED_SERVER_TIMEOUT) {
            completionListener.onCompletion(null, new Error("", Error.HTTPNotOK, iOException.toString()));
            return;
        }
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        _startTask(request, completionListener);
    }

    private void _startTask(Request request, TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            int i = this.mStatus;
            if (i != 3 && i != 1) {
                this.mStatus = 1;
                Call callNewCall = mClient.newCall(request);
                this.mCall = callNewCall;
                callNewCall.enqueue(new Callback() { // from class: com.ss.ttvideoengine.net.TTHTTPNetwork.2
                    final /* synthetic */ TTVNetClient.CompletionListener val$listener;

                    public AnonymousClass2(TTVNetClient.CompletionListener completionListener2) {
                        completionListener = completionListener2;
                    }

                    @Override // okhttp3.Callback
                    public void onFailure(Call call, IOException iOException) throws InterruptedException {
                        TTVideoEngineLog.d(TTHTTPNetwork.TAG, "onFailure:" + iOException.toString());
                        synchronized (TTHTTPNetwork.class) {
                            try {
                                if (TTHTTPNetwork.this.mStatus == 3) {
                                    return;
                                }
                                TTHTTPNetwork.this.mStatus = 2;
                                TTHTTPNetwork.this._receivedError(call, iOException, completionListener);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }

                    @Override // okhttp3.Callback
                    public void onResponse(Call v, Response v2) throws Throwable {
                        /*
                            this = this;
                            java.lang.Class<com.ss.ttvideoengine.net.TTHTTPNetwork> r8 = com.ss.ttvideoengine.net.TTHTTPNetwork.class
                            monitor-enter(r8)
                            com.ss.ttvideoengine.net.TTHTTPNetwork r0 = com.ss.ttvideoengine.net.TTHTTPNetwork.this     // Catch: java.lang.Throwable -> Le
                            int r0 = com.ss.ttvideoengine.net.TTHTTPNetwork.access$000(r0)     // Catch: java.lang.Throwable -> Le
                            r1 = 3
                            if (r0 != r1) goto L11
                            monitor-exit(r8)     // Catch: java.lang.Throwable -> Le
                            return
                        Le:
                            r9 = move-exception
                            goto L80
                        L11:
                            com.ss.ttvideoengine.net.TTHTTPNetwork r0 = com.ss.ttvideoengine.net.TTHTTPNetwork.this     // Catch: java.lang.Throwable -> Le
                            r1 = 2
                            com.ss.ttvideoengine.net.TTHTTPNetwork.access$002(r0, r1)     // Catch: java.lang.Throwable -> Le
                            monitor-exit(r8)     // Catch: java.lang.Throwable -> Le
                            r8 = 0
                            okhttp3.ResponseBody r0 = r9.body()     // Catch: java.lang.Throwable -> L77
                            r1 = -9994(0xffffffffffffd8f6, float:NaN)
                            java.lang.String r2 = r0.string()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L45
                            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L45
                            r3.<init>(r2)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L45
                            java.lang.String r4 = "TTHTTPNetwork"
                            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                            r5.<init>()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                            java.lang.String r6 = "startTask onResponse body:"
                            r5.append(r6)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                            r5.append(r2)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r4, r2)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
                            r2 = -1
                            r4 = r8
                            goto L4f
                        L41:
                            r8 = move-exception
                            goto L7a
                        L43:
                            r2 = move-exception
                            goto L47
                        L45:
                            r2 = move-exception
                            r3 = r8
                        L47:
                            java.lang.String r4 = r2.toString()     // Catch: java.lang.Throwable -> L41
                            r2.printStackTrace()     // Catch: java.lang.Throwable -> L41
                            r2 = r1
                        L4f:
                            boolean r5 = r9.getIsSuccessful()     // Catch: java.lang.Throwable -> L41
                            if (r5 != 0) goto L5d
                            java.lang.String r4 = r9.message()     // Catch: java.lang.Throwable -> L41
                            int r2 = r9.code()     // Catch: java.lang.Throwable -> L41
                        L5d:
                            if (r0 == 0) goto L62
                            r0.close()     // Catch: java.lang.Exception -> L62
                        L62:
                            if (r4 != 0) goto L6a
                            com.ss.ttvideoengine.net.TTVNetClient$CompletionListener r9 = r2
                            r9.onCompletion(r3, r8)
                            goto L76
                        L6a:
                            com.ss.ttvideoengine.net.TTVNetClient$CompletionListener r8 = r2
                            com.ss.ttvideoengine.utils.Error r9 = new com.ss.ttvideoengine.utils.Error
                            java.lang.String r0 = ""
                            r9.<init>(r0, r1, r2, r4)
                            r8.onCompletion(r3, r9)
                        L76:
                            return
                        L77:
                            r9 = move-exception
                            r0 = r8
                            r8 = r9
                        L7a:
                            if (r0 == 0) goto L7f
                            r0.close()     // Catch: java.lang.Exception -> L7f
                        L7f:
                            throw r8
                        L80:
                            monitor-exit(r8)     // Catch: java.lang.Throwable -> Le
                            throw r9
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.net.TTHTTPNetwork.AnonymousClass2.onResponse(okhttp3.Call, okhttp3.Response):void");
                    }
                });
                return;
            }
            TTVideoEngineLog.i(TAG, "_startTask status error, return. " + this.mStatus);
        }
    }

    public static void enableTLSv1_2(boolean z) {
        if (mTLSv1_2 != z) {
            mTLSv1_2 = z;
            mClientParamsChanged = true;
        }
    }

    public static void isRetryWhenFail(int i) {
        TTVideoEngineLog.d(TAG, "isRetryWhenFail:" + i);
        if (i >= 0) {
            if (i > 1) {
                return;
            }
            mIsRetryWhenFail = i == 1;
        }
    }

    public static void setMaxRetryTimeOut(int i) {
        TTVideoEngineLog.d(TAG, "setMaxRetryTimeOut:" + i);
        if (i < 0 || i > 60) {
            mMaxRetryTimeOut = 10;
        } else {
            mMaxRetryTimeOut = i;
        }
    }

    private void setupClient() throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException {
        if (mClientParamsChanged) {
            mClient = null;
        }
        if (mClient == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient.Builder timeout = builder.connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).readTimeout(10L, timeUnit);
            if (mTLSv1_2) {
                try {
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, null, null);
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                    trustManagerFactory.init((KeyStore) null);
                    X509TrustManager x509TrustManager = (X509TrustManager) trustManagerFactory.getTrustManagers()[0];
                    ConnectionSpec connectionSpecBuild = new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).build();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(connectionSpecBuild);
                    arrayList.add(ConnectionSpec.COMPATIBLE_TLS);
                    arrayList.add(ConnectionSpec.CLEARTEXT);
                    timeout.connectionSpecs(arrayList);
                    timeout.sslSocketFactory(new TLSSocketFactory(sSLContext.getSocketFactory()), x509TrustManager);
                    TTVideoEngineLog.i(TAG, "tls1.2 enabled");
                } catch (Exception unused) {
                    TTVideoEngineLog.e(TAG, "enable tls1.2 error");
                }
            }
            mClient = timeout.build();
            mClientParamsChanged = false;
        }
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void cancel() {
        Call call = this.mCall;
        if (call == null || call.getCanceled()) {
            return;
        }
        this.mCall.cancel();
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, Map<String, String> map, TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        try {
            Request.Builder builderUrl = new Request.Builder().url(str);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        builderUrl.header(entry.getKey(), entry.getValue());
                    }
                }
            }
            _startTask(builderUrl.build(), completionListener);
        } catch (Exception e) {
            completionListener.onCompletion(null, new Error("", Error.RequestUrlError, e.toString()));
        }
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        try {
            Request.Builder builderUrl = new Request.Builder().url(str);
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        builderUrl.addHeader(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (i == 1) {
                builderUrl.post(RequestBody.create(JSON, String.valueOf(jSONObject)));
            }
            _startTask(builderUrl.build(), completionListener);
        } catch (Exception e) {
            completionListener.onCompletion(null, new Error("", Error.RequestUrlError, e.toString()));
        }
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        try {
            Call callNewCall = mClient.newCall(new Request.Builder().url(str).build());
            this.mCall = callNewCall;
            callNewCall.enqueue(new Callback() { // from class: com.ss.ttvideoengine.net.TTHTTPNetwork.1
                final /* synthetic */ TTVNetClient.CompletionListener val$listener;

                public AnonymousClass1(TTVNetClient.CompletionListener completionListener2) {
                    completionListener = completionListener2;
                }

                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException iOException) {
                    TTHTTPNetwork.this.mStatus = 2;
                    completionListener.onCompletion(null, new Error("", Error.HTTPNotOK, iOException.toString()));
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) throws Throwable {
                    ResponseBody responseBodyBody;
                    Throwable th;
                    int iCode;
                    JSONObject jSONObject;
                    try {
                        responseBodyBody = response.body();
                    } catch (Throwable th2) {
                        responseBodyBody = null;
                        th = th2;
                    }
                    try {
                        try {
                            iCode = -1;
                            jSONObject = new JSONObject(responseBodyBody.string());
                            e = null;
                        } catch (Exception e) {
                            e = e;
                            TTVideoEngineLog.d(e);
                            iCode = -9979;
                            jSONObject = null;
                        }
                        if (e == null && !response.getIsSuccessful()) {
                            e = new Exception("http fail");
                            iCode = response.code();
                        }
                        if (responseBodyBody != null) {
                            try {
                                responseBodyBody.close();
                            } catch (Exception unused) {
                            }
                        }
                        if (e == null) {
                            completionListener.onCompletion(jSONObject, null);
                        } else {
                            completionListener.onCompletion(jSONObject, new Error("", iCode, e.toString()));
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (responseBodyBody != null) {
                            try {
                                responseBodyBody.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                }
            });
        } catch (Exception e) {
            completionListener2.onCompletion(null, new Error("", Error.RequestUrlError, e.toString()));
        }
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, TTVNetClient.RawCompletionListener rawCompletionListener) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        try {
            Request.Builder builderUrl = new Request.Builder().url(str);
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        builderUrl.addHeader(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (i == 1) {
                builderUrl.post(RequestBody.create(JSON, String.valueOf(jSONObject)));
            }
            Call callNewCall = mClient.newCall(builderUrl.build());
            this.mCall = callNewCall;
            callNewCall.enqueue(new Callback() { // from class: com.ss.ttvideoengine.net.TTHTTPNetwork.3
                final /* synthetic */ TTVNetClient.RawCompletionListener val$listener;

                public AnonymousClass3(TTVNetClient.RawCompletionListener rawCompletionListener2) {
                    rawCompletionListener = rawCompletionListener2;
                }

                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException iOException) {
                    TTVideoEngineLog.d(TTHTTPNetwork.TAG, "startTask onFailure: " + iOException.toString());
                    rawCompletionListener.onCompletion(null, new Error("", Error.HTTPNotOK, iOException.toString()));
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) throws Throwable {
                    ResponseBody responseBodyBody;
                    Throwable th;
                    int iCode;
                    String strMessage;
                    try {
                        responseBodyBody = response.body();
                        try {
                            String strString = responseBodyBody.string();
                            TTVideoEngineLog.d(TTHTTPNetwork.TAG, "startTask onResponse body:" + strString);
                            if (response.getIsSuccessful()) {
                                iCode = -1;
                                strMessage = null;
                            } else {
                                strMessage = response.message();
                                iCode = response.code();
                            }
                            responseBodyBody.close();
                            if (strMessage == null) {
                                rawCompletionListener.onCompletion(strString, null);
                            } else if (iCode == -9979) {
                                rawCompletionListener.onCompletion(null, new Error("", Error.ParseJsonError, iCode, strMessage));
                            } else {
                                rawCompletionListener.onCompletion(strString, new Error("", Error.HTTPNotOK, iCode, strMessage));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (responseBodyBody != null) {
                                responseBodyBody.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        responseBodyBody = null;
                        th = th3;
                    }
                }
            });
        } catch (Exception e) {
            rawCompletionListener2.onCompletion(null, new Error("", Error.RequestUrlError, e.toString()));
        }
    }
}
