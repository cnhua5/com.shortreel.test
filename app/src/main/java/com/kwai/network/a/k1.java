package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class k1 extends e {
    public int a;
    public String b;
    public int[] c;
    public long d;
    public long e;

    public k1() {
        a();
    }

    public k1 a() {
        this.a = 0;
        this.b = "";
        this.c = g.a;
        this.d = 0L;
        this.e = 0L;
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
                this.a = aVar.g();
            } else if (iJ == 18) {
                this.b = aVar.i();
            } else if (iJ == 24) {
                int iA = g.a(aVar, 24);
                int[] iArr = this.c;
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
                this.c = iArr2;
            } else if (iJ == 26) {
                int iB = aVar.b(aVar.g());
                int iB2 = aVar.b();
                int i2 = 0;
                while (aVar.a() > 0) {
                    aVar.g();
                    i2++;
                }
                aVar.e(iB2);
                int[] iArr3 = this.c;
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
                this.c = iArr4;
                aVar.g = iB;
                aVar.k();
            } else if (iJ == 32) {
                this.d = aVar.h();
            } else if (iJ == 40) {
                this.e = aVar.h();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
