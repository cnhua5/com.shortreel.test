package com.ss.ttm.utils;

/* loaded from: classes7.dex */
public class VersionInfo {
    private static String[] mVersion;

    /* JADX WARN: Removed duplicated region for block: B:54:0x0035 A[EXC_TOP_SPLITTER, PHI: r7
  0x0035: PHI (r7v2 java.io.FileReader) = (r7v1 java.io.FileReader), (r7v1 java.io.FileReader), (r7v3 java.io.FileReader), (r7v3 java.io.FileReader) binds: [B:29:0x005a, B:38:0x0069, B:14:0x003f, B:8:0x0032] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String[] getVersion() {
        /*
            java.lang.String[] r0 = com.ss.ttm.utils.VersionInfo.mVersion
            if (r0 != 0) goto L7a
            r0 = 4
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "null"
            r0[r1] = r2
            r3 = 1
            r0[r3] = r2
            r4 = 2
            r0[r4] = r2
            r5 = 3
            r0[r5] = r2
            java.lang.String r2 = "/proc/version"
            r6 = 0
            java.io.FileReader r7 = new java.io.FileReader     // Catch: java.lang.Throwable -> L4f
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L4f
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L50
            r8 = 8192(0x2000, float:1.148E-41)
            r2.<init>(r7, r8)     // Catch: java.lang.Throwable -> L50
            java.lang.String r6 = r2.readLine()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r8 = "\\s+"
            java.lang.String[] r6 = r6.split(r8)     // Catch: java.lang.Throwable -> L4d
            r6 = r6[r4]     // Catch: java.lang.Throwable -> L4d
            r0[r1] = r6     // Catch: java.lang.Throwable -> L4d
            r2.close()     // Catch: java.lang.Throwable -> L3e
        L35:
            r7.close()     // Catch: java.lang.Throwable -> L39
            goto L6c
        L39:
            r1 = move-exception
            r1.printStackTrace()
            goto L6c
        L3e:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L43
            goto L35
        L43:
            r0 = move-exception
            r7.close()     // Catch: java.lang.Throwable -> L48
            goto L4c
        L48:
            r1 = move-exception
            r1.printStackTrace()
        L4c:
            throw r0
        L4d:
            r6 = r2
            goto L50
        L4f:
            r7 = r6
        L50:
            if (r6 == 0) goto L69
            r6.close()     // Catch: java.lang.Throwable -> L56
            goto L69
        L56:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L5d
            if (r7 == 0) goto L6c
            goto L35
        L5d:
            r0 = move-exception
            if (r7 == 0) goto L68
            r7.close()     // Catch: java.lang.Throwable -> L64
            goto L68
        L64:
            r1 = move-exception
            r1.printStackTrace()
        L68:
            throw r0
        L69:
            if (r7 == 0) goto L6c
            goto L35
        L6c:
            java.lang.String r1 = android.os.Build.VERSION.RELEASE
            r0[r3] = r1
            java.lang.String r1 = android.os.Build.MODEL
            r0[r4] = r1
            java.lang.String r1 = android.os.Build.DISPLAY
            r0[r5] = r1
            com.ss.ttm.utils.VersionInfo.mVersion = r0
        L7a:
            java.lang.String[] r0 = com.ss.ttm.utils.VersionInfo.mVersion
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.utils.VersionInfo.getVersion():java.lang.String[]");
    }
}
