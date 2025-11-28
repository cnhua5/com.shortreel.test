package p240oO00oO00;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.thinkup.core.common.n0.o;
import com.thinkup.expressad.videocommon.oo.m;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import p226o0oOoo0oOo.O0Oo0O0Oo0;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;
import p240oO00oO00.O00ooO00oo;
import p240oO00oO00.oOOoooOOoo;

/* renamed from: oO00ʠoO00๋ʠ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O000oO000o f17859oOoOoOoO = new O000oO000o();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f17860oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC6468oOooooOooo f17861oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Pattern f17858oOOoooOOoo = Pattern.compile("[0-9]+s");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Charset f17857O000oO000o = Charset.forName("UTF-8");

    public oOoOoOoO(Context context, InterfaceC6468oOooooOooo interfaceC6468oOooooOooo) {
        this.f17860oOooOoOooO = context;
        this.f17861oOooooOooo = interfaceC6468oOooooOooo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static byte[] m17851O0OOoO0OOo(JSONObject jSONObject) {
        return jSONObject.toString().getBytes("UTF-8");
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m17852O0Oo0O0Oo0(int i) {
        return i >= 200 && i < 300;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static void m17853O0OooO0Ooo() {
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static void m17854O0o00O0o00(HttpURLConnection httpURLConnection, String str, String str2, String str3) throws IOException {
        String strM17856O0oOOO0oOO = m17856O0oOOO0oOO(httpURLConnection);
        if (TextUtils.isEmpty(strM17856O0oOOO0oOO)) {
            return;
        }
        Log.w("Firebase-Installations", strM17856O0oOOO0oOO);
        Log.w("Firebase-Installations", m17859oOooOoOooO(str, str2, str3));
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static long m17855O0o0oO0o0o(String str) {
        Preconditions.checkArgument(f17858oOOoooOOoo.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static String m17856O0oOOO0oOO(HttpURLConnection httpURLConnection) throws IOException {
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f17857O000oO000o));
        try {
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append('\n');
                }
                String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return str;
            } catch (IOException unused2) {
                bufferedReader.close();
                return null;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (IOException unused3) {
                }
                throw th;
            }
        } catch (IOException unused4) {
            return null;
        }
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static void m17857O0oooO0ooo(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static JSONObject m17858oOoOoOoO() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:19.0.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m17859oOooOoOooO(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            str4 = "";
        } else {
            str4 = ", " + str;
        }
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, str4);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static JSONObject m17860oOooooOooo(String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put(m.ooo, str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:19.0.0");
            return jSONObject;
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public O00ooO00oo m17861O000oO000o(String str, String str2, String str3, String str4) throws FirebaseInstallationsException {
        int responseCode;
        O00ooO00oo o00ooO00ooM17866O0oOoO0oOo;
        if (!this.f17859oOoOoOoO.m17828oOooooOooo()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.oOooOoOooO.UNAVAILABLE);
        }
        URL urlM17863O0O0oO0O0o = m17863O0O0oO0O0o(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM17864O0o0OO0o0O = m17864O0o0OO0o0O(urlM17863O0O0oO0O0o, str);
            try {
                try {
                    httpURLConnectionM17864O0o0OO0o0O.setRequestMethod(ShareTarget.METHOD_POST);
                    httpURLConnectionM17864O0o0OO0o0O.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionM17864O0o0OO0o0O.setDoOutput(true);
                    m17868O0ooO0oo(httpURLConnectionM17864O0o0OO0o0O);
                    responseCode = httpURLConnectionM17864O0o0OO0o0O.getResponseCode();
                    this.f17859oOoOoOoO.m17826O00ooO00oo(responseCode);
                } catch (IOException | AssertionError unused) {
                }
                if (m17852O0Oo0O0Oo0(responseCode)) {
                    o00ooO00ooM17866O0oOoO0oOo = m17866O0oOoO0oOo(httpURLConnectionM17864O0o0OO0o0O);
                } else {
                    m17854O0o00O0o00(httpURLConnectionM17864O0o0OO0o0O, null, str, str3);
                    if (responseCode == 401 || responseCode == 404) {
                        o00ooO00ooM17866O0oOoO0oOo = O00ooO00oo.m17829oOooOoOooO().mo17836oOooooOooo(O00ooO00oo.EnumC6480oOooooOooo.AUTH_ERROR).mo17835oOooOoOooO();
                    } else {
                        if (responseCode == 429) {
                            throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.oOooOoOooO.TOO_MANY_REQUESTS);
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            m17853O0OooO0Ooo();
                            o00ooO00ooM17866O0oOoO0oOo = O00ooO00oo.m17829oOooOoOooO().mo17836oOooooOooo(O00ooO00oo.EnumC6480oOooooOooo.BAD_CONFIG).mo17835oOooOoOooO();
                        }
                    }
                }
                return o00ooO00ooM17866O0oOoO0oOo;
            } finally {
                httpURLConnectionM17864O0o0OO0o0O.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.oOooOoOooO.UNAVAILABLE);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String m17862O00ooO00oo() {
        try {
            Context context = this.f17860oOooOoOooO;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes != null) {
                return Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
            }
            Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.f17860oOooOoOooO.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("ContentValues", "No such package: " + this.f17860oOooOoOooO.getPackageName(), e);
            return null;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final URL m17863O0O0oO0O0o(String str) throws FirebaseInstallationsException {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e) {
            throw new FirebaseInstallationsException(e.getMessage(), FirebaseInstallationsException.oOooOoOooO.UNAVAILABLE);
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final HttpURLConnection m17864O0o0OO0o0O(URL url, String str) throws FirebaseInstallationsException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.addRequestProperty("Content-Type", o.o0o);
            httpURLConnection.addRequestProperty("Accept", o.o0o);
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f17860oOooOoOooO.getPackageName());
            O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) this.f17861oOooooOooo.get();
            if (o0Oo0O0Oo0 != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) Tasks.await(o0Oo0O0Oo0.mo17298oOooOoOooO()));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    Log.w("ContentValues", "Failed to get heartbeats header", e);
                } catch (ExecutionException e2) {
                    Log.w("ContentValues", "Failed to get heartbeats header", e2);
                }
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", m17862O00ooO00oo());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.oOooOoOooO.UNAVAILABLE);
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final oOOoooOOoo m17865O0oO0O0oO0(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f17857O000oO000o));
        O00ooO00oo.oOooOoOooO ooooooooooM17829oOooOoOooO = O00ooO00oo.m17829oOooOoOooO();
        oOOoooOOoo.oOooOoOooO ooooooooooM17838oOooOoOooO = oOOoooOOoo.m17838oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                ooooooooooM17838oOooOoOooO.mo17845O00ooO00oo(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                ooooooooooM17838oOooOoOooO.mo17847oOoOoOoO(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                ooooooooooM17838oOooOoOooO.mo17846oOOoooOOoo(jsonReader.nextString());
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals(BidResponsed.KEY_TOKEN)) {
                        ooooooooooM17829oOooOoOooO.mo17834oOoOoOoO(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        ooooooooooM17829oOooOoOooO.mo17833oOOoooOOoo(m17855O0o0oO0o0o(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                ooooooooooM17838oOooOoOooO.mo17849oOooooOooo(ooooooooooM17829oOooOoOooO.mo17835oOooOoOooO());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return ooooooooooM17838oOooOoOooO.mo17844O000oO000o(oOOoooOOoo.EnumC6481oOooooOooo.OK).mo17848oOooOoOooO();
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final O00ooO00oo m17866O0oOoO0oOo(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f17857O000oO000o));
        O00ooO00oo.oOooOoOooO ooooooooooM17829oOooOoOooO = O00ooO00oo.m17829oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals(BidResponsed.KEY_TOKEN)) {
                ooooooooooM17829oOooOoOooO.mo17834oOoOoOoO(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                ooooooooooM17829oOooOoOooO.mo17833oOOoooOOoo(m17855O0o0oO0o0o(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return ooooooooooM17829oOooOoOooO.mo17836oOooooOooo(O00ooO00oo.EnumC6480oOooooOooo.OK).mo17835oOooOoOooO();
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m17867O0oo0O0oo0(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        m17857O0oooO0ooo(httpURLConnection, m17851O0OOoO0OOo(m17860oOooooOooo(str, str2)));
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m17868O0ooO0oo(HttpURLConnection httpURLConnection) throws IOException {
        m17857O0oooO0ooo(httpURLConnection, m17851O0OOoO0OOo(m17858oOoOoOoO()));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOOoooOOoo m17869oOOoooOOoo(String str, String str2, String str3, String str4, String str5) throws FirebaseInstallationsException {
        int responseCode;
        oOOoooOOoo ooooooooooM17865O0oO0O0oO0;
        if (!this.f17859oOoOoOoO.m17828oOooooOooo()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.oOooOoOooO.UNAVAILABLE);
        }
        URL urlM17863O0O0oO0O0o = m17863O0O0oO0O0o(String.format("projects/%s/installations", str3));
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM17864O0o0OO0o0O = m17864O0o0OO0o0O(urlM17863O0O0oO0O0o, str);
            try {
                try {
                    httpURLConnectionM17864O0o0OO0o0O.setRequestMethod(ShareTarget.METHOD_POST);
                    httpURLConnectionM17864O0o0OO0o0O.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionM17864O0o0OO0o0O.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    m17867O0oo0O0oo0(httpURLConnectionM17864O0o0OO0o0O, str2, str4);
                    responseCode = httpURLConnectionM17864O0o0OO0o0O.getResponseCode();
                    this.f17859oOoOoOoO.m17826O00ooO00oo(responseCode);
                } catch (Throwable th) {
                    httpURLConnectionM17864O0o0OO0o0O.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
            if (m17852O0Oo0O0Oo0(responseCode)) {
                ooooooooooM17865O0oO0O0oO0 = m17865O0oO0O0oO0(httpURLConnectionM17864O0o0OO0o0O);
            } else {
                m17854O0o00O0o00(httpURLConnectionM17864O0o0OO0o0O, str4, str, str3);
                if (responseCode == 429) {
                    throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.oOooOoOooO.TOO_MANY_REQUESTS);
                }
                if (responseCode < 500 || responseCode >= 600) {
                    m17853O0OooO0Ooo();
                    ooooooooooM17865O0oO0O0oO0 = oOOoooOOoo.m17838oOooOoOooO().mo17844O000oO000o(oOOoooOOoo.EnumC6481oOooooOooo.BAD_CONFIG).mo17848oOooOoOooO();
                }
                httpURLConnectionM17864O0o0OO0o0O.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
            httpURLConnectionM17864O0o0OO0o0O.disconnect();
            TrafficStats.clearThreadStatsTag();
            return ooooooooooM17865O0oO0O0oO0;
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.oOooOoOooO.UNAVAILABLE);
    }
}
