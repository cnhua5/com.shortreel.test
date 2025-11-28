package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class z1 extends e {
    public int a;
    public long b;
    public q1[] c;

    public z1() {
        a();
    }

    public z1 a() {
        this.a = 0;
        this.b = 0L;
        this.c = q1.b();
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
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
                q1[] q1VarArr = this.c;
                int length = q1VarArr == null ? 0 : q1VarArr.length;
                int i = iA + length;
                q1[] q1VarArr2 = new q1[i];
                if (length != 0) {
                    System.arraycopy(q1VarArr, 0, q1VarArr2, 0, length);
                }
                while (length < i - 1) {
                    q1 q1Var = new q1();
                    q1VarArr2[length] = q1Var;
                    aVar.a(q1Var);
                    aVar.j();
                    length++;
                }
                q1 q1Var2 = new q1();
                q1VarArr2[length] = q1Var2;
                aVar.a(q1Var2);
                this.c = q1VarArr2;
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
