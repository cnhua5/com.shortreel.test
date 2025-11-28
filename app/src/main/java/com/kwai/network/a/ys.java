package com.kwai.network.a;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class ys extends us {
    public final a c;

    @Nullable
    public final String d;
    public final String e;

    public enum a {
        Product,
        unknown
    }

    public ys(a aVar, @Nullable String str, int i, bj bjVar, bj bjVar2) {
        super(bjVar, bjVar2);
        this.c = aVar;
        this.d = str;
        this.e = "KLog." + aVar + com.thinkup.core.common.n.mo.on0 + str;
    }

    @Override // com.kwai.network.a.us
    public String a() {
        return this.e;
    }
}
