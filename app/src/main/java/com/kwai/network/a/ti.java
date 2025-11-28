package com.kwai.network.a;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0012B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/kwai/network/library/neo/ref/ItRef;", "Lcom/kwai/network/library/neo/ref/Ref;", "", "name", "path", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kwai/network/library/neo/Context;", "ctx", "", "desc", "eval", "(Lcom/kwai/network/library/neo/Context;Ljava/lang/Object;)Ljava/lang/Object;", "obj", "", "setValue", "(Lcom/kwai/network/library/neo/Context;Ljava/lang/Object;)V", "Ljava/lang/String;", "Companion", "neoDsl_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class ti extends ui {
    public final String b;

    @NotNull
    public static final b d = new b();

    @NotNull
    public static final vi c = new a();

    public static final class a implements vi {
        @Override // com.kwai.network.a.vi
        public int a() {
            return 6;
        }

        @Override // com.kwai.network.a.vi
        @Nullable
        public ui a(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            if (StringsKt.startsWith$default(str, "$", false, 2, (Object) null)) {
                if (str.length() == 1) {
                    return new ti(str, null);
                }
                if (StringsKt.startsWith$default(str, "$.", false, 2, (Object) null)) {
                    String strSubstring = str.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    return new ti(str, strSubstring);
                }
            }
            return null;
        }
    }

    public static final class b {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti(@NotNull String name, @Nullable String str) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.b = str;
    }

    @Override // com.kwai.network.a.ui, com.kwai.network.a.mi
    @Nullable
    public Object a(@Nullable li liVar, @Nullable Object obj) {
        return xi.a.a(liVar != null ? liVar.a : null, this.b);
    }

    @Override // com.kwai.network.a.ui
    public void b(@Nullable li liVar, @Nullable Object obj) {
        Object obj2;
        if (liVar == null || (obj2 = liVar.a) == null) {
            return;
        }
        String str = this.b;
        if (obj2 instanceof wi) {
            wi wiVar = (wi) obj2;
            if (wiVar.canSetPath()) {
                wiVar.setPath(str, obj);
                return;
            }
        }
        throw new IllegalArgumentException("can't set path for " + obj2);
    }
}
