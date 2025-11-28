package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.base.InterfaceC5160O0oOoO0oOo;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.SortedSet;

/* renamed from: com.google.common.collect.OoO0ƊOoO0јƊ */
/* loaded from: classes5.dex */
public abstract class AbstractC5197OoO0OoO0 {
    /* renamed from: O000oŠO000o͗Š */
    public static Object m10984O000oO000o(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return obj;
            }
            if (iterable instanceof List) {
                return m10985O00ooO00oo((List) iterable);
            }
            if (iterable instanceof SortedSet) {
                return ((SortedSet) iterable).last();
            }
        }
        return AbstractC5194OoO0oOoO0o.m10970O0o0OO0o0O(iterable.iterator(), obj);
    }

    /* renamed from: O00ooťO00ooӂť */
    public static Object m10985O00ooO00oo(List list) {
        return list.get(list.size() - 1);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static Object m10986O0O0oO0O0o(Iterable iterable) {
        return AbstractC5194OoO0oOoO0o.m10972O0oO0O0oO0(iterable.iterator());
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static boolean m10987O0OOoO0OOo(Iterable iterable, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? m10988O0Oo0O0Oo0((List) iterable, (InterfaceC5160O0oOoO0oOo) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5160O0oOoO0oOo)) : AbstractC5194OoO0oOoO0o.m10977O0ooO0oo(iterable.iterator(), interfaceC5160O0oOoO0oOo);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static boolean m10988O0Oo0O0Oo0(List list, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            Object obj = list.get(i);
            if (!interfaceC5160O0oOoO0oOo.apply(obj)) {
                if (i > i2) {
                    try {
                        list.set(i2, obj);
                    } catch (IllegalArgumentException unused) {
                        m10989O0OooO0Ooo(list, interfaceC5160O0oOoO0oOo, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        m10989O0OooO0Ooo(list, interfaceC5160O0oOoO0oOo, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static void m10989O0OooO0Ooo(List list, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (interfaceC5160O0oOoO0oOo.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static Object[] m10990O0o00O0o00(Iterable iterable) {
        return m10994oOooooOooo(iterable).toArray();
    }

    /* renamed from: oOOooşoOOooವş */
    public static Object m10991oOOoooOOoo(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return iterable instanceof SortedSet ? ((SortedSet) iterable).last() : AbstractC5194OoO0oOoO0o.m10969O0o00O0o00(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return m10985O00ooO00oo(list);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static Object m10992oOoOoOoO(Iterable iterable, Object obj) {
        return AbstractC5194OoO0oOoO0o.m10971O0o0oO0o0o(iterable.iterator(), obj);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static boolean m10993oOooOoOooO(Iterable iterable, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
        return AbstractC5194OoO0oOoO0o.m10981oOooooOooo(iterable.iterator(), interfaceC5160O0oOoO0oOo);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static Collection m10994oOooooOooo(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : OoOO0OoOO0.m10996O00ooO00oo(iterable.iterator());
    }
}
