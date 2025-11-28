package p313ooOOoooOOo;

import java.util.Arrays;
import p317ooOo0ooOo0.C6673oOooooOooo;

/* renamed from: ooOOoȂooOOoྔȂ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0OOoO0OOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6673oOooooOooo f18887oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final byte[] f18888oOooooOooo;

    public O0OOoO0OOo(C6673oOooooOooo c6673oOooooOooo, byte[] bArr) {
        if (c6673oOooooOooo == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f18887oOooOoOooO = c6673oOooooOooo;
        this.f18888oOooooOooo = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O0OOoO0OOo)) {
            return false;
        }
        O0OOoO0OOo o0OOoO0OOo = (O0OOoO0OOo) obj;
        if (this.f18887oOooOoOooO.equals(o0OOoO0OOo.f18887oOooOoOooO)) {
            return Arrays.equals(this.f18888oOooooOooo, o0OOoO0OOo.f18888oOooooOooo);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f18887oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f18888oOooooOooo);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public byte[] m18785oOooOoOooO() {
        return this.f18888oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public C6673oOooooOooo m18786oOooooOooo() {
        return this.f18887oOooOoOooO;
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f18887oOooOoOooO + ", bytes=[...]}";
    }
}
