package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class o1 extends e {
    public int[] a;
    public int[] b;

    public o1() {
        a();
    }

    public o1 a() {
        int[] iArr = g.a;
        this.a = iArr;
        this.b = iArr;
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
                } else if (!aVar.f(iJ)) {
                    break;
                }
                aVar.g = iB;
                aVar.k();
            } else {
                int iA2 = g.a(aVar, 8);
                int[] iArr7 = this.a;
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
                this.a = iArr8;
            }
        }
        return this;
    }
}
