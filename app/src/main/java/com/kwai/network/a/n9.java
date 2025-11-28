package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public final class n9 extends m9 {

    public static class a {
        public static final n9 a = new n9();
    }

    public static n9 b() {
        return a.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0181 A[Catch: all -> 0x0198, TryCatch #3 {all -> 0x0198, blocks: (B:58:0x0177, B:60:0x0181, B:62:0x0192, B:66:0x019c, B:67:0x01a2, B:69:0x01a8, B:71:0x01af), top: B:104:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@androidx.annotation.NonNull java.lang.Throwable r17, @androidx.annotation.NonNull com.kwai.network.library.crash.model.message.ExceptionMessage r18, @androidx.annotation.Nullable android.content.Context r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 515
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.n9.a(java.lang.Throwable, com.kwai.network.library.crash.model.message.ExceptionMessage, android.content.Context):void");
    }

    @Override // com.kwai.network.a.m9
    public void a(@NonNull File[] fileArr, @Nullable CountDownLatch countDownLatch) {
        w9 w9Var = new w9();
        w9Var.a = this.h;
        for (File file : fileArr) {
            w9Var.a(file, countDownLatch);
        }
    }
}
