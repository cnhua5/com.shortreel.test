package p286oOoooOoo;

import com.google.firebase.components.DependencyCycleException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: oOooɪoOooӒɪ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC6551O0oOoO0oOo {

    /* renamed from: oOooɪoOooӒɪ.O0oOoųO0oOoৈų$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final C6557Oo0oOOo0oO f18334oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean f18335oOooooOooo;

        public boolean equals(Object obj) {
            if (obj instanceof oOoOoOoO) {
                oOoOoOoO oooooooo = (oOoOoOoO) obj;
                if (oooooooo.f18334oOooOoOooO.equals(this.f18334oOooOoOooO) && oooooooo.f18335oOooooOooo == this.f18335oOooooOooo) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f18334oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f18335oOooooOooo).hashCode();
        }

        public oOoOoOoO(C6557Oo0oOOo0oO c6557Oo0oOOo0oO, boolean z) {
            this.f18334oOooOoOooO = c6557Oo0oOOo0oO;
            this.f18335oOooooOooo = z;
        }
    }

    /* renamed from: oOooɪoOooӒɪ.O0oOoųO0oOoৈų$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C6552oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final C6559oOoOoOoO f18337oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Set f18338oOooooOooo = new HashSet();

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final Set f18336oOoOoOoO = new HashSet();

        public C6552oOooooOooo(C6559oOoOoOoO c6559oOoOoOoO) {
            this.f18337oOooOoOooO = c6559oOoOoOoO;
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean m18251O000oO000o() {
            return this.f18338oOooooOooo.isEmpty();
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public boolean m18252O00ooO00oo() {
            return this.f18336oOoOoOoO.isEmpty();
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public void m18253O0O0oO0O0o(C6552oOooooOooo c6552oOooooOooo) {
            this.f18336oOoOoOoO.remove(c6552oOooooOooo);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public Set m18254oOOoooOOoo() {
            return this.f18338oOooooOooo;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public C6559oOoOoOoO m18255oOoOoOoO() {
            return this.f18337oOooOoOooO;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m18256oOooOoOooO(C6552oOooooOooo c6552oOooooOooo) {
            this.f18338oOooooOooo.add(c6552oOooooOooo);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m18257oOooooOooo(C6552oOooooOooo c6552oOooooOooo) {
            this.f18336oOoOoOoO.add(c6552oOooooOooo);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Set m18247oOoOoOoO(List list) {
        Set<C6552oOooooOooo> set;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (C6552oOooooOooo c6552oOooooOooo : (Set) it2.next()) {
                        for (C6553O0oo0O0oo0 c6553O0oo0O0oo0 : c6552oOooooOooo.m18255oOoOoOoO().m18306O0O0oO0O0o()) {
                            if (c6553O0oo0O0oo0.m18266O000oO000o() && (set = (Set) map.get(new oOoOoOoO(c6553O0oo0O0oo0.m18270oOoOoOoO(), c6553O0oo0O0oo0.m18268O0O0oO0O0o()))) != null) {
                                for (C6552oOooooOooo c6552oOooooOooo2 : set) {
                                    c6552oOooooOooo.m18256oOooOoOooO(c6552oOooooOooo2);
                                    c6552oOooooOooo2.m18257oOooooOooo(c6552oOooooOooo);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            C6559oOoOoOoO c6559oOoOoOoO = (C6559oOoOoOoO) it.next();
            C6552oOooooOooo c6552oOooooOooo3 = new C6552oOooooOooo(c6559oOoOoOoO);
            for (C6557Oo0oOOo0oO c6557Oo0oOOo0oO : c6559oOoOoOoO.m18309O0OooO0Ooo()) {
                oOoOoOoO oooooooo = new oOoOoOoO(c6557Oo0oOOo0oO, !c6559oOoOoOoO.m18313O0oOoO0oOo());
                if (!map.containsKey(oooooooo)) {
                    map.put(oooooooo, new HashSet());
                }
                Set set2 = (Set) map.get(oooooooo);
                if (!set2.isEmpty() && !oooooooo.f18335oOooooOooo) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", c6557Oo0oOOo0oO));
                }
                set2.add(c6552oOooooOooo3);
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m18248oOooOoOooO(List list) {
        Set<C6552oOooooOooo> setM18247oOoOoOoO = m18247oOoOoOoO(list);
        Set setM18249oOooooOooo = m18249oOooooOooo(setM18247oOoOoOoO);
        int i = 0;
        while (!setM18249oOooooOooo.isEmpty()) {
            C6552oOooooOooo c6552oOooooOooo = (C6552oOooooOooo) setM18249oOooooOooo.iterator().next();
            setM18249oOooooOooo.remove(c6552oOooooOooo);
            i++;
            for (C6552oOooooOooo c6552oOooooOooo2 : c6552oOooooOooo.m18254oOOoooOOoo()) {
                c6552oOooooOooo2.m18253O0O0oO0O0o(c6552oOooooOooo);
                if (c6552oOooooOooo2.m18252O00ooO00oo()) {
                    setM18249oOooooOooo.add(c6552oOooooOooo2);
                }
            }
        }
        if (i == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (C6552oOooooOooo c6552oOooooOooo3 : setM18247oOoOoOoO) {
            if (!c6552oOooooOooo3.m18252O00ooO00oo() && !c6552oOooooOooo3.m18251O000oO000o()) {
                arrayList.add(c6552oOooooOooo3.m18255oOoOoOoO());
            }
        }
        throw new DependencyCycleException(arrayList);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Set m18249oOooooOooo(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C6552oOooooOooo c6552oOooooOooo = (C6552oOooooOooo) it.next();
            if (c6552oOooooOooo.m18252O00ooO00oo()) {
                hashSet.add(c6552oOooooOooo);
            }
        }
        return hashSet;
    }
}
