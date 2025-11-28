package com.kwai.network.a;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/kwai/network/library/neo/ref/ConstantRef;", "Lcom/kwai/network/library/neo/ref/Ref;", "", "name", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/kwai/network/library/neo/Context;", "ctx", "desc", "eval", "(Lcom/kwai/network/library/neo/Context;Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/lang/Object;", "Companion", "neoDsl_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class si extends ui {
    public static final HashMap<String, si> c;

    @NotNull
    public static final vi d;
    public static final si e;
    public static final si f;
    public static final si g;
    public static final si h;

    @NotNull
    public static final b i;
    public final Object b;

    public static final class a implements vi {
        @Override // com.kwai.network.a.vi
        public int a() {
            return 5;
        }

        @Override // com.kwai.network.a.vi
        @Nullable
        public ui a(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            return si.c.get(str);
        }
    }

    public static final class b {
        public final void a(@NotNull si c) {
            Intrinsics.checkNotNullParameter(c, "c");
            si.c.put(c.a, c);
        }
    }

    static {
        b bVar = new b();
        i = bVar;
        c = new HashMap<>();
        d = new a();
        si siVar = new si(AbstractJsonLexerKt.NULL, null);
        e = siVar;
        si siVar2 = new si("nil", null);
        f = siVar2;
        si siVar3 = new si("true", Boolean.TRUE);
        g = siVar3;
        si siVar4 = new si("false", Boolean.FALSE);
        h = siVar4;
        bVar.a(siVar);
        bVar.a(siVar2);
        bVar.a(siVar3);
        bVar.a(siVar4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si(@NotNull String name, @Nullable Object obj) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.b = obj;
    }

    @Override // com.kwai.network.a.ui, com.kwai.network.a.mi
    @Nullable
    public Object a(@Nullable li liVar, @Nullable Object obj) {
        return this.b;
    }
}
