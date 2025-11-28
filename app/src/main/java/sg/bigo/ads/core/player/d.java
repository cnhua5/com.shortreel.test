package sg.bigo.ads.core.player;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import sg.bigo.ads.api.core.a;
import sg.bigo.ads.common.aa.b;
import sg.bigo.ads.core.player.b.f;

/* loaded from: classes7.dex */
public final class d implements a.InterfaceC0796a, b.a {
    public boolean a;

    @NonNull
    final Handler b;
    private final ArrayList<WeakReference<View>> c;
    private final Runnable d;

    public static class a {
        private static final d a = new d(0);
    }

    private d() {
        this.a = false;
        this.b = new Handler(Looper.getMainLooper());
        this.c = new ArrayList<>();
        this.d = new Runnable() { // from class: sg.bigo.ads.core.player.d.1
            @Override // java.lang.Runnable
            public final void run() {
                if (d.this.c()) {
                    d.this.b.postDelayed(this, 500L);
                }
            }
        };
        sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.api.core.a.1
            final /* synthetic */ InterfaceC0796a a;

            public AnonymousClass1(InterfaceC0796a this) {
                interfaceC0796a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = a.this.b.iterator();
                while (it.hasNext()) {
                    InterfaceC0796a interfaceC0796a = (InterfaceC0796a) ((WeakReference) it.next()).get();
                    if (interfaceC0796a != null && interfaceC0796a == interfaceC0796a) {
                        return;
                    }
                }
                a.this.b.add(new WeakReference(interfaceC0796a));
            }
        }, 1L);
    }

    private synchronized void d() {
        e();
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayerManager", "startCheckTask called");
        this.b.post(this.d);
    }

    private synchronized void e() {
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayerManager", "removeCheckTask called");
        this.b.removeCallbacksAndMessages(null);
        c();
    }

    @Override // sg.bigo.ads.api.core.a.InterfaceC0796a
    public final void a() {
        d();
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayerManager", "onActivityResumed");
    }

    @Override // sg.bigo.ads.api.core.a.InterfaceC0796a
    public final void b() {
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayerManager", "onActivityPaused");
        e();
    }

    public final synchronized boolean c() {
        f fVar;
        int playStatus;
        try {
            if (this.c.isEmpty()) {
                return false;
            }
            Iterator<WeakReference<View>> it = this.c.iterator();
            View view = null;
            boolean z = false;
            int i = 0;
            while (it.hasNext()) {
                View view2 = it.next().get();
                if (view2 instanceof f) {
                    z = view2.getContext() != null && sg.bigo.ads.common.aa.b.a(view2.getContext().getApplicationContext());
                    float f = 0.0f;
                    if (sg.bigo.ads.common.ab.a.a(view2, new Rect())) {
                        float height = view2.getHeight() * 1.0f * view2.getWidth();
                        float fHeight = r6.height() * 1.0f * r6.width();
                        if (height <= 0.0f) {
                            sg.bigo.ads.common.t.a.a(0, 3, "ImpressionChecker", "adView is not visible, width or height is 0");
                        } else {
                            f = fHeight / height;
                        }
                    }
                    int i2 = (int) (100.0f * f);
                    if (i2 < i || i2 < 50 || !z) {
                        ((f) view2).s();
                    } else {
                        if (i2 == i) {
                            ((f) view).s();
                        } else {
                            i = i2;
                        }
                        view = view2;
                    }
                } else {
                    it.remove();
                    sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayerManager", "playView is recycled, remove it");
                }
            }
            if (view != null && (playStatus = (fVar = (f) view).getPlayStatus()) != 2 && playStatus != 5 && playStatus != 0) {
                fVar.b();
            }
            return z;
        } catch (Throwable th) {
            throw th;
        }
    }

    public /* synthetic */ d(byte b) {
        this();
    }

    @Override // sg.bigo.ads.common.aa.b.a
    public final void a(int i) {
        if (i == 1) {
            d();
        }
    }

    public final synchronized void b(@NonNull f fVar) {
        try {
            Iterator<WeakReference<View>> it = this.c.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    if (view == fVar) {
                        fVar.s();
                    }
                }
                it.remove();
            }
            sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayerManager", "unregister player, size = " + this.c.size());
            if (this.c.isEmpty()) {
                e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(@NonNull f fVar) {
        try {
            Iterator<WeakReference<View>> it = this.c.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view == null) {
                    it.remove();
                } else if (view == fVar) {
                    sg.bigo.ads.common.t.a.b("VideoPlayerManager", "register playerView exist already");
                    return;
                }
            }
            this.c.add(new WeakReference<>(fVar));
            sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayerManager", "register playerView, size = " + this.c.size());
            d();
            if (!this.a) {
                this.a = true;
                sg.bigo.ads.common.aa.b.a(fVar.getContext().getApplicationContext(), this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
