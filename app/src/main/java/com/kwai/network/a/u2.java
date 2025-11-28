package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class u2 extends e {
    public int a;
    public int b;
    public String[] c;

    public u2() {
        a();
    }

    public u2 a() {
        this.a = 0;
        this.b = 0;
        this.c = g.c;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        while (true) {
            int iJ = aVar.j();
            if (iJ != 0) {
                if (iJ == 8) {
                    int iG = aVar.g();
                    if (iG == 0 || iG == 1) {
                        this.a = iG;
                    }
                } else if (iJ == 16) {
                    int iG2 = aVar.g();
                    switch (iG2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            this.b = iG2;
                            break;
                    }
                } else if (iJ == 26) {
                    int iA = g.a(aVar, 26);
                    String[] strArr = this.c;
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
                    this.c = strArr2;
                } else if (!aVar.f(iJ)) {
                }
            }
        }
        return this;
    }
}
