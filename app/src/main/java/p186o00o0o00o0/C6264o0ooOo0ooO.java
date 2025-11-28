package p186o00o0o00o0;

import android.os.Process;
import com.bytedance.applog.exception.AppCrashType;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.C2762oOooOoOooO;
import java.lang.Thread;
import java.util.Collections;
import org.json.JSONObject;
import p186o00o0o00o0.O0OOoO0OOo;

/* renamed from: o00o0Ʃo00o0శƩ.o0ooOǇo0ooO݁Ǉ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6264o0ooOo0ooO implements Thread.UncaughtExceptionHandler {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static volatile C6264o0ooOo0ooO f16727oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Thread.UncaughtExceptionHandler f16728oOooOoOooO = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: o00o0Ʃo00o0శƩ.o0ooOǇo0ooO݁Ǉ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements O0OOoO0OOo.O000oO000o {
        public oOooOoOooO(C6264o0ooOo0ooO c6264o0ooOo0ooO) {
        }

        @Override // p186o00o0o00o0.O0OOoO0OOo.O000oO000o
        public boolean a(C6210OOo0OOo0 c6210OOo0OOo0) {
            return c6210OOo0OOo0.getInitConfig() != null && AppCrashType.hasJavaCrashType(c6210OOo0OOo0.getInitConfig().getTrackCrashType());
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.o0ooOǇo0ooO݁Ǉ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C6265oOooooOooo implements O0OOoO0OOo.oOOoooOOoo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ C2762oOooOoOooO f16729oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Throwable f16730oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ O0OOoO0OOo.O000oO000o f16731oOooooOooo;

        public C6265oOooooOooo(C6264o0ooOo0ooO c6264o0ooOo0ooO, Throwable th, O0OOoO0OOo.O000oO000o o000oO000o, C2762oOooOoOooO c2762oOooOoOooO) {
            this.f16730oOooOoOooO = th;
            this.f16731oOooooOooo = o000oO000o;
            this.f16729oOoOoOoO = c2762oOooOoOooO;
        }

        @Override // p186o00o0o00o0.O0OOoO0OOo.oOOoooOOoo
        public void a(C6210OOo0OOo0 c6210OOo0OOo0) {
            if (c6210OOo0OOo0.getInitConfig() != null && c6210OOo0OOo0.getInitConfig().isMonitorEnabled()) {
                AbstractC6279oOO0oOO0.m16582O000oO000o(c6210OOo0OOo0.getMonitor(), this.f16730oOooOoOooO);
            }
            if (this.f16731oOooooOooo.a(c6210OOo0OOo0)) {
                c6210OOo0OOo0.receive(this.f16729oOoOoOoO);
                c6210OOo0OOo0.flush();
            }
        }
    }

    public C6264o0ooOo0ooO() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static synchronized void m16557oOooOoOooO() {
        if (f16727oOooooOooo == null) {
            f16727oOooooOooo = new C6264o0ooOo0ooO();
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        oOooOoOooO oooooooooo = new oOooOoOooO(this);
        try {
            if (!O0OOoO0OOo.m16354O0O0oO0O0o(oooooooooo)) {
                O0OOoO0OOo.m16357oOoOoOoO(new C6269oO00ooO00o(this, th));
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f16728oOooOoOooO;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                    return;
                } else {
                    Process.killProcess(Process.myPid());
                    System.exit(10);
                    return;
                }
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("$is_backstage", !OO0o0OO0o0.f16494O000oO000o);
                jSONObject.put("$event_time", jCurrentTimeMillis);
                jSONObject.put("$crash_thread", thread.getName());
                jSONObject.put("$crash_process", AbstractC6307ooO0OooO0O.m16660Oo0OOOo0OO());
                StringBuilder sb = new StringBuilder();
                for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                    sb.append(cause.toString());
                    for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                        sb.append("\n\tat ");
                        sb.append(stackTraceElement);
                    }
                }
                jSONObject.put("$detailed_stack", sb.length() > 2000 ? sb.substring(0, 2000) : sb.toString());
            } catch (Throwable th2) {
                LoggerImpl.global().error(Collections.singletonList("ExceptionHandler"), "Collect crash params failed", th2, new Object[0]);
            }
            O0OOoO0OOo.m16357oOoOoOoO(new C6265oOooooOooo(this, th, oooooooooo, new C2762oOooOoOooO("$crash", jSONObject)));
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f16728oOooOoOooO;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            } else {
                Process.killProcess(Process.myPid());
                System.exit(10);
            }
        } catch (Throwable unused) {
        }
    }
}
