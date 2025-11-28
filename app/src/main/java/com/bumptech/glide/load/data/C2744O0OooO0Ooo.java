package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.O0O0oO0O0o;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.oOOoooOOoo;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p137OoOoOOoOoO.O0OOoO0OOo;
import p180o00OOo00OO.C6163oOooooOooo;
import p180o00OOo00OO.O00ooO00oo;

/* renamed from: com.bumptech.glide.load.data.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C2744O0OooO0Ooo implements oOOoooOOoo {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final InterfaceC2745oOooooOooo f8053O0OooO0Ooo = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f8054O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final InterfaceC2745oOooooOooo f8055O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public HttpURLConnection f8056O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public InputStream f8057O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public volatile boolean f8058O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O0OOoO0OOo f8059oOOoooOOoo;

    /* renamed from: com.bumptech.glide.load.data.O0OooūO0Oooېū$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements InterfaceC2745oOooooOooo {
        @Override // com.bumptech.glide.load.data.C2744O0OooO0Ooo.InterfaceC2745oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public HttpURLConnection mo6779oOooOoOooO(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* renamed from: com.bumptech.glide.load.data.O0OooūO0Oooېū$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC2745oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        HttpURLConnection mo6779oOooOoOooO(URL url);
    }

    public C2744O0OooO0Ooo(O0OOoO0OOo o0OOoO0OOo, int i) {
        this(o0OOoO0OOo, i, f8053O0OooO0Ooo);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m6773O000oO000o(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m6774O0O0oO0O0o(int i) {
        return i / 100 == 2;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m6775O0OOoO0OOo(int i) {
        return i / 100 == 3;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final InputStream m6776O00ooO00oo(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f8057O0OOoO0OOo = C6163oOooooOooo.m16143oOOoooOOoo(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f8057O0OOoO0OOo = httpURLConnection.getInputStream();
            }
            return this.f8057O0OOoO0OOo;
        } catch (IOException e) {
            throw new HttpException("Failed to obtain InputStream", m6773O000oO000o(httpURLConnection), e);
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final InputStream m6777O0Oo0O0Oo0(URL url, int i, URL url2, Map map) throws IOException {
        if (i >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionM6778oOOoooOOoo = m6778oOOoooOOoo(url, map);
        this.f8056O0O0oO0O0o = httpURLConnectionM6778oOOoooOOoo;
        try {
            httpURLConnectionM6778oOOoooOOoo.connect();
            this.f8057O0OOoO0OOo = this.f8056O0O0oO0O0o.getInputStream();
            if (this.f8058O0Oo0O0Oo0) {
                return null;
            }
            int iM6773O000oO000o = m6773O000oO000o(this.f8056O0O0oO0O0o);
            if (m6774O0O0oO0O0o(iM6773O000oO000o)) {
                return m6776O00ooO00oo(this.f8056O0O0oO0O0o);
            }
            if (!m6775O0OOoO0OOo(iM6773O000oO000o)) {
                if (iM6773O000oO000o == -1) {
                    throw new HttpException(iM6773O000oO000o);
                }
                try {
                    throw new HttpException(this.f8056O0O0oO0O0o.getResponseMessage(), iM6773O000oO000o);
                } catch (IOException e) {
                    throw new HttpException("Failed to get a response message", iM6773O000oO000o, e);
                }
            }
            String headerField = this.f8056O0O0oO0O0o.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iM6773O000oO000o);
            }
            try {
                URL url3 = new URL(url, headerField);
                mo3069oOooooOooo();
                return m6777O0Oo0O0Oo0(url3, i + 1, url, map);
            } catch (MalformedURLException e2) {
                throw new HttpException("Bad redirect url: " + headerField, iM6773O000oO000o, e2);
            }
        } catch (IOException e3) {
            throw new HttpException("Failed to connect or obtain data", m6773O000oO000o(this.f8056O0O0oO0O0o), e3);
        }
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    public void cancel() {
        this.f8058O0Oo0O0Oo0 = true;
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    public EnumC1195oOooOoOooO getDataSource() {
        return EnumC1195oOooOoOooO.REMOTE;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final HttpURLConnection m6778oOOoooOOoo(URL url, Map map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionMo6779oOooOoOooO = this.f8055O00ooO00oo.mo6779oOooOoOooO(url);
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnectionMo6779oOooOoOooO.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnectionMo6779oOooOoOooO.setConnectTimeout(this.f8054O000oO000o);
            httpURLConnectionMo6779oOooOoOooO.setReadTimeout(this.f8054O000oO000o);
            httpURLConnectionMo6779oOooOoOooO.setUseCaches(false);
            httpURLConnectionMo6779oOooOoOooO.setDoInput(true);
            httpURLConnectionMo6779oOooOoOooO.setInstanceFollowRedirects(false);
            return httpURLConnectionMo6779oOooOoOooO;
        } catch (IOException e) {
            throw new HttpException("URL.openConnection threw", 0, e);
        }
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo3067oOoOoOoO(O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo.oOooOoOooO oooooooooo) {
        long jM16089oOooooOooo = O00ooO00oo.m16089oOooooOooo();
        try {
            try {
                oooooooooo.mo3041oOOoooOOoo(m6777O0Oo0O0Oo0(this.f8059oOOoooOOoo.m3277O0OOoO0OOo(), 0, null, this.f8059oOOoooOOoo.m3274O000oO000o()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + O00ooO00oo.m16088oOooOoOooO(jM16089oOooooOooo));
                }
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                oooooooooo.mo3040O000oO000o(e);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + O00ooO00oo.m16088oOooOoOooO(jM16089oOooooOooo));
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + O00ooO00oo.m16088oOooOoOooO(jM16089oOooooOooo));
            }
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public Class mo3068oOooOoOooO() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo3069oOooooOooo() throws IOException {
        InputStream inputStream = this.f8057O0OOoO0OOo;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f8056O0O0oO0O0o;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f8056O0O0oO0O0o = null;
    }

    public C2744O0OooO0Ooo(O0OOoO0OOo o0OOoO0OOo, int i, InterfaceC2745oOooooOooo interfaceC2745oOooooOooo) {
        this.f8059oOOoooOOoo = o0OOoO0OOo;
        this.f8054O000oO000o = i;
        this.f8055O00ooO00oo = interfaceC2745oOooooOooo;
    }
}
