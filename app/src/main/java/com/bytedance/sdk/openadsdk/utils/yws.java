package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.tw.gff.bh;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class yws {
    private static volatile com.bytedance.sdk.component.tw.gff.bh bh;
    private static volatile com.bytedance.sdk.component.tw.gff.bh dgx;
    private static volatile ThreadPoolExecutor fxn;
    private static volatile com.bytedance.sdk.component.tw.gff.bh gff;
    private static volatile com.bytedance.sdk.component.tw.gff.bh hie;
    private static volatile com.bytedance.sdk.component.tw.gff.bh hm;
    private static volatile com.bytedance.sdk.component.tw.gff.bh jq;
    private static volatile boolean kg;
    private static volatile com.bytedance.sdk.component.tw.gff.bh rb;

    /* renamed from: sg */
    private static volatile com.bytedance.sdk.component.tw.gff.bh f20216sg;
    private static volatile com.bytedance.sdk.component.tw.gff.bh tw;

    /* renamed from: com.bytedance.sdk.openadsdk.utils.yws$1 */
    public static class AnonymousClass1 implements com.bytedance.sdk.component.tw.gff.fxn {
        @Override // com.bytedance.sdk.component.tw.gff.fxn
        public void fxn(com.bytedance.sdk.component.tw.gff.bh bhVar, com.bytedance.sdk.component.tw.gff.kg kgVar) {
            kgVar.kg();
            new RuntimeException();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.yws$2 */
    public static class AnonymousClass2 extends com.bytedance.sdk.component.tw.gff.kg {
        final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, com.bytedance.sdk.component.tw.tw twVar) {
            super(str);
            twVar = twVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            twVar.run();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.yws$3 */
    public static class AnonymousClass3 extends com.bytedance.sdk.component.tw.gff.kg {
        final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, com.bytedance.sdk.component.tw.tw twVar) {
            super(str);
            twVar = twVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            twVar.run();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.yws$4 */
    public static class AnonymousClass4 extends com.bytedance.sdk.component.tw.gff.kg {
        final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str, com.bytedance.sdk.component.tw.tw twVar) {
            super(str);
            twVar = twVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            twVar.run();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.yws$5 */
    public static class AnonymousClass5 extends com.bytedance.sdk.component.tw.gff.kg {
        final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(String str, com.bytedance.sdk.component.tw.tw twVar) {
            super(str);
            twVar = twVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            twVar.run();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.yws$6 */
    public static class AnonymousClass6 extends com.bytedance.sdk.component.tw.gff.kg {
        final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(String str, com.bytedance.sdk.component.tw.tw twVar) {
            super(str);
            twVar = twVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            twVar.run();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.yws$7 */
    public static class AnonymousClass7 extends com.bytedance.sdk.component.tw.gff.kg {
        final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(String str, com.bytedance.sdk.component.tw.tw twVar) {
            super(str);
            twVar = twVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            twVar.run();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.yws$8 */
    public static class AnonymousClass8 extends com.bytedance.sdk.component.tw.gff.kg {
        final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(String str, com.bytedance.sdk.component.tw.tw twVar) {
            super(str);
            twVar = twVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            twVar.run();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.yws$9 */
    public static class AnonymousClass9 extends com.bytedance.sdk.component.tw.gff.kg {
        final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(String str, Runnable runnable, com.bytedance.sdk.component.tw.tw twVar) {
            super(str, runnable);
            twVar = twVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            twVar.run();
        }
    }

    static {
        com.bytedance.sdk.component.tw.gff.gff.fxn(new com.bytedance.sdk.component.tw.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.utils.yws.1
            @Override // com.bytedance.sdk.component.tw.gff.fxn
            public void fxn(com.bytedance.sdk.component.tw.gff.bh bhVar, com.bytedance.sdk.component.tw.gff.kg kgVar) {
                kgVar.kg();
                new RuntimeException();
            }
        });
        fxn = null;
        kg = false;
    }

    public static boolean bh() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    private static com.bytedance.sdk.component.tw.gff.bh ckl() {
        com.bytedance.sdk.component.tw.gff.bh bhVar;
        com.bytedance.sdk.component.tw.gff.bh bhVar2 = hm;
        if (!fxn(bhVar2)) {
            return bhVar2;
        }
        synchronized (yws.class) {
            try {
                if (fxn(hm)) {
                    try {
                        hm = fxn("log", hm);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                bhVar = hm;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bhVar;
    }

    public static com.bytedance.sdk.component.tw.gff.bh dgx() {
        com.bytedance.sdk.component.tw.gff.bh bhVar;
        com.bytedance.sdk.component.tw.gff.bh bhVar2 = hie;
        if (!fxn(bhVar2)) {
            return bhVar2;
        }
        synchronized (yws.class) {
            try {
                if (fxn(hie)) {
                    try {
                        hie = fxn("net", hie);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                bhVar = hie;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bhVar;
    }

    public static ScheduledExecutorService fxn() {
        return com.bytedance.sdk.component.tw.bh.bh();
    }

    public static ExecutorService gff() {
        return mvp() ? ud() : com.bytedance.sdk.component.tw.bh.gff();
    }

    public static com.bytedance.sdk.component.tw.gff.bh hie() {
        com.bytedance.sdk.component.tw.gff.bh bhVar;
        com.bytedance.sdk.component.tw.gff.bh bhVar2 = jq;
        if (!fxn(bhVar2)) {
            return bhVar2;
        }
        synchronized (yws.class) {
            try {
                if (fxn(jq)) {
                    try {
                        jq = fxn("express", jq);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                bhVar = jq;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bhVar;
    }

    public static ExecutorService hm() {
        return mvp() ? ckl() : com.bytedance.sdk.component.tw.bh.hm();
    }

    private static com.bytedance.sdk.component.tw.gff.bh je() {
        com.bytedance.sdk.component.tw.gff.bh bhVar;
        com.bytedance.sdk.component.tw.gff.bh bhVar2 = f20216sg;
        if (!fxn(bhVar2)) {
            return bhVar2;
        }
        synchronized (yws.class) {
            try {
                if (fxn(f20216sg)) {
                    try {
                        f20216sg = fxn("io", f20216sg);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                bhVar = f20216sg;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bhVar;
    }

    public static com.bytedance.sdk.component.tw.gff.bh jq() {
        com.bytedance.sdk.component.tw.gff.bh bhVar;
        com.bytedance.sdk.component.tw.gff.bh bhVar2 = bh;
        if (!fxn(bhVar2)) {
            return bhVar2;
        }
        synchronized (yws.class) {
            try {
                if (fxn(bh)) {
                    try {
                        bh = fxn("cache", bh);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                bhVar = bh;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bhVar;
    }

    public static ExecutorService kg() {
        return mvp() ? rmu() : com.bytedance.sdk.component.tw.bh.hie();
    }

    public static boolean mvp() {
        if (com.bytedance.sdk.openadsdk.core.settings.rlu.qx()) {
            return com.bytedance.sdk.openadsdk.core.settings.rlu.jt().ncz();
        }
        return true;
    }

    public static ExecutorService rb() {
        return mvp() ? jq() : com.bytedance.sdk.component.tw.bh.kg();
    }

    private static ThreadPoolExecutor rlu() {
        int iVts;
        if (fxn == null) {
            synchronized (yws.class) {
                try {
                    if (fxn == null) {
                        if (com.bytedance.sdk.openadsdk.core.settings.rlu.qx()) {
                            iVts = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().vts();
                            kg = true;
                        } else {
                            iVts = 4;
                        }
                        fxn = new ThreadPoolExecutor(iVts, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    private static com.bytedance.sdk.component.tw.gff.bh rmu() {
        com.bytedance.sdk.component.tw.gff.bh bhVar;
        com.bytedance.sdk.component.tw.gff.bh bhVar2 = tw;
        if (!fxn(bhVar2)) {
            return bhVar2;
        }
        synchronized (yws.class) {
            try {
                if (fxn(tw)) {
                    try {
                        tw = fxn("image", tw);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                bhVar = tw;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bhVar;
    }

    public static boolean sg() {
        String str = mvp() ? "pag_log" : "csj_log";
        String name = Thread.currentThread().getName();
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        return name.startsWith(str);
    }

    public static ExecutorService tw() {
        return mvp() ? je() : com.bytedance.sdk.component.tw.bh.gff();
    }

    private static com.bytedance.sdk.component.tw.gff.bh ud() {
        com.bytedance.sdk.component.tw.gff.bh bhVar;
        com.bytedance.sdk.component.tw.gff.bh bhVar2 = dgx;
        if (!fxn(bhVar2)) {
            return bhVar2;
        }
        synchronized (yws.class) {
            try {
                if (fxn(dgx)) {
                    try {
                        dgx = fxn("imgdisk", dgx);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                bhVar = dgx;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bhVar;
    }

    private static com.bytedance.sdk.component.tw.gff.bh xdg() {
        com.bytedance.sdk.component.tw.gff.bh bhVar;
        com.bytedance.sdk.component.tw.gff.bh bhVar2 = rb;
        if (!fxn(bhVar2)) {
            return bhVar2;
        }
        synchronized (yws.class) {
            try {
                if (fxn(rb)) {
                    try {
                        rb = fxn("aidl", rb);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                bhVar = rb;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bhVar;
    }

    private static ThreadPoolExecutor zu() {
        com.bytedance.sdk.component.tw.gff.bh bhVar;
        com.bytedance.sdk.component.tw.gff.bh bhVar2 = gff;
        if (!fxn(bhVar2)) {
            return bhVar2;
        }
        synchronized (yws.class) {
            try {
                if (fxn(gff)) {
                    try {
                        gff = fxn("ad", gff);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                bhVar = gff;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bhVar;
    }

    public static void fxn(Runnable runnable) {
        if (runnable == null || rz.fxn) {
            return;
        }
        if (bh()) {
            runnable.run();
        } else {
            com.bytedance.sdk.openadsdk.core.zu.gff().post(runnable);
        }
    }

    public static void gff(com.bytedance.sdk.component.tw.tw twVar) {
        if (twVar == null || rz.fxn) {
            return;
        }
        if (mvp()) {
            ckl().execute(new com.bytedance.sdk.component.tw.gff.kg(twVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.yws.5
                final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(String str, com.bytedance.sdk.component.tw.tw twVar2) {
                    super(str);
                    twVar = twVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    twVar.run();
                }
            });
        } else {
            com.bytedance.sdk.component.tw.bh.gff(twVar2);
        }
    }

    public static void hm(com.bytedance.sdk.component.tw.tw twVar) {
        if (twVar == null || rz.fxn) {
            return;
        }
        if (mvp()) {
            zu().execute(new com.bytedance.sdk.component.tw.gff.kg(twVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.yws.7
                final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(String str, com.bytedance.sdk.component.tw.tw twVar2) {
                    super(str);
                    twVar = twVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    twVar.run();
                }
            });
        } else {
            com.bytedance.sdk.component.tw.bh.rb(twVar2);
        }
    }

    public static void kg(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.zu.gff().removeCallbacks(runnable);
    }

    public static void rb(com.bytedance.sdk.component.tw.tw twVar) {
        if (rz.fxn) {
            return;
        }
        if (mvp()) {
            zu().execute(new com.bytedance.sdk.component.tw.gff.kg(twVar.getName(), twVar) { // from class: com.bytedance.sdk.openadsdk.utils.yws.9
                final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass9(String str, com.bytedance.sdk.component.tw.tw twVar2, com.bytedance.sdk.component.tw.tw twVar22) {
                    super(str, twVar22);
                    twVar = twVar22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    twVar.run();
                }
            });
            return;
        }
        ThreadPoolExecutor threadPoolExecutorRlu = rlu();
        threadPoolExecutorRlu.execute(twVar22);
        if (kg || !com.bytedance.sdk.openadsdk.core.settings.rlu.qx()) {
            return;
        }
        kg = true;
        threadPoolExecutorRlu.setCorePoolSize(com.bytedance.sdk.openadsdk.core.settings.rlu.jt().vts());
    }

    public static void kg(com.bytedance.sdk.component.tw.tw twVar) {
        if (rz.fxn) {
            return;
        }
        if (mvp()) {
            je().execute(new com.bytedance.sdk.component.tw.gff.kg(twVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.yws.3
                final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(String str, com.bytedance.sdk.component.tw.tw twVar2) {
                    super(str);
                    twVar = twVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    twVar.run();
                }
            });
        } else {
            com.bytedance.sdk.component.tw.bh.kg(twVar2);
        }
    }

    public static void fxn(com.bytedance.sdk.component.tw.tw twVar) {
        if (rz.fxn) {
            return;
        }
        if (mvp()) {
            jq().execute(new com.bytedance.sdk.component.tw.gff.kg(twVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.yws.2
                final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(String str, com.bytedance.sdk.component.tw.tw twVar2) {
                    super(str);
                    twVar = twVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    twVar.run();
                }
            });
        } else {
            com.bytedance.sdk.component.tw.bh.fxn(twVar2);
        }
    }

    public static void gff(com.bytedance.sdk.component.tw.tw twVar, int i) {
        if (twVar == null || rz.fxn) {
            return;
        }
        if (mvp()) {
            xdg().execute(new com.bytedance.sdk.component.tw.gff.kg(twVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.yws.8
                final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(String str, com.bytedance.sdk.component.tw.tw twVar2) {
                    super(str);
                    twVar = twVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    twVar.run();
                }
            });
        } else {
            com.bytedance.sdk.component.tw.bh.gff(twVar2, i);
        }
    }

    public static void kg(com.bytedance.sdk.component.tw.tw twVar, int i) {
        if (twVar == null || rz.fxn) {
            return;
        }
        if (mvp()) {
            AnonymousClass6 anonymousClass6 = new com.bytedance.sdk.component.tw.gff.kg(twVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.yws.6
                final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(String str, com.bytedance.sdk.component.tw.tw twVar2) {
                    super(str);
                    twVar = twVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    twVar.run();
                }
            };
            anonymousClass6.fxn(i);
            ckl().execute(anonymousClass6);
            return;
        }
        com.bytedance.sdk.component.tw.bh.kg(twVar2, i);
    }

    public static void fxn(com.bytedance.sdk.component.tw.tw twVar, int i) {
        if (twVar == null || rz.fxn) {
            return;
        }
        if (mvp()) {
            AnonymousClass4 anonymousClass4 = new com.bytedance.sdk.component.tw.gff.kg(twVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.yws.4
                final /* synthetic */ com.bytedance.sdk.component.tw.tw fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(String str, com.bytedance.sdk.component.tw.tw twVar2) {
                    super(str);
                    twVar = twVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    twVar.run();
                }
            };
            anonymousClass4.fxn(i);
            je().execute(anonymousClass4);
            return;
        }
        com.bytedance.sdk.component.tw.bh.fxn(twVar2, 5, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.bytedance.sdk.component.tw.gff.bh.fxn kg(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.yws.kg(java.lang.String):com.bytedance.sdk.component.tw.gff.bh$fxn");
    }

    public static void fxn(com.bytedance.sdk.component.tw.gff.kg kgVar) {
        dgx().execute(kgVar);
    }

    private static boolean fxn(com.bytedance.sdk.component.tw.gff.bh bhVar) {
        if (bhVar != null) {
            return !bhVar.fxn() && com.bytedance.sdk.openadsdk.core.settings.rlu.qx();
        }
        return true;
    }

    private static com.bytedance.sdk.component.tw.gff.bh fxn(String str, com.bytedance.sdk.component.tw.gff.bh bhVar) {
        bh.fxn fxnVarFxn = fxn(str);
        if (bhVar == null) {
            return fxnVarFxn.fxn();
        }
        bhVar.fxn(fxnVarFxn);
        return bhVar;
    }

    private static bh.fxn fxn(String str) {
        bh.fxn fxnVarKg = kg(str);
        try {
            if (com.bytedance.sdk.openadsdk.core.settings.rlu.qx()) {
                fxnVarKg.kg(true);
                JSONObject jSONObjectGs = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().gs();
                JSONObject jSONObjectOptJSONObject = jSONObjectGs != null ? jSONObjectGs.optJSONObject(str) : null;
                if (jSONObjectOptJSONObject != null) {
                    fxnVarKg.kg(true);
                    if (jSONObjectOptJSONObject.has("coreSize")) {
                        fxnVarKg.fxn(jSONObjectOptJSONObject.optInt("coreSize"));
                    }
                    if (jSONObjectOptJSONObject.has("maxSize")) {
                        fxnVarKg.kg(jSONObjectOptJSONObject.optInt("maxSize"));
                    }
                    if (jSONObjectOptJSONObject.has("createSize")) {
                        fxnVarKg.gff(jSONObjectOptJSONObject.optInt("createSize"));
                    }
                    if (jSONObjectOptJSONObject.has("keepAlive")) {
                        fxnVarKg.fxn(jSONObjectOptJSONObject.optInt("keepAlive"));
                    }
                    if (jSONObjectOptJSONObject.has("allowCoreTimeOut")) {
                        fxnVarKg.fxn(jSONObjectOptJSONObject.optBoolean("allowCoreTimeOut"));
                    }
                    if (jSONObjectOptJSONObject.has("reportLogThreshold")) {
                        jSONObjectOptJSONObject.optInt("reportLogThreshold");
                    }
                    if (jSONObjectOptJSONObject.has("logTaskCount")) {
                        jSONObjectOptJSONObject.optInt("logTaskCount");
                    }
                }
            }
            return fxnVarKg;
        } catch (Throwable th) {
            th.getMessage();
            return fxnVarKg;
        }
    }
}
