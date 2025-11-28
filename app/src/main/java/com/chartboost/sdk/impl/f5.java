package com.chartboost.sdk.impl;

import android.content.Context;
import com.kuaishou.weapon.p0.bg;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class f5 {
    public final AtomicReference<o9> a;
    public final g5 b;

    public f5(Context context, AtomicReference<o9> atomicReference) {
        g5 g5Var = new g5(context.getCacheDir());
        this.b = g5Var;
        this.a = atomicReference;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(atomicReference.get().o);
            File file = new File(g5Var.a, "templates");
            if (file.exists()) {
                a(file.listFiles(), jCurrentTimeMillis);
                a(g5Var);
            }
        } catch (Exception e) {
            b7.b("Exception while cleaning up templates directory at " + this.b.f.getPath(), e);
            e.printStackTrace();
        }
    }

    public final void a(File[] fileArr, long j) {
        if (fileArr != null) {
            for (File file : fileArr) {
                if (file.isDirectory()) {
                    b(file.listFiles(), j);
                    a(file.listFiles(), file);
                }
            }
        }
    }

    public final void b(File[] fileArr, long j) {
        if (fileArr != null) {
            for (File file : fileArr) {
                if (file.lastModified() < j && !file.delete()) {
                    b7.b("Unable to delete " + file.getPath(), null);
                }
            }
        }
    }

    public File[] c() {
        File fileB = b();
        if (fileB != null) {
            return fileB.listFiles();
        }
        return null;
    }

    public File d() {
        return this.b.i;
    }

    public JSONObject e() {
        String[] list;
        JSONObject jSONObject = new JSONObject();
        try {
            File file = a().a;
            for (String str : this.a.get().p) {
                if (!str.equals("templates")) {
                    File file2 = new File(file, str);
                    JSONArray jSONArray = new JSONArray();
                    if (file2.exists() && (list = file2.list()) != null) {
                        for (String str2 : list) {
                            if (!str2.equals(".nomedia") && !str2.endsWith(bg.k)) {
                                jSONArray.put(str2);
                            }
                        }
                    }
                    z1.a(jSONObject, str, jSONArray);
                }
            }
            return jSONObject;
        } catch (Exception e) {
            b7.b("getWebViewCacheAssets: " + e, null);
            return jSONObject;
        }
    }

    public void d(File file) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(0L);
                int i = randomAccessFile.read();
                randomAccessFile.seek(0L);
                randomAccessFile.write(i);
                randomAccessFile.close();
            } finally {
            }
        } catch (FileNotFoundException e) {
            b7.b("File not found when attempting to touch", e);
        } catch (IOException e2) {
            b7.b("IOException when attempting to touch file", e2);
        }
    }

    public boolean c(File file) {
        return file != null && file.exists() && file.length() > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long b(java.io.File r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L21
            boolean r2 = r7.isDirectory()     // Catch: java.lang.Exception -> L1e
            if (r2 == 0) goto L21
            java.io.File[] r7 = r7.listFiles()     // Catch: java.lang.Exception -> L1e
            if (r7 == 0) goto L3d
            int r2 = r7.length     // Catch: java.lang.Exception -> L1e
            r3 = 0
        L12:
            if (r3 >= r2) goto L20
            r4 = r7[r3]     // Catch: java.lang.Exception -> L1e
            long r4 = r6.b(r4)     // Catch: java.lang.Exception -> L1e
            long r0 = r0 + r4
            int r3 = r3 + 1
            goto L12
        L1e:
            r7 = move-exception
            goto L28
        L20:
            return r0
        L21:
            if (r7 == 0) goto L3d
            long r0 = r7.length()     // Catch: java.lang.Exception -> L1e
            return r0
        L28:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "getFolderSize: "
            r2.append(r3)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r2 = 0
            com.chartboost.sdk.impl.b7.b(r7, r2)
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.sdk.impl.f5.b(java.io.File):long");
    }

    public g5 a() {
        return this.b;
    }

    public boolean a(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        return file.delete();
    }

    public final void a(File[] fileArr, File file) {
        if (fileArr == null || fileArr.length != 0 || file.delete()) {
            return;
        }
        b7.b("Unable to delete " + file.getPath(), null);
    }

    public File b() {
        return this.b.h;
    }

    public File a(File file, String str) {
        if (file == null || str == null) {
            return null;
        }
        File file2 = new File(file, str);
        if (!file2.exists() || file2.length() <= 0) {
            return null;
        }
        return file2;
    }

    public Boolean a(AdUnit adUnit) {
        Map<String, c1> mapD = adUnit.d();
        g5 g5VarA = a();
        if (g5VarA == null) {
            return Boolean.FALSE;
        }
        File file = g5VarA.a;
        for (c1 c1Var : mapD.values()) {
            File fileA = c1Var.a(file);
            if (fileA == null) {
                return Boolean.FALSE;
            }
            if (!fileA.exists()) {
                b7.b("Asset does not exist: " + c1Var.b, null);
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }

    public final void a(g5 g5Var) {
        File file = new File(g5Var.a, ".adId");
        if (!file.exists() || file.delete()) {
            return;
        }
        b7.b("Unable to delete " + file.getPath(), null);
    }
}
