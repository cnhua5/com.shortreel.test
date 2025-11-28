package p211o0Ooo0Oo;

import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import java.io.InputStream;
import kotlin.UByte;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o0Ooəo0Ooٷə.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0Oo0O0Oo0 extends InputStream {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final O0o00O0o00 f17150O000oO000o;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f17154O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO f17155oOOoooOOoo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f17152O0O0oO0O0o = false;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f17153O0OOoO0OOo = false;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final byte[] f17151O00ooO00oo = new byte[1];

    public O0Oo0O0Oo0(InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO, O0o00O0o00 o0o00O0o00) {
        this.f17155oOOoooOOoo = interfaceC4963oOooOoOooO;
        this.f17150O000oO000o = o0o00O0o00;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f17153O0OOoO0OOo) {
            return;
        }
        this.f17155oOOoooOOoo.close();
        this.f17153O0OOoO0OOo = true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m16900oOooooOooo() {
        if (this.f17152O0O0oO0O0o) {
            return;
        }
        this.f17155oOOoooOOoo.mo9786oOooOoOooO(this.f17150O000oO000o);
        this.f17152O0O0oO0O0o = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f17151O00ooO00oo) == -1) {
            return -1;
        }
        return this.f17151O00ooO00oo[0] & UByte.MAX_VALUE;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f17153O0OOoO0OOo);
        m16900oOooooOooo();
        int i3 = this.f17155oOOoooOOoo.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.f17154O0Oo0O0Oo0 += i3;
        return i3;
    }
}
