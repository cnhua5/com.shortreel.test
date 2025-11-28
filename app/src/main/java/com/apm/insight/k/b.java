package com.apm.insight.k;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.b;
import com.apm.insight.k.c;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.o;
import com.google.android.gms.ads.RequestConfiguration;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.foundation.o0.on;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b {
    private static volatile b b;
    private Context a;
    private C0092b f;
    private HashMap<String, C0092b> g;
    private List<File> c = new ArrayList();
    private List<File> d = new ArrayList();
    private int e = -1;
    private volatile boolean h = false;
    private Runnable i = new Runnable() { // from class: com.apm.insight.k.b.1
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            b.this.f();
        }
    };
    private Runnable j = new Runnable() { // from class: com.apm.insight.k.b.2
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            b.this.d();
        }
    };

    /* renamed from: com.apm.insight.k.b$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            b.this.f();
        }
    }

    /* renamed from: com.apm.insight.k.b$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            b.this.d();
        }
    }

    /* renamed from: com.apm.insight.k.b$3 */
    public class AnonymousClass3 implements b.a {
        private /* synthetic */ com.apm.insight.f.b a;
        private /* synthetic */ File b;
        private /* synthetic */ C0092b c;

        public AnonymousClass3(com.apm.insight.f.b bVar, File file, C0092b c0092b) {
            bVar = bVar;
            file = file;
            c0092b = c0092b;
        }

        @Override // com.apm.insight.entity.b.a
        public final void a(JSONObject jSONObject) {
            e.a(bVar.a(), jSONObject.toString(), new File(file, "logZip"), com.apm.insight.l.j.a(b.this.a, c0092b.a));
        }
    }

    /* renamed from: com.apm.insight.k.b$4 */
    public class AnonymousClass4 implements b.a {
        private /* synthetic */ File a;
        private /* synthetic */ C0092b b;

        public AnonymousClass4(File file, C0092b c0092b) {
            file = file;
            c0092b = c0092b;
        }

        @Override // com.apm.insight.entity.b.a
        public final void a(JSONObject jSONObject) {
            d.a();
            d.a(jSONObject, file, com.apm.insight.l.j.a(b.this.a, c0092b.a));
        }
    }

    /* renamed from: com.apm.insight.k.b$b */
    public static class C0092b {
        String a;
        a d;
        a e;
        List<a> b = new ArrayList();
        List<a> c = new ArrayList();
        boolean f = false;
        int g = 0;

        public C0092b(String str) {
            this.a = str;
        }
    }

    private b(Context context) {
        this.a = context;
    }

    public void d() throws Throwable {
        if (this.h || this.g == null) {
            return;
        }
        if (!com.apm.insight.l.k.b(this.a)) {
            e();
        }
        if (this.e == -1) {
            if (com.apm.insight.runtime.a.a() && com.apm.insight.runtime.a.f()) {
                this.e = 1;
            } else {
                this.e = 0;
            }
        }
        boolean z = this.e == 1;
        com.apm.insight.runtime.f fVar = new com.apm.insight.runtime.f(this.a);
        Iterator<C0092b> it = this.g.values().iterator();
        while (it.hasNext()) {
            b(it.next(), z, fVar);
        }
        Iterator<C0092b> it2 = this.g.values().iterator();
        while (it2.hasNext()) {
            a(it2.next(), z, fVar);
        }
        Iterator<C0092b> it3 = this.g.values().iterator();
        while (it3.hasNext()) {
            com.apm.insight.l.f.a(com.apm.insight.l.j.a(this.a, it3.next().a));
        }
        fVar.a();
        com.apm.insight.runtime.b.a();
        e();
    }

    private void e() {
        this.h = true;
        this.g = null;
        NativeImpl.j();
    }

    public void f() throws Throwable {
        if (this.h) {
            return;
        }
        if (!com.apm.insight.l.k.b(this.a) || (System.currentTimeMillis() - com.apm.insight.e.j() <= 5000 && com.apm.insight.e.i().isApmExists() && !Npth.hasCrash())) {
            m.a().a(this.i, 5000L);
        } else {
            d();
        }
    }

    private void g() {
        File[] fileArrListFiles = com.apm.insight.l.j.i(this.a).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (int i = 0; i < fileArrListFiles.length && i < 5; i++) {
            File file = fileArrListFiles[i];
            if (file.getName().endsWith(".atmp")) {
                com.apm.insight.a.a.a();
                file.getAbsolutePath();
            } else {
                try {
                    com.apm.insight.f.b bVarC = com.apm.insight.l.f.c(file.getAbsolutePath());
                    if (bVarC != null) {
                        if (bVarC.b() != null) {
                            bVarC.b().put("upload_scene", "launch_scan");
                        }
                        if (e.a(e.d(), bVarC.e(), bVarC.d(), bVarC.f(), bVarC.g())) {
                            com.apm.insight.l.f.a(file);
                            String strC = bVarC.c();
                            if (!TextUtils.isEmpty(strC)) {
                                com.apm.insight.l.f.a(new File(strC));
                            }
                        }
                    } else {
                        com.apm.insight.l.f.a(file);
                    }
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
            }
        }
    }

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new b(com.apm.insight.e.g());
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final void b() {
        try {
            if (!this.h && com.apm.insight.l.a.b(com.apm.insight.e.g())) {
                m.a().a(this.j);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean c() {
        return this.h;
    }

    private void b(HashMap<String, C0092b> map) {
        File[] fileArrListFiles = com.apm.insight.l.j.d(this.a).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i = 0; i < fileArrListFiles.length && i < 5; i++) {
            File file = fileArrListFiles[i];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    C0092b c0092b = map.get(name);
                    if (c0092b == null) {
                        c0092b = new C0092b(name);
                        map.put(name, c0092b);
                    }
                    c0092b.c.add(new a(file, CrashType.NATIVE));
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    public static class a {
        File a;
        long b;
        long c;

        @Nullable
        CrashType d;
        String e;

        public a(File file, @Nullable CrashType crashType) {
            this.b = -1L;
            this.c = -1L;
            this.a = file;
            this.d = crashType;
            this.e = file.getName();
        }

        public a(File file, long j, @Nullable CrashType crashType) {
            this.c = -1L;
            this.a = file;
            this.b = j;
            this.d = crashType;
            this.e = file.getName();
        }
    }

    public final void a(boolean z) throws Throwable {
        if (!Npth.isStopUpload() && z) {
            if (this.f == null) {
                this.f = new C0092b("old_uuid");
                HashMap<String, C0092b> map = new HashMap<>();
                this.g = map;
                a(map);
                a(this.g, this.f);
                com.apm.insight.l.f.a(com.apm.insight.l.j.b(this.a));
                b(this.g);
                b(this.f, true, null);
                a(this.f, true, null);
                this.f = null;
                if (this.g.isEmpty()) {
                    e();
                } else {
                    f();
                }
            }
            g();
            com.apm.insight.a.c();
        }
    }

    private void b(C0092b c0092b, boolean z, @Nullable com.apm.insight.runtime.f fVar) {
        boolean z2;
        JSONObject jSONObjectA;
        if (c0092b.c.size() <= 1 && c0092b.c.isEmpty()) {
            c0092b.e = c0092b.d;
            return;
        }
        boolean zB = com.apm.insight.l.k.b(this.a);
        c0092b.e = c0092b.d;
        com.apm.insight.nativecrash.a aVar = new com.apm.insight.nativecrash.a(this.a);
        for (a aVar2 : c0092b.c) {
            File file = aVar2.a;
            try {
                aVar.a(file);
                jSONObjectA = a(aVar);
            } catch (Throwable th) {
                th = th;
                z2 = zB;
            }
            if (jSONObjectA != null && jSONObjectA.length() != 0) {
                if (jSONObjectA.length() != 0) {
                    if (!z) {
                        long jOptLong = jSONObjectA.optLong("crash_time");
                        try {
                            a aVar3 = c0092b.e;
                            if (aVar3 == null) {
                                c0092b.e = aVar2;
                                c0092b.f = true;
                                if (fVar == null || fVar.a("default")) {
                                    z2 = zB;
                                } else {
                                    aVar.i();
                                }
                            } else {
                                z2 = zB;
                                try {
                                    if (!c0092b.f && jOptLong < aVar3.b) {
                                        c0092b.e = aVar2;
                                        if (fVar != null && !fVar.a("default")) {
                                            aVar.i();
                                            zB = z2;
                                        } else {
                                            a(file);
                                            c0092b.f = true;
                                        }
                                    } else {
                                        com.apm.insight.entity.a.a(jSONObjectA, "filters", TTVideoEngineInterface.PLAY_API_KEY_APPID, String.valueOf(jSONObjectA.optJSONObject(on.mm).opt(TTVideoEngineInterface.PLAY_API_KEY_APPID)));
                                        jSONObjectA.optJSONObject(on.mm).put(TTVideoEngineInterface.PLAY_API_KEY_APPID, 2010);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    com.apm.insight.c.a();
                                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                    com.apm.insight.l.f.a(file);
                                    zB = z2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z2 = zB;
                        }
                    } else {
                        z2 = zB;
                        if (fVar != null && !fVar.a("default")) {
                            aVar.i();
                        }
                    }
                    com.apm.insight.entity.a.a(jSONObjectA, "filters", "start_uuid", c0092b.a);
                    com.apm.insight.entity.a.a(jSONObjectA, "filters", "crash_thread_name", jSONObjectA.optString("crash_thread_name", "unknown"));
                    if (z2) {
                        try {
                            c.a aVar4 = new c.a(jSONObjectA, CrashType.NATIVE);
                            com.apm.insight.entity.b.a(jSONObjectA, com.apm.insight.entity.b.a(aVar4.c(), aVar4.a(), o.a().b(aVar4.b() == -1 ? System.currentTimeMillis() : aVar4.b())), new b.a() { // from class: com.apm.insight.k.b.4
                                private /* synthetic */ File a;
                                private /* synthetic */ C0092b b;

                                public AnonymousClass4(File file2, C0092b c0092b2) {
                                    file = file2;
                                    c0092b = c0092b2;
                                }

                                @Override // com.apm.insight.entity.b.a
                                public final void a(JSONObject jSONObject) {
                                    d.a();
                                    d.a(jSONObject, file, com.apm.insight.l.j.a(b.this.a, c0092b.a));
                                }
                            });
                            if (!aVar.i()) {
                                aVar.f();
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                            com.apm.insight.l.f.a(file2);
                            zB = z2;
                        }
                    }
                    c.a(CrashType.NATIVE, jSONObjectA);
                } else {
                    z2 = zB;
                }
                zB = z2;
            } else {
                z2 = zB;
                aVar.i();
                zB = z2;
            }
        }
    }

    private void a(HashMap<String, C0092b> map) {
        File[] fileArrListFiles = com.apm.insight.l.j.f(this.a).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i = 0; i < fileArrListFiles.length && i < 5; i++) {
            File file = fileArrListFiles[i];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    C0092b c0092b = map.get(name);
                    if (c0092b == null) {
                        c0092b = new C0092b(name);
                        map.put(name, c0092b);
                    }
                    JSONArray jSONArrayA = com.apm.insight.nativecrash.b.a(com.apm.insight.l.j.l(file), com.apm.insight.l.j.m(file));
                    int length = jSONArrayA.length();
                    c0092b.g = length;
                    if (length > 0) {
                        try {
                            com.apm.insight.l.f.a(com.apm.insight.l.j.n(file), jSONArrayA);
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00d2 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:92:0x0024, B:94:0x0032, B:97:0x003a, B:100:0x0042, B:103:0x0052, B:105:0x0058, B:106:0x005d, B:108:0x0069, B:110:0x0074, B:114:0x008e, B:131:0x00ca, B:133:0x00d2, B:134:0x00da, B:136:0x00e5, B:144:0x00fd, B:139:0x00ef, B:141:0x00f3, B:143:0x00fb, B:121:0x00a8, B:123:0x00b0, B:124:0x00b3, B:126:0x00bb, B:127:0x00be, B:129:0x00c6, B:145:0x0103, B:146:0x0120, B:112:0x0080), top: B:153:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e5 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:92:0x0024, B:94:0x0032, B:97:0x003a, B:100:0x0042, B:103:0x0052, B:105:0x0058, B:106:0x005d, B:108:0x0069, B:110:0x0074, B:114:0x008e, B:131:0x00ca, B:133:0x00d2, B:134:0x00da, B:136:0x00e5, B:144:0x00fd, B:139:0x00ef, B:141:0x00f3, B:143:0x00fb, B:121:0x00a8, B:123:0x00b0, B:124:0x00b3, B:126:0x00bb, B:127:0x00be, B:129:0x00c6, B:145:0x0103, B:146:0x0120, B:112:0x0080), top: B:153:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00ed A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.util.HashMap<java.lang.String, com.apm.insight.k.b.C0092b> r18, com.apm.insight.k.b.C0092b r19) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.b.a(java.util.HashMap, com.apm.insight.k.b$b):void");
    }

    private static JSONObject a(com.apm.insight.nativecrash.a aVar) {
        JSONObject jSONObjectB = aVar.b();
        if (jSONObjectB != null && jSONObjectB.length() != 0) {
            return jSONObjectB;
        }
        if (com.apm.insight.e.d()) {
            aVar.j();
        }
        if (!aVar.a()) {
            aVar.i();
            return null;
        }
        if (!aVar.d()) {
            aVar.i();
            return null;
        }
        if (aVar.e()) {
            aVar.i();
            return null;
        }
        aVar.c();
        return aVar.h();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:217|158|159|(1:161)(1:163)|164|(18:166|209|167|(1:169)|211|175|176|205|177|190|191|213|192|(1:194)|195|198|189|233)(1:172)|173|(5:211|175|176|205|177)(4:184|(0)(1:188)|189|233)|190|191|213|192|(0)|195|198|189|233) */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0167, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0155 A[Catch: all -> 0x0167, TryCatch #4 {all -> 0x0167, blocks: (B:192:0x0149, B:194:0x0155, B:198:0x0169), top: B:213:0x0149 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.apm.insight.k.b.C0092b r19, boolean r20, @androidx.annotation.Nullable com.apm.insight.runtime.f r21) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.b.a(com.apm.insight.k.b$b, boolean, com.apm.insight.runtime.f):void");
    }

    private static boolean a(File file) {
        String[] list = file.list();
        if (list == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.endsWith("")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x00ae A[Catch: all -> 0x01e4, TRY_ENTER, TryCatch #3 {all -> 0x01e4, blocks: (B:146:0x0074, B:154:0x0092, B:157:0x009f, B:162:0x00b5, B:161:0x00ae), top: B:211:0x0074 }] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.apm.insight.f.b a(java.io.File r24, com.apm.insight.CrashType r25, java.lang.String r26, long r27, long r29) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.b.a(java.io.File, com.apm.insight.CrashType, java.lang.String, long, long):com.apm.insight.f.b");
    }
}
