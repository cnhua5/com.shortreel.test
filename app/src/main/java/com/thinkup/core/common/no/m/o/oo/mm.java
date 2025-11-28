package com.thinkup.core.common.no.m.o.oo;

import com.thinkup.core.common.no.m.o.oo.o0;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;

/* loaded from: classes7.dex */
final class mm implements Closeable {
    private static final Logger m = Logger.getLogger(oo.class.getName());
    private final com.thinkup.core.common.no.n.o0 n;
    final o0.m o;
    private final boolean o0;
    private int om;
    private boolean on;
    private final com.thinkup.core.common.no.n.n oo;

    public mm(com.thinkup.core.common.no.n.o0 o0Var, boolean z) {
        this.n = o0Var;
        this.o0 = z;
        com.thinkup.core.common.no.n.n nVar = new com.thinkup.core.common.no.n.n();
        this.oo = nVar;
        this.o = new o0.m(nVar);
        this.om = 16384;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.on = true;
        this.n.close();
    }

    public final synchronized void m() {
        if (this.on) {
            throw new IOException("closed");
        }
        this.n.flush();
    }

    public final int n() {
        return this.om;
    }

    public final synchronized void o() {
        try {
            if (this.on) {
                throw new IOException("closed");
            }
            if (this.o0) {
                Logger logger = m;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(com.thinkup.core.common.no.m.o.n.o(">> CONNECTION %s", oo.o.on()));
                }
                this.n.o0(oo.o.mn());
                this.n.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void m(no noVar) {
        try {
            if (!this.on) {
                int i = 0;
                o(0, noVar.m() * 6, (byte) 4, (byte) 0);
                while (i < 10) {
                    if (noVar.o(i)) {
                        this.n.mn(i == 4 ? 3 : i == 7 ? 4 : i);
                        this.n.mo(noVar.m(i));
                    }
                    i++;
                }
                this.n.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void o(no noVar) {
        try {
            if (!this.on) {
                this.om = noVar.n(this.om);
                if (noVar.n() != -1) {
                    this.o.o(noVar.n());
                }
                o(0, 0, (byte) 4, (byte) 1);
                this.n.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void m(int i, long j) {
        while (j > 0) {
            int iMin = (int) Math.min(this.om, j);
            long j2 = iMin;
            j -= j2;
            o(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.n.o(this.oo, j2);
        }
    }

    public final synchronized void o(int i, int i2, List<n> list) {
        if (!this.on) {
            this.o.o(list);
            long jM = this.oo.m();
            int iMin = (int) Math.min(this.om - 4, jM);
            long j = iMin;
            o(i, iMin + 4, (byte) 5, jM == j ? (byte) 4 : (byte) 0);
            this.n.mo(i2 & Integer.MAX_VALUE);
            this.n.o(this.oo, j);
            if (jM > j) {
                m(i, jM - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void o(int i, m mVar) {
        if (!this.on) {
            if (mVar.n0 != -1) {
                o(i, 4, (byte) 3, (byte) 0);
                this.n.mo(mVar.n0);
                this.n.flush();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void o(boolean z, int i, com.thinkup.core.common.no.n.n nVar, int i2) {
        if (!this.on) {
            o(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
            if (i2 > 0) {
                this.n.o(nVar, i2);
            }
        } else {
            throw new IOException("closed");
        }
    }

    private void o(int i, byte b, com.thinkup.core.common.no.n.n nVar, int i2) {
        o(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.n.o(nVar, i2);
        }
    }

    public final synchronized void o(boolean z, int i, int i2) {
        if (!this.on) {
            o(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.n.mo(i);
            this.n.mo(i2);
            this.n.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void o(int i, m mVar, byte[] bArr) {
        try {
            if (!this.on) {
                if (mVar.n0 != -1) {
                    o(0, bArr.length + 8, (byte) 7, (byte) 0);
                    this.n.mo(i);
                    this.n.mo(mVar.n0);
                    if (bArr.length > 0) {
                        this.n.o0(bArr);
                    }
                    this.n.flush();
                } else {
                    throw oo.o("errorCode.httpCode == -1", new Object[0]);
                }
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void o(int i, long j) {
        if (this.on) {
            throw new IOException("closed");
        }
        if (j != 0 && j <= 2147483647L) {
            o(i, 4, (byte) 8, (byte) 0);
            this.n.mo((int) j);
            this.n.flush();
        } else {
            throw oo.o("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
    }

    private void o(int i, int i2, byte b, byte b2) {
        Logger logger = m;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(oo.o(false, i, i2, b, b2));
        }
        int i3 = this.om;
        if (i2 > i3) {
            throw oo.o("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) == 0) {
            o(this.n, i2);
            this.n.n0(b & UByte.MAX_VALUE);
            this.n.n0(b2 & UByte.MAX_VALUE);
            this.n.mo(i & Integer.MAX_VALUE);
            return;
        }
        throw oo.o("reserved bit set: %s", Integer.valueOf(i));
    }

    private static void o(com.thinkup.core.common.no.n.o0 o0Var, int i) {
        o0Var.n0((i >>> 16) & 255);
        o0Var.n0((i >>> 8) & 255);
        o0Var.n0(i & 255);
    }

    public final synchronized void o(boolean z, int i, List<n> list) {
        if (!this.on) {
            this.o.o(list);
            long jM = this.oo.m();
            int iMin = (int) Math.min(this.om, jM);
            long j = iMin;
            byte b = jM == j ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            o(i, iMin, (byte) 1, b);
            this.n.o(this.oo, j);
            if (jM > j) {
                m(i, jM - j);
            }
        } else {
            throw new IOException("closed");
        }
    }
}
