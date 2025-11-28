package p172o0000o0000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: o0000Ơo0000ୋƠ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public final class oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f16025oOooOoOooO;

    public oOOoooOOoo(Context context) {
        this.f16025oOooOoOooO = context;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m15864oOOoooOOoo(Class cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static InterfaceC6140oOooooOooo m15865oOoOoOoO(String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName(str);
            Object objNewInstance = null;
            try {
                objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException e) {
                m15864oOOoooOOoo(cls, e);
            } catch (InstantiationException e2) {
                m15864oOOoooOOoo(cls, e2);
            } catch (NoSuchMethodException e3) {
                m15864oOOoooOOoo(cls, e3);
            } catch (InvocationTargetException e4) {
                m15864oOOoooOOoo(cls, e4);
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + objNewInstance);
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ApplicationInfo m15866oOooOoOooO() {
        return this.f16025oOooOoOooO.getPackageManager().getApplicationInfo(this.f16025oOooOoOooO.getPackageName(), 128);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public List m15867oOooooOooo() throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfoM15866oOooOoOooO = m15866oOooOoOooO();
            if (applicationInfoM15866oOooOoOooO != null && applicationInfoM15866oOooOoOooO.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfoM15866oOooOoOooO.metaData);
                }
                for (String str : applicationInfoM15866oOooOoOooO.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfoM15866oOooOoOooO.metaData.get(str))) {
                        m15865oOoOoOoO(str);
                        arrayList.add(null);
                        if (Log.isLoggable("ManifestParser", 3)) {
                            Log.d("ManifestParser", "Loaded Glide module: " + str);
                        }
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                    return arrayList;
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
                return arrayList;
            }
        } catch (PackageManager.NameNotFoundException e) {
            if (Log.isLoggable("ManifestParser", 6)) {
                Log.e("ManifestParser", "Failed to parse glide modules", e);
            }
        }
        return arrayList;
    }
}
