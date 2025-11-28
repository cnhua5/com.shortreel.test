package p191o00o00;

import androidx.browser.trusted.sharing.ShareTarget;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: o00ɻo00ಘɻ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOooOoOooO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Map f17024oOoOoOoO = new HashMap();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f17025oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f17026oOooooOooo;

    public oOooOoOooO(String str, Map map) {
        this.f17025oOooOoOooO = str;
        this.f17026oOooooOooo = map;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String m16810O000oO000o(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        char[] cArr = new char[8192];
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = bufferedReader.read(cArr);
            if (i == -1) {
                return sb.toString();
            }
            sb.append(cArr, 0, i);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOooOoOooO m16811oOOoooOOoo(String str, String str2) {
        this.f17024oOoOoOoO.put(str, str2);
        return this;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public oOoOoOoO m16812oOoOoOoO() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        CrashlyticsWorkers.m11363oOOoooOOoo();
        InputStream inputStream = null;
        String strM16810O000oO000o = null;
        inputStream = null;
        try {
            String strM16814oOooooOooo = m16814oOooooOooo(this.f17025oOooOoOooO, this.f17026oOooooOooo);
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("GET Request URL: " + strM16814oOooooOooo);
            httpsURLConnection = (HttpsURLConnection) new URL(strM16814oOooooOooo).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                for (Map.Entry entry : this.f17024oOoOoOoO.entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        strM16810O000oO000o = m16810O000oO000o(inputStream2);
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new oOoOoOoO(responseCode, strM16810O000oO000o);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String m16813oOooOoOooO(Map map) {
        StringBuilder sb = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        return sb.toString();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String m16814oOooooOooo(String str, Map map) {
        String strM16813oOooOoOooO = m16813oOooOoOooO(map);
        if (strM16813oOooOoOooO.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return str + "?" + strM16813oOooOoOooO;
        }
        if (!str.endsWith("&")) {
            strM16813oOooOoOooO = "&" + strM16813oOooOoOooO;
        }
        return str + strM16813oOooOoOooO;
    }
}
