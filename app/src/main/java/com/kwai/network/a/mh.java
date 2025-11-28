package com.kwai.network.a;

import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public class mh implements Callable<be<ud>> {
    public final /* synthetic */ nh a;

    public mh(nh nhVar) {
        this.a = nhVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ac  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.kwai.network.a.be<com.kwai.network.a.ud> call() {
        /*
            r9 = this;
            com.kwai.network.a.nh r0 = r9.a
            com.kwai.network.a.lh r1 = r0.c
            r1.getClass()
            r2 = 0
            java.lang.String r3 = r1.b     // Catch: java.io.FileNotFoundException -> L7a
            java.io.File r4 = new java.io.File     // Catch: java.io.FileNotFoundException -> L7a
            android.content.Context r5 = r1.a     // Catch: java.io.FileNotFoundException -> L7a
            java.io.File r5 = r5.getCacheDir()     // Catch: java.io.FileNotFoundException -> L7a
            com.kwai.network.a.kh r6 = com.kwai.network.a.kh.Json     // Catch: java.io.FileNotFoundException -> L7a
            r7 = 0
            java.lang.String r8 = com.kwai.network.a.lh.a(r3, r6, r7)     // Catch: java.io.FileNotFoundException -> L7a
            r4.<init>(r5, r8)     // Catch: java.io.FileNotFoundException -> L7a
            boolean r5 = r4.exists()     // Catch: java.io.FileNotFoundException -> L7a
            if (r5 == 0) goto L23
            goto L3c
        L23:
            java.io.File r4 = new java.io.File     // Catch: java.io.FileNotFoundException -> L7a
            android.content.Context r5 = r1.a     // Catch: java.io.FileNotFoundException -> L7a
            java.io.File r5 = r5.getCacheDir()     // Catch: java.io.FileNotFoundException -> L7a
            com.kwai.network.a.kh r8 = com.kwai.network.a.kh.Zip     // Catch: java.io.FileNotFoundException -> L7a
            java.lang.String r3 = com.kwai.network.a.lh.a(r3, r8, r7)     // Catch: java.io.FileNotFoundException -> L7a
            r4.<init>(r5, r3)     // Catch: java.io.FileNotFoundException -> L7a
            boolean r3 = r4.exists()     // Catch: java.io.FileNotFoundException -> L7a
            if (r3 == 0) goto L3b
            goto L3c
        L3b:
            r4 = r2
        L3c:
            if (r4 != 0) goto L3f
            goto L7a
        L3f:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L7a
            r3.<init>(r4)     // Catch: java.io.FileNotFoundException -> L7a
            java.lang.String r5 = r4.getAbsolutePath()
            java.lang.String r7 = ".zip"
            boolean r5 = r5.endsWith(r7)
            if (r5 == 0) goto L52
            com.kwai.network.a.kh r6 = com.kwai.network.a.kh.Zip
        L52:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "Cache hit for "
            r5.append(r7)
            java.lang.String r1 = r1.b
            r5.append(r1)
            java.lang.String r1 = " at "
            r5.append(r1)
            java.lang.String r1 = r4.getAbsolutePath()
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            com.kwai.network.a.rd.b(r1)
            androidx.core.util.Pair r1 = new androidx.core.util.Pair
            r1.<init>(r6, r3)
            goto L7b
        L7a:
            r1 = r2
        L7b:
            if (r1 != 0) goto L7e
            goto La4
        L7e:
            F r3 = r1.first
            com.kwai.network.a.kh r3 = (com.kwai.network.a.kh) r3
            S r1 = r1.second
            java.io.InputStream r1 = (java.io.InputStream) r1
            com.kwai.network.a.kh r4 = com.kwai.network.a.kh.Zip
            if (r3 != r4) goto L96
            java.util.zip.ZipInputStream r3 = new java.util.zip.ZipInputStream
            r3.<init>(r1)
            java.lang.String r1 = r0.b
            com.kwai.network.a.be r1 = com.kwai.network.a.vd.a(r3, r1)
            goto L9d
        L96:
            java.lang.String r3 = r0.b
            r4 = 1
            com.kwai.network.a.be r1 = com.kwai.network.a.vd.a(r1, r3, r4)
        L9d:
            V r1 = r1.a
            if (r1 == 0) goto La4
            r2 = r1
            com.kwai.network.a.ud r2 = (com.kwai.network.a.ud) r2
        La4:
            if (r2 == 0) goto Lac
            com.kwai.network.a.be r0 = new com.kwai.network.a.be
            r0.<init>(r2)
            goto Ld3
        Lac:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Animation for "
            r1.append(r2)
            java.lang.String r2 = r0.b
            r1.append(r2)
            java.lang.String r2 = " not found in cache. Fetching from network."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.kwai.network.a.rd.b(r1)
            com.kwai.network.a.be r0 = r0.a()     // Catch: java.io.IOException -> Lcc
            goto Ld3
        Lcc:
            r0 = move-exception
            com.kwai.network.a.be r1 = new com.kwai.network.a.be
            r1.<init>(r0)
            r0 = r1
        Ld3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.mh.call():java.lang.Object");
    }
}
