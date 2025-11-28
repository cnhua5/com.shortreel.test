package p066OOO0OOO0;

import java.util.Arrays;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OOO0ȻOOO0ůȻ.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OOo0OOo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f1942O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public byte[] f1943oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f1944oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f1945oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f1946oOooooOooo;

    public OOo0OOo0(int i, int i2) {
        this.f1945oOooOoOooO = i;
        byte[] bArr = new byte[i2 + 3];
        this.f1943oOOoooOOoo = bArr;
        bArr[2] = 1;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m1423O000oO000o(int i) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f1946oOooooOooo);
        boolean z = i == this.f1945oOooOoOooO;
        this.f1946oOooooOooo = z;
        if (z) {
            this.f1942O000oO000o = 3;
            this.f1944oOoOoOoO = false;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m1424oOOoooOOoo() {
        this.f1946oOooooOooo = false;
        this.f1944oOoOoOoO = false;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m1425oOoOoOoO() {
        return this.f1944oOoOoOoO;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m1426oOooOoOooO(byte[] bArr, int i, int i2) {
        if (this.f1946oOooooOooo) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f1943oOOoooOOoo;
            int length = bArr2.length;
            int i4 = this.f1942O000oO000o;
            if (length < i4 + i3) {
                this.f1943oOOoooOOoo = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f1943oOOoooOOoo, this.f1942O000oO000o, i3);
            this.f1942O000oO000o += i3;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m1427oOooooOooo(int i) {
        if (!this.f1946oOooooOooo) {
            return false;
        }
        this.f1942O000oO000o -= i;
        this.f1946oOooooOooo = false;
        this.f1944oOoOoOoO = true;
        return true;
    }
}
