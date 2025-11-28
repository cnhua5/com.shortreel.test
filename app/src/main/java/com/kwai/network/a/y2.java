package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class y2 extends e {
    public int a;
    public int b;
    public a c;
    public a d;
    public float e;
    public float f;
    public s2 g;
    public s2 h;

    public static final class a extends e {
        public float a;
        public float b;
        public float c;
        public float d;

        public a() {
            a();
        }

        public a a() {
            this.a = 0.0f;
            this.b = 0.0f;
            this.c = 0.0f;
            this.d = 0.0f;
            return this;
        }

        @Override // com.kwai.network.a.e
        public e a(com.kwai.network.a.a aVar) {
            while (true) {
                int iJ = aVar.j();
                if (iJ == 0) {
                    break;
                }
                if (iJ == 13) {
                    this.a = Float.intBitsToFloat(aVar.e());
                } else if (iJ == 21) {
                    this.b = Float.intBitsToFloat(aVar.e());
                } else if (iJ == 29) {
                    this.c = Float.intBitsToFloat(aVar.e());
                } else if (iJ == 37) {
                    this.d = Float.intBitsToFloat(aVar.e());
                } else if (!aVar.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public y2() {
        a();
    }

    public y2 a() {
        this.a = 0;
        this.b = 0;
        this.c = null;
        this.d = null;
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = null;
        this.h = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(com.kwai.network.a.a aVar) {
        a aVar2;
        s2 s2Var;
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 8) {
                this.a = aVar.g();
            } else if (iJ != 16) {
                if (iJ == 26) {
                    if (this.c == null) {
                        this.c = new a();
                    }
                    aVar2 = this.c;
                } else if (iJ == 34) {
                    if (this.d == null) {
                        this.d = new a();
                    }
                    aVar2 = this.d;
                } else if (iJ == 45) {
                    this.e = Float.intBitsToFloat(aVar.e());
                } else if (iJ != 53) {
                    if (iJ == 58) {
                        if (this.g == null) {
                            this.g = new s2();
                        }
                        s2Var = this.g;
                    } else if (iJ == 66) {
                        if (this.h == null) {
                            this.h = new s2();
                        }
                        s2Var = this.h;
                    } else if (!aVar.f(iJ)) {
                        break;
                    }
                    aVar.a(s2Var);
                } else {
                    this.f = Float.intBitsToFloat(aVar.e());
                }
                aVar.a(aVar2);
            } else {
                this.b = aVar.g();
            }
        }
        return this;
    }
}
