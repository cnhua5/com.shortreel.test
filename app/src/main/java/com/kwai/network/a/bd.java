package com.kwai.network.a;

import androidx.webkit.ProxyConfig;
import java.io.InputStream;
import java.util.Locale;

/* loaded from: classes6.dex */
public interface bd {

    public enum a {
        HTTP(ProxyConfig.MATCH_HTTP),
        HTTPS("https"),
        FILE("file"),
        CONTENT("content"),
        ASSETS("assets"),
        DRAWABLE(com.thinkup.expressad.foundation.m0.mn.n),
        UNKNOWN("");

        public String a;
        public String b;

        a(String str) {
            this.a = str;
            this.b = str + "://";
        }

        public static a c(String str) {
            if (str != null) {
                for (a aVar : values()) {
                    aVar.getClass();
                    if (str.toLowerCase(Locale.US).startsWith(aVar.b)) {
                        return aVar;
                    }
                }
            }
            return UNKNOWN;
        }

        public String a(String str) {
            if (str.toLowerCase(Locale.US).startsWith(this.b)) {
                return str.substring(this.b.length());
            }
            throw new IllegalArgumentException(String.format("URI [%1$s] doesn't have expected scheme [%2$s]", str, this.a));
        }

        public String b(String str) {
            return this.b + str;
        }
    }

    InputStream a(String str, Object obj);
}
