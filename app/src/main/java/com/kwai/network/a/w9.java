package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class w9 extends u9 {
    /* JADX WARN: Removed duplicated region for block: B:57:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x006f A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:60:0x005c, B:62:0x006f, B:65:0x00b7), top: B:73:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7 A[Catch: all -> 0x00b5, TRY_LEAVE, TryCatch #1 {all -> 0x00b5, blocks: (B:60:0x005c, B:62:0x006f, B:65:0x00b7), top: B:73:0x005c }] */
    @Override // com.kwai.network.a.u9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.kwai.network.library.crash.model.message.ExceptionMessage a(@androidx.annotation.NonNull java.io.File r7, java.io.File r8, java.io.File r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r8 = "\n"
            r0 = 0
            java.lang.String r1 = com.kwai.network.a.l8.g(r7)     // Catch: java.lang.Exception -> L8
            goto L20
        L8:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r6.b
            r2.append(r3)
            r2.append(r1)
            r2.append(r8)
            java.lang.String r1 = r2.toString()
            r6.b = r1
            r1 = r0
        L20:
            if (r1 == 0) goto L4c
            com.kwai.network.library.crash.model.message.JavaExceptionMessage r2 = new com.kwai.network.library.crash.model.message.JavaExceptionMessage     // Catch: java.lang.Exception -> L32
            r2.<init>()     // Catch: java.lang.Exception -> L32
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L30
            r3.<init>(r1)     // Catch: java.lang.Exception -> L30
            r2.parseJson(r3)     // Catch: java.lang.Exception -> L30
            goto L4d
        L30:
            r3 = move-exception
            goto L35
        L32:
            r2 = move-exception
            r3 = r2
            r2 = r0
        L35:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r6.b
            r4.append(r5)
            r4.append(r3)
            r4.append(r8)
            java.lang.String r3 = r4.toString()
            r6.b = r3
            goto L4d
        L4c:
            r2 = r0
        L4d:
            if (r2 != 0) goto L5c
            com.kwai.network.library.crash.model.message.JavaExceptionMessage r2 = new com.kwai.network.library.crash.model.message.JavaExceptionMessage
            r2.<init>()
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L5c
            r2.a = r1
        L5c:
            java.lang.String r1 = r7.getName()     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r1 = com.kwai.network.a.fa.b(r1)     // Catch: java.lang.Throwable -> Lb5
            r2.i = r1     // Catch: java.lang.Throwable -> Lb5
            com.kwai.network.a.v9 r1 = r6.a     // Catch: java.lang.Throwable -> Lb5
            r2.toString()     // Catch: java.lang.Throwable -> Lb5
            com.kwai.network.a.t9 r1 = (com.kwai.network.a.t9) r1     // Catch: java.lang.Throwable -> Lb5
            if (r1 == 0) goto Lb7
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> Lb5
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb5
            r1.<init>()     // Catch: java.lang.Throwable -> Lb5
            r1.append(r10)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r3 = ".jtrace"
            r1.append(r3)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lb5
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lb5
            r6.a(r0, r2)     // Catch: java.lang.Throwable -> Lb5
            r6.b(r9, r2)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> Lb5
            com.kwai.network.a.fa.a(r7, r0)     // Catch: java.lang.Throwable -> Lb5
            com.kwai.network.a.fa.a(r9, r7)     // Catch: java.lang.Throwable -> Lb5
            r7.renameTo(r9)     // Catch: java.lang.Throwable -> Lb5
            java.io.File r7 = new java.io.File     // Catch: java.lang.Throwable -> Lb5
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb5
            r9.<init>()     // Catch: java.lang.Throwable -> Lb5
            r9.append(r10)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r10 = ".minfo"
            r9.append(r10)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> Lb5
            r7.<init>(r9)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r7 = com.kwai.network.a.l8.g(r7)     // Catch: java.lang.Throwable -> Lb5
            r2.E = r7     // Catch: java.lang.Throwable -> Lb5
            goto Ld1
        Lb5:
            r7 = move-exception
            goto Lb8
        Lb7:
            throw r0     // Catch: java.lang.Throwable -> Lb5
        Lb8:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = r6.b
            r9.append(r10)
            r9.append(r7)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r6.b = r8
            com.kwai.network.a.nd.d(r7)
        Ld1:
            java.lang.String r7 = r6.b
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 != 0) goto Lee
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = r2.o
            r7.append(r8)
            java.lang.String r8 = r6.b
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r2.o = r7
        Lee:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.w9.a(java.io.File, java.io.File, java.io.File, java.lang.String):com.kwai.network.library.crash.model.message.ExceptionMessage");
    }
}
