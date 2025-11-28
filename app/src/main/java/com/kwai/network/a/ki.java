package com.kwai.network.a;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0013B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/kwai/network/library/neo/Block;", "Lcom/kwai/network/library/neo/Evalable;", "", "Lcom/kwai/network/library/neo/RPN;", "rpnList", "", "src", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "Lcom/kwai/network/library/neo/Context;", "ctx", "", "desc", "eval", "(Lcom/kwai/network/library/neo/Context;Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/util/List;", "Ljava/lang/String;", "getSrc", "()Ljava/lang/String;", "Companion", "neoDsl_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class ki implements mi {

    @NotNull
    public static final a b = new a();
    public final List<pi> a;

    public static final class a {
        /* JADX WARN: Code restructure failed: missing block: B:130:0x0294, code lost:
        
            r1 = r18.h;
            r0 = r18.d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:131:0x0298, code lost:
        
            if (r1 == null) goto L134;
         */
        /* JADX WARN: Code restructure failed: missing block: B:132:0x029a, code lost:
        
            r0 = r1.substring(r2, r0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "(this as java.lang.Strin…ing(startIndex, endIndex)");
         */
        /* JADX WARN: Code restructure failed: missing block: B:133:0x02a6, code lost:
        
            return new com.kwai.network.a.ki(r3, r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:135:0x02ac, code lost:
        
            throw new java.lang.NullPointerException("null cannot be cast to non-null type java.lang.String");
         */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0193  */
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.kwai.network.a.ki a(@org.jetbrains.annotations.NotNull com.kwai.network.a.ri r18, @org.jetbrains.annotations.Nullable java.lang.String r19) {
            /*
                Method dump skipped, instructions count: 685
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ki.a.a(com.kwai.network.a.ri, java.lang.String):com.kwai.network.a.ki");
        }
    }

    public ki(@NotNull List<pi> rpnList, @NotNull String src) {
        Intrinsics.checkNotNullParameter(rpnList, "rpnList");
        Intrinsics.checkNotNullParameter(src, "src");
        this.a = rpnList;
    }

    @Override // com.kwai.network.a.mi
    @Nullable
    public Object a(@Nullable li liVar, @Nullable Object obj) {
        Object objA = null;
        for (pi piVar : this.a) {
            objA = piVar.a(liVar, piVar);
        }
        return objA;
    }
}
