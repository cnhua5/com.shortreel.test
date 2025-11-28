package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class q2 extends e {
    public r2[] a;
    public int b;

    public q2() {
        a();
    }

    public q2 a() {
        this.a = r2.b();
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
            if (iJ == 10) {
                int iA = g.a(aVar, 10);
                r2[] r2VarArr = this.a;
                int length = r2VarArr == null ? 0 : r2VarArr.length;
                int i = iA + length;
                r2[] r2VarArr2 = new r2[i];
                if (length != 0) {
                    System.arraycopy(r2VarArr, 0, r2VarArr2, 0, length);
                }
                while (length < i - 1) {
                    r2 r2Var = new r2();
                    r2VarArr2[length] = r2Var;
                    aVar.a(r2Var);
                    aVar.j();
                    length++;
                }
                r2 r2Var2 = new r2();
                r2VarArr2[length] = r2Var2;
                aVar.a(r2Var2);
                this.a = r2VarArr2;
            } else if (iJ == 16) {
                int iG = aVar.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                    this.b = iG;
                }
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
