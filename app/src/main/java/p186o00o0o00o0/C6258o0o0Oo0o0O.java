package p186o00o0o00o0;

import com.bytedance.applog.ILogger;
import com.bytedance.applog.log.ILogProcessor;
import com.bytedance.applog.log.LogInfo;

/* renamed from: o00o0Ʃo00o0శƩ.o0o0Oƾo0o0Oĉƾ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6258o0o0Oo0o0O implements ILogProcessor {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ILogger f16720oOooOoOooO;

    public C6258o0o0Oo0o0O(ILogger iLogger) {
        this.f16720oOooOoOooO = iLogger;
    }

    @Override // com.bytedance.applog.log.ILogProcessor
    public void onLog(LogInfo logInfo) {
        ILogger iLogger = this.f16720oOooOoOooO;
        if (iLogger != null) {
            iLogger.log(logInfo.getMessage(), logInfo.getThrowable());
        }
    }
}
