package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class n2 extends e {
    public b3 a;
    public a[] b;

    public static final class a extends e {
        public static volatile a[] c;
        public int a;
        public j2 b;

        public a() {
            a();
        }

        public static a[] b() {
            if (c == null) {
                synchronized (b.b) {
                    try {
                        if (c == null) {
                            c = new a[0];
                        }
                    } finally {
                    }
                }
            }
            return c;
        }

        public a a() {
            this.a = 0;
            this.b = null;
            return this;
        }

        @Override // com.kwai.network.a.e
        public e a(com.kwai.network.a.a aVar) {
            while (true) {
                int iJ = aVar.j();
                if (iJ == 0) {
                    break;
                }
                if (iJ == 8) {
                    this.a = aVar.g();
                } else if (iJ == 18) {
                    if (this.b == null) {
                        this.b = new j2();
                    }
                    aVar.a(this.b);
                } else if (!aVar.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public n2() {
        a();
    }

    public n2 a() {
        this.a = null;
        this.b = a.b();
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(com.kwai.network.a.a aVar) {
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                if (this.a == null) {
                    this.a = new b3();
                }
                aVar.a(this.a);
            } else if (iJ == 18) {
                int iA = g.a(aVar, 18);
                a[] aVarArr = this.b;
                int length = aVarArr == null ? 0 : aVarArr.length;
                int i = iA + length;
                a[] aVarArr2 = new a[i];
                if (length != 0) {
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                }
                while (length < i - 1) {
                    a aVar2 = new a();
                    aVarArr2[length] = aVar2;
                    aVar.a(aVar2);
                    aVar.j();
                    length++;
                }
                a aVar3 = new a();
                aVarArr2[length] = aVar3;
                aVar.a(aVar3);
                this.b = aVarArr2;
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
