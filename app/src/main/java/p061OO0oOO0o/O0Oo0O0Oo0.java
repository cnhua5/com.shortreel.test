package p061OO0oOO0o;

import java.util.NoSuchElementException;

/* renamed from: OO0oȽOO0oݨȽ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0Oo0O0Oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f1631O000oO000o;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f1634oOooOoOooO = 0;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f1635oOooooOooo = -1;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f1633oOoOoOoO = 0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int[] f1632oOOoooOOoo = new int[16];

    public O0Oo0O0Oo0() {
        this.f1631O000oO000o = r0.length - 1;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m1295O000oO000o() {
        int i = this.f1633oOoOoOoO;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f1632oOOoooOOoo;
        int i2 = this.f1634oOooOoOooO;
        int i3 = iArr[i2];
        this.f1634oOooOoOooO = (i2 + 1) & this.f1631O000oO000o;
        this.f1633oOoOoOoO = i - 1;
        return i3;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m1296oOOoooOOoo() {
        return this.f1633oOoOoOoO == 0;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m1297oOoOoOoO() {
        int[] iArr = this.f1632oOOoooOOoo;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i = this.f1634oOooOoOooO;
        int i2 = length2 - i;
        System.arraycopy(iArr, i, iArr2, 0, i2);
        System.arraycopy(this.f1632oOOoooOOoo, 0, iArr2, i2, i);
        this.f1634oOooOoOooO = 0;
        this.f1635oOooooOooo = this.f1633oOoOoOoO - 1;
        this.f1632oOOoooOOoo = iArr2;
        this.f1631O000oO000o = iArr2.length - 1;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m1298oOooOoOooO(int i) {
        if (this.f1633oOoOoOoO == this.f1632oOOoooOOoo.length) {
            m1297oOoOoOoO();
        }
        int i2 = (this.f1635oOooooOooo + 1) & this.f1631O000oO000o;
        this.f1635oOooooOooo = i2;
        this.f1632oOOoooOOoo[i2] = i;
        this.f1633oOoOoOoO++;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m1299oOooooOooo() {
        this.f1634oOooOoOooO = 0;
        this.f1635oOooooOooo = -1;
        this.f1633oOoOoOoO = 0;
    }
}
