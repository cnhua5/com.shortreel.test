package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class fn implements cl {
    public final HashMap<Class<?>, a<?>> a = new HashMap<>();

    public static class a<T> {

        @Nullable
        public final T a;

        public a(@Nullable T t) {
            this.a = t;
        }
    }

    @Nullable
    public <T> T a(@NonNull Class<T> cls) {
        if (this.a.get(cls) != null) {
            return this.a.get(cls).a;
        }
        return null;
    }

    public <T> void a(@NonNull Class<T> cls, @Nullable T t) {
        if (t != null) {
            this.a.put(cls, new a<>(t));
        }
    }
}
