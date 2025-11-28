package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.gl;
import com.kwai.network.a.wl;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class pm<T extends gl, R extends wl<T>> {
    @NonNull
    public abstract T a();

    @NonNull
    public T a(@NonNull nl nlVar, @NonNull cl clVar, @NonNull T t, @Nullable j2 j2Var, @NonNull Map<Integer, wl<?>> map) {
        o2 o2Var;
        if (j2Var != null && (o2Var = j2Var.a) != null) {
            Context context = nlVar.b;
            s2 s2Var = o2Var.g;
            t.b = s2Var != null ? s2Var.a : 1.0f;
            if (o2Var.f != null) {
                t.c = aa.b(clVar, context, o2Var);
            }
            m2 m2Var = o2Var.h;
            if (m2Var != null) {
                t.e = m2Var.a;
            }
            t.d = aa.a(clVar, context, o2Var);
            if (o2Var.b != null) {
                hl hlVar = new hl();
                t.a = hlVar;
                aa.a(clVar, context, hlVar, o2Var.b);
            }
        }
        return t;
    }

    @NonNull
    public abstract R a(@NonNull wl.b<T> bVar);

    public abstract void a(@NonNull Context context, @NonNull cl clVar, @NonNull tl tlVar, @NonNull b3 b3Var, @NonNull R r, @NonNull Map<Integer, wl<?>> map);

    public abstract int b();
}
