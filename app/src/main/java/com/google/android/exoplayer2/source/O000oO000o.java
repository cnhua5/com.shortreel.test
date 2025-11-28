package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import java.util.Map;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p211o0Ooo0Oo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: com.google.android.exoplayer2.source.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O000oO000o implements InterfaceC4963oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f11584O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final byte[] f11585oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOooOoOooO f11586oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO f11587oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f11588oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.source.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo9788oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO);
    }

    public O000oO000o(InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO, int i, oOooOoOooO oooooooooo) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i > 0);
        this.f11587oOooOoOooO = interfaceC4963oOooOoOooO;
        this.f11588oOooooOooo = i;
        this.f11586oOoOoOoO = oooooooooo;
        this.f11585oOOoooOOoo = new byte[1];
        this.f11584O000oO000o = i;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Map getResponseHeaders() {
        return this.f11587oOooOoOooO.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        return this.f11587oOooOoOooO.getUri();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m9785oOoOoOoO() {
        if (this.f11587oOooOoOooO.read(this.f11585oOOoooOOoo, 0, 1) == -1) {
            return false;
        }
        int i = (this.f11585oOOoooOOoo[0] & 255) << 4;
        if (i == 0) {
            return true;
        }
        byte[] bArr = new byte[i];
        int i2 = i;
        int i3 = 0;
        while (i2 > 0) {
            int i4 = this.f11587oOooOoOooO.read(bArr, i3, i2);
            if (i4 == -1) {
                return false;
            }
            i3 += i4;
            i2 -= i4;
        }
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        if (i > 0) {
            this.f11586oOoOoOoO.mo9788oOooOoOooO(new C6454Oo0oOOo0oO(bArr, i));
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo9787oOooooOooo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC6373Oo0OoOo0Oo);
        this.f11587oOooOoOooO.mo9787oOooooOooo(interfaceC6373Oo0OoOo0Oo);
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) {
        if (this.f11584O000oO000o == 0) {
            if (!m9785oOoOoOoO()) {
                return -1;
            }
            this.f11584O000oO000o = this.f11588oOooooOooo;
        }
        int i3 = this.f11587oOooOoOooO.read(bArr, i, Math.min(this.f11584O000oO000o, i2));
        if (i3 != -1) {
            this.f11584O000oO000o -= i3;
        }
        return i3;
    }
}
