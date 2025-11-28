package p153OooOOOooOO;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;
import p196o0O0o0O0.InterfaceC6335O0OooO0Ooo;
import p303oo0ooo0o.InterfaceC6598oOooOoOooO;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: OooOOɲOooOOҍɲ.OoO0oƋOoO0oǯƋ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C1399OoO0oOoO0o implements Thread.UncaughtExceptionHandler {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AtomicBoolean f4537O000oO000o = new AtomicBoolean(false);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC6598oOooOoOooO f4538oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Thread.UncaughtExceptionHandler f4539oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f4540oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC6335O0OooO0Ooo f4541oOooooOooo;

    /* renamed from: OooOOɲOooOOҍɲ.OoO0oƋOoO0oǯƋ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        void mo3828oOooOoOooO(InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo, Thread thread, Throwable th);
    }

    public C1399OoO0oOoO0o(oOooOoOooO oooooooooo, InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, InterfaceC6598oOooOoOooO interfaceC6598oOooOoOooO) {
        this.f4540oOooOoOooO = oooooooooo;
        this.f4541oOooooOooo = interfaceC6335O0OooO0Ooo;
        this.f4539oOoOoOoO = uncaughtExceptionHandler;
        this.f4538oOOoooOOoo = interfaceC6598oOooOoOooO;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m3884oOooOoOooO() {
        return this.f4537O000oO000o.get();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean m3885oOooooOooo(Thread thread, Throwable th) {
        if (thread == null) {
            O00ooO00oo.m18593O00ooO00oo().m18601oOOoooOOoo("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            O00ooO00oo.m18593O00ooO00oo().m18601oOOoooOOoo("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.f4538oOOoooOOoo.mo18619oOooooOooo()) {
            return true;
        }
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f4537O000oO000o.set(true);
        try {
            try {
                if (m3885oOooooOooo(thread, th)) {
                    this.f4540oOooOoOooO.mo3828oOooOoOooO(this.f4541oOooooOooo, thread, th);
                } else {
                    O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Uncaught exception will not be recorded by Crashlytics.");
                }
            } catch (Exception e) {
                O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("An error occurred in the uncaught exception handler", e);
                if (this.f4539oOoOoOoO != null) {
                }
            }
            if (this.f4539oOoOoOoO != null) {
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Completed exception processing. Invoking default exception handler.");
                this.f4539oOoOoOoO.uncaughtException(thread, th);
            } else {
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.f4537O000oO000o.set(false);
        } catch (Throwable th2) {
            if (this.f4539oOoOoOoO != null) {
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Completed exception processing. Invoking default exception handler.");
                this.f4539oOoOoOoO.uncaughtException(thread, th);
            } else {
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.f4537O000oO000o.set(false);
            throw th2;
        }
    }
}
