package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* renamed from: com.google.common.collect.O0o0OŮO0o0OࢎŮ */
/* loaded from: classes5.dex */
public class C5173O0o0OO0o0O extends AbstractMap implements Serializable {

    /* renamed from: O0o0oůO0o0oͻů */
    public static final Object f12402O0o0oO0o0o = new Object();

    /* renamed from: O000oŠO000o͗Š */
    public transient int[] f12403O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public transient Object[] f12404O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public transient Object[] f12405O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public transient int f12406O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public transient int f12407O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public transient Set f12408O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public transient Set f12409O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public transient Collection f12410O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş */
    public transient Object f12411oOOoooOOoo;

    /* renamed from: com.google.common.collect.O0o0OŮO0o0OࢎŮ$O00ooťO00ooӂť */
    public final class O00ooO00oo extends AbstractSet {
        public O00ooO00oo() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C5173O0o0OO0o0O.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C5173O0o0OO0o0O.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C5173O0o0OO0o0O.this.m10801Ooo00Ooo00();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map mapM10790Oo0OOOo0OO = C5173O0o0OO0o0O.this.m10790Oo0OOOo0OO();
            return mapM10790Oo0OOOo0OO != null ? mapM10790Oo0OOOo0OO.keySet().remove(obj) : C5173O0o0OO0o0O.this.m10804OooOoOooOo(obj) != C5173O0o0OO0o0O.f12402O0o0oO0o0o;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C5173O0o0OO0o0O.this.size();
        }

        public /* synthetic */ O00ooO00oo(C5173O0o0OO0o0O c5173O0o0OO0o0O, C5174oOooOoOooO c5174oOooOoOooO) {
            this();
        }
    }

    /* renamed from: com.google.common.collect.O0o0OŮO0o0OࢎŮ$O0O0oŦO0O0oࢼŦ */
    public final class O0O0oO0O0o extends com.google.common.collect.O000oO000o {

        /* renamed from: O000oŠO000o͗Š */
        public int f12417O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final Object f12419oOOoooOOoo;

        public O0O0oO0O0o(int i) {
            this.f12419oOOoooOOoo = C5173O0o0OO0o0O.this.m10799OoOooOoOoo(i);
            this.f12417O000oO000o = i;
        }

        @Override // com.google.common.collect.O000oO000o, java.util.Map.Entry
        public Object getKey() {
            return this.f12419oOOoooOOoo;
        }

        @Override // com.google.common.collect.O000oO000o, java.util.Map.Entry
        public Object getValue() {
            Map mapM10790Oo0OOOo0OO = C5173O0o0OO0o0O.this.m10790Oo0OOOo0OO();
            if (mapM10790Oo0OOOo0OO != null) {
                return AbstractC5209OooOoOooOo.m11043oOooOoOooO(mapM10790Oo0OOOo0OO.get(this.f12419oOOoooOOoo));
            }
            m10821oOooOoOooO();
            int i = this.f12417O000oO000o;
            return i == -1 ? AbstractC5209OooOoOooOo.m11044oOooooOooo() : C5173O0o0OO0o0O.this.m10815o00Ooo00Oo(i);
        }

        /* renamed from: oOooOęoOooOၑę */
        public final void m10821oOooOoOooO() {
            int i = this.f12417O000oO000o;
            if (i == -1 || i >= C5173O0o0OO0o0O.this.size() || !Objects.equals(this.f12419oOOoooOOoo, C5173O0o0OO0o0O.this.m10799OoOooOoOoo(this.f12417O000oO000o))) {
                this.f12417O000oO000o = C5173O0o0OO0o0O.this.m10797OoOO0OoOO0(this.f12419oOOoooOOoo);
            }
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Map mapM10790Oo0OOOo0OO = C5173O0o0OO0o0O.this.m10790Oo0OOOo0OO();
            if (mapM10790Oo0OOOo0OO != null) {
                return AbstractC5209OooOoOooOo.m11043oOooOoOooO(mapM10790Oo0OOOo0OO.put(this.f12419oOOoooOOoo, obj));
            }
            m10821oOooOoOooO();
            int i = this.f12417O000oO000o;
            if (i == -1) {
                C5173O0o0OO0o0O.this.put(this.f12419oOOoooOOoo, obj);
                return AbstractC5209OooOoOooOo.m11044oOooooOooo();
            }
            Object objM10815o00Ooo00Oo = C5173O0o0OO0o0O.this.m10815o00Ooo00Oo(i);
            C5173O0o0OO0o0O.this.m10814o00OOo00OO(this.f12417O000oO000o, obj);
            return objM10815o00Ooo00Oo;
        }
    }

    /* renamed from: com.google.common.collect.O0o0OŮO0o0OࢎŮ$O0OOoŨO0OOoચŨ */
    public final class O0OOoO0OOo extends AbstractCollection {
        public O0OOoO0OOo() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C5173O0o0OO0o0O.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C5173O0o0OO0o0O.this.m10817o00o0o00o0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C5173O0o0OO0o0O.this.size();
        }

        public /* synthetic */ O0OOoO0OOo(C5173O0o0OO0o0O c5173O0o0OO0o0O, C5174oOooOoOooO c5174oOooOoOooO) {
            this();
        }
    }

    /* renamed from: com.google.common.collect.O0o0OŮO0o0OࢎŮ$oOOooşoOOooವş */
    public final class oOOoooOOoo extends AbstractSet {
        public oOOoooOOoo() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C5173O0o0OO0o0O.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map mapM10790Oo0OOOo0OO = C5173O0o0OO0o0O.this.m10790Oo0OOOo0OO();
            if (mapM10790Oo0OOOo0OO != null) {
                return mapM10790Oo0OOOo0OO.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iM10797OoOO0OoOO0 = C5173O0o0OO0o0O.this.m10797OoOO0OoOO0(entry.getKey());
                if (iM10797OoOO0OoOO0 != -1 && Objects.equals(C5173O0o0OO0o0O.this.m10815o00Ooo00Oo(iM10797OoOO0OoOO0), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C5173O0o0OO0o0O.this.m10792Oo0o0Oo0o0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM10795OoO0oOoO0o;
            int iM10824O00ooO00oo;
            Map mapM10790Oo0OOOo0OO = C5173O0o0OO0o0O.this.m10790Oo0OOOo0OO();
            if (mapM10790Oo0OOOo0OO != null) {
                return mapM10790Oo0OOOo0OO.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (C5173O0o0OO0o0O.this.m10803Ooo0oOoo0o() || (iM10824O00ooO00oo = AbstractC5176O0o0oO0o0o.m10824O00ooO00oo(entry.getKey(), entry.getValue(), (iM10795OoO0oOoO0o = C5173O0o0OO0o0O.this.m10795OoO0oOoO0o()), C5173O0o0OO0o0O.this.m10807OooooOoooo(), C5173O0o0OO0o0O.this.m10805Oooo0Oooo0(), C5173O0o0OO0o0O.this.m10808OoooOooo(), C5173O0o0OO0o0O.this.m10806OoooOOoooO())) == -1) {
                return false;
            }
            C5173O0o0OO0o0O.this.m10802Ooo0OOoo0O(iM10824O00ooO00oo, iM10795OoO0oOoO0o);
            C5173O0o0OO0o0O.m10769O0O0oO0O0o(C5173O0o0OO0o0O.this);
            C5173O0o0OO0o0O.this.m10794OoO0OOoO0O();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C5173O0o0OO0o0O.this.size();
        }

        public /* synthetic */ oOOoooOOoo(C5173O0o0OO0o0O c5173O0o0OO0o0O, C5174oOooOoOooO c5174oOooOoOooO) {
            this();
        }
    }

    /* renamed from: com.google.common.collect.O0o0OŮO0o0OࢎŮ$oOoOŞoOoO๓Ş */
    public class oOoOoOoO extends O000oO000o {
        public oOoOoOoO() {
            super(C5173O0o0OO0o0O.this, null);
        }

        @Override // com.google.common.collect.C5173O0o0OO0o0O.O000oO000o
        /* renamed from: oOoooĚoOoooюĚ */
        public Object mo10820oOooooOooo(int i) {
            return C5173O0o0OO0o0O.this.m10815o00Ooo00Oo(i);
        }
    }

    /* renamed from: com.google.common.collect.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę */
    public class C5174oOooOoOooO extends O000oO000o {
        public C5174oOooOoOooO() {
            super(C5173O0o0OO0o0O.this, null);
        }

        @Override // com.google.common.collect.C5173O0o0OO0o0O.O000oO000o
        /* renamed from: oOoooĚoOoooюĚ */
        public Object mo10820oOooooOooo(int i) {
            return C5173O0o0OO0o0O.this.m10799OoOooOoOoo(i);
        }
    }

    /* renamed from: com.google.common.collect.O0o0OŮO0o0OࢎŮ$oOoooĚoOoooюĚ */
    public class C5175oOooooOooo extends O000oO000o {
        public C5175oOooooOooo() {
            super(C5173O0o0OO0o0O.this, null);
        }

        @Override // com.google.common.collect.C5173O0o0OO0o0O.O000oO000o
        /* renamed from: oOOooşoOOooವş */
        public Map.Entry mo10820oOooooOooo(int i) {
            return C5173O0o0OO0o0O.this.new O0O0oO0O0o(i);
        }
    }

    public C5173O0o0OO0o0O() {
        m10800OoOoOoOo(3);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static /* synthetic */ int m10769O0O0oO0O0o(C5173O0o0OO0o0O c5173O0o0OO0o0O) {
        int i = c5173O0o0OO0o0O.f12407O0Oo0O0Oo0;
        c5173O0o0OO0o0O.f12407O0Oo0O0Oo0 = i - 1;
        return i;
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static C5173O0o0OO0o0O m10776O0ooO0oo() {
        return new C5173O0o0OO0o0O();
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static C5173O0o0OO0o0O m10777Oo00oOo00o(int i) {
        return new C5173O0o0OO0o0O(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid size: " + i);
        }
        m10800OoOoOoOo(i);
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator itM10792Oo0o0Oo0o0 = m10792Oo0o0Oo0o0();
        while (itM10792Oo0o0Oo0o0.hasNext()) {
            Map.Entry entry = (Map.Entry) itM10792Oo0o0Oo0o0.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public void m10782O0oO0O0oO0(int i) {
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public int m10783O0oOOO0oOO(int i, int i2) {
        return i - 1;
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public int m10784O0oOoO0oOo() {
        AbstractC5159O0oOOO0oOO.m10697O0oOoO0oOo(m10803Ooo0oOoo0o(), "Arrays already allocated");
        int i = this.f12406O0OOoO0OOo;
        int iM10828O0OooO0Ooo = AbstractC5176O0o0oO0o0o.m10828O0OooO0Ooo(i);
        this.f12411oOOoooOOoo = AbstractC5176O0o0oO0o0o.m10831oOooOoOooO(iM10828O0OooO0Ooo);
        m10813o00O0o00O0(iM10828O0OooO0Ooo - 1);
        this.f12403O000oO000o = new int[i];
        this.f12404O00ooO00oo = new Object[i];
        this.f12405O0O0oO0O0o = new Object[i];
        return i;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public Map m10785O0oo0O0oo0() {
        Map mapM10787OOOoOOOo = m10787OOOoOOOo(m10795OoO0oOoO0o() + 1);
        int iM10793Oo0oOOo0oO = m10793Oo0oOOo0oO();
        while (iM10793Oo0oOOo0oO >= 0) {
            mapM10787OOOoOOOo.put(m10799OoOooOoOoo(iM10793Oo0oOOo0oO), m10815o00Ooo00Oo(iM10793Oo0oOOo0oO));
            iM10793Oo0oOOo0oO = m10796OoO0OoO0(iM10793Oo0oOOo0oO);
        }
        this.f12411oOOoooOOoo = mapM10787OOOoOOOo;
        this.f12403O000oO000o = null;
        this.f12404O00ooO00oo = null;
        this.f12405O0O0oO0O0o = null;
        m10794OoO0OOoO0O();
        return mapM10787OOOoOOOo;
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public Set m10786O0oooO0ooo() {
        return new oOOoooOOoo(this, null);
    }

    /* renamed from: OOOoźOOOoօź */
    public Map m10787OOOoOOOo(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public Set m10788OOo0OOo0() {
        return new O00ooO00oo(this, null);
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public Collection m10789OOoOOOoO() {
        return new O0OOoO0OOo(this, null);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public Map m10790Oo0OOOo0OO() {
        Object obj = this.f12411oOOoooOOoo;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public final int m10791Oo0OoOo0Oo(int i) {
        return m10805Oooo0Oooo0()[i];
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public Iterator m10792Oo0o0Oo0o0() {
        Map mapM10790Oo0OOOo0OO = m10790Oo0OOOo0OO();
        return mapM10790Oo0OOOo0OO != null ? mapM10790Oo0OOOo0OO.entrySet().iterator() : new C5175oOooooOooo();
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public int m10793Oo0oOOo0oO() {
        return isEmpty() ? -1 : 0;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public void m10794OoO0OOoO0O() {
        this.f12406O0OOoO0OOo += 32;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public final int m10795OoO0oOoO0o() {
        return (1 << (this.f12406O0OOoO0OOo & 31)) - 1;
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public int m10796OoO0OoO0(int i) {
        int i2 = i + 1;
        if (i2 < this.f12407O0Oo0O0Oo0) {
            return i2;
        }
        return -1;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public final int m10797OoOO0OoOO0(Object obj) {
        if (m10803Ooo0oOoo0o()) {
            return -1;
        }
        int iM10855oOoOoOoO = OOo0OOo0.m10855oOoOoOoO(obj);
        int iM10795OoO0oOoO0o = m10795OoO0oOoO0o();
        int iM10826O0OOoO0OOo = AbstractC5176O0o0oO0o0o.m10826O0OOoO0OOo(m10807OooooOoooo(), iM10855oOoOoOoO & iM10795OoO0oOoO0o);
        if (iM10826O0OOoO0OOo == 0) {
            return -1;
        }
        int iM10832oOooooOooo = AbstractC5176O0o0oO0o0o.m10832oOooooOooo(iM10855oOoOoOoO, iM10795OoO0oOoO0o);
        do {
            int i = iM10826O0OOoO0OOo - 1;
            int iM10791Oo0OoOo0Oo = m10791Oo0OoOo0Oo(i);
            if (AbstractC5176O0o0oO0o0o.m10832oOooooOooo(iM10791Oo0OoOo0Oo, iM10795OoO0oOoO0o) == iM10832oOooooOooo && Objects.equals(obj, m10799OoOooOoOoo(i))) {
                return i;
            }
            iM10826O0OOoO0OOo = AbstractC5176O0o0oO0o0o.m10830oOoOoOoO(iM10791Oo0OoOo0Oo, iM10795OoO0oOoO0o);
        } while (iM10826O0OOoO0OOo != 0);
        return -1;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public void m10798OoOoOOoOoO(int i, Object obj, Object obj2, int i2, int i3) {
        m10811o000oo000o(i, AbstractC5176O0o0oO0o0o.m10829oOOoooOOoo(i2, 0, i3));
        m10816o00Oo00O(i, obj);
        m10814o00OOo00OO(i, obj2);
    }

    /* renamed from: OoOooƔOoOooғƔ */
    public final Object m10799OoOooOoOoo(int i) {
        return m10808OoooOooo()[i];
    }

    /* renamed from: OoOoƒOoOoतƒ */
    public void m10800OoOoOoOo(int i) {
        AbstractC5159O0oOOO0oOO.m10686O000oO000o(i >= 0, "Expected size must be >= 0");
        this.f12406O0OOoO0OOo = com.google.common.primitives.O00ooO00oo.m11170O0O0oO0O0o(i, 1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    }

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public Iterator m10801Ooo00Ooo00() {
        Map mapM10790Oo0OOOo0OO = m10790Oo0OOOo0OO();
        return mapM10790Oo0OOOo0OO != null ? mapM10790Oo0OOOo0OO.keySet().iterator() : new C5174oOooOoOooO();
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public void m10802Ooo0OOoo0O(int i, int i2) {
        Object objM10807OooooOoooo = m10807OooooOoooo();
        int[] iArrM10805Oooo0Oooo0 = m10805Oooo0Oooo0();
        Object[] objArrM10808OoooOooo = m10808OoooOooo();
        Object[] objArrM10806OoooOOoooO = m10806OoooOOoooO();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrM10808OoooOooo[i] = null;
            objArrM10806OoooOOoooO[i] = null;
            iArrM10805Oooo0Oooo0[i] = 0;
            return;
        }
        Object obj = objArrM10808OoooOooo[i3];
        objArrM10808OoooOooo[i] = obj;
        objArrM10806OoooOOoooO[i] = objArrM10806OoooOOoooO[i3];
        objArrM10808OoooOooo[i3] = null;
        objArrM10806OoooOOoooO[i3] = null;
        iArrM10805Oooo0Oooo0[i] = iArrM10805Oooo0Oooo0[i3];
        iArrM10805Oooo0Oooo0[i3] = 0;
        int iM10855oOoOoOoO = OOo0OOo0.m10855oOoOoOoO(obj) & i2;
        int iM10826O0OOoO0OOo = AbstractC5176O0o0oO0o0o.m10826O0OOoO0OOo(objM10807OooooOoooo, iM10855oOoOoOoO);
        if (iM10826O0OOoO0OOo == size) {
            AbstractC5176O0o0oO0o0o.m10827O0Oo0O0Oo0(objM10807OooooOoooo, iM10855oOoOoOoO, i + 1);
            return;
        }
        while (true) {
            int i4 = iM10826O0OOoO0OOo - 1;
            int i5 = iArrM10805Oooo0Oooo0[i4];
            int iM10830oOoOoOoO = AbstractC5176O0o0oO0o0o.m10830oOoOoOoO(i5, i2);
            if (iM10830oOoOoOoO == size) {
                iArrM10805Oooo0Oooo0[i4] = AbstractC5176O0o0oO0o0o.m10829oOOoooOOoo(i5, i + 1, i2);
                return;
            }
            iM10826O0OOoO0OOo = iM10830oOoOoOoO;
        }
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public boolean m10803Ooo0oOoo0o() {
        return this.f12411oOOoooOOoo == null;
    }

    /* renamed from: OooOoƛOooOo߰ƛ */
    public final Object m10804OooOoOooOo(Object obj) {
        if (m10803Ooo0oOoo0o()) {
            return f12402O0o0oO0o0o;
        }
        int iM10795OoO0oOoO0o = m10795OoO0oOoO0o();
        int iM10824O00ooO00oo = AbstractC5176O0o0oO0o0o.m10824O00ooO00oo(obj, null, iM10795OoO0oOoO0o, m10807OooooOoooo(), m10805Oooo0Oooo0(), m10808OoooOooo(), null);
        if (iM10824O00ooO00oo == -1) {
            return f12402O0o0oO0o0o;
        }
        Object objM10815o00Ooo00Oo = m10815o00Ooo00Oo(iM10824O00ooO00oo);
        m10802Ooo0OOoo0O(iM10824O00ooO00oo, iM10795OoO0oOoO0o);
        this.f12407O0Oo0O0Oo0--;
        m10794OoO0OOoO0O();
        return objM10815o00Ooo00Oo;
    }

    /* renamed from: Oooo0ƜOooo0भƜ */
    public final int[] m10805Oooo0Oooo0() {
        int[] iArr = this.f12403O000oO000o;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* renamed from: OoooOƟOoooOˡƟ */
    public final Object[] m10806OoooOOoooO() {
        Object[] objArr = this.f12405O0O0oO0O0o;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* renamed from: OooooƞOooooלƞ */
    public final Object m10807OooooOoooo() {
        Object obj = this.f12411oOOoooOOoo;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* renamed from: OoooƝOoooैƝ */
    public final Object[] m10808OoooOooo() {
        Object[] objArr = this.f12404O00ooO00oo;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (m10803Ooo0oOoo0o()) {
            return;
        }
        m10794OoO0OOoO0O();
        Map mapM10790Oo0OOOo0OO = m10790Oo0OOOo0OO();
        if (mapM10790Oo0OOOo0OO != null) {
            this.f12406O0OOoO0OOo = com.google.common.primitives.O00ooO00oo.m11170O0O0oO0O0o(size(), 3, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
            mapM10790Oo0OOOo0OO.clear();
            this.f12411oOOoooOOoo = null;
            this.f12407O0Oo0O0Oo0 = 0;
            return;
        }
        Arrays.fill(m10808OoooOooo(), 0, this.f12407O0Oo0O0Oo0, (Object) null);
        Arrays.fill(m10806OoooOOoooO(), 0, this.f12407O0Oo0O0Oo0, (Object) null);
        AbstractC5176O0o0oO0o0o.m10825O0O0oO0O0o(m10807OooooOoooo());
        Arrays.fill(m10805Oooo0Oooo0(), 0, this.f12407O0Oo0O0Oo0, 0);
        this.f12407O0Oo0O0Oo0 = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map mapM10790Oo0OOOo0OO = m10790Oo0OOOo0OO();
        return mapM10790Oo0OOOo0OO != null ? mapM10790Oo0OOOo0OO.containsKey(obj) : m10797OoOO0OoOO0(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map mapM10790Oo0OOOo0OO = m10790Oo0OOOo0OO();
        if (mapM10790Oo0OOOo0OO != null) {
            return mapM10790Oo0OOOo0OO.containsValue(obj);
        }
        for (int i = 0; i < this.f12407O0Oo0O0Oo0; i++) {
            if (Objects.equals(obj, m10815o00Ooo00Oo(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f12409O0o00O0o00;
        if (set != null) {
            return set;
        }
        Set setM10786O0oooO0ooo = m10786O0oooO0ooo();
        this.f12409O0o00O0o00 = setM10786O0oooO0ooo;
        return setM10786O0oooO0ooo;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Map mapM10790Oo0OOOo0OO = m10790Oo0OOOo0OO();
        if (mapM10790Oo0OOOo0OO != null) {
            return mapM10790Oo0OOOo0OO.get(obj);
        }
        int iM10797OoOO0OoOO0 = m10797OoOO0OoOO0(obj);
        if (iM10797OoOO0OoOO0 == -1) {
            return null;
        }
        m10782O0oO0O0oO0(iM10797OoOO0OoOO0);
        return m10815o00Ooo00Oo(iM10797OoOO0OoOO0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f12408O0OooO0Ooo;
        if (set != null) {
            return set;
        }
        Set setM10788OOo0OOo0 = m10788OOo0OOo0();
        this.f12408O0OooO0Ooo = setM10788OOo0OOo0;
        return setM10788OOo0OOo0;
    }

    /* renamed from: o0000Ơo0000ୋƠ */
    public void m10809o0000o0000(int i) {
        this.f12403O000oO000o = Arrays.copyOf(m10805Oooo0Oooo0(), i);
        this.f12404O00ooO00oo = Arrays.copyOf(m10808OoooOooo(), i);
        this.f12405O0O0oO0O0o = Arrays.copyOf(m10806OoooOOoooO(), i);
    }

    /* renamed from: o000OƢo000OཱƢ */
    public final int m10810o000Oo000O(int i, int i2, int i3, int i4) {
        Object objM10831oOooOoOooO = AbstractC5176O0o0oO0o0o.m10831oOooOoOooO(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            AbstractC5176O0o0oO0o0o.m10827O0Oo0O0Oo0(objM10831oOooOoOooO, i3 & i5, i4 + 1);
        }
        Object objM10807OooooOoooo = m10807OooooOoooo();
        int[] iArrM10805Oooo0Oooo0 = m10805Oooo0Oooo0();
        for (int i6 = 0; i6 <= i; i6++) {
            int iM10826O0OOoO0OOo = AbstractC5176O0o0oO0o0o.m10826O0OOoO0OOo(objM10807OooooOoooo, i6);
            while (iM10826O0OOoO0OOo != 0) {
                int i7 = iM10826O0OOoO0OOo - 1;
                int i8 = iArrM10805Oooo0Oooo0[i7];
                int iM10832oOooooOooo = AbstractC5176O0o0oO0o0o.m10832oOooooOooo(i8, i) | i6;
                int i9 = iM10832oOooooOooo & i5;
                int iM10826O0OOoO0OOo2 = AbstractC5176O0o0oO0o0o.m10826O0OOoO0OOo(objM10831oOooOoOooO, i9);
                AbstractC5176O0o0oO0o0o.m10827O0Oo0O0Oo0(objM10831oOooOoOooO, i9, iM10826O0OOoO0OOo);
                iArrM10805Oooo0Oooo0[i7] = AbstractC5176O0o0oO0o0o.m10829oOOoooOOoo(iM10832oOooooOooo, iM10826O0OOoO0OOo2, i5);
                iM10826O0OOoO0OOo = AbstractC5176O0o0oO0o0o.m10830oOoOoOoO(i8, i);
            }
        }
        this.f12411oOOoooOOoo = objM10831oOooOoOooO;
        m10813o00O0o00O0(i5);
        return i5;
    }

    /* renamed from: o000oƣo000o০ƣ */
    public final void m10811o000oo000o(int i, int i2) {
        m10805Oooo0Oooo0()[i] = i2;
    }

    /* renamed from: o000ơo000ࠦơ */
    public final void m10812o000o000(int i) {
        int iMin;
        int length = m10805Oooo0Oooo0().length;
        if (i <= length || (iMin = Math.min(LockFreeTaskQueueCore.MAX_CAPACITY_MASK, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        m10809o0000o0000(iMin);
    }

    /* renamed from: o00O0ƥo00O0υƥ */
    public final void m10813o00O0o00O0(int i) {
        this.f12406O0OOoO0OOo = AbstractC5176O0o0oO0o0o.m10829oOOoooOOoo(this.f12406O0OOoO0OOo, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    /* renamed from: o00OOƧo00OOਹƧ */
    public final void m10814o00OOo00OO(int i, Object obj) {
        m10806OoooOOoooO()[i] = obj;
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ */
    public final Object m10815o00Ooo00Oo(int i) {
        return m10806OoooOOoooO()[i];
    }

    /* renamed from: o00OƦo00O॔Ʀ */
    public final void m10816o00Oo00O(int i, Object obj) {
        m10808OoooOooo()[i] = obj;
    }

    /* renamed from: o00o0Ʃo00o0శƩ */
    public Iterator m10817o00o0o00o0() {
        Map mapM10790Oo0OOOo0OO = m10790Oo0OOOo0OO();
        return mapM10790Oo0OOOo0OO != null ? mapM10790Oo0OOOo0OO.values().iterator() : new oOoOoOoO();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (m10803Ooo0oOoo0o()) {
            m10784O0oOoO0oOo();
        }
        Map mapM10790Oo0OOOo0OO = m10790Oo0OOOo0OO();
        if (mapM10790Oo0OOOo0OO != null) {
            return mapM10790Oo0OOOo0OO.put(obj, obj2);
        }
        int[] iArrM10805Oooo0Oooo0 = m10805Oooo0Oooo0();
        Object[] objArrM10808OoooOooo = m10808OoooOooo();
        Object[] objArrM10806OoooOOoooO = m10806OoooOOoooO();
        int i = this.f12407O0Oo0O0Oo0;
        int i2 = i + 1;
        int iM10855oOoOoOoO = OOo0OOo0.m10855oOoOoOoO(obj);
        int iM10795OoO0oOoO0o = m10795OoO0oOoO0o();
        int i3 = iM10855oOoOoOoO & iM10795OoO0oOoO0o;
        int iM10826O0OOoO0OOo = AbstractC5176O0o0oO0o0o.m10826O0OOoO0OOo(m10807OooooOoooo(), i3);
        if (iM10826O0OOoO0OOo != 0) {
            int iM10832oOooooOooo = AbstractC5176O0o0oO0o0o.m10832oOooooOooo(iM10855oOoOoOoO, iM10795OoO0oOoO0o);
            int i4 = 0;
            while (true) {
                int i5 = iM10826O0OOoO0OOo - 1;
                int i6 = iArrM10805Oooo0Oooo0[i5];
                if (AbstractC5176O0o0oO0o0o.m10832oOooooOooo(i6, iM10795OoO0oOoO0o) == iM10832oOooooOooo && Objects.equals(obj, objArrM10808OoooOooo[i5])) {
                    Object obj3 = objArrM10806OoooOOoooO[i5];
                    objArrM10806OoooOOoooO[i5] = obj2;
                    m10782O0oO0O0oO0(i5);
                    return obj3;
                }
                int iM10830oOoOoOoO = AbstractC5176O0o0oO0o0o.m10830oOoOoOoO(i6, iM10795OoO0oOoO0o);
                i4++;
                if (iM10830oOoOoOoO != 0) {
                    obj = obj;
                    obj2 = obj2;
                    iM10826O0OOoO0OOo = iM10830oOoOoOoO;
                } else {
                    if (i4 >= 9) {
                        return m10785O0oo0O0oo0().put(obj, obj2);
                    }
                    if (i2 > iM10795OoO0oOoO0o) {
                        iM10795OoO0oOoO0o = m10810o000Oo000O(iM10795OoO0oOoO0o, AbstractC5176O0o0oO0o0o.m10823O000oO000o(iM10795OoO0oOoO0o), iM10855oOoOoOoO, i);
                    } else {
                        iArrM10805Oooo0Oooo0[i5] = AbstractC5176O0o0oO0o0o.m10829oOOoooOOoo(i6, i2, iM10795OoO0oOoO0o);
                    }
                }
            }
        } else if (i2 > iM10795OoO0oOoO0o) {
            iM10795OoO0oOoO0o = m10810o000Oo000O(iM10795OoO0oOoO0o, AbstractC5176O0o0oO0o0o.m10823O000oO000o(iM10795OoO0oOoO0o), iM10855oOoOoOoO, i);
        } else {
            AbstractC5176O0o0oO0o0o.m10827O0Oo0O0Oo0(m10807OooooOoooo(), i3, i2);
        }
        int i7 = iM10795OoO0oOoO0o;
        m10812o000o000(i2);
        m10798OoOoOOoOoO(i, obj, obj2, iM10855oOoOoOoO, i7);
        this.f12407O0Oo0O0Oo0 = i2;
        m10794OoO0OOoO0O();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Map mapM10790Oo0OOOo0OO = m10790Oo0OOOo0OO();
        if (mapM10790Oo0OOOo0OO != null) {
            return mapM10790Oo0OOOo0OO.remove(obj);
        }
        Object objM10804OooOoOooOo = m10804OooOoOooOo(obj);
        if (objM10804OooOoOooOo == f12402O0o0oO0o0o) {
            return null;
        }
        return objM10804OooOoOooOo;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map mapM10790Oo0OOOo0OO = m10790Oo0OOOo0OO();
        return mapM10790Oo0OOOo0OO != null ? mapM10790Oo0OOOo0OO.size() : this.f12407O0Oo0O0Oo0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f12410O0o0OO0o0O;
        if (collection != null) {
            return collection;
        }
        Collection collectionM10789OOoOOOoO = m10789OOoOOOoO();
        this.f12410O0o0OO0o0O = collectionM10789OOoOOOoO;
        return collectionM10789OOoOOOoO;
    }

    public C5173O0o0OO0o0O(int i) {
        m10800OoOoOoOo(i);
    }

    /* renamed from: com.google.common.collect.O0o0OŮO0o0OࢎŮ$O000oŠO000o͗Š */
    public abstract class O000oO000o implements Iterator {

        /* renamed from: O000oŠO000o͗Š */
        public int f12412O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public int f12413O00ooO00oo;

        /* renamed from: oOOooşoOOooವş */
        public int f12415oOOoooOOoo;

        public O000oO000o() {
            this.f12415oOOoooOOoo = C5173O0o0OO0o0O.this.f12406O0OOoO0OOo;
            this.f12412O000oO000o = C5173O0o0OO0o0O.this.m10793Oo0oOOo0oO();
            this.f12413O00ooO00oo = -1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12412O000oO000o >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            m10819oOooOoOooO();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i = this.f12412O000oO000o;
            this.f12413O00ooO00oo = i;
            Object objMo10820oOooooOooo = mo10820oOooooOooo(i);
            this.f12412O000oO000o = C5173O0o0OO0o0O.this.m10796OoO0OoO0(this.f12412O000oO000o);
            return objMo10820oOooooOooo;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public void m10818oOoOoOoO() {
            this.f12415oOOoooOOoo += 32;
        }

        /* renamed from: oOooOęoOooOၑę */
        public final void m10819oOooOoOooO() {
            if (C5173O0o0OO0o0O.this.f12406O0OOoO0OOo != this.f12415oOOoooOOoo) {
                throw new ConcurrentModificationException();
            }
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public abstract Object mo10820oOooooOooo(int i);

        @Override // java.util.Iterator
        public void remove() {
            m10819oOooOoOooO();
            AbstractC5172O0OooO0Ooo.m10761oOoOoOoO(this.f12413O00ooO00oo >= 0);
            m10818oOoOoOoO();
            C5173O0o0OO0o0O c5173O0o0OO0o0O = C5173O0o0OO0o0O.this;
            c5173O0o0OO0o0O.remove(c5173O0o0OO0o0O.m10799OoOooOoOoo(this.f12413O00ooO00oo));
            this.f12412O000oO000o = C5173O0o0OO0o0O.this.m10783O0oOOO0oOO(this.f12412O000oO000o, this.f12413O00ooO00oo);
            this.f12413O00ooO00oo = -1;
        }

        public /* synthetic */ O000oO000o(C5173O0o0OO0o0O c5173O0o0OO0o0O, C5174oOooOoOooO c5174oOooOoOooO) {
            this();
        }
    }
}
