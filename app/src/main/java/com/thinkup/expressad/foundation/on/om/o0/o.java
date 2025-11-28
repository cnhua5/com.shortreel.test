package com.thinkup.expressad.foundation.on.om.o0;

import com.kuaishou.weapon.p0.bg;
import com.thinkup.expressad.foundation.on.om.mm;
import com.thinkup.expressad.foundation.on.om.n0;
import java.io.File;

/* loaded from: classes7.dex */
public class o extends mm<Void> {
    private static final String n = "o";
    private File o0;
    private File oo;

    public o(File file, String str) {
        super(str);
        this.o0 = file;
        this.oo = new File(file + bg.k);
    }

    @Override // com.thinkup.expressad.foundation.on.om.mm
    public final int mm() {
        return 1;
    }

    @Override // com.thinkup.expressad.foundation.on.om.mm
    public final n0<Void> o(com.thinkup.expressad.foundation.on.om.om.n nVar) {
        return !om() ? (!this.oo.canRead() || this.oo.length() <= 0) ? n0.o(new com.thinkup.expressad.foundation.on.om.o.o(4, nVar)) : this.oo.renameTo(this.o0) ? n0.o(null, nVar) : n0.o(new com.thinkup.expressad.foundation.on.om.o.o(4, nVar)) : n0.o(new com.thinkup.expressad.foundation.on.om.o.o(-2, nVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        r12.m(r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.thinkup.expressad.foundation.on.om.mm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] o(com.thinkup.expressad.foundation.on.om.om.m r11, com.thinkup.expressad.foundation.on.om.n r12) throws java.lang.Throwable {
        /*
            r10 = this;
            java.util.List r0 = r11.m()
            java.lang.String r1 = "Content-Length"
            java.lang.String r0 = com.thinkup.expressad.foundation.on.om.on.o0.o(r0, r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            if (r1 != 0) goto L1c
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r0 = r0.longValue()
            r6 = r0
            goto L1d
        L1c:
            r6 = r2
        L1d:
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r1 = 0
            if (r0 <= 0) goto L3a
            java.io.File r0 = r10.o0
            long r4 = r0.length()
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L3a
            java.io.File r11 = r10.o0
            java.io.File r0 = r10.oo
            r11.renameTo(r0)
            r8 = r6
            r5 = r10
            r4 = r12
            r4.o(r5, r6, r8)
            return r1
        L3a:
            r5 = r10
            r4 = r12
            java.io.RandomAccessFile r12 = new java.io.RandomAccessFile
            java.io.File r0 = r5.oo
            java.lang.String r0 = r0.getAbsolutePath()
            java.lang.String r8 = "rw"
            r12.<init>(r0, r8)
            r12.setLength(r2)
            java.io.InputStream r8 = r11.n()     // Catch: java.lang.Throwable -> L9a
            java.util.List r11 = r11.m()     // Catch: java.lang.Throwable -> L64
            boolean r11 = com.thinkup.expressad.foundation.on.om.on.o0.m(r11)     // Catch: java.lang.Throwable -> L64
            if (r11 == 0) goto L68
            boolean r11 = r8 instanceof java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L64
            if (r11 != 0) goto L68
            java.util.zip.GZIPInputStream r11 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L64
            r11.<init>(r8)     // Catch: java.lang.Throwable -> L64
            goto L69
        L64:
            r0 = move-exception
            r11 = r0
            r1 = r8
            goto L9c
        L68:
            r11 = r8
        L69:
            r0 = 6144(0x1800, float:8.61E-42)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L87
        L6d:
            int r8 = r11.read(r0)     // Catch: java.lang.Throwable -> L87
            r9 = -1
            if (r8 == r9) goto L8d
            r9 = 0
            r12.write(r0, r9, r8)     // Catch: java.lang.Throwable -> L87
            long r8 = (long) r8     // Catch: java.lang.Throwable -> L87
            long r8 = r8 + r2
            r4.o(r5, r6, r8)     // Catch: java.lang.Throwable -> L87
            boolean r2 = r10.om()     // Catch: java.lang.Throwable -> L87
            if (r2 == 0) goto L8b
            r4.m(r10)     // Catch: java.lang.Throwable -> L87
            goto L8d
        L87:
            r0 = move-exception
            r1 = r11
        L89:
            r11 = r0
            goto L9c
        L8b:
            r2 = r8
            goto L6d
        L8d:
            r11.close()     // Catch: java.lang.Exception -> L91
            goto L96
        L91:
            r0 = move-exception
            r11 = r0
            r11.getMessage()
        L96:
            r12.close()
            return r1
        L9a:
            r0 = move-exception
            goto L89
        L9c:
            if (r1 == 0) goto La6
            r1.close()     // Catch: java.lang.Exception -> La2
            goto La6
        La2:
            r0 = move-exception
            r0.getMessage()
        La6:
            r12.close()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.on.om.o0.o.o(com.thinkup.expressad.foundation.on.om.om.m, com.thinkup.expressad.foundation.on.om.n):byte[]");
    }
}
