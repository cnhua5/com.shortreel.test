package com.kuaishou.weapon.p0;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class r {
    public static r c;
    public static Application d;
    public boolean a;
    public String e;
    public static Random f = new Random();
    public static Map<String, s> g = new ConcurrentHashMap();
    public static Map<String, s> h = new ConcurrentHashMap();
    public static List<Integer> b = new ArrayList();

    private Pair<Boolean, String> a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return new Pair<>(Boolean.FALSE, "");
        }
        File file = new File(str2);
        if (!dl.a(file)) {
            return new Pair<>(Boolean.FALSE, "");
        }
        String strA = f.a(file);
        return TextUtils.isEmpty(strA) ? new Pair<>(Boolean.FALSE, "") : !strA.equalsIgnoreCase(str) ? new Pair<>(Boolean.FALSE, strA) : new Pair<>(Boolean.TRUE, "");
    }

    public static boolean e(String str) {
        try {
            File file = new File(str);
            if (file.exists() && !file.isDirectory()) {
                file.delete();
            }
            if (file.exists()) {
                return true;
            }
            file.mkdirs();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public Map<String, s> b() {
        return h;
    }

    public s c(String str) {
        try {
            return g.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public s d(String str) {
        try {
            return h.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static r a() {
        return c;
    }

    public boolean b(String str) {
        s sVar = h.get(str);
        if (sVar == null) {
            return false;
        }
        g.remove(sVar.e);
        h.remove(str);
        dl.c(sVar.m);
        Application application = d;
        if (application == null) {
            return true;
        }
        dl.c(application.getFileStreamPath(sVar.c).getAbsolutePath());
        return true;
    }

    public static r a(Context context, boolean z) {
        try {
            if (c == null) {
                d = (Application) context.getApplicationContext();
                c = new r();
            }
        } catch (Throwable unused) {
        }
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0130 A[EDGE_INSN: B:107:0x0130->B:53:0x0130 BREAK  A[LOOP:2: B:86:0x0125->B:52:0x012c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012c A[Catch: all -> 0x014e, LOOP:2: B:86:0x0125->B:52:0x012c, LOOP_END, TryCatch #5 {all -> 0x014e, blocks: (B:50:0x0125, B:52:0x012c, B:53:0x0130, B:55:0x0139, B:56:0x013c), top: B:86:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0139 A[Catch: all -> 0x014e, TryCatch #5 {all -> 0x014e, blocks: (B:50:0x0125, B:52:0x012c, B:53:0x0130, B:55:0x0139, B:56:0x013c), top: B:86:0x0125 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.kuaishou.weapon.p0.s r17, java.lang.String r18, java.lang.String r19, java.util.HashSet<java.lang.String> r20, byte[] r21, java.lang.StringBuilder r22, boolean r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.r.a(com.kuaishou.weapon.p0.s, java.lang.String, java.lang.String, java.util.HashSet, byte[], java.lang.StringBuilder, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x02b5, code lost:
    
        if (r18 == null) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02b7, code lost:
    
        r2 = r24;
        r3 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02bc, code lost:
    
        r2 = r24;
        r3 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02d9, code lost:
    
        if (r18 == null) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d3, code lost:
    
        if ("armeabi-v7a".equalsIgnoreCase(r8) != false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02f6 A[PHI: r2 r3 r7 r18
  0x02f6: PHI (r2v4 com.kuaishou.weapon.p0.s) = (r2v3 com.kuaishou.weapon.p0.s), (r2v5 com.kuaishou.weapon.p0.s), (r2v0 com.kuaishou.weapon.p0.s) binds: [B:169:0x02f4, B:153:0x02b7, B:127:0x0236] A[DONT_GENERATE, DONT_INLINE]
  0x02f6: PHI (r3v6 java.lang.String) = (r3v5 java.lang.String), (r3v7 java.lang.String), (r3v21 java.lang.String) binds: [B:169:0x02f4, B:153:0x02b7, B:127:0x0236] A[DONT_GENERATE, DONT_INLINE]
  0x02f6: PHI (r7v9 java.lang.StringBuilder) = (r7v8 java.lang.StringBuilder), (r7v10 java.lang.StringBuilder), (r7v17 java.lang.StringBuilder) binds: [B:169:0x02f4, B:153:0x02b7, B:127:0x0236] A[DONT_GENERATE, DONT_INLINE]
  0x02f6: PHI (r18v10 java.io.FileOutputStream) = (r18v9 java.io.FileOutputStream), (r18v11 java.io.FileOutputStream), (r18v24 java.io.FileOutputStream) binds: [B:169:0x02f4, B:153:0x02b7, B:127:0x0236] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03e2 A[Catch: all -> 0x045d, TryCatch #36 {all -> 0x045d, blocks: (B:199:0x03c1, B:201:0x03e2, B:203:0x03ed, B:207:0x0438, B:208:0x045c, B:205:0x03f8), top: B:251:0x03c1, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x045d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x035b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.kuaishou.weapon.p0.s r24, java.lang.String r25, java.lang.String r26, boolean r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1138
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.r.a(com.kuaishou.weapon.p0.s, java.lang.String, java.lang.String, boolean):void");
    }

    private synchronized boolean a(s sVar) {
        boolean z;
        if (sVar != null) {
            if (!TextUtils.isEmpty(sVar.e)) {
                s sVar2 = g.get(sVar.e);
                if (sVar2 != null) {
                    if (sVar2.d.equals(sVar.d)) {
                        return true;
                    }
                    a(sVar2.e);
                }
                try {
                    sVar.f = d;
                    if (sVar.p == 1) {
                        try {
                            try {
                                if (TextUtils.isEmpty(sVar.c) || TextUtils.isEmpty(sVar.e)) {
                                    throw new RuntimeException("apkPackageName or apkPkgPath is null");
                                }
                                sVar.m = d.getFilesDir().getCanonicalPath() + bg.j + sVar.a;
                                String str = sVar.m + "/dex";
                                String str2 = sVar.m + "/lib/" + this.e;
                                dl.c(sVar.m + "/lib");
                                String str3 = str2 + "/" + f.nextInt();
                                e(str);
                                dl.a(str, Boolean.FALSE);
                                e(str3);
                                a(sVar, str3, str, false);
                                h.put(sVar.c, sVar);
                                g.put(sVar.e, sVar);
                                z = false;
                            } catch (Throwable unused) {
                                a(sVar.e);
                                z = true;
                            }
                        } catch (Throwable unused2) {
                            return false;
                        }
                    } else {
                        z = false;
                    }
                    if (sVar.p != 1 || z) {
                        PackageInfo packageArchiveInfo = sVar.r;
                        if (packageArchiveInfo == null || TextUtils.isEmpty(packageArchiveInfo.packageName) || TextUtils.isEmpty(packageArchiveInfo.versionName)) {
                            packageArchiveInfo = d.getPackageManager().getPackageArchiveInfo(sVar.e, 1);
                        }
                        if (TextUtils.isEmpty(packageArchiveInfo.packageName) || !packageArchiveInfo.packageName.startsWith("com.kuaishou.weapon")) {
                            throw new Exception("weapon package name check failed");
                        }
                        if (sVar.p != 1 && sVar.b != 1 && !((Boolean) a(sVar.j, sVar.e).first).booleanValue()) {
                            return false;
                        }
                        sVar.c = packageArchiveInfo.packageName;
                        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
                        sVar.o = applicationInfo.className;
                        sVar.d = packageArchiveInfo.versionName;
                        sVar.l = packageArchiveInfo.activities;
                        sVar.q = applicationInfo.theme;
                        sVar.m = d.getFilesDir().getCanonicalPath() + bg.j + sVar.a;
                        String str4 = sVar.m + "/dex";
                        String str5 = sVar.m + "/lib/" + this.e;
                        dl.c(sVar.m + "/lib");
                        String str6 = str5 + "/" + f.nextInt();
                        e(str4);
                        dl.a(str4, Boolean.FALSE);
                        e(str6);
                        a(sVar, str6, str4, true);
                        h.put(sVar.c, sVar);
                        g.put(sVar.e, sVar);
                        b.add(Integer.valueOf(sVar.a));
                    }
                    return true;
                } catch (Throwable unused3) {
                    a(sVar.e);
                    return false;
                }
            }
        }
        return false;
    }

    public boolean a(s sVar, boolean z) {
        this.a = z;
        this.e = sVar.d;
        return a(sVar);
    }

    public boolean a(String str) {
        s sVar = g.get(str);
        if (sVar == null) {
            return false;
        }
        g.remove(str);
        h.remove(sVar.c);
        dl.c(sVar.m);
        Application application = d;
        if (application == null) {
            return true;
        }
        dl.c(application.getFileStreamPath(sVar.c).getAbsolutePath());
        return true;
    }
}
