package p253oOO00oOO00;

import android.app.Activity;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p257oOO0oOO0.InterfaceC6518oOooOoOooO;
import p257oOO0oOO0.oOOoooOOoo;

/* renamed from: oOO00ʮoOO00ࢣʮ.O0oOOŲO0oOOࢲŲ */
/* loaded from: classes4.dex */
public class C6507O0oOOO0oOO implements p257oOO0oOO0.oOoOoOoO {

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final Handler f18060O0O0oO0O0o = new Handler(Looper.getMainLooper());

    /* renamed from: O000oŠO000o͗Š */
    public final Object f18061O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public volatile long f18062O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public final Object f18063oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final int f18064oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public Application f18065oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public WeakReference f18066oOooooOooo;

    /* renamed from: oOO00ʮoOO00ࢣʮ.O0oOOŲO0oOOࢲŲ$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements Runnable {

        /* renamed from: oOOooşoOOooವş */
        public final C6506O0oO0O0oO0 f18068oOOoooOOoo;

        public /* synthetic */ oOoOoOoO(C6507O0oOOO0oOO c6507O0oOOO0oOO, C6506O0oO0O0oO0 c6506O0oO0O0oO0, oOooOoOooO oooooooooo) {
            this(c6506O0oO0O0oO0);
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC6518oOooOoOooO interfaceC6518oOooOoOooO = C6507O0oOOO0oOO.this.f18066oOooooOooo != null ? (InterfaceC6518oOooOoOooO) C6507O0oOOO0oOO.this.f18066oOooooOooo.get() : null;
            if (interfaceC6518oOooOoOooO != null) {
                interfaceC6518oOooOoOooO.cancel();
            }
            InterfaceC6518oOooOoOooO interfaceC6518oOooOoOooOM17975O0Oo0O0Oo0 = C6507O0oOOO0oOO.this.m17975O0Oo0O0Oo0(this.f18068oOOoooOOoo);
            C6507O0oOOO0oOO.this.f18066oOooooOooo = new WeakReference(interfaceC6518oOooOoOooOM17975O0Oo0O0Oo0);
            interfaceC6518oOooOoOooOM17975O0Oo0O0Oo0.setDuration(this.f18068oOOoooOOoo.f18059oOooooOooo);
            interfaceC6518oOooOoOooOM17975O0Oo0O0Oo0.setText(this.f18068oOOoooOOoo.f18058oOooOoOooO);
            interfaceC6518oOooOoOooOM17975O0Oo0O0Oo0.show();
        }

        public oOoOoOoO(C6506O0oO0O0oO0 c6506O0oO0O0oO0) {
            this.f18068oOOoooOOoo = c6506O0oO0O0oO0;
        }
    }

    /* renamed from: oOO00ʮoOO00ࢣʮ.O0oOOŲO0oOOࢲŲ$oOoooĚoOoooюĚ */
    public class RunnableC6508oOooooOooo implements Runnable {
        public RunnableC6508oOooooOooo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC6518oOooOoOooO interfaceC6518oOooOoOooO = C6507O0oOOO0oOO.this.f18066oOooooOooo != null ? (InterfaceC6518oOooOoOooO) C6507O0oOOO0oOO.this.f18066oOooooOooo.get() : null;
            if (interfaceC6518oOooOoOooO == null) {
                return;
            }
            interfaceC6518oOooOoOooO.cancel();
        }

        public /* synthetic */ RunnableC6508oOooooOooo(C6507O0oOOO0oOO c6507O0oOOO0oOO, oOooOoOooO oooooooooo) {
            this();
        }
    }

    public C6507O0oOOO0oOO() {
        this(0);
    }

    /* renamed from: O00ooťO00ooӂť */
    public boolean m17972O00ooO00oo(Context context) {
        return ((NotificationManager) context.getSystemService(NotificationManager.class)).areNotificationsEnabled();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public boolean m17973O0O0oO0O0o(InterfaceC6518oOooOoOooO interfaceC6518oOooOoOooO) {
        return (interfaceC6518oOooOoOooO instanceof p253oOO00oOO00.oOoOoOoO) || Build.VERSION.SDK_INT < 30;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public void m17974O0OOoO0OOo() {
        f18060O0O0oO0O0o.postAtTime(new RunnableC6508oOooooOooo(), this.f18061O000oO000o, SystemClock.uptimeMillis());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public InterfaceC6518oOooOoOooO m17975O0Oo0O0Oo0(C6506O0oO0O0oO0 c6506O0oO0O0oO0) {
        Activity activityM17978O0o0OO0o0O = m17978O0o0OO0o0O();
        int i = Build.VERSION.SDK_INT;
        InterfaceC6518oOooOoOooO oooooooooo = Settings.canDrawOverlays(this.f18065oOooOoOooO) ? new oOOoooOOoo(this.f18065oOooOoOooO) : (c6506O0oO0O0oO0.f18056oOOoooOOoo || !m17979O0o0oO0o0o(activityM17978O0o0OO0o0O)) ? i == 25 ? new O0OOoO0OOo(this.f18065oOooOoOooO) : (i >= 29 || m17972O00ooO00oo(this.f18065oOooOoOooO)) ? new O0Oo0O0Oo0(this.f18065oOooOoOooO) : new O00ooO00oo(this.f18065oOooOoOooO) : new C6512oOooooOooo(activityM17978O0o0OO0o0O);
        if (!m17973O0O0oO0O0o(oooooooooo) && m17981O0oOOO0oOO()) {
            return oooooooooo;
        }
        m17976O0OooO0Ooo(oooooooooo, c6506O0oO0O0oO0.f18053O000oO000o);
        return oooooooooo;
    }

    /* renamed from: O0OooūO0Oooېū */
    public void m17976O0OooO0Ooo(InterfaceC6518oOooOoOooO interfaceC6518oOooOoOooO, oOOoooOOoo oooooooooo) {
        interfaceC6518oOooOoOooO.setView(oooooooooo.mo43O00ooO00oo(this.f18065oOooOoOooO));
        interfaceC6518oOooOoOooO.setGravity(oooooooooo.m18055oOooooOooo(), oooooooooo.m18053oOoOoOoO(), oooooooooo.m18052oOOoooOOoo());
        interfaceC6518oOooOoOooO.setMargin(oooooooooo.m18051O000oO000o(), oooooooooo.m18054oOooOoOooO());
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public int m17977O0o00O0o00(C6506O0oO0O0oO0 c6506O0oO0O0oO0) {
        int i = c6506O0oO0O0oO0.f18059oOooooOooo;
        if (i == 0) {
            return 1000;
        }
        return i == 1 ? 1500 : 0;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public Activity m17978O0o0OO0o0O() {
        return C6511oOooOoOooO.m18008oOooooOooo().m18010oOooOoOooO();
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public boolean m17979O0o0oO0o0o(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        return !activity.isDestroyed();
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public boolean m17980O0oO0O0oO0(long j) throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        try {
            Method method = Class.forName("android.app.compat.CompatChanges").getMethod("isChangeEnabled", Long.TYPE);
            method.setAccessible(true);
            return Boolean.parseBoolean(String.valueOf(method.invoke(null, Long.valueOf(j))));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public boolean m17981O0oOOO0oOO() {
        return m17980O0oO0O0oO0(147798919L);
    }

    @Override // p257oOO0oOO0.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo17982oOoOoOoO(C6506O0oO0O0oO0 c6506O0oO0O0oO0) {
        int i = this.f18064oOoOoOoO;
        if (i == 0) {
            m17974O0OOoO0OOo();
            f18060O0O0oO0O0o.postAtTime(new oOoOoOoO(c6506O0oO0O0oO0), this.f18063oOOoooOOoo, SystemClock.uptimeMillis() + c6506O0oO0O0oO0.f18057oOoOoOoO + (c6506O0oO0O0oO0.f18056oOOoooOOoo ? 0 : 200));
        } else {
            if (i != 1) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() + c6506O0oO0O0oO0.f18057oOoOoOoO + (c6506O0oO0O0oO0.f18056oOOoooOOoo ? 0 : 200);
            long jM17977O0o00O0o00 = m17977O0o00O0o00(c6506O0oO0O0oO0);
            if (jUptimeMillis < this.f18062O00ooO00oo + jM17977O0o00O0o00) {
                jUptimeMillis = this.f18062O00ooO00oo + jM17977O0o00O0o00;
            }
            f18060O0O0oO0O0o.postAtTime(new oOoOoOoO(c6506O0oO0O0oO0), this.f18063oOOoooOOoo, jUptimeMillis);
            this.f18062O00ooO00oo = jUptimeMillis;
        }
    }

    @Override // p257oOO0oOO0.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo17983oOooOoOooO(Application application) {
        this.f18065oOooOoOooO = application;
    }

    @Override // p257oOO0oOO0.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public int mo17984oOooooOooo(CharSequence charSequence) {
        return charSequence.length() > 20 ? 1 : 0;
    }

    public C6507O0oOOO0oOO(int i) {
        this.f18063oOOoooOOoo = new Object();
        this.f18061O000oO000o = new Object();
        this.f18064oOoOoOoO = i;
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("Please don't pass non-existent toast show strategy");
        }
    }
}
