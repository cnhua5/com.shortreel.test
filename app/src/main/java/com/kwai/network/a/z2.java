package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class z2 extends e {
    public String a;
    public s2 b;
    public s2 c;
    public m2 d;
    public int e;
    public m2 f;
    public c[] g;
    public a[] h;
    public int i;
    public boolean j;
    public b[] k;

    public static final class a extends e {
        public static volatile a[] c;
        public String a;
        public String b;

        public a() {
            a();
        }

        public static a[] b() {
            if (c == null) {
                synchronized (com.kwai.network.a.b.b) {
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
            this.a = "";
            this.b = "";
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
                    this.a = aVar.i();
                } else if (iJ == 18) {
                    this.b = aVar.i();
                } else if (!aVar.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class b extends e {
        public static volatile b[] c;
        public String[] a;
        public String b;

        public b() {
            a();
        }

        public static b[] b() {
            if (c == null) {
                synchronized (com.kwai.network.a.b.b) {
                    try {
                        if (c == null) {
                            c = new b[0];
                        }
                    } finally {
                    }
                }
            }
            return c;
        }

        public b a() {
            this.a = g.c;
            this.b = "";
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
                    String[] strArr = this.a;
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
                    this.a = strArr2;
                } else if (iJ == 18) {
                    this.b = aVar.i();
                } else if (!aVar.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class c extends e {
        public static volatile c[] c;
        public String a;
        public String b;

        public c() {
            a();
        }

        public static c[] b() {
            if (c == null) {
                synchronized (com.kwai.network.a.b.b) {
                    try {
                        if (c == null) {
                            c = new c[0];
                        }
                    } finally {
                    }
                }
            }
            return c;
        }

        public c a() {
            this.a = "";
            this.b = "";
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
                    this.a = aVar.i();
                } else if (iJ == 18) {
                    this.b = aVar.i();
                } else if (!aVar.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public z2() {
        a();
    }

    public z2 a() {
        this.a = "";
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = 0;
        this.f = null;
        this.g = c.b();
        this.h = a.b();
        this.i = 0;
        this.j = false;
        this.k = b.b();
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(com.kwai.network.a.a aVar) throws com.kwai.network.a.c {
        e eVar;
        while (true) {
            int iJ = aVar.j();
            switch (iJ) {
                case 0:
                    break;
                case 10:
                    this.a = aVar.i();
                    continue;
                case 18:
                    if (this.b == null) {
                        this.b = new s2();
                    }
                    eVar = this.b;
                    break;
                case 26:
                    if (this.c == null) {
                        this.c = new s2();
                    }
                    eVar = this.c;
                    break;
                case 34:
                    if (this.d == null) {
                        this.d = new m2();
                    }
                    eVar = this.d;
                    break;
                case 40:
                    int iG = aVar.g();
                    if (iG == 0 || iG == 1 || iG == 2) {
                        this.e = iG;
                    } else {
                        continue;
                    }
                    break;
                case 50:
                    if (this.f == null) {
                        this.f = new m2();
                    }
                    aVar.a(this.f);
                    continue;
                case 58:
                    int iA = g.a(aVar, 58);
                    c[] cVarArr = this.g;
                    int length = cVarArr == null ? 0 : cVarArr.length;
                    int i = iA + length;
                    c[] cVarArr2 = new c[i];
                    if (length != 0) {
                        System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        c cVar = new c();
                        cVarArr2[length] = cVar;
                        aVar.a(cVar);
                        aVar.j();
                        length++;
                    }
                    c cVar2 = new c();
                    cVarArr2[length] = cVar2;
                    aVar.a(cVar2);
                    this.g = cVarArr2;
                    continue;
                case 66:
                    int iA2 = g.a(aVar, 66);
                    a[] aVarArr = this.h;
                    int length2 = aVarArr == null ? 0 : aVarArr.length;
                    int i2 = iA2 + length2;
                    a[] aVarArr2 = new a[i2];
                    if (length2 != 0) {
                        System.arraycopy(aVarArr, 0, aVarArr2, 0, length2);
                    }
                    while (length2 < i2 - 1) {
                        a aVar2 = new a();
                        aVarArr2[length2] = aVar2;
                        aVar.a(aVar2);
                        aVar.j();
                        length2++;
                    }
                    a aVar3 = new a();
                    aVarArr2[length2] = aVar3;
                    aVar.a(aVar3);
                    this.h = aVarArr2;
                    continue;
                case 72:
                    int iG2 = aVar.g();
                    switch (iG2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.i = iG2;
                            break;
                        default:
                            continue;
                    }
                case 80:
                    this.j = aVar.c();
                    continue;
                case 90:
                    int iA3 = g.a(aVar, 90);
                    b[] bVarArr = this.k;
                    int length3 = bVarArr == null ? 0 : bVarArr.length;
                    int i3 = iA3 + length3;
                    b[] bVarArr2 = new b[i3];
                    if (length3 != 0) {
                        System.arraycopy(bVarArr, 0, bVarArr2, 0, length3);
                    }
                    while (length3 < i3 - 1) {
                        b bVar = new b();
                        bVarArr2[length3] = bVar;
                        aVar.a(bVar);
                        aVar.j();
                        length3++;
                    }
                    b bVar2 = new b();
                    bVarArr2[length3] = bVar2;
                    aVar.a(bVar2);
                    this.k = bVarArr2;
                    continue;
                default:
                    if (!aVar.f(iJ)) {
                        break;
                    } else {
                        continue;
                    }
            }
            aVar.a(eVar);
        }
        return this;
    }
}
