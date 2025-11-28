package com.kwai.network.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.h9;
import com.kwai.network.a.t9;
import com.kwai.network.library.crash.handler.AnrHandler;
import com.kwai.network.library.crash.handler.NativeCrashHandler;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public class e9 {
    public static volatile boolean a = false;
    public static volatile boolean b = false;
    public static boolean c;
    public static boolean d;

    public static class a extends t9 {
        public void a(ExceptionMessage exceptionMessage, @Nullable CountDownLatch countDownLatch) {
            try {
                if (!this.a.isEmpty()) {
                    try {
                        Iterator<t9.a> it = this.a.iterator();
                        while (it.hasNext()) {
                            t9.a next = it.next();
                            a(next.a, next.b, null);
                            it.remove();
                        }
                    } catch (Throwable th) {
                        nd.d(th);
                    }
                }
                a(exceptionMessage, 1, countDownLatch);
            } catch (Throwable th2) {
                nd.d(th2);
                this.a.add(new t9.a(exceptionMessage, 1));
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            }
        }
    }

    public static class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                e9.a();
            } catch (Throwable unused) {
            }
        }
    }

    static {
        new Handler(Looper.getMainLooper());
        new AtomicBoolean(false);
        c = false;
        d = false;
    }

    public static /* synthetic */ void a(Throwable th) {
        try {
            if (f.a(th)) {
                f.b(th);
            }
        } catch (Throwable th2) {
            nd.d(th2);
        }
    }

    public static synchronized void b() {
        if (!a) {
            a = true;
            z7.a().postDelayed(new b(), TimeUnit.SECONDS.toMillis(g9.f));
        }
    }

    public static /* synthetic */ void a() {
        nd.a("AdExceptionCollector", "reportJavaException");
        w9 w9Var = new w9();
        w9Var.a = n9.b().h;
        w9Var.a(new File(f.c(), "java_crash/dump"));
        if (c) {
            nd.a("AdExceptionCollector", "reportAnrException");
            s9 s9Var = new s9();
            s9Var.a = AnrHandler.m11890oOOoooOOoo().h;
            s9Var.a(new File(f.c(), "anr_log/dump"));
        }
        if (d) {
            nd.a("AdExceptionCollector", "reportNativeException");
            x9 x9Var = new x9();
            x9Var.a = NativeCrashHandler.m11894oOooOoOooO().h;
            x9Var.a(new File(f.c(), "native_crash_log/dump"));
        }
    }

    public static void b(@NonNull final Throwable th) {
        i8.a(new Runnable() { // from class: com.kwai.network.a.OOo0ŻOOo0૭Ż
            @Override // java.lang.Runnable
            public final void run() {
                e9.a(th);
            }
        });
    }

    public static void a(@NonNull f9 f9Var) {
        if (f9Var.i == null || b) {
            return;
        }
        b = true;
        c = f9Var.g;
        d = f9Var.h;
        try {
            Context context = f9Var.i;
            aa.a = context;
            String str = f9Var.k;
            f.k = context;
            f.l = str;
            h9 h9Var = h9.a.a;
            h9Var.b = f9Var;
            h9Var.c = SystemClock.elapsedRealtime();
            h9Var.a.a(f9Var.d, f9Var.e);
            a(f9Var.i);
            b();
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context) {
        n9 n9VarB = n9.b();
        File file = new File(f.c(), "java_crash/dump");
        i9 i9Var = new i9() { // from class: com.kwai.network.a.OOoOŽOOoOࣗŽ
            @Override // com.kwai.network.a.i9
            public final void a(int i, ExceptionMessage exceptionMessage) {
                e9.a(i, exceptionMessage);
            }
        };
        a aVar = new a();
        n9VarB.c = file;
        if (!file.exists()) {
            n9VarB.c.mkdirs();
        }
        File file2 = n9VarB.c;
        StringBuilder sb = new StringBuilder();
        String str = m9.i;
        sb.append(str);
        sb.append("-");
        sb.append(n9VarB.b);
        sb.append(".dump");
        n9VarB.d = new File(file2, sb.toString());
        n9VarB.e = new File(n9VarB.c, str + "-" + n9VarB.b + ".log");
        n9VarB.f = new File(n9VarB.c, str + "-" + n9VarB.b + ".jtrace");
        n9VarB.g = new File(n9VarB.c, str + "-" + n9VarB.b + ".minfo");
        n9VarB.a = i9Var;
        n9VarB.h = aVar;
        if (h9.a.a.b.f) {
            File file3 = new File("sdcard/kwad_ex/java_crash/dump");
            m9.j = file3;
            if (!file3.exists()) {
                m9.j.mkdirs();
            }
        }
        Thread.setDefaultUncaughtExceptionHandler(new o9(context));
    }

    public static /* synthetic */ void a(int i, ExceptionMessage exceptionMessage) {
        i9 i9Var = h9.a.a.b.j;
        if (i9Var != null) {
            i9Var.a(i, exceptionMessage);
        }
    }
}
