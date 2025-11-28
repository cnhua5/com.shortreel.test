package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class o0 extends e {
    public int a;
    public String[] b;

    public o0() {
        a();
    }

    public o0 a() {
        this.a = 0;
        this.b = g.c;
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
                String[] strArr = this.b;
                int length = strArr == null ? 0 : strArr.length;
                int i = iA + length;
                String[] strArr2 = new String[i];
                if (length != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length);
                }
                while (length < i - 1) {
                    strArr2[length] = aVar.i();
                    aVar.j();
                    length++;
                }
                strArr2[length] = aVar.i();
                this.b = strArr2;
            } else if (iJ == 24) {
                aVar.g();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
