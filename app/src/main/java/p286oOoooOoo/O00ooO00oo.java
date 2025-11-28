package p286oOoooOoo;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;

/* renamed from: oOooɪoOooӒɪ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Object f18310oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOoOoOoO f18311oOooooOooo;

    /* renamed from: oOooɪoOooӒɪ.O00ooťO00ooӂť$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        List mo18223oOooOoOooO(Object obj);
    }

    /* renamed from: oOooɪoOooӒɪ.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C6544oOooooOooo implements oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Class f18312oOooOoOooO;

        @Override // p286oOoooOoo.O00ooO00oo.oOoOoOoO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List mo18223oOooOoOooO(Context context) throws PackageManager.NameNotFoundException {
            Bundle bundleM18225oOooooOooo = m18225oOooooOooo(context);
            if (bundleM18225oOooooOooo == null) {
                Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : bundleM18225oOooooOooo.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundleM18225oOooooOooo.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Bundle m18225oOooooOooo(Context context) throws PackageManager.NameNotFoundException {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("ComponentDiscovery", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) this.f18312oOooOoOooO), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("ComponentDiscovery", this.f18312oOooOoOooO + " has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("ComponentDiscovery", "Application info not found.");
                return null;
            }
        }

        public C6544oOooooOooo(Class cls) {
            this.f18312oOooOoOooO = cls;
        }
    }

    public O00ooO00oo(Object obj, oOoOoOoO oooooooo) {
        this.f18310oOooOoOooO = obj;
        this.f18311oOooooOooo = oooooooo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ComponentRegistrar m18219oOOoooOOoo(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new InvalidRegistrarException(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
            return null;
        } catch (IllegalAccessException e) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e);
        } catch (InstantiationException e2) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e2);
        } catch (NoSuchMethodException e3) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e3);
        } catch (InvocationTargetException e4) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e4);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static O00ooO00oo m18220oOoOoOoO(Context context, Class cls) {
        return new O00ooO00oo(context, new C6544oOooooOooo(cls));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public List m18222oOooooOooo() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.f18311oOooooOooo.mo18223oOooOoOooO(this.f18310oOooOoOooO)) {
            arrayList.add(new InterfaceC6468oOooooOooo() { // from class: oOooɪoOooӒɪ.O000oŠO000o͗Š
                @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
                public final Object get() {
                    return O00ooO00oo.m18219oOOoooOOoo(str);
                }
            });
        }
        return arrayList;
    }
}
