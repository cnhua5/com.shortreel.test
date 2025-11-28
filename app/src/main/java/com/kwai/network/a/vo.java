package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public class vo {
    public final List<xo<?>> a = new CopyOnWriteArrayList();

    public void a(@Nullable xo<?> xoVar) {
        if (xoVar != null) {
            this.a.remove(xoVar);
        }
    }

    public <T> boolean a(@NonNull Class<T> cls, @Nullable T t) {
        if (t == null) {
            nd.c("ADBrowserLogger", "处理的ADBridgeHandlerWrap 为空");
            return false;
        }
        boolean zB = true;
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i).a == cls) {
                xo<?> xoVar = this.a.get(i);
                xoVar.b.a(t);
                zB &= xoVar.b.b(t);
            }
        }
        return zB;
    }
}
