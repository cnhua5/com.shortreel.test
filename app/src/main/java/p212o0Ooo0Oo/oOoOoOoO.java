package p212o0Ooo0Oo;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;
import p221o0o0o0o0.AbstractC6418oOooooOooo;

/* renamed from: o0OoΥo0OoࢍΥ.oOoOŞoOoO๓Ş */
/* loaded from: classes8.dex */
public class oOoOoOoO {

    /* renamed from: O0oooŷO0oooـŷ */
    public static volatile oOoOoOoO f17296O0oooO0ooo;

    /* renamed from: OOOoźOOOoօź */
    public static final oOOoooOOoo f17297OOOoOOOo = new oOOoooOOoo();

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static final Map f17298OOo0OOo0 = new HashMap();

    /* renamed from: O000oŠO000o͗Š */
    public final O0O0oO0O0o f17299O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final O0o00O0o00 f17300O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final RunnableC6386oOooooOooo f17301O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final RunnableC6385oOooOoOooO f17302O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final C6382O0oOOO0oOO f17303O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final ExecutorService f17304O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final boolean f17305O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final boolean f17306O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public final boolean f17307O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public final boolean f17308O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final boolean f17309O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public final boolean f17310O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final int f17311O0oo0O0oo0;

    /* renamed from: O0ooŵO0ooॷŵ */
    public final O00ooO00oo f17312O0ooO0oo;

    /* renamed from: oOOooşoOOooವş */
    public final ThreadLocal f17313oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Map f17314oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Map f17315oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final Map f17316oOooooOooo;

    /* renamed from: o0OoΥo0OoࢍΥ.oOoOŞoOoO๓Ş$oOoOŞoOoO๓Ş */
    public static final class C0691oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š */
        public Object f17317O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public boolean f17318O00ooO00oo;

        /* renamed from: oOOooşoOOooವş */
        public C6383O0oOoO0oOo f17319oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean f17320oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final List f17321oOooOoOooO = new ArrayList();

        /* renamed from: oOoooĚoOoooюĚ */
        public boolean f17322oOooooOooo;
    }

    /* renamed from: o0OoΥo0OoࢍΥ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę */
    public class oOooOoOooO extends ThreadLocal {
        public oOooOoOooO() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: oOooOęoOooOၑę */
        public C0691oOoOoOoO initialValue() {
            return new C0691oOoOoOoO();
        }
    }

    /* renamed from: o0OoΥo0OoࢍΥ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ */
    public static /* synthetic */ class C6384oOooooOooo {

        /* renamed from: oOooOęoOooOၑę */
        public static final /* synthetic */ int[] f17324oOooOoOooO;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f17324oOooOoOooO = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17324oOooOoOooO[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17324oOooOoOooO[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17324oOooOoOooO[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17324oOooOoOooO[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public oOoOoOoO() {
        this(f17297OOOoOOOo);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static List m16988O0o00O0o00(Class cls) {
        List arrayList;
        Map map = f17298OOo0OOo0;
        synchronized (map) {
            try {
                arrayList = (List) map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        m16990oOooOoOooO(arrayList, superclass.getInterfaces());
                    }
                    f17298OOo0OOo0.put(cls, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static oOoOoOoO m16989oOoOoOoO() {
        oOoOoOoO oooooooo;
        oOoOoOoO oooooooo2 = f17296O0oooO0ooo;
        if (oooooooo2 != null) {
            return oooooooo2;
        }
        synchronized (oOoOoOoO.class) {
            try {
                oooooooo = f17296O0oooO0ooo;
                if (oooooooo == null) {
                    oooooooo = new oOoOoOoO();
                    f17296O0oooO0ooo = oooooooo;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooooooo;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static void m16990oOooOoOooO(List list, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m16990oOooOoOooO(list, cls.getInterfaces());
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public O00ooO00oo m16991O000oO000o() {
        return this.f17312O0ooO0oo;
    }

    /* renamed from: O00ooťO00ooӂť */
    public final void m16992O00ooO00oo(C6383O0oOoO0oOo c6383O0oOoO0oOo, Object obj, Throwable th) {
        if (!(obj instanceof C6380O0o0oO0o0o)) {
            if (this.f17305O0o00O0o00) {
                throw new EventBusException("Invoking subscriber failed", th);
            }
            if (this.f17306O0o0OO0o0O) {
                this.f17312O0ooO0oo.mo16964oOooooOooo(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + c6383O0oOoO0oOo.f17281oOooOoOooO.getClass(), th);
            }
            if (this.f17308O0oO0O0oO0) {
                m16997O0o0OO0o0O(new C6380O0o0oO0o0o(this, th, obj, c6383O0oOoO0oOo.f17281oOooOoOooO));
                return;
            }
            return;
        }
        if (this.f17306O0o0OO0o0O) {
            O00ooO00oo o00ooO00oo = this.f17312O0ooO0oo;
            Level level = Level.SEVERE;
            o00ooO00oo.mo16964oOooooOooo(level, "SubscriberExceptionEvent subscriber " + c6383O0oOoO0oOo.f17281oOooOoOooO.getClass() + " threw an exception", th);
            C6380O0o0oO0o0o c6380O0o0oO0o0o = (C6380O0o0oO0o0o) obj;
            this.f17312O0ooO0oo.mo16964oOooooOooo(level, "Initial event " + c6380O0o0oO0o0o.f17259oOoOoOoO + " caused exception in " + c6380O0o0oO0o0o.f17258oOOoooOOoo, c6380O0o0oO0o0o.f17261oOooooOooo);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void m16993O0O0oO0O0o(O0Oo0O0Oo0 o0Oo0O0Oo0) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object obj = o0Oo0O0Oo0.f17254oOooOoOooO;
        C6383O0oOoO0oOo c6383O0oOoO0oOo = o0Oo0O0Oo0.f17255oOooooOooo;
        O0Oo0O0Oo0.m16969oOooooOooo(o0Oo0O0Oo0);
        if (c6383O0oOoO0oOo.f17280oOoOoOoO) {
            m16994O0OOoO0OOo(c6383O0oOoO0oOo, obj);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public void m16994O0OOoO0OOo(C6383O0oOoO0oOo c6383O0oOoO0oOo, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            c6383O0oOoO0oOo.f17282oOooooOooo.f17266oOooOoOooO.invoke(c6383O0oOoO0oOo.f17281oOooOoOooO, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            m16992O00ooO00oo(c6383O0oOoO0oOo, obj, e2.getCause());
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final boolean m16995O0Oo0O0Oo0() {
        O0O0oO0O0o o0O0oO0O0o = this.f17299O000oO000o;
        return o0O0oO0O0o == null || o0O0oO0O0o.mo16966oOooOoOooO();
    }

    /* renamed from: O0OooūO0Oooېū */
    public synchronized boolean m16996O0OooO0Ooo(Object obj) {
        return this.f17316oOooooOooo.containsKey(obj);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void m16997O0o0OO0o0O(Object obj) {
        C0691oOoOoOoO c0691oOoOoOoO = (C0691oOoOoOoO) this.f17313oOOoooOOoo.get();
        List list = c0691oOoOoOoO.f17321oOooOoOooO;
        list.add(obj);
        if (c0691oOoOoOoO.f17322oOooooOooo) {
            return;
        }
        c0691oOoOoOoO.f17320oOoOoOoO = m16995O0Oo0O0Oo0();
        c0691oOoOoOoO.f17322oOooooOooo = true;
        if (c0691oOoOoOoO.f17318O00ooO00oo) {
            throw new EventBusException("Internal error. Abort state was not reset");
        }
        while (true) {
            try {
                if (list.isEmpty()) {
                    return;
                } else {
                    m16998O0o0oO0o0o(list.remove(0), c0691oOoOoOoO);
                }
            } finally {
                c0691oOoOoOoO.f17322oOooooOooo = false;
                c0691oOoOoOoO.f17320oOoOoOoO = false;
            }
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public final void m16998O0o0oO0o0o(Object obj, C0691oOoOoOoO c0691oOoOoOoO) {
        boolean zM16999O0oO0O0oO0;
        Class<?> cls = obj.getClass();
        if (this.f17310O0oOoO0oOo) {
            List listM16988O0o00O0o00 = m16988O0o00O0o00(cls);
            int size = listM16988O0o00O0o00.size();
            zM16999O0oO0O0oO0 = false;
            for (int i = 0; i < size; i++) {
                zM16999O0oO0O0oO0 |= m16999O0oO0O0oO0(obj, c0691oOoOoOoO, (Class) listM16988O0o00O0o00.get(i));
            }
        } else {
            zM16999O0oO0O0oO0 = m16999O0oO0O0oO0(obj, c0691oOoOoOoO, cls);
        }
        if (zM16999O0oO0O0oO0) {
            return;
        }
        if (this.f17307O0o0oO0o0o) {
            this.f17312O0ooO0oo.mo16963oOooOoOooO(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f17309O0oOOO0oOO || cls == O0OOoO0OOo.class || cls == C6380O0o0oO0o0o.class) {
            return;
        }
        m16997O0o0OO0o0O(new O0OOoO0OOo(this, obj));
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public final boolean m16999O0oO0O0oO0(Object obj, C0691oOoOoOoO c0691oOoOoOoO, Class cls) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f17315oOooOoOooO.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C6383O0oOoO0oOo c6383O0oOoO0oOo = (C6383O0oOoO0oOo) it.next();
            c0691oOoOoOoO.f17317O000oO000o = obj;
            c0691oOoOoOoO.f17319oOOoooOOoo = c6383O0oOoO0oOo;
            try {
                m17001O0oOoO0oOo(c6383O0oOoO0oOo, obj, c0691oOoOoOoO.f17320oOoOoOoO);
                if (c0691oOoOoOoO.f17318O00ooO00oo) {
                    return true;
                }
            } finally {
                c0691oOoOoOoO.f17317O000oO000o = null;
                c0691oOoOoOoO.f17319oOOoooOOoo = null;
                c0691oOoOoOoO.f17318O00ooO00oo = false;
            }
        }
        return true;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public void m17000O0oOOO0oOO(Object obj) {
        synchronized (this.f17314oOoOoOoO) {
            this.f17314oOoOoOoO.put(obj.getClass(), obj);
        }
        m16997O0o0OO0o0O(obj);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public final void m17001O0oOoO0oOo(C6383O0oOoO0oOo c6383O0oOoO0oOo, Object obj, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i = C6384oOooooOooo.f17324oOooOoOooO[c6383O0oOoO0oOo.f17282oOooooOooo.f17267oOooooOooo.ordinal()];
        if (i == 1) {
            m16994O0OOoO0OOo(c6383O0oOoO0oOo, obj);
            return;
        }
        if (i == 2) {
            if (z) {
                m16994O0OOoO0OOo(c6383O0oOoO0oOo, obj);
                return;
            } else {
                this.f17300O00ooO00oo.mo16962oOooOoOooO(c6383O0oOoO0oOo, obj);
                return;
            }
        }
        if (i == 3) {
            O0o00O0o00 o0o00O0o00 = this.f17300O00ooO00oo;
            if (o0o00O0o00 != null) {
                o0o00O0o00.mo16962oOooOoOooO(c6383O0oOoO0oOo, obj);
                return;
            } else {
                m16994O0OOoO0OOo(c6383O0oOoO0oOo, obj);
                return;
            }
        }
        if (i == 4) {
            if (z) {
                this.f17301O0O0oO0O0o.mo16962oOooOoOooO(c6383O0oOoO0oOo, obj);
                return;
            } else {
                m16994O0OOoO0OOo(c6383O0oOoO0oOo, obj);
                return;
            }
        }
        if (i == 5) {
            this.f17302O0OOoO0OOo.mo16962oOooOoOooO(c6383O0oOoO0oOo, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + c6383O0oOoO0oOo.f17282oOooooOooo.f17267oOooooOooo);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public void m17002O0oo0O0oo0(Object obj) {
        if (AbstractC6418oOooooOooo.m17221oOoOoOoO() && !AbstractC6418oOooooOooo.m17222oOooOoOooO()) {
            throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
        }
        List listM16979oOooOoOooO = this.f17303O0Oo0O0Oo0.m16979oOooOoOooO(obj.getClass());
        synchronized (this) {
            try {
                Iterator it = listM16979oOooOoOooO.iterator();
                while (it.hasNext()) {
                    m17005OOOoOOOo(obj, (C6381O0oO0O0oO0) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public boolean m17003O0oooO0ooo(Object obj) {
        synchronized (this.f17314oOoOoOoO) {
            try {
                Class<?> cls = obj.getClass();
                if (!obj.equals(this.f17314oOoOoOoO.get(cls))) {
                    return false;
                }
                this.f17314oOoOoOoO.remove(cls);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public Object m17004O0ooO0oo(Class cls) {
        Object objCast;
        synchronized (this.f17314oOoOoOoO) {
            objCast = cls.cast(this.f17314oOoOoOoO.remove(cls));
        }
        return objCast;
    }

    /* renamed from: OOOoźOOOoօź */
    public final void m17005OOOoOOOo(Object obj, C6381O0oO0O0oO0 c6381O0oO0O0oO0) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class cls = c6381O0oO0O0oO0.f17265oOoOoOoO;
        C6383O0oOoO0oOo c6383O0oOoO0oOo = new C6383O0oOoO0oOo(obj, c6381O0oO0O0oO0);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f17315oOooOoOooO.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.f17315oOooOoOooO.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(c6383O0oOoO0oOo)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || c6381O0oO0O0oO0.f17264oOOoooOOoo > ((C6383O0oOoO0oOo) copyOnWriteArrayList.get(i)).f17282oOooooOooo.f17264oOOoooOOoo) {
                copyOnWriteArrayList.add(i, c6383O0oOoO0oOo);
                break;
            }
        }
        List arrayList = (List) this.f17316oOooooOooo.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f17316oOooooOooo.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (c6381O0oO0O0oO0.f17262O000oO000o) {
            if (!this.f17310O0oOoO0oOo) {
                m17009oOooooOooo(c6383O0oOoO0oOo, this.f17314oOoOoOoO.get(cls));
                return;
            }
            for (Map.Entry entry : this.f17314oOoOoOoO.entrySet()) {
                if (cls.isAssignableFrom((Class) entry.getKey())) {
                    m17009oOooooOooo(c6383O0oOoO0oOo, entry.getValue());
                }
            }
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public synchronized void m17006OOo0OOo0(Object obj) {
        try {
            List list = (List) this.f17316oOooooOooo.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m17007OOoOOOoO(obj, (Class) it.next());
                }
                this.f17316oOooooOooo.remove(obj);
            } else {
                this.f17312O0ooO0oo.mo16963oOooOoOooO(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public final void m17007OOoOOOoO(Object obj, Class cls) {
        List list = (List) this.f17315oOooOoOooO.get(cls);
        if (list != null) {
            int size = list.size();
            int i = 0;
            while (i < size) {
                C6383O0oOoO0oOo c6383O0oOoO0oOo = (C6383O0oOoO0oOo) list.get(i);
                if (c6383O0oOoO0oOo.f17281oOooOoOooO == obj) {
                    c6383O0oOoO0oOo.f17280oOoOoOoO = false;
                    list.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public ExecutorService m17008oOOoooOOoo() {
        return this.f17304O0OooO0Ooo;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final void m17009oOooooOooo(C6383O0oOoO0oOo c6383O0oOoO0oOo, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (obj != null) {
            m17001O0oOoO0oOo(c6383O0oOoO0oOo, obj, m16995O0Oo0O0Oo0());
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f17311O0oo0O0oo0 + ", eventInheritance=" + this.f17310O0oOoO0oOo + "]";
    }

    public oOoOoOoO(oOOoooOOoo oooooooooo) {
        this.f17313oOOoooOOoo = new oOooOoOooO();
        this.f17312O0ooO0oo = oooooooooo.m16986oOooOoOooO();
        this.f17315oOooOoOooO = new HashMap();
        this.f17316oOooooOooo = new HashMap();
        this.f17314oOoOoOoO = new ConcurrentHashMap();
        O0O0oO0O0o o0O0oO0O0oM16987oOooooOooo = oooooooooo.m16987oOooooOooo();
        this.f17299O000oO000o = o0O0oO0O0oM16987oOooooOooo;
        this.f17300O00ooO00oo = o0O0oO0O0oM16987oOooooOooo != null ? o0O0oO0O0oM16987oOooooOooo.mo16967oOooooOooo(this) : null;
        this.f17301O0O0oO0O0o = new RunnableC6386oOooooOooo(this);
        this.f17302O0OOoO0OOo = new RunnableC6385oOooOoOooO(this);
        List list = oooooooooo.f17289O0OooO0Ooo;
        this.f17311O0oo0O0oo0 = list != null ? list.size() : 0;
        this.f17303O0Oo0O0Oo0 = new C6382O0oOOO0oOO(oooooooooo.f17289O0OooO0Ooo, oooooooooo.f17287O0OOoO0OOo, oooooooooo.f17286O0O0oO0O0o);
        this.f17306O0o0OO0o0O = oooooooooo.f17294oOooOoOooO;
        this.f17307O0o0oO0o0o = oooooooooo.f17295oOooooOooo;
        this.f17308O0oO0O0oO0 = oooooooooo.f17293oOoOoOoO;
        this.f17309O0oOOO0oOO = oooooooooo.f17292oOOoooOOoo;
        this.f17305O0o00O0o00 = oooooooooo.f17284O000oO000o;
        this.f17310O0oOoO0oOo = oooooooooo.f17285O00ooO00oo;
        this.f17304O0OooO0Ooo = oooooooooo.f17288O0Oo0O0Oo0;
    }
}
