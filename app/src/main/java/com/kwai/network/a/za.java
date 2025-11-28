package com.kwai.network.a;

import com.kwai.network.a.hb;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class za extends ni {
    public final /* synthetic */ hb.a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(String str, int i, hb.a aVar) {
        super(str, i, 0, 4);
        this.g0 = aVar;
    }

    @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
    @NotNull
    public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) {
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        Object objA = hb.a(hb.this, str, false, 2);
        return objA != null ? objA : "";
    }
}
