package com.kwai.network.library.neo2.rpn.util;

import android.net.Uri;
import androidx.annotation.Keep;
import com.kwai.network.a.aj;
import com.kwai.network.a.cj;
import com.thinkup.expressad.foundation.on.o;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class ExtraFunctions {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static cj f13347oOooOoOooO = new oOooOoOooO("urlEncode", 1);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static cj f13348oOooooOooo = new C5453oOooooOooo("urlDecode", 1);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static cj f13346oOoOoOoO = new oOoOoOoO("parseUrl", 1);

    @Keep
    public static class Url {
        public String fragment;
        public String host;
        public String path;
        public int port;
        public Map<String, String> query;
        public String scheme;
    }

    /* renamed from: com.kwai.network.library.neo2.rpn.util.ExtraFunctions$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO extends cj {
        public oOoOoOoO(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj == null) {
                return null;
            }
            try {
                Uri uri = Uri.parse((String) obj);
                Url url = new Url();
                url.scheme = uri.getScheme();
                url.host = uri.getHost();
                url.port = uri.getPort() > 0 ? uri.getPort() : 0;
                url.path = uri.getPath();
                url.query = new HashMap();
                for (String str : uri.getQueryParameterNames()) {
                    url.query.put(str, uri.getQueryParameter(str));
                }
                url.fragment = uri.getFragment();
                return url;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* renamed from: com.kwai.network.library.neo2.rpn.util.ExtraFunctions$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends cj {
        public oOooOoOooO(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj == null) {
                return "";
            }
            try {
                return URLEncoder.encode(String.valueOf(obj), o.moo0);
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException("urlEncode fail", e);
            }
        }
    }

    /* renamed from: com.kwai.network.library.neo2.rpn.util.ExtraFunctions$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C5453oOooooOooo extends cj {
        public C5453oOooooOooo(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj == null) {
                return "";
            }
            try {
                return URLDecoder.decode((String) obj, o.moo0);
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException("urlDecode fail", e);
            }
        }
    }
}
