package com.thinkup.basead.exoplayer.mn;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes7.dex */
public final class m {
    private static final String o = "AtomicFile";
    private final File m;
    private final File n;

    public static final class o extends OutputStream {
        private boolean m = false;
        private final FileOutputStream o;

        public o(File file) {
            this.o = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.m) {
                return;
            }
            this.m = true;
            flush();
            try {
                this.o.getFD().sync();
            } catch (IOException e) {
                Log.w(m.o, "Failed to sync file descriptor:", e);
            }
            this.o.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() throws IOException {
            this.o.flush();
        }

        @Override // java.io.OutputStream
        public final void write(int i) throws IOException {
            this.o.write(i);
        }

        @Override // java.io.OutputStream
        public final void write(@NonNull byte[] bArr) throws IOException {
            this.o.write(bArr);
        }

        @Override // java.io.OutputStream
        public final void write(@NonNull byte[] bArr, int i, int i2) throws IOException {
            this.o.write(bArr, i, i2);
        }
    }

    public m(File file) {
        this.m = file;
        this.n = new File(file.getPath() + ".bak");
    }

    private void o0() {
        if (this.n.exists()) {
            this.m.delete();
            this.n.renameTo(this.m);
        }
    }

    public final OutputStream m() throws IOException {
        if (this.m.exists()) {
            if (this.n.exists()) {
                this.m.delete();
            } else if (!this.m.renameTo(this.n)) {
                Log.w(o, "Couldn't rename file " + this.m + " to backup file " + this.n);
            }
        }
        try {
            return new o(this.m);
        } catch (FileNotFoundException e) {
            if (!this.m.getParentFile().mkdirs()) {
                throw new IOException("Couldn't create directory " + this.m, e);
            }
            try {
                return new o(this.m);
            } catch (FileNotFoundException e2) {
                throw new IOException("Couldn't create " + this.m, e2);
            }
        }
    }

    public final InputStream n() {
        if (this.n.exists()) {
            this.m.delete();
            this.n.renameTo(this.m);
        }
        return new FileInputStream(this.m);
    }

    public final void o() {
        this.m.delete();
        this.n.delete();
    }

    public final void o(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.n.delete();
    }
}
