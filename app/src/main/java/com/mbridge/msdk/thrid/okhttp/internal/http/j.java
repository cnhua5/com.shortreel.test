package com.mbridge.msdk.thrid.okhttp.internal.http;

import androidx.browser.trusted.sharing.ShareTarget;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.q;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.x;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes6.dex */
public final class j implements r {
    private final t a;
    private final boolean b;
    private volatile com.mbridge.msdk.thrid.okhttp.internal.connection.g c;
    private Object d;
    private volatile boolean e;

    public j(t tVar, boolean z) {
        this.a = tVar;
        this.b = z;
    }

    public void a() throws IOException {
        this.e = true;
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = this.c;
        if (gVar != null) {
            gVar.a();
        }
    }

    public boolean b() {
        return this.e;
    }

    public void a(Object obj) {
        this.d = obj;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.r
    public y a(r.a aVar) throws IOException {
        y yVarA;
        w wVarD = aVar.d();
        g gVar = (g) aVar;
        com.mbridge.msdk.thrid.okhttp.d dVarE = gVar.e();
        n nVarG = gVar.g();
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar2 = new com.mbridge.msdk.thrid.okhttp.internal.connection.g(this.a.f(), a(wVarD.g()), dVarE, nVarG, this.d);
        this.c = gVar2;
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar3 = gVar2;
        int i = 0;
        y yVar = null;
        w wVar = wVarD;
        while (!this.e) {
            try {
                try {
                    yVarA = gVar.a(wVar, gVar3, null, null);
                    if (yVar != null) {
                        yVarA = yVarA.o().d(yVar.o().a((z) null).a()).a();
                    }
                } catch (com.mbridge.msdk.thrid.okhttp.internal.connection.e e) {
                    if (!a(e.b(), gVar3, false, wVar)) {
                        throw e.a();
                    }
                } catch (IOException e2) {
                    if (!a(e2, gVar3, !(e2 instanceof com.mbridge.msdk.thrid.okhttp.internal.http2.a), wVar)) {
                        throw e2;
                    }
                }
                try {
                    w wVarA = a(yVarA, gVar3.h());
                    if (wVarA == null) {
                        gVar3.f();
                        return yVarA;
                    }
                    com.mbridge.msdk.thrid.okhttp.internal.c.a(yVarA.d());
                    int i2 = i + 1;
                    if (i2 <= 20) {
                        wVarA.a();
                        if (!a(yVarA, wVarA.g())) {
                            gVar3.f();
                            com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar4 = new com.mbridge.msdk.thrid.okhttp.internal.connection.g(this.a.f(), a(wVarA.g()), dVarE, nVarG, this.d);
                            this.c = gVar4;
                            yVar = yVarA;
                            gVar3 = gVar4;
                        } else {
                            if (gVar3.b() != null) {
                                throw new IllegalStateException("Closing the body of " + yVarA + " didn't close its backing stream. Bad interceptor?");
                            }
                            yVar = yVarA;
                        }
                        wVar = wVarA;
                        i = i2;
                    } else {
                        gVar3.f();
                        throw new ProtocolException("Too many follow-up requests: " + i2);
                    }
                } catch (IOException e3) {
                    gVar3.f();
                    throw e3;
                }
            } catch (Throwable th) {
                gVar3.a((IOException) null);
                gVar3.f();
                throw th;
            }
        }
        gVar3.f();
        throw new IOException("Canceled");
    }

    private com.mbridge.msdk.thrid.okhttp.a a(q qVar) {
        SSLSocketFactory sSLSocketFactoryB;
        HostnameVerifier hostnameVerifierO;
        com.mbridge.msdk.thrid.okhttp.e eVarC;
        if (qVar.h()) {
            sSLSocketFactoryB = this.a.B();
            hostnameVerifierO = this.a.o();
            eVarC = this.a.c();
        } else {
            sSLSocketFactoryB = null;
            hostnameVerifierO = null;
            eVarC = null;
        }
        return new com.mbridge.msdk.thrid.okhttp.a(qVar.g(), qVar.j(), this.a.k(), this.a.A(), sSLSocketFactoryB, hostnameVerifierO, eVarC, this.a.w(), this.a.v(), this.a.u(), this.a.g(), this.a.x());
    }

    private boolean a(IOException iOException, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, boolean z, w wVar) throws IOException {
        gVar.a(iOException);
        if (this.a.z()) {
            return !(z && a(iOException, wVar)) && a(iOException, z) && gVar.d();
        }
        return false;
    }

    private boolean a(IOException iOException, w wVar) {
        wVar.a();
        return iOException instanceof FileNotFoundException;
    }

    private boolean a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private w a(y yVar, a0 a0Var) throws IOException {
        String strB;
        q qVarE;
        if (yVar != null) {
            int iK = yVar.k();
            String strE = yVar.r().e();
            if (iK == 307 || iK == 308) {
                if (!strE.equals(ShareTarget.METHOD_GET) && !strE.equals("HEAD")) {
                    return null;
                }
            } else {
                if (iK == 401) {
                    return this.a.a().a(a0Var, yVar);
                }
                if (iK == 503) {
                    if ((yVar.p() == null || yVar.p().k() != 503) && a(yVar, Integer.MAX_VALUE) == 0) {
                        return yVar.r();
                    }
                    return null;
                }
                if (iK == 407) {
                    if (a0Var.b().type() == Proxy.Type.HTTP) {
                        return this.a.w().a(a0Var, yVar);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (iK == 408) {
                    if (!this.a.z()) {
                        return null;
                    }
                    yVar.r().a();
                    if ((yVar.p() == null || yVar.p().k() != 408) && a(yVar, 0) <= 0) {
                        return yVar.r();
                    }
                    return null;
                }
                switch (iK) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        return null;
                }
            }
            if (!this.a.m() || (strB = yVar.b("Location")) == null || (qVarE = yVar.r().g().e(strB)) == null) {
                return null;
            }
            if (!qVarE.l().equals(yVar.r().g().l()) && !this.a.n()) {
                return null;
            }
            w.a aVarF = yVar.r().f();
            if (f.a(strE)) {
                boolean zC = f.c(strE);
                if (f.b(strE)) {
                    aVarF.a(ShareTarget.METHOD_GET, (x) null);
                } else {
                    aVarF.a(strE, zC ? yVar.r().a() : null);
                }
                if (!zC) {
                    aVarF.a("Transfer-Encoding");
                    aVarF.a("Content-Length");
                    aVarF.a("Content-Type");
                }
            }
            if (!a(yVar, qVarE)) {
                aVarF.a("Authorization");
            }
            return aVarF.a(qVarE).a();
        }
        throw new IllegalStateException();
    }

    private int a(y yVar, int i) {
        String strB = yVar.b(CommonGatewayClient.HEADER_RETRY_AFTER);
        if (strB == null) {
            return i;
        }
        if (strB.matches("\\d+")) {
            return Integer.valueOf(strB).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private boolean a(y yVar, q qVar) {
        q qVarG = yVar.r().g();
        return qVarG.g().equals(qVar.g()) && qVarG.j() == qVar.j() && qVarG.l().equals(qVar.l());
    }
}
