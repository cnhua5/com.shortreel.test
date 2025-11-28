package com.kwai.network.a;

import java.util.Map;

/* loaded from: classes6.dex */
public class h<Base> {
    public final j<Base> a;

    public h(Map<Class<? extends Base>, i<? extends Base>> map) {
        this.a = new j<>(map);
    }

    public boolean a(Class<? extends Base> cls, i<? extends Base> iVar) {
        j<Base> jVar = this.a;
        jVar.getClass();
        if (iVar == null) {
            return false;
        }
        i<? extends Base> iVar2 = jVar.a.get(cls);
        return (iVar2 == null || iVar2.c <= iVar.c) && jVar.a.put(cls, iVar) != null;
    }
}
