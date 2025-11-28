package p232o0ooo0oo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: o0ooɜo0ooșɜ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6439O0OooO0Ooo implements Iterable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Object f17571oOOoooOOoo = new Object();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Map f17568O000oO000o = new HashMap();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Set f17569O00ooO00oo = Collections.EMPTY_SET;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public List f17570O0O0oO0O0o = Collections.EMPTY_LIST;

    public Set elementSet() {
        Set set;
        synchronized (this.f17571oOOoooOOoo) {
            set = this.f17569O00ooO00oo;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it;
        synchronized (this.f17571oOOoooOOoo) {
            it = this.f17570O0O0oO0O0o.iterator();
        }
        return it;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m17377oOoOoOoO(Object obj) {
        synchronized (this.f17571oOOoooOOoo) {
            try {
                Integer num = (Integer) this.f17568O000oO000o.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f17570O0O0oO0O0o);
                arrayList.remove(obj);
                this.f17570O0O0oO0O0o = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f17568O000oO000o.remove(obj);
                    HashSet hashSet = new HashSet(this.f17569O00ooO00oo);
                    hashSet.remove(obj);
                    this.f17569O00ooO00oo = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f17568O000oO000o.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m17378oOooOoOooO(Object obj) {
        synchronized (this.f17571oOOoooOOoo) {
            try {
                ArrayList arrayList = new ArrayList(this.f17570O0O0oO0O0o);
                arrayList.add(obj);
                this.f17570O0O0oO0O0o = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f17568O000oO000o.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f17569O00ooO00oo);
                    hashSet.add(obj);
                    this.f17569O00ooO00oo = Collections.unmodifiableSet(hashSet);
                }
                this.f17568O000oO000o.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m17379oOooooOooo(Object obj) {
        int iIntValue;
        synchronized (this.f17571oOOoooOOoo) {
            try {
                iIntValue = this.f17568O000oO000o.containsKey(obj) ? ((Integer) this.f17568O000oO000o.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }
}
