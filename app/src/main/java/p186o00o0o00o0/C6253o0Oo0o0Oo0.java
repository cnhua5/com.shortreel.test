package p186o00o0o00o0;

import android.util.Log;
import com.bytedance.applog.log.ILogProcessor;
import com.bytedance.applog.log.LogInfo;
import com.bytedance.applog.log.LogInfoBuilder;

/* renamed from: o00o0Ʃo00o0శƩ.o0Oo0Ƹo0Oo0۝Ƹ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6253o0Oo0o0Oo0 implements ILogProcessor {
    public C6253o0Oo0o0Oo0(C6210OOo0OOo0 c6210OOo0OOo0) {
        LogInfoBuilder logInfoBuilderThread = LogInfo.builder().appId(c6210OOo0OOo0.f16547O0o0oO0o0o).level(1).thread(Thread.currentThread().getName());
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("Console logger debug is:");
        sbM16348oOooooOooo.append(c6210OOo0OOo0.f16566OoOoOOoOoO);
        onLog(logInfoBuilderThread.message(sbM16348oOooooOooo.toString()).build());
    }

    @Override // com.bytedance.applog.log.ILogProcessor
    public void onLog(LogInfo logInfo) {
        int level = logInfo.getLevel();
        if (level == 2) {
            Log.i("AppLog", logInfo.toLiteString());
            return;
        }
        if (level == 3) {
            Log.w("AppLog", logInfo.toLiteString(), logInfo.getThrowable());
        } else if (level == 4 || level == 5) {
            Log.e("AppLog", logInfo.toLiteString(), logInfo.getThrowable());
        } else {
            Log.d("AppLog", logInfo.toLiteString());
        }
    }
}
