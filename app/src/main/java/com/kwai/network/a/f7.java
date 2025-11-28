package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.browser.trusted.sharing.ShareTarget;
import com.kwai.network.a.e0;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public class f7 implements e0 {
    @Override // com.kwai.network.a.e0
    @NonNull
    public String a() {
        return w6.a();
    }

    public final void b(final String str, @NonNull final e0.c cVar, @NonNull final e0.b bVar) {
        final byte[] bytes = ((p6) cVar).f;
        if (bytes == null) {
            bytes = cVar.c() != null ? cVar.c().getBytes() : null;
        }
        f.a(new Runnable() { // from class: com.kwai.network.a.Oo0OoƃOo0Oo෦ƃ
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                f7.a(str, cVar, bytes, bVar);
            }
        });
    }

    @Override // com.kwai.network.a.e0
    public void a(@NonNull e0.c cVar, @NonNull e0.b bVar) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        String strA = w6.a(cVar);
        if (TextUtils.equals(cVar.e(), ShareTarget.METHOD_POST)) {
            b(w6.a(strA, cVar), cVar, bVar);
        } else {
            a(strA, cVar, bVar);
        }
    }

    public final void a(final String str, @NonNull final e0.c cVar, @NonNull final e0.b bVar) {
        f.a(new Runnable() { // from class: com.kwai.network.a.Oo0OOƂOo0OOஐƂ
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f13169oOOoooOOoo.a(cVar, str, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.net.URLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void a(com.kwai.network.a.e0.c r11, java.lang.String r12, com.kwai.network.a.e0.b r13) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r0 = r11.e()
            java.lang.String r1 = "HEAD"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            r1 = r11
            com.kwai.network.a.p6 r1 = (com.kwai.network.a.p6) r1
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.a
            r2 = -1
            r3 = 0
            java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r4.<init>(r12)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            java.net.URLConnection r12 = r4.openConnection()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            java.net.HttpURLConnection r12 = (java.net.HttpURLConnection) r12     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            com.kwai.network.a.f.b(r12)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            com.kwai.network.a.f.a(r12, r1)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            java.lang.String r1 = "GET"
            r12.setRequestMethod(r1)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            java.lang.String r1 = "Accept"
            java.lang.String r4 = "application/json"
            r12.setRequestProperty(r1, r4)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            com.kwai.network.a.n7.a(r12)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            int r1 = r12.getResponseCode()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            r4.<init>()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            if (r0 != 0) goto L63
            java.io.InputStream r0 = r12.getInputStream()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            r5 = 1024(0x400, float:1.435E-42)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L58
        L44:
            int r6 = r0.read(r5)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L58
            if (r6 == r2) goto L64
            java.lang.String r7 = new java.lang.String     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L58
            r8 = 0
            r7.<init>(r5, r8, r6)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L58
            r4.append(r7)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L58
            goto L44
        L54:
            r11 = move-exception
            r3 = r0
            goto Lba
        L58:
            r1 = move-exception
            r3 = r1
            goto L70
        L5b:
            r11 = move-exception
            goto Lba
        L5e:
            r0 = move-exception
            r9 = r3
            r3 = r0
            r0 = r9
            goto L70
        L63:
            r0 = r3
        L64:
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L58
            goto L9e
        L69:
            r11 = move-exception
            r12 = r3
            goto Lba
        L6c:
            r12 = move-exception
            r0 = r3
            r3 = r12
            r12 = r0
        L70:
            boolean r1 = r3 instanceof java.net.SocketTimeoutException     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto L7e
            com.kwai.network.a.v6 r1 = com.kwai.network.a.v6.c     // Catch: java.lang.Throwable -> L54
            int r4 = r1.a     // Catch: java.lang.Throwable -> L54
            java.lang.String r1 = r1.b     // Catch: java.lang.Throwable -> L54
            r9 = r4
            r4 = r1
            r1 = r9
            goto L9e
        L7e:
            com.kwai.network.a.v6 r1 = com.kwai.network.a.v6.d     // Catch: java.lang.Throwable -> L54
            int r1 = r1.a     // Catch: java.lang.Throwable -> L54
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L54
            r4.<init>()     // Catch: java.lang.Throwable -> L54
            com.kwai.network.a.v6 r5 = com.kwai.network.a.v6.d     // Catch: java.lang.Throwable -> L54
            java.lang.String r5 = r5.b     // Catch: java.lang.Throwable -> L54
            r4.append(r5)     // Catch: java.lang.Throwable -> L54
            java.lang.String r5 = "/"
            r4.append(r5)     // Catch: java.lang.Throwable -> L54
            java.lang.String r5 = com.kwai.network.a.y8.a(r3)     // Catch: java.lang.Throwable -> L54
            r4.append(r5)     // Catch: java.lang.Throwable -> L54
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L54
        L9e:
            com.kwai.network.a.f.a(r12)
            com.kwai.network.a.f.a(r0)
            r12 = 200(0xc8, float:2.8E-43)
            if (r1 != r12) goto Lb1
            com.kwai.network.a.e0$b$a r12 = new com.kwai.network.a.e0$b$a
            r12.<init>(r1)
            r13.a(r11, r4, r12)
            goto Lb9
        Lb1:
            com.kwai.network.a.e0$b$a r12 = new com.kwai.network.a.e0$b$a
            r12.<init>(r2)
            r13.a(r11, r3, r12)
        Lb9:
            return
        Lba:
            com.kwai.network.a.f.a(r12)
            com.kwai.network.a.f.a(r3)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.f7.a(com.kwai.network.a.e0$c, java.lang.String, com.kwai.network.a.e0$b):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.net.URLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(java.lang.String r5, com.kwai.network.a.e0.c r6, byte[] r7, com.kwai.network.a.e0.b r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.f7.a(java.lang.String, com.kwai.network.a.e0$c, byte[], com.kwai.network.a.e0$b):void");
    }
}
