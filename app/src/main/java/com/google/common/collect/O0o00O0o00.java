package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.base.InterfaceC5160O0oOoO0oOo;
import com.luck.picture.lib.config.FileSizeUnit;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.google.common.collect.O0o00ŬO0o00̹Ŭ */
/* loaded from: classes5.dex */
public abstract class O0o00O0o00 {

    /* renamed from: com.google.common.collect.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę */
    public static class oOooOoOooO extends AbstractCollection {

        /* renamed from: O000oŠO000o͗Š */
        public final InterfaceC5160O0oOoO0oOo f12400O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final Collection f12401oOOoooOOoo;

        public oOooOoOooO(Collection collection, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
            this.f12401oOOoooOOoo = collection;
            this.f12400O000oO000o = interfaceC5160O0oOoO0oOo;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            AbstractC5159O0oOOO0oOO.m10699oOOoooOOoo(this.f12400O000oO000o.apply(obj));
            return this.f12401oOOoooOOoo.add(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                AbstractC5159O0oOOO0oOO.m10699oOOoooOOoo(this.f12400O000oO000o.apply(it.next()));
            }
            return this.f12401oOOoooOOoo.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC5197OoO0OoO0.m10987O0OOoO0OOo(this.f12401oOOoooOOoo, this.f12400O000oO000o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (O0o00O0o00.m10764oOoOoOoO(this.f12401oOOoooOOoo, obj)) {
                return this.f12400O000oO000o.apply(obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            return O0o00O0o00.m10765oOooOoOooO(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !AbstractC5197OoO0OoO0.m10993oOooOoOooO(this.f12401oOOoooOOoo, this.f12400O000oO000o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC5194OoO0oOoO0o.m10967O0Oo0O0Oo0(this.f12401oOOoooOOoo.iterator(), this.f12400O000oO000o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            return contains(obj) && this.f12401oOOoooOOoo.remove(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            Iterator it = this.f12401oOOoooOOoo.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Object next = it.next();
                if (this.f12400O000oO000o.apply(next) && collection.contains(next)) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            Iterator it = this.f12401oOOoooOOoo.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Object next = it.next();
                if (this.f12400O000oO000o.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator it = this.f12401oOOoooOOoo.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (this.f12400O000oO000o.apply(it.next())) {
                    i++;
                }
            }
            return i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return OoOO0OoOO0.m10996O00ooO00oo(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return OoOO0OoOO0.m10996O00ooO00oo(iterator()).toArray(objArr);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static boolean m10764oOoOoOoO(Collection collection, Object obj) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static boolean m10765oOooOoOooO(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static StringBuilder m10766oOooooOooo(int i) {
        AbstractC5172O0OooO0Ooo.m10763oOooooOooo(i, "size");
        return new StringBuilder((int) Math.min(i * 8, FileSizeUnit.GB));
    }
}
