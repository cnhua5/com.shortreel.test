package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class qj extends AbstractMap<String, Object> {
    public final JSONObject a;
    public Set<Map.Entry<String, Object>> b;

    public class a extends AbstractSet<Map.Entry<String, Object>> {

        /* renamed from: com.kwai.network.a.qj$a$a, reason: collision with other inner class name */
        public class C0337a implements Iterator<Map.Entry<String, Object>> {
            public final Iterator<String> a;

            public C0337a() {
                this.a = qj.this.a.keys();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public Map.Entry<String, Object> next() {
                String next = this.a.next();
                return new AbstractMap.SimpleEntry(next, qj.this.get(next));
            }
        }

        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<String, Object>> iterator() {
            return new C0337a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return qj.this.a.length();
        }
    }

    public qj(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @NonNull
    public Set<Map.Entry<String, Object>> entrySet() {
        if (this.b == null) {
            this.b = new a();
        }
        return this.b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return aa.b(this.a.opt((String) obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) throws JSONException {
        String str = (String) obj;
        Object objB = aa.b(this.a.opt(str));
        try {
            this.a.put(str, aa.l(obj2));
        } catch (JSONException unused) {
        }
        return objB;
    }
}
