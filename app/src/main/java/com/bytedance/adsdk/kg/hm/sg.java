package com.bytedance.adsdk.kg.hm;

import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class sg {
    private final rb fxn;

    public sg(rb rbVar) {
        this.fxn = rbVar;
    }

    private File kg(String str) throws FileNotFoundException {
        File file = new File(fxn(), fxn(str, gff.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(fxn(), fxn(str, gff.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    public Pair<gff, InputStream> fxn(String str) {
        try {
            File fileKg = kg(str);
            if (fileKg == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileKg);
            gff gffVar = fileKg.getAbsolutePath().endsWith(".zip") ? gff.ZIP : gff.JSON;
            fileKg.getAbsolutePath();
            return new Pair<>(gffVar, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public File fxn(String str, InputStream inputStream, gff gffVar) throws IOException {
        File file = new File(fxn(), fxn(str, gffVar, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }

    public void fxn(String str, gff gffVar) {
        File file = new File(fxn(), fxn(str, gffVar, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        file2.toString();
        if (zRenameTo) {
            return;
        }
        file.getAbsolutePath();
        file2.getAbsolutePath();
    }

    private File fxn() {
        File fileFxn = this.fxn.fxn();
        if (fileFxn.isFile()) {
            fileFxn.delete();
        }
        if (!fileFxn.exists()) {
            fileFxn.mkdirs();
        }
        return fileFxn;
    }

    private static String fxn(String str, gff gffVar, boolean z) {
        StringBuilder sb = new StringBuilder("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? gffVar.fxn() : gffVar.gff);
        return sb.toString();
    }
}
