package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.a.h;
import com.bykv.vk.openvk.preload.a.r;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes3.dex */
final class l<T> extends r<T> {
    private final com.bykv.vk.openvk.preload.a.d a;
    private final r<T> b;
    private final Type c;

    public l(com.bykv.vk.openvk.preload.a.d dVar, r<T> rVar, Type type) {
        this.a = dVar;
        this.b = rVar;
        this.c = type;
    }

    @Override // com.bykv.vk.openvk.preload.a.r
    public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
        return this.b.a(aVar);
    }

    @Override // com.bykv.vk.openvk.preload.a.r
    public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t) throws IOException {
        r<T> rVarA = this.b;
        Type type = this.c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.c) {
            rVarA = this.a.a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a(type));
            if (rVarA instanceof h.a) {
                r<T> rVar = this.b;
                if (!(rVar instanceof h.a)) {
                    rVarA = rVar;
                }
            }
        }
        rVarA.a(cVar, t);
    }
}
