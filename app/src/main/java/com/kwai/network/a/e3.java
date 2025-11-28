package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class e3 extends e {
    public r0 a;
    public p1[] b;
    public q1[] c;
    public b2[] d;
    public x0[] e;
    public k2[] f;
    public e1[] g;
    public int[] h;
    public String i;

    public e3() {
        a();
    }

    public e3 a() {
        this.a = null;
        this.b = p1.b();
        this.c = q1.b();
        this.d = b2.b();
        this.e = x0.b();
        this.f = k2.b();
        this.g = e1.b();
        this.h = g.a;
        this.i = "";
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        while (true) {
            int iJ = aVar.j();
            switch (iJ) {
                case 0:
                    break;
                case 10:
                    if (this.a == null) {
                        this.a = new r0();
                    }
                    aVar.a(this.a);
                    break;
                case 18:
                    int iA = g.a(aVar, 18);
                    p1[] p1VarArr = this.b;
                    int length = p1VarArr == null ? 0 : p1VarArr.length;
                    int i = iA + length;
                    p1[] p1VarArr2 = new p1[i];
                    if (length != 0) {
                        System.arraycopy(p1VarArr, 0, p1VarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        p1 p1Var = new p1();
                        p1VarArr2[length] = p1Var;
                        aVar.a(p1Var);
                        aVar.j();
                        length++;
                    }
                    p1 p1Var2 = new p1();
                    p1VarArr2[length] = p1Var2;
                    aVar.a(p1Var2);
                    this.b = p1VarArr2;
                    break;
                case 26:
                    int iA2 = g.a(aVar, 26);
                    q1[] q1VarArr = this.c;
                    int length2 = q1VarArr == null ? 0 : q1VarArr.length;
                    int i2 = iA2 + length2;
                    q1[] q1VarArr2 = new q1[i2];
                    if (length2 != 0) {
                        System.arraycopy(q1VarArr, 0, q1VarArr2, 0, length2);
                    }
                    while (length2 < i2 - 1) {
                        q1 q1Var = new q1();
                        q1VarArr2[length2] = q1Var;
                        aVar.a(q1Var);
                        aVar.j();
                        length2++;
                    }
                    q1 q1Var2 = new q1();
                    q1VarArr2[length2] = q1Var2;
                    aVar.a(q1Var2);
                    this.c = q1VarArr2;
                    break;
                case 34:
                    int iA3 = g.a(aVar, 34);
                    b2[] b2VarArr = this.d;
                    int length3 = b2VarArr == null ? 0 : b2VarArr.length;
                    int i3 = iA3 + length3;
                    b2[] b2VarArr2 = new b2[i3];
                    if (length3 != 0) {
                        System.arraycopy(b2VarArr, 0, b2VarArr2, 0, length3);
                    }
                    while (length3 < i3 - 1) {
                        b2 b2Var = new b2();
                        b2VarArr2[length3] = b2Var;
                        aVar.a(b2Var);
                        aVar.j();
                        length3++;
                    }
                    b2 b2Var2 = new b2();
                    b2VarArr2[length3] = b2Var2;
                    aVar.a(b2Var2);
                    this.d = b2VarArr2;
                    break;
                case 42:
                    int iA4 = g.a(aVar, 42);
                    x0[] x0VarArr = this.e;
                    int length4 = x0VarArr == null ? 0 : x0VarArr.length;
                    int i4 = iA4 + length4;
                    x0[] x0VarArr2 = new x0[i4];
                    if (length4 != 0) {
                        System.arraycopy(x0VarArr, 0, x0VarArr2, 0, length4);
                    }
                    while (length4 < i4 - 1) {
                        x0 x0Var = new x0();
                        x0VarArr2[length4] = x0Var;
                        aVar.a(x0Var);
                        aVar.j();
                        length4++;
                    }
                    x0 x0Var2 = new x0();
                    x0VarArr2[length4] = x0Var2;
                    aVar.a(x0Var2);
                    this.e = x0VarArr2;
                    break;
                case 50:
                    int iA5 = g.a(aVar, 50);
                    k2[] k2VarArr = this.f;
                    int length5 = k2VarArr == null ? 0 : k2VarArr.length;
                    int i5 = iA5 + length5;
                    k2[] k2VarArr2 = new k2[i5];
                    if (length5 != 0) {
                        System.arraycopy(k2VarArr, 0, k2VarArr2, 0, length5);
                    }
                    while (length5 < i5 - 1) {
                        k2 k2Var = new k2();
                        k2VarArr2[length5] = k2Var;
                        aVar.a(k2Var);
                        aVar.j();
                        length5++;
                    }
                    k2 k2Var2 = new k2();
                    k2VarArr2[length5] = k2Var2;
                    aVar.a(k2Var2);
                    this.f = k2VarArr2;
                    break;
                case 58:
                    int iA6 = g.a(aVar, 58);
                    e1[] e1VarArr = this.g;
                    int length6 = e1VarArr == null ? 0 : e1VarArr.length;
                    int i6 = iA6 + length6;
                    e1[] e1VarArr2 = new e1[i6];
                    if (length6 != 0) {
                        System.arraycopy(e1VarArr, 0, e1VarArr2, 0, length6);
                    }
                    while (length6 < i6 - 1) {
                        e1 e1Var = new e1();
                        e1VarArr2[length6] = e1Var;
                        aVar.a(e1Var);
                        aVar.j();
                        length6++;
                    }
                    e1 e1Var2 = new e1();
                    e1VarArr2[length6] = e1Var2;
                    aVar.a(e1Var2);
                    this.g = e1VarArr2;
                    break;
                case 64:
                    int iA7 = g.a(aVar, 64);
                    int[] iArr = this.h;
                    int length7 = iArr == null ? 0 : iArr.length;
                    int i7 = iA7 + length7;
                    int[] iArr2 = new int[i7];
                    if (length7 != 0) {
                        System.arraycopy(iArr, 0, iArr2, 0, length7);
                    }
                    while (length7 < i7 - 1) {
                        iArr2[length7] = aVar.g();
                        aVar.j();
                        length7++;
                    }
                    iArr2[length7] = aVar.g();
                    this.h = iArr2;
                    break;
                case 66:
                    int iB = aVar.b(aVar.g());
                    int iB2 = aVar.b();
                    int i8 = 0;
                    while (aVar.a() > 0) {
                        aVar.g();
                        i8++;
                    }
                    aVar.e(iB2);
                    int[] iArr3 = this.h;
                    int length8 = iArr3 == null ? 0 : iArr3.length;
                    int i9 = i8 + length8;
                    int[] iArr4 = new int[i9];
                    if (length8 != 0) {
                        System.arraycopy(iArr3, 0, iArr4, 0, length8);
                    }
                    while (length8 < i9) {
                        iArr4[length8] = aVar.g();
                        length8++;
                    }
                    this.h = iArr4;
                    aVar.g = iB;
                    aVar.k();
                    break;
                case 74:
                    this.i = aVar.i();
                    break;
                default:
                    if (!aVar.f(iJ)) {
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this;
    }
}
