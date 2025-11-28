package p140OoOoOoOo;

import kotlin.UByte;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OoOoȮOoOoՏȮ.OoO0OƌOoO0Oҏƌ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OoO0OOoO0O {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f4103oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f4104oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final byte[] f4105oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f4106oOooooOooo;

    public OoO0OOoO0O(byte[] bArr) {
        this.f4105oOooOoOooO = bArr;
        this.f4106oOooooOooo = bArr.length;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m3435O000oO000o(int i) {
        int i2 = i / 8;
        int i3 = this.f4104oOoOoOoO + i2;
        this.f4104oOoOoOoO = i3;
        int i4 = this.f4103oOOoooOOoo + (i - (i2 * 8));
        this.f4103oOOoooOOoo = i4;
        if (i4 > 7) {
            this.f4104oOoOoOoO = i3 + 1;
            this.f4103oOOoooOOoo = i4 - 8;
        }
        m3438oOooOoOooO();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int m3436oOOoooOOoo(int i) {
        int i2 = this.f4104oOoOoOoO;
        int iMin = Math.min(i, 8 - this.f4103oOOoooOOoo);
        int i3 = i2 + 1;
        int i4 = ((this.f4105oOooOoOooO[i2] & UByte.MAX_VALUE) >> this.f4103oOOoooOOoo) & (255 >> (8 - iMin));
        while (iMin < i) {
            i4 |= (this.f4105oOooOoOooO[i3] & UByte.MAX_VALUE) << iMin;
            iMin += 8;
            i3++;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        m3435O000oO000o(i);
        return i5;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m3437oOoOoOoO() {
        boolean z = (((this.f4105oOooOoOooO[this.f4104oOoOoOoO] & UByte.MAX_VALUE) >> this.f4103oOOoooOOoo) & 1) == 1;
        m3435O000oO000o(1);
        return z;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m3438oOooOoOooO() {
        int i;
        int i2 = this.f4104oOoOoOoO;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(i2 >= 0 && (i2 < (i = this.f4106oOooooOooo) || (i2 == i && this.f4103oOOoooOOoo == 0)));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m3439oOooooOooo() {
        return (this.f4104oOoOoOoO * 8) + this.f4103oOOoooOOoo;
    }
}
