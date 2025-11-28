package p161OoooOOoooO;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import p147Ooo0OOoo0O.Oo0o0Oo0o0;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OoooOƟOoooOˡƟ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0OOoO0OOo implements O0Oo0O0Oo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Set f4648oOooOoOooO = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public volatile boolean f4649oOooooOooo;

    /* renamed from: OoooOƟOoooOˡƟ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements ViewTreeObserver.OnDrawListener {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ View f4651oOOoooOOoo;

        /* renamed from: OoooOƟOoooOˡƟ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public class RunnableC0065oOooOoOooO implements Runnable {

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final /* synthetic */ ViewTreeObserver.OnDrawListener f4653oOOoooOOoo;

            public RunnableC0065oOooOoOooO(ViewTreeObserver.OnDrawListener onDrawListener) {
                this.f4653oOOoooOOoo = onDrawListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                Oo0o0Oo0o0.m3601oOooooOooo().m3604O0OOoO0OOo();
                O0OOoO0OOo.this.f4649oOooooOooo = true;
                O0OOoO0OOo.m4030oOooooOooo(oOooOoOooO.this.f4651oOOoooOOoo, this.f4653oOOoooOOoo);
                O0OOoO0OOo.this.f4648oOooOoOooO.clear();
            }
        }

        public oOooOoOooO(View view) {
            this.f4651oOOoooOOoo = view;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            O0o00O0o00.m16124Oo00oOo00o(new RunnableC0065oOooOoOooO(this));
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m4030oOooooOooo(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
    }

    @Override // p161OoooOOoooO.O0Oo0O0Oo0
    /* renamed from: oOooOęoOooOၑę */
    public void mo4028oOooOoOooO(Activity activity) {
        if (!this.f4649oOooooOooo && this.f4648oOooOoOooO.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new oOooOoOooO(decorView));
        }
    }
}
