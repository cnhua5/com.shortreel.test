package com.thinkup.core.common.no.m;

import androidx.webkit.ProxyConfig;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.core.common.no.m.oom;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes7.dex */
public final class o {
    final o0o m;
    final Proxy m0;
    final HostnameVerifier mm;
    final on mn;
    final SSLSocketFactory mo;
    final SocketFactory n;
    final oom o;
    final m o0;
    final List<n0> om;
    final ProxySelector on;
    final List<on0> oo;

    public o(String str, int i, o0o o0oVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, on onVar, m mVar, Proxy proxy, List<on0> list, List<n0> list2, ProxySelector proxySelector) {
        oom.o oVar = new oom.o();
        String str2 = sSLSocketFactory != null ? "https" : ProxyConfig.MATCH_HTTP;
        if (str2.equalsIgnoreCase(ProxyConfig.MATCH_HTTP)) {
            oVar.o = ProxyConfig.MATCH_HTTP;
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            oVar.o = "https";
        }
        oom.o oVarO = oVar.o(str);
        if (i <= 0 || i > 65535) {
            throw new IllegalArgumentException("unexpected port: ".concat(String.valueOf(i)));
        }
        oVarO.oo = i;
        this.o = oVarO.m();
        if (o0oVar == null) {
            throw new NullPointerException("dns == null");
        }
        this.m = o0oVar;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.n = socketFactory;
        if (mVar == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.o0 = mVar;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.oo = com.thinkup.core.common.no.m.o.n.o(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.om = com.thinkup.core.common.no.m.o.n.o(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.on = proxySelector;
        this.m0 = proxy;
        this.mo = sSLSocketFactory;
        this.mm = hostnameVerifier;
        this.mn = onVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.o.equals(oVar.o) && o(oVar);
    }

    public final int hashCode() {
        return ((((((((((((((((((this.o.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + this.m.hashCode()) * 31) + this.o0.hashCode()) * 31) + this.oo.hashCode()) * 31) + this.om.hashCode()) * 31) + this.on.hashCode()) * 31) + Objects.hashCode(this.m0)) * 31) + Objects.hashCode(this.mo)) * 31) + Objects.hashCode(this.mm)) * 31) + Objects.hashCode(this.mn);
    }

    public final o0o m() {
        return this.m;
    }

    public final Proxy m0() {
        return this.m0;
    }

    public final HostnameVerifier mm() {
        return this.mm;
    }

    public final on mn() {
        return this.mn;
    }

    public final SSLSocketFactory mo() {
        return this.mo;
    }

    public final SocketFactory n() {
        return this.n;
    }

    public final oom o() {
        return this.o;
    }

    public final m o0() {
        return this.o0;
    }

    public final List<n0> om() {
        return this.om;
    }

    public final ProxySelector on() {
        return this.on;
    }

    public final List<on0> oo() {
        return this.oo;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.o.no);
        sb.append(":");
        sb.append(this.o.nm);
        if (this.m0 != null) {
            sb.append(", proxy=");
            sb.append(this.m0);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.on);
        }
        sb.append("}");
        return sb.toString();
    }

    public final boolean o(o oVar) {
        return this.m.equals(oVar.m) && this.o0.equals(oVar.o0) && this.oo.equals(oVar.oo) && this.om.equals(oVar.om) && this.on.equals(oVar.on) && Objects.equals(this.m0, oVar.m0) && Objects.equals(this.mo, oVar.mo) && Objects.equals(this.mm, oVar.mm) && Objects.equals(this.mn, oVar.mn) && this.o.nm == oVar.o.nm;
    }
}
