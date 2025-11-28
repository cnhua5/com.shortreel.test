package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class n0 extends e {
    public int a;
    public long b;
    public int c;
    public float[] d;
    public s2 e;
    public s2 f;

    public n0() {
        a();
    }

    public n0 a() {
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.d = g.b;
        this.e = null;
        this.f = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        s2 s2Var;
        while (true) {
            int iJ = aVar.j();
            if (iJ != 0) {
                if (iJ == 8) {
                    int iG = aVar.g();
                    switch (iG) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.a = iG;
                            break;
                    }
                } else if (iJ == 16) {
                    this.b = aVar.h();
                } else if (iJ == 24) {
                    this.c = aVar.g();
                } else if (iJ == 34) {
                    int iG2 = aVar.g();
                    int iB = aVar.b(iG2);
                    int i = iG2 / 4;
                    float[] fArr = this.d;
                    int length = fArr == null ? 0 : fArr.length;
                    int i2 = i + length;
                    float[] fArr2 = new float[i2];
                    if (length != 0) {
                        System.arraycopy(fArr, 0, fArr2, 0, length);
                    }
                    while (length < i2) {
                        fArr2[length] = Float.intBitsToFloat(aVar.e());
                        length++;
                    }
                    this.d = fArr2;
                    aVar.g = iB;
                    aVar.k();
                } else if (iJ != 37) {
                    if (iJ == 42) {
                        if (this.e == null) {
                            this.e = new s2();
                        }
                        s2Var = this.e;
                    } else if (iJ == 50) {
                        if (this.f == null) {
                            this.f = new s2();
                        }
                        s2Var = this.f;
                    } else if (!aVar.f(iJ)) {
                    }
                    aVar.a(s2Var);
                } else {
                    int iA = g.a(aVar, 37);
                    float[] fArr3 = this.d;
                    int length2 = fArr3 == null ? 0 : fArr3.length;
                    int i3 = iA + length2;
                    float[] fArr4 = new float[i3];
                    if (length2 != 0) {
                        System.arraycopy(fArr3, 0, fArr4, 0, length2);
                    }
                    while (length2 < i3 - 1) {
                        fArr4[length2] = Float.intBitsToFloat(aVar.e());
                        aVar.j();
                        length2++;
                    }
                    fArr4[length2] = Float.intBitsToFloat(aVar.e());
                    this.d = fArr4;
                }
            }
        }
        return this;
    }
}
