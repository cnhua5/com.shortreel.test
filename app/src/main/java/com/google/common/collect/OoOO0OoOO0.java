package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.base.O0O0oO0O0o;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* renamed from: com.google.common.collect.OoOO0ƏOoOO0ҞƏ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class OoOO0OoOO0 {

    /* renamed from: com.google.common.collect.OoOO0ƏOoOO0ҞƏ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AbstractList implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final List<Object> fromList;
        final O0O0oO0O0o function;

        /* renamed from: com.google.common.collect.OoOO0ƏOoOO0ҞƏ$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public class C0289oOooOoOooO extends oo000oo000 {
            public C0289oOooOoOooO(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.AbstractC5223o00ooo00oo
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public Object mo11002oOooOoOooO(Object obj) {
                return oOooOoOooO.this.function.apply(obj);
            }
        }

        public oOooOoOooO(List list, O0O0oO0O0o o0O0oO0O0o) {
            this.fromList = (List) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(list);
            this.function = (O0O0oO0O0o) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(o0O0oO0O0o);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i) {
            return this.function.apply(this.fromList.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.fromList.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            return new C0289oOooOoOooO(this.fromList.listIterator(i));
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int i) {
            return this.function.apply(this.fromList.remove(i));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i, int i2) {
            this.fromList.subList(i, i2).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    /* renamed from: com.google.common.collect.OoOO0ƏOoOO0ҞƏ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5198oOooooOooo extends AbstractSequentialList implements Serializable {
        private static final long serialVersionUID = 0;
        final List<Object> fromList;
        final O0O0oO0O0o function;

        /* renamed from: com.google.common.collect.OoOO0ƏOoOO0ҞƏ$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO extends oo000oo000 {
            public oOooOoOooO(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.AbstractC5223o00ooo00oo
            /* renamed from: oOooOęoOooOၑę */
            public Object mo11002oOooOoOooO(Object obj) {
                return C5198oOooooOooo.this.function.apply(obj);
            }
        }

        public C5198oOooooOooo(List list, O0O0oO0O0o o0O0oO0O0o) {
            this.fromList = (List) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(list);
            this.function = (O0O0oO0O0o) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(o0O0oO0O0o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.fromList.isEmpty();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            return new oOooOoOooO(this.fromList.listIterator(i));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i, int i2) {
            this.fromList.subList(i, i2).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m10995O000oO000o(List list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static ArrayList m10996O00ooO00oo(Iterator it) {
        ArrayList arrayList = new ArrayList();
        AbstractC5194OoO0oOoO0o.m10980oOooOoOooO(arrayList, it);
        return arrayList;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static List m10997O0O0oO0O0o(List list, O0O0oO0O0o o0O0oO0O0o) {
        return list instanceof RandomAccess ? new oOooOoOooO(list, o0O0oO0O0o) : new C5198oOooooOooo(list, o0O0oO0O0o);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static int m10998oOOoooOOoo(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m10995O000oO000o(list, obj);
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (Objects.equals(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m10999oOoOoOoO(List list, Object obj) {
        int size = list.size();
        int i = 0;
        if (obj == null) {
            while (i < size) {
                if (list.get(i) == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        while (i < size) {
            if (obj.equals(list.get(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m11000oOooOoOooO(List list, Object obj) {
        if (obj == AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return AbstractC5194OoO0oOoO0o.m10963O000oO000o(list.iterator(), list2.iterator());
        }
        for (int i = 0; i < size; i++) {
            if (!Objects.equals(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m11001oOooooOooo(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m10999oOoOoOoO(list, obj);
        }
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (Objects.equals(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }
}
