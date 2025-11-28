package p253oOO00oOO00;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.view.WindowManager;

/* renamed from: oOO00ʮoOO00ࢣʮ.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6510O0oo0O0oo0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Application f18075O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public C6503O0o0OO0o0O f18076O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Activity f18077oOOoooOOoo;

    public C6510O0oo0O0oo0(Activity activity) {
        this.f18077oOOoooOOoo = activity;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m17995oOoOoOoO() {
        this.f18076O00ooO00oo = null;
        Activity activity = this.f18077oOOoooOOoo;
        if (activity == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            activity.unregisterActivityLifecycleCallbacks(this);
        } else {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public WindowManager m17996oOooOoOooO() {
        Activity activity = this.f18077oOOoooOOoo;
        if (activity != null) {
            if (activity.isDestroyed()) {
                return null;
            }
            return this.f18077oOOoooOOoo.getWindowManager();
        }
        Application application = this.f18075O000oO000o;
        if (application != null) {
            return (WindowManager) application.getSystemService("window");
        }
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m17997oOooooOooo(C6503O0o0OO0o0O c6503O0o0OO0o0O) {
        this.f18076O00ooO00oo = c6503O0o0OO0o0O;
        Activity activity = this.f18077oOOoooOOoo;
        if (activity == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            activity.registerActivityLifecycleCallbacks(this);
        } else {
            activity.getApplication().registerActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.f18077oOOoooOOoo != activity) {
            return;
        }
        C6503O0o0OO0o0O c6503O0o0OO0o0O = this.f18076O00ooO00oo;
        if (c6503O0o0OO0o0O != null) {
            c6503O0o0OO0o0O.m17958O0O0oO0O0o();
        }
        m17995oOoOoOoO();
        this.f18077oOOoooOOoo = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C6503O0o0OO0o0O c6503O0o0OO0o0O;
        if (this.f18077oOOoooOOoo == activity && (c6503O0o0OO0o0O = this.f18076O00ooO00oo) != null) {
            c6503O0o0OO0o0O.m17958O0O0oO0O0o();
        }
    }

    public C6510O0oo0O0oo0(Application application) {
        this.f18075O000oO000o = application;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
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
