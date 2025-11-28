package com.fasterxml.jackson.databind.util.internal;

import androidx.camera.view.AbstractC1783O0oooO0ooo;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş */
/* loaded from: classes4.dex */
public final class oOoOoOoO extends AbstractMap implements ConcurrentMap, Serializable {

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final int f9862O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final int f9863O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final int f9864O0Oo0O0Oo0;
    static final long serialVersionUID = 1;

    /* renamed from: O000oŠO000o͗Š */
    public transient Collection f9865O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public transient Set f9866O00ooO00oo;
    final AtomicLong capacity;
    final int concurrencyLevel;
    final ConcurrentMap<Object, O0Oo0O0Oo0> data;
    final AtomicReference<oOOoooOOoo> drainStatus;
    final C4770oOooooOooo evictionDeque;
    final Lock evictionLock;

    /* renamed from: oOOooşoOOooವş */
    public transient Set f9867oOOoooOOoo;
    final AtomicLongArray readBufferDrainAtWriteCount;
    final long[] readBufferReadCount;
    final AtomicLongArray readBufferWriteCount;
    final AtomicReferenceArray<O0Oo0O0Oo0> readBuffers;
    final AtomicLong weightedSize;
    final Queue<Runnable> writeBuffer;

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O000oŠO000o͗Š */
    public final class O000oO000o implements Iterator {

        /* renamed from: O000oŠO000o͗Š */
        public O0Oo0O0Oo0 f9868O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final Iterator f9870oOOoooOOoo;

        public O000oO000o() {
            this.f9870oOOoooOOoo = oOoOoOoO.this.data.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9870oOOoooOOoo.hasNext();
        }

        @Override // java.util.Iterator
        /* renamed from: oOooOęoOooOၑę */
        public Map.Entry next() {
            this.f9868O000oO000o = (O0Oo0O0Oo0) this.f9870oOOoooOOoo.next();
            return oOoOoOoO.this.new C4766O0oOoO0oOo(this.f9868O000oO000o);
        }

        @Override // java.util.Iterator
        public void remove() {
            oOoOoOoO.m8160O0O0oO0O0o(this.f9868O000oO000o != null);
            oOoOoOoO.this.remove(this.f9868O000oO000o.key);
            this.f9868O000oO000o = null;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O00ooťO00ooӂť */
    public final class O00ooO00oo extends AbstractSet {

        /* renamed from: oOOooşoOOooವş */
        public final oOoOoOoO f9872oOOoooOOoo;

        public O00ooO00oo() {
            this.f9872oOOoooOOoo = oOoOoOoO.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f9872oOOoooOOoo.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            O0Oo0O0Oo0 o0Oo0O0Oo0 = this.f9872oOOoooOOoo.data.get(entry.getKey());
            return o0Oo0O0Oo0 != null && o0Oo0O0Oo0.m8184O0O0oO0O0o().equals(entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return oOoOoOoO.this.new O000oO000o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: oOooOęoOooOၑę */
        public boolean add(Map.Entry entry) {
            throw new UnsupportedOperationException("ConcurrentLinkedHashMap does not allow add to be called on entrySet()");
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f9872oOOoooOOoo.remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f9872oOOoooOOoo.size();
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O0O0oŦO0O0oࢼŦ */
    public final class O0O0oO0O0o implements Iterator {

        /* renamed from: O000oŠO000o͗Š */
        public Object f9873O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final Iterator f9875oOOoooOOoo;

        public O0O0oO0O0o() {
            this.f9875oOOoooOOoo = oOoOoOoO.this.data.keySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9875oOOoooOOoo.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            Object next = this.f9875oOOoooOOoo.next();
            this.f9873O000oO000o = next;
            return next;
        }

        @Override // java.util.Iterator
        public void remove() {
            oOoOoOoO.m8160O0O0oO0O0o(this.f9873O000oO000o != null);
            oOoOoOoO.this.remove(this.f9873O000oO000o);
            this.f9873O000oO000o = null;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O0OOoŨO0OOoચŨ */
    public final class O0OOoO0OOo extends AbstractSet {

        /* renamed from: oOOooşoOOooವş */
        public final oOoOoOoO f9877oOOoooOOoo;

        public O0OOoO0OOo() {
            this.f9877oOOoooOOoo = oOoOoOoO.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f9877oOOoooOOoo.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return oOoOoOoO.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return oOoOoOoO.this.new O0O0oO0O0o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return this.f9877oOOoooOOoo.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f9877oOOoooOOoo.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return this.f9877oOOoooOOoo.data.keySet().toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return this.f9877oOOoooOOoo.data.keySet().toArray(objArr);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O0Oo0ũO0Oo0ಒũ */
    public static final class O0Oo0O0Oo0 extends AtomicReference implements oOooOoOooO {
        final Object key;
        O0Oo0O0Oo0 next;
        O0Oo0O0Oo0 prev;

        public O0Oo0O0Oo0(Object obj, C4765O0oOOO0oOO c4765O0oOOO0oOO) {
            super(c4765O0oOOO0oOO);
            this.key = obj;
        }

        @Override // com.fasterxml.jackson.databind.util.internal.oOooOoOooO
        /* renamed from: O000oŠO000o͗Š */
        public O0Oo0O0Oo0 mo8190oOooooOooo() {
            return this.next;
        }

        @Override // com.fasterxml.jackson.databind.util.internal.oOooOoOooO
        /* renamed from: O00ooťO00ooӂť */
        public O0Oo0O0Oo0 mo8189oOooOoOooO() {
            return this.prev;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public Object m8184O0O0oO0O0o() {
            return ((C4765O0oOOO0oOO) get()).f9888oOooooOooo;
        }

        @Override // com.fasterxml.jackson.databind.util.internal.oOooOoOooO
        /* renamed from: O0OOoŨO0OOoચŨ */
        public void mo8187oOOoooOOoo(O0Oo0O0Oo0 o0Oo0O0Oo0) {
            this.next = o0Oo0O0Oo0;
        }

        @Override // com.fasterxml.jackson.databind.util.internal.oOooOoOooO
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void mo8188oOoOoOoO(O0Oo0O0Oo0 o0Oo0O0Oo0) {
            this.prev = o0Oo0O0Oo0;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O0OooūO0Oooېū */
    public final class RunnableC4761O0OooO0Ooo implements Runnable {

        /* renamed from: oOOooşoOOooವş */
        public final O0Oo0O0Oo0 f9879oOOoooOOoo;

        public RunnableC4761O0OooO0Ooo(O0Oo0O0Oo0 o0Oo0O0Oo0) {
            this.f9879oOOoooOOoo = o0Oo0O0Oo0;
        }

        @Override // java.lang.Runnable
        public void run() {
            oOoOoOoO.this.evictionDeque.m8217Oo0OOOo0OO(this.f9879oOOoooOOoo);
            oOoOoOoO.this.m8171O0oOOO0oOO(this.f9879oOOoooOOoo);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O0o00ŬO0o00̹Ŭ */
    public static final class O0o00O0o00 implements Serializable {
        static final long serialVersionUID = 1;
        final long capacity;
        final int concurrencyLevel;
        final Map<Object, Object> data;

        public O0o00O0o00(oOoOoOoO oooooooo) {
            this.concurrencyLevel = oooooooo.concurrencyLevel;
            this.data = new HashMap(oooooooo);
            this.capacity = oooooooo.capacity.get();
        }

        public Object readResolve() {
            oOoOoOoO ooooooooM8196oOooOoOooO = new C0264oOoOoOoO().m8194oOOoooOOoo(this.capacity).m8196oOooOoOooO();
            ooooooooM8196oOooOoOooO.putAll(this.data);
            return ooooooooM8196oOooOoOooO;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O0o0OŮO0o0OࢎŮ */
    public final class RunnableC4762O0o0OO0o0O implements Runnable {

        /* renamed from: O000oŠO000o͗Š */
        public final O0Oo0O0Oo0 f9880O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final int f9882oOOoooOOoo;

        public RunnableC4762O0o0OO0o0O(O0Oo0O0Oo0 o0Oo0O0Oo0, int i) {
            this.f9882oOOoooOOoo = i;
            this.f9880O000oO000o = o0Oo0O0Oo0;
        }

        @Override // java.lang.Runnable
        public void run() {
            AtomicLong atomicLong = oOoOoOoO.this.weightedSize;
            atomicLong.lazySet(atomicLong.get() + this.f9882oOOoooOOoo);
            oOoOoOoO.this.m8177oOoOoOoO(this.f9880O000oO000o);
            oOoOoOoO.this.m8169O0o0oO0o0o();
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O0o0oůO0o0oͻů */
    public final class C4763O0o0oO0o0o implements Iterator {

        /* renamed from: O000oŠO000o͗Š */
        public O0Oo0O0Oo0 f9883O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final Iterator f9885oOOoooOOoo;

        public C4763O0o0oO0o0o() {
            this.f9885oOOoooOOoo = oOoOoOoO.this.data.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9885oOOoooOOoo.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) this.f9885oOOoooOOoo.next();
            this.f9883O000oO000o = o0Oo0O0Oo0;
            return o0Oo0O0Oo0.m8184O0O0oO0O0o();
        }

        @Override // java.util.Iterator
        public void remove() {
            oOoOoOoO.m8160O0O0oO0O0o(this.f9883O000oO000o != null);
            oOoOoOoO.this.remove(this.f9883O000oO000o.key);
            this.f9883O000oO000o = null;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O0oO0űO0oO0ƙű */
    public final class C4764O0oO0O0oO0 extends AbstractCollection {
        public C4764O0oO0O0oO0() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            oOoOoOoO.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return oOoOoOoO.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return oOoOoOoO.this.new C4763O0o0oO0o0o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return oOoOoOoO.this.size();
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O0oOOŲO0oOOࢲŲ */
    public static final class C4765O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę */
        public final int f9887oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final Object f9888oOooooOooo;

        public C4765O0oOOO0oOO(Object obj, int i) {
            this.f9887oOooOoOooO = i;
            this.f9888oOooooOooo = obj;
        }

        /* renamed from: oOooOęoOooOၑę */
        public boolean m8191oOooOoOooO(Object obj) {
            Object obj2 = this.f9888oOooooOooo;
            return obj == obj2 || obj2.equals(obj);
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public boolean m8192oOooooOooo() {
            return this.f9887oOooOoOooO > 0;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$O0oOoųO0oOoৈų */
    public final class C4766O0oOoO0oOo extends AbstractMap.SimpleEntry {
        static final long serialVersionUID = 1;

        public C4766O0oOoO0oOo(O0Oo0O0Oo0 o0Oo0O0Oo0) {
            super(o0Oo0O0Oo0.key, o0Oo0O0Oo0.m8184O0O0oO0O0o());
        }

        @Override // java.util.AbstractMap.SimpleEntry, java.util.Map.Entry
        public Object setValue(Object obj) {
            oOoOoOoO.this.put(getKey(), obj);
            return super.setValue(obj);
        }

        public Object writeReplace() {
            return new AbstractMap.SimpleEntry(this);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$oOOooşoOOooವş */
    public static abstract class oOOoooOOoo extends Enum {

        /* renamed from: O000oŠO000o͗Š */
        public static final oOOoooOOoo f9889O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public static final oOOoooOOoo f9890O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public static final /* synthetic */ oOOoooOOoo[] f9891O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş */
        public static final oOOoooOOoo f9892oOOoooOOoo;

        /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$oOOooşoOOooವş$oOoOŞoOoO๓Ş */
        public enum C0263oOoOoOoO extends oOOoooOOoo {
            public C0263oOoOoOoO(String str, int i) {
                super(str, i);
            }

            @Override // com.fasterxml.jackson.databind.util.internal.oOoOoOoO.oOOoooOOoo
            /* renamed from: oOooOęoOooOၑę */
            public boolean mo8193oOooOoOooO(boolean z) {
                return false;
            }
        }

        /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$oOOooşoOOooವş$oOooOęoOooOၑę */
        public enum oOooOoOooO extends oOOoooOOoo {
            public oOooOoOooO(String str, int i) {
                super(str, i);
            }

            @Override // com.fasterxml.jackson.databind.util.internal.oOoOoOoO.oOOoooOOoo
            /* renamed from: oOooOęoOooOၑę */
            public boolean mo8193oOooOoOooO(boolean z) {
                return !z;
            }
        }

        /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$oOOooşoOOooವş$oOoooĚoOoooюĚ */
        public enum C4767oOooooOooo extends oOOoooOOoo {
            public C4767oOooooOooo(String str, int i) {
                super(str, i);
            }

            @Override // com.fasterxml.jackson.databind.util.internal.oOoOoOoO.oOOoooOOoo
            /* renamed from: oOooOęoOooOၑę */
            public boolean mo8193oOooOoOooO(boolean z) {
                return true;
            }
        }

        static {
            oOooOoOooO oooooooooo = new oOooOoOooO("IDLE", 0);
            f9892oOOoooOOoo = oooooooooo;
            C4767oOooooOooo c4767oOooooOooo = new C4767oOooooOooo("REQUIRED", 1);
            f9889O000oO000o = c4767oOooooOooo;
            C0263oOoOoOoO c0263oOoOoOoO = new C0263oOoOoOoO("PROCESSING", 2);
            f9890O00ooO00oo = c0263oOoOoOoO;
            f9891O0O0oO0O0o = new oOOoooOOoo[]{oooooooooo, c4767oOooooOooo, c0263oOoOoOoO};
        }

        public oOOoooOOoo(String str, int i) {
            super(str, i);
        }

        public static oOOoooOOoo valueOf(String str) {
            return (oOOoooOOoo) Enum.valueOf(oOOoooOOoo.class, str);
        }

        public static oOOoooOOoo[] values() {
            return (oOOoooOOoo[]) f9891O0O0oO0O0o.clone();
        }

        /* renamed from: oOooOęoOooOၑę */
        public abstract boolean mo8193oOooOoOooO(boolean z);

        public /* synthetic */ oOOoooOOoo(String str, int i, C4768oOooOoOooO c4768oOooOoOooO) {
            this(str, i);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$oOoOŞoOoO๓Ş */
    public static final class C0264oOoOoOoO {

        /* renamed from: oOoOŞoOoO๓Ş */
        public long f9893oOoOoOoO = -1;

        /* renamed from: oOoooĚoOoooюĚ */
        public int f9895oOooooOooo = 16;

        /* renamed from: oOooOęoOooOၑę */
        public int f9894oOooOoOooO = 16;

        /* renamed from: oOOooşoOOooವş */
        public C0264oOoOoOoO m8194oOOoooOOoo(long j) {
            oOoOoOoO.m8158O000oO000o(j >= 0);
            this.f9893oOoOoOoO = j;
            return this;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public C0264oOoOoOoO m8195oOoOoOoO(int i) {
            oOoOoOoO.m8158O000oO000o(i >= 0);
            this.f9895oOooooOooo = i;
            return this;
        }

        /* renamed from: oOooOęoOooOၑę */
        public oOoOoOoO m8196oOooOoOooO() {
            oOoOoOoO.m8160O0O0oO0O0o(this.f9893oOoOoOoO >= 0);
            return new oOoOoOoO(this);
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public C0264oOoOoOoO m8197oOooooOooo(int i) {
            oOoOoOoO.m8158O000oO000o(i > 0);
            this.f9894oOooOoOooO = i;
            return this;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ */
    public final class RunnableC4769oOooooOooo implements Runnable {

        /* renamed from: O000oŠO000o͗Š */
        public final int f9896O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final O0Oo0O0Oo0 f9898oOOoooOOoo;

        public RunnableC4769oOooooOooo(O0Oo0O0Oo0 o0Oo0O0Oo0, int i) {
            this.f9896O000oO000o = i;
            this.f9898oOOoooOOoo = o0Oo0O0Oo0;
        }

        @Override // java.lang.Runnable
        public void run() {
            AtomicLong atomicLong = oOoOoOoO.this.weightedSize;
            atomicLong.lazySet(atomicLong.get() + this.f9896O000oO000o);
            if (((C4765O0oOOO0oOO) this.f9898oOOoooOOoo.get()).m8192oOooooOooo()) {
                oOoOoOoO.this.evictionDeque.add(this.f9898oOOoooOOoo);
                oOoOoOoO.this.m8169O0o0oO0o0o();
            }
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f9862O0O0oO0O0o = iAvailableProcessors;
        int iMin = Math.min(4, m8163oOOoooOOoo(iAvailableProcessors));
        f9863O0OOoO0OOo = iMin;
        f9864O0Oo0O0Oo0 = iMin - 1;
    }

    public oOoOoOoO(C0264oOoOoOoO c0264oOoOoOoO) {
        int i = c0264oOoOoOoO.f9894oOooOoOooO;
        this.concurrencyLevel = i;
        this.capacity = new AtomicLong(Math.min(c0264oOoOoOoO.f9893oOoOoOoO, 9223372034707292160L));
        this.data = new ConcurrentHashMap(c0264oOoOoOoO.f9895oOooooOooo, 0.75f, i);
        this.evictionLock = new ReentrantLock();
        this.weightedSize = new AtomicLong();
        this.evictionDeque = new C4770oOooooOooo();
        this.writeBuffer = new ConcurrentLinkedQueue();
        this.drainStatus = new AtomicReference<>(oOOoooOOoo.f9892oOOoooOOoo);
        int i2 = f9863O0OOoO0OOo;
        this.readBufferReadCount = new long[i2];
        this.readBufferWriteCount = new AtomicLongArray(i2);
        this.readBufferDrainAtWriteCount = new AtomicLongArray(i2);
        this.readBuffers = new AtomicReferenceArray<>(i2 * 16);
    }

    /* renamed from: O000oŠO000o͗Š */
    public static void m8158O000oO000o(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static void m8159O00ooO00oo(Object obj) {
        obj.getClass();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static void m8160O0O0oO0O0o(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static int m8161O0oooO0ooo(int i, int i2) {
        return (i * 16) + i2;
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static int m8162O0ooO0oo() {
        return ((int) Thread.currentThread().getId()) & f9864O0Oo0O0Oo0;
    }

    /* renamed from: oOOooşoOOooವş */
    public static int m8163oOOoooOOoo(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Proxy required");
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public void m8164O0OOoO0OOo() {
        m8167O0o00O0o00();
        m8168O0o0OO0o0O();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void m8165O0Oo0O0Oo0(int i, long j) {
        if (this.drainStatus.get().mo8193oOooOoOooO(j - this.readBufferDrainAtWriteCount.get(i) < 4)) {
            m8175OOo0OOo0();
        }
    }

    /* renamed from: O0OooūO0Oooېū */
    public void m8166O0OooO0Ooo(int i) {
        int iM8161O0oooO0ooo;
        O0Oo0O0Oo0 o0Oo0O0Oo0;
        long j = this.readBufferWriteCount.get(i);
        for (int i2 = 0; i2 < 8 && (o0Oo0O0Oo0 = this.readBuffers.get((iM8161O0oooO0ooo = m8161O0oooO0ooo(i, (int) (this.readBufferReadCount[i] & 15))))) != null; i2++) {
            this.readBuffers.lazySet(iM8161O0oooO0ooo, null);
            m8177oOoOoOoO(o0Oo0O0Oo0);
            long[] jArr = this.readBufferReadCount;
            jArr[i] = jArr[i] + 1;
        }
        this.readBufferDrainAtWriteCount.lazySet(i, j);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void m8167O0o00O0o00() {
        int id = (int) Thread.currentThread().getId();
        int i = f9863O0OOoO0OOo + id;
        while (id < i) {
            m8166O0OooO0Ooo(f9864O0Oo0O0Oo0 & id);
            id++;
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void m8168O0o0OO0o0O() {
        Runnable runnablePoll;
        for (int i = 0; i < 16 && (runnablePoll = this.writeBuffer.poll()) != null; i++) {
            runnablePoll.run();
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public void m8169O0o0oO0o0o() {
        O0Oo0O0Oo0 o0Oo0O0Oo0;
        while (m8170O0oO0O0oO0() && (o0Oo0O0Oo0 = (O0Oo0O0Oo0) this.evictionDeque.poll()) != null) {
            this.data.remove(o0Oo0O0Oo0.key, o0Oo0O0Oo0);
            m8171O0oOOO0oOO(o0Oo0O0Oo0);
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public boolean m8170O0oO0O0oO0() {
        return this.weightedSize.get() > this.capacity.get();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public void m8171O0oOOO0oOO(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        C4765O0oOOO0oOO c4765O0oOOO0oOO;
        do {
            c4765O0oOOO0oOO = (C4765O0oOOO0oOO) o0Oo0O0Oo0.get();
        } while (!o0Oo0O0Oo0.compareAndSet(c4765O0oOOO0oOO, new C4765O0oOOO0oOO(c4765O0oOOO0oOO.f9888oOooooOooo, 0)));
        AtomicLong atomicLong = this.weightedSize;
        atomicLong.lazySet(atomicLong.get() - Math.abs(c4765O0oOOO0oOO.f9887oOooOoOooO));
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public void m8172O0oOoO0oOo(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        C4765O0oOOO0oOO c4765O0oOOO0oOO;
        do {
            c4765O0oOOO0oOO = (C4765O0oOOO0oOO) o0Oo0O0Oo0.get();
            if (!c4765O0oOOO0oOO.m8192oOooooOooo()) {
                return;
            }
        } while (!o0Oo0O0Oo0.compareAndSet(c4765O0oOOO0oOO, new C4765O0oOOO0oOO(c4765O0oOOO0oOO.f9888oOooooOooo, -c4765O0oOOO0oOO.f9887oOooOoOooO)));
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public Object m8173O0oo0O0oo0(Object obj, Object obj2, boolean z) {
        C4765O0oOOO0oOO c4765O0oOOO0oOO;
        m8159O00ooO00oo(obj);
        m8159O00ooO00oo(obj2);
        C4765O0oOOO0oOO c4765O0oOOO0oOO2 = new C4765O0oOOO0oOO(obj2, 1);
        O0Oo0O0Oo0 o0Oo0O0Oo0 = new O0Oo0O0Oo0(obj, c4765O0oOOO0oOO2);
        while (true) {
            O0Oo0O0Oo0 o0Oo0O0Oo0PutIfAbsent = this.data.putIfAbsent(o0Oo0O0Oo0.key, o0Oo0O0Oo0);
            if (o0Oo0O0Oo0PutIfAbsent == null) {
                m8179oOooooOooo(new RunnableC4769oOooooOooo(o0Oo0O0Oo0, 1));
                return null;
            }
            if (z) {
                m8178oOooOoOooO(o0Oo0O0Oo0PutIfAbsent);
                return o0Oo0O0Oo0PutIfAbsent.m8184O0O0oO0O0o();
            }
            do {
                c4765O0oOOO0oOO = (C4765O0oOOO0oOO) o0Oo0O0Oo0PutIfAbsent.get();
                if (!c4765O0oOOO0oOO.m8192oOooooOooo()) {
                    break;
                }
            } while (!o0Oo0O0Oo0PutIfAbsent.compareAndSet(c4765O0oOOO0oOO, c4765O0oOOO0oOO2));
            int i = 1 - c4765O0oOOO0oOO.f9887oOooOoOooO;
            if (i == 0) {
                m8178oOooOoOooO(o0Oo0O0Oo0PutIfAbsent);
            } else {
                m8179oOooooOooo(new RunnableC4762O0o0OO0o0O(o0Oo0O0Oo0PutIfAbsent, i));
            }
            return c4765O0oOOO0oOO.f9888oOooooOooo;
        }
    }

    /* renamed from: OOOoźOOOoօź */
    public long m8174OOOoOOOo(int i, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        long j = this.readBufferWriteCount.get(i);
        this.readBufferWriteCount.lazySet(i, 1 + j);
        this.readBuffers.lazySet(m8161O0oooO0ooo(i, (int) (15 & j)), o0Oo0O0Oo0);
        return j;
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public void m8175OOo0OOo0() {
        if (this.evictionLock.tryLock()) {
            try {
                AtomicReference<oOOoooOOoo> atomicReference = this.drainStatus;
                oOOoooOOoo oooooooooo = oOOoooOOoo.f9890O00ooO00oo;
                atomicReference.lazySet(oooooooooo);
                m8164O0OOoO0OOo();
                AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.drainStatus, oooooooooo, oOOoooOOoo.f9892oOOoooOOoo);
                this.evictionLock.unlock();
            } catch (Throwable th) {
                AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.drainStatus, oOOoooOOoo.f9890O00ooO00oo, oOOoooOOoo.f9892oOOoooOOoo);
                this.evictionLock.unlock();
                throw th;
            }
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public boolean m8176OOoOOOoO(O0Oo0O0Oo0 o0Oo0O0Oo0, C4765O0oOOO0oOO c4765O0oOOO0oOO) {
        if (c4765O0oOOO0oOO.m8192oOooooOooo()) {
            return o0Oo0O0Oo0.compareAndSet(c4765O0oOOO0oOO, new C4765O0oOOO0oOO(c4765O0oOOO0oOO.f9888oOooooOooo, -c4765O0oOOO0oOO.f9887oOooOoOooO));
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.evictionLock.lock();
        while (true) {
            try {
                O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) this.evictionDeque.poll();
                if (o0Oo0O0Oo0 == null) {
                    break;
                }
                this.data.remove(o0Oo0O0Oo0.key, o0Oo0O0Oo0);
                m8171O0oOOO0oOO(o0Oo0O0Oo0);
            } catch (Throwable th) {
                this.evictionLock.unlock();
                throw th;
            }
        }
        for (int i = 0; i < this.readBuffers.length(); i++) {
            this.readBuffers.lazySet(i, null);
        }
        while (true) {
            Runnable runnablePoll = this.writeBuffer.poll();
            if (runnablePoll == null) {
                this.evictionLock.unlock();
                return;
            }
            runnablePoll.run();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.data.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        m8159O00ooO00oo(obj);
        Iterator<O0Oo0O0Oo0> it = this.data.values().iterator();
        while (it.hasNext()) {
            if (it.next().m8184O0O0oO0O0o().equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f9866O00ooO00oo;
        if (set != null) {
            return set;
        }
        O00ooO00oo o00ooO00oo = new O00ooO00oo();
        this.f9866O00ooO00oo = o00ooO00oo;
        return o00ooO00oo;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.data.get(obj);
        if (o0Oo0O0Oo0 == null) {
            return null;
        }
        m8178oOooOoOooO(o0Oo0O0Oo0);
        return o0Oo0O0Oo0.m8184O0O0oO0O0o();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.data.isEmpty();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f9867oOOoooOOoo;
        if (set != null) {
            return set;
        }
        O0OOoO0OOo o0OOoO0OOo = new O0OOoO0OOo();
        this.f9867oOOoooOOoo = o0OOoO0OOo;
        return o0OOoO0OOo;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public void m8177oOoOoOoO(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        if (this.evictionDeque.m8198O000oO000o(o0Oo0O0Oo0)) {
            this.evictionDeque.m8204O0o00O0o00(o0Oo0O0Oo0);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public void m8178oOooOoOooO(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        int iM8162O0ooO0oo = m8162O0ooO0oo();
        m8165O0Oo0O0Oo0(iM8162O0ooO0oo, m8174OOOoOOOo(iM8162O0ooO0oo, o0Oo0O0Oo0));
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void m8179oOooooOooo(Runnable runnable) {
        this.writeBuffer.add(runnable);
        this.drainStatus.lazySet(oOOoooOOoo.f9889O000oO000o);
        m8175OOo0OOo0();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        return m8173O0oo0O0oo0(obj, obj2, false);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object obj, Object obj2) {
        return m8173O0oo0O0oo0(obj, obj2, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        O0Oo0O0Oo0 o0Oo0O0Oo0Remove = this.data.remove(obj);
        if (o0Oo0O0Oo0Remove == null) {
            return null;
        }
        m8172O0oOoO0oOo(o0Oo0O0Oo0Remove);
        m8179oOooooOooo(new RunnableC4761O0OooO0Ooo(o0Oo0O0Oo0Remove));
        return o0Oo0O0Oo0Remove.m8184O0O0oO0O0o();
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object obj, Object obj2) {
        C4765O0oOOO0oOO c4765O0oOOO0oOO;
        m8159O00ooO00oo(obj);
        m8159O00ooO00oo(obj2);
        C4765O0oOOO0oOO c4765O0oOOO0oOO2 = new C4765O0oOOO0oOO(obj2, 1);
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.data.get(obj);
        if (o0Oo0O0Oo0 == null) {
            return null;
        }
        do {
            c4765O0oOOO0oOO = (C4765O0oOOO0oOO) o0Oo0O0Oo0.get();
            if (!c4765O0oOOO0oOO.m8192oOooooOooo()) {
                return null;
            }
        } while (!o0Oo0O0Oo0.compareAndSet(c4765O0oOOO0oOO, c4765O0oOOO0oOO2));
        int i = 1 - c4765O0oOOO0oOO.f9887oOooOoOooO;
        if (i == 0) {
            m8178oOooOoOooO(o0Oo0O0Oo0);
        } else {
            m8179oOooooOooo(new RunnableC4762O0o0OO0o0O(o0Oo0O0Oo0, i));
        }
        return c4765O0oOOO0oOO.f9888oOooooOooo;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.data.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f9865O000oO000o;
        if (collection != null) {
            return collection;
        }
        C4764O0oO0O0oO0 c4764O0oO0O0oO0 = new C4764O0oO0O0oO0();
        this.f9865O000oO000o = c4764O0oO0O0oO0;
        return c4764O0oO0O0oO0;
    }

    public Object writeReplace() {
        return new O0o00O0o00(this);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.data.get(obj);
        if (o0Oo0O0Oo0 != null && obj2 != null) {
            C4765O0oOOO0oOO c4765O0oOOO0oOO = (C4765O0oOOO0oOO) o0Oo0O0Oo0.get();
            while (true) {
                if (!c4765O0oOOO0oOO.m8191oOooOoOooO(obj2)) {
                    break;
                }
                if (m8176OOoOOOoO(o0Oo0O0Oo0, c4765O0oOOO0oOO)) {
                    if (this.data.remove(obj, o0Oo0O0Oo0)) {
                        m8179oOooooOooo(new RunnableC4761O0OooO0Ooo(o0Oo0O0Oo0));
                        return true;
                    }
                } else {
                    c4765O0oOOO0oOO = (C4765O0oOOO0oOO) o0Oo0O0Oo0.get();
                    if (!c4765O0oOOO0oOO.m8192oOooooOooo()) {
                        break;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object obj, Object obj2, Object obj3) {
        C4765O0oOOO0oOO c4765O0oOOO0oOO;
        m8159O00ooO00oo(obj);
        m8159O00ooO00oo(obj2);
        m8159O00ooO00oo(obj3);
        C4765O0oOOO0oOO c4765O0oOOO0oOO2 = new C4765O0oOOO0oOO(obj3, 1);
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.data.get(obj);
        if (o0Oo0O0Oo0 == null) {
            return false;
        }
        do {
            c4765O0oOOO0oOO = (C4765O0oOOO0oOO) o0Oo0O0Oo0.get();
            if (!c4765O0oOOO0oOO.m8192oOooooOooo() || !c4765O0oOOO0oOO.m8191oOooOoOooO(obj2)) {
                return false;
            }
        } while (!o0Oo0O0Oo0.compareAndSet(c4765O0oOOO0oOO, c4765O0oOOO0oOO2));
        int i = 1 - c4765O0oOOO0oOO.f9887oOooOoOooO;
        if (i == 0) {
            m8178oOooOoOooO(o0Oo0O0Oo0);
        } else {
            m8179oOooooOooo(new RunnableC4762O0o0OO0o0O(o0Oo0O0Oo0, i));
        }
        return true;
    }
}
