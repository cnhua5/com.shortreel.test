package p286oOoooOoo;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;

/* renamed from: oOooɪoOooӒɪ.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes5.dex */
public class OOo0OOo0 implements InterfaceC6468oOooooOooo {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public volatile Set f18350oOooooOooo = null;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public volatile Set f18349oOooOoOooO = Collections.newSetFromMap(new ConcurrentHashMap());

    public OOo0OOo0(Collection collection) {
        this.f18349oOooOoOooO.addAll(collection);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static OOo0OOo0 m18275oOooooOooo(Collection collection) {
        return new OOo0OOo0((Set) collection);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final synchronized void m18276oOOoooOOoo() {
        try {
            Iterator it = this.f18349oOooOoOooO.iterator();
            while (it.hasNext()) {
                this.f18350oOooooOooo.add(((InterfaceC6468oOooooOooo) it.next()).get());
            }
            this.f18349oOooOoOooO = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Set get() {
        if (this.f18350oOooooOooo == null) {
            synchronized (this) {
                try {
                    if (this.f18350oOooooOooo == null) {
                        this.f18350oOooooOooo = Collections.newSetFromMap(new ConcurrentHashMap());
                        m18276oOOoooOOoo();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f18350oOooooOooo);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void m18278oOooOoOooO(InterfaceC6468oOooooOooo interfaceC6468oOooooOooo) {
        try {
            if (this.f18350oOooooOooo == null) {
                this.f18349oOooOoOooO.add(interfaceC6468oOooooOooo);
            } else {
                this.f18350oOooooOooo.add(interfaceC6468oOooooOooo.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
