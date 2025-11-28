package p153OooOOOooOO;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.thinkup.core.common.n.mo;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p156OooOOooO.InterfaceC1421oOooooOooo;
import p156OooOOooO.oOooOoOooO;
import p169OooOoo.InterfaceC1452oOooOoOooO;
import p185o00Oo00O.O0O0oO0O0o;
import p196o0O0o0O0.InterfaceC6335O0OooO0Ooo;
import p213o0Oo0O.C6387oOooOoOooO;
import p213o0Oo0O.oOoOoOoO;
import p256oOO0oOO0.O000oO000o;
import p303oo0ooo0o.InterfaceC6598oOooOoOooO;
import p303oo0ooo0o.O00ooO00oo;
import p303oo0ooo0o.O0Oo0O0Oo0;
import p325ooo0ooo0.C6692O0o0oO0o0o;

/* renamed from: OooOOɲOooOOҍɲ.Oo0OoƃOo0Oo෦ƃ */
/* loaded from: classes5.dex */
public class C1397Oo0OoOo0Oo {

    /* renamed from: O00ooťO00ooӂť */
    public Oo0o0Oo0o0 f4511O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public Oo0o0Oo0o0 f4512O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public boolean f4513O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public C1391O0oOoO0oOo f4514O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final Ooo00Ooo00 f4515O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final O0O0oO0O0o f4516O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final InterfaceC1421oOooooOooo f4517O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public final InterfaceC1452oOooOoOooO f4518O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public final C1388O0o0oO0o0o f4519O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final InterfaceC6598oOooOoOooO f4520O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public final O0Oo0O0Oo0 f4521O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final CrashlyticsWorkers f4522O0oo0O0oo0;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final OoOO0OoOO0 f4524oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Context f4525oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final O000oO000o f4526oOooooOooo;

    /* renamed from: O000oŠO000o͗Š */
    public final long f4510O000oO000o = System.currentTimeMillis();

    /* renamed from: oOOooşoOOooವş */
    public final C1410OoooOooo f4523oOOoooOOoo = new C1410OoooOooo();

    public C1397Oo0OoOo0Oo(O000oO000o o000oO000o, Ooo00Ooo00 ooo00Ooo00, InterfaceC6598oOooOoOooO interfaceC6598oOooOoOooO, OoOO0OoOO0 ooOO0OoOO0, InterfaceC1421oOooooOooo interfaceC1421oOooooOooo, InterfaceC1452oOooOoOooO interfaceC1452oOooOoOooO, O0O0oO0O0o o0O0oO0O0o, C1388O0o0oO0o0o c1388O0o0oO0o0o, O0Oo0O0Oo0 o0Oo0O0Oo0, CrashlyticsWorkers crashlyticsWorkers) {
        this.f4526oOooooOooo = o000oO000o;
        this.f4524oOoOoOoO = ooOO0OoOO0;
        this.f4525oOooOoOooO = o000oO000o.m18028O0o0OO0o0O();
        this.f4515O0OooO0Ooo = ooo00Ooo00;
        this.f4520O0oOOO0oOO = interfaceC6598oOooOoOooO;
        this.f4517O0o0OO0o0O = interfaceC1421oOooooOooo;
        this.f4518O0o0oO0o0o = interfaceC1452oOooOoOooO;
        this.f4516O0o00O0o00 = o0O0oO0O0o;
        this.f4519O0oO0O0oO0 = c1388O0o0oO0o0o;
        this.f4521O0oOoO0oOo = o0Oo0O0Oo0;
        this.f4522O0oo0O0oo0 = crashlyticsWorkers;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static String m3835O0o0oO0o0o() {
        return "20.0.0";
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static boolean m3836O0oO0O0oO0(String str, boolean z) {
        if (!z) {
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", mo.on0);
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", mo.on0);
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        Log.e("FirebaseCrashlytics", mo.on0);
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", mo.on0);
        return false;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final void m3841O0OOoO0OOo() {
        try {
            this.f4513O0OOoO0OOo = Boolean.TRUE.equals((Boolean) this.f4522O0oo0O0oo0.common.m19021oOoOoOoO().submit(new Callable() { // from class: OooOOɲOooOOҍɲ.O0oooŷO0oooـŷ
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.f4495oOOoooOOoo.f4514O0Oo0O0Oo0.m3799O0ooO0oo());
                }
            }).get(3L, TimeUnit.SECONDS));
        } catch (Exception unused) {
            this.f4513O0OOoO0OOo = false;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public boolean m3842O0Oo0O0Oo0() {
        return this.f4511O00ooO00oo.m3853oOoOoOoO();
    }

    /* renamed from: O0OooūO0Oooېū */
    public final void m3843O0OooO0Ooo(InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo) {
        CrashlyticsWorkers.m11364oOoOoOoO();
        m3850O0ooO0oo();
        try {
            try {
                this.f4517O0o0OO0o0O.mo4004oOooOoOooO(new oOooOoOooO() { // from class: OooOOɲOooOOҍɲ.OOoOŽOOoOࣗŽ
                    @Override // p156OooOOooO.oOooOoOooO
                    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
                    public final void mo3831oOooOoOooO(String str) {
                        this.f4503oOooOoOooO.m3846O0oOOO0oOO(str);
                    }
                });
                this.f4514O0Oo0O0Oo0.m3816o0000o0000();
                if (!interfaceC6335O0OooO0Ooo.mo16841oOooOoOooO().f17071oOooooOooo.f17073oOooOoOooO) {
                    O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Collection of crash reports disabled in Crashlytics settings.");
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.f4514O0Oo0O0Oo0.m3805Oo0OoOo0Oo(interfaceC6335O0OooO0Ooo)) {
                    O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Previous sessions could not be finalized.");
                }
                this.f4514O0Oo0O0Oo0.m3818o000oo000o(interfaceC6335O0OooO0Ooo.mo16842oOooooOooo());
                m3848O0oo0O0oo0();
            } catch (Exception e) {
                O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Crashlytics encountered a problem during asynchronous initialization.", e);
                m3848O0oo0O0oo0();
            }
        } catch (Throwable th) {
            m3848O0oo0O0oo0();
            throw th;
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public Task m3844O0o00O0o00(final InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo) {
        return this.f4522O0oo0O0oo0.common.m19020oOOoooOOoo(new Runnable() { // from class: OooOOɲOooOOҍɲ.O0oo0ŴO0oo0ဉŴ
            @Override // java.lang.Runnable
            public final void run() {
                this.f4494oOOoooOOoo.m3843O0OooO0Ooo(interfaceC6335O0OooO0Ooo);
            }
        });
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final void m3845O0o0OO0o0O(final InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo) throws ExecutionException, InterruptedException, TimeoutException {
        Future<?> futureSubmit = this.f4522O0oo0O0oo0.common.m19021oOoOoOoO().submit(new Runnable() { // from class: OooOOɲOooOOҍɲ.OOo0ŻOOo0૭Ż
            @Override // java.lang.Runnable
            public final void run() {
                this.f4502oOOoooOOoo.m3843O0OooO0Ooo(interfaceC6335O0OooO0Ooo);
            }
        });
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Crashlytics was interrupted during initialization.", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Crashlytics timed out during initialization.", e3);
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public void m3846O0oOOO0oOO(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.f4510O000oO000o;
        this.f4522O0oo0O0oo0.common.m19020oOOoooOOoo(new Runnable() { // from class: OooOOɲOooOOҍɲ.Oo00oƀOo00oરƀ
            @Override // java.lang.Runnable
            public final void run() {
                C1397Oo0OoOo0Oo c1397Oo0OoOo0Oo = this.f4506oOOoooOOoo;
                c1397Oo0OoOo0Oo.f4522O0oo0O0oo0.diskWrite.m19020oOOoooOOoo(new Runnable() { // from class: OooOOɲOooOOҍɲ.Oo0OOƂOo0OOஐƂ
                    @Override // java.lang.Runnable
                    public final void run() {
                        c1397Oo0OoOo0Oo.f4514O0Oo0O0Oo0.m3822o00Ooo00Oo(j, str);
                    }
                });
            }
        });
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public void m3847O0oOoO0oOo(final Throwable th, final Map map) {
        this.f4522O0oo0O0oo0.common.m19020oOOoooOOoo(new Runnable() { // from class: OooOOɲOooOOҍɲ.O0ooŵO0ooॷŵ
            @Override // java.lang.Runnable
            public final void run() {
                this.f4498oOOoooOOoo.f4514O0Oo0O0Oo0.m3821o00OOo00OO(Thread.currentThread(), th, map);
            }
        });
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public void m3848O0oo0O0oo0() {
        CrashlyticsWorkers.m11364oOoOoOoO();
        try {
            if (this.f4511O00ooO00oo.m3852oOOoooOOoo()) {
                return;
            }
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Initialization marker file was not properly removed.");
        } catch (Exception e) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public boolean m3849O0oooO0ooo(C1415oOooOoOooO c1415oOooOoOooO, InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo) {
        if (!m3836O0oO0O0oO0(c1415oOooOoOooO.f4601oOooooOooo, O0Oo0O0Oo0.m3736O0Oo0O0Oo0(this.f4525oOooOoOooO, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String strM3731oOoOoOoO = new O0OOoO0OOo().m3731oOoOoOoO();
        try {
            this.f4512O0O0oO0O0o = new Oo0o0Oo0o0("crash_marker", this.f4516O0o00O0o00);
            this.f4511O00ooO00oo = new Oo0o0Oo0o0("initialization_marker", this.f4516O0o00O0o00);
            C6692O0o0oO0o0o c6692O0o0oO0o0o = new C6692O0o0oO0o0o(strM3731oOoOoOoO, this.f4516O0o00O0o00, this.f4522O0oo0O0oo0);
            p325ooo0ooo0.O000oO000o o000oO000o = new p325ooo0ooo0.O000oO000o(this.f4516O0o00O0o00);
            C6387oOooOoOooO c6387oOooOoOooO = new C6387oOooOoOooO(1024, new oOoOoOoO(10));
            this.f4521O0oOoO0oOo.m18613oOooooOooo(c6692O0o0oO0o0o);
            this.f4514O0Oo0O0Oo0 = new C1391O0oOoO0oOo(this.f4525oOooOoOooO, this.f4515O0OooO0Ooo, this.f4524oOoOoOoO, this.f4516O0o00O0o00, this.f4512O0O0oO0O0o, c1415oOooOoOooO, c6692O0o0oO0o0o, o000oO000o, o000o000.m3937O0OooO0Ooo(this.f4525oOooOoOooO, this.f4515O0OooO0Ooo, this.f4516O0o00O0o00, c1415oOooOoOooO, o000oO000o, c6692O0o0oO0o0o, c6387oOooOoOooO, interfaceC6335O0OooO0Ooo, this.f4523oOOoooOOoo, this.f4519O0oO0O0oO0, this.f4522O0oo0O0oo0), this.f4520O0oOOO0oOO, this.f4518O0o0oO0o0o, this.f4519O0oO0O0oO0, this.f4522O0oo0O0oo0);
            boolean zM3842O0Oo0O0Oo0 = m3842O0Oo0O0Oo0();
            m3841O0OOoO0OOo();
            this.f4514O0Oo0O0Oo0.m3803Oo00oOo00o(strM3731oOoOoOoO, Thread.getDefaultUncaughtExceptionHandler(), interfaceC6335O0OooO0Ooo);
            if (!zM3842O0Oo0O0Oo0 || !O0Oo0O0Oo0.m3756oOOoooOOoo(this.f4525oOooOoOooO)) {
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Successfully configured exception handler.");
                return true;
            }
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            m3845O0o0OO0o0O(interfaceC6335O0OooO0Ooo);
            return false;
        } catch (Exception e) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Crashlytics was not started due to an exception during initialization", e);
            this.f4514O0Oo0O0Oo0 = null;
            return false;
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public void m3850O0ooO0oo() {
        CrashlyticsWorkers.m11364oOoOoOoO();
        this.f4511O00ooO00oo.m3854oOooOoOooO();
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Initialization marker file was created.");
    }

    /* renamed from: OOOoźOOOoօź */
    public void m3851OOOoOOOo(final Map map) {
        if (map.isEmpty()) {
            return;
        }
        this.f4522O0oo0O0oo0.common.m19020oOOoooOOoo(new Runnable() { // from class: OooOOɲOooOOҍɲ.OOOoźOOOoօź
            @Override // java.lang.Runnable
            public final void run() {
                this.f4500oOOoooOOoo.f4514O0Oo0O0Oo0.m3819o000o000(map);
            }
        });
    }
}
