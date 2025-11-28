package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.core.Factory;

/* loaded from: classes6.dex */
public class i<T> {
    public Class<? extends T> a;
    public Factory<? extends T> b;
    public int c;

    public i(Class<? extends T> cls, Factory<? extends T> factory, int i) {
        if (cls == null || factory == null) {
            throw new IllegalArgumentException("class or factory is null");
        }
        this.a = cls;
        this.b = factory;
        this.c = i;
    }

    public synchronized T a() {
        T tNewInstance;
        T factory = this.b.getInstance();
        tNewInstance = null;
        if (factory == null) {
            Class<? extends T> cls = this.a;
            factory = cls != null ? (T) k.a(cls) : null;
        }
        if (factory == null) {
            try {
                Class<? extends T> cls2 = this.a;
                if (cls2 != null) {
                    tNewInstance = cls2.newInstance();
                }
            } catch (IllegalAccessException | InstantiationException e) {
                e.printStackTrace();
            }
        } else {
            tNewInstance = factory;
        }
        return tNewInstance;
    }
}
