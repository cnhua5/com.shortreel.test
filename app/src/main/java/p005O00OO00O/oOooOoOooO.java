package p005O00OO00O;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import p225o0oOOo0oOO.oOoOoOoO;

/* renamed from: O00OʢO00O̩ʢ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOooOoOooO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean f45oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOoOoOoO f46oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f47oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final SharedPreferences f48oOooooOooo;

    public oOooOoOooO(Context context, String str, oOoOoOoO oooooooo) {
        Context contextM53oOooOoOooO = m53oOooOoOooO(context);
        this.f47oOooOoOooO = contextM53oOooOoOooO;
        this.f48oOooooOooo = contextM53oOooOoOooO.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f46oOoOoOoO = oooooooo;
        this.f45oOOoooOOoo = m55oOoOoOoO();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Context m53oOooOoOooO(Context context) {
        return ContextCompat.createDeviceProtectedStorageContext(context);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean m54oOOoooOOoo() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f47oOooOoOooO.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f47oOooOoOooO.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m55oOoOoOoO() {
        return this.f48oOooooOooo.contains("firebase_data_collection_default_enabled") ? this.f48oOooooOooo.getBoolean("firebase_data_collection_default_enabled", true) : m54oOOoooOOoo();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized boolean m56oOooooOooo() {
        return this.f45oOOoooOOoo;
    }
}
