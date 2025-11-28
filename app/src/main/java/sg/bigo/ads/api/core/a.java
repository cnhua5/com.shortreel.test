package sg.bigo.ads.api.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class a implements Application.ActivityLifecycleCallbacks {
    private WeakReference<Activity> a;
    private final List<WeakReference<InterfaceC0796a>> b;

    /* renamed from: sg.bigo.ads.api.core.a$a, reason: collision with other inner class name */
    public interface InterfaceC0796a {
        void a();

        void b();
    }

    public static class b {
        private static final a a = new a(0);
    }

    private a() {
        this.b = new ArrayList();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator<WeakReference<InterfaceC0796a>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Iterator<WeakReference<InterfaceC0796a>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Iterator<WeakReference<InterfaceC0796a>> it = this.b.iterator();
        while (it.hasNext()) {
            InterfaceC0796a interfaceC0796a = it.next().get();
            if (interfaceC0796a != null) {
                interfaceC0796a.b();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.a = new WeakReference<>(activity);
        Iterator<WeakReference<InterfaceC0796a>> it = this.b.iterator();
        while (it.hasNext()) {
            InterfaceC0796a interfaceC0796a = it.next().get();
            if (interfaceC0796a != null) {
                interfaceC0796a.a();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    public /* synthetic */ a(byte b2) {
        this();
    }

    public static a a() {
        return b.a;
    }
}
