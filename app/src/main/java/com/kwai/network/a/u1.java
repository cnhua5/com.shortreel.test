package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class u1 extends e {
    public int a;
    public long b;
    public m0[] c;

    public u1() {
        a();
    }

    public u1 a() {
        this.a = 0;
        this.b = 0L;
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
                this.a = aVar.g();
            } else if (iJ == 16) {
                this.b = aVar.h();
            } else if (iJ == 26) {
                int iA = g.a(aVar, 26);
                m0[] m0VarArr = this.c;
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
                this.c = m0VarArr2;
            } else if (iJ == 34) {
                aVar.i();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
