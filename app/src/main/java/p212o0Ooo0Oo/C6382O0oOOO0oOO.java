package p212o0Ooo0Oo;

import com.airbnb.lottie.O0ooO0oo;
import com.thinkup.core.common.n.mo;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.Typography;
import org.greenrobot.eventbus.EventBusException;

/* renamed from: o0OoΥo0OoࢍΥ.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C6382O0oOOO0oOO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean f17270oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public List f17271oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean f17272oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Map f17269oOOoooOOoo = new ConcurrentHashMap();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final oOooOoOooO[] f17268O000oO000o = new oOooOoOooO[4];

    /* renamed from: o0OoΥo0OoࢍΥ.O0oOOŲO0oOOࢲŲ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public Class f17273O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public Class f17274O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public boolean f17275O0O0oO0O0o;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final List f17278oOooOoOooO = new ArrayList();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Map f17279oOooooOooo = new HashMap();

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final Map f17277oOoOoOoO = new HashMap();

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final StringBuilder f17276oOOoooOOoo = new StringBuilder(128);

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m16981O000oO000o() {
            this.f17278oOooOoOooO.clear();
            this.f17279oOooooOooo.clear();
            this.f17277oOoOoOoO.clear();
            this.f17276oOOoooOOoo.setLength(0);
            this.f17273O000oO000o = null;
            this.f17274O00ooO00oo = null;
            this.f17275O0O0oO0O0o = false;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public void m16982oOOoooOOoo() {
            if (this.f17275O0O0oO0O0o) {
                this.f17274O00ooO00oo = null;
                return;
            }
            Class superclass = this.f17274O00ooO00oo.getSuperclass();
            this.f17274O00ooO00oo = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f17274O00ooO00oo = null;
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m16983oOoOoOoO(Class cls) {
            this.f17274O00ooO00oo = cls;
            this.f17273O000oO000o = cls;
            this.f17275O0O0oO0O0o = false;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean m16984oOooOoOooO(Method method, Class cls) {
            Object objPut = this.f17279oOooooOooo.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!m16985oOooooOooo((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.f17279oOooooOooo.put(cls, this);
            }
            return m16985oOooooOooo(method, cls);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean m16985oOooooOooo(Method method, Class cls) {
            this.f17276oOOoooOOoo.setLength(0);
            this.f17276oOOoooOOoo.append(method.getName());
            StringBuilder sb = this.f17276oOOoooOOoo;
            sb.append(Typography.greater);
            sb.append(cls.getName());
            String string = this.f17276oOOoooOOoo.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class cls2 = (Class) this.f17277oOoOoOoO.put(string, declaringClass);
            if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f17277oOoOoOoO.put(string, cls2);
            return false;
        }
    }

    public C6382O0oOOO0oOO(List list, boolean z, boolean z2) {
        this.f17271oOooOoOooO = list;
        this.f17272oOooooOooo = z;
        this.f17270oOoOoOoO = z2;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final List m16974O000oO000o(oOooOoOooO oooooooooo) {
        ArrayList arrayList = new ArrayList(oooooooooo.f17278oOooOoOooO);
        oooooooooo.m16981O000oO000o();
        synchronized (f17268O000oO000o) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                }
                try {
                    oOooOoOooO[] ooooooooooArr = f17268O000oO000o;
                    if (ooooooooooArr[i] == null) {
                        ooooooooooArr[i] = oooooooooo;
                        break;
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final p125Oo0oOo0o.oOooOoOooO m16975O00ooO00oo(oOooOoOooO oooooooooo) {
        oooooooooo.getClass();
        List list = this.f17271oOooOoOooO;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                O0ooO0oo.m6003oOooOoOooO(it.next());
                throw null;
            }
        }
        return null;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final oOooOoOooO m16976O0O0oO0O0o() {
        synchronized (f17268O000oO000o) {
            for (int i = 0; i < 4; i++) {
                try {
                    oOooOoOooO[] ooooooooooArr = f17268O000oO000o;
                    oOooOoOooO oooooooooo = ooooooooooArr[i];
                    if (oooooooooo != null) {
                        ooooooooooArr[i] = null;
                        return oooooooooo;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new oOooOoOooO();
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m16977oOOoooOOoo(oOooOoOooO oooooooooo) throws SecurityException {
        Method[] methods;
        try {
            try {
                methods = oooooooooo.f17274O00ooO00oo.getDeclaredMethods();
            } catch (LinkageError e) {
                String str = "Could not inspect methods of " + oooooooooo.f17274O00ooO00oo.getName();
                throw new EventBusException(this.f17270oOoOoOoO ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e);
            }
        } catch (Throwable unused) {
            methods = oooooooooo.f17274O00ooO00oo.getMethods();
            oooooooooo.f17275O0O0oO0O0o = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    InterfaceC6379O0o0OO0o0O interfaceC6379O0o0OO0o0O = (InterfaceC6379O0o0OO0o0O) method.getAnnotation(InterfaceC6379O0o0OO0o0O.class);
                    if (interfaceC6379O0o0OO0o0O != null) {
                        Class<?> cls = parameterTypes[0];
                        if (oooooooooo.m16984oOooOoOooO(method, cls)) {
                            oooooooooo.f17278oOooOoOooO.add(new C6381O0oO0O0oO0(method, cls, interfaceC6379O0o0OO0o0O.threadMode(), interfaceC6379O0o0OO0o0O.priority(), interfaceC6379O0o0OO0o0O.sticky()));
                        }
                    }
                } else if (this.f17272oOooooOooo && method.isAnnotationPresent(InterfaceC6379O0o0OO0o0O.class)) {
                    throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + mo.on0 + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f17272oOooooOooo && method.isAnnotationPresent(InterfaceC6379O0o0OO0o0O.class)) {
                throw new EventBusException((method.getDeclaringClass().getName() + mo.on0 + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final List m16978oOoOoOoO(Class cls) throws SecurityException {
        oOooOoOooO ooooooooooM16976O0O0oO0O0o = m16976O0O0oO0O0o();
        ooooooooooM16976O0O0oO0O0o.m16983oOoOoOoO(cls);
        while (ooooooooooM16976O0O0oO0O0o.f17274O00ooO00oo != null) {
            m16977oOOoooOOoo(ooooooooooM16976O0O0oO0O0o);
            ooooooooooM16976O0O0oO0O0o.m16982oOOoooOOoo();
        }
        return m16974O000oO000o(ooooooooooM16976O0O0oO0O0o);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public List m16979oOooOoOooO(Class cls) {
        Map map = f17269oOOoooOOoo;
        List list = (List) map.get(cls);
        if (list != null) {
            return list;
        }
        List listM16978oOoOoOoO = this.f17270oOoOoOoO ? m16978oOoOoOoO(cls) : m16980oOooooOooo(cls);
        if (!listM16978oOoOoOoO.isEmpty()) {
            map.put(cls, listM16978oOoOoOoO);
            return listM16978oOoOoOoO;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final List m16980oOooooOooo(Class cls) throws SecurityException {
        oOooOoOooO ooooooooooM16976O0O0oO0O0o = m16976O0O0oO0O0o();
        ooooooooooM16976O0O0oO0O0o.m16983oOoOoOoO(cls);
        while (ooooooooooM16976O0O0oO0O0o.f17274O00ooO00oo != null) {
            m16975O00ooO00oo(ooooooooooM16976O0O0oO0O0o);
            m16977oOOoooOOoo(ooooooooooM16976O0O0oO0O0o);
            ooooooooooM16976O0O0oO0O0o.m16982oOOoooOOoo();
        }
        return m16974O000oO000o(ooooooooooM16976O0O0oO0O0o);
    }
}
