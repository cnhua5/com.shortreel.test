package com.kwai.network.a;

import androidx.camera.video.AudioStats;
import com.applovin.sdk.AppLovinMediationProvider;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001\u0014B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\u0010\"\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/kwai/network/library/neo/Function;", "Lcom/kwai/network/library/neo/Operator;", "", "name", "", "argc", "flags", "<init>", "(Ljava/lang/String;II)V", "Lcom/kwai/network/library/neo/Context;", "ctx", "", "a", "b", "eval", "(Lcom/kwai/network/library/neo/Context;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "args", "eval2", "(Lcom/kwai/network/library/neo/Context;[Ljava/lang/Object;)Ljava/lang/Object;", "Companion", "neoDsl_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public abstract class ni extends oi {
    public static Random e0;

    @NotNull
    public static final b0 f0 = new b0();

    @NotNull
    public static final ni D = new h(AppLovinMediationProvider.MAX, 2);

    @NotNull
    public static final ni E = new i("min", 2);

    @NotNull
    public static final ni F = new j("round", 1);

    @NotNull
    public static final ni G = new e("ceil", 1);

    @NotNull
    public static final ni H = new f("floor", 1);

    @NotNull
    public static final ni I = new d("abs", 1);

    @NotNull
    public static final ni J = new g("isNan", 1);

    @NotNull
    public static final ni K = new n("contains", 2);

    @NotNull
    public static final ni L = new r("startsWith", 2);

    @NotNull
    public static final ni M = new o("endsWith", 2);

    @NotNull
    public static final ni N = new t("toUpperCase", 1);

    @NotNull
    public static final ni O = new s("toLowerCase", 1);

    @NotNull
    public static final ni P = new q("split", 2);

    @NotNull
    public static final ni Q = new p("replace", 3);

    @NotNull
    public static final ni R = new a0("while", 2);

    @NotNull
    public static final ni S = new y("toString", 1);

    @NotNull
    public static final ni T = new x("toInt", 1);

    @NotNull
    public static final ni U = new w("toDouble", 1);

    @NotNull
    public static final ni V = new v("toBool", 1);

    @NotNull
    public static final ni W = new u("time", 0);

    @NotNull
    public static final ni X = new l("print", 1);

    @NotNull
    public static final ni Y = new b("eval", 1);

    @NotNull
    public static final ni Z = new c("eval2", 2);

    @NotNull
    public static final ni a0 = new k("if", 3);

    @NotNull
    public static final ni b0 = new a("coalesce", 2);

    @NotNull
    public static final ni c0 = new z("compareVersion", 2);

    @NotNull
    public static final ni d0 = new m("random", 1);

    public static final class a extends ni {
        public a(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            return obj != null ? obj : obj2;
        }
    }

    public static final class a0 extends ni {
        public a0(String str, int i) {
            super(str, i, 0, 4);
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x004c  */
        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.Nullable com.kwai.network.a.li r6, @org.jetbrains.annotations.Nullable java.lang.Object r7, @org.jetbrains.annotations.Nullable java.lang.Object r8) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.kwai.network.a.ki
                if (r0 == 0) goto L5a
                boolean r0 = r8 instanceof com.kwai.network.a.ki
                if (r0 == 0) goto L5a
                r0 = 0
            L9:
                r1 = r7
                com.kwai.network.a.ki r1 = (com.kwai.network.a.ki) r1
                java.lang.String r2 = "while()"
                java.lang.Object r1 = r1.a(r6, r2)
                boolean r2 = r1 instanceof java.lang.Integer
                if (r2 == 0) goto L1f
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                if (r1 == 0) goto L4c
                goto L4a
            L1f:
                boolean r2 = r1 instanceof java.lang.Number
                if (r2 == 0) goto L30
                java.lang.Number r1 = (java.lang.Number) r1
                double r1 = r1.doubleValue()
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 == 0) goto L4c
                goto L4a
            L30:
                boolean r2 = r1 instanceof java.lang.String
                if (r2 == 0) goto L3d
                java.lang.String r1 = (java.lang.String) r1
                int r1 = r1.length()
                if (r1 <= 0) goto L4c
                goto L4a
            L3d:
                boolean r2 = r1 instanceof java.lang.Boolean
                if (r2 == 0) goto L48
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                goto L4d
            L48:
                if (r1 == 0) goto L4c
            L4a:
                r1 = 1
                goto L4d
            L4c:
                r1 = 0
            L4d:
                if (r1 == 0) goto L59
                r0 = r8
                com.kwai.network.a.ki r0 = (com.kwai.network.a.ki) r0
                java.lang.String r1 = "while{}"
                java.lang.Object r0 = r0.a(r6, r1)
                goto L9
            L59:
                return r0
            L5a:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r7 = "while() arg must be a block"
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ni.a0.a(com.kwai.network.a.li, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static final class b extends ni {
        public b(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (obj instanceof mi) {
                return ((mi) obj).a(liVar, "eval");
            }
            throw new IllegalArgumentException("eval() must be block: " + obj);
        }
    }

    public static final class b0 {
    }

    public static final class c extends ni {
        public c(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (!(obj instanceof mi)) {
                throw new IllegalArgumentException("eval2() must be block: " + obj);
            }
            li liVar2 = new li();
            Intrinsics.checkNotNull(liVar);
            liVar2.a = liVar.a;
            HashMap<String, Object> map = liVar.b;
            if (map != null) {
                liVar2.b = map;
            }
            liVar2.a = obj2;
            return ((mi) obj).a(liVar2, "eval2");
        }
    }

    public static final class d extends ni {
        public d(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (obj instanceof Integer) {
                return Integer.valueOf(Math.abs(((Number) obj).intValue()));
            }
            if (obj instanceof Number) {
                return Double.valueOf(Math.abs(((Number) obj).doubleValue()));
            }
            throw new IllegalArgumentException("abs " + obj);
        }
    }

    public static final class e extends ni {
        public e(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (obj instanceof Integer) {
                return obj;
            }
            if (obj instanceof Number) {
                double dCeil = Math.ceil(((Number) obj).doubleValue());
                return (dCeil > ((double) Integer.MAX_VALUE) || dCeil < ((double) Integer.MIN_VALUE)) ? Double.valueOf(dCeil) : Integer.valueOf((int) dCeil);
            }
            throw new IllegalArgumentException("ceil " + obj);
        }
    }

    public static final class f extends ni {
        public f(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (obj instanceof Integer) {
                return obj;
            }
            if (obj instanceof Number) {
                double dFloor = Math.floor(((Number) obj).doubleValue());
                return (dFloor > ((double) Integer.MAX_VALUE) || dFloor < ((double) Integer.MIN_VALUE)) ? Double.valueOf(dFloor) : Integer.valueOf((int) dFloor);
            }
            throw new IllegalArgumentException("floor " + obj);
        }
    }

    public static final class g extends ni {
        public g(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            int i = 0;
            if (obj instanceof Integer) {
                return 0;
            }
            if ((obj instanceof Number) && Double.isNaN(((Number) obj).doubleValue())) {
                i = 1;
            }
            return Integer.valueOf(i);
        }
    }

    public static final class h extends ni {
        public h(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if ((obj instanceof Integer) && (obj2 instanceof Integer)) {
                return Integer.valueOf(Math.max(((Number) obj).intValue(), ((Number) obj2).intValue()));
            }
            if ((obj instanceof Number) || (obj2 instanceof Number)) {
                return obj == null ? obj2 : obj2 == null ? obj : Double.valueOf(Math.max(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            throw new IllegalArgumentException("max " + obj + AbstractJsonLexerKt.COMMA + obj2);
        }
    }

    public static final class i extends ni {
        public i(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if ((obj instanceof Integer) && (obj2 instanceof Integer)) {
                return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
            }
            if ((obj instanceof Number) || (obj2 instanceof Number)) {
                return obj == null ? obj2 : obj2 == null ? obj : Double.valueOf(Math.min(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            throw new IllegalArgumentException("min " + obj + AbstractJsonLexerKt.COMMA + obj2);
        }
    }

    public static final class j extends ni {
        public j(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (obj instanceof Integer) {
                return obj;
            }
            if (obj instanceof Number) {
                double dRint = Math.rint(((Number) obj).doubleValue());
                return (dRint > ((double) Integer.MAX_VALUE) || dRint < ((double) Integer.MIN_VALUE)) ? Double.valueOf(dRint) : Integer.valueOf((int) dRint);
            }
            throw new IllegalArgumentException("round " + obj);
        }
    }

    public static final class k extends ni {
        public k(String str, int i) {
            super(str, i, 0, 4);
        }

        /* JADX WARN: Removed duplicated region for block: B:61:0x0041  */
        @Override // com.kwai.network.a.ni
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.Nullable com.kwai.network.a.li r7, @org.jetbrains.annotations.NotNull java.lang.Object... r8) {
            /*
                r6 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                r0 = 0
                r1 = r8[r0]
                boolean r2 = r1 instanceof java.lang.Integer
                r3 = 1
                if (r2 == 0) goto L16
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                if (r1 == 0) goto L42
                goto L41
            L16:
                boolean r2 = r1 instanceof java.lang.Number
                if (r2 == 0) goto L27
                java.lang.Number r1 = (java.lang.Number) r1
                double r1 = r1.doubleValue()
                r4 = 0
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L42
                goto L41
            L27:
                boolean r2 = r1 instanceof java.lang.String
                if (r2 == 0) goto L34
                java.lang.String r1 = (java.lang.String) r1
                int r1 = r1.length()
                if (r1 <= 0) goto L42
                goto L41
            L34:
                boolean r2 = r1 instanceof java.lang.Boolean
                if (r2 == 0) goto L3f
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r0 = r1.booleanValue()
                goto L42
            L3f:
                if (r1 == 0) goto L42
            L41:
                r0 = r3
            L42:
                java.lang.String r1 = "null cannot be cast to non-null type com.kwai.network.library.neo.Evalable"
                if (r0 == 0) goto L5e
                r8 = r8[r3]
                boolean r0 = r8 instanceof com.kwai.network.a.mi
                if (r0 == 0) goto L5d
                if (r8 == 0) goto L57
                com.kwai.network.a.mi r8 = (com.kwai.network.a.mi) r8
                java.lang.String r0 = "if"
            L52:
                java.lang.Object r7 = r8.a(r7, r0)
                return r7
            L57:
                java.lang.NullPointerException r7 = new java.lang.NullPointerException
                r7.<init>(r1)
                throw r7
            L5d:
                return r8
            L5e:
                r0 = 2
                r8 = r8[r0]
                boolean r0 = r8 instanceof com.kwai.network.a.mi
                if (r0 == 0) goto L72
                if (r8 == 0) goto L6c
                com.kwai.network.a.mi r8 = (com.kwai.network.a.mi) r8
                java.lang.String r0 = "if.else"
                goto L52
            L6c:
                java.lang.NullPointerException r7 = new java.lang.NullPointerException
                r7.<init>(r1)
                throw r7
            L72:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ni.k.a(com.kwai.network.a.li, java.lang.Object[]):java.lang.Object");
        }
    }

    public static final class l extends ni {
        public l(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            return 1;
        }
    }

    public static final class m extends ni {
        public m(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            int iIntValue = ((Integer) obj).intValue();
            if (ni.e0 == null) {
                ni.e0 = RandomKt.Random(System.currentTimeMillis());
            }
            Random random = ni.e0;
            Intrinsics.checkNotNull(random);
            return Integer.valueOf(random.nextInt(iIntValue));
        }
    }

    public static final class n extends ni {
        public n(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            int i = 0;
            if (obj2 instanceof String) {
                if (obj instanceof String) {
                    if (StringsKt.contains$default((CharSequence) obj, (CharSequence) obj2, false, 2, (Object) null)) {
                        i = 1;
                    }
                } else if (obj != null) {
                    throw new IllegalArgumentException("contains() must be string: " + obj);
                }
            } else if (obj2 != null) {
                throw new IllegalArgumentException("contains() must be string: " + obj2);
            }
            return Integer.valueOf(i);
        }
    }

    public static final class o extends ni {
        public o(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            int i = 0;
            if (obj2 instanceof String) {
                if (obj instanceof String) {
                    if (StringsKt.endsWith$default((String) obj, (String) obj2, false, 2, (Object) null)) {
                        i = 1;
                    }
                } else if (obj != null) {
                    throw new IllegalArgumentException("endsWith() must be string: " + obj);
                }
            } else if (obj2 != null) {
                throw new IllegalArgumentException("endsWith() must be string: " + obj2);
            }
            return Integer.valueOf(i);
        }
    }

    public static final class p extends ni {
        public p(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni
        @Nullable
        public Object a(@Nullable li liVar, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            Object obj = args[0];
            if (obj == null) {
                return null;
            }
            if (obj instanceof String) {
                Object obj2 = args[1];
                if (obj2 instanceof String) {
                    Object obj3 = args[2];
                    if (obj3 instanceof String) {
                        if (obj == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        String str = (String) obj;
                        if (obj2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        String str2 = (String) obj2;
                        if (obj3 != null) {
                            return StringsKt.replace$default(str, str2, (String) obj3, false, 4, (Object) null);
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                }
            }
            throw new IllegalArgumentException("replace() must be string: " + args[0] + ", " + args[1] + ", " + args[2]);
        }
    }

    public static final class q extends ni {
        public q(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            List listEmptyList;
            if (!(obj2 instanceof String)) {
                throw new IllegalArgumentException("split() must be string: " + obj2);
            }
            if (!(obj instanceof String)) {
                if (obj == null) {
                    return null;
                }
                throw new IllegalArgumentException("split() must be string: " + obj);
            }
            List<String> listSplit = new Regex((String) obj2).split((CharSequence) obj, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
            }
            Object[] array = listEmptyList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }

    public static final class r extends ni {
        public r(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            int i = 0;
            if (obj2 instanceof String) {
                if (obj instanceof String) {
                    if (StringsKt.startsWith$default((String) obj, (String) obj2, false, 2, (Object) null)) {
                        i = 1;
                    }
                } else if (obj != null) {
                    throw new IllegalArgumentException("startsWith() must be string: " + obj);
                }
            } else if (obj2 != null) {
                throw new IllegalArgumentException("startsWith() must be string: " + obj2);
            }
            return Integer.valueOf(i);
        }
    }

    public static final class s extends ni {
        public s(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (obj instanceof String) {
                String lowerCase = ((String) obj).toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                return lowerCase;
            }
            if (obj == null) {
                return null;
            }
            throw new IllegalArgumentException("toLowerCase() must be string: " + obj2);
        }
    }

    public static final class t extends ni {
        public t(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (obj instanceof String) {
                String upperCase = ((String) obj).toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase()");
                return upperCase;
            }
            if (obj == null) {
                return null;
            }
            throw new IllegalArgumentException("toUpperCase() must be string: " + obj2);
        }
    }

    public static final class u extends ni {
        public u(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            return Double.valueOf(System.currentTimeMillis() / 1000.0d);
        }
    }

    public static final class v extends ni {
        public v(String str, int i) {
            super(str, i, 0, 4);
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x003a  */
        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.Nullable com.kwai.network.a.li r3, @org.jetbrains.annotations.Nullable java.lang.Object r4, @org.jetbrains.annotations.Nullable java.lang.Object r5) {
            /*
                r2 = this;
                boolean r3 = r4 instanceof java.lang.Integer
                if (r3 == 0) goto Ld
                java.lang.Number r4 = (java.lang.Number) r4
                int r3 = r4.intValue()
                if (r3 == 0) goto L3a
                goto L38
            Ld:
                boolean r3 = r4 instanceof java.lang.Number
                if (r3 == 0) goto L1e
                java.lang.Number r4 = (java.lang.Number) r4
                double r3 = r4.doubleValue()
                r0 = 0
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 == 0) goto L3a
                goto L38
            L1e:
                boolean r3 = r4 instanceof java.lang.String
                if (r3 == 0) goto L2b
                java.lang.String r4 = (java.lang.String) r4
                int r3 = r4.length()
                if (r3 <= 0) goto L3a
                goto L38
            L2b:
                boolean r3 = r4 instanceof java.lang.Boolean
                if (r3 == 0) goto L36
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r3 = r4.booleanValue()
                goto L3b
            L36:
                if (r4 == 0) goto L3a
            L38:
                r3 = 1
                goto L3b
            L3a:
                r3 = 0
            L3b:
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ni.v.a(com.kwai.network.a.li, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static final class w extends ni {
        public w(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            if (obj == null) {
                return 0;
            }
            if (obj instanceof Number) {
                return Double.valueOf(((Number) obj).doubleValue());
            }
            if (obj instanceof Boolean) {
                return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : AudioStats.AUDIO_AMPLITUDE_NONE);
            }
            return Double.valueOf(Double.parseDouble(obj.toString()));
        }
    }

    public static final class x extends ni {
        public x(String str, int i) {
            super(str, i, 0, 4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            return Integer.valueOf(obj == null ? 0 : obj instanceof Number ? ((Number) obj).intValue() : obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Integer.parseInt(obj.toString()));
        }
    }

    public static final class y extends ni {
        public y(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            String string;
            return (obj == null || (string = obj.toString()) == null) ? "" : string;
        }
    }

    public static final class z extends ni {
        public z(String str, int i) {
            super(str, i, 0, 4);
        }

        @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
        @Nullable
        public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
            int iA;
            if (obj == null) {
                iA = obj2 == null ? 0 : -1;
            } else if (obj2 == null) {
                iA = 1;
            } else {
                if (!(obj instanceof String) || !(obj2 instanceof String)) {
                    throw new IllegalArgumentException("compareVersion " + obj + AbstractJsonLexerKt.COMMA + obj2 + " is not supported");
                }
                iA = yi.a.a((String) obj, (String) obj2);
            }
            return Integer.valueOf(iA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ni(@NotNull String name, int i2, int i3) {
        super(name, 0, 0, i2, i3 | 1);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // com.kwai.network.a.oi
    @Deprecated(message = "")
    @Nullable
    public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
        return a(liVar, obj, obj2);
    }

    public /* synthetic */ ni(String str, int i2, int i3, int i4) {
        this(str, i2, (i4 & 4) != 0 ? 0 : i3);
    }

    @Nullable
    public Object a(@Nullable li liVar, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        throw new IllegalStateException("argc>2 not implemented");
    }
}
