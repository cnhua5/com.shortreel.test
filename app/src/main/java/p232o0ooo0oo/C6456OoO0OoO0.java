package p232o0ooo0oo;

import kotlin.UByte;

/* renamed from: o0ooɜo0ooșɜ.OoO0ƊOoO0јƊ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6456OoO0OoO0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f17667oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f17668oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public byte[] f17669oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f17670oOooooOooo;

    public C6456OoO0OoO0(byte[] bArr, int i, int i2) {
        m17543O0Oo0O0Oo0(bArr, i, i2);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m17539O000oO000o(int i) {
        int i2;
        this.f17667oOOoooOOoo += i;
        int i3 = 0;
        while (true) {
            i2 = this.f17667oOOoooOOoo;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.f17667oOOoooOOoo = i4;
            byte[] bArr = this.f17669oOooOoOooO;
            int i5 = this.f17668oOoOoOoO;
            i3 |= (bArr[i5] & UByte.MAX_VALUE) << i4;
            if (!m17544O0OooO0Ooo(i5 + 1)) {
                i = 1;
            }
            this.f17668oOoOoOoO = i5 + i;
        }
        byte[] bArr2 = this.f17669oOooOoOooO;
        int i6 = this.f17668oOoOoOoO;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & UByte.MAX_VALUE) >> (8 - i2)));
        if (i2 == 8) {
            this.f17667oOOoooOOoo = 0;
            this.f17668oOoOoOoO = i6 + (m17544O0OooO0Ooo(i6 + 1) ? 2 : 1);
        }
        m17549oOooOoOooO();
        return i7;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int m17540O00ooO00oo() {
        int i = 0;
        while (!m17547oOOoooOOoo()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? m17539O000oO000o(i) : 0);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int m17541O0O0oO0O0o() {
        int iM17540O00ooO00oo = m17540O00ooO00oo();
        return (iM17540O00ooO00oo % 2 == 0 ? -1 : 1) * ((iM17540O00ooO00oo + 1) / 2);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int m17542O0OOoO0OOo() {
        return m17540O00ooO00oo();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m17543O0Oo0O0Oo0(byte[] bArr, int i, int i2) {
        this.f17669oOooOoOooO = bArr;
        this.f17668oOoOoOoO = i;
        this.f17670oOooooOooo = i2;
        this.f17667oOOoooOOoo = 0;
        m17549oOooOoOooO();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final boolean m17544O0OooO0Ooo(int i) {
        if (2 > i || i >= this.f17670oOooooOooo) {
            return false;
        }
        byte[] bArr = this.f17669oOooOoOooO;
        return bArr[i] == 3 && bArr[i + (-2)] == 0 && bArr[i - 1] == 0;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m17545O0o00O0o00() {
        int i = this.f17667oOOoooOOoo + 1;
        this.f17667oOOoooOOoo = i;
        if (i == 8) {
            this.f17667oOOoooOOoo = 0;
            int i2 = this.f17668oOoOoOoO;
            this.f17668oOoOoOoO = i2 + (m17544O0OooO0Ooo(i2 + 1) ? 2 : 1);
        }
        m17549oOooOoOooO();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m17546O0o0OO0o0O(int i) {
        int i2 = this.f17668oOoOoOoO;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.f17668oOoOoOoO = i4;
        int i5 = this.f17667oOOoooOOoo + (i - (i3 * 8));
        this.f17667oOOoooOOoo = i5;
        if (i5 > 7) {
            this.f17668oOoOoOoO = i4 + 1;
            this.f17667oOOoooOOoo = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f17668oOoOoOoO) {
                m17549oOooOoOooO();
                return;
            } else if (m17544O0OooO0Ooo(i2)) {
                this.f17668oOoOoOoO++;
                i2 += 2;
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m17547oOOoooOOoo() {
        boolean z = (this.f17669oOooOoOooO[this.f17668oOoOoOoO] & (128 >> this.f17667oOOoooOOoo)) != 0;
        m17545O0o00O0o00();
        return z;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m17548oOoOoOoO() {
        int i = this.f17668oOoOoOoO;
        int i2 = this.f17667oOOoooOOoo;
        int i3 = 0;
        while (this.f17668oOoOoOoO < this.f17670oOooooOooo && !m17547oOOoooOOoo()) {
            i3++;
        }
        boolean z = this.f17668oOoOoOoO == this.f17670oOooooOooo;
        this.f17668oOoOoOoO = i;
        this.f17667oOOoooOOoo = i2;
        return !z && m17550oOooooOooo((i3 * 2) + 1);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m17549oOooOoOooO() {
        int i;
        int i2 = this.f17668oOoOoOoO;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(i2 >= 0 && (i2 < (i = this.f17670oOooooOooo) || (i2 == i && this.f17667oOOoooOOoo == 0)));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m17550oOooooOooo(int i) {
        int i2 = this.f17668oOoOoOoO;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f17667oOOoooOOoo + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f17670oOooooOooo) {
                break;
            }
            if (m17544O0OooO0Ooo(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f17670oOooooOooo;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }
}
