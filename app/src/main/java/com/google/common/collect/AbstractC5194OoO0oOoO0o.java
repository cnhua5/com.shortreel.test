package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.base.InterfaceC5160O0oOoO0oOo;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.text.Typography;

/* renamed from: com.google.common.collect.OoO0oƋOoO0oǯƋ */
/* loaded from: classes5.dex */
public abstract class AbstractC5194OoO0oOoO0o {

    /* renamed from: com.google.common.collect.OoO0oƋOoO0oǯƋ$oOOooşoOOooವş */
    public static final class oOOoooOOoo extends AbstractC5226o0O0oo0O0o {

        /* renamed from: O000oŠO000o͗Š */
        public boolean f12467O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final Object f12468oOOoooOOoo;

        public oOOoooOOoo(Object obj) {
            this.f12468oOOoooOOoo = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f12467O000oO000o;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f12467O000oO000o) {
                throw new NoSuchElementException();
            }
            this.f12467O000oO000o = true;
            return this.f12468oOOoooOOoo;
        }
    }

    /* renamed from: com.google.common.collect.OoO0oƋOoO0oǯƋ$oOoOŞoOoO๓Ş */
    public enum oOoOoOoO implements Iterator {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC5172O0OooO0Ooo.m10761oOoOoOoO(false);
        }
    }

    /* renamed from: com.google.common.collect.OoO0oƋOoO0oǯƋ$oOooOęoOooOၑę */
    public class C5195oOooOoOooO extends AbstractC5235oOooooOooo {

        /* renamed from: O00ooťO00ooӂť */
        public final /* synthetic */ Iterator f12471O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final /* synthetic */ InterfaceC5160O0oOoO0oOo f12472O0O0oO0O0o;

        public C5195oOooOoOooO(Iterator it, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
            this.f12471O00ooO00oo = it;
            this.f12472O0O0oO0O0o = interfaceC5160O0oOoO0oOo;
        }

        @Override // com.google.common.collect.AbstractC5235oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public Object mo10983oOooOoOooO() {
            while (this.f12471O00ooO00oo.hasNext()) {
                Object next = this.f12471O00ooO00oo.next();
                if (this.f12472O0O0oO0O0o.apply(next)) {
                    return next;
                }
            }
            return m11157oOooooOooo();
        }
    }

    /* renamed from: com.google.common.collect.OoO0oƋOoO0oǯƋ$oOoooĚoOoooюĚ */
    public static final class C5196oOooooOooo extends AbstractC5234oOooOoOooO {

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public static final AbstractC5227o0OO0o0OO0 f12473O0O0oO0O0o = new C5196oOooooOooo(new Object[0], 0);

        /* renamed from: O00ooťO00ooӂť */
        public final Object[] f12474O00ooO00oo;

        public C5196oOooooOooo(Object[] objArr, int i) {
            super(objArr.length, i);
            this.f12474O00ooO00oo = objArr;
        }

        @Override // com.google.common.collect.AbstractC5234oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public Object mo10899oOooOoOooO(int i) {
            return this.f12474O00ooO00oo[i];
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static boolean m10963O000oO000o(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !Objects.equals(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* renamed from: O00ooťO00ooӂť */
    public static AbstractC5226o0O0oo0O0o m10964O00ooO00oo() {
        return m10965O0O0oO0O0o();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static AbstractC5227o0OO0o0OO0 m10965O0O0oO0O0o() {
        return C5196oOooooOooo.f12473O0O0oO0O0o;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static Iterator m10966O0OOoO0OOo() {
        return oOoOoOoO.INSTANCE;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static AbstractC5226o0O0oo0O0o m10967O0Oo0O0Oo0(Iterator it, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(it);
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5160O0oOoO0oOo);
        return new C5195oOooOoOooO(it, interfaceC5160O0oOoO0oOo);
    }

    /* renamed from: O0OooūO0Oooېū */
    public static Object m10968O0OooO0Ooo(Iterator it, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(it);
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5160O0oOoO0oOo);
        while (it.hasNext()) {
            Object next = it.next();
            if (interfaceC5160O0oOoO0oOo.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static Object m10969O0o00O0o00(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static Object m10970O0o0OO0o0O(Iterator it, Object obj) {
        return it.hasNext() ? m10969O0o00O0o00(it) : obj;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static Object m10971O0o0oO0o0o(Iterator it, Object obj) {
        return it.hasNext() ? it.next() : obj;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static Object m10972O0oO0O0oO0(Iterator it) {
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected one element but was: <");
        sb.append(next);
        for (int i = 0; i < 4 && it.hasNext(); i++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append(Typography.greater);
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static int m10973O0oOOO0oOO(Iterator it, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
        AbstractC5159O0oOOO0oOO.m10692O0o00O0o00(interfaceC5160O0oOoO0oOo, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (interfaceC5160O0oOoO0oOo.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static Object m10974O0oOoO0oOo(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static boolean m10975O0oo0O0oo0(Iterator it, Collection collection) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static AbstractC5226o0O0oo0O0o m10976O0oooO0ooo(Object obj) {
        return new oOOoooOOoo(obj);
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static boolean m10977O0ooO0oo(Iterator it, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5160O0oOoO0oOo);
        boolean z = false;
        while (it.hasNext()) {
            if (interfaceC5160O0oOoO0oOo.apply(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: oOOooşoOOooವş */
    public static boolean m10978oOOoooOOoo(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static void m10979oOoOoOoO(Iterator it) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static boolean m10980oOooOoOooO(Collection collection, Iterator it) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(collection);
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static boolean m10981oOooooOooo(Iterator it, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
        return m10973O0oOOO0oOO(it, interfaceC5160O0oOoO0oOo) != -1;
    }
}
