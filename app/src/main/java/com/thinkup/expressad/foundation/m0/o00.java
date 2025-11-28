package com.thinkup.expressad.foundation.m0;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.luck.picture.lib.config.FileSizeUnit;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class o00 extends oo {
    public static final int m = 2;
    private static final String m0 = "SameFileTool";
    public static final int n = 3;
    public static final int o = 1;
    public static final int o0 = 4;
    public static final String om = "/atdownload";
    public static final String on = "template_config.json";
    public static final String oo = "/download/.at";

    public static class o {
        public static final int m = 256;
        public static final int m0 = 8;
        public static final int mm = 4;
        public static final int mn = 2;
        public static final int mo = 7;
        public static final int n = 128;
        public static final int n0 = 1;
        public static final int o = 448;
        public static final int o0 = 64;
        public static final int om = 32;
        public static final int on = 16;
        public static final int oo = 56;
    }

    private static double m(String str, int i) {
        long jO0;
        File file = new File(str);
        try {
            jO0 = file.isDirectory() ? o0(file) : n(file);
        } catch (Exception e) {
            e.printStackTrace();
            jO0 = 0;
        }
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? AudioStats.AUDIO_AMPLITUDE_NONE : Double.valueOf(decimalFormat.format(jO0 / 1.073741824E9d)).doubleValue() : Double.valueOf(decimalFormat.format(jO0 / 1048576.0d)).doubleValue() : Double.valueOf(decimalFormat.format(jO0 / 1024.0d)).doubleValue() : Double.valueOf(decimalFormat.format(jO0)).doubleValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0024 A[EXC_TOP_SPLITTER, PHI: r0 r2
  0x0024: PHI (r0v2 long) = (r0v0 long), (r0v4 long) binds: [B:23:0x0030, B:17:0x0022] A[DONT_GENERATE, DONT_INLINE]
  0x0024: PHI (r2v3 java.io.FileInputStream) = (r2v2 java.io.FileInputStream), (r2v4 java.io.FileInputStream) binds: [B:23:0x0030, B:17:0x0022] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long n(java.io.File r4) throws java.lang.Throwable {
        /*
            r0 = 0
            r2 = 0
            boolean r3 = r4.exists()     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            if (r3 == 0) goto L1f
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            int r4 = r3.available()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            long r0 = (long) r4
            r2 = r3
            goto L22
        L15:
            r4 = move-exception
            r2 = r3
            goto L34
        L18:
            r4 = move-exception
            r2 = r3
            goto L2d
        L1b:
            r4 = move-exception
            goto L34
        L1d:
            r4 = move-exception
            goto L2d
        L1f:
            r4.createNewFile()     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
        L22:
            if (r2 == 0) goto L33
        L24:
            r2.close()     // Catch: java.lang.Exception -> L28
            goto L33
        L28:
            r4 = move-exception
            r4.printStackTrace()
            goto L33
        L2d:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L33
            goto L24
        L33:
            return r0
        L34:
            if (r2 == 0) goto L3e
            r2.close()     // Catch: java.lang.Exception -> L3a
            goto L3e
        L3a:
            r0 = move-exception
            r0.printStackTrace()
        L3e:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.m0.o00.n(java.io.File):long");
    }

    private static double o(long j, int i) {
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? AudioStats.AUDIO_AMPLITUDE_NONE : Double.valueOf(decimalFormat.format(j / 1.073741824E9d)).doubleValue() : Double.valueOf(decimalFormat.format(j / 1048576.0d)).doubleValue() : Double.valueOf(decimalFormat.format(j / 1024.0d)).doubleValue() : Double.valueOf(decimalFormat.format(j)).doubleValue();
    }

    private static long o0(File file) {
        File[] fileArrListFiles = file.listFiles();
        long jO0 = 0;
        if (fileArrListFiles != null) {
            for (int i = 0; i < fileArrListFiles.length; i++) {
                jO0 += fileArrListFiles[i].isDirectory() ? o0(fileArrListFiles[i]) : n(fileArrListFiles[i]);
            }
        }
        return jO0;
    }

    private static void om(String str) {
        try {
            ArrayList<File> arrayListOo = oo(new File(str));
            Collections.sort(arrayListOo, new Comparator<File>() { // from class: com.thinkup.expressad.foundation.m0.o00.4
                private static int o(File file, File file2) {
                    long jLastModified = file.lastModified() - file2.lastModified();
                    if (jLastModified > 0) {
                        return 1;
                    }
                    return jLastModified == 0 ? 0 : -1;
                }

                @Override // java.util.Comparator
                public final /* synthetic */ int compare(File file, File file2) {
                    long jLastModified = file.lastModified() - file2.lastModified();
                    if (jLastModified > 0) {
                        return 1;
                    }
                    return jLastModified == 0 ? 0 : -1;
                }

                @Override // java.util.Comparator
                public final boolean equals(Object obj) {
                    return true;
                }
            });
            int size = (arrayListOo.size() - 1) / 2;
            for (int i = 0; i < size; i++) {
                File file = arrayListOo.get(i);
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
            }
        } catch (Exception unused) {
        }
    }

    private static void on(String str) {
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                for (File file2 : m(str)) {
                    if (file2.exists() && file2.isFile()) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String oo(String str) {
        long jO0;
        File file = new File(str);
        try {
            jO0 = file.isDirectory() ? o0(file) : n(file);
        } catch (Exception e) {
            e.printStackTrace();
            jO0 = 0;
        }
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        if (jO0 == 0) {
            return "0B";
        }
        if (jO0 < 1024) {
            return decimalFormat.format(jO0) + "B";
        }
        if (jO0 < 1048576) {
            return decimalFormat.format(jO0 / 1024.0d) + "KB";
        }
        if (jO0 < FileSizeUnit.GB) {
            return decimalFormat.format(jO0 / 1048576.0d) + "AT";
        }
        return decimalFormat.format(jO0 / 1.073741824E9d) + "GB";
    }

    public static String o0(String str) {
        if (!TextUtils.isEmpty(str)) {
            return o0n.o(omm.m(str.trim()));
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String o(java.io.File r4) throws java.lang.Throwable {
        /*
            r0 = 0
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            java.lang.StringBuffer r4 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L34
            r4.<init>()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L34
        L10:
            java.lang.String r2 = r1.readLine()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            if (r2 == 0) goto L30
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            r3.<init>()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            r3.append(r2)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            java.lang.String r2 = "\n"
            r3.append(r2)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            r4.append(r2)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            goto L10
        L2b:
            r4 = move-exception
            r0 = r1
            goto L4a
        L2e:
            r2 = move-exception
            goto L3c
        L30:
            r1.close()     // Catch: java.io.IOException -> L42
            goto L42
        L34:
            r2 = move-exception
            r4 = r0
            goto L3c
        L37:
            r4 = move-exception
            goto L4a
        L39:
            r2 = move-exception
            r4 = r0
            r1 = r4
        L3c:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L2b
            if (r1 == 0) goto L42
            goto L30
        L42:
            if (r4 == 0) goto L49
            java.lang.String r4 = r4.toString()
            return r4
        L49:
            return r0
        L4a:
            if (r0 == 0) goto L4f
            r0.close()     // Catch: java.io.IOException -> L4f
        L4f:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.m0.o00.o(java.io.File):java.lang.String");
    }

    private static boolean o0(String str, int i) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("android.os.FileUtils");
            Class cls2 = Integer.TYPE;
            cls.getMethod("setPermissions", String.class, cls2, cls2, cls2).invoke(null, str, Integer.valueOf(i), -1, -1);
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    public static void n(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - 1440000;
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.lastModified() + jCurrentTimeMillis < jCurrentTimeMillis2) {
                            m(file2);
                            try {
                                File file3 = new File(str + ".zip");
                                if (file3.exists() && file3.isFile()) {
                                    m(file3);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
    }

    private static String m(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        if (j == 0) {
            return "0B";
        }
        if (j < 1024) {
            return decimalFormat.format(j) + "B";
        }
        if (j < 1048576) {
            return decimalFormat.format(j / 1024.0d) + "KB";
        }
        if (j < FileSizeUnit.GB) {
            return decimalFormat.format(j / 1048576.0d) + "AT";
        }
        return decimalFormat.format(j / 1.073741824E9d) + "GB";
    }

    private static ArrayList<File> oo(File file) {
        ArrayList<File> arrayList = new ArrayList<>();
        for (File file2 : file.listFiles(new FileFilter() { // from class: com.thinkup.expressad.foundation.m0.o00.3
            @Override // java.io.FileFilter
            public final boolean accept(File file3) {
                return !file3.isHidden() || file3.isDirectory();
            }
        })) {
            if (!file2.isDirectory()) {
                arrayList.add(file2);
            } else {
                arrayList.addAll(oo(file2));
            }
        }
        return arrayList;
    }

    public static boolean o(String str) {
        if (com.thinkup.expressad.foundation.on.o0.oo.o(str)) {
            return false;
        }
        File file = new File(str);
        return file.length() > 0 && file.isFile();
    }

    public static File[] m(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.listFiles();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void o() {
        new Thread(new Runnable() { // from class: com.thinkup.expressad.foundation.m0.o00.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (com.thinkup.expressad.foundation.m.m.n().oo() != null) {
                        String strM = com.thinkup.expressad.foundation.on.n.om.m(com.thinkup.expressad.foundation.on.n.n.THINKUP_VC);
                        try {
                            File file = new File(strM);
                            if (file.exists() && file.isDirectory()) {
                                for (File file2 : o00.m(strM)) {
                                    if (file2.exists() && file2.isFile()) {
                                        file2.delete();
                                    }
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } catch (Exception e2) {
                    if (com.thinkup.expressad.m.o) {
                        e2.printStackTrace();
                    }
                }
            }
        }).start();
    }

    public static void m() {
        com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.expressad.foundation.m0.o00.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    com.thinkup.expressad.om.m.o();
                    com.thinkup.expressad.foundation.m.m.n().om();
                    com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
                    if (oVarM == null) {
                        com.thinkup.expressad.om.m.o();
                        oVarM = com.thinkup.expressad.om.m.n();
                    }
                    o00.o(com.thinkup.expressad.foundation.on.n.om.m(com.thinkup.expressad.foundation.on.n.n.THINKUP_RES_MANAGER_DIR), oVarM.m());
                    o00.o(System.currentTimeMillis() - (oVarM.nm() * 1000));
                } catch (Exception e) {
                    if (com.thinkup.expressad.m.o) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    public static void o(long j) {
        try {
            Iterator<File> it = oo(new File(com.thinkup.expressad.foundation.on.n.om.m(com.thinkup.expressad.foundation.on.n.n.THINKUP_RES_MANAGER_DIR))).iterator();
            while (it.hasNext()) {
                File next = it.next();
                if (next.lastModified() < j && next.exists() && next.isFile()) {
                    next.delete();
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static String m(File file) {
        try {
            if (file.isFile()) {
                file.delete();
                return "";
            }
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    for (File file2 : fileArrListFiles) {
                        m(file2);
                    }
                    file.delete();
                    return "";
                }
                file.delete();
            }
            return "";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    private static void n(String str, int i) {
        try {
            if (o0(new File(str)) > i * 1048576) {
                om(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable unused) {
        }
    }

    private static boolean n(String str, String str2) {
        File[] fileArrListFiles;
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str) && str2 != null && !TextUtils.isEmpty(str2)) {
                    File file = new File(str);
                    if (file.isDirectory() && file.listFiles() != null && file.listFiles().length > 0 && (fileArrListFiles = file.listFiles()) != null) {
                        for (File file2 : fileArrListFiles) {
                            if (file2.isFile()) {
                                if (str2.equals(file2.getName())) {
                                    return true;
                                }
                            } else {
                                n(file2.getAbsolutePath(), str2);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private static boolean o(String str, String str2, String str3) throws Throwable {
        try {
            if (oo0.m()) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                String str4 = File.separator;
                sb.append(str4);
                sb.append(str3);
                String string = sb.toString();
                File file = new File(string);
                if (file.exists() && file.isFile() && oo0.o(file.length())) {
                    File file2 = new File(str2);
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    int iM = m(string, str2 + str4 + str3);
                    if (file.exists() && iM == 0) {
                        file.delete();
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private static int m(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream = null;
        try {
            if (!oo0.o) {
                return -1;
            }
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                fileOutputStream = new FileOutputStream(str2);
            } catch (Exception unused) {
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStream2.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                File file = new File(str2);
                if (file.exists()) {
                    if (file.isFile()) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return 0;
                    }
                }
                try {
                    fileInputStream2.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                return -1;
            } catch (Exception unused2) {
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                return -1;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (IOException e8) {
                        e8.printStackTrace();
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception unused3) {
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public static boolean o(byte[] bArr, File file) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (file.getParentFile() != null && !file.exists()) {
                    file.getParentFile().mkdirs();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArr);
                    try {
                        fileOutputStream2.close();
                        return true;
                    } catch (IOException e) {
                        e.printStackTrace();
                        return true;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream == null) {
                        return false;
                    }
                    try {
                        fileOutputStream.close();
                        return false;
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0106, code lost:
    
        throw new java.lang.Exception("zipEntry's name is unsafe!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String o(java.lang.String r9, java.lang.String r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.m0.o00.o(java.lang.String, java.lang.String):java.lang.String");
    }

    public static /* synthetic */ void o(String str, int i) {
        try {
            if (o0(new File(str)) > i * 1048576) {
                om(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable unused) {
        }
    }
}
