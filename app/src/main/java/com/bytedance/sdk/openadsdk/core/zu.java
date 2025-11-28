package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class zu {
    public static volatile boolean fxn = false;
    public static long rb;

    /* renamed from: sg */
    private static volatile HandlerThread f20179sg;
    public static AtomicBoolean kg = new AtomicBoolean(false);
    public static long gff = 0;
    private static volatile int bh = 0;
    public static float hm = 1.0f;
    private static volatile Handler tw = null;

    /* renamed from: com.bytedance.sdk.openadsdk.core.zu$1 */
    public static class AnonymousClass1 extends HandlerThread {
        boolean fxn = false;

        public AnonymousClass1(String str, int i) {
            super(str, i);
            this.fxn = false;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            if (this.fxn) {
                return;
            }
            this.fxn = true;
            super.start();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.zu$2 */
    public static class AnonymousClass2 extends com.bytedance.sdk.component.tw.tw {
        public AnonymousClass2(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            String strGff = com.bytedance.sdk.openadsdk.core.settings.rlu.gff(rmu.fxn());
            if (TextUtils.equals(strGff, com.bytedance.sdk.openadsdk.core.settings.rlu.hm)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.settings.rlu.jt().fxn(6, true);
            com.bytedance.sdk.openadsdk.core.settings.rlu.hm = strGff;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.zu$3 */
    public static class AnonymousClass3 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            String strGff = com.bytedance.sdk.openadsdk.core.settings.rlu.gff(rmu.fxn());
            if (TextUtils.equals(strGff, com.bytedance.sdk.openadsdk.core.settings.rlu.hm)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.settings.rlu.jt().fxn(6, true);
            com.bytedance.sdk.openadsdk.core.settings.rlu.hm = strGff;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.zu$4 */
    public static class AnonymousClass4 implements Runnable {

        /* renamed from: com.bytedance.sdk.openadsdk.core.zu$4$1 */
        public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("init");
                return fxnVar;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.zu.4.1
                    public AnonymousClass1() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("init");
                        return fxnVar;
                    }
                });
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff("InitHelper", th.getMessage());
            }
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new HandlerThread("csj_init_handle", 10) { // from class: com.bytedance.sdk.openadsdk.core.zu.1
            boolean fxn = false;

            public AnonymousClass1(String str, int i) {
                super(str, i);
                this.fxn = false;
            }

            @Override // java.lang.Thread
            public synchronized void start() {
                if (this.fxn) {
                    return;
                }
                this.fxn = true;
                super.start();
            }
        };
        f20179sg = anonymousClass1;
        anonymousClass1.start();
        com.bytedance.sdk.component.utils.tw.fxn(f20179sg);
        rb = System.currentTimeMillis();
    }

    public static void bh() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - gff <= 10000) {
            return;
        }
        gff = jElapsedRealtime;
        com.bytedance.sdk.openadsdk.utils.yws.fxn((com.bytedance.sdk.component.tw.tw) new com.bytedance.sdk.component.tw.tw("onSharedPreferenceChanged") { // from class: com.bytedance.sdk.openadsdk.core.zu.2
            public AnonymousClass2(String str) {
                super(str);
            }

            @Override // java.lang.Runnable
            public void run() {
                String strGff = com.bytedance.sdk.openadsdk.core.settings.rlu.gff(rmu.fxn());
                if (TextUtils.equals(strGff, com.bytedance.sdk.openadsdk.core.settings.rlu.hm)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.settings.rlu.jt().fxn(6, true);
                com.bytedance.sdk.openadsdk.core.settings.rlu.hm = strGff;
            }
        });
    }

    public static void fxn(long j) {
        rb = j;
    }

    public static Handler gff() {
        return new Handler(Looper.getMainLooper());
    }

    public static int hm() {
        return bh;
    }

    public static Handler kg() {
        if (f20179sg == null || !f20179sg.isAlive()) {
            synchronized (zu.class) {
                try {
                    if (f20179sg == null || !f20179sg.isAlive()) {
                        f20179sg = com.bytedance.sdk.component.utils.tw.fxn("csj_init_handle", -1);
                        tw = new Handler(f20179sg.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (tw == null) {
            synchronized (zu.class) {
                try {
                    if (tw == null) {
                        tw = new Handler(f20179sg.getLooper());
                    }
                } finally {
                }
            }
        }
        return tw;
    }

    public static boolean rb() {
        return hm() == 1;
    }

    public static void sg() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - gff <= 10000) {
            return;
        }
        synchronized (zu.class) {
            try {
                if (jElapsedRealtime - gff <= 10000) {
                    return;
                }
                gff = jElapsedRealtime;
                com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.zu.3
                    @Override // java.lang.Runnable
                    public void run() {
                        String strGff = com.bytedance.sdk.openadsdk.core.settings.rlu.gff(rmu.fxn());
                        if (TextUtils.equals(strGff, com.bytedance.sdk.openadsdk.core.settings.rlu.hm)) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.settings.rlu.jt().fxn(6, true);
                        com.bytedance.sdk.openadsdk.core.settings.rlu.hm = strGff;
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void tw() {
        kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.zu.4

            /* renamed from: com.bytedance.sdk.openadsdk.core.zu$4$1 */
            public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("init");
                    return fxnVar;
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.zu.4.1
                        public AnonymousClass1() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar.kg("init");
                            return fxnVar;
                        }
                    });
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.dx.gff("InitHelper", th.getMessage());
                }
            }
        });
    }

    public static long fxn() {
        return rb;
    }

    public static void fxn(int i) {
        bh = i;
    }

    public static void fxn(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if ("mediation".equals(jSONObject.optString("name", ""))) {
                    jq.kg().kg(jSONObject.optString("value", ""));
                    return;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("InitHelper", th.getMessage());
        }
    }
}
