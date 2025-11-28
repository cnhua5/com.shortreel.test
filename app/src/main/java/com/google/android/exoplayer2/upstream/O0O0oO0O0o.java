package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import com.google.android.exoplayer2.upstream.O0O0oO0O0o;
import java.io.IOException;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p211o0Ooo0Oo.O0o00O0o00;

/* renamed from: com.google.android.exoplayer2.upstream.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0O0oO0O0o implements InterfaceC4963oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final O0O0oO0O0o f11884oOooOoOooO = new O0O0oO0O0o();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO f11885oOooooOooo = new InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO() { // from class: o0Ooəo0Ooٷə.O0oooŷO0oooـŷ
        @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO
        public final InterfaceC4963oOooOoOooO createDataSource() {
            return O0O0oO0O0o.m10056oOoOoOoO();
        }
    };

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ O0O0oO0O0o m10056oOoOoOoO() {
        return new O0O0oO0O0o();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo9787oOooooOooo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
    }
}
