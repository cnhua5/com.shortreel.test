package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class i2 extends e {
    public a[] a;

    public static final class a extends e {
        public static volatile a[] c;
        public b3 a;
        public b3 b;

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
            this.a = null;
            this.b = null;
            return this;
        }

        @Override // com.kwai.network.a.e
        public e a(com.kwai.network.a.a aVar) throws c {
            while (true) {
                int iJ = aVar.j();
                if (iJ == 0) {
                    break;
                }
                if (iJ != 10) {
                    if (iJ != 16 && iJ != 24) {
                        if (iJ == 34) {
                            if (this.b == null) {
                                this.b = new b3();
                            }
                            aVar.a(this.b);
                        } else if (iJ == 45 || iJ == 53) {
                            Float.intBitsToFloat(aVar.e());
                        } else if (iJ != 56) {
                            if (!aVar.f(iJ)) {
                                break;
                            }
                        }
                    }
                    aVar.g();
                } else {
                    if (this.a == null) {
                        this.a = new b3();
                    }
                    aVar.a(this.a);
                }
            }
            return this;
        }
    }

    public i2() {
        a();
    }

    public i2 a() {
        this.a = a.b();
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
                int iA = g.a(aVar, 10);
                a[] aVarArr = this.a;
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
                this.a = aVarArr2;
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
