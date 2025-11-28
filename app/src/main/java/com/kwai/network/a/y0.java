package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class y0 extends e {
    public int a;
    public w0[] b;

    public y0() {
        a();
    }

    public y0 a() {
        this.a = 0;
        this.b = w0.b();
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
                int iA = g.a(aVar, 18);
                w0[] w0VarArr = this.b;
                int length = w0VarArr == null ? 0 : w0VarArr.length;
                int i = iA + length;
                w0[] w0VarArr2 = new w0[i];
                if (length != 0) {
                    System.arraycopy(w0VarArr, 0, w0VarArr2, 0, length);
                }
                while (length < i - 1) {
                    w0 w0Var = new w0();
                    w0VarArr2[length] = w0Var;
                    aVar.a(w0Var);
                    aVar.j();
                    length++;
                }
                w0 w0Var2 = new w0();
                w0VarArr2[length] = w0Var2;
                aVar.a(w0Var2);
                this.b = w0VarArr2;
            } else if (iJ == 26) {
                aVar.i();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
