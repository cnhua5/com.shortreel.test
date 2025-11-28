package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class x1 extends e {
    public y1[] a;

    public x1() {
        a();
    }

    public x1 a() {
        this.a = y1.b();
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
                aVar.g();
            } else if (iJ == 18) {
                int iA = g.a(aVar, 18);
                y1[] y1VarArr = this.a;
                int length = y1VarArr == null ? 0 : y1VarArr.length;
                int i = iA + length;
                y1[] y1VarArr2 = new y1[i];
                if (length != 0) {
                    System.arraycopy(y1VarArr, 0, y1VarArr2, 0, length);
                }
                while (length < i - 1) {
                    y1 y1Var = new y1();
                    y1VarArr2[length] = y1Var;
                    aVar.a(y1Var);
                    aVar.j();
                    length++;
                }
                y1 y1Var2 = new y1();
                y1VarArr2[length] = y1Var2;
                aVar.a(y1Var2);
                this.a = y1VarArr2;
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
