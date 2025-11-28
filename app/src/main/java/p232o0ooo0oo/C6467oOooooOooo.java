package p232o0ooo0oo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: o0ooɜo0ooșɜ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6467oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final File f17706oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final File f17707oOooooOooo;

    /* renamed from: o0ooɜo0ooșɜ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends OutputStream {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean f17708O000oO000o = false;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final FileOutputStream f17709oOOoooOOoo;

        public oOooOoOooO(File file) {
            this.f17709oOOoooOOoo = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f17708O000oO000o) {
                return;
            }
            this.f17708O000oO000o = true;
            flush();
            try {
                this.f17709oOOoooOOoo.getFD().sync();
            } catch (IOException e) {
                AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("AtomicFile", "Failed to sync file descriptor:", e);
            }
            this.f17709oOOoooOOoo.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f17709oOOoooOOoo.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.f17709oOOoooOOoo.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f17709oOOoooOOoo.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.f17709oOOoooOOoo.write(bArr, i, i2);
        }
    }

    public C6467oOooooOooo(File file) {
        this.f17706oOooOoOooO = file;
        this.f17707oOooooOooo = new File(file.getPath() + ".bak");
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m17703O000oO000o() {
        if (this.f17707oOooooOooo.exists()) {
            this.f17706oOooOoOooO.delete();
            this.f17707oOooooOooo.renameTo(this.f17706oOooOoOooO);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public OutputStream m17704O00ooO00oo() throws IOException {
        if (this.f17706oOooOoOooO.exists()) {
            if (this.f17707oOooooOooo.exists()) {
                this.f17706oOooOoOooO.delete();
            } else if (!this.f17706oOooOoOooO.renameTo(this.f17707oOooooOooo)) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("AtomicFile", "Couldn't rename file " + this.f17706oOooOoOooO + " to backup file " + this.f17707oOooooOooo);
            }
        }
        try {
            return new oOooOoOooO(this.f17706oOooOoOooO);
        } catch (FileNotFoundException e) {
            File parentFile = this.f17706oOooOoOooO.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f17706oOooOoOooO, e);
            }
            try {
                return new oOooOoOooO(this.f17706oOooOoOooO);
            } catch (FileNotFoundException e2) {
                throw new IOException("Couldn't create " + this.f17706oOooOoOooO, e2);
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public InputStream m17705oOOoooOOoo() {
        m17703O000oO000o();
        return new FileInputStream(this.f17706oOooOoOooO);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m17706oOoOoOoO() {
        return this.f17706oOooOoOooO.exists() || this.f17707oOooooOooo.exists();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m17707oOooOoOooO() {
        this.f17706oOooOoOooO.delete();
        this.f17707oOooooOooo.delete();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m17708oOooooOooo(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f17707oOooooOooo.delete();
    }
}
