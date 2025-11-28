package com.thinkup.core.common.no.m.o.n;

import androidx.browser.trusted.sharing.ShareTarget;
import com.thinkup.core.common.no.m.m00;
import com.thinkup.core.common.no.m.m0m;
import com.thinkup.core.common.no.m.omm;
import com.thinkup.core.common.no.m.onm;
import com.thinkup.core.common.no.m.onn;
import com.thinkup.core.common.no.m.oom;
import com.thinkup.core.common.no.m.oon;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes7.dex */
public final class mm implements oon {
    private static final int o = 20;
    private final omm m;

    public mm(omm ommVar) {
        this.m = ommVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x019c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e8 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a8  */
    @Override // com.thinkup.core.common.no.m.oon
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.core.common.no.m.m00 o(com.thinkup.core.common.no.m.oon.o r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.n.mm.o(com.thinkup.core.common.no.m.oon$o):com.thinkup.core.common.no.m.m00");
    }

    private boolean o(IOException iOException, com.thinkup.core.common.no.m.o.m.mm mmVar, boolean z, onm onmVar) {
        if (this.m.o00()) {
            return !(z && o(iOException, onmVar)) && o(iOException, z) && mmVar.on();
        }
        return false;
    }

    private static boolean o(IOException iOException, onm onmVar) {
        onmVar.o0();
        return iOException instanceof FileNotFoundException;
    }

    private static boolean o(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private onm o(m00 m00Var, m0m m0mVar) throws ProtocolException {
        String strO;
        oom oomVarN;
        Proxy proxyN;
        if (m00Var != null) {
            int iN = m00Var.n();
            String strM = m00Var.o().m();
            if (iN == 307 || iN == 308) {
                if (!strM.equals(ShareTarget.METHOD_GET) && !strM.equals("HEAD")) {
                    return null;
                }
            } else {
                if (iN == 401) {
                    return this.m.mn().authenticate(m0mVar, m00Var);
                }
                if (iN == 503) {
                    if ((m00Var.mm() == null || m00Var.mm().n() != 503) && o(m00Var, Integer.MAX_VALUE) == 0) {
                        return m00Var.o();
                    }
                    return null;
                }
                if (iN == 407) {
                    if (m0mVar != null) {
                        proxyN = m0mVar.m();
                    } else {
                        proxyN = this.m.n();
                    }
                    if (proxyN.type() == Proxy.Type.HTTP) {
                        return this.m.n0().authenticate(m0mVar, m00Var);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (iN == 408) {
                    if (!this.m.o00()) {
                        return null;
                    }
                    m00Var.o().o0();
                    if ((m00Var.mm() == null || m00Var.mm().n() != 408) && o(m00Var, 0) <= 0) {
                        return m00Var.o();
                    }
                    return null;
                }
                switch (iN) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        return null;
                }
            }
            if (!this.m.nn() || (strO = m00Var.o("Location")) == null || (oomVarN = m00Var.o().o().n(strO)) == null) {
                return null;
            }
            if (!oomVarN.m().equals(m00Var.o().o().m()) && !this.m.nm()) {
                return null;
            }
            onm.o oVarOo = m00Var.o().oo();
            if (om.n(strM)) {
                boolean zEquals = strM.equals("PROPFIND");
                if (!strM.equals("PROPFIND")) {
                    oVarOo.o(ShareTarget.METHOD_GET, (onn) null);
                } else {
                    oVarOo.o(strM, zEquals ? m00Var.o().o0() : null);
                }
                if (!zEquals) {
                    oVarOo.m("Transfer-Encoding");
                    oVarOo.m("Content-Length");
                    oVarOo.m("Content-Type");
                }
            }
            if (!com.thinkup.core.common.no.m.o.n.o(m00Var.o().o(), oomVarN)) {
                oVarOo.m("Authorization");
            }
            return oVarOo.o(oomVarN).m();
        }
        throw new IllegalStateException();
    }

    private static int o(m00 m00Var, int i) {
        String strO = m00Var.o(CommonGatewayClient.HEADER_RETRY_AFTER);
        if (strO == null) {
            return i;
        }
        if (strO.matches("\\d+")) {
            return Integer.valueOf(strO).intValue();
        }
        return Integer.MAX_VALUE;
    }
}
