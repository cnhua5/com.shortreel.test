package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class r0 extends e {
    public int[] a;
    public int[] b;
    public int[] c;
    public int[] d;

    public r0() {
        a();
    }

    public r0 a() {
        int[] iArr = g.a;
        this.a = iArr;
        this.b = iArr;
        this.c = iArr;
        this.d = iArr;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        int iB;
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ != 8) {
                if (iJ == 10) {
                    iB = aVar.b(aVar.g());
                    int iB2 = aVar.b();
                    int i = 0;
                    while (aVar.a() > 0) {
                        aVar.g();
                        i++;
                    }
                    aVar.e(iB2);
                    int[] iArr = this.a;
                    int length = iArr == null ? 0 : iArr.length;
                    int i2 = i + length;
                    int[] iArr2 = new int[i2];
                    if (length != 0) {
                        System.arraycopy(iArr, 0, iArr2, 0, length);
                    }
                    while (length < i2) {
                        iArr2[length] = aVar.g();
                        length++;
                    }
                    this.a = iArr2;
                } else if (iJ == 16) {
                    int iA = g.a(aVar, 16);
                    int[] iArr3 = this.b;
                    int length2 = iArr3 == null ? 0 : iArr3.length;
                    int i3 = iA + length2;
                    int[] iArr4 = new int[i3];
                    if (length2 != 0) {
                        System.arraycopy(iArr3, 0, iArr4, 0, length2);
                    }
                    while (length2 < i3 - 1) {
                        iArr4[length2] = aVar.g();
                        aVar.j();
                        length2++;
                    }
                    iArr4[length2] = aVar.g();
                    this.b = iArr4;
                } else if (iJ == 18) {
                    iB = aVar.b(aVar.g());
                    int iB3 = aVar.b();
                    int i4 = 0;
                    while (aVar.a() > 0) {
                        aVar.g();
                        i4++;
                    }
                    aVar.e(iB3);
                    int[] iArr5 = this.b;
                    int length3 = iArr5 == null ? 0 : iArr5.length;
                    int i5 = i4 + length3;
                    int[] iArr6 = new int[i5];
                    if (length3 != 0) {
                        System.arraycopy(iArr5, 0, iArr6, 0, length3);
                    }
                    while (length3 < i5) {
                        iArr6[length3] = aVar.g();
                        length3++;
                    }
                    this.b = iArr6;
                } else if (iJ == 24) {
                    int iA2 = g.a(aVar, 24);
                    int[] iArr7 = this.c;
                    int length4 = iArr7 == null ? 0 : iArr7.length;
                    int i6 = iA2 + length4;
                    int[] iArr8 = new int[i6];
                    if (length4 != 0) {
                        System.arraycopy(iArr7, 0, iArr8, 0, length4);
                    }
                    while (length4 < i6 - 1) {
                        iArr8[length4] = aVar.g();
                        aVar.j();
                        length4++;
                    }
                    iArr8[length4] = aVar.g();
                    this.c = iArr8;
                } else if (iJ == 26) {
                    iB = aVar.b(aVar.g());
                    int iB4 = aVar.b();
                    int i7 = 0;
                    while (aVar.a() > 0) {
                        aVar.g();
                        i7++;
                    }
                    aVar.e(iB4);
                    int[] iArr9 = this.c;
                    int length5 = iArr9 == null ? 0 : iArr9.length;
                    int i8 = i7 + length5;
                    int[] iArr10 = new int[i8];
                    if (length5 != 0) {
                        System.arraycopy(iArr9, 0, iArr10, 0, length5);
                    }
                    while (length5 < i8) {
                        iArr10[length5] = aVar.g();
                        length5++;
                    }
                    this.c = iArr10;
                } else if (iJ == 32) {
                    int iA3 = g.a(aVar, 32);
                    int[] iArr11 = this.d;
                    int length6 = iArr11 == null ? 0 : iArr11.length;
                    int i9 = iA3 + length6;
                    int[] iArr12 = new int[i9];
                    if (length6 != 0) {
                        System.arraycopy(iArr11, 0, iArr12, 0, length6);
                    }
                    while (length6 < i9 - 1) {
                        iArr12[length6] = aVar.g();
                        aVar.j();
                        length6++;
                    }
                    iArr12[length6] = aVar.g();
                    this.d = iArr12;
                } else if (iJ == 34) {
                    iB = aVar.b(aVar.g());
                    int iB5 = aVar.b();
                    int i10 = 0;
                    while (aVar.a() > 0) {
                        aVar.g();
                        i10++;
                    }
                    aVar.e(iB5);
                    int[] iArr13 = this.d;
                    int length7 = iArr13 == null ? 0 : iArr13.length;
                    int i11 = i10 + length7;
                    int[] iArr14 = new int[i11];
                    if (length7 != 0) {
                        System.arraycopy(iArr13, 0, iArr14, 0, length7);
                    }
                    while (length7 < i11) {
                        iArr14[length7] = aVar.g();
                        length7++;
                    }
                    this.d = iArr14;
                } else if (!aVar.f(iJ)) {
                    break;
                }
                aVar.g = iB;
                aVar.k();
            } else {
                int iA4 = g.a(aVar, 8);
                int[] iArr15 = this.a;
                int length8 = iArr15 == null ? 0 : iArr15.length;
                int i12 = iA4 + length8;
                int[] iArr16 = new int[i12];
                if (length8 != 0) {
                    System.arraycopy(iArr15, 0, iArr16, 0, length8);
                }
                while (length8 < i12 - 1) {
                    iArr16[length8] = aVar.g();
                    aVar.j();
                    length8++;
                }
                iArr16[length8] = aVar.g();
                this.a = iArr16;
            }
        }
        return this;
    }
}
