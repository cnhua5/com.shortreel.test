package com.kwai.network.a;

import android.graphics.Bitmap;
import com.kwai.network.a.v7;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class ub implements rb {
    public static final Bitmap.CompressFormat f = Bitmap.CompressFormat.PNG;
    public v7 a;
    public final vb b;
    public int c = 32768;
    public Bitmap.CompressFormat d = f;
    public int e = 100;

    public ub(File file, File file2, vb vbVar, long j, int i) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("cacheDir argument must be not null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("cacheMaxSize argument must be positive number");
        }
        if (i < 0) {
            throw new IllegalArgumentException("cacheMaxFileCount argument must be positive number");
        }
        if (vbVar == null) {
            throw new IllegalArgumentException("fileNameGenerator argument must be not null");
        }
        long j2 = j == 0 ? Long.MAX_VALUE : j;
        i = i == 0 ? Integer.MAX_VALUE : i;
        this.b = vbVar;
        a(file, file2, j2, i);
    }

    public final void a(File file, File file2, long j, int i) throws IOException {
        ub ubVar;
        try {
            this.a = v7.a(file, 1, 1, j, i);
        } catch (IOException e) {
            jd.a(e);
            if (file2 != null) {
                ubVar = this;
                ubVar.a(file2, null, j, i);
            } else {
                ubVar = this;
            }
            if (ubVar.a == null) {
                throw e;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Closeable] */
    @Override // com.kwai.network.a.rb
    public File a(String str) throws Throwable {
        Throwable th;
        v7.f fVarA;
        File file = null;
        try {
            try {
                fVarA = this.a.a(this.b.a(str));
                if (fVarA != null) {
                    try {
                        file = fVarA.a[0];
                    } catch (IOException e) {
                        e = e;
                        jd.a(e);
                        f.a(fVarA);
                        return null;
                    }
                }
                f.a(fVarA);
                return file;
            } catch (IOException e2) {
                e = e2;
                fVarA = null;
            } catch (Throwable th2) {
                th = th2;
                str = 0;
                f.a((Closeable) str);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            f.a((Closeable) str);
            throw th;
        }
    }

    @Override // com.kwai.network.a.rb
    public boolean a(String str, Bitmap bitmap) {
        v7.d dVarA = this.a.a(this.b.a(str), -1L);
        if (dVarA == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(dVarA.a(0), this.c);
        try {
            boolean zCompress = bitmap.compress(this.d, this.e, bufferedOutputStream);
            if (zCompress) {
                dVarA.b();
                return zCompress;
            }
            dVarA.a();
            return zCompress;
        } finally {
            f.a(bufferedOutputStream);
        }
    }

    @Override // com.kwai.network.a.rb
    public boolean a(String str, InputStream inputStream, qb qbVar) {
        v7.d dVarA = this.a.a(this.b.a(str), -1L);
        if (dVarA == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(dVarA.a(0), this.c);
        try {
            boolean zA = aa.a(inputStream, bufferedOutputStream, qbVar, this.c);
            f.a(bufferedOutputStream);
            if (zA) {
                dVarA.b();
                return zA;
            }
            dVarA.a();
            return zA;
        } catch (Throwable th) {
            f.a(bufferedOutputStream);
            dVarA.a();
            throw th;
        }
    }
}
