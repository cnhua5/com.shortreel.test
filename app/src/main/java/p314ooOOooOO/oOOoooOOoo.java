package p314ooOOooOO;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.browser.trusted.sharing.ShareTarget;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.firebase.encoders.EncodingException;
import com.mbridge.msdk.foundation.download.Command;
import com.thinkup.core.common.n0.o;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p010O00oO00o.InterfaceC0851oOooOoOooO;
import p209o0Oooo0Ooo.InterfaceC6359oOooOoOooO;
import p312ooOOOooOOO.AbstractC6629O0oO0O0oO0;
import p312ooOOOooOOO.AbstractC6630O0oOOO0oOO;
import p312ooOOOooOOO.AbstractC6632O0oOoO0oOo;
import p312ooOOOooOOO.AbstractC6634O0oo0O0oo0;
import p312ooOOOooOOO.AbstractC6635O0oooO0ooo;
import p312ooOOOooOOO.AbstractC6636OOoOOOoO;
import p312ooOOOooOOO.AbstractC6640oOooOoOooO;
import p312ooOOOooOOO.O0ooO0oo;
import p312ooOOOooOOO.OOOoOOOo;
import p312ooOOOooOOO.OOo0OOo0;
import p312ooOOOooOOO.Oo00oOo00o;
import p312ooOOOooOOO.Oo0OOOo0OO;
import p313ooOOoooOOo.O0OOoO0OOo;
import p313ooOOoooOOo.O0Oo0O0Oo0;
import p314ooOOooOO.oOOoooOOoo;
import p317ooOo0ooOo0.C6673oOooooOooo;
import p318ooOoOooOoO.InterfaceC6676O0o0oO0o0o;
import p318ooOoOooOoO.O00ooO00oo;
import p318ooOoOooOoO.O0O0oO0O0o;
import p327oooO0oooO0.AbstractC6697oOooooOooo;
import p327oooO0oooO0.oOoOoOoO;

/* renamed from: ooOOȀooOOǖȀ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOOoooOOoo implements InterfaceC6676O0o0oO0o0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final InterfaceC0851oOooOoOooO f18969O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final InterfaceC0851oOooOoOooO f18970O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int f18971O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final URL f18972oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Context f18973oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC6359oOooOoOooO f18974oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ConnectivityManager f18975oOooooOooo;

    /* renamed from: ooOOȀooOOǖȀ.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final String f18976oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final URL f18977oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final AbstractC6629O0oO0O0oO0 f18978oOooooOooo;

        public oOooOoOooO(URL url, AbstractC6629O0oO0O0oO0 abstractC6629O0oO0O0oO0, String str) {
            this.f18977oOooOoOooO = url;
            this.f18978oOooooOooo = abstractC6629O0oO0O0oO0;
            this.f18976oOoOoOoO = str;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOooOoOooO m18885oOooOoOooO(URL url) {
            return new oOooOoOooO(url, this.f18978oOooooOooo, this.f18976oOoOoOoO);
        }
    }

    /* renamed from: ooOOȀooOOǖȀ.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6660oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long f18979oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f18980oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final URL f18981oOooooOooo;

        public C6660oOooooOooo(int i, URL url, long j) {
            this.f18980oOooOoOooO = i;
            this.f18981oOooooOooo = url;
            this.f18979oOoOoOoO = j;
        }
    }

    public oOOoooOOoo(Context context, InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO, InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO2, int i) {
        this.f18974oOooOoOooO = AbstractC6629O0oO0O0oO0.m18723oOooooOooo();
        this.f18973oOoOoOoO = context;
        this.f18975oOooooOooo = (ConnectivityManager) context.getSystemService("connectivity");
        this.f18972oOOoooOOoo = m18878O0oO0O0oO0(C6661oOooOoOooO.f18987oOoOoOoO);
        this.f18969O000oO000o = interfaceC0851oOooOoOooO2;
        this.f18970O00ooO00oo = interfaceC0851oOooOoOooO;
        this.f18971O0O0oO0O0o = i;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static String m18871O00ooO00oo(Context context) {
        String simOperator = m18875O0o00O0o00(context).getSimOperator();
        return simOperator != null ? simOperator : "";
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m18872O0O0oO0O0o(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return Oo00oOo00o.EnumC6637oOooooOooo.UNKNOWN_MOBILE_SUBTYPE.m18742oOooooOooo();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return Oo00oOo00o.EnumC6637oOooooOooo.COMBINED.m18742oOooooOooo();
        }
        if (Oo00oOo00o.EnumC6637oOooooOooo.m18741oOooOoOooO(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static int m18873O0OOoO0OOo(NetworkInfo networkInfo) {
        return networkInfo == null ? Oo00oOo00o.oOoOoOoO.NONE.m18740oOooooOooo() : networkInfo.getType();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static int m18874O0Oo0O0Oo0(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            p323ooo0oooo0o.oOooOoOooO.m19029oOOoooOOoo("CctTransportBackend", "Unable to find version code for package", e);
            return -1;
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static TelephonyManager m18875O0o00O0o00(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static long m18876O0o0OO0o0O() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static InputStream m18877O0o0oO0o0o(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static URL m18878O0oO0O0oO0(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid url: " + str, e);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ oOooOoOooO m18879oOOoooOOoo(oOooOoOooO oooooooooo, C6660oOooooOooo c6660oOooooOooo) {
        URL url = c6660oOooooOooo.f18981oOooooOooo;
        if (url == null) {
            return null;
        }
        p323ooo0oooo0o.oOooOoOooO.m19032oOooooOooo("CctTransportBackend", "Following redirect to: %s", url);
        return oooooooooo.m18885oOooOoOooO(c6660oOooooOooo.f18981oOooooOooo);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final C6660oOooooOooo m18881O000oO000o(oOooOoOooO oooooooooo) throws IOException {
        p323ooo0oooo0o.oOooOoOooO.m19027O00ooO00oo("CctTransportBackend", "Making request to: %s", oooooooooo.f18977oOooOoOooO);
        HttpURLConnection httpURLConnection = (HttpURLConnection) oooooooooo.f18977oOooOoOooO.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f18971O0O0oO0O0o);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
        httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", o.o0o);
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = oooooooooo.f18976oOoOoOoO;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f18974oOooOoOooO.mo16894oOooOoOooO(oooooooooo.f18978oOooooOooo, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    p323ooo0oooo0o.oOooOoOooO.m19027O00ooO00oo("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    p323ooo0oooo0o.oOooOoOooO.m19032oOooooOooo("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    p323ooo0oooo0o.oOooOoOooO.m19032oOooooOooo("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new C6660oOooooOooo(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new C6660oOooooOooo(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM18877O0o0oO0o0o = m18877O0o0oO0o0o(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            C6660oOooooOooo c6660oOooooOooo = new C6660oOooooOooo(responseCode, null, AbstractC6636OOoOOOoO.m18737oOooooOooo(new BufferedReader(new InputStreamReader(inputStreamM18877O0o0oO0o0o))).mo18716oOoOoOoO());
                            if (inputStreamM18877O0o0oO0o0o != null) {
                                inputStreamM18877O0o0oO0o0o.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c6660oOooooOooo;
                        } finally {
                        }
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (EncodingException e) {
            e = e;
            p323ooo0oooo0o.oOooOoOooO.m19029oOOoooOOoo("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C6660oOooooOooo(400, null, 0L);
        } catch (ConnectException e2) {
            e = e2;
            p323ooo0oooo0o.oOooOoOooO.m19029oOOoooOOoo("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C6660oOooooOooo(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            p323ooo0oooo0o.oOooOoOooO.m19029oOOoooOOoo("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C6660oOooooOooo(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            p323ooo0oooo0o.oOooOoOooO.m19029oOOoooOOoo("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C6660oOooooOooo(400, null, 0L);
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final AbstractC6629O0oO0O0oO0 m18882O0OooO0Ooo(O00ooO00oo o00ooO00oo) {
        OOOoOOOo.oOooOoOooO ooooooooooM18731O0o0OO0o0O;
        HashMap map = new HashMap();
        for (O0Oo0O0Oo0 o0Oo0O0Oo0 : o00ooO00oo.mo18984oOooooOooo()) {
            String strMo18797O0oO0O0oO0 = o0Oo0O0Oo0.mo18797O0oO0O0oO0();
            if (map.containsKey(strMo18797O0oO0O0oO0)) {
                ((List) map.get(strMo18797O0oO0O0oO0)).add(o0Oo0O0Oo0);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(o0Oo0O0Oo0);
                map.put(strMo18797O0oO0O0oO0, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            O0Oo0O0Oo0 o0Oo0O0Oo02 = (O0Oo0O0Oo0) ((List) entry.getValue()).get(0);
            OOo0OOo0.oOooOoOooO ooooooooooMo18715oOooooOooo = OOo0OOo0.m18733oOooOoOooO().mo18709O00ooO00oo(Oo0OOOo0OO.DEFAULT).mo18710O0O0oO0O0o(this.f18970O00ooO00oo.getTime()).mo18711O0OOoO0OOo(this.f18969O000oO000o.getTime()).mo18715oOooooOooo(AbstractC6630O0oOOO0oOO.m18725oOooOoOooO().mo18663oOoOoOoO(AbstractC6630O0oOOO0oOO.EnumC6631oOooooOooo.ANDROID_FIREBASE).mo18665oOooooOooo(AbstractC6640oOooOoOooO.m18768oOooOoOooO().mo18763O0o0oO0o0o(Integer.valueOf(o0Oo0O0Oo02.m18792O0Oo0O0Oo0("sdk-version"))).mo18760O0OooO0Ooo(o0Oo0O0Oo02.m18802oOooooOooo("model")).mo18756O00ooO00oo(o0Oo0O0Oo02.m18802oOooooOooo("hardware")).mo18764oOOoooOOoo(o0Oo0O0Oo02.m18802oOooooOooo("device")).mo18762O0o0OO0o0O(o0Oo0O0Oo02.m18802oOooooOooo(AppLovinEventTypes.USER_VIEWED_PRODUCT)).mo18761O0o00O0o00(o0Oo0O0Oo02.m18802oOooooOooo("os-uild")).mo18758O0OOoO0OOo(o0Oo0O0Oo02.m18802oOooooOooo("manufacturer")).mo18755O000oO000o(o0Oo0O0Oo02.m18802oOooooOooo("fingerprint")).mo18765oOoOoOoO(o0Oo0O0Oo02.m18802oOooooOooo("country")).mo18757O0O0oO0O0o(o0Oo0O0Oo02.m18802oOooooOooo("locale")).mo18759O0Oo0O0Oo0(o0Oo0O0Oo02.m18802oOooooOooo("mcc_mnc")).mo18767oOooooOooo(o0Oo0O0Oo02.m18802oOooooOooo("application_build")).mo18766oOooOoOooO()).mo18664oOooOoOooO());
            try {
                ooooooooooMo18715oOooooOooo.m18734O0Oo0O0Oo0(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                ooooooooooMo18715oOooooOooo.m18735O0OooO0Ooo((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (O0Oo0O0Oo0 o0Oo0O0Oo03 : (List) entry.getValue()) {
                O0OOoO0OOo o0OOoO0OOoMo18788O000oO000o = o0Oo0O0Oo03.mo18788O000oO000o();
                C6673oOooooOooo c6673oOooooOoooM18786oOooooOooo = o0OOoO0OOoMo18788O000oO000o.m18786oOooooOooo();
                if (c6673oOooooOoooM18786oOooooOooo.equals(C6673oOooooOooo.m18980oOooooOooo("proto"))) {
                    ooooooooooM18731O0o0OO0o0O = OOOoOOOo.m18731O0o0OO0o0O(o0OOoO0OOoMo18788O000oO000o.m18785oOooOoOooO());
                } else if (c6673oOooooOoooM18786oOooooOooo.equals(C6673oOooooOooo.m18980oOooooOooo("json"))) {
                    ooooooooooM18731O0o0OO0o0O = OOOoOOOo.m18730O0o00O0o00(new String(o0OOoO0OOoMo18788O000oO000o.m18785oOooOoOooO(), Charset.forName("UTF-8")));
                } else {
                    p323ooo0oooo0o.oOooOoOooO.m19028O0O0oO0O0o("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", c6673oOooooOoooM18786oOooooOooo);
                }
                ooooooooooM18731O0o0OO0o0O.mo18697oOOoooOOoo(o0Oo0O0Oo03.mo18789O00ooO00oo()).mo18691O000oO000o(o0Oo0O0Oo03.mo18798O0oOOO0oOO()).mo18696O0OooO0Ooo(o0Oo0O0Oo03.m18793O0OooO0Ooo("tz-offset")).mo18693O0O0oO0O0o(Oo00oOo00o.m18738oOooOoOooO().mo18719oOoOoOoO(Oo00oOo00o.oOoOoOoO.m18739oOooOoOooO(o0Oo0O0Oo03.m18792O0Oo0O0Oo0("net-type"))).mo18721oOooooOooo(Oo00oOo00o.EnumC6637oOooooOooo.m18741oOooOoOooO(o0Oo0O0Oo03.m18792O0Oo0O0Oo0("mobile-subtype"))).mo18720oOooOoOooO());
                if (o0Oo0O0Oo03.mo18800oOOoooOOoo() != null) {
                    ooooooooooM18731O0o0OO0o0O.mo18698oOoOoOoO(o0Oo0O0Oo03.mo18800oOOoooOOoo());
                }
                if (o0Oo0O0Oo03.mo18795O0o0OO0o0O() != null) {
                    ooooooooooM18731O0o0OO0o0O.mo18700oOooooOooo(AbstractC6632O0oOoO0oOo.m18726oOooOoOooO().mo18670oOooooOooo(AbstractC6635O0oooO0ooo.m18728oOooOoOooO().mo18681oOooooOooo(O0ooO0oo.m18729oOooOoOooO().mo18678oOooooOooo(o0Oo0O0Oo03.mo18795O0o0OO0o0O()).mo18677oOooOoOooO()).mo18680oOooOoOooO()).mo18668oOoOoOoO(AbstractC6632O0oOoO0oOo.EnumC6633oOooooOooo.EVENT_OVERRIDE).mo18669oOooOoOooO());
                }
                if (o0Oo0O0Oo03.mo18790O0O0oO0O0o() != null || o0Oo0O0Oo03.mo18791O0OOoO0OOo() != null) {
                    AbstractC6634O0oo0O0oo0.oOooOoOooO ooooooooooM18727oOooOoOooO = AbstractC6634O0oo0O0oo0.m18727oOooOoOooO();
                    if (o0Oo0O0Oo03.mo18790O0O0oO0O0o() != null) {
                        ooooooooooM18727oOooOoOooO.mo18675oOooooOooo(o0Oo0O0Oo03.mo18790O0O0oO0O0o());
                    }
                    if (o0Oo0O0Oo03.mo18791O0OOoO0OOo() != null) {
                        ooooooooooM18727oOooOoOooO.mo18673oOoOoOoO(o0Oo0O0Oo03.mo18791O0OOoO0OOo());
                    }
                    ooooooooooM18731O0o0OO0o0O.mo18692O00ooO00oo(ooooooooooM18727oOooOoOooO.mo18674oOooOoOooO());
                }
                arrayList3.add(ooooooooooM18731O0o0OO0o0O.mo18699oOooOoOooO());
            }
            ooooooooooMo18715oOooooOooo.mo18713oOoOoOoO(arrayList3);
            arrayList2.add(ooooooooooMo18715oOooooOooo.mo18714oOooOoOooO());
        }
        return AbstractC6629O0oO0O0oO0.m18722oOooOoOooO(arrayList2);
    }

    @Override // p318ooOoOooOoO.InterfaceC6676O0o0oO0o0o
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public O0Oo0O0Oo0 mo18883oOooOoOooO(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        NetworkInfo activeNetworkInfo = this.f18975oOooooOooo.getActiveNetworkInfo();
        return o0Oo0O0Oo0.m18799O0oOoO0oOo().m18816oOooOoOooO("sdk-version", Build.VERSION.SDK_INT).m18815oOoOoOoO("model", Build.MODEL).m18815oOoOoOoO("hardware", Build.HARDWARE).m18815oOoOoOoO("device", Build.DEVICE).m18815oOoOoOoO(AppLovinEventTypes.USER_VIEWED_PRODUCT, Build.PRODUCT).m18815oOoOoOoO("os-uild", Build.ID).m18815oOoOoOoO("manufacturer", Build.MANUFACTURER).m18815oOoOoOoO("fingerprint", Build.FINGERPRINT).m18817oOooooOooo("tz-offset", m18876O0o0OO0o0O()).m18816oOooOoOooO("net-type", m18873O0OOoO0OOo(activeNetworkInfo)).m18816oOooOoOooO("mobile-subtype", m18872O0O0oO0O0o(activeNetworkInfo)).m18815oOoOoOoO("country", Locale.getDefault().getCountry()).m18815oOoOoOoO("locale", Locale.getDefault().getLanguage()).m18815oOoOoOoO("mcc_mnc", m18871O00ooO00oo(this.f18973oOoOoOoO)).m18815oOoOoOoO("application_build", Integer.toString(m18874O0Oo0O0Oo0(this.f18973oOoOoOoO))).mo18814oOOoooOOoo();
    }

    @Override // p318ooOoOooOoO.InterfaceC6676O0o0oO0o0o
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O0O0oO0O0o mo18884oOooooOooo(O00ooO00oo o00ooO00oo) {
        AbstractC6629O0oO0O0oO0 abstractC6629O0oO0O0oO0M18882O0OooO0Ooo = m18882O0OooO0Ooo(o00ooO00oo);
        URL urlM18878O0oO0O0oO0 = this.f18972oOOoooOOoo;
        if (o00ooO00oo.mo18983oOoOoOoO() != null) {
            try {
                C6661oOooOoOooO c6661oOooOoOooOM18887oOoOoOoO = C6661oOooOoOooO.m18887oOoOoOoO(o00ooO00oo.mo18983oOoOoOoO());
                strM18889oOOoooOOoo = c6661oOooOoOooOM18887oOoOoOoO.m18889oOOoooOOoo() != null ? c6661oOooOoOooOM18887oOoOoOoO.m18889oOOoooOOoo() : null;
                if (c6661oOooOoOooOM18887oOoOoOoO.m18888O000oO000o() != null) {
                    urlM18878O0oO0O0oO0 = m18878O0oO0O0oO0(c6661oOooOoOooOM18887oOoOoOoO.m18888O000oO000o());
                }
            } catch (IllegalArgumentException unused) {
                return O0O0oO0O0o.m18991oOooOoOooO();
            }
        }
        try {
            C6660oOooooOooo c6660oOooooOooo = (C6660oOooooOooo) AbstractC6697oOooooOooo.m19177oOooOoOooO(5, new oOooOoOooO(urlM18878O0oO0O0oO0, abstractC6629O0oO0O0oO0M18882O0OooO0Ooo, strM18889oOOoooOOoo), new p327oooO0oooO0.oOooOoOooO() { // from class: ooOOȀooOOǖȀ.oOoooĚoOoooюĚ
                @Override // p327oooO0oooO0.oOooOoOooO
                public final Object apply(Object obj) {
                    return this.f18990oOooOoOooO.m18881O000oO000o((oOOoooOOoo.oOooOoOooO) obj);
                }
            }, new oOoOoOoO() { // from class: ooOOȀooOOǖȀ.oOoOŞoOoO๓Ş
                @Override // p327oooO0oooO0.oOoOoOoO
                /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
                public final Object mo18886oOooOoOooO(Object obj, Object obj2) {
                    return oOOoooOOoo.m18879oOOoooOOoo((oOOoooOOoo.oOooOoOooO) obj, (oOOoooOOoo.C6660oOooooOooo) obj2);
                }
            });
            int i = c6660oOooooOooo.f18980oOooOoOooO;
            if (i == 200) {
                return O0O0oO0O0o.m18988O000oO000o(c6660oOooooOooo.f18979oOoOoOoO);
            }
            if (i < 500 && i != 404) {
                return i == 400 ? O0O0oO0O0o.m18990oOOoooOOoo() : O0O0oO0O0o.m18991oOooOoOooO();
            }
            return O0O0oO0O0o.m18989O00ooO00oo();
        } catch (IOException e) {
            p323ooo0oooo0o.oOooOoOooO.m19029oOOoooOOoo("CctTransportBackend", "Could not make request to the backend", e);
            return O0O0oO0O0o.m18989O00ooO00oo();
        }
    }

    public oOOoooOOoo(Context context, InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO, InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO2) {
        this(context, interfaceC0851oOooOoOooO, interfaceC0851oOooOoOooO2, 130000);
    }
}
