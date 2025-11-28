package p219o0o0o0o0;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;

/* renamed from: o0o0ʬo0o0ڇʬ.oOoooĚoOoooюĚ */
/* loaded from: classes4.dex */
public final class ComponentCallbacksC6400oOooooOooo implements ComponentCallbacks {

    /* renamed from: oOOooşoOOooವş */
    public final Application f17375oOOoooOOoo;

    public ComponentCallbacksC6400oOooooOooo(Application application) {
        this.f17375oOOoooOOoo = application;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static void m17109oOooOoOooO(Application application) {
        application.registerComponentCallbacks(new ComponentCallbacksC6400oOooooOooo(application));
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (configuration == null || O0O0oO0O0o.m17083O0Oo0O0Oo0(this.f17375oOOoooOOoo)) {
            return;
        }
        Application application = this.f17375oOOoooOOoo;
        oOOoooOOoo.m17094O0O0oO0O0o(application, configuration, O0O0oO0O0o.m17088oOOoooOOoo(application));
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }
}
