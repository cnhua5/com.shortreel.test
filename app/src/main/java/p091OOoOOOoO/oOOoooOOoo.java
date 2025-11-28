package p091OOoOOOoO;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import p070OOOOoOOOOo.oOoOoOoO;
import p322ooOoooOo.oOooOoOooO;

/* renamed from: OOoOΏOOoOဤΏ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOOoooOOoo implements oOoOoOoO, p070OOOOoOOOOo.oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public volatile boolean f2442O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public List f2443oOOoooOOoo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m1891O0O0oO0O0o(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                ((oOoOoOoO) it.next()).dispose();
            } catch (Throwable th) {
                oOooOoOooO.m19025oOooooOooo(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw io.reactivex.rxjava3.internal.util.oOOoooOOoo.m13948O00ooO00oo((Throwable) arrayList.get(0));
        }
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
        if (this.f2442O000oO000o) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f2442O000oO000o) {
                    return;
                }
                this.f2442O000oO000o = true;
                List list = this.f2443oOOoooOOoo;
                this.f2443oOOoooOOoo = null;
                m1891O0O0oO0O0o(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        return this.f2442O000oO000o;
    }

    @Override // p070OOOOoOOOOo.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo1518oOoOoOoO(oOoOoOoO oooooooo) {
        Objects.requireNonNull(oooooooo, "d is null");
        if (!this.f2442O000oO000o) {
            synchronized (this) {
                try {
                    if (!this.f2442O000oO000o) {
                        List linkedList = this.f2443oOOoooOOoo;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f2443oOOoooOOoo = linkedList;
                        }
                        linkedList.add(oooooooo);
                        return true;
                    }
                } finally {
                }
            }
        }
        oooooooo.dispose();
        return false;
    }

    @Override // p070OOOOoOOOOo.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo1519oOooOoOooO(oOoOoOoO oooooooo) {
        if (!mo1520oOooooOooo(oooooooo)) {
            return false;
        }
        oooooooo.dispose();
        return true;
    }

    @Override // p070OOOOoOOOOo.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo1520oOooooOooo(oOoOoOoO oooooooo) {
        Objects.requireNonNull(oooooooo, "Disposable item is null");
        if (this.f2442O000oO000o) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f2442O000oO000o) {
                    return false;
                }
                List list = this.f2443oOOoooOOoo;
                if (list != null && list.remove(oooooooo)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }
}
