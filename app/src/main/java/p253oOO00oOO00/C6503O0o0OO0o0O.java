package p253oOO00oOO00;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;

/* renamed from: oOO00ʮoOO00ࢣʮ.O0o0OŮO0o0OࢎŮ */
/* loaded from: classes4.dex */
public final class C6503O0o0OO0o0O {

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final Handler f18043O0OOoO0OOo = new Handler(Looper.getMainLooper());

    /* renamed from: O000oŠO000o͗Š */
    public boolean f18044O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final Runnable f18045O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final Runnable f18046O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş */
    public boolean f18047oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final String f18048oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final oOoOoOoO f18049oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public C6510O0oo0O0oo0 f18050oOooooOooo;

    /* renamed from: oOO00ʮoOO00ࢣʮ.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę */
    public class oOooOoOooO implements Runnable {
        public oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WindowManager windowManagerM17996oOooOoOooO = C6503O0o0OO0o0O.this.f18050oOooooOooo.m17996oOooOoOooO();
            if (windowManagerM17996oOooOoOooO == null) {
                return;
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.flags = 152;
            layoutParams.packageName = C6503O0o0OO0o0O.this.f18048oOoOoOoO;
            layoutParams.gravity = C6503O0o0OO0o0O.this.f18049oOooOoOooO.m18005oOOoooOOoo();
            layoutParams.x = C6503O0o0OO0o0O.this.f18049oOooOoOooO.m18003O0OooO0Ooo();
            layoutParams.y = C6503O0o0OO0o0O.this.f18049oOooOoOooO.m18004O0o00O0o00();
            layoutParams.verticalMargin = C6503O0o0OO0o0O.this.f18049oOooOoOooO.m18001O0OOoO0OOo();
            layoutParams.horizontalMargin = C6503O0o0OO0o0O.this.f18049oOooOoOooO.m17998O000oO000o();
            layoutParams.windowAnimations = C6503O0o0OO0o0O.this.f18049oOooOoOooO.m18007oOooooOooo();
            layoutParams.setTitle("Toast");
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                layoutParams.setFitInsetsIgnoringVisibility(true);
            }
            if (C6503O0o0OO0o0O.this.f18044O000oO000o) {
                if (i >= 26) {
                    layoutParams.type = 2038;
                    layoutParams.flags &= -17;
                } else {
                    layoutParams.type = 2003;
                }
            }
            try {
                windowManagerM17996oOooOoOooO.addView(C6503O0o0OO0o0O.this.f18049oOooOoOooO.m18002O0Oo0O0Oo0(), layoutParams);
                C6503O0o0OO0o0O.f18043O0OOoO0OOo.postDelayed(new Runnable() { // from class: oOO00ʮoOO00ࢣʮ.O0o00ŬO0o00̹Ŭ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6503O0o0OO0o0O.this.m17958O0O0oO0O0o();
                    }
                }, C6503O0o0OO0o0O.this.f18049oOooOoOooO.m18006oOoOoOoO() == 1 ? C6503O0o0OO0o0O.this.f18049oOooOoOooO.m17999O00ooO00oo() : C6503O0o0OO0o0O.this.f18049oOooOoOooO.m18000O0O0oO0O0o());
                C6503O0o0OO0o0O.this.f18050oOooooOooo.m17997oOooooOooo(C6503O0o0OO0o0O.this);
                C6503O0o0OO0o0O.this.m17962O0o00O0o00(true);
                C6503O0o0OO0o0O c6503O0o0OO0o0O = C6503O0o0OO0o0O.this;
                c6503O0o0OO0o0O.m17961O0OooO0Ooo(c6503O0o0OO0o0O.f18049oOooOoOooO.m18002O0Oo0O0Oo0());
            } catch (WindowManager.BadTokenException e) {
                e = e;
                e.printStackTrace();
            } catch (IllegalStateException e2) {
                e = e2;
                e.printStackTrace();
            }
        }
    }

    /* renamed from: oOO00ʮoOO00ࢣʮ.O0o0OŮO0o0OࢎŮ$oOoooĚoOoooюĚ */
    public class RunnableC6504oOooooOooo implements Runnable {
        public RunnableC6504oOooooOooo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    WindowManager windowManagerM17996oOooOoOooO = C6503O0o0OO0o0O.this.f18050oOooooOooo.m17996oOooOoOooO();
                    if (windowManagerM17996oOooOoOooO != null) {
                        windowManagerM17996oOooOoOooO.removeViewImmediate(C6503O0o0OO0o0O.this.f18049oOooOoOooO.m18002O0Oo0O0Oo0());
                    }
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                }
            } finally {
                C6503O0o0OO0o0O.this.f18050oOooooOooo.m17995oOoOoOoO();
                C6503O0o0OO0o0O.this.m17962O0o00O0o00(false);
            }
        }
    }

    public C6503O0o0OO0o0O(Activity activity, oOoOoOoO oooooooo) {
        this((Context) activity, oooooooo);
        this.f18044O000oO000o = false;
        this.f18050oOooooOooo = new C6510O0oo0O0oo0(activity);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void m17958O0O0oO0O0o() {
        if (m17960O0Oo0O0Oo0()) {
            Handler handler = f18043O0OOoO0OOo;
            handler.removeCallbacks(this.f18045O00ooO00oo);
            if (m17959O0OOoO0OOo()) {
                this.f18046O0O0oO0O0o.run();
            } else {
                handler.removeCallbacks(this.f18046O0O0oO0O0o);
                handler.post(this.f18046O0O0oO0O0o);
            }
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final boolean m17959O0OOoO0OOo() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public boolean m17960O0Oo0O0Oo0() {
        return this.f18047oOOoooOOoo;
    }

    /* renamed from: O0OooūO0Oooېū */
    public final void m17961O0OooO0Ooo(View view) {
        AccessibilityEvent accessibilityEventObtain;
        Context context = view.getContext();
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            if (Build.VERSION.SDK_INT >= 30) {
                accessibilityEventObtain = AbstractC6502O0OooO0Ooo.m17951oOooOoOooO();
                accessibilityEventObtain.setEventType(64);
            } else {
                accessibilityEventObtain = AccessibilityEvent.obtain(64);
            }
            accessibilityEventObtain.setClassName(Toast.class.getName());
            accessibilityEventObtain.setPackageName(context.getPackageName());
            view.dispatchPopulateAccessibilityEvent(accessibilityEventObtain);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void m17962O0o00O0o00(boolean z) {
        this.f18047oOOoooOOoo = z;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void m17963O0o0OO0o0O() {
        if (m17960O0Oo0O0Oo0()) {
            return;
        }
        if (m17959O0OOoO0OOo()) {
            this.f18045O00ooO00oo.run();
            return;
        }
        Handler handler = f18043O0OOoO0OOo;
        handler.removeCallbacks(this.f18045O00ooO00oo);
        handler.post(this.f18045O00ooO00oo);
    }

    public C6503O0o0OO0o0O(Application application, oOoOoOoO oooooooo) {
        this((Context) application, oooooooo);
        this.f18044O000oO000o = true;
        this.f18050oOooooOooo = new C6510O0oo0O0oo0(application);
    }

    public C6503O0o0OO0o0O(Context context, oOoOoOoO oooooooo) {
        this.f18045O00ooO00oo = new oOooOoOooO();
        this.f18046O0O0oO0O0o = new RunnableC6504oOooooOooo();
        this.f18049oOooOoOooO = oooooooo;
        this.f18048oOoOoOoO = context.getPackageName();
    }
}
