package com.tramini.plugin.o.oo;

import android.content.Context;
import androidx.browser.trusted.sharing.ShareTarget;
import com.tramini.plugin.o.m.o;
import com.tramini.plugin.o.m0.om;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.UByte;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class o {
    public static final String m = "os_vn";
    public static final String m0 = "android_id";
    public static final String mm = "ds_pl";
    public static final String mn = "area_type";
    public static final String mo = "is_proxy";
    public static final String n = "os_vc";
    public static final String n0 = "cached";
    public static final int nm = 2;
    public static final int no = 1;
    public static final String o = "platform";
    public static final String o0 = "package_name";
    private static final String o00 = "o";
    public static final String om = "app_vc";
    public static final String on = "sdk_ver";
    public static final String oo = "app_vn";
    protected m nn;

    public static byte[] m(String str) throws IOException {
        if (str == null || str.length() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes(com.thinkup.expressad.foundation.on.o.moo0));
            gZIPOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public abstract String m();

    public final void m0() {
        m mVar = this.nn;
        if (mVar != null) {
            mVar.m();
        }
    }

    public final void mo() {
        m mVar = this.nn;
        if (mVar != null) {
            mVar.m();
        }
    }

    public abstract Map<String, String> n();

    public abstract int o();

    public abstract Object o(String str);

    public final void o(int i, m mVar) {
        this.nn = mVar;
        com.tramini.plugin.o.m0.m.o.o().o((com.tramini.plugin.o.m0.m.m) new AnonymousClass1(i));
    }

    public abstract byte[] o0();

    public String om() throws JSONException {
        HashMap map = new HashMap();
        String strM = com.tramini.plugin.o.m0.n.m(oo().toString());
        map.put("d_version", "1.0");
        map.put(com.thinkup.expressad.foundation.on.o.mn0, strM);
        map.put("d_sign", om.o("d_version=1.0&d1=".concat(String.valueOf(strM))));
        map.put("pl_c", "5");
        Set<String> setKeySet = map.keySet();
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : setKeySet) {
                jSONObject.put(str, String.valueOf(map.get(str)));
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    public abstract boolean on();

    public JSONObject oo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Context contextM = com.tramini.plugin.o.m.n.o().m();
        try {
            jSONObject.put("platform", 1);
            jSONObject.put("os_vn", com.tramini.plugin.o.m0.oo.m());
            jSONObject.put("os_vc", com.tramini.plugin.o.m0.oo.o());
            jSONObject.put("package_name", com.tramini.plugin.o.m0.oo.n(contextM));
            jSONObject.put("app_vn", com.tramini.plugin.o.m0.oo.m(contextM));
            jSONObject.put("app_vc", com.tramini.plugin.o.m0.oo.o(contextM));
            jSONObject.put("sdk_ver", "1.0.5");
            jSONObject.put(mm, "5");
            jSONObject.put("area_type", o.m.o);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void o(int i) {
        com.tramini.plugin.o.m0.m.o.o().o((com.tramini.plugin.o.m0.m.m) new AnonymousClass1(i));
    }

    public final void o(Object obj) {
        m mVar = this.nn;
        if (mVar != null) {
            mVar.o(obj);
        }
    }

    public static InputStream o(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        if (httpURLConnection == null) {
            return null;
        }
        try {
            inputStream = httpURLConnection.getInputStream();
        } catch (Exception unused) {
        }
        if (!"gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"))) {
            return inputStream;
        }
        try {
            byte[] bArr = new byte[2];
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            bufferedInputStream.mark(2);
            int i = bufferedInputStream.read(bArr);
            bufferedInputStream.reset();
            return (i == -1 || (((bArr[1] & UByte.MAX_VALUE) << 8) | (bArr[0] & UByte.MAX_VALUE)) != 35615) ? bufferedInputStream : new GZIPInputStream(bufferedInputStream);
        } catch (Exception unused2) {
            return inputStream;
        }
    }

    /* renamed from: com.tramini.plugin.o.oo.o$1, reason: invalid class name */
    public class AnonymousClass1 extends com.tramini.plugin.o.m0.m.m {
        final /* synthetic */ int o;

        public AnonymousClass1(int i) {
            this.o = i;
        }

        @Override // com.tramini.plugin.o.m0.m.m
        public final void o() throws Throwable {
            Throwable th;
            HttpURLConnection httpURLConnection;
            try {
                try {
                    m mVar = o.this.nn;
                    if (mVar != null) {
                        mVar.o();
                    }
                    HttpURLConnection httpURLConnection2 = null;
                    try {
                        try {
                            httpURLConnection = (HttpURLConnection) new URL(o.this.m()).openConnection();
                        } catch (Exception unused) {
                        } catch (OutOfMemoryError unused2) {
                        } catch (StackOverflowError unused3) {
                        } catch (Error unused4) {
                        } catch (ConnectException unused5) {
                        } catch (SocketTimeoutException unused6) {
                        } catch (UnknownHostException unused7) {
                        } catch (ConnectTimeoutException unused8) {
                        }
                        try {
                            httpURLConnection.setDoInput(true);
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
                            httpURLConnection.setUseCaches(false);
                            Map<String, String> mapN = o.this.n();
                            if (mapN.size() > 0) {
                                for (String str : mapN.keySet()) {
                                    httpURLConnection.addRequestProperty(str, mapN.get(str));
                                }
                            }
                            httpURLConnection.setConnectTimeout(20000);
                            httpURLConnection.setReadTimeout(60000);
                            httpURLConnection.connect();
                            byte[] bArrO0 = o.this.o0();
                            if (bArrO0 != null) {
                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                outputStream.write(bArrO0);
                                outputStream.flush();
                                outputStream.close();
                            }
                            if (httpURLConnection.getResponseCode() != 200) {
                                o.this.mo();
                            } else {
                                InputStream inputStreamO = o.o(httpURLConnection);
                                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamO);
                                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                                StringBuilder sb = new StringBuilder();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        sb.append(line);
                                    }
                                }
                                bufferedReader.close();
                                inputStreamReader.close();
                                if (inputStreamO != null) {
                                    inputStreamO.close();
                                }
                                if (o.this.on()) {
                                    String string = sb.toString();
                                    o oVar = o.this;
                                    httpURLConnection.getHeaderFields();
                                    o.this.o(oVar.o(string));
                                } else {
                                    o oVar2 = o.this;
                                    httpURLConnection.getHeaderFields();
                                    o.this.o(oVar2.o(""));
                                }
                            }
                            httpURLConnection.disconnect();
                        } catch (StackOverflowError unused9) {
                            httpURLConnection2 = httpURLConnection;
                            System.gc();
                            o.this.mo();
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                        } catch (Error unused10) {
                            httpURLConnection2 = httpURLConnection;
                            System.gc();
                            o.this.mo();
                            if (httpURLConnection2 == null) {
                                return;
                            }
                            httpURLConnection2.disconnect();
                        } catch (ConnectException unused11) {
                            httpURLConnection2 = httpURLConnection;
                            o.this.mo();
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                        } catch (SocketTimeoutException unused12) {
                            httpURLConnection2 = httpURLConnection;
                            o.this.mo();
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                        } catch (UnknownHostException unused13) {
                            httpURLConnection2 = httpURLConnection;
                            o.this.mo();
                            if (httpURLConnection2 == null) {
                                return;
                            }
                            httpURLConnection2.disconnect();
                        } catch (ConnectTimeoutException unused14) {
                            httpURLConnection2 = httpURLConnection;
                            o.this.m0();
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                        } catch (Exception unused15) {
                            httpURLConnection2 = httpURLConnection;
                            o.this.mo();
                            if (httpURLConnection2 == null) {
                                return;
                            }
                            httpURLConnection2.disconnect();
                        } catch (OutOfMemoryError unused16) {
                            httpURLConnection2 = httpURLConnection;
                            System.gc();
                            o.this.mo();
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        httpURLConnection = null;
                    }
                } catch (Exception unused17) {
                    m mVar2 = o.this.nn;
                    if (mVar2 != null) {
                        mVar2.m();
                    }
                }
            } catch (OutOfMemoryError | StackOverflowError unused18) {
                System.gc();
                m mVar3 = o.this.nn;
                if (mVar3 != null) {
                    mVar3.m();
                }
            }
        }

        private void o(String str) throws Throwable {
            Throwable th;
            HttpURLConnection httpURLConnection;
            HttpURLConnection httpURLConnection2 = null;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
                        httpURLConnection.setUseCaches(false);
                        Map<String, String> mapN = o.this.n();
                        if (mapN.size() > 0) {
                            for (String str2 : mapN.keySet()) {
                                httpURLConnection.addRequestProperty(str2, mapN.get(str2));
                            }
                        }
                        httpURLConnection.setConnectTimeout(20000);
                        httpURLConnection.setReadTimeout(60000);
                        httpURLConnection.connect();
                        byte[] bArrO0 = o.this.o0();
                        if (bArrO0 != null) {
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            outputStream.write(bArrO0);
                            outputStream.flush();
                            outputStream.close();
                        }
                        if (httpURLConnection.getResponseCode() != 200) {
                            o.this.mo();
                            httpURLConnection.disconnect();
                            return;
                        }
                        InputStream inputStreamO = o.o(httpURLConnection);
                        InputStreamReader inputStreamReader = new InputStreamReader(inputStreamO);
                        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            } else {
                                sb.append(line);
                            }
                        }
                        bufferedReader.close();
                        inputStreamReader.close();
                        if (inputStreamO != null) {
                            inputStreamO.close();
                        }
                        if (o.this.on()) {
                            String string = sb.toString();
                            o oVar = o.this;
                            httpURLConnection.getHeaderFields();
                            o.this.o(oVar.o(string));
                        } else {
                            o oVar2 = o.this;
                            httpURLConnection.getHeaderFields();
                            o.this.o(oVar2.o(""));
                        }
                        httpURLConnection.disconnect();
                    } catch (Error unused) {
                        httpURLConnection2 = httpURLConnection;
                        System.gc();
                        o.this.mo();
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (ConnectException unused2) {
                        httpURLConnection2 = httpURLConnection;
                        o.this.mo();
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (SocketTimeoutException unused3) {
                        httpURLConnection2 = httpURLConnection;
                        o.this.mo();
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (ConnectTimeoutException unused4) {
                        httpURLConnection2 = httpURLConnection;
                        o.this.m0();
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Exception unused5) {
                        httpURLConnection2 = httpURLConnection;
                        o.this.mo();
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (OutOfMemoryError unused6) {
                        httpURLConnection2 = httpURLConnection;
                        System.gc();
                        o.this.mo();
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (StackOverflowError unused7) {
                        httpURLConnection2 = httpURLConnection;
                        System.gc();
                        o.this.mo();
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (UnknownHostException unused8) {
                        httpURLConnection2 = httpURLConnection;
                        o.this.mo();
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Error unused9) {
                } catch (SocketTimeoutException unused10) {
                } catch (UnknownHostException unused11) {
                } catch (ConnectTimeoutException unused12) {
                } catch (Exception unused13) {
                } catch (OutOfMemoryError unused14) {
                } catch (StackOverflowError unused15) {
                } catch (ConnectException unused16) {
                }
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection = null;
            }
        }
    }
}
