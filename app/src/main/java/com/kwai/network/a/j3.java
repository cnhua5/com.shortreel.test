package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class j3 extends e {
    public String a;
    public s2 b;
    public String c;
    public String d;
    public x2 e;
    public int f;
    public a g;
    public m2 h;
    public m2 i;
    public int j;
    public s2 k;
    public String l;
    public b[] m;
    public s2 n;

    public static final class a extends e {
        public int a;
        public int b;

        public a() {
            a();
        }

        public a a() {
            this.a = 0;
            this.b = 0;
            return this;
        }

        @Override // com.kwai.network.a.e
        public e a(com.kwai.network.a.a aVar) throws c {
            while (true) {
                int iJ = aVar.j();
                if (iJ == 0) {
                    break;
                }
                if (iJ == 8) {
                    int iG = aVar.g();
                    if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                        this.a = iG;
                    }
                } else if (iJ == 16) {
                    int iG2 = aVar.g();
                    if (iG2 == 0 || iG2 == 1 || iG2 == 2 || iG2 == 3) {
                        this.b = iG2;
                    }
                } else if (!aVar.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class b extends e {
        public static volatile b[] e;
        public String a;
        public b3 b;
        public v2 c;
        public int d;

        public b() {
            a();
        }

        public static b[] b() {
            if (e == null) {
                synchronized (com.kwai.network.a.b.b) {
                    try {
                        if (e == null) {
                            e = new b[0];
                        }
                    } finally {
                    }
                }
            }
            return e;
        }

        public b a() {
            this.a = "";
            this.b = null;
            this.c = null;
            this.d = 0;
            return this;
        }

        @Override // com.kwai.network.a.e
        public e a(com.kwai.network.a.a aVar) throws c {
            e eVar;
            while (true) {
                int iJ = aVar.j();
                if (iJ == 0) {
                    break;
                }
                if (iJ != 10) {
                    if (iJ == 18) {
                        if (this.b == null) {
                            this.b = new b3();
                        }
                        eVar = this.b;
                    } else if (iJ == 26) {
                        if (this.c == null) {
                            this.c = new v2();
                        }
                        eVar = this.c;
                    } else if (iJ == 32) {
                        int iG = aVar.g();
                        if (iG == 0 || iG == 1 || iG == 2) {
                            this.d = iG;
                        }
                    } else if (!aVar.f(iJ)) {
                        break;
                    }
                    aVar.a(eVar);
                } else {
                    this.a = aVar.i();
                }
            }
            return this;
        }
    }

    public j3() {
        a();
    }

    public j3 a() {
        this.a = "";
        this.b = null;
        this.c = "";
        this.d = "";
        this.e = null;
        this.f = 0;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = 0;
        this.k = null;
        this.l = "";
        this.m = b.b();
        this.n = null;
        return this;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    @Override // com.kwai.network.a.e
    public e a(com.kwai.network.a.a aVar) throws c {
        e eVar;
        e eVar2;
        s2 s2Var;
        while (true) {
            int iJ = aVar.j();
            switch (iJ) {
                case 0:
                    break;
                case 10:
                    this.a = aVar.i();
                case 18:
                    if (this.b == null) {
                        this.b = new s2();
                    }
                    eVar = this.b;
                    aVar.a(eVar);
                case 26:
                    this.c = aVar.i();
                case 34:
                    this.d = aVar.i();
                case 42:
                    if (this.e == null) {
                        this.e = new x2();
                    }
                    eVar = this.e;
                    aVar.a(eVar);
                case 48:
                    int iG = aVar.g();
                    if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                        this.f = iG;
                    }
                    break;
                case 58:
                    if (this.g == null) {
                        this.g = new a();
                    }
                    eVar2 = this.g;
                    aVar.a(eVar2);
                case 66:
                    if (this.h == null) {
                        this.h = new m2();
                    }
                    eVar2 = this.h;
                    aVar.a(eVar2);
                case 74:
                    if (this.i == null) {
                        this.i = new m2();
                    }
                    eVar2 = this.i;
                    aVar.a(eVar2);
                case 80:
                    int iG2 = aVar.g();
                    if (iG2 == 0 || iG2 == 1 || iG2 == 2 || iG2 == 3) {
                        this.j = iG2;
                    }
                    break;
                case 90:
                    if (this.k == null) {
                        this.k = new s2();
                    }
                    s2Var = this.k;
                    aVar.a(s2Var);
                case 98:
                    this.l = aVar.i();
                case 106:
                    int iA = g.a(aVar, 106);
                    b[] bVarArr = this.m;
                    int length = bVarArr == null ? 0 : bVarArr.length;
                    int i = iA + length;
                    b[] bVarArr2 = new b[i];
                    if (length != 0) {
                        System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        b bVar = new b();
                        bVarArr2[length] = bVar;
                        aVar.a(bVar);
                        aVar.j();
                        length++;
                    }
                    b bVar2 = new b();
                    bVarArr2[length] = bVar2;
                    aVar.a(bVar2);
                    this.m = bVarArr2;
                case 114:
                    if (this.n == null) {
                        this.n = new s2();
                    }
                    s2Var = this.n;
                    aVar.a(s2Var);
                default:
                    if (!aVar.f(iJ)) {
                        break;
                    }
            }
        }
        return this;
    }
}
