package com.kwai.network.library.crash.handler;

import androidx.annotation.Keep;
import com.kwai.network.a.fa;
import com.kwai.network.a.h9;
import com.kwai.network.a.i9;
import com.kwai.network.a.m9;
import com.kwai.network.a.nd;
import com.kwai.network.a.v9;
import com.kwai.network.a.x9;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.library.crash.model.message.NativeExceptionMessage;
import java.io.File;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public final class NativeCrashHandler extends m9 {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static ExceptionMessage f13323oOooooOooo = new NativeExceptionMessage();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public File f13324oOooOoOooO;

    /* renamed from: com.kwai.network.library.crash.handler.NativeCrashHandler$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final NativeCrashHandler f13325oOooOoOooO = new NativeCrashHandler();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static NativeCrashHandler m11894oOooOoOooO() {
        return oOooOoOooO.f13325oOooOoOooO;
    }

    @Keep
    public static void onCallFromNative() throws Throwable {
        nd.a("NativeCrashHandler", "onCallFromNative NativeCrashHandler.doCrash()");
        NativeCrashHandler nativeCrashHandler = oOooOoOooO.f13325oOooOoOooO;
        File file = nativeCrashHandler.c;
        File file2 = nativeCrashHandler.f13324oOooOoOooO;
        File file3 = nativeCrashHandler.f;
        File file4 = nativeCrashHandler.g;
        v9 v9Var = nativeCrashHandler.h;
        try {
            if (!file.exists() && !file.mkdirs()) {
                StringBuilder sb = new StringBuilder();
                ExceptionMessage exceptionMessage = f13323oOooooOooo;
                sb.append(exceptionMessage.o);
                sb.append("create ");
                sb.append(file.getPath());
                sb.append(" failed!\n");
                exceptionMessage.o = sb.toString();
                if (v9Var != null) {
                    f13323oOooooOooo.toJson().toString();
                }
            }
            if (file2 == null) {
                file2 = new File(file, m9.i + ".msg");
            }
            if (file3 == null) {
                file3 = new File(file, m9.i + ".jtrace");
            }
            if (file4 == null) {
                file4 = new File(file, m9.i + ".minfo");
            }
            fa.a((Throwable) null, f13323oOooooOooo, h9.a.a.b.i);
            ExceptionMessage exceptionMessage2 = f13323oOooooOooo;
            if (nativeCrashHandler == null) {
                throw null;
            }
            fa.a(exceptionMessage2, 4);
            i9 i9Var = nativeCrashHandler.a;
            if (i9Var != null) {
                if (nativeCrashHandler == null) {
                    throw null;
                }
                i9Var.a(4, f13323oOooooOooo);
            }
            try {
                fa.a(file2, f13323oOooooOooo.toJson().toString());
                fa.b(file3);
                nativeCrashHandler.a(file);
                fa.a(v9Var, "NativeCrashHandler", nativeCrashHandler.d);
                nativeCrashHandler.a();
                fa.c(file4);
            } catch (Throwable th) {
                th = th;
                nd.d(th);
                if (v9Var == null) {
                    return;
                }
                fa.a(th);
            }
        } catch (Throwable th2) {
            try {
                StringBuilder sb2 = new StringBuilder();
                ExceptionMessage exceptionMessage3 = f13323oOooooOooo;
                sb2.append(exceptionMessage3.o);
                sb2.append(th2);
                exceptionMessage3.o = sb2.toString();
                nd.d(th2);
                if (file2 != null) {
                    try {
                        fa.a(file2, f13323oOooooOooo.toJson().toString());
                    } catch (Throwable th3) {
                        th = th3;
                        nd.d(th);
                        if (v9Var == null) {
                            return;
                        }
                        fa.a(th);
                    }
                }
                fa.b(file3);
                NativeCrashHandler nativeCrashHandler2 = oOooOoOooO.f13325oOooOoOooO;
                nativeCrashHandler2.a(file);
                fa.a(v9Var, "NativeCrashHandler", nativeCrashHandler2.d);
                nativeCrashHandler2.a();
                fa.c(file4);
            } catch (Throwable th4) {
                if (file2 != null) {
                    try {
                        fa.a(file2, f13323oOooooOooo.toJson().toString());
                    } catch (Throwable th5) {
                        nd.d(th5);
                        if (v9Var != null) {
                            fa.a(th5);
                        }
                        throw th4;
                    }
                }
                fa.b(file3);
                NativeCrashHandler nativeCrashHandler3 = oOooOoOooO.f13325oOooOoOooO;
                nativeCrashHandler3.a(file);
                fa.a(v9Var, "NativeCrashHandler", nativeCrashHandler3.d);
                nativeCrashHandler3.a();
                fa.c(file4);
                throw th4;
            }
        }
    }

    @Override // com.kwai.network.a.m9
    public void a(File[] fileArr, CountDownLatch countDownLatch) {
        x9 x9Var = new x9();
        x9Var.a = this.h;
        for (File file : fileArr) {
            x9Var.a(file, countDownLatch);
        }
    }
}
