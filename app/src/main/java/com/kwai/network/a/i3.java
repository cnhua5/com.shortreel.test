package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class i3 extends e {
    public int[] a;
    public int b;

    public i3() {
        a();
    }

    public i3 a() {
        this.a = g.a;
        this.b = 0;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 8) {
                int iA = g.a(aVar, 8);
                int[] iArr = this.a;
                int length = iArr == null ? 0 : iArr.length;
                int i = iA + length;
                int[] iArr2 = new int[i];
                if (length != 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                }
                while (length < i - 1) {
                    iArr2[length] = aVar.g();
                    aVar.j();
                    length++;
                }
                iArr2[length] = aVar.g();
                this.a = iArr2;
            } else if (iJ == 10) {
                int iB = aVar.b(aVar.g());
                int iB2 = aVar.b();
                int i2 = 0;
                while (aVar.a() > 0) {
                    aVar.g();
                    i2++;
                }
                aVar.e(iB2);
                int[] iArr3 = this.a;
                int length2 = iArr3 == null ? 0 : iArr3.length;
                int i3 = i2 + length2;
                int[] iArr4 = new int[i3];
                if (length2 != 0) {
                    System.arraycopy(iArr3, 0, iArr4, 0, length2);
                }
                while (length2 < i3) {
                    iArr4[length2] = aVar.g();
                    length2++;
                }
                this.a = iArr4;
                aVar.g = iB;
                aVar.k();
            } else if (iJ == 16) {
                int iG = aVar.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3 || iG == 4) {
                    this.b = iG;
                }
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
