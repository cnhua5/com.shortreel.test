package p186o00o0o00o0;

import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LoggerImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: o00o0Ʃo00o0శƩ.o0o0ƽo0o0Ȋƽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6259o0o0o0o0 extends Throwable {
    @Override // java.lang.Throwable
    public void printStackTrace() {
        String string;
        IAppLogLogger iAppLogLoggerGlobal = LoggerImpl.global();
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("AppLog assert failed: ");
        Throwable cause = getCause();
        if (cause == null || (string = cause.getMessage()) == null) {
            StackTraceElement[] stackTrace = getStackTrace();
            Intrinsics.checkExpressionValueIsNotNull(stackTrace, "stackTrace");
            string = !(stackTrace.length == 0) ? getStackTrace()[0].toString() : "function interrupt";
        }
        sbM16348oOooooOooo.append((Object) string);
        iAppLogLoggerGlobal.ast(sbM16348oOooooOooo.toString(), getCause(), new Object[0]);
    }
}
