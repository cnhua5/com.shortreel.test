package sg.bigo.ads.ad.interstitial.f;

import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import sg.bigo.ads.controller.landing.LandingPageStyleConfig;

/* loaded from: classes8.dex */
public final class b {
    public static WeakReference<InterfaceC0784b> a;
    protected final int b;
    protected final int c;
    protected final int d;
    protected final float e;

    public interface a {
        boolean a();
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.f.b$b, reason: collision with other inner class name */
    public interface InterfaceC0784b {
        void a(int i);

        void a(int i, int i2, int i3, int i4, int i5);

        boolean a(@NonNull MotionEvent motionEvent, @Nullable a aVar, int i);

        void b(int i);

        void c(int i);

        void d(int i);
    }

    public b(int i, int i2, int i3, float f) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
    }

    public final void a() {
        int i = this.b;
        WeakReference<InterfaceC0784b> weakReference = a;
        InterfaceC0784b interfaceC0784b = weakReference != null ? weakReference.get() : null;
        if (interfaceC0784b != null) {
            interfaceC0784b.b(i);
        }
    }

    public final void b() {
        int i = this.b;
        WeakReference<InterfaceC0784b> weakReference = a;
        InterfaceC0784b interfaceC0784b = weakReference != null ? weakReference.get() : null;
        if (interfaceC0784b != null) {
            interfaceC0784b.c(i);
        }
    }

    public final void c() {
        int i = this.b;
        WeakReference<InterfaceC0784b> weakReference = a;
        InterfaceC0784b interfaceC0784b = weakReference != null ? weakReference.get() : null;
        if (interfaceC0784b != null) {
            interfaceC0784b.d(i);
        }
    }

    public final int d() {
        return this.d;
    }

    public final float e() {
        return this.e;
    }

    public final boolean f() {
        int i = this.c;
        return i == 2 || i == 4 || i == 6;
    }

    public final boolean g() {
        int i = this.c;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void a(int i, int i2, int i3, int i4) {
        int i5 = this.b;
        WeakReference<InterfaceC0784b> weakReference = a;
        InterfaceC0784b interfaceC0784b = weakReference != null ? weakReference.get() : null;
        if (interfaceC0784b != null) {
            interfaceC0784b.a(i, i2, i3, i4, i5);
        }
    }

    public static void a(LandingPageStyleConfig landingPageStyleConfig) {
        if (landingPageStyleConfig == null || !landingPageStyleConfig.a() || landingPageStyleConfig.b()) {
            return;
        }
        WeakReference<InterfaceC0784b> weakReference = a;
        InterfaceC0784b interfaceC0784b = weakReference != null ? weakReference.get() : null;
        if (interfaceC0784b != null) {
            interfaceC0784b.a(landingPageStyleConfig.c);
        }
    }

    public final boolean a(@NonNull MotionEvent motionEvent, a aVar) {
        int i = this.b;
        WeakReference<InterfaceC0784b> weakReference = a;
        InterfaceC0784b interfaceC0784b = weakReference != null ? weakReference.get() : null;
        if (interfaceC0784b != null) {
            return interfaceC0784b.a(motionEvent, aVar, i);
        }
        return false;
    }
}
