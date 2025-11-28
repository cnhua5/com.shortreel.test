package com.kwai.network.a;

import android.content.Context;
import com.kwai.network.library.crash.model.message.JavaExceptionMessage;
import java.lang.Thread;

/* loaded from: classes6.dex */
public class o9 implements Thread.UncaughtExceptionHandler {
    public volatile boolean a = false;
    public Thread.UncaughtExceptionHandler b = Thread.getDefaultUncaughtExceptionHandler();
    public Context c;

    public o9(Context context) {
        this.c = context;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
        } catch (Throwable unused) {
            uncaughtExceptionHandler = this.b;
            if (uncaughtExceptionHandler == null) {
                return;
            }
        }
        if (this.a) {
            nd.a("AdExceptionCollector", "SDK捕获 uncaughtException 正在处理 ex=" + th.getMessage());
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.b;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
                return;
            }
            return;
        }
        this.a = true;
        nd.a("AdExceptionCollector", "thread=" + thread + " ex=" + th.getMessage());
        if (f.a(th)) {
            JavaExceptionMessage javaExceptionMessage = new JavaExceptionMessage();
            javaExceptionMessage.F = 1;
            n9.b().a(th, javaExceptionMessage, this.c);
        }
        uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
