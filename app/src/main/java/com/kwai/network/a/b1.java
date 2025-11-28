package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class b1 extends e {
    public int a;
    public int b;
    public q2 c;
    public m0[] d;

    public b1() {
        a();
    }

    public b1 a() {
        this.a = 0;
        this.b = 0;
        this.c = null;
        this.d = m0.b();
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
            } else if (iJ == 16) {
                int iG = aVar.g();
                if (iG == 0 || iG == 1 || iG == 2) {
                    this.b = iG;
                }
            } else if (iJ == 26) {
                if (this.c == null) {
                    this.c = new q2();
                }
                aVar.a(this.c);
            } else if (iJ == 34) {
                int iA = g.a(aVar, 34);
                m0[] m0VarArr = this.d;
                int length = m0VarArr == null ? 0 : m0VarArr.length;
                int i = iA + length;
                m0[] m0VarArr2 = new m0[i];
                if (length != 0) {
                    System.arraycopy(m0VarArr, 0, m0VarArr2, 0, length);
                }
                while (length < i - 1) {
                    m0 m0Var = new m0();
                    m0VarArr2[length] = m0Var;
                    aVar.a(m0Var);
                    aVar.j();
                    length++;
                }
                m0 m0Var2 = new m0();
                m0VarArr2[length] = m0Var2;
                aVar.a(m0Var2);
                this.d = m0VarArr2;
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
