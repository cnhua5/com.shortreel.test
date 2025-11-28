package com.thinkup.core.common.no.n;

import java.util.zip.Deflater;

/* loaded from: classes7.dex */
public final class on implements oom {
    private final Deflater m;
    private boolean n;
    private final o0 o;

    private on(oom oomVar, Deflater deflater) {
        this(nm.o(oomVar), deflater);
    }

    @Override // com.thinkup.core.common.no.n.oom, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.n) {
            return;
        }
        try {
            m();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.m.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.o.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.n = true;
        if (th != null) {
            omo.o(th);
        }
    }

    @Override // com.thinkup.core.common.no.n.oom, java.io.Flushable
    public final void flush() {
        o(true);
        this.o.flush();
    }

    public final void m() {
        this.m.finish();
        o(false);
    }

    @Override // com.thinkup.core.common.no.n.oom
    public final void o(n nVar, long j) {
        omo.o(nVar.n, 0L, j);
        while (j > 0) {
            o0n o0nVar = nVar.m;
            int iMin = (int) Math.min(j, o0nVar.oo - o0nVar.o0);
            this.m.setInput(o0nVar.n, o0nVar.o0, iMin);
            o(false);
            long j2 = iMin;
            nVar.n -= j2;
            int i = o0nVar.o0 + iMin;
            o0nVar.o0 = i;
            if (i == o0nVar.oo) {
                nVar.m = o0nVar.n();
                oo0.o(o0nVar);
            }
            j -= j2;
        }
    }

    public final String toString() {
        return "DeflaterSink(" + this.o + ")";
    }

    public on(o0 o0Var, Deflater deflater) {
        if (o0Var == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (deflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.o = o0Var;
        this.m = deflater;
    }

    private void o(boolean z) {
        o0n o0nVarOn;
        int iDeflate;
        n nVarN = this.o.n();
        while (true) {
            o0nVarOn = nVarN.on(1);
            if (z) {
                Deflater deflater = this.m;
                byte[] bArr = o0nVarOn.n;
                int i = o0nVarOn.oo;
                iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
            } else {
                Deflater deflater2 = this.m;
                byte[] bArr2 = o0nVarOn.n;
                int i2 = o0nVarOn.oo;
                iDeflate = deflater2.deflate(bArr2, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                o0nVarOn.oo += iDeflate;
                nVarN.n += iDeflate;
                this.o.omn();
            } else if (this.m.needsInput()) {
                break;
            }
        }
        if (o0nVarOn.o0 == o0nVarOn.oo) {
            nVarN.m = o0nVarOn.n();
            oo0.o(o0nVarOn);
        }
    }

    @Override // com.thinkup.core.common.no.n.oom
    public final om0 o() {
        return this.o.o();
    }
}
