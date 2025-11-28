package p232o0ooo0oo;

import androidx.core.view.MotionEventCompat;
import java.nio.charset.Charset;
import kotlin.UByte;

/* renamed from: o0ooɜo0ooșɜ.Oo0o0ƄOo0o0కƄ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Oo0o0Oo0o0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f17646oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f17647oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public byte[] f17648oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f17649oOooooOooo;

    public Oo0o0Oo0o0() {
        this.f17648oOooOoOooO = AbstractC6462OooOoOooOo.f17690O00ooO00oo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m17467O000oO000o() {
        return (this.f17649oOooooOooo * 8) + this.f17647oOoOoOoO;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m17468O00ooO00oo(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int iMin = Math.min(8 - this.f17647oOoOoOoO, i2);
        int i3 = this.f17647oOoOoOoO;
        int i4 = (8 - i3) - iMin;
        int i5 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK >> i3) | ((1 << i4) - 1);
        byte[] bArr = this.f17648oOooOoOooO;
        int i6 = this.f17649oOooooOooo;
        byte b = (byte) (i5 & bArr[i6]);
        bArr[i6] = b;
        int i7 = i2 - iMin;
        bArr[i6] = (byte) (b | ((i >>> i7) << i4));
        int i8 = i6 + 1;
        while (i7 > 8) {
            this.f17648oOooOoOooO[i8] = (byte) (i >>> (i7 - 8));
            i7 -= 8;
            i8++;
        }
        int i9 = 8 - i7;
        byte[] bArr2 = this.f17648oOooOoOooO;
        byte b2 = (byte) (bArr2[i8] & ((1 << i9) - 1));
        bArr2[i8] = b2;
        bArr2[i8] = (byte) (((i & ((1 << i7) - 1)) << i9) | b2);
        m17481O0ooO0oo(i2);
        m17484oOooOoOooO();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean m17469O0O0oO0O0o() {
        boolean z = (this.f17648oOooOoOooO[this.f17649oOooooOooo] & (128 >> this.f17647oOoOoOoO)) != 0;
        m17479O0oo0O0oo0();
        return z;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int m17470O0OOoO0OOo(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f17647oOoOoOoO += i;
        int i3 = 0;
        while (true) {
            i2 = this.f17647oOoOoOoO;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.f17647oOoOoOoO = i4;
            byte[] bArr = this.f17648oOooOoOooO;
            int i5 = this.f17649oOooooOooo;
            this.f17649oOooooOooo = i5 + 1;
            i3 |= (bArr[i5] & UByte.MAX_VALUE) << i4;
        }
        byte[] bArr2 = this.f17648oOooOoOooO;
        int i6 = this.f17649oOooooOooo;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & UByte.MAX_VALUE) >> (8 - i2)));
        if (i2 == 8) {
            this.f17647oOoOoOoO = 0;
            this.f17649oOooooOooo = i6 + 1;
        }
        m17484oOooOoOooO();
        return i7;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m17471O0Oo0O0Oo0(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f17648oOooOoOooO;
            int i4 = this.f17649oOooooOooo;
            int i5 = i4 + 1;
            this.f17649oOooooOooo = i5;
            byte b = bArr2[i4];
            int i6 = this.f17647oOoOoOoO;
            byte b2 = (byte) (b << i6);
            bArr[i] = b2;
            bArr[i] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | b2);
            i++;
        }
        int i7 = i2 & 7;
        if (i7 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i3] & (255 >> i7));
        bArr[i3] = b3;
        int i8 = this.f17647oOoOoOoO;
        if (i8 + i7 > 8) {
            byte[] bArr3 = this.f17648oOooOoOooO;
            int i9 = this.f17649oOooooOooo;
            this.f17649oOooooOooo = i9 + 1;
            bArr[i3] = (byte) (b3 | ((bArr3[i9] & UByte.MAX_VALUE) << i8));
            this.f17647oOoOoOoO = i8 - 8;
        }
        int i10 = this.f17647oOoOoOoO + i7;
        this.f17647oOoOoOoO = i10;
        byte[] bArr4 = this.f17648oOooOoOooO;
        int i11 = this.f17649oOooooOooo;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i11]) >> (8 - i10)) << (8 - i7))) | bArr[i3]);
        if (i10 == 8) {
            this.f17647oOoOoOoO = 0;
            this.f17649oOooooOooo = i11 + 1;
        }
        m17484oOooOoOooO();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public long m17472O0OooO0Ooo(int i) {
        return i <= 32 ? AbstractC6462OooOoOooOo.m17668oOOo0oOOo0(m17470O0OOoO0OOo(i)) : AbstractC6462OooOoOooOo.m17666oOOOooOOOo(m17470O0OOoO0OOo(i - 32), m17470O0OOoO0OOo(32));
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m17473O0o00O0o00(byte[] bArr, int i, int i2) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f17647oOoOoOoO == 0);
        System.arraycopy(this.f17648oOooOoOooO, this.f17649oOooooOooo, bArr, i, i2);
        this.f17649oOooooOooo += i2;
        m17484oOooOoOooO();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public String m17474O0o0OO0o0O(int i, Charset charset) {
        byte[] bArr = new byte[i];
        m17473O0o00O0o00(bArr, 0, i);
        return new String(bArr, charset);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m17475O0o0oO0o0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        m17477O0oOOO0oOO(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17488O0O0oO0O0o());
        m17478O0oOoO0oOo(c6454Oo0oOOo0oO.m17487O00ooO00oo() * 8);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void m17476O0oO0O0oO0(byte[] bArr) {
        m17477O0oOOO0oOO(bArr, bArr.length);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m17477O0oOOO0oOO(byte[] bArr, int i) {
        this.f17648oOooOoOooO = bArr;
        this.f17649oOooooOooo = 0;
        this.f17647oOoOoOoO = 0;
        this.f17646oOOoooOOoo = i;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public void m17478O0oOoO0oOo(int i) {
        int i2 = i / 8;
        this.f17649oOooooOooo = i2;
        this.f17647oOoOoOoO = i - (i2 * 8);
        m17484oOooOoOooO();
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public void m17479O0oo0O0oo0() {
        int i = this.f17647oOoOoOoO + 1;
        this.f17647oOoOoOoO = i;
        if (i == 8) {
            this.f17647oOoOoOoO = 0;
            this.f17649oOooooOooo++;
        }
        m17484oOooOoOooO();
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m17480O0oooO0ooo(int i) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f17647oOoOoOoO == 0);
        this.f17649oOooooOooo += i;
        m17484oOooOoOooO();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void m17481O0ooO0oo(int i) {
        int i2 = i / 8;
        int i3 = this.f17649oOooooOooo + i2;
        this.f17649oOooooOooo = i3;
        int i4 = this.f17647oOoOoOoO + (i - (i2 * 8));
        this.f17647oOoOoOoO = i4;
        if (i4 > 7) {
            this.f17649oOooooOooo = i3 + 1;
            this.f17647oOoOoOoO = i4 - 8;
        }
        m17484oOooOoOooO();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int m17482oOOoooOOoo() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f17647oOoOoOoO == 0);
        return this.f17649oOooooOooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m17483oOoOoOoO() {
        if (this.f17647oOoOoOoO == 0) {
            return;
        }
        this.f17647oOoOoOoO = 0;
        this.f17649oOooooOooo++;
        m17484oOooOoOooO();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m17484oOooOoOooO() {
        int i;
        int i2 = this.f17649oOooooOooo;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(i2 >= 0 && (i2 < (i = this.f17646oOOoooOOoo) || (i2 == i && this.f17647oOoOoOoO == 0)));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m17485oOooooOooo() {
        return ((this.f17646oOOoooOOoo - this.f17649oOooooOooo) * 8) - this.f17647oOoOoOoO;
    }

    public Oo0o0Oo0o0(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public Oo0o0Oo0o0(byte[] bArr, int i) {
        this.f17648oOooOoOooO = bArr;
        this.f17646oOOoooOOoo = i;
    }
}
