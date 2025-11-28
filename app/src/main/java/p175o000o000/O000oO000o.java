package p175o000o000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;

/* renamed from: o000ơo000ࠦơ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public class O000oO000o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f16125oOooOoOooO = new ArrayList();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f16126oOooooOooo = new HashMap();

    /* renamed from: o000ơo000ࠦơ.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final InterfaceC1193O0OooO0Ooo f16127oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Class f16128oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Class f16129oOooooOooo;

        public oOooOoOooO(Class cls, Class cls2, InterfaceC1193O0OooO0Ooo interfaceC1193O0OooO0Ooo) {
            this.f16128oOooOoOooO = cls;
            this.f16129oOooooOooo = cls2;
            this.f16127oOoOoOoO = interfaceC1193O0OooO0Ooo;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean m16009oOooOoOooO(Class cls, Class cls2) {
            return this.f16128oOooOoOooO.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f16129oOooooOooo);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized void m16004O000oO000o(List list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f16125oOooOoOooO);
            this.f16125oOooOoOooO.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f16125oOooOoOooO.add((String) it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f16125oOooOoOooO.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized List m16005oOOoooOOoo(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f16125oOooOoOooO.iterator();
        while (it.hasNext()) {
            List<oOooOoOooO> list = (List) this.f16126oOooooOooo.get((String) it.next());
            if (list != null) {
                for (oOooOoOooO oooooooooo : list) {
                    if (oooooooooo.m16009oOooOoOooO(cls, cls2) && !arrayList.contains(oooooooooo.f16129oOooooOooo)) {
                        arrayList.add(oooooooooo.f16129oOooooOooo);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final synchronized List m16006oOoOoOoO(String str) {
        List arrayList;
        try {
            if (!this.f16125oOooOoOooO.contains(str)) {
                this.f16125oOooOoOooO.add(str);
            }
            arrayList = (List) this.f16126oOooooOooo.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f16126oOooooOooo.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void m16007oOooOoOooO(String str, InterfaceC1193O0OooO0Ooo interfaceC1193O0OooO0Ooo, Class cls, Class cls2) {
        m16006oOoOoOoO(str).add(new oOooOoOooO(cls, cls2, interfaceC1193O0OooO0Ooo));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized List m16008oOooooOooo(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f16125oOooOoOooO.iterator();
        while (it.hasNext()) {
            List<oOooOoOooO> list = (List) this.f16126oOooooOooo.get((String) it.next());
            if (list != null) {
                for (oOooOoOooO oooooooooo : list) {
                    if (oooooooooo.m16009oOooOoOooO(cls, cls2)) {
                        arrayList.add(oooooooooo.f16127oOoOoOoO);
                    }
                }
            }
        }
        return arrayList;
    }
}
