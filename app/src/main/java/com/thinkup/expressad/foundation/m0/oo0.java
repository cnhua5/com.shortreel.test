package com.thinkup.expressad.foundation.m0;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class oo0 {
    static String m = "";
    private static int m0 = -1;
    private static int mm = -1;
    private static String mn = null;
    private static int mo = -1;
    public static char[] n = {'P', 'a', 'c', 'k', 'a', 'g', 'e', 'M', 'a', 'n', 'a', 'g', 'e', 'r'};
    static boolean o = false;
    private static final String o0 = "common-exception";
    private static boolean om = false;
    private static int on = -1;
    private static final String oo = "SameSDCardTool";

    private static void m(Context context) {
        String strN = n(context);
        mn = strN;
        com.thinkup.expressad.foundation.on.n.om.o(new com.thinkup.expressad.foundation.on.n.o0(strN));
        com.thinkup.expressad.foundation.on.n.om.o().m();
    }

    private static long m0() {
        if (m()) {
            try {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                return statFs.getBlockCount() * statFs.getBlockSize();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0L;
    }

    private static int mm() {
        try {
            Context contextOo = com.thinkup.expressad.foundation.m.m.n().oo();
            long jLongValue = ((Long) om0.m(contextOo, "FreeDataSize", 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > 1800000 || mm == -1) {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                mm = Long.valueOf(((statFs.getAvailableBlocks() * statFs.getBlockSize()) / 1000) / 1000).intValue();
                om0.o(contextOo, "FreeDataSize", Long.valueOf(jCurrentTimeMillis));
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return mm;
    }

    private static long mn() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    private static int mo() {
        try {
            Context contextOo = com.thinkup.expressad.foundation.m.m.n().oo();
            long jLongValue = ((Long) om0.m(contextOo, "TotalDataSize", 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > 1800000 || mo == -1) {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                mo = Long.valueOf(((statFs.getBlockCount() * statFs.getBlockSize()) / 1000) / 1000).intValue();
                om0.o(contextOo, "TotalDataSize", Long.valueOf(jCurrentTimeMillis));
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return mo;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0057 A[PHI: r1
  0x0057: PHI (r1v2 java.io.File) = (r1v1 java.io.File), (r1v4 java.io.File) binds: [B:33:0x000f, B:37:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String n(android.content.Context r6) {
        /*
            r0 = 0
            java.io.File r1 = r6.getExternalFilesDir(r0)     // Catch: java.lang.Throwable -> Lc
            if (r1 == 0) goto Lc
            java.io.File r1 = o(r1)     // Catch: java.lang.Throwable -> Lc
            goto Ld
        Lc:
            r1 = r0
        Ld:
            boolean r2 = com.thinkup.expressad.foundation.m0.oo0.o
            if (r2 == 0) goto L57
            if (r1 != 0) goto L4c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.io.File r2 = android.os.Environment.getExternalStorageDirectory()
            java.lang.String r2 = r2.getPath()
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r3 = "Android"
            r1.append(r3)
            r1.append(r2)
            java.lang.String r3 = "data"
            r1.append(r3)
            r1.append(r2)
            java.lang.String r2 = r6.getPackageName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            java.io.File r1 = o(r2)
        L4c:
            long r2 = oo()
            r4 = 31457280(0x1e00000, double:1.55419614E-316)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L58
        L57:
            r0 = r1
        L58:
            if (r0 == 0) goto L60
            boolean r1 = r0.exists()
            if (r1 != 0) goto L68
        L60:
            java.io.File r6 = r6.getFilesDir()
            java.io.File r0 = r6.getAbsoluteFile()
        L68:
            java.lang.String r6 = r0.getAbsolutePath()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.m0.oo0.n(android.content.Context):java.lang.String");
    }

    private static long n0() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockCount() * statFs.getBlockSize();
    }

    public static void o(Context context) {
        if (om) {
            return;
        }
        try {
            try {
                m = context.getFilesDir().getAbsolutePath() + File.separator;
                if (context.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", context.getPackageName()) == 0) {
                    o = true;
                } else {
                    o = false;
                }
                m(context);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            m = context.getFilesDir().getAbsolutePath() + File.separator;
            m(context);
        }
        om = true;
    }

    private static int o0() {
        try {
            Context contextOo = com.thinkup.expressad.foundation.m.m.n().oo();
            long jLongValue = ((Long) om0.m(contextOo, "freeExternalSize", 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > 1800000 || m0 == -1) {
                m0 = Long.valueOf((oo() / 1000) / 1000).intValue();
                om0.o(contextOo, "freeExternalSize", Long.valueOf(jCurrentTimeMillis));
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return m0;
    }

    private static boolean om() {
        return oo() > 31457280;
    }

    private static int on() {
        if (on == -1) {
            try {
                on = new Long((m0() / 1000) / 1000).intValue();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return on;
    }

    private static long oo() {
        if (m()) {
            try {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                return statFs.getAvailableBlocks() * statFs.getBlockSize();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0L;
    }

    public static boolean m() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Exception unused) {
            return false;
        }
    }

    private static long o0(Context context) {
        try {
            String absolutePath = context.getFilesDir().getAbsolutePath();
            new StatFs(absolutePath).restat(absolutePath);
            return r0.getAvailableBlocks() * r0.getBlockSize();
        } catch (Exception unused) {
            return 0L;
        }
    }

    private static boolean n() {
        return o;
    }

    public static String o() {
        return mn;
    }

    private static File o(File file) {
        StringBuilder sb = new StringBuilder();
        sb.append(UUID.randomUUID());
        File file2 = new File(file, sb.toString());
        if (file2.exists()) {
            file2.delete();
        }
        if (!file2.mkdirs()) {
            return null;
        }
        file2.delete();
        return file.getAbsoluteFile();
    }

    public static boolean o(long j) {
        return oo() > j;
    }
}
