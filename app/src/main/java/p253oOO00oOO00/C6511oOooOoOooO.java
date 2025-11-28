package p253oOO00oOO00;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* renamed from: oOO00ʮoOO00ࢣʮ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6511oOooOoOooO implements Application.ActivityLifecycleCallbacks {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static volatile C6511oOooOoOooO f18090O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Activity f18091oOOoooOOoo;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C6511oOooOoOooO m18008oOooooOooo() {
        if (f18090O000oO000o == null) {
            synchronized (C6511oOooOoOooO.class) {
                try {
                    if (f18090O000oO000o == null) {
                        f18090O000oO000o = new C6511oOooOoOooO();
                    }
                } finally {
                }
            }
        }
        return f18090O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m18009oOoOoOoO(Application application) {
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Activity m18010oOooOoOooO() {
        return this.f18091oOOoooOOoo;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (this.f18091oOOoooOOoo != activity) {
            return;
        }
        this.f18091oOOoooOOoo = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f18091oOOoooOOoo = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
