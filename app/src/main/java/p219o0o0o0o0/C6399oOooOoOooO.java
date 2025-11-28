package p219o0o0o0o0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* renamed from: o0o0ʬo0o0ڇʬ.oOooOęoOooOၑę */
/* loaded from: classes4.dex */
public final class C6399oOooOoOooO implements Application.ActivityLifecycleCallbacks {
    /* renamed from: oOooOęoOooOၑę */
    public static void m17106oOooOoOooO(Application application) {
        application.registerActivityLifecycleCallbacks(new C6399oOooOoOooO());
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final void m17107oOoOoOoO(Application application) {
        if (application == null) {
            return;
        }
        O0O0oO0O0o.m17086O0o0OO0o0O(application);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final void m17108oOooooOooo(Activity activity) {
        if (activity == null) {
            return;
        }
        O0O0oO0O0o.m17086O0o0OO0o0O(activity);
        m17107oOoOoOoO(activity.getApplication());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        m17107oOoOoOoO(activity.getApplication());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostDestroyed(Activity activity) {
        m17107oOoOoOoO(activity.getApplication());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostPaused(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStopped(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreDestroyed(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreResumed(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreSaveInstanceState(Activity activity, Bundle bundle) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStarted(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStopped(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        m17108oOooooOooo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m17108oOooooOooo(activity);
    }
}
