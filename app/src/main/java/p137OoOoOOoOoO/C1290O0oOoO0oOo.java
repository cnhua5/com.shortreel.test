package p137OoOoOOoOoO;

import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: OoOoOƓOoOoOಢƓ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1290O0oOoO0oOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0ooO0oo f3935oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f3936oOooooOooo;

    /* renamed from: OoOoOƓOoOoOಢƓ.O0oOoųO0oOoৈų$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Map f3937oOooOoOooO = new HashMap();

        /* renamed from: OoOoOƓOoOoOಢƓ.O0oOoųO0oOoৈų$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public static class C0048oOooOoOooO {

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final List f3938oOooOoOooO;

            public C0048oOooOoOooO(List list) {
                this.f3938oOooOoOooO = list;
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m3299oOoOoOoO(Class cls, List list) {
            if (((C0048oOooOoOooO) this.f3937oOooOoOooO.put(cls, new C0048oOooOoOooO(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m3300oOooOoOooO() {
            this.f3937oOooOoOooO.clear();
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public List m3301oOooooOooo(Class cls) {
            C0048oOooOoOooO c0048oOooOoOooO = (C0048oOooOoOooO) this.f3937oOooOoOooO.get(cls);
            if (c0048oOooOoOooO == null) {
                return null;
            }
            return c0048oOooOoOooO.f3938oOooOoOooO;
        }
    }

    public C1290O0oOoO0oOo(Pools.Pool pool) {
        this(new O0ooO0oo(pool));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Class m3294oOooooOooo(Object obj) {
        return obj.getClass();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final synchronized List m3295O000oO000o(Class cls) {
        List listM3301oOooooOooo;
        listM3301oOooooOooo = this.f3936oOooooOooo.m3301oOooooOooo(cls);
        if (listM3301oOooooOooo == null) {
            listM3301oOooooOooo = Collections.unmodifiableList(this.f3935oOooOoOooO.m3307O000oO000o(cls));
            this.f3936oOooooOooo.m3299oOoOoOoO(cls, listM3301oOooooOooo);
        }
        return listM3301oOooooOooo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public List m3296oOOoooOOoo(Object obj) {
        List listM3295O000oO000o = m3295O000oO000o(m3294oOooooOooo(obj));
        if (listM3295O000oO000o.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(obj);
        }
        int size = listM3295O000oO000o.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            InterfaceC1288O0oO0O0oO0 interfaceC1288O0oO0O0oO0 = (InterfaceC1288O0oO0O0oO0) listM3295O000oO000o.get(i);
            if (interfaceC1288O0oO0O0oO0.mo3244oOooooOooo(obj)) {
                if (z) {
                    arrayList = new ArrayList(size - i);
                    z = false;
                }
                arrayList.add(interfaceC1288O0oO0O0oO0);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(obj, listM3295O000oO000o);
        }
        return arrayList;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized List m3297oOoOoOoO(Class cls) {
        return this.f3935oOooOoOooO.m3308O0O0oO0O0o(cls);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void m3298oOooOoOooO(Class cls, Class cls2, InterfaceC1289O0oOOO0oOO interfaceC1289O0oOOO0oOO) {
        this.f3935oOooOoOooO.m3312oOooooOooo(cls, cls2, interfaceC1289O0oOOO0oOO);
        this.f3936oOooooOooo.m3300oOooOoOooO();
    }

    public C1290O0oOoO0oOo(O0ooO0oo o0ooO0oo) {
        this.f3936oOooooOooo = new oOooOoOooO();
        this.f3935oOooOoOooO = o0ooO0oo;
    }
}
