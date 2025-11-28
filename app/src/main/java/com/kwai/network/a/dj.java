package com.kwai.network.a;

import androidx.webkit.ProxyConfig;

/* loaded from: classes6.dex */
public abstract class dj {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public static final dj f = new k(ProxyConfig.MATCH_ALL_SCHEMES, 13);
    public static final dj g = new p("/", 13);
    public static final dj h = new q("%", 13);
    public static final dj i = new r("+", 12);
    public static final dj j = new s("-", 12);
    public static final dj k = new t("!", 14, 2, 1, 0);
    public static final dj l = new u("<", 10);
    public static final dj m = new v("<=", 10);
    public static final dj n = new w(">", 10);
    public static final dj o = new a(">=", 10);
    public static final dj p = new b("==", 9);
    public static final dj q = new c("!=", 9);
    public static final dj r = new d("&&", 5, 1, 2, 0);
    public static final dj s = new e("||", 4, 1, 2, 0);
    public static final dj t = new f("?", 3, 2, 1, 0);
    public static final dj u = new g(":", 2, 2, 3, 0);
    public static final dj v = new h("=", 1, 2, 2, 4);
    public static final dj w = new i("(", 0, 0, 0, 0);
    public static final dj x = new j(")", 0, 0, 0, 0);
    public static final dj y = new l(",", 0, 1, 0, 0);
    public static final dj z = new m("{", -1, 0, 0, 0);
    public static final dj A = new n("}", -1, 0, 0, 0);
    public static final dj B = new o(";", -1, 0, 0, 0);

    public static class a extends y {
        public a(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.dj.y
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i >= 0) ? 1 : 0);
        }
    }

    public static class b extends y {
        public b(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.dj.y
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i == 0) ? 1 : 0);
        }
    }

    public static class c extends y {
        public c(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.dj.y
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i == 0) ? 0 : 1);
        }
    }

    public static class d extends dj {
        public d(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Integer.valueOf((aa.i(obj) && aa.i(obj2)) ? 1 : 0);
        }
    }

    public static class e extends dj {
        public e(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Integer.valueOf((aa.i(obj) || aa.i(obj2)) ? 1 : 0);
        }
    }

    public static class f extends dj {
        public f(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return obj;
        }
    }

    public static class g extends dj {
        public g(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static class h extends dj {
        public h(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj instanceof mj) {
                ((mj) obj).b(ajVar, obj2);
                return obj2;
            }
            throw new IllegalArgumentException("can't set Ref: " + obj + " = " + obj2);
        }
    }

    public static class i extends dj {
        public i(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static class j extends dj {
        public j(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static class k extends x {
        public k(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.dj.x
        public double a(aj ajVar, double d, double d2) {
            return d * d2;
        }

        @Override // com.kwai.network.a.dj.x
        public int a(aj ajVar, int i, int i2) {
            return i * i2;
        }
    }

    public static class l extends dj {
        public l(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static class m extends dj {
        public m(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static class n extends dj {
        public n(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static class o extends dj {
        public o(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static class p extends x {
        public p(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.dj.x
        public double a(aj ajVar, double d, double d2) {
            return d / d2;
        }

        @Override // com.kwai.network.a.dj.x
        public int a(aj ajVar, int i, int i2) {
            return i / i2;
        }
    }

    public static class q extends x {
        public q(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.dj.x
        public double a(aj ajVar, double d, double d2) {
            return d % d2;
        }

        @Override // com.kwai.network.a.dj.x
        public int a(aj ajVar, int i, int i2) {
            return i % i2;
        }
    }

    public static class r extends x {
        public r(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.dj.x
        public double a(aj ajVar, double d, double d2) {
            return d + d2;
        }

        @Override // com.kwai.network.a.dj.x
        public int a(aj ajVar, int i, int i2) {
            return i + i2;
        }

        @Override // com.kwai.network.a.dj.x, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj instanceof String) && !(obj2 instanceof String)) {
                return super.a(ajVar, obj, obj2);
            }
            if (obj == null) {
                return obj2;
            }
            if (obj2 == null) {
                return obj;
            }
            return String.valueOf(obj) + String.valueOf(obj2);
        }
    }

    public static class s extends x {
        public s(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.dj.x
        public double a(aj ajVar, double d, double d2) {
            return d - d2;
        }

        @Override // com.kwai.network.a.dj.x
        public int a(aj ajVar, int i, int i2) {
            return i - i2;
        }
    }

    public static class t extends dj {
        public t(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Integer.valueOf(!aa.i(obj) ? 1 : 0);
        }
    }

    public static class u extends y {
        public u(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.dj.y
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i < 0) ? 1 : 0);
        }
    }

    public static class v extends y {
        public v(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.dj.y
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i <= 0) ? 1 : 0);
        }
    }

    public static class w extends y {
        public w(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.dj.y
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i > 0) ? 1 : 0);
        }
    }

    public static abstract class x extends dj {
        public x(String str, int i) {
            super(str, i, 1, 2, 0);
        }

        public abstract double a(aj ajVar, double d, double d2);

        public abstract int a(aj ajVar, int i, int i2);

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj == null) {
                obj = 0;
            }
            if (obj2 == null) {
                obj2 = 0;
            }
            if ((obj instanceof Number) && (obj2 instanceof Number)) {
                return ((obj instanceof Integer) && (obj2 instanceof Integer)) ? Integer.valueOf(a(ajVar, ((Integer) obj).intValue(), ((Integer) obj2).intValue())) : Double.valueOf(a(ajVar, ((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            throw new ArithmeticException("arithmetic op " + this.a + " not supported on " + obj + " and " + obj2);
        }
    }

    public static abstract class y extends dj {
        public y(String str, int i) {
            super(str, i, 1, 2, 0);
        }

        public abstract Object a(int i, boolean z);

        @Override // com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if ((obj instanceof Integer) && (obj2 instanceof Integer)) {
                return a(Integer.compare(((Integer) obj).intValue(), ((Integer) obj2).intValue()), false);
            }
            if ((obj instanceof Number) && (obj2 instanceof Number)) {
                double dDoubleValue = ((Number) obj).doubleValue();
                double dDoubleValue2 = ((Number) obj2).doubleValue();
                return a(Double.compare(dDoubleValue, dDoubleValue2), Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2));
            }
            if ((obj instanceof String) || (obj2 instanceof String)) {
                if (obj == null) {
                    return a(-1, false);
                }
                if (obj2 == null) {
                    return a(1, false);
                }
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return a(((String) obj).compareTo((String) obj2), false);
                }
            }
            return obj == obj2 ? a(0, false) : a(-2, true);
        }
    }

    public dj(String str, int i2, int i3, int i4, int i5) {
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public abstract Object a(aj ajVar, Object obj, Object obj2);

    public String toString() {
        return this.a;
    }
}
