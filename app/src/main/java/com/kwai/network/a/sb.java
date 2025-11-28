package com.kwai.network.a;

import android.graphics.Bitmap;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* loaded from: classes6.dex */
public abstract class sb implements rb {
    public static final Bitmap.CompressFormat g = Bitmap.CompressFormat.PNG;
    public final File a;
    public final File b;
    public final vb c;
    public int d = 32768;
    public Bitmap.CompressFormat e = g;
    public int f = 100;

    public sb(File file, File file2, vb vbVar) {
        if (file == null) {
            throw new IllegalArgumentException("cacheDir argument must be not null");
        }
        if (vbVar == null) {
            throw new IllegalArgumentException("fileNameGenerator argument must be not null");
        }
        this.a = file;
        this.b = file2;
        this.c = vbVar;
    }

    @Override // com.kwai.network.a.rb
    public File a(String str) {
        return b(str);
    }

    public File b(String str) {
        File file;
        String strA = this.c.a(str);
        File file2 = this.a;
        if (!file2.exists() && !this.a.mkdirs() && (file = this.b) != null && (file.exists() || this.b.mkdirs())) {
            file2 = this.b;
        }
        return new File(file2, strA);
    }

    @Override // com.kwai.network.a.rb
    public boolean a(String str, Bitmap bitmap) {
        File fileB = b(str);
        File file = new File(fileB.getAbsolutePath() + com.kuaishou.weapon.p0.bg.k);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), this.d);
        try {
            boolean zCompress = bitmap.compress(this.e, this.f, bufferedOutputStream);
            f.a(bufferedOutputStream);
            if (zCompress && !file.renameTo(fileB)) {
                zCompress = false;
            }
            if (!zCompress) {
                file.delete();
            }
            bitmap.recycle();
            return zCompress;
        } catch (Throwable th) {
            f.a(bufferedOutputStream);
            file.delete();
            throw th;
        }
    }

    @Override // com.kwai.network.a.rb
    public boolean a(String str, InputStream inputStream, qb qbVar) throws Throwable {
        boolean zA;
        File fileB = b(str);
        File file = new File(fileB.getAbsolutePath() + com.kuaishou.weapon.p0.bg.k);
        try {
            try {
                zA = aa.a(inputStream, new BufferedOutputStream(new FileOutputStream(file), this.d), qbVar, this.d);
            } finally {
            }
        } catch (Throwable th) {
            th = th;
            zA = false;
        }
        try {
            boolean z = (!zA || file.renameTo(fileB)) ? zA : false;
            if (!z) {
                file.delete();
            }
            return z;
        } catch (Throwable th2) {
            th = th2;
            if (!((!zA || file.renameTo(fileB)) ? zA : false)) {
                file.delete();
            }
            throw th;
        }
    }
}
