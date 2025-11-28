package com.thinkup.core.common.res;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.nn;
import com.thinkup.core.common.ooo.oon;
import com.thinkup.core.common.res.o;
import com.vungle.ads.internal.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class o0 {
    private static final String m0 = "thinkup_internal_extra_resource";
    private static final String mm = "thinkup_internal_html_resouce";
    private static final String mn = "thinkup_internal_html_template";
    private static final String mo = "thinkup_internal_video_resource";
    private static volatile o0 n0 = null;
    public static final String o = "about:blank";
    public static final String o0 = "foldername";
    private static final String om = "thinkup_internal_resouce";
    private static final String on = "thinkup_custom_resouce";
    private File nm;
    private Context no;
    private final String oo = getClass().getSimpleName();
    ConcurrentHashMap<Integer, o> m = new ConcurrentHashMap<>();
    final long n = 172800000;

    private o0(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.no = applicationContext;
        this.nm = oon.o(applicationContext);
    }

    public static void n() {
        try {
            long jO0 = o0n.m().o0(1);
            String strO = o(o0n.m().on()).o(1);
            long jO = oon.o(strO);
            if (jO <= 0 || jO <= jO0 * 1.5d) {
                return;
            }
            File[] fileArrListFiles = new File(strO).listFiles();
            ArrayList arrayList = new ArrayList();
            if (fileArrListFiles != null) {
                Collections.addAll(arrayList, fileArrListFiles);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    File file = (File) arrayList.get(i);
                    if (jCurrentTimeMillis - file.lastModified() > 172800000) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static o0 o(Context context) {
        if (n0 == null) {
            synchronized (o0.class) {
                try {
                    if (n0 == null) {
                        n0 = new o0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n0;
    }

    private static String o0(int i, String str) {
        if (i != 4) {
            if (i == 5) {
                return str + ".zip";
            }
            if (i != 6) {
                return str + ".0";
            }
        }
        return str;
    }

    public final void m() {
        File[] fileArrListFiles;
        try {
            File file = new File(this.nm, mm);
            if (!file.exists() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                try {
                    if (file2.isFile() && System.currentTimeMillis() - file2.lastModified() > 86400000) {
                        file2.delete();
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public final String o() {
        return this.nm.getAbsolutePath();
    }

    public final File m(oom oomVar, ooo oooVar) {
        File file = new File(new File(this.nm, mm), oomVar.o0 + "_" + oooVar.oom() + ".html");
        if (file.exists()) {
            return file;
        }
        return null;
    }

    public final String o(String str, oom oomVar, ooo oooVar) {
        FileOutputStream fileOutputStream;
        File file = new File(this.nm, mm);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, oomVar.o0 + "_" + oooVar.oom() + ".html");
        try {
            byte[] bytes = str.getBytes(com.thinkup.expressad.foundation.on.o.moo0);
            fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(bytes, 0, bytes.length);
                String string = file2.toURI().toString();
                try {
                    fileOutputStream.close();
                    return string;
                } catch (Throwable unused) {
                    return string;
                }
            } catch (Throwable unused2) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                }
                return "";
            }
        } catch (Throwable unused4) {
            fileOutputStream = null;
        }
    }

    public final boolean m(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(n(i, str)).exists();
    }

    public final void m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new File(o(3) + File.separator + str + ".0").delete();
        } catch (Throwable unused) {
        }
    }

    public final String n(int i, String str) {
        return o(i) + File.separator + o0(i, str);
    }

    public final void o(oom oomVar, ooo oooVar) {
        try {
            File file = new File(new File(this.nm, mm), oomVar.o0 + "_" + oooVar.oom() + ".html");
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean o(int r6, java.lang.String r7, java.io.InputStream r8) throws java.lang.Throwable {
        /*
            r5 = this;
            r0 = 0
            if (r7 == 0) goto L82
            if (r8 != 0) goto L7
            goto L82
        L7:
            java.lang.String r1 = r5.o(r6)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L12
            return r0
        L12:
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            boolean r1 = r2.exists()
            if (r1 != 0) goto L20
            r2.mkdirs()
        L20:
            com.thinkup.core.common.res.o r6 = r5.o(r6, r2)
            if (r6 == 0) goto L82
            r1 = 0
            com.thinkup.core.common.res.o$n r2 = r6.o(r7)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L54
            if (r2 != 0) goto L57
            com.thinkup.core.common.res.o$o r6 = r6.m(r7)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L54
            if (r6 == 0) goto L5e
            java.io.OutputStream r1 = r6.o(r0)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r7 = 2048(0x800, float:2.87E-42)
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
        L3b:
            int r2 = r8.read(r7)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r3 = -1
            if (r2 == r3) goto L4d
            r1.write(r7, r0, r2)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            goto L3b
        L46:
            r6 = move-exception
            goto L7c
        L48:
            r7 = move-exception
            r4 = r1
            r1 = r6
            r6 = r4
            goto L65
        L4d:
            r6.o()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r1.close()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            goto L5e
        L54:
            r7 = move-exception
            r6 = r1
            goto L65
        L57:
            java.io.InputStream r6 = r2.o()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L54
            r6.close()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L54
        L5e:
            if (r1 == 0) goto L63
            r1.close()     // Catch: java.io.IOException -> L63
        L63:
            r0 = 1
            goto L82
        L65:
            r7.toString()     // Catch: java.lang.Throwable -> L6e
            if (r1 == 0) goto L76
            r1.m()     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L72
            goto L76
        L6e:
            r7 = move-exception
            r1 = r6
            r6 = r7
            goto L7c
        L72:
            r7 = move-exception
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L6e
        L76:
            if (r6 == 0) goto L82
            r6.close()     // Catch: java.io.IOException -> L82
            goto L82
        L7c:
            if (r1 == 0) goto L81
            r1.close()     // Catch: java.io.IOException -> L81
        L81:
            throw r6
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.res.o0.o(int, java.lang.String, java.io.InputStream):boolean");
    }

    public final FileInputStream o(int i, String str) throws Throwable {
        InputStream inputStreamO;
        if (i != 4) {
            String strO = o(i);
            if (TextUtils.isEmpty(strO)) {
                return null;
            }
            File file = new File(strO);
            if (!file.exists()) {
                file.mkdirs();
            }
            o oVarO = o(i, file);
            if (oVarO != null) {
                try {
                    o.n nVarO = oVarO.o(str);
                    if (nVarO != null && (inputStreamO = nVarO.o()) != null) {
                        return (FileInputStream) inputStreamO;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return null;
        }
        try {
            return new FileInputStream(new File(n(4, str)));
        } catch (Throwable unused) {
            return null;
        }
    }

    private synchronized o o(int i, File file) {
        o oVarO;
        oVarO = this.m.get(Integer.valueOf(i));
        if (oVarO == null) {
            try {
                oVarO = o.o(file, o0n.m().o0(i));
                this.m.put(Integer.valueOf(i), oVarO);
            } catch (Throwable th) {
                if (o0n.m().m00()) {
                    Log.e(this.oo, "Create DiskCache error.");
                    th.printStackTrace();
                }
            }
        }
        return oVarO;
    }

    public final String o(int i) {
        String str;
        if (i == 1) {
            str = om;
        } else if (i == 3) {
            str = m0;
        } else if (i == 4) {
            str = mo;
        } else if (i != 5 && i != 6) {
            str = on;
        } else {
            str = mn;
        }
        return new File(this.nm, str).getAbsolutePath();
    }

    public final String o(String str) {
        String strN = n(6, nn.o(str));
        try {
            if (!new File(strN).exists()) {
                return "";
            }
            String str2 = strN + File.separator + Constants.AD_INDEX_FILE_NAME;
            return !new File(str2).exists() ? "" : str2;
        } catch (Throwable unused) {
            return "";
        }
    }
}
