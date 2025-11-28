package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class w0 extends e {
    public static volatile w0[] d;
    public int a;
    public i1[] b;
    public m0[] c;

    public w0() {
        a();
    }

    public static w0[] b() {
        if (d == null) {
            synchronized (b.b) {
                try {
                    if (d == null) {
                        d = new w0[0];
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public w0 a() {
        this.a = 0;
        this.b = i1.b();
        this.c = m0.b();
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
                int iG = aVar.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                    this.a = iG;
                }
            } else if (iJ == 18) {
                int iA = g.a(aVar, 18);
                i1[] i1VarArr = this.b;
                int length = i1VarArr == null ? 0 : i1VarArr.length;
                int i = iA + length;
                i1[] i1VarArr2 = new i1[i];
                if (length != 0) {
                    System.arraycopy(i1VarArr, 0, i1VarArr2, 0, length);
                }
                while (length < i - 1) {
                    i1 i1Var = new i1();
                    i1VarArr2[length] = i1Var;
                    aVar.a(i1Var);
                    aVar.j();
                    length++;
                }
                i1 i1Var2 = new i1();
                i1VarArr2[length] = i1Var2;
                aVar.a(i1Var2);
                this.b = i1VarArr2;
            } else if (iJ == 26) {
                int iA2 = g.a(aVar, 26);
                m0[] m0VarArr = this.c;
                int length2 = m0VarArr == null ? 0 : m0VarArr.length;
                int i2 = iA2 + length2;
                m0[] m0VarArr2 = new m0[i2];
                if (length2 != 0) {
                    System.arraycopy(m0VarArr, 0, m0VarArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    m0 m0Var = new m0();
                    m0VarArr2[length2] = m0Var;
                    aVar.a(m0Var);
                    aVar.j();
                    length2++;
                }
                m0 m0Var2 = new m0();
                m0VarArr2[length2] = m0Var2;
                aVar.a(m0Var2);
                this.c = m0VarArr2;
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
