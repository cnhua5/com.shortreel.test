package com.thinkup.expressad.n;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* loaded from: classes7.dex */
public class o {
    private static volatile o o;

    private o() {
    }

    private static o o() {
        if (o == null) {
            synchronized (o.class) {
                try {
                    if (o == null) {
                        o = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    private static void o(String str, String str2) throws Throwable {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            new n();
            n.o(str, str2);
            return;
        }
        throw new IOException("zipFilePath or destDirectory is null");
    }

    private void o(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            for (File file2 : file.listFiles()) {
                o(new File(file2.getAbsolutePath()));
            }
            file.delete();
        }
    }
}
