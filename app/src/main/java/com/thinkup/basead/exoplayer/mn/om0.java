package com.thinkup.basead.exoplayer.mn;

import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* loaded from: classes7.dex */
public final class om0 extends BufferedOutputStream {
    private boolean o;

    public om0(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.o = true;
        try {
            flush();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if (th != null) {
            m00.o(th);
        }
    }

    public final void o(OutputStream outputStream) {
        o.m(this.o);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.o = false;
    }

    public om0(OutputStream outputStream, int i) {
        super(outputStream, i);
    }
}
