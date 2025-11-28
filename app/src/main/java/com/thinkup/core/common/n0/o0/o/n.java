package com.thinkup.core.common.n0.o0.o;

import com.thinkup.core.common.n0.m.m0;
import com.thinkup.core.common.n0.o0.o0;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;

/* loaded from: classes7.dex */
public abstract class n {
    private static final int n = 0;
    private static final int o0 = 7;
    protected Socket o;
    private int om;
    private String oo;
    private final String m = getClass().getSimpleName();
    private byte[] on = null;
    private final byte[] m0 = new byte[1];

    private boolean m() {
        Socket socket = this.o;
        return (socket == null || !socket.isConnected() || this.o.isClosed()) ? false : true;
    }

    public abstract void o(o0 o0Var, o0.o oVar);

    public final void m(final o0 o0Var, final o0.o oVar) {
        com.thinkup.core.common.ooo.m.o0 o0Var2 = new com.thinkup.core.common.ooo.m.o0() { // from class: com.thinkup.core.common.n0.o0.o.n.1
            /* JADX WARN: Removed duplicated region for block: B:16:0x008c  */
            /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
            @Override // com.thinkup.core.common.ooo.m.o0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void o() {
                /*
                    r6 = this;
                    com.thinkup.core.common.n0.o0.o.n r0 = com.thinkup.core.common.n0.o0.o.n.this     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                    com.thinkup.core.common.n0.o0.o0 r1 = r2     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                    com.thinkup.core.common.n0.o0.o.n.o(r0, r1)     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                    com.thinkup.core.common.n0.o0.o.n r0 = com.thinkup.core.common.n0.o0.o.n.this     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                    com.thinkup.core.common.n0.o0.o0 r1 = r2     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                    com.thinkup.core.common.n0.o0.o0$o r2 = r3     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                    r0.o(r1, r2)     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                    return
                L11:
                    r0 = move-exception
                    goto L15
                L13:
                    r0 = move-exception
                    goto L1e
                L15:
                    com.thinkup.core.common.n0.o0.o.n r1 = com.thinkup.core.common.n0.o0.o.n.this
                    com.thinkup.core.common.n0.o0.o.n.o(r1)
                    r0.getMessage()
                    goto L50
                L1e:
                    com.thinkup.core.common.n0.o0.o.n r1 = com.thinkup.core.common.n0.o0.o.n.this
                    com.thinkup.core.common.n0.o0.o.n.o(r1)
                    r0.getMessage()
                    com.thinkup.core.common.n0.o0.o0 r1 = r2
                    r1.toString()
                    com.thinkup.core.common.n0.o0.o.n r1 = com.thinkup.core.common.n0.o0.o.n.this
                    com.thinkup.core.common.n0.o0.o.n.m(r1)
                    com.thinkup.core.common.n0.o0.o.n r1 = com.thinkup.core.common.n0.o0.o.n.this     // Catch: java.lang.Throwable -> L41
                    com.thinkup.core.common.n0.o0.o0 r2 = r2     // Catch: java.lang.Throwable -> L41
                    com.thinkup.core.common.n0.o0.o.n.o(r1, r2)     // Catch: java.lang.Throwable -> L41
                    com.thinkup.core.common.n0.o0.o.n r1 = com.thinkup.core.common.n0.o0.o.n.this     // Catch: java.lang.Throwable -> L41
                    com.thinkup.core.common.n0.o0.o0 r2 = r2     // Catch: java.lang.Throwable -> L41
                    com.thinkup.core.common.n0.o0.o0$o r3 = r3     // Catch: java.lang.Throwable -> L41
                    r1.o(r2, r3)     // Catch: java.lang.Throwable -> L41
                    goto L8f
                L41:
                    r1 = move-exception
                    com.thinkup.core.common.n0.o0.o.n r2 = com.thinkup.core.common.n0.o0.o.n.this
                    com.thinkup.core.common.n0.o0.o.n.o(r2)
                    r0.getMessage()
                    com.thinkup.core.common.n0.o0.o0 r0 = r2
                    r0.toString()
                    r0 = r1
                L50:
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>()
                    java.lang.String r2 = r0.getMessage()
                    r1.append(r2)
                    java.lang.String r2 = ","
                    r1.append(r2)
                    java.lang.StackTraceElement[] r2 = r0.getStackTrace()
                    java.lang.String r2 = com.thinkup.core.common.ooo.o0o.o(r2)
                    r1.append(r2)
                    java.lang.String r1 = r1.toString()
                    com.thinkup.core.common.n0.o0.o.n r2 = com.thinkup.core.common.n0.o0.o.n.this
                    com.thinkup.core.common.n0.o0.o.n.o(r2)
                    com.thinkup.core.common.n0.o0.o0 r2 = r2
                    com.thinkup.core.common.n0.o0.o.n r3 = com.thinkup.core.common.n0.o0.o.n.this
                    java.lang.String r3 = com.thinkup.core.common.n0.o0.o.n.n(r3)
                    com.thinkup.core.common.n0.o0.o.n r4 = com.thinkup.core.common.n0.o0.o.n.this
                    int r4 = com.thinkup.core.common.n0.o0.o.n.o0(r4)
                    java.lang.String r5 = ""
                    r2.o(r5, r1, r3, r4)
                    com.thinkup.core.common.n0.o0.o0$o r1 = r3
                    if (r1 == 0) goto L8f
                    r1.o(r0)
                L8f:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n0.o0.o.n.AnonymousClass1.o():void");
            }
        };
        if (o0Var.n() == 6) {
            com.thinkup.core.common.ooo.m.m.o().o(o0Var2, 2);
        } else {
            com.thinkup.core.common.ooo.m.m.o().o(o0Var2, 3);
        }
    }

    private void o(o0 o0Var) {
        synchronized (this) {
            try {
                if (this.o == null) {
                    Socket socket = new Socket();
                    this.o = socket;
                    socket.setSoTimeout(60000);
                }
                m0 m0VarG_ = o0Var.g_();
                if (m0VarG_ != null) {
                    this.oo = m0VarG_.o();
                    this.om = m0VarG_.m();
                    this.o.connect(new InetSocketAddress(this.oo, this.om), 30000);
                } else {
                    throw new IllegalArgumentException("The domain must not can be null or empty.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void m(o0 o0Var) {
        try {
            Socket socket = this.o;
            if (socket == null || !socket.isConnected() || this.o.isClosed()) {
                synchronized (this) {
                    try {
                        if (this.o == null) {
                            Socket socket2 = new Socket();
                            this.o = socket2;
                            socket2.setSoTimeout(60000);
                        }
                        m0 m0VarG_ = o0Var.g_();
                        if (m0VarG_ != null) {
                            this.oo = m0VarG_.o();
                            this.om = m0VarG_.m();
                            this.o.connect(new InetSocketAddress(this.oo, this.om), 30000);
                        } else {
                            throw new IllegalArgumentException("The domain must not can be null or empty.");
                        }
                    } finally {
                    }
                }
            }
            byte[] bArrOo = o0Var.oo();
            if (bArrOo != null) {
                int length = bArrOo.length;
                if (bArrOo.length == 0) {
                    return;
                }
                int i = length + 7;
                byte[] bArr = this.on;
                if (bArr == null || bArr.length < i) {
                    this.on = new byte[i];
                }
                byte[] bArr2 = this.on;
                bArr2[0] = 0;
                bArr2[1] = 3;
                bArr2[2] = (byte) o0Var.n();
                byte[] bArr3 = this.on;
                bArr3[3] = (byte) ((length >>> 24) & 255);
                bArr3[4] = (byte) ((length >>> 16) & 255);
                bArr3[5] = (byte) ((length >>> 8) & 255);
                bArr3[6] = (byte) (length & 255);
                System.arraycopy(bArrOo, 0, bArr3, 7, bArrOo.length);
                OutputStream outputStream = this.o.getOutputStream();
                outputStream.write(this.on, 0, i);
                outputStream.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void o() {
        synchronized (this) {
            try {
                Socket socket = this.o;
                if (socket != null) {
                    socket.close();
                    this.o = null;
                }
            } catch (Exception unused) {
            }
        }
    }

    public final int o(InputStream inputStream) throws SocketException {
        if (inputStream.read(this.m0, 0, 1) != -1) {
            byte[] bArr = this.m0;
            byte b = bArr[0];
            bArr[0] = 0;
            return b;
        }
        throw new SocketException("Socket.InputStream read length = -1!");
    }

    public static /* synthetic */ void m(n nVar) {
        synchronized (nVar) {
            try {
                Socket socket = nVar.o;
                if (socket != null) {
                    socket.close();
                    nVar.o = null;
                }
            } catch (Exception unused) {
            }
        }
    }
}
