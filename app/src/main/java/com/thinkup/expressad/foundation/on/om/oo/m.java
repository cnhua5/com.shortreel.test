package com.thinkup.expressad.foundation.on.om.oo;

import android.text.TextUtils;
import androidx.browser.trusted.sharing.ShareTarget;
import com.bytedance.applog.log.LogUtils;
import com.thinkup.expressad.foundation.on.om.mm;
import com.thinkup.expressad.foundation.on.om.n.n;
import com.thinkup.expressad.foundation.on.om.o0.om;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes7.dex */
public final class m implements com.thinkup.expressad.foundation.on.om.oo.o {
    private static final int o = 100;
    private com.thinkup.expressad.foundation.on.om.n.o m;
    private SSLSocketFactory n;

    public static class o extends FilterInputStream {
        private final HttpURLConnection o;

        public o(HttpURLConnection httpURLConnection) {
            super(m.m(httpURLConnection));
            this.o = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            super.close();
            this.o.disconnect();
        }
    }

    public m(SSLSocketFactory sSLSocketFactory, com.thinkup.expressad.foundation.on.om.n.o oVar) {
        this.n = sSLSocketFactory;
        this.m = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream m(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    private static boolean o(int i, int i2) {
        if (i != 4) {
            return ((100 <= i2 && i2 < 200) || i2 == 204 || i2 == 304) ? false : true;
        }
        return false;
    }

    private static void m(HttpURLConnection httpURLConnection, mm<?> mmVar) throws IOException {
        byte[] bArrM0 = mmVar.m0();
        if (bArrM0 != null) {
            boolean z = mmVar instanceof om;
            if (z) {
                httpURLConnection.setChunkedStreamingMode(2048);
            }
            httpURLConnection.setDoOutput(true);
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.write(bArrM0);
            if (z) {
                mmVar.o((OutputStream) dataOutputStream);
            }
            dataOutputStream.close();
        }
    }

    @Override // com.thinkup.expressad.foundation.on.om.oo.o
    public final com.thinkup.expressad.foundation.on.om.om.m o(mm<?> mmVar) throws Throwable {
        HttpURLConnection httpURLConnection;
        SSLSocketFactory sSLSocketFactory;
        URL url = new URL(mmVar.o0());
        com.thinkup.expressad.foundation.on.om.n.o oVar = this.m;
        if (oVar != null && !TextUtils.isEmpty(oVar.m) && !TextUtils.isEmpty(this.m.n)) {
            Proxy.Type type = Proxy.Type.HTTP;
            com.thinkup.expressad.foundation.on.om.n.o oVar2 = this.m;
            httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(type, new InetSocketAddress(oVar2.m, Integer.valueOf(oVar2.n).intValue())));
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        }
        boolean z = false;
        httpURLConnection.setInstanceFollowRedirects(false);
        int iMn = mmVar.mn();
        httpURLConnection.setConnectTimeout(iMn);
        httpURLConnection.setReadTimeout(iMn);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if ("https".equals(url.getProtocol()) && (sSLSocketFactory = this.n) != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
        }
        try {
            for (Map.Entry<String, String> entry : mmVar.on().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            switch (mmVar.o()) {
                case 0:
                    httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                    break;
                case 1:
                    httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
                    m(httpURLConnection, mmVar);
                    break;
                case 2:
                    httpURLConnection.setRequestMethod("PUT");
                    m(httpURLConnection, mmVar);
                    break;
                case 3:
                    httpURLConnection.setRequestMethod("DELETE");
                    break;
                case 4:
                    httpURLConnection.setRequestMethod("HEAD");
                    break;
                case 5:
                    httpURLConnection.setRequestMethod("OPTIONS");
                    break;
                case 6:
                    httpURLConnection.setRequestMethod(LogUtils.EVENT_TYPE_TRACE);
                    break;
                case 7:
                    m(httpURLConnection, mmVar);
                    httpURLConnection.setRequestMethod("PATCH");
                    break;
                default:
                    throw new IllegalStateException("Unknown method type.");
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != -1) {
                if (mmVar.o() != 4 && ((100 > responseCode || responseCode >= 200) && responseCode != 204 && responseCode != 304)) {
                    try {
                        return new com.thinkup.expressad.foundation.on.om.om.m(responseCode, o(httpURLConnection.getHeaderFields()), new o(httpURLConnection));
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        if (!z) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                com.thinkup.expressad.foundation.on.om.om.m mVar = new com.thinkup.expressad.foundation.on.om.om.m(responseCode, o(httpURLConnection.getHeaderFields()));
                httpURLConnection.disconnect();
                return mVar;
            }
            throw new IOException("Could not retrieve response code from HttpUrlConnection.");
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static List<n> o(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(new n(entry.getKey(), it.next()));
                }
            }
        }
        return arrayList;
    }

    private HttpURLConnection o(URL url) {
        HttpURLConnection httpURLConnection;
        com.thinkup.expressad.foundation.on.om.n.o oVar = this.m;
        if (oVar != null && !TextUtils.isEmpty(oVar.m) && !TextUtils.isEmpty(this.m.n)) {
            Proxy.Type type = Proxy.Type.HTTP;
            com.thinkup.expressad.foundation.on.om.n.o oVar2 = this.m;
            httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(type, new InetSocketAddress(oVar2.m, Integer.valueOf(oVar2.n).intValue())));
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        }
        httpURLConnection.setInstanceFollowRedirects(false);
        return httpURLConnection;
    }

    private static void o(HttpURLConnection httpURLConnection, mm<?> mmVar) throws IOException {
        switch (mmVar.o()) {
            case 0:
                httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                return;
            case 1:
                httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
                m(httpURLConnection, mmVar);
                return;
            case 2:
                httpURLConnection.setRequestMethod("PUT");
                m(httpURLConnection, mmVar);
                return;
            case 3:
                httpURLConnection.setRequestMethod("DELETE");
                return;
            case 4:
                httpURLConnection.setRequestMethod("HEAD");
                return;
            case 5:
                httpURLConnection.setRequestMethod("OPTIONS");
                return;
            case 6:
                httpURLConnection.setRequestMethod(LogUtils.EVENT_TYPE_TRACE);
                return;
            case 7:
                m(httpURLConnection, mmVar);
                httpURLConnection.setRequestMethod("PATCH");
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    private HttpURLConnection o(URL url, mm<?> mmVar) {
        HttpURLConnection httpURLConnection;
        SSLSocketFactory sSLSocketFactory;
        com.thinkup.expressad.foundation.on.om.n.o oVar = this.m;
        if (oVar != null && !TextUtils.isEmpty(oVar.m) && !TextUtils.isEmpty(this.m.n)) {
            Proxy.Type type = Proxy.Type.HTTP;
            com.thinkup.expressad.foundation.on.om.n.o oVar2 = this.m;
            httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(type, new InetSocketAddress(oVar2.m, Integer.valueOf(oVar2.n).intValue())));
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        }
        httpURLConnection.setInstanceFollowRedirects(false);
        int iMn = mmVar.mn();
        httpURLConnection.setConnectTimeout(iMn);
        httpURLConnection.setReadTimeout(iMn);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if ("https".equals(url.getProtocol()) && (sSLSocketFactory = this.n) != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
        }
        return httpURLConnection;
    }
}
