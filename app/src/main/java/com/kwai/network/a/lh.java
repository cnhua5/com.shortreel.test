package com.kwai.network.a;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class lh {
    public final Context a;
    public final String b;

    public lh(Context context, String str) {
        this.a = context.getApplicationContext();
        this.b = str;
    }

    public File a(InputStream inputStream, kh khVar) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        File file = new File(this.a.getCacheDir(), a(this.b, khVar, true));
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        f.a(inputStream);
                        f.a(fileOutputStream);
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th2) {
                th = th2;
                f.a(inputStream);
                f.a(fileOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public static String a(String str, kh khVar, boolean z) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        if (z) {
            str2 = khVar.a;
        } else {
            khVar.getClass();
            str2 = ".temp" + khVar.a;
        }
        sb.append(str2);
        return sb.toString();
    }
}
