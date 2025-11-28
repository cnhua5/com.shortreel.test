package sg.bigo.ads.core.mraid;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import java.lang.ref.WeakReference;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.mraid.a;
import sg.bigo.ads.core.mraid.a.a;
import sg.bigo.ads.core.mraid.c;

/* loaded from: classes7.dex */
public final class e implements sg.bigo.ads.common.d.d {
    private final c.b A;
    private final c.b B;
    private int C;

    @NonNull
    final Context a;

    @NonNull
    final n b;

    @NonNull
    final FrameLayout c;

    @NonNull
    final sg.bigo.ads.core.mraid.a.a d;

    @NonNull
    final j e;

    @NonNull
    o f;

    @Nullable
    public b g;

    @Nullable
    c.C0839c h;

    @NonNull
    public final sg.bigo.ads.core.mraid.c i;

    @NonNull
    final sg.bigo.ads.core.mraid.c j;

    @NonNull
    final c k;

    @NonNull
    private WeakReference<Activity> l;

    @Nullable
    private ViewGroup m;

    @NonNull
    private final C0840e n;

    @Nullable
    private l o;

    @Nullable
    private c.C0839c p;

    @Nullable
    private Integer q;
    private final int r;
    private int s;
    private boolean t;
    private i u;
    private final h v;
    private boolean w;
    private boolean x;
    private sg.bigo.ads.core.mraid.a y;
    private final Handler z;

    /* renamed from: sg.bigo.ads.core.mraid.e$1 */
    public class AnonymousClass1 implements a.b {
        public AnonymousClass1() {
        }

        @Override // sg.bigo.ads.core.mraid.a.a.b
        public final void a() {
            e.this.g();
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$2 */
    public class AnonymousClass2 implements View.OnTouchListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$3 */
    public class AnonymousClass3 implements c.a {
        public AnonymousClass3() {
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a() {
            e eVar = e.this;
            eVar.i.a(h.b(eVar.a), h.a(eVar.a), h.d(eVar.a), h.c(eVar.a), eVar.c());
            eVar.i.a(eVar.b);
            sg.bigo.ads.core.mraid.c cVar = eVar.i;
            cVar.a(cVar.b());
            eVar.i.a(eVar.e);
            eVar.k();
            eVar.a(o.DEFAULT);
            eVar.i.c("mraidbridge.notifyReadyEvent();");
            b bVar = e.this.g;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void b() {
            b bVar = e.this.g;
            if (bVar != null) {
                bVar.b();
            }
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void c() {
            e.this.h();
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final boolean d() {
            return e.this.a();
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void e() {
            e.this.f();
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void f() {
            e.this.g();
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(int i, int i2, int i3, int i4, @NonNull a.EnumC0838a enumC0838a, boolean z) throws sg.bigo.ads.core.mraid.d {
            e eVar = e.this;
            if (eVar.h == null) {
                throw new sg.bigo.ads.core.mraid.d("Unable to resize after the WebView is destroyed");
            }
            o oVar = eVar.f;
            if (oVar == o.LOADING || oVar == o.HIDDEN) {
                return;
            }
            if (oVar == o.EXPANDED) {
                throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an already expanded ad");
            }
            if (eVar.b == n.INTERSTITIAL) {
                throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an interstitial ad");
            }
            eVar.k.a();
            Context context = eVar.a;
            int iA = sg.bigo.ads.common.utils.e.a(context, i);
            int iA2 = sg.bigo.ads.common.utils.e.a(context, i2);
            int iA3 = sg.bigo.ads.common.utils.e.a(context, i3);
            int iA4 = sg.bigo.ads.common.utils.e.a(context, i4);
            Rect rect = eVar.e.g;
            int i5 = rect.left + iA3;
            int i6 = rect.top + iA4;
            Rect rect2 = new Rect(i5, i6, iA + i5, i6 + iA2);
            if (!z) {
                Rect rect3 = eVar.e.c;
                if (rect2.width() > rect3.width() || rect2.height() > rect3.height()) {
                    throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i + ", " + i2 + ") and offset (" + i3 + ", " + i4 + ") that doesn't allow the ad to appear within the max allowed size (" + eVar.e.d.width() + ", " + eVar.e.d.height() + ")");
                }
                rect2.offsetTo(e.a(rect3.left, rect2.left, rect3.right - rect2.width()), e.a(rect3.top, rect2.top, rect3.bottom - rect2.height()));
            }
            Rect rect4 = new Rect();
            eVar.d.a(enumC0838a, rect2, rect4);
            if (!eVar.e.c.contains(rect4)) {
                throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i + ", " + i2 + ") and offset (" + i3 + ", " + i4 + ") that doesn't allow the close region to appear within the max allowed size (" + eVar.e.d.width() + ", " + eVar.e.d.height() + ")");
            }
            if (!rect2.contains(rect4)) {
                throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i + ", " + iA2 + ") and offset (" + i3 + ", " + i4 + ") that don't allow the close region to appear within the resized ad.");
            }
            eVar.d.setCloseVisible(false);
            eVar.d.setClosePosition(enumC0838a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect2.width(), rect2.height());
            int i7 = rect2.left;
            Rect rect5 = eVar.e.c;
            layoutParams.leftMargin = i7 - rect5.left;
            layoutParams.topMargin = rect2.top - rect5.top;
            o oVar2 = eVar.f;
            if (oVar2 == o.DEFAULT) {
                eVar.c.removeView(eVar.h);
                eVar.c.setVisibility(4);
                eVar.d.addView(eVar.h, new FrameLayout.LayoutParams(-1, -1));
                eVar.j().addView(eVar.d, layoutParams);
            } else if (oVar2 == o.RESIZED) {
                eVar.d.setLayoutParams(layoutParams);
            }
            eVar.d.setClosePosition(enumC0838a);
            eVar.a(o.RESIZED);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void b(boolean z) {
            e.this.b(z);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(@NonNull String str) {
            e.this.a(str);
        }

        @Override // sg.bigo.ads.core.mraid.c.a
        public final void a(String str, String str2) {
            b bVar = e.this.g;
            if (bVar == null || !(bVar instanceof a)) {
                return;
            }
            ((a) bVar).a(str, str2);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(String str, sg.bigo.ads.common.i iVar) {
            e.this.a(str, iVar);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(@Nullable String str, boolean z) throws sg.bigo.ads.core.mraid.d {
            e.this.a(str, z);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(sg.bigo.ads.core.mraid.b bVar) {
            if (e.this.j.c()) {
                return;
            }
            e.this.i.a(bVar);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(boolean z) {
            if (e.this.j.c()) {
                return;
            }
            e.this.i.a(z);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(boolean z, i iVar) throws sg.bigo.ads.core.mraid.d {
            e.this.a(z, iVar);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final boolean a(@NonNull JsResult jsResult) {
            return e.this.a(jsResult);
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$4 */
    public class AnonymousClass4 implements c.b {
        public AnonymousClass4() {
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a() {
            e eVar = e.this;
            eVar.a(new Runnable() { // from class: sg.bigo.ads.core.mraid.e.5
                public AnonymousClass5() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    e eVar2 = e.this;
                    eVar2.j.a(h.b(eVar2.a), h.a(e.this.a), h.d(e.this.a), h.c(e.this.a), e.this.c());
                    e eVar3 = e.this;
                    eVar3.j.a(eVar3.f);
                    e eVar4 = e.this;
                    eVar4.j.a(eVar4.b);
                    sg.bigo.ads.core.mraid.c cVar = e.this.j;
                    cVar.a(cVar.b());
                    e.this.j.c("mraidbridge.notifyReadyEvent();");
                }
            });
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void b() {
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void c() {
            e.this.h();
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final boolean d() {
            return e.this.a();
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void e() {
            e.this.f();
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void f() {
            e.this.g();
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(int i, int i2, int i3, int i4, @NonNull a.EnumC0838a enumC0838a, boolean z) throws sg.bigo.ads.core.mraid.d {
            throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an expanded state");
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void b(boolean z) {
            e.this.b(z);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(@NonNull String str) {
            e.this.a(str);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(String str, @Nullable sg.bigo.ads.common.i iVar) {
            e.this.a(str, iVar);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(@Nullable String str, boolean z) {
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(sg.bigo.ads.core.mraid.b bVar) {
            e.this.i.a(bVar);
            e.this.j.a(bVar);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(boolean z) {
            e.this.i.a(z);
            e.this.j.a(z);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final void a(boolean z, i iVar) throws sg.bigo.ads.core.mraid.d {
            e.this.a(z, iVar);
        }

        @Override // sg.bigo.ads.core.mraid.c.b
        public final boolean a(@NonNull JsResult jsResult) {
            return e.this.a(jsResult);
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$5 */
    public class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar2 = e.this;
            eVar2.j.a(h.b(eVar2.a), h.a(e.this.a), h.d(e.this.a), h.c(e.this.a), e.this.c());
            e eVar3 = e.this;
            eVar3.j.a(eVar3.f);
            e eVar4 = e.this;
            eVar4.j.a(eVar4.b);
            sg.bigo.ads.core.mraid.c cVar = e.this.j;
            cVar.a(cVar.b());
            e.this.j.c("mraidbridge.notifyReadyEvent();");
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ Runnable b;

        public AnonymousClass6(View view, Runnable runnable) {
            view = view;
            runnable = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DisplayMetrics displayMetrics = e.this.a.getResources().getDisplayMetrics();
            j jVar = e.this.e;
            jVar.a.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
            jVar.a(jVar.a, jVar.b);
            int[] iArr = new int[2];
            ViewGroup viewGroupI = e.this.i();
            viewGroupI.getLocationOnScreen(iArr);
            j jVar2 = e.this.e;
            int i = iArr[0];
            int i2 = iArr[1];
            jVar2.c.set(i, i2, viewGroupI.getWidth() + i, viewGroupI.getHeight() + i2);
            jVar2.a(jVar2.c, jVar2.d);
            e.this.c.getLocationOnScreen(iArr);
            e eVar = e.this;
            j jVar3 = eVar.e;
            int i3 = iArr[0];
            int i4 = iArr[1];
            jVar3.g.set(i3, i4, eVar.c.getWidth() + i3, e.this.c.getHeight() + i4);
            jVar3.a(jVar3.g, jVar3.h);
            view.getLocationOnScreen(iArr);
            j jVar4 = e.this.e;
            int i5 = iArr[0];
            int i6 = iArr[1];
            jVar4.e.set(i5, i6, view.getWidth() + i5, view.getHeight() + i6);
            jVar4.a(jVar4.e, jVar4.f);
            e eVar2 = e.this;
            eVar2.i.a(eVar2.e);
            if (e.this.j.c()) {
                e eVar3 = e.this;
                eVar3.j.a(eVar3.e);
            }
            Runnable runnable = runnable;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$7 */
    public class AnonymousClass7 implements a.InterfaceC0837a {
        public AnonymousClass7() {
        }

        @Override // sg.bigo.ads.core.mraid.a.InterfaceC0837a
        public final void a(float f) {
            e.this.i.c("mraidbridge.notifyAudioVolumeChangeEvent(" + f + ");");
        }
    }

    public interface a extends b {
        void a(String str, String str2);
    }

    public interface b {
        void a();

        void a(@NonNull String str, @Nullable sg.bigo.ads.common.i iVar);

        boolean a(Activity activity, int i);

        void b();

        boolean b(Activity activity, int i);

        void c();

        void d();

        void e();

        void f();

        void g();
    }

    public class c {
        int a;
        int b;

        private c() {
            this.a = -1;
            this.b = -1;
        }

        public final void a() {
            int measuredWidth = e.this.h.getMeasuredWidth();
            int measuredHeight = e.this.h.getMeasuredHeight();
            this.a = measuredWidth;
            this.b = measuredHeight;
        }

        public /* synthetic */ c(e eVar, byte b) {
            this();
        }
    }

    public interface d {
        void a();
    }

    @VisibleForTesting
    /* renamed from: sg.bigo.ads.core.mraid.e$e */
    public static class C0840e {

        @NonNull
        final Handler a = new Handler(Looper.getMainLooper());

        @Nullable
        a b;

        /* renamed from: sg.bigo.ads.core.mraid.e$e$a */
        public static class a {

            @NonNull
            final View[] a;

            @NonNull
            final Handler b;

            @Nullable
            Runnable c;
            int d;
            final Runnable e;

            /* renamed from: sg.bigo.ads.core.mraid.e$e$a$1 */
            public class AnonymousClass1 implements Runnable {

                /* renamed from: sg.bigo.ads.core.mraid.e$e$a$1$1 */
                public class ViewTreeObserverOnPreDrawListenerC08411 implements ViewTreeObserver.OnPreDrawListener {
                    final /* synthetic */ View a;

                    public ViewTreeObserverOnPreDrawListenerC08411(View view) {
                        view = view;
                    }

                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        view.getViewTreeObserver().removeOnPreDrawListener(this);
                        a.a(a.this);
                        return true;
                    }
                }

                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    for (View view : a.this.a) {
                        if (view.getHeight() > 0 || view.getWidth() > 0) {
                            a.a(a.this);
                        } else {
                            view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: sg.bigo.ads.core.mraid.e.e.a.1.1
                                final /* synthetic */ View a;

                                public ViewTreeObserverOnPreDrawListenerC08411(View view2) {
                                    view = view2;
                                }

                                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                                public final boolean onPreDraw() {
                                    view.getViewTreeObserver().removeOnPreDrawListener(this);
                                    a.a(a.this);
                                    return true;
                                }
                            });
                        }
                    }
                }
            }

            private a(@NonNull Handler handler, @NonNull View[] viewArr) {
                this.e = new Runnable() { // from class: sg.bigo.ads.core.mraid.e.e.a.1

                    /* renamed from: sg.bigo.ads.core.mraid.e$e$a$1$1 */
                    public class ViewTreeObserverOnPreDrawListenerC08411 implements ViewTreeObserver.OnPreDrawListener {
                        final /* synthetic */ View a;

                        public ViewTreeObserverOnPreDrawListenerC08411(View view2) {
                            view = view2;
                        }

                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            view.getViewTreeObserver().removeOnPreDrawListener(this);
                            a.a(a.this);
                            return true;
                        }
                    }

                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        for (View view2 : a.this.a) {
                            if (view2.getHeight() > 0 || view2.getWidth() > 0) {
                                a.a(a.this);
                            } else {
                                view2.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: sg.bigo.ads.core.mraid.e.e.a.1.1
                                    final /* synthetic */ View a;

                                    public ViewTreeObserverOnPreDrawListenerC08411(View view22) {
                                        view = view22;
                                    }

                                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                                    public final boolean onPreDraw() {
                                        view.getViewTreeObserver().removeOnPreDrawListener(this);
                                        a.a(a.this);
                                        return true;
                                    }
                                });
                            }
                        }
                    }
                };
                this.b = handler;
                this.a = viewArr;
            }

            public final void a() {
                this.b.removeCallbacks(this.e);
                this.c = null;
            }

            public /* synthetic */ a(Handler handler, View[] viewArr, byte b) {
                this(handler, viewArr);
            }

            public static /* synthetic */ void a(a aVar) {
                Runnable runnable;
                int i = aVar.d - 1;
                aVar.d = i;
                if (i != 0 || (runnable = aVar.c) == null) {
                    return;
                }
                runnable.run();
                aVar.c = null;
            }
        }

        public final void a() {
            a aVar = this.b;
            if (aVar != null) {
                aVar.a();
                this.b = null;
            }
        }
    }

    public e(@NonNull Context context, @NonNull n nVar) {
        this(context, nVar, new sg.bigo.ads.core.mraid.c(nVar), new sg.bigo.ads.core.mraid.c(n.INTERSTITIAL), new C0840e());
    }

    public static int a(int i, int i2, int i3) {
        return Math.max(i, Math.min(i2, i3));
    }

    private void l() {
        this.i.a();
        this.h = null;
    }

    private void m() {
        this.j.a();
        this.p = null;
    }

    @VisibleForTesting
    private void n() throws sg.bigo.ads.core.mraid.d {
        int iA;
        i iVar = this.u;
        if (iVar != i.NONE) {
            iA = iVar.d;
        } else {
            if (this.t) {
                o();
                return;
            }
            Activity activity = this.l.get();
            if (activity == null) {
                throw new sg.bigo.ads.core.mraid.d("Unable to set MRAID expand orientation to 'none'; expected passed in Activity Context.");
            }
            iA = sg.bigo.ads.common.aa.b.a(activity);
        }
        a(iA);
    }

    @VisibleForTesting
    private void o() {
        Integer num;
        j().setSystemUiVisibility(this.s);
        Activity activity = this.l.get();
        if (activity != null && (num = this.q) != null) {
            b bVar = this.g;
            if (bVar != null && bVar.b(activity, num.intValue())) {
                return;
            } else {
                activity.setRequestedOrientation(this.q.intValue());
            }
        }
        this.q = null;
    }

    private boolean p() {
        return !this.d.a.isVisible();
    }

    private void q() {
        if (this.y != null) {
            this.a.getContentResolver().unregisterContentObserver(this.y);
            this.y = null;
        }
    }

    @Nullable
    public final c.C0839c b() {
        return this.j.c() ? this.p : this.h;
    }

    @VisibleForTesting
    public final boolean c() {
        Activity activity = this.l.get();
        if (activity == null || b() == null) {
            return false;
        }
        if (this.b != n.INLINE) {
            return true;
        }
        return h.a(activity);
    }

    public final void d() {
        this.w = false;
        k();
        c.C0839c c0839c = this.h;
        if (c0839c != null) {
            c0839c.onResume();
        }
        c.C0839c c0839c2 = this.p;
        if (c0839c2 != null) {
            c0839c2.onResume();
        }
    }

    public final void e() {
        this.n.a();
        try {
            sg.bigo.ads.common.d.a.a().a(this);
        } catch (IllegalArgumentException e) {
            if (!e.getMessage().contains("Receiver not registered")) {
                throw e;
            }
        }
        if (!this.w) {
            a(true);
        }
        u.b(this.d);
        l();
        m();
        o();
        q();
        this.m = null;
        u.b(this.c);
        u.b(this.d);
        this.x = true;
    }

    public final void f() {
        b bVar;
        if (this.b != n.INTERSTITIAL || (bVar = this.g) == null) {
            return;
        }
        bVar.g();
    }

    @VisibleForTesting
    public final void g() {
        o oVar;
        o oVar2;
        ViewGroup.LayoutParams layoutParams;
        c.C0839c c0839c;
        if (this.h == null || (oVar = this.f) == o.LOADING || oVar == (oVar2 = o.HIDDEN)) {
            return;
        }
        o oVar3 = o.EXPANDED;
        if (oVar == oVar3 || this.b == n.INTERSTITIAL) {
            o();
        }
        o oVar4 = this.f;
        if (oVar4 != o.RESIZED && oVar4 != oVar3) {
            if (oVar4 == o.DEFAULT) {
                this.c.setVisibility(4);
                a(oVar2);
                return;
            }
            return;
        }
        if (!this.j.c() || (c0839c = this.p) == null) {
            this.d.removeView(this.h);
            this.c.addView(this.h, new FrameLayout.LayoutParams(-1, -1));
            this.c.setVisibility(0);
        } else {
            m();
            this.d.removeView(c0839c);
        }
        c cVar = this.k;
        c.C0839c c0839c2 = e.this.h;
        if (c0839c2 != null && cVar.a > 0 && cVar.b > 0 && (layoutParams = c0839c2.getLayoutParams()) != null) {
            layoutParams.width = cVar.a;
            layoutParams.height = cVar.b;
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
            }
            e.this.h.setLayoutParams(layoutParams);
        }
        u.b(this.d);
        a(o.DEFAULT);
    }

    @VisibleForTesting
    public final void h() {
        b bVar = this.g;
        if (bVar != null) {
            bVar.c();
        }
    }

    @NonNull
    public final ViewGroup i() {
        ViewGroup viewGroup = this.m;
        if (viewGroup != null) {
            return viewGroup;
        }
        View viewA = u.a(this.l.get(), this.c);
        return viewA instanceof ViewGroup ? (ViewGroup) viewA : this.c;
    }

    @NonNull
    public final ViewGroup j() {
        if (this.m == null) {
            this.m = i();
        }
        return this.m;
    }

    public final void k() {
        o oVar;
        if (this.x || (oVar = this.f) == o.LOADING || oVar == o.HIDDEN || this.h == null) {
            return;
        }
        Context context = this.a;
        if (this.y != null) {
            q();
        }
        this.y = new sg.bigo.ads.core.mraid.a(this.z, context.getApplicationContext(), new a.InterfaceC0837a() { // from class: sg.bigo.ads.core.mraid.e.7
            public AnonymousClass7() {
            }

            @Override // sg.bigo.ads.core.mraid.a.InterfaceC0837a
            public final void a(float f) {
                e.this.i.c("mraidbridge.notifyAudioVolumeChangeEvent(" + f + ");");
            }
        });
        context.getApplicationContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.y);
    }

    @VisibleForTesting
    private e(@NonNull Context context, @NonNull n nVar, @NonNull sg.bigo.ads.core.mraid.c cVar, @NonNull sg.bigo.ads.core.mraid.c cVar2, @NonNull C0840e c0840e) {
        o oVar = o.LOADING;
        this.f = oVar;
        this.t = true;
        this.u = i.NONE;
        this.w = true;
        this.x = false;
        AnonymousClass3 anonymousClass3 = new c.a() { // from class: sg.bigo.ads.core.mraid.e.3
            public AnonymousClass3() {
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a() {
                e eVar = e.this;
                eVar.i.a(h.b(eVar.a), h.a(eVar.a), h.d(eVar.a), h.c(eVar.a), eVar.c());
                eVar.i.a(eVar.b);
                sg.bigo.ads.core.mraid.c cVar3 = eVar.i;
                cVar3.a(cVar3.b());
                eVar.i.a(eVar.e);
                eVar.k();
                eVar.a(o.DEFAULT);
                eVar.i.c("mraidbridge.notifyReadyEvent();");
                b bVar = e.this.g;
                if (bVar != null) {
                    bVar.a();
                }
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void b() {
                b bVar = e.this.g;
                if (bVar != null) {
                    bVar.b();
                }
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void c() {
                e.this.h();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final boolean d() {
                return e.this.a();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void e() {
                e.this.f();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void f() {
                e.this.g();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(int i, int i2, int i3, int i4, @NonNull a.EnumC0838a enumC0838a, boolean z) throws sg.bigo.ads.core.mraid.d {
                e eVar = e.this;
                if (eVar.h == null) {
                    throw new sg.bigo.ads.core.mraid.d("Unable to resize after the WebView is destroyed");
                }
                o oVar2 = eVar.f;
                if (oVar2 == o.LOADING || oVar2 == o.HIDDEN) {
                    return;
                }
                if (oVar2 == o.EXPANDED) {
                    throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an already expanded ad");
                }
                if (eVar.b == n.INTERSTITIAL) {
                    throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an interstitial ad");
                }
                eVar.k.a();
                Context context2 = eVar.a;
                int iA = sg.bigo.ads.common.utils.e.a(context2, i);
                int iA2 = sg.bigo.ads.common.utils.e.a(context2, i2);
                int iA3 = sg.bigo.ads.common.utils.e.a(context2, i3);
                int iA4 = sg.bigo.ads.common.utils.e.a(context2, i4);
                Rect rect = eVar.e.g;
                int i5 = rect.left + iA3;
                int i6 = rect.top + iA4;
                Rect rect2 = new Rect(i5, i6, iA + i5, i6 + iA2);
                if (!z) {
                    Rect rect3 = eVar.e.c;
                    if (rect2.width() > rect3.width() || rect2.height() > rect3.height()) {
                        throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i + ", " + i2 + ") and offset (" + i3 + ", " + i4 + ") that doesn't allow the ad to appear within the max allowed size (" + eVar.e.d.width() + ", " + eVar.e.d.height() + ")");
                    }
                    rect2.offsetTo(e.a(rect3.left, rect2.left, rect3.right - rect2.width()), e.a(rect3.top, rect2.top, rect3.bottom - rect2.height()));
                }
                Rect rect4 = new Rect();
                eVar.d.a(enumC0838a, rect2, rect4);
                if (!eVar.e.c.contains(rect4)) {
                    throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i + ", " + i2 + ") and offset (" + i3 + ", " + i4 + ") that doesn't allow the close region to appear within the max allowed size (" + eVar.e.d.width() + ", " + eVar.e.d.height() + ")");
                }
                if (!rect2.contains(rect4)) {
                    throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i + ", " + iA2 + ") and offset (" + i3 + ", " + i4 + ") that don't allow the close region to appear within the resized ad.");
                }
                eVar.d.setCloseVisible(false);
                eVar.d.setClosePosition(enumC0838a);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect2.width(), rect2.height());
                int i7 = rect2.left;
                Rect rect5 = eVar.e.c;
                layoutParams.leftMargin = i7 - rect5.left;
                layoutParams.topMargin = rect2.top - rect5.top;
                o oVar22 = eVar.f;
                if (oVar22 == o.DEFAULT) {
                    eVar.c.removeView(eVar.h);
                    eVar.c.setVisibility(4);
                    eVar.d.addView(eVar.h, new FrameLayout.LayoutParams(-1, -1));
                    eVar.j().addView(eVar.d, layoutParams);
                } else if (oVar22 == o.RESIZED) {
                    eVar.d.setLayoutParams(layoutParams);
                }
                eVar.d.setClosePosition(enumC0838a);
                eVar.a(o.RESIZED);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void b(boolean z) {
                e.this.b(z);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(@NonNull String str) {
                e.this.a(str);
            }

            @Override // sg.bigo.ads.core.mraid.c.a
            public final void a(String str, String str2) {
                b bVar = e.this.g;
                if (bVar == null || !(bVar instanceof a)) {
                    return;
                }
                ((a) bVar).a(str, str2);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(String str, sg.bigo.ads.common.i iVar) {
                e.this.a(str, iVar);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(@Nullable String str, boolean z) throws sg.bigo.ads.core.mraid.d {
                e.this.a(str, z);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(sg.bigo.ads.core.mraid.b bVar) {
                if (e.this.j.c()) {
                    return;
                }
                e.this.i.a(bVar);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(boolean z) {
                if (e.this.j.c()) {
                    return;
                }
                e.this.i.a(z);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(boolean z, i iVar) throws sg.bigo.ads.core.mraid.d {
                e.this.a(z, iVar);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final boolean a(@NonNull JsResult jsResult) {
                return e.this.a(jsResult);
            }
        };
        this.A = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new c.b() { // from class: sg.bigo.ads.core.mraid.e.4
            public AnonymousClass4() {
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a() {
                e eVar = e.this;
                eVar.a(new Runnable() { // from class: sg.bigo.ads.core.mraid.e.5
                    public AnonymousClass5() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        e eVar2 = e.this;
                        eVar2.j.a(h.b(eVar2.a), h.a(e.this.a), h.d(e.this.a), h.c(e.this.a), e.this.c());
                        e eVar3 = e.this;
                        eVar3.j.a(eVar3.f);
                        e eVar4 = e.this;
                        eVar4.j.a(eVar4.b);
                        sg.bigo.ads.core.mraid.c cVar3 = e.this.j;
                        cVar3.a(cVar3.b());
                        e.this.j.c("mraidbridge.notifyReadyEvent();");
                    }
                });
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void b() {
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void c() {
                e.this.h();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final boolean d() {
                return e.this.a();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void e() {
                e.this.f();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void f() {
                e.this.g();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(int i, int i2, int i3, int i4, @NonNull a.EnumC0838a enumC0838a, boolean z) throws sg.bigo.ads.core.mraid.d {
                throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an expanded state");
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void b(boolean z) {
                e.this.b(z);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(@NonNull String str) {
                e.this.a(str);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(String str, @Nullable sg.bigo.ads.common.i iVar) {
                e.this.a(str, iVar);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(@Nullable String str, boolean z) {
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(sg.bigo.ads.core.mraid.b bVar) {
                e.this.i.a(bVar);
                e.this.j.a(bVar);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(boolean z) {
                e.this.i.a(z);
                e.this.j.a(z);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(boolean z, i iVar) throws sg.bigo.ads.core.mraid.d {
                e.this.a(z, iVar);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final boolean a(@NonNull JsResult jsResult) {
                return e.this.a(jsResult);
            }
        };
        this.B = anonymousClass4;
        this.C = -1;
        this.z = new Handler(Looper.getMainLooper());
        this.a = context;
        this.l = context instanceof Activity ? new WeakReference<>((Activity) context) : new WeakReference<>(null);
        this.b = nVar;
        this.i = cVar;
        this.j = cVar2;
        this.n = c0840e;
        this.k = new c(this, (byte) 0);
        this.f = oVar;
        this.e = new j(context, context.getResources().getDisplayMetrics().density);
        this.c = new FrameLayout(context);
        sg.bigo.ads.core.mraid.a.a aVar = new sg.bigo.ads.core.mraid.a.a(context);
        this.d = aVar;
        aVar.setOnCloseListener(new a.b() { // from class: sg.bigo.ads.core.mraid.e.1
            public AnonymousClass1() {
            }

            @Override // sg.bigo.ads.core.mraid.a.a.b
            public final void a() {
                e.this.g();
            }
        });
        View view = new View(context);
        view.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.core.mraid.e.2
            public AnonymousClass2() {
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        aVar.addView(view, new FrameLayout.LayoutParams(-1, -1));
        sg.bigo.ads.common.d.a.a().a(context, this);
        cVar.a = anonymousClass3;
        cVar2.a = anonymousClass4;
        this.v = new h();
        this.r = 4871;
    }

    @VisibleForTesting
    private void a(int i) throws sg.bigo.ads.core.mraid.d {
        Activity activity = this.l.get();
        if (activity == null || !a(this.u)) {
            throw new sg.bigo.ads.core.mraid.d("Attempted to lock orientation to unsupported value: " + this.u.name());
        }
        if (this.q == null) {
            this.q = Integer.valueOf(activity.getRequestedOrientation());
        }
        b bVar = this.g;
        if (bVar == null || !bVar.a(activity, i)) {
            activity.setRequestedOrientation(i);
        }
    }

    @VisibleForTesting
    public final void b(boolean z) {
        if (z == p()) {
            return;
        }
        this.d.setCloseVisible(!z);
    }

    @Override // sg.bigo.ads.common.d.b
    public final void a(Context context, Intent intent) {
        int rotation;
        if (!"android.intent.action.CONFIGURATION_CHANGED".equals(intent.getAction()) || (rotation = ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay().getRotation()) == this.C) {
            return;
        }
        this.C = rotation;
        a((Runnable) null);
    }

    private static void a(@NonNull WebView webView, boolean z) {
        if (z) {
            webView.stopLoading();
            webView.loadUrl("");
        }
        webView.onPause();
    }

    public final void a(@Nullable Runnable runnable) {
        this.n.a();
        c.C0839c c0839cB = b();
        if (c0839cB == null) {
            return;
        }
        C0840e c0840e = this.n;
        C0840e.a aVar = new C0840e.a(c0840e.a, new View[]{this.c, c0839cB}, (byte) 0);
        c0840e.b = aVar;
        aVar.c = new Runnable() { // from class: sg.bigo.ads.core.mraid.e.6
            final /* synthetic */ View a;
            final /* synthetic */ Runnable b;

            public AnonymousClass6(View c0839cB2, Runnable runnable2) {
                view = c0839cB2;
                runnable = runnable2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DisplayMetrics displayMetrics = e.this.a.getResources().getDisplayMetrics();
                j jVar = e.this.e;
                jVar.a.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
                jVar.a(jVar.a, jVar.b);
                int[] iArr = new int[2];
                ViewGroup viewGroupI = e.this.i();
                viewGroupI.getLocationOnScreen(iArr);
                j jVar2 = e.this.e;
                int i = iArr[0];
                int i2 = iArr[1];
                jVar2.c.set(i, i2, viewGroupI.getWidth() + i, viewGroupI.getHeight() + i2);
                jVar2.a(jVar2.c, jVar2.d);
                e.this.c.getLocationOnScreen(iArr);
                e eVar = e.this;
                j jVar3 = eVar.e;
                int i3 = iArr[0];
                int i4 = iArr[1];
                jVar3.g.set(i3, i4, eVar.c.getWidth() + i3, e.this.c.getHeight() + i4);
                jVar3.a(jVar3.g, jVar3.h);
                view.getLocationOnScreen(iArr);
                j jVar4 = e.this.e;
                int i5 = iArr[0];
                int i6 = iArr[1];
                jVar4.e.set(i5, i6, view.getWidth() + i5, view.getHeight() + i6);
                jVar4.a(jVar4.e, jVar4.f);
                e eVar2 = e.this;
                eVar2.i.a(eVar2.e);
                if (e.this.j.c()) {
                    e eVar3 = e.this;
                    eVar3.j.a(eVar3.e);
                }
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        };
        aVar.d = aVar.a.length;
        aVar.b.post(aVar.e);
    }

    @VisibleForTesting
    public final void a(@NonNull String str) {
        MraidVideoActivity.a(this.a, str);
    }

    @VisibleForTesting
    public final void a(@NonNull String str, @Nullable sg.bigo.ads.common.i iVar) {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if ("tel".equalsIgnoreCase(scheme) || NotificationCompat.CATEGORY_VOICEMAIL.equalsIgnoreCase(scheme) || "sms".equalsIgnoreCase(scheme) || "mailto".equalsIgnoreCase(scheme) || "geo".equalsIgnoreCase(scheme) || "google.streetview".equalsIgnoreCase(scheme)) {
            sg.bigo.ads.common.t.a.a(2, "MraidController", String.format("Uri scheme %s is not allowed.", uri.getScheme()));
            return;
        }
        b bVar = this.g;
        if (bVar != null) {
            bVar.a(str, iVar);
        }
    }

    public final void a(@NonNull String str, @Nullable d dVar) {
        a(dVar);
        this.i.a(str);
    }

    public final void a(@Nullable String str, boolean z) throws sg.bigo.ads.core.mraid.d {
        sg.bigo.ads.core.mraid.a.a aVar;
        c.C0839c c0839c;
        if (this.h == null) {
            throw new sg.bigo.ads.core.mraid.d("Unable to expand after the WebView is destroyed");
        }
        if (this.b == n.INTERSTITIAL) {
            return;
        }
        o oVar = this.f;
        o oVar2 = o.DEFAULT;
        if (oVar == oVar2 || oVar == o.RESIZED) {
            n();
            boolean z2 = str != null;
            if (z2) {
                c.C0839c c0839cA = sg.bigo.ads.core.mraid.c.a(this.a);
                this.p = c0839cA;
                if (c0839cA == null) {
                    return;
                }
                this.j.a(c0839cA);
                this.j.b(str);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            o oVar3 = this.f;
            if (oVar3 == oVar2) {
                this.s = j().getSystemUiVisibility();
                j().setSystemUiVisibility(this.r);
                if (z2) {
                    aVar = this.d;
                    c0839c = this.p;
                } else {
                    this.k.a();
                    this.c.removeView(this.h);
                    this.c.setVisibility(4);
                    aVar = this.d;
                    c0839c = this.h;
                }
                aVar.addView(c0839c, layoutParams);
                j().addView(this.d, new FrameLayout.LayoutParams(-1, -1));
            } else if (oVar3 == o.RESIZED && z2) {
                this.d.removeView(this.h);
                this.c.addView(this.h, layoutParams);
                this.c.setVisibility(4);
                this.d.addView(this.p, layoutParams);
            }
            this.d.setLayoutParams(layoutParams);
            b(z);
            a(o.EXPANDED);
        }
    }

    public final void a(@Nullable d dVar) {
        c.C0839c c0839cA = sg.bigo.ads.core.mraid.c.a(this.a);
        this.h = c0839cA;
        if (c0839cA == null) {
            return;
        }
        if (dVar != null) {
            dVar.a();
        }
        this.i.a(this.h);
        this.c.addView(this.h, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void a(@NonNull o oVar) {
        sg.bigo.ads.common.t.a.a(0, 3, "MraidController", "MRAID state set to ".concat(String.valueOf(oVar)));
        o oVar2 = this.f;
        this.f = oVar;
        this.i.a(oVar);
        sg.bigo.ads.core.mraid.c cVar = this.j;
        if (cVar.c) {
            cVar.a(oVar);
        }
        b bVar = this.g;
        if (bVar != null) {
            o oVar3 = o.EXPANDED;
            if (oVar == oVar3) {
                bVar.d();
            } else if ((oVar2 == oVar3 && oVar == o.DEFAULT) || oVar == o.HIDDEN) {
                bVar.f();
            } else {
                o oVar4 = o.RESIZED;
                if ((oVar2 == oVar4 && oVar == o.DEFAULT) || oVar == oVar4) {
                    bVar.e();
                }
            }
        }
        a((Runnable) null);
    }

    public final void a(boolean z) {
        this.w = true;
        q();
        c.C0839c c0839c = this.h;
        if (c0839c != null) {
            a(c0839c, z);
        }
        c.C0839c c0839c2 = this.p;
        if (c0839c2 != null) {
            a(c0839c2, z);
        }
    }

    @VisibleForTesting
    public final void a(boolean z, i iVar) throws sg.bigo.ads.core.mraid.d {
        if (!a(iVar)) {
            throw new sg.bigo.ads.core.mraid.d("Unable to force orientation to ".concat(String.valueOf(iVar)));
        }
        this.t = z;
        this.u = iVar;
        if (this.f == o.EXPANDED || (this.b == n.INTERSTITIAL && !this.w)) {
            n();
        }
    }

    @VisibleForTesting
    public final boolean a() {
        l lVar = this.o;
        if (lVar != null) {
            return lVar.b();
        }
        return true;
    }

    private static boolean a(int i, int i2) {
        return (i & i2) != 0;
    }

    @VisibleForTesting
    public final boolean a(@NonNull JsResult jsResult) {
        l lVar = this.o;
        if (lVar != null) {
            return lVar.a();
        }
        jsResult.confirm();
        return true;
    }

    @VisibleForTesting
    private boolean a(i iVar) throws PackageManager.NameNotFoundException {
        ActivityInfo activityInfo;
        if (iVar == i.NONE) {
            return true;
        }
        Activity activity = this.l.get();
        if (activity == null) {
            return false;
        }
        try {
            activityInfo = activity.getPackageManager().getActivityInfo(new ComponentName(activity, activity.getClass()), 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return a(activityInfo.configChanges, 128) && a(activityInfo.configChanges, 1024);
    }
}
