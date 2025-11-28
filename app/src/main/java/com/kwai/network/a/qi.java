package com.kwai.network.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001'B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u0005J\r\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u0005J\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u000b2\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012\"\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R;\u0010\u0019\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0017j\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR'\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u001dj\b\u0012\u0004\u0012\u00020\u0013`\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00128\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/kwai/network/library/neo/TokenFactory;", "", "copyFrom", "<init>", "(Lcom/kwai/network/library/neo/TokenFactory;)V", "()V", "", "name", "Lcom/kwai/network/library/neo/ref/Ref;", "getRef", "(Ljava/lang/String;)Lcom/kwai/network/library/neo/ref/Ref;", "", "registerBasicOperatorAndFunctions", "registerBasicRef", "Lcom/kwai/network/library/neo/Operator;", "op", "registerOperator", "(Lcom/kwai/network/library/neo/Operator;)V", "", "Lcom/kwai/network/library/neo/ref/RefFactory;", "factory", "registerRefFactory", "([Lcom/kwai/network/library/neo/ref/RefFactory;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "OPS", "Ljava/util/HashMap;", "getOPS", "()Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "REF_FACTORY", "Ljava/util/ArrayList;", "getREF_FACTORY", "()Ljava/util/ArrayList;", "SINGLE_CHAR_OP", "[Lcom/kwai/network/library/neo/Operator;", "getSINGLE_CHAR_OP", "()[Lcom/kwai/network/library/neo/Operator;", "Companion", "neoDsl_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class qi {

    @JvmField
    @NotNull
    public static final qi d;
    public static final Comparator<vi> e;

    @NotNull
    public final oi[] a;

    @NotNull
    public final HashMap<String, oi> b;

    @NotNull
    public final ArrayList<vi> c;

    public static final class a<T> implements Comparator<vi> {
        public static final a a = new a();

        @Override // java.util.Comparator
        public int compare(vi viVar, vi viVar2) {
            return Intrinsics.compare(viVar.a(), viVar2.a());
        }
    }

    static {
        qi factory = new qi();
        d = factory;
        e = a.a;
        oi oiVar = oi.f;
        Intrinsics.checkNotNullParameter(factory, "factory");
        oi[] oiVarArr = {oi.i, oi.j, oi.g, oi.f, oi.h, oi.k, oi.l, oi.m, oi.n, oi.o, oi.p, oi.q, oi.r, oi.s, oi.v, oi.w, oi.x, oi.y, oi.z, oi.A, oi.B, oi.t, oi.u};
        for (int i = 0; i < 23; i++) {
            oi oiVar2 = oiVarArr[i];
            if (oiVar2.a.length() == 1) {
                factory.a[oiVar2.a.charAt(0)] = oiVar2;
            }
            factory.b.put(oiVar2.a, oiVar2);
        }
        ni niVar = ni.D;
        Intrinsics.checkNotNullParameter(factory, "factory");
        ni[] niVarArr = {ni.D, ni.E, ni.F, ni.G, ni.H, ni.I, ni.J, ni.K, ni.L, ni.M, ni.N, ni.O, ni.P, ni.Q, ni.R, ni.S, ni.T, ni.U, ni.V, ni.W, ni.X, ni.Y, ni.Z, ni.a0, ni.c0, ni.b0, ni.d0};
        for (int i2 = 0; i2 < 27; i2++) {
            factory.a(niVarArr[i2]);
        }
        qi qiVar = d;
        qiVar.getClass();
        qiVar.a(si.d, ti.c);
    }

    public qi() {
        this.a = new oi[127];
        this.b = new HashMap<>();
        this.c = new ArrayList<>();
    }

    @NotNull
    public final ui a(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<vi> it = this.c.iterator();
        while (it.hasNext()) {
            ui uiVarA = it.next().a(name);
            if (uiVarA != null) {
                return uiVarA;
            }
        }
        throw new IllegalArgumentException("unknown ref: " + name);
    }

    public qi(@NotNull qi copyFrom) {
        Intrinsics.checkNotNullParameter(copyFrom, "copyFrom");
        oi[] oiVarArr = copyFrom.a;
        this.a = (oi[]) ArraysKt.copyOfRange(oiVarArr, 0, oiVarArr.length);
        this.b = new HashMap<>(copyFrom.b);
        this.c = new ArrayList<>(copyFrom.c);
    }

    public final void a(@NotNull vi... factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        for (vi viVar : factory) {
            if (!this.c.contains(viVar)) {
                this.c.add(viVar);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(this.c, e);
        this.c.clear();
        this.c.addAll(listSortedWith);
    }

    public final void a(@NotNull oi op) {
        Intrinsics.checkNotNullParameter(op, "op");
        if (op.a.length() == 1) {
            this.a[Integer.parseInt(op.a, CharsKt.checkRadix(0))] = op;
        }
        this.b.put(op.a, op);
    }
}
