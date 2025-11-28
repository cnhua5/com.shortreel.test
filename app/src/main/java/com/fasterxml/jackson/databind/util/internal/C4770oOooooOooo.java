package com.fasterxml.jackson.databind.util.internal;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.fasterxml.jackson.databind.util.internal.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4770oOooooOooo extends AbstractCollection implements Deque {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO f9899O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO f9900oOOoooOOoo;

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoooĚoOoooюĚ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public abstract class oOoOoOoO implements Iterator {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public com.fasterxml.jackson.databind.util.internal.oOooOoOooO f9902oOOoooOOoo;

        public oOoOoOoO(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
            this.f9902oOOoooOOoo = oooooooooo;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9902oOOoooOOoo != null;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public abstract com.fasterxml.jackson.databind.util.internal.oOooOoOooO mo8227oOooOoOooO();

        @Override // java.util.Iterator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public com.fasterxml.jackson.databind.util.internal.oOooOoOooO next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo = this.f9902oOOoooOOoo;
            this.f9902oOOoooOOoo = mo8227oOooOoOooO();
            return oooooooooo;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends oOoOoOoO {
        public oOooOoOooO(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
            super(oooooooooo);
        }

        @Override // com.fasterxml.jackson.databind.util.internal.C4770oOooooOooo.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public com.fasterxml.jackson.databind.util.internal.oOooOoOooO mo8227oOooOoOooO() {
            return this.f9902oOOoooOOoo.mo8190oOooooOooo();
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.internal.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
    public class C0265oOooooOooo extends oOoOoOoO {
        public C0265oOooooOooo(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
            super(oooooooooo);
        }

        @Override // com.fasterxml.jackson.databind.util.internal.C4770oOooooOooo.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public com.fasterxml.jackson.databind.util.internal.oOooOoOooO mo8227oOooOoOooO() {
            return this.f9902oOOoooOOoo.mo8189oOooOoOooO();
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m8198O000oO000o(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        return (oooooooooo.mo8189oOooOoOooO() == null && oooooooooo.mo8190oOooooOooo() == null && oooooooooo != this.f9900oOOoooOOoo) ? false : true;
    }

    @Override // java.util.Deque, java.util.Queue
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO element() {
        return getFirst();
    }

    @Override // java.util.Deque
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO getFirst() {
        m8223oOOoooOOoo();
        return peekFirst();
    }

    @Override // java.util.Deque
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO getLast() {
        m8223oOOoooOOoo();
        return peekLast();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m8202O0Oo0O0Oo0(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo2 = this.f9900oOOoooOOoo;
        this.f9900oOOoooOOoo = oooooooooo;
        if (oooooooooo2 == null) {
            this.f9899O000oO000o = oooooooooo;
        } else {
            oooooooooo2.mo8188oOoOoOoO(oooooooooo);
            oooooooooo.mo8187oOOoooOOoo(oooooooooo2);
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m8203O0OooO0Ooo(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo2 = this.f9899O000oO000o;
        this.f9899O000oO000o = oooooooooo;
        if (oooooooooo2 == null) {
            this.f9900oOOoooOOoo = oooooooooo;
        } else {
            oooooooooo2.mo8187oOOoooOOoo(oooooooooo);
            oooooooooo.mo8188oOoOoOoO(oooooooooo2);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m8204O0o00O0o00(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        if (oooooooooo != this.f9899O000oO000o) {
            m8220Oo0oOOo0oO(oooooooooo);
            m8203O0OooO0Ooo(oooooooooo);
        }
    }

    @Override // java.util.Deque, java.util.Queue
    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean offer(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        return offerLast(oooooooooo);
    }

    @Override // java.util.Deque
    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean offerFirst(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        if (m8198O000oO000o(oooooooooo)) {
            return false;
        }
        m8202O0Oo0O0Oo0(oooooooooo);
        return true;
    }

    @Override // java.util.Deque
    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean offerLast(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        if (m8198O000oO000o(oooooooooo)) {
            return false;
        }
        m8203O0OooO0Ooo(oooooooooo);
        return true;
    }

    @Override // java.util.Deque, java.util.Queue
    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO peek() {
        return peekFirst();
    }

    @Override // java.util.Deque
    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO peekFirst() {
        return this.f9900oOOoooOOoo;
    }

    @Override // java.util.Deque
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO peekLast() {
        return this.f9899O000oO000o;
    }

    @Override // java.util.Deque
    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO pollFirst() {
        if (isEmpty()) {
            return null;
        }
        return m8222OoO0OoO0();
    }

    @Override // java.util.Deque, java.util.Queue
    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO poll() {
        return pollFirst();
    }

    @Override // java.util.Deque
    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO pollLast() {
        if (isEmpty()) {
            return null;
        }
        return m8221OoO0oOoO0o();
    }

    @Override // java.util.Deque
    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO pop() {
        return removeFirst();
    }

    @Override // java.util.Deque
    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void push(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        addFirst(oooooooooo);
    }

    @Override // java.util.Deque, java.util.Queue
    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO remove() {
        return removeFirst();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public boolean m8217Oo0OOOo0OO(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        if (!m8198O000oO000o(oooooooooo)) {
            return false;
        }
        m8220Oo0oOOo0oO(oooooooooo);
        return true;
    }

    @Override // java.util.Deque
    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO removeFirst() {
        m8223oOOoooOOoo();
        return pollFirst();
    }

    @Override // java.util.Deque
    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO removeLast() {
        m8223oOOoooOOoo();
        return pollLast();
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public void m8220Oo0oOOo0oO(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        com.fasterxml.jackson.databind.util.internal.oOooOoOooO ooooooooooMo8189oOooOoOooO = oooooooooo.mo8189oOooOoOooO();
        com.fasterxml.jackson.databind.util.internal.oOooOoOooO ooooooooooMo8190oOooooOooo = oooooooooo.mo8190oOooooOooo();
        if (ooooooooooMo8189oOooOoOooO == null) {
            this.f9900oOOoooOOoo = ooooooooooMo8190oOooooOooo;
        } else {
            ooooooooooMo8189oOooOoOooO.mo8187oOOoooOOoo(ooooooooooMo8190oOooooOooo);
            oooooooooo.mo8188oOoOoOoO(null);
        }
        if (ooooooooooMo8190oOooooOooo == null) {
            this.f9899O000oO000o = ooooooooooMo8189oOooOoOooO;
        } else {
            ooooooooooMo8190oOooooOooo.mo8188oOoOoOoO(ooooooooooMo8189oOooOoOooO);
            oooooooooo.mo8187oOOoooOOoo(null);
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO m8221OoO0oOoO0o() {
        com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo = this.f9899O000oO000o;
        com.fasterxml.jackson.databind.util.internal.oOooOoOooO ooooooooooMo8189oOooOoOooO = oooooooooo.mo8189oOooOoOooO();
        oooooooooo.mo8188oOoOoOoO(null);
        this.f9899O000oO000o = ooooooooooMo8189oOooOoOooO;
        if (ooooooooooMo8189oOooOoOooO == null) {
            this.f9900oOOoooOOoo = null;
            return oooooooooo;
        }
        ooooooooooMo8189oOooOoOooO.mo8187oOOoooOOoo(null);
        return oooooooooo;
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public com.fasterxml.jackson.databind.util.internal.oOooOoOooO m8222OoO0OoO0() {
        com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo = this.f9900oOOoooOOoo;
        com.fasterxml.jackson.databind.util.internal.oOooOoOooO ooooooooooMo8190oOooooOooo = oooooooooo.mo8190oOooooOooo();
        oooooooooo.mo8187oOOoooOOoo(null);
        this.f9900oOOoooOOoo = ooooooooooMo8190oOooooOooo;
        if (ooooooooooMo8190oOooooOooo == null) {
            this.f9899O000oO000o = null;
            return oooooooooo;
        }
        ooooooooooMo8190oOooooOooo.mo8188oOoOoOoO(null);
        return oooooooooo;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo = this.f9900oOOoooOOoo;
        while (oooooooooo != null) {
            com.fasterxml.jackson.databind.util.internal.oOooOoOooO ooooooooooMo8190oOooooOooo = oooooooooo.mo8190oOooooOooo();
            oooooooooo.mo8188oOoOoOoO(null);
            oooooooooo.mo8187oOOoooOOoo(null);
            oooooooooo = ooooooooooMo8190oOooooOooo;
        }
        this.f9899O000oO000o = null;
        this.f9900oOOoooOOoo = null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public boolean contains(Object obj) {
        return (obj instanceof com.fasterxml.jackson.databind.util.internal.oOooOoOooO) && m8198O000oO000o((com.fasterxml.jackson.databind.util.internal.oOooOoOooO) obj);
    }

    @Override // java.util.Deque
    public Iterator descendingIterator() {
        return new C0265oOooooOooo(this.f9899O000oO000o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f9900oOOoooOOoo == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Deque
    public Iterator iterator() {
        return new oOooOoOooO(this.f9900oOOoooOOoo);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m8223oOOoooOOoo() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Deque
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void addLast(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        if (!offerLast(oooooooooo)) {
            throw new IllegalArgumentException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean add(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        return offerLast(oooooooooo);
    }

    @Override // java.util.Deque
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void addFirst(com.fasterxml.jackson.databind.util.internal.oOooOoOooO oooooooooo) {
        if (!offerFirst(oooooooooo)) {
            throw new IllegalArgumentException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object obj) {
        return remove(obj);
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object obj) {
        return remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public int size() {
        int i = 0;
        for (com.fasterxml.jackson.databind.util.internal.oOooOoOooO ooooooooooMo8190oOooooOooo = this.f9900oOOoooOOoo; ooooooooooMo8190oOooooOooo != null; ooooooooooMo8190oOooooOooo = ooooooooooMo8190oOooooOooo.mo8190oOooooOooo()) {
            i++;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public boolean remove(Object obj) {
        return (obj instanceof com.fasterxml.jackson.databind.util.internal.oOooOoOooO) && m8217Oo0OOOo0OO((com.fasterxml.jackson.databind.util.internal.oOooOoOooO) obj);
    }
}
