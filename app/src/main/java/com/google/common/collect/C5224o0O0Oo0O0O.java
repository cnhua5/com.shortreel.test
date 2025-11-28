package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.collect.AbstractC5202OoOoOoOo;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;

/* renamed from: com.google.common.collect.o0O0OƱo0O0OĦƱ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5224o0O0Oo0O0O implements o0000o0000 {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final o0000o0000 f12532oOooooOooo = new oOooOoOooO();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final NavigableMap f12533oOooOoOooO = AbstractC5202OoOoOoOo.m11015O0OOoO0OOo();

    /* renamed from: com.google.common.collect.o0O0OƱo0O0OĦƱ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends AbstractMap.SimpleImmutableEntry {
        public oOoOoOoO(AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo0, AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo02, Object obj) {
            this(C5211OoooOOoooO.m11049O00ooO00oo(abstractC5181O0oo0O0oo0, abstractC5181O0oo0O0oo02), obj);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public AbstractC5181O0oo0O0oo0 m11106oOoOoOoO() {
            return ((C5211OoooOOoooO) getKey()).upperBound;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean m11107oOooOoOooO(Comparable comparable) {
            return ((C5211OoooOOoooO) getKey()).m11054O000oO000o(comparable);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC5181O0oo0O0oo0 m11108oOooooOooo() {
            return ((C5211OoooOOoooO) getKey()).lowerBound;
        }

        public oOoOoOoO(C5211OoooOOoooO c5211OoooOOoooO, Object obj) {
            super(c5211OoooOOoooO, obj);
        }
    }

    /* renamed from: com.google.common.collect.o0O0OƱo0O0OĦƱ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements o0000o0000 {
        @Override // com.google.common.collect.o0000o0000
        /* renamed from: oOooOęoOooOၑę */
        public Map mo11066oOooOoOooO() {
            return Collections.EMPTY_MAP;
        }
    }

    /* renamed from: com.google.common.collect.o0O0OƱo0O0OĦƱ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public final class C5225oOooooOooo extends AbstractC5202OoOoOoOo.O000oO000o {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Iterable f12535oOOoooOOoo;

        public C5225oOooooOooo(Iterable iterable) {
            this.f12535oOOoooOOoo = iterable;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            if (!(obj instanceof C5211OoooOOoooO)) {
                return null;
            }
            C5211OoooOOoooO c5211OoooOOoooO = (C5211OoooOOoooO) obj;
            oOoOoOoO oooooooo = (oOoOoOoO) C5224o0O0Oo0O0O.this.f12533oOooOoOooO.get(c5211OoooOOoooO.lowerBound);
            if (oooooooo == null || !((C5211OoooOOoooO) oooooooo.getKey()).equals(c5211OoooOOoooO)) {
                return null;
            }
            return oooooooo.getValue();
        }

        @Override // com.google.common.collect.AbstractC5202OoOoOoOo.O000oO000o
        /* renamed from: oOooOęoOooOၑę */
        public Iterator mo11027oOooOoOooO() {
            return this.f12535oOOoooOOoo.iterator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return C5224o0O0Oo0O0O.this.f12533oOooOoOooO.size();
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static C5224o0O0Oo0O0O m11098oOoOoOoO() {
        return new C5224o0O0Oo0O0O();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Map.Entry m11100O000oO000o(Comparable comparable) {
        Map.Entry entryFloorEntry = this.f12533oOooOoOooO.floorEntry(AbstractC5181O0oo0O0oo0.m10844oOoOoOoO(comparable));
        if (entryFloorEntry == null || !((oOoOoOoO) entryFloorEntry.getValue()).m11107oOooOoOooO(comparable)) {
            return null;
        }
        return (Map.Entry) entryFloorEntry.getValue();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m11101O00ooO00oo(C5211OoooOOoooO c5211OoooOOoooO, Object obj) {
        if (c5211OoooOOoooO.m11056O0OOoO0OOo()) {
            return;
        }
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(obj);
        m11104O0Oo0O0Oo0(c5211OoooOOoooO);
        this.f12533oOooOoOooO.put(c5211OoooOOoooO.lowerBound, new oOoOoOoO(c5211OoooOOoooO, obj));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m11102O0O0oO0O0o(o0000o0000 o0000o0000Var) {
        for (Map.Entry entry : o0000o0000Var.mo11066oOooOoOooO().entrySet()) {
            m11101O00ooO00oo((C5211OoooOOoooO) entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m11103O0OOoO0OOo(AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo0, AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo02, Object obj) {
        this.f12533oOooOoOooO.put(abstractC5181O0oo0O0oo0, new oOoOoOoO(abstractC5181O0oo0O0oo0, abstractC5181O0oo0O0oo02, obj));
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m11104O0Oo0O0Oo0(C5211OoooOOoooO c5211OoooOOoooO) {
        if (c5211OoooOOoooO.m11056O0OOoO0OOo()) {
            return;
        }
        Map.Entry entryLowerEntry = this.f12533oOooOoOooO.lowerEntry(c5211OoooOOoooO.lowerBound);
        if (entryLowerEntry != null) {
            oOoOoOoO oooooooo = (oOoOoOoO) entryLowerEntry.getValue();
            if (oooooooo.m11106oOoOoOoO().compareTo(c5211OoooOOoooO.lowerBound) > 0) {
                if (oooooooo.m11106oOoOoOoO().compareTo(c5211OoooOOoooO.upperBound) > 0) {
                    m11103O0OOoO0OOo(c5211OoooOOoooO.upperBound, oooooooo.m11106oOoOoOoO(), ((oOoOoOoO) entryLowerEntry.getValue()).getValue());
                }
                m11103O0OOoO0OOo(oooooooo.m11108oOooooOooo(), c5211OoooOOoooO.lowerBound, ((oOoOoOoO) entryLowerEntry.getValue()).getValue());
            }
        }
        Map.Entry entryLowerEntry2 = this.f12533oOooOoOooO.lowerEntry(c5211OoooOOoooO.upperBound);
        if (entryLowerEntry2 != null) {
            oOoOoOoO oooooooo2 = (oOoOoOoO) entryLowerEntry2.getValue();
            if (oooooooo2.m11106oOoOoOoO().compareTo(c5211OoooOOoooO.upperBound) > 0) {
                m11103O0OOoO0OOo(c5211OoooOOoooO.upperBound, oooooooo2.m11106oOoOoOoO(), ((oOoOoOoO) entryLowerEntry2.getValue()).getValue());
            }
        }
        this.f12533oOooOoOooO.subMap(c5211OoooOOoooO.lowerBound, c5211OoooOOoooO.upperBound).clear();
    }

    public boolean equals(Object obj) {
        if (obj instanceof o0000o0000) {
            return mo11066oOooOoOooO().equals(((o0000o0000) obj).mo11066oOooOoOooO());
        }
        return false;
    }

    public int hashCode() {
        return mo11066oOooOoOooO().hashCode();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Object m11105oOOoooOOoo(Comparable comparable) {
        Map.Entry entryM11100O000oO000o = m11100O000oO000o(comparable);
        if (entryM11100O000oO000o == null) {
            return null;
        }
        return entryM11100O000oO000o.getValue();
    }

    @Override // com.google.common.collect.o0000o0000
    /* renamed from: oOooOęoOooOၑę */
    public Map mo11066oOooOoOooO() {
        return new C5225oOooooOooo(this.f12533oOooOoOooO.values());
    }

    public String toString() {
        return this.f12533oOooOoOooO.values().toString();
    }
}
