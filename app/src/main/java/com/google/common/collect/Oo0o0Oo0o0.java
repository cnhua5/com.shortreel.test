package com.google.common.collect;

import com.google.common.collect.AbstractC5217o00OOo00OO;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.google.common.collect.Oo0o0ƄOo0o0కƄ */
/* loaded from: classes5.dex */
public abstract class Oo0o0Oo0o0 extends O0OOoO0OOo implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final transient AbstractC5188Oo0OoOo0Oo f12452O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final transient int f12453O0Oo0O0Oo0;

    /* renamed from: com.google.common.collect.Oo0o0ƄOo0o0కƄ$O000oŠO000o͗Š */
    public static final class O000oO000o extends AbstractC5184OOoOOOoO {
        private static final long serialVersionUID = 0;

        /* renamed from: O000oŠO000o͗Š */
        public final transient Oo0o0Oo0o0 f12454O000oO000o;

        public O000oO000o(Oo0o0Oo0o0 oo0o0Oo0o0) {
            this.f12454O000oO000o = oo0o0Oo0o0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public AbstractC5226o0O0oo0O0o iterator() {
            return this.f12454O000oO000o.mo10752O0o0OO0o0O();
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f12454O000oO000o.mo10753oOOoooOOoo(obj);
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        /* renamed from: oOoooĚoOoooюĚ */
        public int mo10864oOooooOooo(Object[] objArr, int i) {
            AbstractC5226o0O0oo0O0o it = this.f12454O000oO000o.f12452O0OOoO0OOo.values().iterator();
            while (it.hasNext()) {
                i = ((AbstractC5184OOoOOOoO) it.next()).mo10864oOooooOooo(objArr, i);
            }
            return i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f12454O000oO000o.size();
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* renamed from: com.google.common.collect.Oo0o0ƄOo0o0కƄ$oOOooşoOOooವş */
    public static final class oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę */
        public static final AbstractC5217o00OOo00OO.C5218oOooooOooo f12455oOooOoOooO = AbstractC5217o00OOo00OO.m11078oOooOoOooO(Oo0o0Oo0o0.class, "map");

        /* renamed from: oOoooĚoOoooюĚ */
        public static final AbstractC5217o00OOo00OO.C5218oOooooOooo f12456oOooooOooo = AbstractC5217o00OOo00OO.m11078oOooOoOooO(Oo0o0Oo0o0.class, "size");
    }

    /* renamed from: com.google.common.collect.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş */
    public static final class oOoOoOoO extends AbstractC5184OOoOOOoO {
        private static final long serialVersionUID = 0;
        final Oo0o0Oo0o0 multimap;

        public oOoOoOoO(Oo0o0Oo0o0 oo0o0Oo0o0) {
            this.multimap = oo0o0Oo0o0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public AbstractC5226o0O0oo0O0o iterator() {
            return this.multimap.mo10749O0Oo0O0Oo0();
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.multimap.mo10754oOoOoOoO(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* renamed from: com.google.common.collect.Oo0o0ƄOo0o0కƄ$oOooOęoOooOၑę */
    public class C5190oOooOoOooO extends AbstractC5226o0O0oo0O0o {

        /* renamed from: O000oŠO000o͗Š */
        public Object f12457O000oO000o = null;

        /* renamed from: O00ooťO00ooӂť */
        public Iterator f12458O00ooO00oo = AbstractC5194OoO0oOoO0o.m10964O00ooO00oo();

        /* renamed from: oOOooşoOOooವş */
        public final Iterator f12460oOOoooOOoo;

        public C5190oOooOoOooO() {
            this.f12460oOOoooOOoo = Oo0o0Oo0o0.this.f12452O0OOoO0OOo.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12458O00ooO00oo.hasNext() || this.f12460oOOoooOOoo.hasNext();
        }

        @Override // java.util.Iterator
        /* renamed from: oOooOęoOooOၑę */
        public Map.Entry next() {
            if (!this.f12458O00ooO00oo.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f12460oOOoooOOoo.next();
                this.f12457O000oO000o = entry.getKey();
                this.f12458O00ooO00oo = ((AbstractC5184OOoOOOoO) entry.getValue()).iterator();
            }
            Object obj = this.f12457O000oO000o;
            Objects.requireNonNull(obj);
            return AbstractC5202OoOoOoOo.m11012O000oO000o(obj, this.f12458O00ooO00oo.next());
        }
    }

    /* renamed from: com.google.common.collect.Oo0o0ƄOo0o0కƄ$oOoooĚoOoooюĚ */
    public class C5191oOooooOooo extends AbstractC5226o0O0oo0O0o {

        /* renamed from: O000oŠO000o͗Š */
        public Iterator f12461O000oO000o = AbstractC5194OoO0oOoO0o.m10964O00ooO00oo();

        /* renamed from: oOOooşoOOooವş */
        public final Iterator f12463oOOoooOOoo;

        public C5191oOooooOooo() {
            this.f12463oOOoooOOoo = Oo0o0Oo0o0.this.f12452O0OOoO0OOo.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12461O000oO000o.hasNext() || this.f12463oOOoooOOoo.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f12461O000oO000o.hasNext()) {
                this.f12461O000oO000o = ((AbstractC5184OOoOOOoO) this.f12463oOOoooOOoo.next()).iterator();
            }
            return this.f12461O000oO000o.next();
        }
    }

    public Oo0o0Oo0o0(AbstractC5188Oo0OoOo0Oo abstractC5188Oo0OoOo0Oo, int i) {
        this.f12452O0OOoO0OOo = abstractC5188Oo0OoOo0Oo;
        this.f12453O0Oo0O0Oo0 = i;
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O000oŠO000o͗Š */
    public Map mo10745O000oO000o() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public Set mo10747O0O0oO0O0o() {
        throw new AssertionError("unreachable");
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public AbstractC5188Oo0OoOo0Oo mo10756oOooooOooo() {
        return this.f12452O0OOoO0OOo;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public boolean m10934O0oO0O0oO0(Object obj) {
        return this.f12452O0OOoO0OOo.containsKey(obj);
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public AbstractC5184OOoOOOoO mo10746O00ooO00oo() {
        return new oOoOoOoO(this);
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O0oOoųO0oOoৈų */
    public AbstractC5184OOoOOOoO mo10748O0OOoO0OOo() {
        return new O000oO000o(this);
    }

    @Override // com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public AbstractC5184OOoOOOoO mo10755oOooOoOooO() {
        return (AbstractC5184OOoOOOoO) super.mo10755oOooOoOooO();
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public AbstractC5192Oo0oOOo0oO m10938O0oooO0ooo() {
        return this.f12452O0OOoO0OOo.keySet();
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O0ooŵO0ooॷŵ */
    public AbstractC5226o0O0oo0O0o mo10749O0Oo0O0Oo0() {
        return new C5190oOooOoOooO();
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: OOOoźOOOoօź */
    public AbstractC5226o0O0oo0O0o mo10752O0o0OO0o0O() {
        return new C5191oOooooOooo();
    }

    @Override // com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    /* renamed from: OOo0ŻOOo0૭Ż */
    public AbstractC5184OOoOOOoO values() {
        return (AbstractC5184OOoOOOoO) super.values();
    }

    @Override // com.google.common.collect.OoOoOOoOoO
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.O00ooO00oo
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.O00ooO00oo
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: oOOooşoOOooವş */
    public boolean mo10753oOOoooOOoo(Object obj) {
        return obj != null && super.mo10753oOOoooOOoo(obj);
    }

    @Override // com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public /* bridge */ /* synthetic */ boolean mo10754oOoOoOoO(Object obj, Object obj2) {
        return super.mo10754oOoOoOoO(obj, obj2);
    }

    @Override // com.google.common.collect.OoOoOOoOoO
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.OoOoOOoOoO
    public int size() {
        return this.f12453O0Oo0O0Oo0;
    }

    @Override // com.google.common.collect.O00ooO00oo
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
