package com.apm.insight.nativecrash;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.apm.insight.ICommonParams;
import com.apm.insight.runtime.j;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public final class b {
    private Context a;
    private ICommonParams b;
    private ICommonParams c;

    public static class a extends c {
        public a(File file) {
            super(file);
            this.b = "Total FD Count:";
            this.c = ":";
            this.d = -2;
        }
    }

    /* renamed from: com.apm.insight.nativecrash.b$b */
    public static class C0094b extends c {
        public C0094b(File file) {
            super(file);
            this.b = "VmSize:";
            this.c = "\\s+";
            this.d = -1;
        }
    }

    public static class d extends c {
        public d(File file) {
            super(file);
        }

        @NonNull
        public final HashMap<String, List<String>> b() {
            HashMap<String, List<String>> map = new HashMap<>();
            try {
                JSONArray jSONArrayA = com.apm.insight.l.f.a(this.a.getAbsolutePath());
                if (jSONArrayA != null) {
                    for (int i = 0; i < jSONArrayA.length(); i++) {
                        String strOptString = jSONArrayA.optString(i);
                        if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("[tid:0") && strOptString.endsWith("sigstack:0x0]")) {
                            int iIndexOf = strOptString.indexOf("[routine:0x");
                            int i2 = iIndexOf + 11;
                            String strSubstring = iIndexOf > 0 ? strOptString.substring(i2, strOptString.indexOf(93, i2)) : "unknown addr";
                            List<String> arrayList = map.get(strSubstring);
                            if (arrayList == null) {
                                arrayList = new ArrayList<>();
                                map.put(strSubstring, arrayList);
                            }
                            arrayList.add(strOptString);
                        }
                    }
                }
            } catch (IOException unused) {
            } catch (Throwable th) {
                com.apm.insight.c.a();
                j.a(th, "NPTH_CATCH");
            }
            return map;
        }
    }

    public static class e extends c {
        public e(File file) {
            super(file);
        }

        @NonNull
        public final JSONArray a(HashMap<String, List<String>> map) {
            int iIndexOf;
            List<String> list;
            JSONArray jSONArray = new JSONArray();
            if (!map.isEmpty()) {
                try {
                    JSONArray jSONArrayA = com.apm.insight.l.f.a(this.a.getAbsolutePath());
                    if (jSONArrayA != null) {
                        for (int i = 0; i < jSONArrayA.length(); i++) {
                            String strOptString = jSONArrayA.optString(i);
                            if (!TextUtils.isEmpty(strOptString) && (iIndexOf = strOptString.indexOf(":")) > 2) {
                                String strSubstring = strOptString.substring(2, iIndexOf);
                                if (map.containsKey(strSubstring) && (list = map.get(strSubstring)) != null) {
                                    Iterator<String> it = list.iterator();
                                    while (it.hasNext()) {
                                        jSONArray.put(it.next() + " " + strOptString);
                                    }
                                    map.remove(strSubstring);
                                }
                            }
                        }
                        Iterator<List<String>> it2 = map.values().iterator();
                        while (it2.hasNext()) {
                            Iterator<String> it3 = it2.next().iterator();
                            while (it3.hasNext()) {
                                jSONArray.put(it3.next() + "  0x000000:unknown");
                            }
                        }
                    }
                } catch (IOException unused) {
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    j.a(th, "NPTH_CATCH");
                }
            }
            return jSONArray;
        }
    }

    public static class f extends c {
        public f(File file) {
            super(file);
            this.b = "Total Threads Count:";
            this.c = ":";
            this.d = -2;
        }
    }

    public b(Context context, ICommonParams iCommonParams) {
        this(context, iCommonParams, null);
    }

    @NonNull
    public static JSONArray a(File file, File file2) {
        return new e(file2).a(new d(file).b());
    }

    public static int b(String str) {
        return new f(com.apm.insight.l.j.c(str)).a();
    }

    public static int c(String str) {
        return new C0094b(com.apm.insight.l.j.d(str)).a();
    }

    public final String d() {
        try {
            return this.b.getDeviceId();
        } catch (Throwable unused) {
            return "";
        }
    }

    public final String e() {
        try {
            return String.valueOf(this.b.getCommonParams().get(TTVideoEngineInterface.PLAY_API_KEY_APPID));
        } catch (Throwable unused) {
            return "4444";
        }
    }

    public final long f() {
        try {
            return this.b.getUserId();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public b(Context context, ICommonParams iCommonParams, b bVar) {
        this.a = context;
        this.b = iCommonParams;
        this.c = bVar == null ? null : bVar.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.String, java.lang.Object> b() {
        /*
            r9 = this;
            java.lang.String r0 = "version_name"
            java.lang.String r1 = "update_version_code"
            java.lang.String r2 = "version_code"
            r3 = 0
            com.apm.insight.ICommonParams r4 = r9.c     // Catch: java.lang.Throwable -> L13
            if (r4 == 0) goto L16
            java.util.Map r4 = r4.getCommonParams()     // Catch: java.lang.Throwable -> L13
            goto L1b
        L13:
            r4 = move-exception
            r5 = r3
            goto L2a
        L16:
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> L13
            r4.<init>()     // Catch: java.lang.Throwable -> L13
        L1b:
            com.apm.insight.ICommonParams r5 = r9.b     // Catch: java.lang.Throwable -> L26
            java.util.Map r5 = r5.getCommonParams()     // Catch: java.lang.Throwable -> L26
            r4.putAll(r5)     // Catch: java.lang.Throwable -> L26
            r5 = r3
            goto L2d
        L26:
            r5 = move-exception
            r8 = r5
            r5 = r4
            r4 = r8
        L2a:
            r8 = r5
            r5 = r4
            r4 = r8
        L2d:
            if (r4 != 0) goto L40
            java.util.HashMap r4 = new java.util.HashMap
            r6 = 4
            r4.<init>(r6)
            if (r5 == 0) goto L40
            java.lang.String r6 = "err_info"
            java.lang.String r5 = com.apm.insight.l.m.a(r5)     // Catch: java.lang.Throwable -> L40
            r4.put(r6, r5)     // Catch: java.lang.Throwable -> L40
        L40:
            boolean r5 = a(r4)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 == 0) goto La6
            android.content.Context r5 = r9.a     // Catch: java.lang.Throwable -> L82
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.lang.Throwable -> L82
            android.content.Context r7 = r9.a     // Catch: java.lang.Throwable -> L82
            java.lang.String r7 = r7.getPackageName()     // Catch: java.lang.Throwable -> L82
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r7, r6)     // Catch: java.lang.Throwable -> L82
            java.lang.String r6 = r5.versionName     // Catch: java.lang.Throwable -> L82
            r4.put(r0, r6)     // Catch: java.lang.Throwable -> L82
            int r6 = r5.versionCode     // Catch: java.lang.Throwable -> L82
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L82
            r4.put(r2, r6)     // Catch: java.lang.Throwable -> L82
            java.lang.Object r6 = r4.get(r1)     // Catch: java.lang.Throwable -> L82
            if (r6 != 0) goto Lec
            android.content.pm.ApplicationInfo r5 = r5.applicationInfo     // Catch: java.lang.Throwable -> L82
            android.os.Bundle r5 = r5.metaData     // Catch: java.lang.Throwable -> L82
            if (r5 == 0) goto L78
            java.lang.String r3 = "UPDATE_VERSION_CODE"
            java.lang.Object r3 = r5.get(r3)     // Catch: java.lang.Throwable -> L82
        L78:
            if (r3 != 0) goto L7e
            java.lang.Object r3 = r4.get(r2)     // Catch: java.lang.Throwable -> L82
        L7e:
            r4.put(r1, r3)     // Catch: java.lang.Throwable -> L82
            goto Lec
        L82:
            android.content.Context r3 = r9.a
            java.lang.String r3 = com.apm.insight.l.a.c(r3)
            r4.put(r0, r3)
            android.content.Context r0 = r9.a
            int r0 = com.apm.insight.l.a.d(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.put(r2, r0)
            java.lang.Object r0 = r4.get(r1)
            if (r0 != 0) goto Lec
            java.lang.Object r0 = r4.get(r2)
            r4.put(r1, r0)
            goto Lec
        La6:
            android.content.Context r0 = r9.a     // Catch: java.lang.Throwable -> Lec
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> Lec
            android.content.Context r1 = r9.a     // Catch: java.lang.Throwable -> Lec
            java.lang.String r1 = r1.getPackageName()     // Catch: java.lang.Throwable -> Lec
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r1, r6)     // Catch: java.lang.Throwable -> Lec
            java.lang.String r0 = r0.versionName     // Catch: java.lang.Throwable -> Lec
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lec
            r1.<init>()     // Catch: java.lang.Throwable -> Lec
            android.content.Context r2 = r9.a     // Catch: java.lang.Throwable -> Lec
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Throwable -> Lec
            r1.append(r2)     // Catch: java.lang.Throwable -> Lec
            java.lang.String r2 = ".BuildConfig"
            r1.append(r2)     // Catch: java.lang.Throwable -> Lec
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lec
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> Lec
            java.lang.String r2 = "VERSION_NAME"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.Throwable -> Lec
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> Lec
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lec
            if (r0 == 0) goto Lec
            boolean r1 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lec
            if (r1 != 0) goto Lec
            java.lang.String r1 = "manifest_version"
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lec
        Lec:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.b.b():java.util.Map");
    }

    @NonNull
    public final ICommonParams c() {
        return this.b;
    }

    public static int a(String str) {
        return new a(com.apm.insight.l.j.b(str)).a();
    }

    public final Map<String, Object> a() {
        Object obj;
        Map<String, Object> mapB = b();
        if (((mapB == null || (obj = mapB.get(TTVideoEngineInterface.PLAY_API_KEY_APPID)) == null) ? null : String.valueOf(obj)) == null) {
            mapB.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, 4444);
        }
        return mapB;
    }

    public static class c {
        protected File a;
        protected String b;
        protected String c;
        protected int d;

        public c(File file) {
            this.a = file;
        }

        public final int a() {
            int i;
            Throwable th;
            if (!this.a.exists() || !this.a.isFile()) {
                return -1;
            }
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.a));
                int iA = -1;
                do {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        iA = a(line);
                    } catch (Throwable th2) {
                        th = th2;
                        i = iA;
                        bufferedReader = bufferedReader2;
                        try {
                            com.apm.insight.c.a();
                            j.a(th, "NPTH_CATCH");
                            return i;
                        } finally {
                            if (bufferedReader != null) {
                                com.apm.insight.a.a((Closeable) bufferedReader);
                            }
                        }
                    }
                } while (iA == -1);
                com.apm.insight.a.a((Closeable) bufferedReader2);
                return iA;
            } catch (Throwable th3) {
                i = -1;
                th = th3;
            }
        }

        private int a(String str) throws NumberFormatException {
            int i = this.d;
            if (!str.startsWith(this.b)) {
                return i;
            }
            try {
                i = Integer.parseInt(str.split(this.c)[1].trim());
            } catch (NumberFormatException e) {
                com.apm.insight.c.a();
                j.a(e, "NPTH_CATCH");
            }
            if (i < 0) {
                return -2;
            }
            return i;
        }
    }

    public static boolean a(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return true;
        }
        return ((map.containsKey("app_version") || map.containsKey("version_name")) && map.containsKey(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE) && map.containsKey(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE)) ? false : true;
    }
}
