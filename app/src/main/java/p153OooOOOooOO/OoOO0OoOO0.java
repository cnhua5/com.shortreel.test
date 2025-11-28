package p153OooOOOooOO;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import p256oOO0oOO0.O000oO000o;
import p303oo0ooo0o.O00ooO00oo;
import p320ooOoooOo.AbstractC6682oOooooOooo;

/* renamed from: OooOOɲOooOOҍɲ.OoOO0ƏOoOO0ҞƏ */
/* loaded from: classes5.dex */
public class OoOO0OoOO0 {

    /* renamed from: O000oŠO000o͗Š */
    public boolean f4542O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public boolean f4543O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public Boolean f4544O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final TaskCompletionSource f4545O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş */
    public TaskCompletionSource f4546oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Object f4547oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final SharedPreferences f4548oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final O000oO000o f4549oOooooOooo;

    public OoOO0OoOO0(O000oO000o o000oO000o) {
        Object obj = new Object();
        this.f4547oOoOoOoO = obj;
        this.f4546oOOoooOOoo = new TaskCompletionSource();
        this.f4542O000oO000o = false;
        this.f4543O00ooO00oo = false;
        this.f4545O0OOoO0OOo = new TaskCompletionSource();
        Context contextM18028O0o0OO0o0O = o000oO000o.m18028O0o0OO0o0O();
        this.f4549oOooooOooo = o000oO000o;
        this.f4548oOooOoOooO = O0Oo0O0Oo0.m3744O0oo0O0oo0(contextM18028O0o0OO0o0O);
        Boolean boolM3898oOooooOooo = m3898oOooooOooo();
        this.f4544O0O0oO0O0o = boolM3898oOooooOooo == null ? m3897oOooOoOooO(contextM18028O0o0OO0o0O) : boolM3898oOooooOooo;
        synchronized (obj) {
            try {
                if (m3895oOOoooOOoo()) {
                    this.f4546oOOoooOOoo.trySetResult(null);
                    this.f4542O000oO000o = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static Boolean m3890O0O0oO0O0o(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Could not read data collection permission from manifest", e);
            return null;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public final boolean m3891O000oO000o() {
        try {
            return this.f4549oOooooOooo.m18033OOoOOOoO();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public final void m3892O00ooO00oo(boolean z) {
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo(String.format("Crashlytics automatic data collection %s by %s.", z ? "ENABLED" : "DISABLED", this.f4544O0O0oO0O0o == null ? "global Firebase setting" : this.f4543O00ooO00oo ? "firebase_crashlytics_collection_enabled manifest flag" : "API"));
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public Task m3893O0OOoO0OOo() {
        Task task;
        synchronized (this.f4547oOoOoOoO) {
            task = this.f4546oOOoooOOoo.getTask();
        }
        return task;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public Task m3894O0Oo0O0Oo0() {
        return AbstractC6682oOooooOooo.m19023oOooooOooo(this.f4545O0OOoO0OOo.getTask(), m3893O0OOoO0OOo());
    }

    /* renamed from: oOOooşoOOooವş */
    public synchronized boolean m3895oOOoooOOoo() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f4544O0O0oO0O0o;
            zBooleanValue = bool != null ? bool.booleanValue() : m3891O000oO000o();
            m3892O00ooO00oo(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public void m3896oOoOoOoO(boolean z) {
        if (!z) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.f4545O0OOoO0OOo.trySetResult(null);
    }

    /* renamed from: oOooOęoOooOၑę */
    public final Boolean m3897oOooOoOooO(Context context) {
        Boolean boolM3890O0O0oO0O0o = m3890O0O0oO0O0o(context);
        if (boolM3890O0O0oO0O0o == null) {
            this.f4543O00ooO00oo = false;
            return null;
        }
        this.f4543O00ooO00oo = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolM3890O0O0oO0O0o));
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final Boolean m3898oOooooOooo() {
        if (!this.f4548oOooOoOooO.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f4543O00ooO00oo = false;
        return Boolean.valueOf(this.f4548oOooOoOooO.getBoolean("firebase_crashlytics_collection_enabled", true));
    }
}
