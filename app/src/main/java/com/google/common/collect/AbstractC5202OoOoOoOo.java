package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.collect.AbstractC5219o00Ooo00Oo;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.google.common.collect.OoOoƒOoOoतƒ */
/* loaded from: classes5.dex */
public abstract class AbstractC5202OoOoOoOo {

    /* renamed from: com.google.common.collect.OoOoƒOoOoतƒ$O000oŠO000o͗Š */
    public static abstract class O000oO000o extends AbstractMap {

        /* renamed from: com.google.common.collect.OoOoƒOoOoतƒ$O000oŠO000o͗Š$oOooOęoOooOၑę */
        public class oOooOoOooO extends oOOoooOOoo {
            public oOooOoOooO() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return O000oO000o.this.mo11027oOooOoOooO();
            }

            @Override // com.google.common.collect.AbstractC5202OoOoOoOo.oOOoooOOoo
            /* renamed from: oOooOęoOooOၑę */
            public Map mo11028oOooOoOooO() {
                return O000oO000o.this;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            AbstractC5194OoO0oOoO0o.m10979oOoOoOoO(mo11027oOooOoOooO());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return new oOooOoOooO();
        }

        /* renamed from: oOooOęoOooOၑę */
        public abstract Iterator mo11027oOooOoOooO();
    }

    /* renamed from: com.google.common.collect.OoOoƒOoOoतƒ$O00ooťO00ooӂť */
    public static class O00ooO00oo extends AbstractC5219o00Ooo00Oo.O000oO000o {

        /* renamed from: oOOooşoOOooವş */
        public final Map f12482oOOoooOOoo;

        public O00ooO00oo(Map map) {
            this.f12482oOOoooOOoo = (Map) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return m11029oOooOoOooO().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return m11029oOooOoOooO().isEmpty();
        }

        /* renamed from: oOooOęoOooOၑę */
        public Map m11029oOooOoOooO() {
            return this.f12482oOOoooOOoo;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return m11029oOooOoOooO().size();
        }
    }

    /* renamed from: com.google.common.collect.OoOoƒOoOoतƒ$O0O0oŦO0O0oࢼŦ */
    public static class O0O0oO0O0o extends AbstractCollection {

        /* renamed from: oOOooşoOOooವş */
        public final Map f12483oOOoooOOoo;

        public O0O0oO0O0o(Map map) {
            this.f12483oOOoooOOoo = (Map) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            m11030oOooOoOooO().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return m11030oOooOoOooO().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m11030oOooOoOooO().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC5202OoOoOoOo.m11022O0oOOO0oOO(m11030oOooOoOooO().entrySet().iterator());
        }

        /* renamed from: oOooOęoOooOၑę */
        public final Map m11030oOooOoOooO() {
            return this.f12483oOOoooOOoo;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry entry : m11030oOooOoOooO().entrySet()) {
                    if (Objects.equals(obj, entry.getValue())) {
                        m11030oOooOoOooO().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSet = new HashSet();
                for (Map.Entry entry : m11030oOooOoOooO().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSet.add(entry.getKey());
                    }
                }
                return m11030oOooOoOooO().keySet().removeAll(hashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSet = new HashSet();
                for (Map.Entry entry : m11030oOooOoOooO().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSet.add(entry.getKey());
                    }
                }
                return m11030oOooOoOooO().keySet().retainAll(hashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m11030oOooOoOooO().size();
        }
    }

    /* renamed from: com.google.common.collect.OoOoƒOoOoतƒ$O0OOoŨO0OOoચŨ */
    public static abstract class O0OOoO0OOo extends AbstractMap {

        /* renamed from: O000oŠO000o͗Š */
        public transient Collection f12484O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public transient Set f12485oOOoooOOoo;

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set set = this.f12485oOOoooOOoo;
            if (set != null) {
                return set;
            }
            Set setMo11031oOooOoOooO = mo11031oOooOoOooO();
            this.f12485oOOoooOOoo = setMo11031oOooOoOooO;
            return setMo11031oOooOoOooO;
        }

        /* renamed from: oOooOęoOooOၑę */
        public abstract Set mo11031oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        public Collection m11032oOooooOooo() {
            return new O0O0oO0O0o(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            Collection collection = this.f12484O000oO000o;
            if (collection != null) {
                return collection;
            }
            Collection collectionM11032oOooooOooo = m11032oOooooOooo();
            this.f12484O000oO000o = collectionM11032oOooooOooo;
            return collectionM11032oOooooOooo;
        }
    }

    /* renamed from: com.google.common.collect.OoOoƒOoOoतƒ$oOOooşoOOooವş */
    public static abstract class oOOoooOOoo extends AbstractC5219o00Ooo00Oo.O000oO000o {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo11028oOooOoOooO().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object objM11018O0o00O0o00 = AbstractC5202OoOoOoOo.m11018O0o00O0o00(mo11028oOooOoOooO(), key);
                if (Objects.equals(objM11018O0o00O0o00, entry.getValue()) && (objM11018O0o00O0o00 != null || mo11028oOooOoOooO().containsKey(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo11028oOooOoOooO().isEmpty();
        }

        /* renamed from: oOooOęoOooOၑę */
        public abstract Map mo11028oOooOoOooO();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj) && (obj instanceof Map.Entry)) {
                return mo11028oOooOoOooO().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // com.google.common.collect.AbstractC5219o00Ooo00Oo.O000oO000o, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(collection));
            } catch (UnsupportedOperationException unused) {
                return AbstractC5219o00Ooo00Oo.m11087O0OooO0Ooo(this, collection.iterator());
            }
        }

        @Override // com.google.common.collect.AbstractC5219o00Ooo00Oo.O000oO000o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM11084O0O0oO0O0o = AbstractC5219o00Ooo00Oo.m11084O0O0oO0O0o(collection.size());
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetM11084O0O0oO0O0o.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo11028oOooOoOooO().keySet().retainAll(hashSetM11084O0O0oO0O0o);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo11028oOooOoOooO().size();
        }
    }

    /* renamed from: com.google.common.collect.OoOoƒOoOoतƒ$oOoOŞoOoO๓Ş */
    public static abstract class oOoOoOoO extends Enum implements com.google.common.base.O0O0oO0O0o {

        /* renamed from: oOOooşoOOooವş */
        public static final oOoOoOoO f12488oOOoooOOoo = new oOooOoOooO("KEY", 0);

        /* renamed from: O000oŠO000o͗Š */
        public static final oOoOoOoO f12486O000oO000o = new C5203oOooooOooo("VALUE", 1);

        /* renamed from: O00ooťO00ooӂť */
        public static final /* synthetic */ oOoOoOoO[] f12487O00ooO00oo = m11033oOooOoOooO();

        /* renamed from: com.google.common.collect.OoOoƒOoOoतƒ$oOoOŞoOoO๓Ş$oOooOęoOooOၑę */
        public enum oOooOoOooO extends oOoOoOoO {
            public oOooOoOooO(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.base.O0O0oO0O0o
            /* renamed from: oOoooĚoOoooюĚ */
            public Object apply(Map.Entry entry) {
                return entry.getKey();
            }
        }

        /* renamed from: com.google.common.collect.OoOoƒOoOoतƒ$oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ */
        public enum C5203oOooooOooo extends oOoOoOoO {
            public C5203oOooooOooo(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.base.O0O0oO0O0o
            /* renamed from: oOoooĚoOoooюĚ */
            public Object apply(Map.Entry entry) {
                return entry.getValue();
            }
        }

        public oOoOoOoO(String str, int i) {
            super(str, i);
        }

        /* renamed from: oOooOęoOooOၑę */
        public static /* synthetic */ oOoOoOoO[] m11033oOooOoOooO() {
            return new oOoOoOoO[]{f12488oOOoooOOoo, f12486O000oO000o};
        }

        public static oOoOoOoO valueOf(String str) {
            return (oOoOoOoO) Enum.valueOf(oOoOoOoO.class, str);
        }

        public static oOoOoOoO[] values() {
            return (oOoOoOoO[]) f12487O00ooO00oo.clone();
        }

        public /* synthetic */ oOoOoOoO(String str, int i, C5204oOooOoOooO c5204oOooOoOooO) {
            this(str, i);
        }
    }

    /* renamed from: com.google.common.collect.OoOoƒOoOoतƒ$oOooOęoOooOၑę */
    public class C5204oOooOoOooO extends AbstractC5223o00ooo00oo {
        public C5204oOooOoOooO(Iterator it) {
            super(it);
        }

        @Override // com.google.common.collect.AbstractC5223o00ooo00oo
        /* renamed from: oOoooĚoOoooюĚ */
        public Object mo11002oOooOoOooO(Map.Entry entry) {
            return entry.getKey();
        }
    }

    /* renamed from: com.google.common.collect.OoOoƒOoOoतƒ$oOoooĚoOoooюĚ */
    public class C5205oOooooOooo extends AbstractC5223o00ooo00oo {
        public C5205oOooooOooo(Iterator it) {
            super(it);
        }

        @Override // com.google.common.collect.AbstractC5223o00ooo00oo
        /* renamed from: oOoooĚoOoooюĚ */
        public Object mo11002oOooOoOooO(Map.Entry entry) {
            return entry.getValue();
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static Map.Entry m11012O000oO000o(Object obj, Object obj2) {
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    /* renamed from: O00ooťO00ooӂť */
    public static Iterator m11013O00ooO00oo(Iterator it) {
        return new C5204oOooOoOooO(it);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static IdentityHashMap m11014O0O0oO0O0o() {
        return new IdentityHashMap();
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static TreeMap m11015O0OOoO0OOo() {
        return new TreeMap();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static void m11016O0Oo0O0Oo0(Map map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: O0OooūO0Oooېū */
    public static boolean m11017O0OooO0Ooo(Map map, Object obj) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static Object m11018O0o00O0o00(Map map, Object obj) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static Object m11019O0o0OO0o0O(Map map, Object obj) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static String m11020O0o0oO0o0o(Map map) {
        StringBuilder sbM10766oOooooOooo = O0o00O0o00.m10766oOooooOooo(map.size());
        sbM10766oOooooOooo.append(AbstractJsonLexerKt.BEGIN_OBJ);
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z) {
                sbM10766oOooooOooo.append(", ");
            }
            sbM10766oOooooOooo.append(entry.getKey());
            sbM10766oOooooOooo.append('=');
            sbM10766oOooooOooo.append(entry.getValue());
            z = false;
        }
        sbM10766oOooooOooo.append(AbstractJsonLexerKt.END_OBJ);
        return sbM10766oOooooOooo.toString();
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static com.google.common.base.O0O0oO0O0o m11021O0oO0O0oO0() {
        return oOoOoOoO.f12486O000oO000o;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static Iterator m11022O0oOOO0oOO(Iterator it) {
        return new C5205oOooooOooo(it);
    }

    /* renamed from: oOOooşoOOooವş */
    public static boolean m11023oOOoooOOoo(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static boolean m11024oOoOoOoO(Map map, Object obj) {
        return AbstractC5194OoO0oOoO0o.m10978oOOoooOOoo(m11022O0oOOO0oOO(map.entrySet().iterator()), obj);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static int m11025oOooOoOooO(int i) {
        if (i < 3) {
            AbstractC5172O0OooO0Ooo.m10763oOooooOooo(i, "expectedSize");
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) Math.ceil(i / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static boolean m11026oOooooOooo(Map map, Object obj) {
        return AbstractC5194OoO0oOoO0o.m10978oOOoooOOoo(m11013O00ooO00oo(map.entrySet().iterator()), obj);
    }
}
