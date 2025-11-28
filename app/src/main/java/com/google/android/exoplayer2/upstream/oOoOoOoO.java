package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.exoplayer2.upstream.oOoOoOoO;
import com.google.common.base.InterfaceC5160O0oOoO0oOo;
import com.google.common.collect.AbstractC5183O0oooO0ooo;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.google.common.collect.AbstractC5219o00Ooo00Oo;
import com.mbridge.msdk.foundation.download.Command;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import p211o0Ooo0Oo.C6369O0oo0O0oo0;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p211o0Ooo0Oo.O000oO000o;
import p211o0Ooo0Oo.O0o00O0o00;
import p211o0Ooo0Oo.O0ooO0oo;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.upstream.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOoOoOoO extends O000oO000o implements InterfaceC4963oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean f11958O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f11959O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int f11960O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final String f11961O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final C6369O0oo0O0oo0 f11962O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final C6369O0oo0O0oo0 f11963O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final boolean f11964O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public InterfaceC5160O0oOoO0oOo f11965O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public O0o00O0o00 f11966O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public HttpURLConnection f11967O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public InputStream f11968O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean f11969O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f11970O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public long f11971O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public long f11972O0ooO0oo;

    /* renamed from: com.google.android.exoplayer2.upstream.oOoOŞoOoO๓Ş$oOoOŞoOoO๓Ş, reason: invalid class name and collision with other inner class name */
    public static class C0275oOoOoOoO extends AbstractC5183O0oooO0ooo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Map f11973oOOoooOOoo;

        public C0275oOoOoOoO(Map map) {
            this.f11973oOOoooOOoo = map;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static /* synthetic */ boolean m10113oOooOoOooO(String str) {
            return str != null;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static /* synthetic */ boolean m10114oOooooOooo(Map.Entry entry) {
            return entry.getKey() != null;
        }

        @Override // com.google.common.collect.AbstractC5183O0oooO0ooo, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return super.standardContainsValue(obj);
        }

        @Override // com.google.common.collect.AbstractC5183O0oooO0ooo, java.util.Map
        public Set entrySet() {
            return AbstractC5219o00Ooo00Oo.m11092oOooooOooo(super.entrySet(), new InterfaceC5160O0oOoO0oOo() { // from class: o0Ooəo0Ooٷə.O0oOoųO0oOoৈų
                @Override // com.google.common.base.InterfaceC5160O0oOoO0oOo
                public final boolean apply(Object obj) {
                    return oOoOoOoO.C0275oOoOoOoO.m10114oOooooOooo((Map.Entry) obj);
                }
            });
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.standardEquals(obj);
        }

        @Override // java.util.Map
        public int hashCode() {
            return super.standardHashCode();
        }

        @Override // com.google.common.collect.AbstractC5183O0oooO0ooo, java.util.Map
        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
        }

        @Override // com.google.common.collect.AbstractC5183O0oooO0ooo, java.util.Map
        public Set keySet() {
            return AbstractC5219o00Ooo00Oo.m11092oOooooOooo(super.keySet(), new InterfaceC5160O0oOoO0oOo() { // from class: o0Ooəo0Ooٷə.O0oOOŲO0oOOࢲŲ
                @Override // com.google.common.base.InterfaceC5160O0oOoO0oOo
                public final boolean apply(Object obj) {
                    return oOoOoOoO.C0275oOoOoOoO.m10113oOooOoOooO((String) obj);
                }
            });
        }

        @Override // com.google.common.collect.AbstractC5183O0oooO0ooo, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }

        @Override // com.google.common.collect.OOOoOOOo
        /* renamed from: delegate */
        public Map mo11235oOooOoOooO() {
            return this.f11973oOOoooOOoo;
        }

        @Override // com.google.common.collect.AbstractC5183O0oooO0ooo, java.util.Map
        public List get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4962oOooooOooo implements O000oO000o {

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public boolean f11976O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public boolean f11977O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public String f11978oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public InterfaceC5160O0oOoO0oOo f11979oOoOoOoO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public InterfaceC6373Oo0OoOo0Oo f11981oOooooOooo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final C6369O0oo0O0oo0 f11980oOooOoOooO = new C6369O0oo0O0oo0();

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f11974O000oO000o = 8000;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int f11975O00ooO00oo = 8000;

        @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public oOoOoOoO createDataSource() {
            oOoOoOoO oooooooo = new oOoOoOoO(this.f11978oOOoooOOoo, this.f11974O000oO000o, this.f11975O00ooO00oo, this.f11976O0O0oO0O0o, this.f11980oOooOoOooO, this.f11979oOoOoOoO, this.f11977O0OOoO0OOo);
            InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo = this.f11981oOooooOooo;
            if (interfaceC6373Oo0OoOo0Oo != null) {
                oooooooo.mo9787oOooooOooo(interfaceC6373Oo0OoOo0Oo);
            }
            return oooooooo;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public C4962oOooooOooo m10116oOooooOooo(String str) {
            this.f11978oOOoooOOoo = str;
            return this;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m10104O0Oo0O0Oo0(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static void m10105O0o0OO0o0O(HttpURLConnection httpURLConnection, long j) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i;
        if (httpURLConnection == null || (i = AbstractC6462OooOoOooOo.f17702oOooOoOooO) < 19 || i > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j <= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) AbstractC6466oOooOoOooO.m17693O000oO000o(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m10106O0O0oO0O0o() {
        HttpURLConnection httpURLConnection = this.f11967O0oO0O0oO0;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f11967O0oO0O0oO0 = null;
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final URL m10107O0OOoO0OOo(URL url, String str, O0o00O0o00 o0o00O0o00) throws HttpDataSource$HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource$HttpDataSourceException("Null location redirect", o0o00O0o00, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !ProxyConfig.MATCH_HTTP.equals(protocol)) {
                throw new HttpDataSource$HttpDataSourceException("Unsupported protocol redirect: " + protocol, o0o00O0o00, 2001, 1);
            }
            if (this.f11958O000oO000o || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new HttpDataSource$HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", o0o00O0o00, 2001, 1);
        } catch (MalformedURLException e) {
            throw new HttpDataSource$HttpDataSourceException(e, o0o00O0o00, 2001, 1);
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final HttpURLConnection m10108O0OooO0Ooo(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        HttpURLConnection httpURLConnectionM10110O0o0oO0o0o = m10110O0o0oO0o0o(url);
        httpURLConnectionM10110O0o0oO0o0o.setConnectTimeout(this.f11959O00ooO00oo);
        httpURLConnectionM10110O0o0oO0o0o.setReadTimeout(this.f11960O0O0oO0O0o);
        HashMap map2 = new HashMap();
        C6369O0oo0O0oo0 c6369O0oo0O0oo0 = this.f11962O0Oo0O0Oo0;
        if (c6369O0oo0O0oo0 != null) {
            map2.putAll(c6369O0oo0O0oo0.m16939oOooOoOooO());
        }
        map2.putAll(this.f11963O0OooO0Ooo.m16939oOooOoOooO());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionM10110O0o0oO0o0o.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strM16941oOooOoOooO = O0ooO0oo.m16941oOooOoOooO(j, j2);
        if (strM16941oOooOoOooO != null) {
            httpURLConnectionM10110O0o0oO0o0o.setRequestProperty(Command.HTTP_HEADER_RANGE, strM16941oOooOoOooO);
        }
        String str = this.f11961O0OOoO0OOo;
        if (str != null) {
            httpURLConnectionM10110O0o0oO0o0o.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, str);
        }
        httpURLConnectionM10110O0o0oO0o0o.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnectionM10110O0o0oO0o0o.setInstanceFollowRedirects(z2);
        httpURLConnectionM10110O0o0oO0o0o.setDoOutput(bArr != null);
        httpURLConnectionM10110O0o0oO0o0o.setRequestMethod(O0o00O0o00.m16902oOoOoOoO(i));
        if (bArr == null) {
            httpURLConnectionM10110O0o0oO0o0o.connect();
            return httpURLConnectionM10110O0o0oO0o0o;
        }
        httpURLConnectionM10110O0o0oO0o0o.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionM10110O0o0oO0o0o.connect();
        OutputStream outputStream = httpURLConnectionM10110O0o0oO0o0o.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionM10110O0o0oO0o0o;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final HttpURLConnection m10109O0o00O0o00(O0o00O0o00 o0o00O0o00) throws IOException {
        HttpURLConnection httpURLConnectionM10108O0OooO0Ooo;
        URL url = new URL(o0o00O0o00.f17165oOooOoOooO.toString());
        int i = o0o00O0o00.f17164oOoOoOoO;
        byte[] bArr = o0o00O0o00.f17163oOOoooOOoo;
        long j = o0o00O0o00.f17158O0O0oO0O0o;
        long j2 = o0o00O0o00.f17159O0OOoO0OOo;
        int i2 = 1;
        boolean zM16904oOOoooOOoo = o0o00O0o00.m16904oOOoooOOoo(1);
        if (!this.f11958O000oO000o && !this.f11964O0o00O0o00) {
            return m10108O0OooO0Ooo(url, i, bArr, j, j2, zM16904oOOoooOOoo, true, o0o00O0o00.f17156O000oO000o);
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i3 > 20) {
                throw new HttpDataSource$HttpDataSourceException(new NoRouteToHostException("Too many redirects: " + i4), o0o00O0o00, 2001, 1);
            }
            httpURLConnectionM10108O0OooO0Ooo = m10108O0OooO0Ooo(url, i, bArr, j, j2, zM16904oOOoooOOoo, false, o0o00O0o00.f17156O000oO000o);
            int responseCode = httpURLConnectionM10108O0OooO0Ooo.getResponseCode();
            String headerField = httpURLConnectionM10108O0OooO0Ooo.getHeaderField("Location");
            if ((i == i2 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionM10108O0OooO0Ooo.disconnect();
                url = m10107O0OOoO0OOo(url, headerField, o0o00O0o00);
            } else {
                if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionM10108O0OooO0Ooo.disconnect();
                if (!this.f11964O0o00O0o00 || responseCode != 302) {
                    bArr = null;
                    i = 1;
                }
                url = m10107O0OOoO0OOo(url, headerField, o0o00O0o00);
            }
            i3 = i4;
            i2 = 1;
        }
        return httpURLConnectionM10108O0OooO0Ooo;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public HttpURLConnection m10110O0o0oO0o0o(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final int m10111O0oO0O0oO0(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f11972O0ooO0oo;
        if (j != -1) {
            long j2 = j - this.f11971O0oooO0ooo;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int i3 = ((InputStream) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f11968O0oOOO0oOO)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.f11971O0oooO0ooo += i3;
        m16899oOoOoOoO(i3);
        return i3;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m10112O0oOOO0oOO(long j, O0o00O0o00 o0o00O0o00) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int i = ((InputStream) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f11968O0oOOO0oOO)).read(bArr, 0, (int) Math.min(j, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), o0o00O0o00, 2000, 1);
            }
            if (i == -1) {
                throw new HttpDataSource$HttpDataSourceException(o0o00O0o00, 2008, 1);
            }
            j -= i;
            m16899oOoOoOoO(i);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
        try {
            InputStream inputStream = this.f11968O0oOOO0oOO;
            if (inputStream != null) {
                long j = this.f11972O0ooO0oo;
                long j2 = -1;
                if (j != -1) {
                    j2 = j - this.f11971O0oooO0ooo;
                }
                m10105O0o0OO0o0O(this.f11967O0oO0O0oO0, j2);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new HttpDataSource$HttpDataSourceException(e, (O0o00O0o00) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f11966O0o0oO0o0o), 2000, 3);
                }
            }
        } finally {
            this.f11968O0oOOO0oOO = null;
            m10106O0O0oO0O0o();
            if (this.f11969O0oOoO0oOo) {
                this.f11969O0oOoO0oOo = false;
                m16898oOOoooOOoo();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.f11967O0oO0O0oO0;
        return httpURLConnection == null ? AbstractC5188Oo0OoOo0Oo.m10902O0OooO0Ooo() : new C0275oOoOoOoO(httpURLConnection.getHeaderFields());
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f11967O0oO0O0oO0;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(final O0o00O0o00 o0o00O0o00) throws IOException, NumberFormatException {
        byte[] bArrM17665oOOOOoOOOO;
        this.f11966O0o0oO0o0o = o0o00O0o00;
        long j = 0;
        this.f11971O0oooO0ooo = 0L;
        this.f11972O0ooO0oo = 0L;
        m16896O000oO000o(o0o00O0o00);
        try {
            HttpURLConnection httpURLConnectionM10109O0o00O0o00 = m10109O0o00O0o00(o0o00O0o00);
            this.f11967O0oO0O0oO0 = httpURLConnectionM10109O0o00O0o00;
            this.f11970O0oo0O0oo0 = httpURLConnectionM10109O0o00O0o00.getResponseCode();
            String responseMessage = httpURLConnectionM10109O0o00O0o00.getResponseMessage();
            int i = this.f11970O0oo0O0oo0;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM10109O0o00O0o00.getHeaderFields();
                if (this.f11970O0oo0O0oo0 == 416) {
                    if (o0o00O0o00.f17158O0O0oO0O0o == O0ooO0oo.m16940oOoOoOoO(httpURLConnectionM10109O0o00O0o00.getHeaderField("Content-Range"))) {
                        this.f11969O0oOoO0oOo = true;
                        m16897O00ooO00oo(o0o00O0o00);
                        long j2 = o0o00O0o00.f17159O0OOoO0OOo;
                        if (j2 != -1) {
                            return j2;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM10109O0o00O0o00.getErrorStream();
                try {
                    bArrM17665oOOOOoOOOO = errorStream != null ? AbstractC6462OooOoOooOo.m17665oOOOOoOOOO(errorStream) : AbstractC6462OooOoOooOo.f17690O00ooO00oo;
                } catch (IOException unused) {
                    bArrM17665oOOOOoOOOO = AbstractC6462OooOoOooOo.f17690O00ooO00oo;
                }
                byte[] bArr = bArrM17665oOOOOoOOOO;
                m10106O0O0oO0O0o();
                throw new HttpDataSource$InvalidResponseCodeException(this.f11970O0oo0O0oo0, responseMessage, this.f11970O0oo0O0oo0 == 416 ? new DataSourceException(2008) : null, headerFields, o0o00O0o00, bArr);
            }
            final String contentType = httpURLConnectionM10109O0o00O0o00.getContentType();
            InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo = this.f11965O0o0OO0o0O;
            if (interfaceC5160O0oOoO0oOo != null && !interfaceC5160O0oOoO0oOo.apply(contentType)) {
                m10106O0O0oO0O0o();
                throw new HttpDataSource$HttpDataSourceException(contentType, o0o00O0o00) { // from class: com.google.android.exoplayer2.upstream.HttpDataSource$InvalidContentTypeException
                    public final String contentType;

                    {
                        super("Invalid content type: " + contentType, o0o00O0o00, 2003, 1);
                        this.contentType = contentType;
                    }
                };
            }
            if (this.f11970O0oo0O0oo0 == 200) {
                long j3 = o0o00O0o00.f17158O0O0oO0O0o;
                if (j3 != 0) {
                    j = j3;
                }
            }
            boolean zM10104O0Oo0O0Oo0 = m10104O0Oo0O0Oo0(httpURLConnectionM10109O0o00O0o00);
            if (zM10104O0Oo0O0Oo0) {
                this.f11972O0ooO0oo = o0o00O0o00.f17159O0OOoO0OOo;
            } else {
                long j4 = o0o00O0o00.f17159O0OOoO0OOo;
                if (j4 != -1) {
                    this.f11972O0ooO0oo = j4;
                } else {
                    long jM16942oOooooOooo = O0ooO0oo.m16942oOooooOooo(httpURLConnectionM10109O0o00O0o00.getHeaderField("Content-Length"), httpURLConnectionM10109O0o00O0o00.getHeaderField("Content-Range"));
                    this.f11972O0ooO0oo = jM16942oOooooOooo != -1 ? jM16942oOooooOooo - j : -1L;
                }
            }
            try {
                this.f11968O0oOOO0oOO = httpURLConnectionM10109O0o00O0o00.getInputStream();
                if (zM10104O0Oo0O0Oo0) {
                    this.f11968O0oOOO0oOO = new GZIPInputStream(this.f11968O0oOOO0oOO);
                }
                this.f11969O0oOoO0oOo = true;
                m16897O00ooO00oo(o0o00O0o00);
                try {
                    m10112O0oOOO0oOO(j, o0o00O0o00);
                    return this.f11972O0ooO0oo;
                } catch (IOException e) {
                    m10106O0O0oO0O0o();
                    if (e instanceof HttpDataSource$HttpDataSourceException) {
                        throw ((HttpDataSource$HttpDataSourceException) e);
                    }
                    throw new HttpDataSource$HttpDataSourceException(e, o0o00O0o00, 2000, 1);
                }
            } catch (IOException e2) {
                m10106O0O0oO0O0o();
                throw new HttpDataSource$HttpDataSourceException(e2, o0o00O0o00, 2000, 1);
            }
        } catch (IOException e3) {
            m10106O0O0oO0O0o();
            throw HttpDataSource$HttpDataSourceException.m10030oOoOoOoO(e3, o0o00O0o00, 1);
        }
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) throws HttpDataSource$HttpDataSourceException {
        try {
            return m10111O0oO0O0oO0(bArr, i, i2);
        } catch (IOException e) {
            throw HttpDataSource$HttpDataSourceException.m10030oOoOoOoO(e, (O0o00O0o00) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f11966O0o0oO0o0o), 2);
        }
    }

    public oOoOoOoO(String str, int i, int i2, boolean z, C6369O0oo0O0oo0 c6369O0oo0O0oo0, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo, boolean z2) {
        super(true);
        this.f11961O0OOoO0OOo = str;
        this.f11959O00ooO00oo = i;
        this.f11960O0O0oO0O0o = i2;
        this.f11958O000oO000o = z;
        this.f11962O0Oo0O0Oo0 = c6369O0oo0O0oo0;
        this.f11965O0o0OO0o0O = interfaceC5160O0oOoO0oOo;
        this.f11963O0OooO0Ooo = new C6369O0oo0O0oo0();
        this.f11964O0o00O0o00 = z2;
    }
}
