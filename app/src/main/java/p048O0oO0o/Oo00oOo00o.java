package p048O0oO0o;

import java.nio.ShortBuffer;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: O0oȥO0oࡐȥ.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Oo00oOo00o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final float f1249O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f1250O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int f1251O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int f1252O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final short[] f1253O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public short[] f1254O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f1255O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public short[] f1256O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f1257O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public short[] f1258O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f1259O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f1260O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f1261O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public int f1262O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f1263O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public int f1264OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public int f1265OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public int f1266OOoOOOoO;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final float f1267oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final float f1268oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f1269oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f1270oOooooOooo;

    public Oo00oOo00o(int i, int i2, float f, float f2, int i3) {
        this.f1269oOooOoOooO = i;
        this.f1270oOooooOooo = i2;
        this.f1268oOoOoOoO = f;
        this.f1267oOOoooOOoo = f2;
        this.f1249O000oO000o = i / i3;
        this.f1250O00ooO00oo = i / 400;
        int i4 = i / 65;
        this.f1251O0O0oO0O0o = i4;
        int i5 = i4 * 2;
        this.f1252O0OOoO0OOo = i5;
        this.f1253O0Oo0O0Oo0 = new short[i5];
        this.f1254O0OooO0Ooo = new short[i5 * i2];
        this.f1256O0o0OO0o0O = new short[i5 * i2];
        this.f1258O0oO0O0oO0 = new short[i5 * i2];
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static void m1025O0oOoO0oOo(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i9] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m1026O000oO000o(short[] sArr, int i, int i2) {
        int i3 = this.f1252O0OOoO0OOo / i2;
        int i4 = this.f1270oOooooOooo;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f1253O0Oo0O0Oo0[i7] = (short) (i8 / i5);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final short[] m1027O00ooO00oo(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f1270oOooooOooo;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int m1028O0O0oO0O0o(short[] sArr, int i) {
        int iM1029O0OOoO0OOo;
        int i2 = this.f1269oOooOoOooO;
        int i3 = i2 > 4000 ? i2 / 4000 : 1;
        if (this.f1270oOooooOooo == 1 && i3 == 1) {
            iM1029O0OOoO0OOo = m1029O0OOoO0OOo(sArr, i, this.f1250O00ooO00oo, this.f1251O0O0oO0O0o);
        } else {
            m1026O000oO000o(sArr, i, i3);
            int iM1029O0OOoO0OOo2 = m1029O0OOoO0OOo(this.f1253O0Oo0O0Oo0, 0, this.f1250O00ooO00oo / i3, this.f1251O0O0oO0O0o / i3);
            if (i3 != 1) {
                int i4 = iM1029O0OOoO0OOo2 * i3;
                int i5 = i3 * 4;
                int i6 = i4 - i5;
                int i7 = i4 + i5;
                int i8 = this.f1250O00ooO00oo;
                if (i6 < i8) {
                    i6 = i8;
                }
                int i9 = this.f1251O0O0oO0O0o;
                if (i7 > i9) {
                    i7 = i9;
                }
                if (this.f1270oOooooOooo == 1) {
                    iM1029O0OOoO0OOo = m1029O0OOoO0OOo(sArr, i, i6, i7);
                } else {
                    m1026O000oO000o(sArr, i, 1);
                    iM1029O0OOoO0OOo = m1029O0OOoO0OOo(this.f1253O0Oo0O0Oo0, 0, i6, i7);
                }
            } else {
                iM1029O0OOoO0OOo = iM1029O0OOoO0OOo2;
            }
        }
        int i10 = m1037O0oo0O0oo0(this.f1265OOo0OOo0, this.f1266OOoOOOoO) ? this.f1262O0oooO0ooo : iM1029O0OOoO0OOo;
        this.f1264OOOoOOOo = this.f1265OOo0OOo0;
        this.f1262O0oooO0ooo = iM1029O0OOoO0OOo;
        return i10;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int m1029O0OOoO0OOo(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f1270oOooooOooo;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                iAbs += Math.abs(sArr[i4 + i9] - sArr[(i4 + i2) + i9]);
            }
            if (iAbs * i7 < i6 * i2) {
                i7 = i2;
                i6 = iAbs;
            }
            if (iAbs * i5 > i8 * i2) {
                i5 = i2;
                i8 = iAbs;
            }
            i2++;
        }
        this.f1265OOo0OOo0 = i6 / i7;
        this.f1266OOoOOOoO = i8 / i5;
        return i7;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m1030O0Oo0O0Oo0() {
        this.f1255O0o00O0o00 = 0;
        this.f1257O0o0oO0o0o = 0;
        this.f1259O0oOOO0oOO = 0;
        this.f1260O0oOoO0oOo = 0;
        this.f1261O0oo0O0oo0 = 0;
        this.f1263O0ooO0oo = 0;
        this.f1262O0oooO0ooo = 0;
        this.f1264OOOoOOOo = 0;
        this.f1265OOo0OOo0 = 0;
        this.f1266OOoOOOoO = 0;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m1031O0OooO0Ooo(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f1270oOooooOooo, this.f1257O0o0oO0o0o);
        shortBuffer.put(this.f1256O0o0OO0o0O, 0, this.f1270oOooooOooo * iMin);
        int i = this.f1257O0o0oO0o0o - iMin;
        this.f1257O0o0oO0o0o = i;
        short[] sArr = this.f1256O0o0OO0o0O;
        int i2 = this.f1270oOooooOooo;
        System.arraycopy(sArr, iMin * i2, sArr, 0, i * i2);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int m1032O0o00O0o00() {
        return this.f1257O0o0oO0o0o * this.f1270oOooooOooo * 2;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int m1033O0o0OO0o0O() {
        return this.f1255O0o00O0o00 * this.f1270oOooooOooo * 2;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final int m1034O0o0oO0o0o(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.f1263O0ooO0oo = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        short[] sArrM1027O00ooO00oo = m1027O00ooO00oo(this.f1256O0o0OO0o0O, this.f1257O0o0oO0o0o, i4);
        this.f1256O0o0OO0o0O = sArrM1027O00ooO00oo;
        int i5 = this.f1270oOooooOooo;
        System.arraycopy(sArr, i * i5, sArrM1027O00ooO00oo, this.f1257O0o0oO0o0o * i5, i5 * i2);
        m1025O0oOoO0oOo(i3, this.f1270oOooooOooo, this.f1256O0o0OO0o0O, this.f1257O0o0oO0o0o + i2, sArr, i + i2, sArr, i);
        this.f1257O0o0oO0o0o += i4;
        return i3;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final short m1035O0oO0O0oO0(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.f1270oOooooOooo];
        int i4 = this.f1261O0oo0O0oo0 * i2;
        int i5 = this.f1260O0oOoO0oOo;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m1036O0oOOO0oOO(int i) {
        int i2 = this.f1257O0o0oO0o0o - i;
        short[] sArrM1027O00ooO00oo = m1027O00ooO00oo(this.f1258O0oO0O0oO0, this.f1259O0oOOO0oOO, i2);
        this.f1258O0oO0O0oO0 = sArrM1027O00ooO00oo;
        short[] sArr = this.f1256O0o0OO0o0O;
        int i3 = this.f1270oOooooOooo;
        System.arraycopy(sArr, i * i3, sArrM1027O00ooO00oo, this.f1259O0oOOO0oOO * i3, i3 * i2);
        this.f1257O0o0oO0o0o = i;
        this.f1259O0oOOO0oOO += i2;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean m1037O0oo0O0oo0(int i, int i2) {
        return i != 0 && this.f1262O0oooO0ooo != 0 && i2 <= i * 3 && i * 2 > this.f1264OOOoOOOo * 3;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m1038O0oooO0ooo() {
        int i;
        int i2 = this.f1255O0o00O0o00;
        float f = this.f1268oOoOoOoO;
        float f2 = this.f1267oOOoooOOoo;
        int i3 = this.f1257O0o0oO0o0o + ((int) ((((i2 / (f / f2)) + this.f1259O0oOOO0oOO) / (this.f1249O000oO000o * f2)) + 0.5f));
        this.f1254O0OooO0Ooo = m1027O00ooO00oo(this.f1254O0OooO0Ooo, i2, (this.f1252O0OOoO0OOo * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.f1252O0OOoO0OOo;
            int i5 = this.f1270oOooooOooo;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.f1254O0OooO0Ooo[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.f1255O0o00O0o00 += i * 2;
        m1039O0ooO0oo();
        if (this.f1257O0o0oO0o0o > i3) {
            this.f1257O0o0oO0o0o = i3;
        }
        this.f1255O0o00O0o00 = 0;
        this.f1263O0ooO0oo = 0;
        this.f1259O0oOOO0oOO = 0;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m1039O0ooO0oo() {
        int i = this.f1257O0o0oO0o0o;
        float f = this.f1268oOoOoOoO;
        float f2 = this.f1267oOOoooOOoo;
        float f3 = f / f2;
        float f4 = this.f1249O000oO000o * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            m1047oOooooOooo(f3);
        } else {
            m1044oOOoooOOoo(this.f1254O0OooO0Ooo, 0, this.f1255O0o00O0o00);
            this.f1255O0o00O0o00 = 0;
        }
        if (f4 != 1.0f) {
            m1046oOooOoOooO(f4, i);
        }
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public void m1040OOOoOOOo(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i = this.f1270oOooooOooo;
        int i2 = iRemaining / i;
        short[] sArrM1027O00ooO00oo = m1027O00ooO00oo(this.f1254O0OooO0Ooo, this.f1255O0o00O0o00, i2);
        this.f1254O0OooO0Ooo = sArrM1027O00ooO00oo;
        shortBuffer.get(sArrM1027O00ooO00oo, this.f1255O0o00O0o00 * this.f1270oOooooOooo, ((i * i2) * 2) / 2);
        this.f1255O0o00O0o00 += i2;
        m1039O0ooO0oo();
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final void m1041OOo0OOo0(int i) {
        if (i == 0) {
            return;
        }
        short[] sArr = this.f1258O0oO0O0oO0;
        int i2 = this.f1270oOooooOooo;
        System.arraycopy(sArr, i * i2, sArr, 0, (this.f1259O0oOOO0oOO - i) * i2);
        this.f1259O0oOOO0oOO -= i;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m1042OOoOOOoO(int i) {
        int i2 = this.f1255O0o00O0o00 - i;
        short[] sArr = this.f1254O0OooO0Ooo;
        int i3 = this.f1270oOooooOooo;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.f1255O0o00O0o00 = i2;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final int m1043Oo00oOo00o(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.f1263O0ooO0oo = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        short[] sArrM1027O00ooO00oo = m1027O00ooO00oo(this.f1256O0o0OO0o0O, this.f1257O0o0oO0o0o, i3);
        this.f1256O0o0OO0o0O = sArrM1027O00ooO00oo;
        m1025O0oOoO0oOo(i3, this.f1270oOooooOooo, sArrM1027O00ooO00oo, this.f1257O0o0oO0o0o, sArr, i, sArr, i + i2);
        this.f1257O0o0oO0o0o += i3;
        return i3;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m1044oOOoooOOoo(short[] sArr, int i, int i2) {
        short[] sArrM1027O00ooO00oo = m1027O00ooO00oo(this.f1256O0o0OO0o0O, this.f1257O0o0oO0o0o, i2);
        this.f1256O0o0OO0o0O = sArrM1027O00ooO00oo;
        int i3 = this.f1270oOooooOooo;
        System.arraycopy(sArr, i * i3, sArrM1027O00ooO00oo, this.f1257O0o0oO0o0o * i3, i3 * i2);
        this.f1257O0o0oO0o0o += i2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int m1045oOoOoOoO(int i) {
        int iMin = Math.min(this.f1252O0OOoO0OOo, this.f1263O0ooO0oo);
        m1044oOOoooOOoo(this.f1254O0OooO0Ooo, i, iMin);
        this.f1263O0ooO0oo -= iMin;
        return iMin;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m1046oOooOoOooO(float f, int i) {
        int i2;
        int i3;
        if (this.f1257O0o0oO0o0o == i) {
            return;
        }
        int i4 = this.f1269oOooOoOooO;
        int i5 = (int) (i4 / f);
        while (true) {
            if (i5 <= 16384 && i4 <= 16384) {
                break;
            }
            i5 /= 2;
            i4 /= 2;
        }
        m1036O0oOOO0oOO(i);
        int i6 = 0;
        while (true) {
            int i7 = this.f1259O0oOOO0oOO;
            if (i6 >= i7 - 1) {
                m1041OOo0OOo0(i7 - 1);
                return;
            }
            while (true) {
                i2 = this.f1260O0oOoO0oOo;
                int i8 = (i2 + 1) * i5;
                i3 = this.f1261O0oo0O0oo0;
                if (i8 <= i3 * i4) {
                    break;
                }
                this.f1256O0o0OO0o0O = m1027O00ooO00oo(this.f1256O0o0OO0o0O, this.f1257O0o0oO0o0o, 1);
                int i9 = 0;
                while (true) {
                    int i10 = this.f1270oOooooOooo;
                    if (i9 < i10) {
                        this.f1256O0o0OO0o0O[(this.f1257O0o0oO0o0o * i10) + i9] = m1035O0oO0O0oO0(this.f1258O0oO0O0oO0, (i10 * i6) + i9, i4, i5);
                        i9++;
                    }
                }
                this.f1261O0oo0O0oo0++;
                this.f1257O0o0oO0o0o++;
            }
            int i11 = i2 + 1;
            this.f1260O0oOoO0oOo = i11;
            if (i11 == i4) {
                this.f1260O0oOoO0oOo = 0;
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(i3 == i5);
                this.f1261O0oo0O0oo0 = 0;
            }
            i6++;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m1047oOooooOooo(float f) {
        int iM1043Oo00oOo00o;
        int i = this.f1255O0o00O0o00;
        if (i < this.f1252O0OOoO0OOo) {
            return;
        }
        int i2 = 0;
        do {
            if (this.f1263O0ooO0oo > 0) {
                iM1043Oo00oOo00o = m1045oOoOoOoO(i2);
            } else {
                int iM1028O0O0oO0O0o = m1028O0O0oO0O0o(this.f1254O0OooO0Ooo, i2);
                iM1043Oo00oOo00o = ((double) f) > 1.0d ? iM1028O0O0oO0O0o + m1043Oo00oOo00o(this.f1254O0OooO0Ooo, i2, f, iM1028O0O0oO0O0o) : m1034O0o0oO0o0o(this.f1254O0OooO0Ooo, i2, f, iM1028O0O0oO0O0o);
            }
            i2 += iM1043Oo00oOo00o;
        } while (this.f1252O0OOoO0OOo + i2 <= i);
        m1042OOoOOOoO(i2);
    }
}
