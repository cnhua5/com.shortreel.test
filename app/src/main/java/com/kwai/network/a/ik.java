package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* loaded from: classes6.dex */
public class ik implements mn {

    @NonNull
    public final Map<Integer, wl<?>> a;

    public ik(@NonNull Map<Integer, wl<?>> map) {
        this.a = map;
    }

    @Override // com.kwai.network.a.mn
    @Nullable
    public wl<?> a(int i) {
        if (i != 0) {
            return this.a.get(Integer.valueOf(i));
        }
        return null;
    }

    @Override // com.kwai.network.a.mn
    @NonNull
    public Map<Integer, wl<?>> a() {
        return this.a;
    }
}
