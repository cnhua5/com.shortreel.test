package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.google.common.collect.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5183O0oooO0ooo extends OOOoOOOo implements Map {
    @Override // java.util.Map
    public void clear() {
        mo11235oOooOoOooO().clear();
    }

    public boolean containsKey(Object obj) {
        return mo11235oOooOoOooO().containsKey(obj);
    }

    @Override // com.google.common.collect.OOOoOOOo
    /* renamed from: delegate */
    public abstract Map mo11235oOooOoOooO();

    public Set entrySet() {
        return mo11235oOooOoOooO().entrySet();
    }

    public Object get(Object obj) {
        return mo11235oOooOoOooO().get(obj);
    }

    public boolean isEmpty() {
        return mo11235oOooOoOooO().isEmpty();
    }

    public Set keySet() {
        return mo11235oOooOoOooO().keySet();
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        return mo11235oOooOoOooO().put(obj, obj2);
    }

    @Override // java.util.Map
    public void putAll(Map<Object, Object> map) {
        mo11235oOooOoOooO().putAll(map);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return mo11235oOooOoOooO().remove(obj);
    }

    public int size() {
        return mo11235oOooOoOooO().size();
    }

    public void standardClear() {
        AbstractC5194OoO0oOoO0o.m10979oOoOoOoO(entrySet().iterator());
    }

    public boolean standardContainsKey(Object obj) {
        return AbstractC5202OoOoOoOo.m11026oOooooOooo(this, obj);
    }

    public boolean standardContainsValue(Object obj) {
        return AbstractC5202OoOoOoOo.m11024oOoOoOoO(this, obj);
    }

    public boolean standardEquals(Object obj) {
        return AbstractC5202OoOoOoOo.m11023oOOoooOOoo(this, obj);
    }

    public int standardHashCode() {
        return AbstractC5219o00Ooo00Oo.m11089oOOoooOOoo(entrySet());
    }

    public boolean standardIsEmpty() {
        return !entrySet().iterator().hasNext();
    }

    public void standardPutAll(Map<Object, Object> map) {
        AbstractC5202OoOoOoOo.m11016O0Oo0O0Oo0(this, map);
    }

    public Object standardRemove(Object obj) {
        Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (Objects.equals(entry.getKey(), obj)) {
                Object value = entry.getValue();
                it.remove();
                return value;
            }
        }
        return null;
    }

    public String standardToString() {
        return AbstractC5202OoOoOoOo.m11020O0o0oO0o0o(this);
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        return mo11235oOooOoOooO().values();
    }
}
