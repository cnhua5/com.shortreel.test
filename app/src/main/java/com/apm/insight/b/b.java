package com.apm.insight.b;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.entity.b;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.l;
import com.apm.insight.runtime.n;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b {
    private static volatile boolean z = true;
    private c a;
    private final Context b;
    private volatile boolean c;
    private JSONObject g;
    private JSONObject h;
    private JSONArray m;
    private JSONObject n;
    private JSONArray q;
    private JSONArray r;
    private JSONObject s;
    private boolean t;
    private volatile boolean v;
    private long d = -1;
    private File e = null;
    private boolean f = true;
    private String i = "unknown";
    private String j = "unknown";
    private String k = "unknown";
    private String l = "npth_inner_default";
    private int o = 0;
    private long p = -1;
    private final Object u = new Object();
    private long w = -1;
    private long x = 0;
    private final Runnable y = new Runnable() { // from class: com.apm.insight.b.b.1
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                b.this.g();
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    };
    private int A = 0;
    private List<Pattern> B = null;
    private Pattern C = null;
    private File D = null;

    /* renamed from: com.apm.insight.b.b$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                b.this.g();
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    }

    /* renamed from: com.apm.insight.b.b$2 */
    public class AnonymousClass2 implements b.a {
        private /* synthetic */ long a;

        public AnonymousClass2(long j) {
            j = j;
        }

        @Override // com.apm.insight.entity.b.a
        public final void a(JSONObject jSONObject) {
            com.apm.insight.k.d.a().a(jSONObject, j, b.this.f);
        }
    }

    public b(Context context) {
        this.b = context;
    }

    private static boolean h() {
        boolean zA = com.apm.insight.l.a.a();
        boolean z2 = !zA;
        if (zA || com.apm.insight.runtime.a.b.d().e() > 2000) {
            return z2;
        }
        return false;
    }

    private File i() {
        if (this.D == null) {
            this.D = new File(this.b.getFilesDir(), "has_anr_signal_" + com.apm.insight.l.a.b().replaceAll(":", "_"));
        }
        return this.D;
    }

    public final void b() {
        if (this.c) {
            this.c = false;
            c cVar = this.a;
            if (cVar != null) {
                cVar.b();
            }
            this.a = null;
        }
    }

    public final void c() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void d() {
        synchronized (this.u) {
        }
        this.y.run();
    }

    public final void e() {
        if (NativeImpl.h()) {
            try {
                com.apm.insight.l.f.a(i(), String.valueOf(this.A + 1), false);
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
        this.w = SystemClock.uptimeMillis();
        this.v = true;
    }

    public final void f() {
        File fileI = i();
        try {
            int iIntValue = Integer.decode(com.apm.insight.l.f.a(fileI.getAbsolutePath(), "\n")).intValue();
            this.A = iIntValue;
            if (iIntValue >= 2) {
                NativeImpl.a(false);
            } else {
                NativeImpl.a(true);
            }
        } catch (IOException unused) {
            NativeImpl.a(true);
        } catch (Throwable unused2) {
            com.apm.insight.l.f.a(fileI);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:280:0x03e1 A[Catch: all -> 0x03e8, TRY_LEAVE, TryCatch #5 {all -> 0x03e8, blocks: (B:278:0x03d3, B:280:0x03e1), top: B:306:0x03d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x040f A[Catch: all -> 0x041a, TRY_LEAVE, TryCatch #7 {all -> 0x041a, blocks: (B:281:0x03e8, B:283:0x040f), top: B:310:0x03e8 }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g() {
        /*
            Method dump skipped, instructions count: 1093
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.g():boolean");
    }

    public final void a() {
        if (this.c) {
            return;
        }
        this.a = new c(this);
        this.d = com.apm.insight.e.j();
        this.c = true;
    }

    private JSONObject c(@NonNull JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < jSONArrayB.length(); i++) {
                sb.append(jSONArrayB.getString(i));
                sb.append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private boolean a(long j) {
        if (this.v) {
            this.v = false;
            b(j);
        }
        return false;
    }

    private void b(long j) {
        if (this.x != this.w) {
            try {
                this.p = System.currentTimeMillis();
                if (com.apm.insight.e.x()) {
                    this.r = f.b().b();
                    this.q = j.a(j);
                    this.h = f.b().a(j).a();
                }
                JSONObject jSONObject = new JSONObject();
                this.s = jSONObject;
                com.apm.insight.l.a.a(this.b, jSONObject);
                this.t = h();
                this.f = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            try {
                this.d = this.p;
                String strB = com.apm.insight.l.j.b();
                File file = new File(new File(com.apm.insight.l.j.f(this.b), strB), "trace_" + com.apm.insight.l.a.b().replace(AbstractJsonLexerKt.COLON, '_') + ".txt");
                file.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB);
                NativeImpl.i(file.getAbsolutePath());
                try {
                    JSONArray jSONArrayA = com.apm.insight.l.f.a(file.getAbsolutePath());
                    this.m = jSONArrayA;
                    a(jSONArrayA);
                } catch (IOException unused2) {
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
                if (this.g == null) {
                    this.g = d.a();
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
            }
            com.apm.insight.a.d();
        } else {
            try {
                this.d = this.p;
                String strB2 = com.apm.insight.l.j.b();
                File file2 = new File(new File(com.apm.insight.l.j.f(this.b), strB2), "trace" + com.apm.insight.l.a.b().replace(AbstractJsonLexerKt.COLON, '_') + ".txt");
                file2.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file2, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB2);
                NativeImpl.i(file2.getAbsolutePath());
                try {
                    JSONArray jSONArrayA2 = com.apm.insight.l.f.a(file2.getAbsolutePath());
                    this.m = jSONArrayA2;
                    a(jSONArrayA2);
                } catch (IOException unused3) {
                } catch (Throwable th3) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th3, "NPTH_CATCH");
                }
                if (this.g == null) {
                    this.g = d.a();
                }
            } catch (Throwable th4) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th4, "NPTH_CATCH");
            }
        }
        long j2 = this.w;
        this.x = j2;
        this.w = -1L;
        if (j2 == -1) {
            this.x = (-1) - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(org.json.JSONArray r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(org.json.JSONArray):void");
    }

    @Nullable
    private int[] b(@NonNull JSONArray jSONArray) throws IllegalArgumentException {
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            int iIndexOf = (strOptString == null || strOptString.isEmpty()) ? -1 : strOptString.indexOf("utm=");
            if (iIndexOf > 0) {
                if (this.C == null) {
                    this.C = Pattern.compile("[^0-9]+");
                }
                String[] strArrSplit = this.C.split(strOptString.substring(iIndexOf));
                if (strArrSplit == null || strArrSplit.length < 2) {
                    return null;
                }
                int iIntValue = Integer.decode(strArrSplit[1]).intValue();
                int iIntValue2 = Integer.decode(strArrSplit[2]).intValue();
                return new int[]{iIntValue, iIntValue2, iIntValue + iIntValue2};
            }
        }
        return null;
    }

    private static String b(float f) {
        return a(f / 100.0f);
    }

    private static void b(String str, JSONArray jSONArray) {
        for (ICrashCallback iCrashCallback : l.a().e()) {
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(CrashType.ANR, str, (Thread) null, jSONArray);
                } else {
                    iCrashCallback.onCrash(CrashType.ANR, str, null);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    }

    private boolean a(String str) {
        if (this.B == null) {
            JSONArray jSONArrayB = com.apm.insight.runtime.a.b();
            if (jSONArrayB != null) {
                this.B = new LinkedList();
                this.l = jSONArrayB.optString(0);
                for (int i = 1; i < jSONArrayB.length(); i++) {
                    try {
                        this.B.add(Pattern.compile(jSONArrayB.optString(i)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.B == null) {
                LinkedList linkedList = new LinkedList();
                this.B = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.B.add(Pattern.compile("^default_npth_thread$"));
                this.B.add(Pattern.compile("^RenderThread$"));
                this.B.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        Iterator<Pattern> it = this.B.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    private JSONObject a(String str, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", jSONArrayB);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:333:0x01ac, code lost:
    
        r10 = java.lang.Float.valueOf(r4[r8].replace("%", "")).floatValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x01ba, code lost:
    
        r24 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x01bc, code lost:
    
        r8 = r7 + "total";
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x01cb, code lost:
    
        if (r0 != r5) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x01ce, code lost:
    
        r10 = r10 / com.apm.insight.l.d.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x01d7, code lost:
    
        r0.put(r8, java.lang.Float.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x01df, code lost:
    
        r24 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x01e1, code lost:
    
        r0.put(r7 + "total", r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x01f3, code lost:
    
        r10 = r24 + 3;
        r24 = r12;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x01fd, code lost:
    
        r12 = "softirq";
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x01ff, code lost:
    
        if (r8 != 0) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0201, code lost:
    
        r28 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0204, code lost:
    
        if (r8 != 1) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0207, code lost:
    
        if (r8 != 2) goto L352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x020a, code lost:
    
        if (r8 != 3) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x020d, code lost:
    
        if (r8 != 4) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x020f, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0212, code lost:
    
        if (r8 != 5) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x0216, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x0219, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x021c, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x021f, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0222, code lost:
    
        r28 = r4;
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x022f, code lost:
    
        if ("user".equalsIgnoreCase(r28[r10]) != false) goto L365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0231, code lost:
    
        r12 = "user";
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x023c, code lost:
    
        if ("kernel".equalsIgnoreCase(r28[r10]) != false) goto L368;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x023e, code lost:
    
        r12 = "kernel";
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0249, code lost:
    
        if ("iowait".equalsIgnoreCase(r28[r10]) == false) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x024b, code lost:
    
        r12 = "iowait";
        r8 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0256, code lost:
    
        if ("irq".equalsIgnoreCase(r28[r10]) == false) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0258, code lost:
    
        r12 = "irq";
        r8 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0261, code lost:
    
        if ("softirq".equalsIgnoreCase(r28[r10]) == false) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x0263, code lost:
    
        r8 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x026b, code lost:
    
        if ("softirq".equalsIgnoreCase(r28[r10]) != false) goto L380;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x026d, code lost:
    
        r8 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x026f, code lost:
    
        r8 = r29;
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0272, code lost:
    
        if (r12 != null) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0276, code lost:
    
        r4 = java.lang.Float.valueOf(r28[r10 - 1].replace(r3, "")).floatValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0284, code lost:
    
        r27 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0286, code lost:
    
        r3 = r7 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0295, code lost:
    
        if (r0 == r5) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0298, code lost:
    
        r4 = r4 / com.apm.insight.l.d.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x02a1, code lost:
    
        r0.put(r3, java.lang.Float.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x02aa, code lost:
    
        r27 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x02ac, code lost:
    
        r0.put(r7 + r12, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x02bf, code lost:
    
        r27 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x02c2, code lost:
    
        if (r8 >= 6) goto L480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x02c4, code lost:
    
        r10 = r10 + 3;
        r3 = r27;
        r4 = r28;
     */
    /* JADX WARN: Removed duplicated region for block: B:371:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x024e A[PHI: r28 r29
  0x024e: PHI (r28v3 java.lang.String[]) = (r28v2 java.lang.String[]), (r28v8 java.lang.String[]) binds: [B:370:0x0249, B:360:0x0219] A[DONT_GENERATE, DONT_INLINE]
  0x024e: PHI (r29v3 char) = (r29v2 char), (r29v10 char) binds: [B:370:0x0249, B:360:0x0219] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x025b A[PHI: r28 r29
  0x025b: PHI (r28v4 java.lang.String[]) = (r28v3 java.lang.String[]), (r28v8 java.lang.String[]) binds: [B:373:0x0256, B:359:0x0216] A[DONT_GENERATE, DONT_INLINE]
  0x025b: PHI (r29v4 char) = (r29v3 char), (r29v11 char) binds: [B:373:0x0256, B:359:0x0216] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0265 A[PHI: r28 r29
  0x0265: PHI (r28v7 java.lang.String[]) = (r28v4 java.lang.String[]), (r28v8 java.lang.String[]) binds: [B:376:0x0261, B:357:0x0212] A[DONT_GENERATE, DONT_INLINE]
  0x0265: PHI (r29v7 char) = (r29v4 char), (r29v12 char) binds: [B:376:0x0261, B:357:0x0212] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x02c4 A[LOOP:2: B:344:0x01fa->B:396:0x02c4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x03e4 A[EDGE_INSN: B:476:0x03e4->B:447:0x03e4 BREAK  A[LOOP:0: B:246:0x0048->B:449:0x03f8], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x03f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:480:0x02cc A[EDGE_INSN: B:480:0x02cc->B:397:0x02cc BREAK  A[LOOP:2: B:344:0x01fa->B:396:0x02c4], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.lang.String r31, org.json.JSONObject r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1153
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(java.lang.String, org.json.JSONObject):void");
    }

    private static void a(HashMap<String, Float> map, JSONObject jSONObject, String str) throws JSONException {
        String strConcat = "npth_anr_".concat(String.valueOf(str));
        if (map.isEmpty()) {
            jSONObject.put(strConcat + "_total", "not found");
            return;
        }
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 0.0f;
        float fFloatValue5 = 0.0f;
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("user")) {
                fFloatValue += entry.getValue().floatValue();
            } else if (key.endsWith("kernel")) {
                fFloatValue2 += entry.getValue().floatValue();
            } else if (key.endsWith("iowait")) {
                fFloatValue3 += entry.getValue().floatValue();
            } else if (key.endsWith("irq")) {
                fFloatValue4 += entry.getValue().floatValue();
            } else if (key.endsWith("softirq")) {
                fFloatValue5 += entry.getValue().floatValue();
            }
        }
        float f = fFloatValue + fFloatValue2 + fFloatValue3 + fFloatValue4 + fFloatValue5;
        jSONObject.put(strConcat + "_total", b(f));
        jSONObject.put(strConcat + "_kernel_user_ratio", a(fFloatValue2, f));
        jSONObject.put(strConcat + "_iowait_user_ratio", a(fFloatValue3, f));
    }

    private static String a(float f, float f2) {
        if (f2 > 0.0f) {
            return a(f / f2);
        }
        return f > 0.0f ? "100%" : "0%";
    }

    private static String a(float f) {
        if (f <= 0.0f) {
            return "0%";
        }
        if (f <= 0.1f) {
            return "0% - 10%";
        }
        if (f <= 0.3f) {
            return "10% - 30%";
        }
        if (f <= 0.6f) {
            return "30% - 60%";
        }
        if (f <= 0.9f) {
            return "60% - 90%";
        }
        return "90% - 100%";
    }
}
