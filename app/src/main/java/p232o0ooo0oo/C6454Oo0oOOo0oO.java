package p232o0ooo0oo;

import com.google.common.base.O000oO000o;
import com.google.common.collect.AbstractC5192Oo0oOOo0oO;
import com.google.common.primitives.AbstractC5238oOooooOooo;
import com.google.common.primitives.O0Oo0O0Oo0;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.UByte;

/* renamed from: o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ */
/* loaded from: classes4.dex */
public final class C6454Oo0oOOo0oO {

    /* renamed from: oOoOŞoOoO๓Ş */
    public int f17653oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public byte[] f17654oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public int f17655oOooooOooo;

    /* renamed from: oOOooşoOOooವş */
    public static final char[] f17652oOOoooOOoo = {'\r', '\n'};

    /* renamed from: O000oŠO000o͗Š */
    public static final char[] f17650O000oO000o = {'\n'};

    /* renamed from: O00ooťO00ooӂť */
    public static final AbstractC5192Oo0oOOo0oO f17651O00ooO00oo = AbstractC5192Oo0oOOo0oO.m10953OOOoOOOo(O000oO000o.f12352oOooOoOooO, O000oO000o.f12351oOoOoOoO, O000oO000o.f12349O00ooO00oo, O000oO000o.f12350oOOoooOOoo, O000oO000o.f12348O000oO000o);

    public C6454Oo0oOOo0oO() {
        this.f17654oOooOoOooO = AbstractC6462OooOoOooOo.f17690O00ooO00oo;
    }

    /* renamed from: O000oŠO000o͗Š */
    public byte[] m17486O000oO000o() {
        return this.f17654oOooOoOooO;
    }

    /* renamed from: O00ooťO00ooӂť */
    public int m17487O00ooO00oo() {
        return this.f17655oOooooOooo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public int m17488O0O0oO0O0o() {
        return this.f17653oOoOoOoO;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public char m17489O0OOoO0OOo(Charset charset) {
        AbstractC6466oOooOoOooO.m17702oOooooOooo(f17651O00ooO00oo.contains(charset), "Unsupported charset: " + charset);
        return (char) (m17490O0Oo0O0Oo0(charset) >> 16);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final int m17490O0Oo0O0Oo0(Charset charset) {
        byte bM11201oOooOoOooO;
        char cM11200oOoOoOoO;
        int i = 1;
        if ((charset.equals(O000oO000o.f12351oOoOoOoO) || charset.equals(O000oO000o.f12352oOooOoOooO)) && m17533oOooOoOooO() >= 1) {
            bM11201oOooOoOooO = (byte) AbstractC5238oOooooOooo.m11201oOooOoOooO(O0Oo0O0Oo0.m11196oOooooOooo(this.f17654oOooOoOooO[this.f17655oOooooOooo]));
        } else {
            if ((charset.equals(O000oO000o.f12349O00ooO00oo) || charset.equals(O000oO000o.f12350oOOoooOOoo)) && m17533oOooOoOooO() >= 2) {
                byte[] bArr = this.f17654oOooOoOooO;
                int i2 = this.f17655oOooooOooo;
                cM11200oOoOoOoO = AbstractC5238oOooooOooo.m11200oOoOoOoO(bArr[i2], bArr[i2 + 1]);
            } else {
                if (!charset.equals(O000oO000o.f12348O000oO000o) || m17533oOooOoOooO() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.f17654oOooOoOooO;
                int i3 = this.f17655oOooooOooo;
                cM11200oOoOoOoO = AbstractC5238oOooooOooo.m11200oOoOoOoO(bArr2[i3 + 1], bArr2[i3]);
            }
            bM11201oOooOoOooO = (byte) cM11200oOoOoOoO;
            i = 2;
        }
        return (AbstractC5238oOooooOooo.m11201oOooOoOooO(bM11201oOooOoOooO) << 16) + i;
    }

    /* renamed from: O0OooūO0Oooېū */
    public int m17491O0OooO0Ooo() {
        return this.f17654oOooOoOooO[this.f17655oOooooOooo] & UByte.MAX_VALUE;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void m17492O0o00O0o00(Oo0o0Oo0o0 oo0o0Oo0o0, int i) {
        m17493O0o0OO0o0O(oo0o0Oo0o0.f17648oOooOoOooO, 0, i);
        oo0o0Oo0o0.m17478O0oOoO0oOo(0);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void m17493O0o0OO0o0O(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f17654oOooOoOooO, this.f17655oOooooOooo, bArr, i, i2);
        this.f17655oOooooOooo += i2;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public final char m17494O0o0oO0o0o(Charset charset, char[] cArr) {
        int iM17490O0Oo0O0Oo0 = m17490O0Oo0O0Oo0(charset);
        if (iM17490O0Oo0O0Oo0 == 0) {
            return (char) 0;
        }
        char c = (char) (iM17490O0Oo0O0Oo0 >> 16);
        if (!AbstractC5238oOooooOooo.m11202oOooooOooo(cArr, c)) {
            return (char) 0;
        }
        this.f17655oOooooOooo += iM17490O0Oo0O0Oo0 & 65535;
        return c;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public String m17495O0oO0O0oO0(char c) {
        if (m17533oOooOoOooO() == 0) {
            return null;
        }
        int i = this.f17655oOooooOooo;
        while (i < this.f17653oOoOoOoO && this.f17654oOooOoOooO[i] != c) {
            i++;
        }
        byte[] bArr = this.f17654oOooOoOooO;
        int i2 = this.f17655oOooooOooo;
        String strM17609OoO0OoO0 = AbstractC6462OooOoOooOo.m17609OoO0OoO0(bArr, i2, i - i2);
        this.f17655oOooooOooo = i;
        if (i < this.f17653oOoOoOoO) {
            this.f17655oOooooOooo = i + 1;
        }
        return strM17609OoO0OoO0;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public double m17496O0oOOO0oOO() {
        return Double.longBitsToDouble(m17508Oo0oOOo0oO());
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public float m17497O0oOoO0oOo() {
        return Float.intBitsToFloat(m17498O0oo0O0oo0());
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public int m17498O0oo0O0oo0() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        int i2 = i + 1;
        this.f17655oOooooOooo = i2;
        int i3 = (bArr[i] & UByte.MAX_VALUE) << 24;
        int i4 = i + 2;
        this.f17655oOooooOooo = i4;
        int i5 = ((bArr[i2] & UByte.MAX_VALUE) << 16) | i3;
        int i6 = i + 3;
        this.f17655oOooooOooo = i6;
        int i7 = i5 | ((bArr[i4] & UByte.MAX_VALUE) << 8);
        this.f17655oOooooOooo = i + 4;
        return (bArr[i6] & UByte.MAX_VALUE) | i7;
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public String m17499O0oooO0ooo() {
        return m17501OOOoOOOo(O000oO000o.f12351oOoOoOoO);
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public int m17500O0ooO0oo() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        int i2 = i + 1;
        this.f17655oOooooOooo = i2;
        int i3 = ((bArr[i] & UByte.MAX_VALUE) << 24) >> 8;
        int i4 = i + 2;
        this.f17655oOooooOooo = i4;
        int i5 = ((bArr[i2] & UByte.MAX_VALUE) << 8) | i3;
        this.f17655oOooooOooo = i + 3;
        return (bArr[i4] & UByte.MAX_VALUE) | i5;
    }

    /* renamed from: OOOoźOOOoօź */
    public String m17501OOOoOOOo(Charset charset) {
        AbstractC6466oOooOoOooO.m17702oOooooOooo(f17651O00ooO00oo.contains(charset), "Unsupported charset: " + charset);
        if (m17533oOooOoOooO() == 0) {
            return null;
        }
        if (!charset.equals(O000oO000o.f12352oOooOoOooO)) {
            m17521OoooOOoooO();
        }
        String strM17515OoOoOoOo = m17515OoOoOoOo(m17531oOOoooOOoo(charset) - this.f17655oOooooOooo, charset);
        if (this.f17655oOooooOooo == this.f17653oOoOoOoO) {
            return strM17515OoOoOoOo;
        }
        m17529o00OOo00OO(charset);
        return strM17515OoOoOoOo;
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public int m17502OOo0OOo0() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        int i2 = i + 1;
        this.f17655oOooooOooo = i2;
        int i3 = bArr[i] & UByte.MAX_VALUE;
        int i4 = i + 2;
        this.f17655oOooooOooo = i4;
        int i5 = ((bArr[i2] & UByte.MAX_VALUE) << 8) | i3;
        int i6 = i + 3;
        this.f17655oOooooOooo = i6;
        int i7 = i5 | ((bArr[i4] & UByte.MAX_VALUE) << 16);
        this.f17655oOooooOooo = i + 4;
        return ((bArr[i6] & UByte.MAX_VALUE) << 24) | i7;
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public long m17503OOoOOOoO() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        this.f17655oOooooOooo = i + 1;
        this.f17655oOooooOooo = i + 2;
        this.f17655oOooooOooo = i + 3;
        long j = (bArr[i] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.f17655oOooooOooo = i + 4;
        long j2 = j | ((bArr[r8] & 255) << 24);
        this.f17655oOooooOooo = i + 5;
        long j3 = j2 | ((bArr[r7] & 255) << 32);
        this.f17655oOooooOooo = i + 6;
        long j4 = j3 | ((bArr[r8] & 255) << 40);
        this.f17655oOooooOooo = i + 7;
        long j5 = j4 | ((bArr[r7] & 255) << 48);
        this.f17655oOooooOooo = i + 8;
        return ((bArr[r8] & 255) << 56) | j5;
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public short m17504Oo00oOo00o() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        int i2 = i + 1;
        this.f17655oOooooOooo = i2;
        int i3 = bArr[i] & UByte.MAX_VALUE;
        this.f17655oOooooOooo = i + 2;
        return (short) (((bArr[i2] & UByte.MAX_VALUE) << 8) | i3);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public long m17505Oo0OOOo0OO() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        this.f17655oOooooOooo = i + 1;
        this.f17655oOooooOooo = i + 2;
        this.f17655oOooooOooo = i + 3;
        long j = (bArr[i] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.f17655oOooooOooo = i + 4;
        return ((bArr[r4] & 255) << 24) | j;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public int m17506Oo0OoOo0Oo() {
        int iM17502OOo0OOo0 = m17502OOo0OOo0();
        if (iM17502OOo0OOo0 >= 0) {
            return iM17502OOo0OOo0;
        }
        throw new IllegalStateException("Top bit not zero: " + iM17502OOo0OOo0);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public int m17507Oo0o0Oo0o0() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        int i2 = i + 1;
        this.f17655oOooooOooo = i2;
        int i3 = bArr[i] & UByte.MAX_VALUE;
        this.f17655oOooooOooo = i + 2;
        return ((bArr[i2] & UByte.MAX_VALUE) << 8) | i3;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public long m17508Oo0oOOo0oO() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        this.f17655oOooooOooo = i + 1;
        this.f17655oOooooOooo = i + 2;
        this.f17655oOooooOooo = i + 3;
        long j = ((bArr[i] & 255) << 56) | ((bArr[r2] & 255) << 48) | ((bArr[r7] & 255) << 40);
        this.f17655oOooooOooo = i + 4;
        long j2 = j | ((bArr[r4] & 255) << 32);
        this.f17655oOooooOooo = i + 5;
        long j3 = j2 | ((bArr[r7] & 255) << 24);
        this.f17655oOooooOooo = i + 6;
        long j4 = j3 | ((bArr[r4] & 255) << 16);
        this.f17655oOooooOooo = i + 7;
        long j5 = j4 | ((bArr[r7] & 255) << 8);
        this.f17655oOooooOooo = i + 8;
        return (bArr[r4] & 255) | j5;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public short m17509OoO0OOoO0O() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        int i2 = i + 1;
        this.f17655oOooooOooo = i2;
        int i3 = (bArr[i] & UByte.MAX_VALUE) << 8;
        this.f17655oOooooOooo = i + 2;
        return (short) ((bArr[i2] & UByte.MAX_VALUE) | i3);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public String m17510OoO0oOoO0o(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.f17655oOooooOooo;
        int i3 = (i2 + i) - 1;
        String strM17609OoO0OoO0 = AbstractC6462OooOoOooOo.m17609OoO0OoO0(this.f17654oOooOoOooO, i2, (i3 >= this.f17653oOoOoOoO || this.f17654oOooOoOooO[i3] != 0) ? i : i - 1);
        this.f17655oOooooOooo += i;
        return strM17609OoO0OoO0;
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public String m17511OoO0OoO0() {
        return m17495O0oO0O0oO0((char) 0);
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public String m17512OoOO0OoOO0(int i) {
        return m17515OoOoOoOo(i, O000oO000o.f12351oOoOoOoO);
    }

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public int m17513OoOoOOoOoO() {
        return (m17514OoOooOoOoo() << 21) | (m17514OoOooOoOoo() << 14) | (m17514OoOooOoOoo() << 7) | m17514OoOooOoOoo();
    }

    /* renamed from: OoOooƔOoOooғƔ */
    public int m17514OoOooOoOoo() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        this.f17655oOooooOooo = i + 1;
        return bArr[i] & UByte.MAX_VALUE;
    }

    /* renamed from: OoOoƒOoOoतƒ */
    public String m17515OoOoOoOo(int i, Charset charset) {
        String str = new String(this.f17654oOooOoOooO, this.f17655oOooooOooo, i, charset);
        this.f17655oOooooOooo += i;
        return str;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public int m17516Ooo00Ooo00() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        int i2 = i + 1;
        this.f17655oOooooOooo = i2;
        int i3 = (bArr[i] & UByte.MAX_VALUE) << 8;
        this.f17655oOooooOooo = i + 2;
        int i4 = (bArr[i2] & UByte.MAX_VALUE) | i3;
        this.f17655oOooooOooo = i + 4;
        return i4;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public long m17517Ooo0OOoo0O() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        this.f17655oOooooOooo = i + 1;
        this.f17655oOooooOooo = i + 2;
        this.f17655oOooooOooo = i + 3;
        long j = ((bArr[i] & 255) << 24) | ((bArr[r2] & 255) << 16) | ((bArr[r7] & 255) << 8);
        this.f17655oOooooOooo = i + 4;
        return (bArr[r4] & 255) | j;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public int m17518Ooo0oOoo0o() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        int i2 = i + 1;
        this.f17655oOooooOooo = i2;
        int i3 = (bArr[i] & UByte.MAX_VALUE) << 16;
        int i4 = i + 2;
        this.f17655oOooooOooo = i4;
        int i5 = ((bArr[i2] & UByte.MAX_VALUE) << 8) | i3;
        this.f17655oOooooOooo = i + 3;
        return (bArr[i4] & UByte.MAX_VALUE) | i5;
    }

    /* renamed from: OooOoƛOooOo߰ƛ */
    public int m17519OooOoOooOo() {
        int iM17498O0oo0O0oo0 = m17498O0oo0O0oo0();
        if (iM17498O0oo0O0oo0 >= 0) {
            return iM17498O0oo0O0oo0;
        }
        throw new IllegalStateException("Top bit not zero: " + iM17498O0oo0O0oo0);
    }

    /* renamed from: Oooo0ƜOooo0भƜ */
    public long m17520Oooo0Oooo0() {
        long jM17508Oo0oOOo0oO = m17508Oo0oOOo0oO();
        if (jM17508Oo0oOOo0oO >= 0) {
            return jM17508Oo0oOOo0oO;
        }
        throw new IllegalStateException("Top bit not zero: " + jM17508Oo0oOOo0oO);
    }

    /* renamed from: OoooOƟOoooOˡƟ */
    public Charset m17521OoooOOoooO() {
        if (m17533oOooOoOooO() >= 3) {
            byte[] bArr = this.f17654oOooOoOooO;
            int i = this.f17655oOooooOooo;
            if (bArr[i] == -17 && bArr[i + 1] == -69 && bArr[i + 2] == -65) {
                this.f17655oOooooOooo = i + 3;
                return O000oO000o.f12351oOoOoOoO;
            }
        }
        if (m17533oOooOoOooO() < 2) {
            return null;
        }
        byte[] bArr2 = this.f17654oOooOoOooO;
        int i2 = this.f17655oOooooOooo;
        byte b = bArr2[i2];
        if (b == -2 && bArr2[i2 + 1] == -1) {
            this.f17655oOooooOooo = i2 + 2;
            return O000oO000o.f12350oOOoooOOoo;
        }
        if (b != -1 || bArr2[i2 + 1] != -2) {
            return null;
        }
        this.f17655oOooooOooo = i2 + 2;
        return O000oO000o.f12348O000oO000o;
    }

    /* renamed from: OooooƞOooooלƞ */
    public long m17522OooooOoooo() {
        int i;
        int i2;
        long j = this.f17654oOooOoOooO[this.f17655oOooooOooo];
        int i3 = 7;
        while (true) {
            if (i3 < 0) {
                break;
            }
            if (((1 << i3) & j) != 0) {
                i3--;
            } else if (i3 < 6) {
                j &= r6 - 1;
                i2 = 7 - i3;
            } else if (i3 == 7) {
                i2 = 1;
            }
        }
        i2 = 0;
        if (i2 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j);
        }
        for (i = 1; i < i2; i++) {
            if ((this.f17654oOooOoOooO[this.f17655oOooooOooo + i] & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j);
            }
            j = (j << 6) | (r3 & 63);
        }
        this.f17655oOooooOooo += i2;
        return j;
    }

    /* renamed from: OoooƝOoooैƝ */
    public int m17523OoooOooo() {
        byte[] bArr = this.f17654oOooOoOooO;
        int i = this.f17655oOooooOooo;
        int i2 = i + 1;
        this.f17655oOooooOooo = i2;
        int i3 = (bArr[i] & UByte.MAX_VALUE) << 8;
        this.f17655oOooooOooo = i + 2;
        return (bArr[i2] & UByte.MAX_VALUE) | i3;
    }

    /* renamed from: o0000Ơo0000ୋƠ */
    public void m17524o0000o0000(int i) {
        m17525o000Oo000O(m17534oOooooOooo() < i ? new byte[i] : this.f17654oOooOoOooO, i);
    }

    /* renamed from: o000OƢo000OཱƢ */
    public void m17525o000Oo000O(byte[] bArr, int i) {
        this.f17654oOooOoOooO = bArr;
        this.f17653oOoOoOoO = i;
        this.f17655oOooooOooo = 0;
    }

    /* renamed from: o000oƣo000o০ƣ */
    public void m17526o000oo000o(int i) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i >= 0 && i <= this.f17654oOooOoOooO.length);
        this.f17653oOoOoOoO = i;
    }

    /* renamed from: o000ơo000ࠦơ */
    public void m17527o000o000(byte[] bArr) {
        m17525o000Oo000O(bArr, bArr.length);
    }

    /* renamed from: o00O0ƥo00O0υƥ */
    public void m17528o00O0o00O0(int i) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i >= 0 && i <= this.f17653oOoOoOoO);
        this.f17655oOooooOooo = i;
    }

    /* renamed from: o00OOƧo00OOਹƧ */
    public final void m17529o00OOo00OO(Charset charset) {
        if (m17494O0o0oO0o0o(charset, f17652oOOoooOOoo) == '\r') {
            m17494O0o0oO0o0o(charset, f17650O000oO000o);
        }
    }

    /* renamed from: o00OƦo00O॔Ʀ */
    public void m17530o00Oo00O(int i) {
        m17528o00O0o00O0(this.f17655oOooooOooo + i);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x008a  */
    /* renamed from: oOOooşoOOooವş */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m17531oOOoooOOoo(java.nio.charset.Charset r5) {
        /*
            r4 = this;
            java.nio.charset.Charset r0 = com.google.common.base.O000oO000o.f12351oOoOoOoO
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L43
            java.nio.charset.Charset r0 = com.google.common.base.O000oO000o.f12352oOooOoOooO
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            goto L43
        L11:
            java.nio.charset.Charset r0 = com.google.common.base.O000oO000o.f12349O00ooO00oo
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L41
            java.nio.charset.Charset r0 = com.google.common.base.O000oO000o.f12348O000oO000o
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L41
            java.nio.charset.Charset r0 = com.google.common.base.O000oO000o.f12350oOOoooOOoo
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L2a
            goto L41
        L2a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unsupported charset: "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.<init>(r5)
            throw r0
        L41:
            r0 = 2
            goto L44
        L43:
            r0 = 1
        L44:
            int r1 = r4.f17655oOooooOooo
        L46:
            int r2 = r4.f17653oOoOoOoO
            int r3 = r0 + (-1)
            int r3 = r2 - r3
            if (r1 >= r3) goto La5
            java.nio.charset.Charset r2 = com.google.common.base.O000oO000o.f12351oOoOoOoO
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L5e
            java.nio.charset.Charset r2 = com.google.common.base.O000oO000o.f12352oOooOoOooO
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L69
        L5e:
            byte[] r2 = r4.f17654oOooOoOooO
            r2 = r2[r1]
            boolean r2 = p232o0ooo0oo.AbstractC6462OooOoOooOo.m17645o0oO0o0oO0(r2)
            if (r2 == 0) goto L69
            goto La2
        L69:
            java.nio.charset.Charset r2 = com.google.common.base.O000oO000o.f12349O00ooO00oo
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L79
            java.nio.charset.Charset r2 = com.google.common.base.O000oO000o.f12350oOOoooOOoo
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L8a
        L79:
            byte[] r2 = r4.f17654oOooOoOooO
            r3 = r2[r1]
            if (r3 != 0) goto L8a
            int r3 = r1 + 1
            r2 = r2[r3]
            boolean r2 = p232o0ooo0oo.AbstractC6462OooOoOooOo.m17645o0oO0o0oO0(r2)
            if (r2 == 0) goto L8a
            goto La2
        L8a:
            java.nio.charset.Charset r2 = com.google.common.base.O000oO000o.f12348O000oO000o
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto La3
            byte[] r2 = r4.f17654oOooOoOooO
            int r3 = r1 + 1
            r3 = r2[r3]
            if (r3 != 0) goto La3
            r2 = r2[r1]
            boolean r2 = p232o0ooo0oo.AbstractC6462OooOoOooOo.m17645o0oO0o0oO0(r2)
            if (r2 == 0) goto La3
        La2:
            return r1
        La3:
            int r1 = r1 + r0
            goto L46
        La5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p232o0ooo0oo.C6454Oo0oOOo0oO.m17531oOOoooOOoo(java.nio.charset.Charset):int");
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public void m17532oOoOoOoO(int i) {
        if (i > m17534oOooooOooo()) {
            this.f17654oOooOoOooO = Arrays.copyOf(this.f17654oOooOoOooO, i);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public int m17533oOooOoOooO() {
        return this.f17653oOoOoOoO - this.f17655oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public int m17534oOooooOooo() {
        return this.f17654oOooOoOooO.length;
    }

    public C6454Oo0oOOo0oO(int i) {
        this.f17654oOooOoOooO = new byte[i];
        this.f17653oOoOoOoO = i;
    }

    public C6454Oo0oOOo0oO(byte[] bArr) {
        this.f17654oOooOoOooO = bArr;
        this.f17653oOoOoOoO = bArr.length;
    }

    public C6454Oo0oOOo0oO(byte[] bArr, int i) {
        this.f17654oOooOoOooO = bArr;
        this.f17653oOoOoOoO = i;
    }
}
