package com.kwai.network.a;

import java.lang.reflect.Array;
import java.util.AbstractList;

/* loaded from: classes6.dex */
public class sj extends AbstractList<Object> {
    public final Object a;

    public sj(Object obj) {
        this.a = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        return Array.get(this.a, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Object obj2 = Array.get(this.a, i);
        Array.set(this.a, i, obj);
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return Array.getLength(this.a);
    }
}
