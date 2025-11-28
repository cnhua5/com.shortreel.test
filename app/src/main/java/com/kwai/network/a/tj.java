package com.kwai.network.a;

import java.util.AbstractList;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class tj extends AbstractList<Object> {
    public final JSONArray a;

    public tj(JSONArray jSONArray) {
        this.a = jSONArray;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        JSONArray jSONArray = this.a;
        if (i < 0 || i > jSONArray.length()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        ArrayList arrayList = new ArrayList();
        for (int length = jSONArray.length(); length > i; length--) {
            arrayList.add(jSONArray.remove(length - 1));
        }
        jSONArray.put(aa.l(obj));
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            jSONArray.put(arrayList.get(size));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        JSONArray jSONArray = this.a;
        if (i < 0 || i >= jSONArray.length()) {
            return null;
        }
        return aa.b(jSONArray.opt(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i) {
        Object obj = get(i);
        try {
            this.a.remove(i);
        } catch (Exception unused) {
        }
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) throws JSONException {
        Object obj2 = get(i);
        try {
            this.a.put(i, aa.l(obj));
        } catch (JSONException unused) {
        }
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.a.length();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        this.a.put(aa.l(obj));
        return true;
    }
}
