package p286oOoooOoo;

import android.util.Log;
import androidx.camera.view.AbstractC1783O0oooO0ooo;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p225o0oOOo0oOO.oOOoooOOoo;
import p225o0oOOo0oOO.oOoOoOoO;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;
import p286oOoooOoo.C6548O0oO0O0oO0;

/* renamed from: oOooɪoOooӒɪ.O0oO0űO0oO0ƙű */
/* loaded from: classes5.dex */
public class C6548O0oO0O0oO0 implements oOOoooOOoo, p204o0OOo0OO.oOooOoOooO {

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final InterfaceC6468oOooooOooo f18320O0Oo0O0Oo0 = new InterfaceC6468oOooooOooo() { // from class: oOooɪoOooӒɪ.O0OooūO0Oooېū
        @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };

    /* renamed from: O000oŠO000o͗Š */
    public Set f18321O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C6554O0oooO0ooo f18322O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final AtomicReference f18323O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final O0Oo0O0Oo0 f18324O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş */
    public final List f18325oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Map f18326oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Map f18327oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final Map f18328oOooooOooo;

    /* renamed from: oOooɪoOooӒɪ.O0oO0űO0oO0ƙű$oOoooĚoOoooюĚ */
    public static final class C6549oOooooOooo {

        /* renamed from: oOooOęoOooOၑę */
        public final Executor f18331oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final List f18332oOooooOooo = new ArrayList();

        /* renamed from: oOoOŞoOoO๓Ş */
        public final List f18330oOoOoOoO = new ArrayList();

        /* renamed from: oOOooşoOOooವş */
        public O0Oo0O0Oo0 f18329oOOoooOOoo = O0Oo0O0Oo0.f18313oOooOoOooO;

        public C6549oOooooOooo(Executor executor) {
            this.f18331oOooOoOooO = executor;
        }

        /* renamed from: oOooOęoOooOၑę */
        public static /* synthetic */ ComponentRegistrar m18241oOooOoOooO(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        /* renamed from: O000oŠO000o͗Š */
        public C6548O0oO0O0oO0 m18242O000oO000o() {
            return new C6548O0oO0O0oO0(this.f18331oOooOoOooO, this.f18332oOooooOooo, this.f18330oOoOoOoO, this.f18329oOOoooOOoo);
        }

        /* renamed from: O00ooťO00ooӂť */
        public C6549oOooooOooo m18243O00ooO00oo(O0Oo0O0Oo0 o0Oo0O0Oo0) {
            this.f18329oOOoooOOoo = o0Oo0O0Oo0;
            return this;
        }

        /* renamed from: oOOooşoOOooವş */
        public C6549oOooooOooo m18244oOOoooOOoo(Collection collection) {
            this.f18332oOooooOooo.addAll(collection);
            return this;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public C6549oOooooOooo m18245oOoOoOoO(final ComponentRegistrar componentRegistrar) {
            this.f18332oOooooOooo.add(new InterfaceC6468oOooooOooo() { // from class: oOooɪoOooӒɪ.O0oOOŲO0oOOࢲŲ
                @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
                public final Object get() {
                    return C6548O0oO0O0oO0.C6549oOooooOooo.m18241oOooOoOooO(componentRegistrar);
                }
            });
            return this;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public C6549oOooooOooo m18246oOooooOooo(C6559oOoOoOoO c6559oOoOoOoO) {
            this.f18330oOoOoOoO.add(c6559oOoOoOoO);
            return this;
        }
    }

    public /* synthetic */ C6548O0oO0O0oO0(Executor executor, Iterable iterable, Collection collection, O0Oo0O0Oo0 o0Oo0O0Oo0, oOooOoOooO oooooooooo) {
        this(executor, iterable, collection, o0Oo0O0Oo0);
    }

    /* renamed from: O0OooūO0Oooېū */
    public static /* synthetic */ Object m18226O0OooO0Ooo(C6548O0oO0O0oO0 c6548O0oO0O0oO0, C6559oOoOoOoO c6559oOoOoOoO) {
        c6548O0oO0O0oO0.getClass();
        return c6559oOoOoOoO.m18307O0OOoO0OOo().mo85oOooOoOooO(new C6558OoO0OoO0(c6559oOoOoOoO, c6548O0oO0O0oO0));
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static C6549oOooooOooo m18229O0o0oO0o0o(Executor executor) {
        return new C6549oOooooOooo(executor);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static List m18230O0oo0O0oo0(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @Override // p286oOoooOoo.oOOoooOOoo
    /* renamed from: O00ooťO00ooӂť */
    public synchronized InterfaceC6468oOooooOooo mo18231O00ooO00oo(C6557Oo0oOOo0oO c6557Oo0oOOo0oO) {
        Oo0o0Oo0o0.m18286oOoOoOoO(c6557Oo0oOOo0oO, "Null interface requested.");
        return (InterfaceC6468oOooooOooo) this.f18328oOooooOooo.get(c6557Oo0oOOo0oO);
    }

    @Override // p286oOoooOoo.oOOoooOOoo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public synchronized InterfaceC6468oOooooOooo mo18232O0O0oO0O0o(C6557Oo0oOOo0oO c6557Oo0oOOo0oO) {
        OOo0OOo0 oOo0OOo0 = (OOo0OOo0) this.f18326oOoOoOoO.get(c6557Oo0oOOo0oO);
        if (oOo0OOo0 != null) {
            return oOo0OOo0;
        }
        return f18320O0Oo0O0Oo0;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public final void m18233O0oO0O0oO0(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f18325oOOoooOOoo.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((InterfaceC6468oOooooOooo) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f18324O0OOoO0OOo.mo522oOooOoOooO(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Object[] array = ((C6559oOoOoOoO) it2.next()).m18309O0OooO0Ooo().toArray();
                int length = array.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        Object obj = array[i];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f18321O000oO000o.contains(obj.toString())) {
                                it2.remove();
                                break;
                            }
                            this.f18321O000oO000o.add(obj.toString());
                        }
                        i++;
                    }
                }
            }
            if (this.f18327oOooOoOooO.isEmpty()) {
                AbstractC6551O0oOoO0oOo.m18248oOooOoOooO(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f18327oOooOoOooO.keySet());
                arrayList2.addAll(list);
                AbstractC6551O0oOoO0oOo.m18248oOooOoOooO(arrayList2);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final C6559oOoOoOoO c6559oOoOoOoO = (C6559oOoOoOoO) it3.next();
                this.f18327oOooOoOooO.put(c6559oOoOoOoO, new OOOoOOOo(new InterfaceC6468oOooooOooo() { // from class: oOooɪoOooӒɪ.O0o00ŬO0o00̹Ŭ
                    @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
                    public final Object get() {
                        return C6548O0oO0O0oO0.m18226O0OooO0Ooo(this.f18314oOooOoOooO, c6559oOoOoOoO);
                    }
                }));
            }
            arrayList.addAll(m18238OOOoOOOo(list));
            arrayList.addAll(m18239OOo0OOo0());
            m18236O0oooO0ooo();
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        m18237O0ooO0oo();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final void m18234O0oOOO0oOO(Map map, boolean z) {
        for (Map.Entry entry : map.entrySet()) {
            C6559oOoOoOoO c6559oOoOoOoO = (C6559oOoOoOoO) entry.getKey();
            InterfaceC6468oOooooOooo interfaceC6468oOooooOooo = (InterfaceC6468oOooooOooo) entry.getValue();
            if (c6559oOoOoOoO.m18311O0oO0O0oO0() || (c6559oOoOoOoO.m18312O0oOOO0oOO() && z)) {
                interfaceC6468oOooooOooo.get();
            }
        }
        this.f18322O00ooO00oo.m18274oOoOoOoO();
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public void m18235O0oOoO0oOo(boolean z) {
        HashMap map;
        if (AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.f18323O0O0oO0O0o, null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.f18327oOooOoOooO);
            }
            m18234O0oOOO0oOO(map, z);
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public final void m18236O0oooO0ooo() {
        for (C6559oOoOoOoO c6559oOoOoOoO : this.f18327oOooOoOooO.keySet()) {
            for (C6553O0oo0O0oo0 c6553O0oo0O0oo0 : c6559oOoOoOoO.m18306O0O0oO0O0o()) {
                if (c6553O0oo0O0oo0.m18268O0O0oO0O0o() && !this.f18326oOoOoOoO.containsKey(c6553O0oo0O0oo0.m18270oOoOoOoO())) {
                    this.f18326oOoOoOoO.put(c6553O0oo0O0oo0.m18270oOoOoOoO(), OOo0OOo0.m18275oOooooOooo(Collections.EMPTY_SET));
                } else if (this.f18328oOooooOooo.containsKey(c6553O0oo0O0oo0.m18270oOoOoOoO())) {
                    continue;
                } else {
                    if (c6553O0oo0O0oo0.m18267O00ooO00oo()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", c6559oOoOoOoO, c6553O0oo0O0oo0.m18270oOoOoOoO()));
                    }
                    if (!c6553O0oo0O0oo0.m18268O0O0oO0O0o()) {
                        this.f18328oOooooOooo.put(c6553O0oo0O0oo0.m18270oOoOoOoO(), C6556Oo0OoOo0Oo.m18279O000oO000o());
                    }
                }
            }
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public final void m18237O0ooO0oo() {
        Boolean bool = (Boolean) this.f18323O0O0oO0O0o.get();
        if (bool != null) {
            m18234O0oOOO0oOO(this.f18327oOooOoOooO, bool.booleanValue());
        }
    }

    /* renamed from: OOOoźOOOoօź */
    public final List m18238OOOoOOOo(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C6559oOoOoOoO c6559oOoOoOoO = (C6559oOoOoOoO) it.next();
            if (c6559oOoOoOoO.m18313O0oOoO0oOo()) {
                final InterfaceC6468oOooooOooo interfaceC6468oOooooOooo = (InterfaceC6468oOooooOooo) this.f18327oOooOoOooO.get(c6559oOoOoOoO);
                for (C6557Oo0oOOo0oO c6557Oo0oOOo0oO : c6559oOoOoOoO.m18309O0OooO0Ooo()) {
                    if (this.f18328oOooooOooo.containsKey(c6557Oo0oOOo0oO)) {
                        final C6556Oo0OoOo0Oo c6556Oo0OoOo0Oo = (C6556Oo0OoOo0Oo) ((InterfaceC6468oOooooOooo) this.f18328oOooooOooo.get(c6557Oo0oOOo0oO));
                        arrayList.add(new Runnable() { // from class: oOooɪoOooӒɪ.O0o0OŮO0o0OࢎŮ
                            @Override // java.lang.Runnable
                            public final void run() {
                                c6556Oo0OoOo0Oo.m18284O0O0oO0O0o(interfaceC6468oOooooOooo);
                            }
                        });
                    } else {
                        this.f18328oOooooOooo.put(c6557Oo0oOOo0oO, interfaceC6468oOooooOooo);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public final List m18239OOo0OOo0() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f18327oOooOoOooO.entrySet()) {
            C6559oOoOoOoO c6559oOoOoOoO = (C6559oOoOoOoO) entry.getKey();
            if (!c6559oOoOoOoO.m18313O0oOoO0oOo()) {
                InterfaceC6468oOooooOooo interfaceC6468oOooooOooo = (InterfaceC6468oOooooOooo) entry.getValue();
                for (C6557Oo0oOOo0oO c6557Oo0oOOo0oO : c6559oOoOoOoO.m18309O0OooO0Ooo()) {
                    if (!map.containsKey(c6557Oo0oOOo0oO)) {
                        map.put(c6557Oo0oOOo0oO, new HashSet());
                    }
                    ((Set) map.get(c6557Oo0oOOo0oO)).add(interfaceC6468oOooooOooo);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f18326oOoOoOoO.containsKey(entry2.getKey())) {
                final OOo0OOo0 oOo0OOo0 = (OOo0OOo0) this.f18326oOoOoOoO.get(entry2.getKey());
                for (final InterfaceC6468oOooooOooo interfaceC6468oOooooOooo2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: oOooɪoOooӒɪ.O0o0oůO0o0oͻů
                        @Override // java.lang.Runnable
                        public final void run() {
                            oOo0OOo0.m18278oOooOoOooO(interfaceC6468oOooooOooo2);
                        }
                    });
                }
            } else {
                this.f18326oOoOoOoO.put((C6557Oo0oOOo0oO) entry2.getKey(), OOo0OOo0.m18275oOooooOooo((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // p286oOoooOoo.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public p233o0ooo0oo.oOooOoOooO mo18240oOoOoOoO(C6557Oo0oOOo0oO c6557Oo0oOOo0oO) {
        InterfaceC6468oOooooOooo interfaceC6468oOooooOoooMo18231O00ooO00oo = mo18231O00ooO00oo(c6557Oo0oOOo0oO);
        return interfaceC6468oOooooOoooMo18231O00ooO00oo == null ? C6556Oo0OoOo0Oo.m18279O000oO000o() : interfaceC6468oOooooOoooMo18231O00ooO00oo instanceof C6556Oo0OoOo0Oo ? (C6556Oo0OoOo0Oo) interfaceC6468oOooooOoooMo18231O00ooO00oo : C6556Oo0OoOo0Oo.m18280O00ooO00oo(interfaceC6468oOooooOoooMo18231O00ooO00oo);
    }

    public C6548O0oO0O0oO0(Executor executor, Iterable iterable, Collection collection, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this.f18327oOooOoOooO = new HashMap();
        this.f18328oOooooOooo = new HashMap();
        this.f18326oOoOoOoO = new HashMap();
        this.f18321O000oO000o = new HashSet();
        this.f18323O0O0oO0O0o = new AtomicReference();
        C6554O0oooO0ooo c6554O0oooO0ooo = new C6554O0oooO0ooo(executor);
        this.f18322O00ooO00oo = c6554O0oooO0ooo;
        this.f18324O0OOoO0OOo = o0Oo0O0Oo0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C6559oOoOoOoO.m18301O0oo0O0oo0(c6554O0oooO0ooo, C6554O0oooO0ooo.class, oOOoooOOoo.class, oOoOoOoO.class));
        arrayList.add(C6559oOoOoOoO.m18301O0oo0O0oo0(this, p204o0OOo0OO.oOooOoOooO.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C6559oOoOoOoO c6559oOoOoOoO = (C6559oOoOoOoO) it.next();
            if (c6559oOoOoOoO != null) {
                arrayList.add(c6559oOoOoOoO);
            }
        }
        this.f18325oOOoooOOoo = m18230O0oo0O0oo0(iterable);
        m18233O0oO0O0oO0(arrayList);
    }
}
