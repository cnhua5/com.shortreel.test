package com.kwai.network.a;

import androidx.webkit.ProxyConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001:\u0003\u001e\u001f B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u0004\u0018\u00010\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018¨\u0006!"}, d2 = {"Lcom/kwai/network/library/neo/Operator;", "", "", "op", "", "prec", "assoc", "argc", "flag", "<init>", "(Ljava/lang/String;IIII)V", "toString", "()Ljava/lang/String;", "Lcom/kwai/network/library/neo/Context;", "ctx", "a", "b", "eval", "(Lcom/kwai/network/library/neo/Context;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "useCustomArgc", "()Z", "I", "getArgc", "()I", "getAssoc", "getFlag", "Ljava/lang/String;", "getOp", "getPrec", "ArithmeticOperator", "Companion", "CompareOperator", "neoDsl_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public abstract class oi {

    @NotNull
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    @NotNull
    public static final y C = new y();

    @NotNull
    public static final oi f = new r(ProxyConfig.MATCH_ALL_SCHEMES, 13);

    @NotNull
    public static final oi g = new n("/", 13);

    @NotNull
    public static final oi h = new q("%", 13);

    @NotNull
    public static final oi i = new b("+", 12);

    @NotNull
    public static final oi j = new v("-", 12);

    @NotNull
    public static final oi k = new s("!", 14, 2, 1, 0);

    @NotNull
    public static final oi l = new k("<", 10);

    @NotNull
    public static final oi m = new l("<=", 10);

    @NotNull
    public static final oi n = new i(">", 10);

    @NotNull
    public static final oi o = new j(">=", 10);

    @NotNull
    public static final oi p = new h("==", 9);

    @NotNull
    public static final oi q = new m("!=", 9);

    @NotNull
    public static final oi r = new o("&&", 5, 1, 2, 0);

    @NotNull
    public static final oi s = new p("||", 4, 1, 2, 0);

    @NotNull
    public static final oi t = new w("?", 3, 2, 1, 0);

    @NotNull
    public static final oi u = new x(":", 2, 1, 3, 0);

    @NotNull
    public static final oi v = new u("=", 1, 1, 2, 4);

    @NotNull
    public static final oi w = new c("(", 0, 0, 0, 0);

    @NotNull
    public static final oi x = new d(")", 0, 0, 0, 0);

    @NotNull
    public static final oi y = new g(",", 0, 1, 0, 0);

    @NotNull
    public static final oi z = new e("{", -1, 0, 0, 0);

    @NotNull
    public static final oi A = new f("}", -1, 0, 0, 0);

    @NotNull
    public static final oi B = new t(";", -1, 0, 0, 0);

    public static abstract class a extends oi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String op, int i) {
            super(op, i, 1, 2, 0);
            Intrinsics.checkNotNullParameter(op, "op");
        }

        public abstract double a(@Nullable li liVar, double d, double d2);

        public abstract int a(@Nullable li liVar, int i, int i2);

        @Override // com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (obj == null) {
                obj = 0;
            }
            if (obj2 == null) {
                obj2 = 0;
            }
            if ((obj instanceof Number) && (obj2 instanceof Number)) {
                return ((obj instanceof Integer) && (obj2 instanceof Integer)) ? Integer.valueOf(a(liVar, ((Number) obj).intValue(), ((Number) obj2).intValue())) : Double.valueOf(a(liVar, ((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            throw new ArithmeticException("arithmetic op " + this.a + " not supported on " + obj + " and " + obj2);
        }
    }

    public static final class b extends a {
        public b(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.oi.a
        public double a(@Nullable li liVar, double d, double d2) {
            return d + d2;
        }

        @Override // com.kwai.network.a.oi.a
        public int a(@Nullable li liVar, int i, int i2) {
            return i + i2;
        }

        @Override // com.kwai.network.a.oi.a, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (!(obj instanceof String) && !(obj2 instanceof String)) {
                return super.a(liVar, obj, obj2);
            }
            if (obj == null) {
                return obj2;
            }
            if (obj2 == null) {
                return obj;
            }
            return obj.toString() + obj2.toString();
        }
    }

    public static final class c extends oi {
        public c(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class d extends oi {
        public d(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class e extends oi {
        public e(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class f extends oi {
        public f(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class g extends oi {
        public g(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class h extends z {
        public h(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.oi.z
        @Nullable
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i == 0) ? 1 : 0);
        }
    }

    public static final class i extends z {
        public i(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.oi.z
        @Nullable
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i > 0) ? 1 : 0);
        }
    }

    public static final class j extends z {
        public j(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.oi.z
        @Nullable
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i >= 0) ? 1 : 0);
        }
    }

    public static final class k extends z {
        public k(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.oi.z
        @Nullable
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i < 0) ? 1 : 0);
        }
    }

    public static final class l extends z {
        public l(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.oi.z
        @Nullable
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i <= 0) ? 1 : 0);
        }
    }

    public static final class m extends z {
        public m(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.oi.z
        @Nullable
        public Object a(int i, boolean z) {
            return Integer.valueOf((!z && i == 0) ? 0 : 1);
        }
    }

    public static final class n extends a {
        public n(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.oi.a
        public double a(@Nullable li liVar, double d, double d2) {
            return d / d2;
        }

        @Override // com.kwai.network.a.oi.a
        public int a(@Nullable li liVar, int i, int i2) {
            return i / i2;
        }
    }

    public static final class o extends oi {
        public o(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
        @Override // com.kwai.network.a.oi
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.Nullable com.kwai.network.a.li r5, @org.jetbrains.annotations.Nullable java.lang.Object r6, @org.jetbrains.annotations.Nullable java.lang.Object r7) {
            /*
                r4 = this;
                boolean r5 = r6 instanceof java.lang.Integer
                r0 = 0
                r2 = 0
                r3 = 1
                if (r5 == 0) goto L11
                java.lang.Number r6 = (java.lang.Number) r6
                int r5 = r6.intValue()
                if (r5 == 0) goto L3c
                goto L3a
            L11:
                boolean r5 = r6 instanceof java.lang.Number
                if (r5 == 0) goto L20
                java.lang.Number r6 = (java.lang.Number) r6
                double r5 = r6.doubleValue()
                int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r5 == 0) goto L3c
                goto L3a
            L20:
                boolean r5 = r6 instanceof java.lang.String
                if (r5 == 0) goto L2d
                java.lang.String r6 = (java.lang.String) r6
                int r5 = r6.length()
                if (r5 <= 0) goto L3c
                goto L3a
            L2d:
                boolean r5 = r6 instanceof java.lang.Boolean
                if (r5 == 0) goto L38
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r5 = r6.booleanValue()
                goto L3d
            L38:
                if (r6 == 0) goto L3c
            L3a:
                r5 = r3
                goto L3d
            L3c:
                r5 = r2
            L3d:
                if (r5 == 0) goto L7b
                boolean r5 = r7 instanceof java.lang.Integer
                if (r5 == 0) goto L4c
                java.lang.Number r7 = (java.lang.Number) r7
                int r5 = r7.intValue()
                if (r5 == 0) goto L77
                goto L75
            L4c:
                boolean r5 = r7 instanceof java.lang.Number
                if (r5 == 0) goto L5b
                java.lang.Number r7 = (java.lang.Number) r7
                double r5 = r7.doubleValue()
                int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r5 == 0) goto L77
                goto L75
            L5b:
                boolean r5 = r7 instanceof java.lang.String
                if (r5 == 0) goto L68
                java.lang.String r7 = (java.lang.String) r7
                int r5 = r7.length()
                if (r5 <= 0) goto L77
                goto L75
            L68:
                boolean r5 = r7 instanceof java.lang.Boolean
                if (r5 == 0) goto L73
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r5 = r7.booleanValue()
                goto L78
            L73:
                if (r7 == 0) goto L77
            L75:
                r5 = r3
                goto L78
            L77:
                r5 = r2
            L78:
                if (r5 == 0) goto L7b
                r2 = r3
            L7b:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.oi.o.a(com.kwai.network.a.li, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static final class p extends oi {
        public p(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
        @Override // com.kwai.network.a.oi
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.Nullable com.kwai.network.a.li r5, @org.jetbrains.annotations.Nullable java.lang.Object r6, @org.jetbrains.annotations.Nullable java.lang.Object r7) {
            /*
                r4 = this;
                boolean r5 = r6 instanceof java.lang.Integer
                r0 = 0
                r2 = 0
                r3 = 1
                if (r5 == 0) goto L11
                java.lang.Number r6 = (java.lang.Number) r6
                int r5 = r6.intValue()
                if (r5 == 0) goto L3c
                goto L3a
            L11:
                boolean r5 = r6 instanceof java.lang.Number
                if (r5 == 0) goto L20
                java.lang.Number r6 = (java.lang.Number) r6
                double r5 = r6.doubleValue()
                int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r5 == 0) goto L3c
                goto L3a
            L20:
                boolean r5 = r6 instanceof java.lang.String
                if (r5 == 0) goto L2d
                java.lang.String r6 = (java.lang.String) r6
                int r5 = r6.length()
                if (r5 <= 0) goto L3c
                goto L3a
            L2d:
                boolean r5 = r6 instanceof java.lang.Boolean
                if (r5 == 0) goto L38
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r5 = r6.booleanValue()
                goto L3d
            L38:
                if (r6 == 0) goto L3c
            L3a:
                r5 = r3
                goto L3d
            L3c:
                r5 = r2
            L3d:
                if (r5 != 0) goto L7a
                boolean r5 = r7 instanceof java.lang.Integer
                if (r5 == 0) goto L4c
                java.lang.Number r7 = (java.lang.Number) r7
                int r5 = r7.intValue()
                if (r5 == 0) goto L77
                goto L75
            L4c:
                boolean r5 = r7 instanceof java.lang.Number
                if (r5 == 0) goto L5b
                java.lang.Number r7 = (java.lang.Number) r7
                double r5 = r7.doubleValue()
                int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r5 == 0) goto L77
                goto L75
            L5b:
                boolean r5 = r7 instanceof java.lang.String
                if (r5 == 0) goto L68
                java.lang.String r7 = (java.lang.String) r7
                int r5 = r7.length()
                if (r5 <= 0) goto L77
                goto L75
            L68:
                boolean r5 = r7 instanceof java.lang.Boolean
                if (r5 == 0) goto L73
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r5 = r7.booleanValue()
                goto L78
            L73:
                if (r7 == 0) goto L77
            L75:
                r5 = r3
                goto L78
            L77:
                r5 = r2
            L78:
                if (r5 == 0) goto L7b
            L7a:
                r2 = r3
            L7b:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.oi.p.a(com.kwai.network.a.li, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static final class q extends a {
        public q(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.oi.a
        public double a(@Nullable li liVar, double d, double d2) {
            return d % d2;
        }

        @Override // com.kwai.network.a.oi.a
        public int a(@Nullable li liVar, int i, int i2) {
            return i % i2;
        }
    }

    public static final class r extends a {
        public r(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.oi.a
        public double a(@Nullable li liVar, double d, double d2) {
            return d * d2;
        }

        @Override // com.kwai.network.a.oi.a
        public int a(@Nullable li liVar, int i, int i2) {
            return i * i2;
        }
    }

    public static final class s extends oi {
        public s(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
        @Override // com.kwai.network.a.oi
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.Nullable com.kwai.network.a.li r3, @org.jetbrains.annotations.Nullable java.lang.Object r4, @org.jetbrains.annotations.Nullable java.lang.Object r5) {
            /*
                r2 = this;
                boolean r3 = r4 instanceof java.lang.Integer
                r5 = 1
                if (r3 == 0) goto Le
                java.lang.Number r4 = (java.lang.Number) r4
                int r3 = r4.intValue()
                if (r3 == 0) goto L3b
                goto L39
            Le:
                boolean r3 = r4 instanceof java.lang.Number
                if (r3 == 0) goto L1f
                java.lang.Number r4 = (java.lang.Number) r4
                double r3 = r4.doubleValue()
                r0 = 0
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 == 0) goto L3b
                goto L39
            L1f:
                boolean r3 = r4 instanceof java.lang.String
                if (r3 == 0) goto L2c
                java.lang.String r4 = (java.lang.String) r4
                int r3 = r4.length()
                if (r3 <= 0) goto L3b
                goto L39
            L2c:
                boolean r3 = r4 instanceof java.lang.Boolean
                if (r3 == 0) goto L37
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r3 = r4.booleanValue()
                goto L3c
            L37:
                if (r4 == 0) goto L3b
            L39:
                r3 = r5
                goto L3c
            L3b:
                r3 = 0
            L3c:
                r3 = r3 ^ r5
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.oi.s.a(com.kwai.network.a.li, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static final class t extends oi {
        public t(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class u extends oi {
        public u(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (!(obj instanceof ui)) {
                throw new IllegalArgumentException("setval must be Ref");
            }
            ((ui) obj).b(liVar, obj2);
            return obj2;
        }
    }

    public static final class v extends a {
        public v(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.oi.a
        public double a(@Nullable li liVar, double d, double d2) {
            return d - d2;
        }

        @Override // com.kwai.network.a.oi.a
        public int a(@Nullable li liVar, int i, int i2) {
            return i - i2;
        }
    }

    public static final class w extends oi {
        public w(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            return obj;
        }
    }

    public static final class x extends oi {
        public x(String str, int i, int i2, int i3, int i4) {
            super(str, i, i2, i3, i4);
        }

        @Override // com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class y {
    }

    public static abstract class z extends oi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(@NotNull String op, int i) {
            super(op, i, 1, 2, 0);
            Intrinsics.checkNotNullParameter(op, "op");
        }

        @Nullable
        public abstract Object a(int i, boolean z);

        @Override // com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if ((obj instanceof Integer) && (obj2 instanceof Integer)) {
                return a(Intrinsics.compare(((Number) obj).intValue(), ((Number) obj2).intValue()), false);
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

    public oi(@NotNull String op, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(op, "op");
        this.a = op;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    @Nullable
    public abstract Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2);

    @NotNull
    /* renamed from: toString, reason: from getter */
    public String getA() {
        return this.a;
    }
}
