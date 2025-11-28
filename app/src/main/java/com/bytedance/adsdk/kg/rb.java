package com.bytedance.adsdk.kg;

import android.content.Context;
import android.os.Trace;
import com.thinkup.core.common.n.mo;
import java.io.File;

/* loaded from: classes3.dex */
public class rb {
    private static long[] bh = null;
    private static volatile com.bytedance.adsdk.kg.hm.tw dgx = null;
    public static boolean fxn = false;
    private static boolean gff = true;
    private static com.bytedance.adsdk.kg.hm.rb hie = null;
    private static boolean hm = true;
    private static com.bytedance.adsdk.kg.hm.bh jq = null;
    private static boolean kg = false;
    private static volatile com.bytedance.adsdk.kg.hm.sg mvp;
    private static String[] rb;

    /* renamed from: sg */
    private static int f19904sg;
    private static int tw;

    /* renamed from: com.bytedance.adsdk.kg.rb$1 */
    public static class AnonymousClass1 implements com.bytedance.adsdk.kg.hm.rb {
        final /* synthetic */ Context fxn;

        public AnonymousClass1(Context context) {
            context = context;
        }

        @Override // com.bytedance.adsdk.kg.hm.rb
        public File fxn() {
            return new File(context.getCacheDir(), "lottie_network_cache");
        }
    }

    public static void fxn(String str) {
        if (kg) {
            int i = f19904sg;
            if (i == 20) {
                tw++;
                return;
            }
            rb[i] = str;
            bh[i] = System.nanoTime();
            Trace.beginSection(str);
            f19904sg++;
        }
    }

    public static float kg(String str) {
        int i = tw;
        if (i > 0) {
            tw = i - 1;
            return 0.0f;
        }
        if (!kg) {
            return 0.0f;
        }
        int i2 = f19904sg - 1;
        f19904sg = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(rb[i2])) {
            Trace.endSection();
            return (System.nanoTime() - bh[f19904sg]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + rb[f19904sg] + mo.on0);
    }

    public static com.bytedance.adsdk.kg.hm.tw fxn(Context context) {
        com.bytedance.adsdk.kg.hm.tw twVar;
        com.bytedance.adsdk.kg.hm.tw twVar2 = dgx;
        if (twVar2 != null) {
            return twVar2;
        }
        synchronized (com.bytedance.adsdk.kg.hm.tw.class) {
            try {
                twVar = dgx;
                if (twVar == null) {
                    com.bytedance.adsdk.kg.hm.sg sgVarKg = kg(context);
                    com.bytedance.adsdk.kg.hm.bh kgVar = jq;
                    if (kgVar == null) {
                        kgVar = new com.bytedance.adsdk.kg.hm.kg();
                    }
                    twVar = new com.bytedance.adsdk.kg.hm.tw(sgVarKg, kgVar);
                    dgx = twVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return twVar;
    }

    public static com.bytedance.adsdk.kg.hm.sg kg(Context context) {
        com.bytedance.adsdk.kg.hm.sg sgVar;
        if (!gff) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        com.bytedance.adsdk.kg.hm.sg sgVar2 = mvp;
        if (sgVar2 != null) {
            return sgVar2;
        }
        synchronized (com.bytedance.adsdk.kg.hm.sg.class) {
            try {
                sgVar = mvp;
                if (sgVar == null) {
                    com.bytedance.adsdk.kg.hm.rb anonymousClass1 = hie;
                    if (anonymousClass1 == null) {
                        anonymousClass1 = new com.bytedance.adsdk.kg.hm.rb() { // from class: com.bytedance.adsdk.kg.rb.1
                            final /* synthetic */ Context fxn;

                            public AnonymousClass1(Context applicationContext2) {
                                context = applicationContext2;
                            }

                            @Override // com.bytedance.adsdk.kg.hm.rb
                            public File fxn() {
                                return new File(context.getCacheDir(), "lottie_network_cache");
                            }
                        };
                    }
                    sgVar = new com.bytedance.adsdk.kg.hm.sg(anonymousClass1);
                    mvp = sgVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sgVar;
    }

    public static boolean fxn() {
        return hm;
    }
}
