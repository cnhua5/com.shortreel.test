package p186o00o0o00o0;

import android.util.Log;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LoggerImpl;

/* renamed from: o00o0Ʃo00o0శƩ.oO0oOǖoO0oOฒǖ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC6274oO0oOoO0oO implements Runnable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f16754O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f16755O00ooO00oo = Log.getStackTraceString(new RuntimeException("origin stacktrace"));

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Runnable f16756oOOoooOOoo;

    public RunnableC6274oO0oOoO0oO(Runnable runnable, String str) {
        this.f16756oOOoooOOoo = runnable;
        this.f16754O000oO000o = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f16756oOOoooOOoo.run();
        } catch (Throwable th) {
            IAppLogLogger iAppLogLoggerGlobal = LoggerImpl.global();
            StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("Oaid#Thread:");
            sbM16348oOooooOooo.append(this.f16754O000oO000o);
            sbM16348oOooooOooo.append(" exception\n");
            sbM16348oOooooOooo.append(this.f16755O00ooO00oo);
            iAppLogLoggerGlobal.error(1, sbM16348oOooooOooo.toString(), th, new Object[0]);
        }
    }
}
