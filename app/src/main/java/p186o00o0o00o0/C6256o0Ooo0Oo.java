package p186o00o0o00o0;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.migrate.MigrateDetectorActivity;
import com.bytedance.applog.store.kv.IKVStore;

/* renamed from: o00o0Ʃo00o0శƩ.o0Ooƹo0Ooൕƹ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6256o0Ooo0Oo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static volatile C6256o0Ooo0Oo f16715O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final IKVStore f16716oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean f16717oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final PackageManager f16718oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ComponentName f16719oOooooOooo;

    public C6256o0Ooo0Oo(Context context) {
        int componentEnabledSetting;
        int i;
        Context applicationContext = context.getApplicationContext();
        IKVStore iKVStoreM16577oOooOoOooO = AbstractC6276oO0ooO0o.m16577oOooOoOooO(applicationContext, "bdtracker_dr_migrate_detector");
        this.f16716oOOoooOOoo = iKVStoreM16577oOooOoOooO;
        PackageManager packageManager = applicationContext.getPackageManager();
        this.f16718oOooOoOooO = packageManager;
        ComponentName componentName = new ComponentName(context, (Class<?>) MigrateDetectorActivity.class);
        this.f16719oOooooOooo = componentName;
        try {
            componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
            i = iKVStoreM16577oOooOoOooO.getInt("component_state", 0);
            IAppLogLogger iAppLogLoggerGlobal = LoggerImpl.global();
            StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("MigrateDetector#isMigrateInternal cs=");
            sbM16348oOooooOooo.append(m16547oOooOoOooO(componentEnabledSetting));
            sbM16348oOooooOooo.append(" ss=");
            sbM16348oOooooOooo.append(m16547oOooOoOooO(i));
            iAppLogLoggerGlobal.debug(sbM16348oOooooOooo.toString(), new Object[0]);
        } catch (Exception unused) {
        }
        boolean z = componentEnabledSetting == 0 && i == 2;
        this.f16717oOoOoOoO = z;
        IAppLogLogger iAppLogLoggerGlobal2 = LoggerImpl.global();
        StringBuilder sbM16348oOooooOooo2 = O0O0oO0O0o.m16348oOooooOooo("MigrateDetector#constructor migrate=");
        sbM16348oOooooOooo2.append(z);
        iAppLogLoggerGlobal2.debug(sbM16348oOooooOooo2.toString(), new Object[0]);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m16547oOooOoOooO(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "UNKNOWN" : "STATE_DISABLED" : "STATE_ENABLED" : "STATE_DEFAULT";
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C6256o0Ooo0Oo m16548oOooooOooo(Context context) {
        if (f16715O000oO000o == null) {
            synchronized (C6256o0Ooo0Oo.class) {
                try {
                    if (f16715O000oO000o == null) {
                        f16715O000oO000o = new C6256o0Ooo0Oo(context);
                    }
                } finally {
                }
            }
        }
        return f16715O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m16549oOoOoOoO() {
        LoggerImpl.global().debug("MigrateDetector#disableComponent", new Object[0]);
        this.f16718oOooOoOooO.setComponentEnabledSetting(this.f16719oOooooOooo, 2, 1);
        this.f16716oOOoooOOoo.putInt("component_state", 2);
    }
}
