package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class b3 extends e {
    public static volatile b3[] j;
    public int a;
    public int b;
    public y2 c;
    public v2 d;
    public j2 e;
    public b3[] f;
    public l3 g;
    public a3 h;
    public t2[] i;

    public b3() {
        a();
    }

    public static b3[] b() {
        if (j == null) {
            synchronized (b.b) {
                try {
                    if (j == null) {
                        j = new b3[0];
                    }
                } finally {
                }
            }
        }
        return j;
    }

    public b3 a() {
        this.a = 0;
        this.b = 0;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = b();
        this.g = null;
        this.h = null;
        this.i = t2.b();
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        e eVar;
        while (true) {
            int iJ = aVar.j();
            switch (iJ) {
                case 0:
                    break;
                case 8:
                    int iG = aVar.g();
                    switch (iG) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                            this.a = iG;
                            break;
                        default:
                            continue;
                    }
                case 16:
                    this.b = aVar.g();
                    continue;
                case 26:
                    if (this.c == null) {
                        this.c = new y2();
                    }
                    eVar = this.c;
                    break;
                case 34:
                    if (this.d == null) {
                        this.d = new v2();
                    }
                    eVar = this.d;
                    break;
                case 42:
                    if (this.e == null) {
                        this.e = new j2();
                    }
                    eVar = this.e;
                    break;
                case 50:
                    int iA = g.a(aVar, 50);
                    b3[] b3VarArr = this.f;
                    int length = b3VarArr == null ? 0 : b3VarArr.length;
                    int i = iA + length;
                    b3[] b3VarArr2 = new b3[i];
                    if (length != 0) {
                        System.arraycopy(b3VarArr, 0, b3VarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        b3 b3Var = new b3();
                        b3VarArr2[length] = b3Var;
                        aVar.a(b3Var);
                        aVar.j();
                        length++;
                    }
                    b3 b3Var2 = new b3();
                    b3VarArr2[length] = b3Var2;
                    aVar.a(b3Var2);
                    this.f = b3VarArr2;
                    continue;
                case 58:
                    aVar.i();
                    continue;
                case 66:
                    if (this.g == null) {
                        this.g = new l3();
                    }
                    eVar = this.g;
                    break;
                case 74:
                    if (this.h == null) {
                        this.h = new a3();
                    }
                    eVar = this.h;
                    break;
                case 82:
                    int iA2 = g.a(aVar, 82);
                    t2[] t2VarArr = this.i;
                    int length2 = t2VarArr == null ? 0 : t2VarArr.length;
                    int i2 = iA2 + length2;
                    t2[] t2VarArr2 = new t2[i2];
                    if (length2 != 0) {
                        System.arraycopy(t2VarArr, 0, t2VarArr2, 0, length2);
                    }
                    while (length2 < i2 - 1) {
                        t2 t2Var = new t2();
                        t2VarArr2[length2] = t2Var;
                        aVar.a(t2Var);
                        aVar.j();
                        length2++;
                    }
                    t2 t2Var2 = new t2();
                    t2VarArr2[length2] = t2Var2;
                    aVar.a(t2Var2);
                    this.i = t2VarArr2;
                    continue;
                default:
                    if (!aVar.f(iJ)) {
                        break;
                    } else {
                        continue;
                    }
            }
            aVar.a(eVar);
        }
        return this;
    }
}
