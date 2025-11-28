package p121Oo0oOo0o;

import java.io.BufferedOutputStream;
import java.io.OutputStream;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo0oɚOo0oϨɚ.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1219O0o0OO0o0O extends BufferedOutputStream {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean f3375oOOoooOOoo;

    public C1219O0o0OO0o0O(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f3375oOOoooOOoo = true;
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
            AbstractC6462OooOoOooOo.m17658oO0oOoO0oO(th);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m2755oOooooOooo(OutputStream outputStream) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f3375oOOoooOOoo);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f3375oOOoooOOoo = false;
    }

    public C1219O0o0OO0o0O(OutputStream outputStream, int i) {
        super(outputStream, i);
    }
}
