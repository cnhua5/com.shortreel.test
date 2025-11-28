package p318ooOoOooOoO;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: ooOoOȄooOoOͿȄ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0o00O0o00 implements O000oO000o {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Map f19079oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f19080oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f19081oOooooOooo;

    /* renamed from: ooOoOȄooOoOͿȄ.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f19082oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Map f19083oOooooOooo = null;

        public oOooOoOooO(Context context) {
            this.f19082oOooOoOooO = context;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static Bundle m19003oOOoooOOoo(Context context) throws PackageManager.NameNotFoundException {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final Map m19004oOoOoOoO() {
            if (this.f19083oOooooOooo == null) {
                this.f19083oOooooOooo = m19005oOooOoOooO(this.f19082oOooOoOooO);
            }
            return this.f19083oOooooOooo;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Map m19005oOooOoOooO(Context context) throws PackageManager.NameNotFoundException {
            Bundle bundleM19003oOOoooOOoo = m19003oOOoooOOoo(context);
            if (bundleM19003oOOoooOOoo == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.EMPTY_MAP;
            }
            HashMap map = new HashMap();
            for (String str : bundleM19003oOOoooOOoo.keySet()) {
                Object obj = bundleM19003oOOoooOOoo.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public oOOoooOOoo m19006oOooooOooo(String str) {
            String str2 = (String) m19004oOoOoOoO().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (oOOoooOOoo) Class.forName(str2).asSubclass(oOOoooOOoo.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e);
                return null;
            } catch (IllegalAccessException e2) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e2);
                return null;
            } catch (InstantiationException e3) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e3);
                return null;
            } catch (NoSuchMethodException e4) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e4);
                return null;
            } catch (InvocationTargetException e5) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e5);
                return null;
            }
        }
    }

    public O0o00O0o00(Context context, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this(new oOooOoOooO(context), o0Oo0O0Oo0);
    }

    @Override // p318ooOoOooOoO.O000oO000o
    public synchronized InterfaceC6676O0o0oO0o0o get(String str) {
        if (this.f19079oOoOoOoO.containsKey(str)) {
            return (InterfaceC6676O0o0oO0o0o) this.f19079oOoOoOoO.get(str);
        }
        oOOoooOOoo ooooooooooM19006oOooooOooo = this.f19080oOooOoOooO.m19006oOooooOooo(str);
        if (ooooooooooM19006oOooooOooo == null) {
            return null;
        }
        InterfaceC6676O0o0oO0o0o interfaceC6676O0o0oO0o0oCreate = ooooooooooM19006oOooooOooo.create(this.f19081oOooooOooo.m18999oOooOoOooO(str));
        this.f19079oOoOoOoO.put(str, interfaceC6676O0o0oO0o0oCreate);
        return interfaceC6676O0o0oO0o0oCreate;
    }

    public O0o00O0o00(oOooOoOooO oooooooooo, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this.f19079oOoOoOoO = new HashMap();
        this.f19080oOooOoOooO = oooooooooo;
        this.f19081oOooooOooo = o0Oo0O0Oo0;
    }
}
