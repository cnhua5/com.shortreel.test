package com.bytedance.sdk.openadsdk.jq;

import android.content.Context;
import com.bytedance.sdk.component.kg.fxn.bh;
import com.bytedance.sdk.component.kg.fxn.dgx;
import com.bytedance.sdk.component.kg.fxn.mvp;
import com.bytedance.sdk.component.kg.fxn.zu;
import com.bytedance.sdk.component.rb.ckl;
import com.bytedance.sdk.component.rb.dx;
import com.bytedance.sdk.component.rb.gff.rb;
import com.bytedance.sdk.component.rb.hm.gff.rb;
import com.bytedance.sdk.component.rb.ums;
import com.bytedance.sdk.component.utils.hie;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.je;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.ij;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.ss.ttm.utils.AVLogger;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public class hm {

    public static final class fxn {
        private static final ckl kg = fxn(rmu.fxn());
        public static boolean fxn = true;
        private static int gff = 10;
        private static int hm = 15;
        private static int rb = 30;

        /* renamed from: com.bytedance.sdk.openadsdk.jq.hm$fxn$1 */
        public static class AnonymousClass1 implements ums {
            @Override // com.bytedance.sdk.component.rb.ums
            public void fxn(int i, String str) {
                com.bytedance.sdk.openadsdk.ckl.gff.fxn(str, true);
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.jq.hm$fxn$2 */
        public static class AnonymousClass2 implements dx {
            @Override // com.bytedance.sdk.component.rb.dx
            public ExecutorService fxn() {
                return yws.kg();
            }

            @Override // com.bytedance.sdk.component.rb.dx
            public ExecutorService kg() {
                return yws.gff();
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.jq.hm$fxn$3 */
        public static class AnonymousClass3 implements ums {
            @Override // com.bytedance.sdk.component.rb.ums
            public void fxn(int i, String str) {
                com.bytedance.sdk.openadsdk.ckl.gff.fxn(str, false);
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.jq.hm$fxn$4 */
        public static class AnonymousClass4 implements dx {
            @Override // com.bytedance.sdk.component.rb.dx
            public ExecutorService fxn() {
                return yws.kg();
            }

            @Override // com.bytedance.sdk.component.rb.dx
            public ExecutorService kg() {
                return null;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.jq.hm$fxn$fxn */
        public static class C0220fxn implements com.bytedance.sdk.component.rb.hm {
            private C0220fxn() {
            }

            @Override // com.bytedance.sdk.component.rb.hm
            /* renamed from: kg */
            public com.bytedance.sdk.component.rb.kg.gff fxn(com.bytedance.sdk.component.rb.rb rbVar) throws IOException {
                dgx dgxVarBh = com.bytedance.sdk.openadsdk.je.kg.kg().gff().bh();
                mvp mvpVarKg = new mvp.fxn().kg(rbVar.fxn()).fxn().kg();
                zu zuVarKg = null;
                com.bytedance.sdk.component.rb.kg.hm hmVar = rbVar.gff() ? new com.bytedance.sdk.component.rb.kg.hm() : null;
                if (hmVar != null) {
                    hmVar.fxn(System.currentTimeMillis());
                }
                try {
                    zuVarKg = dgxVarBh.fxn(mvpVarKg).kg();
                    if (hmVar != null) {
                        hmVar.kg(System.currentTimeMillis());
                    }
                    return new com.bytedance.sdk.component.rb.kg.gff(zuVarKg.gff(), zuVarKg.bh().hm(), "", fxn(rbVar, zuVarKg));
                } catch (Throwable th) {
                    try {
                        return fxn(hmVar, th);
                    } finally {
                        hie.fxn(zuVarKg);
                    }
                }
            }

            public /* synthetic */ C0220fxn(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Map<String, String> fxn(com.bytedance.sdk.component.rb.rb rbVar, zu zuVar) {
                if (!rbVar.kg()) {
                    return null;
                }
                bh bhVarSg = zuVar.sg();
                HashMap map = new HashMap();
                int iFxn = bhVarSg.fxn();
                for (int i = 0; i < iFxn; i++) {
                    String strFxn = bhVarSg.fxn(i);
                    String strKg = bhVarSg.kg(i);
                    if (strFxn != null) {
                        map.put(strFxn, strKg);
                    }
                }
                return map;
            }

            private com.bytedance.sdk.component.rb.kg.gff fxn(com.bytedance.sdk.component.rb.kg.hm hmVar, Throwable th) {
                th.getMessage();
                if (hmVar != null) {
                    hmVar.gff(System.currentTimeMillis());
                }
                com.bytedance.sdk.component.rb.kg.gff gffVar = new com.bytedance.sdk.component.rb.kg.gff(98765, th, "net failed");
                gffVar.fxn(hmVar);
                return gffVar;
            }
        }

        public static com.bytedance.sdk.component.rb.hie kg(String str) {
            return fxn(kg.fxn(str).rb(wc.rb(rmu.fxn())).hm(wc.gff(rmu.fxn())));
        }

        public static void fxn() {
            fxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("image_config", "use_new_img", 1) == 1;
            gff = com.bytedance.sdk.openadsdk.ums.fxn.fxn("image_config", "bitmap_cache_count", 10);
            hm = com.bytedance.sdk.openadsdk.ums.fxn.fxn("image_config", "data_cache_count", 15);
            rb = com.bytedance.sdk.openadsdk.ums.fxn.fxn("image_config", "disk_cache_count", 30);
        }

        public static com.bytedance.sdk.component.rb.hie kg(je jeVar) {
            return fxn(kg.fxn(jeVar.fxn()).fxn(jeVar.kg()).kg(jeVar.gff()).rb(wc.rb(rmu.fxn())).hm(wc.gff(rmu.fxn())).fxn(jeVar.sg()));
        }

        private static ckl fxn(Context context) {
            fxn();
            if (fxn) {
                return com.bytedance.sdk.component.rb.hm.gff.kg.fxn(context, new rb.fxn().fxn(new com.bytedance.sdk.component.rb.hm.gff.fxn.kg(0, gff, hm, rb, new File(CacheDirFactory.getImageCacheDir("image_p")))).fxn(com.bytedance.sdk.openadsdk.multipro.kg.gff()).fxn(new dx() { // from class: com.bytedance.sdk.openadsdk.jq.hm.fxn.2
                    @Override // com.bytedance.sdk.component.rb.dx
                    public ExecutorService fxn() {
                        return yws.kg();
                    }

                    @Override // com.bytedance.sdk.component.rb.dx
                    public ExecutorService kg() {
                        return yws.gff();
                    }
                }).fxn(new ums() { // from class: com.bytedance.sdk.openadsdk.jq.hm.fxn.1
                    @Override // com.bytedance.sdk.component.rb.ums
                    public void fxn(int i, String str) {
                        com.bytedance.sdk.openadsdk.ckl.gff.fxn(str, true);
                    }
                }).fxn(new C0220fxn()).fxn());
            }
            return com.bytedance.sdk.component.rb.gff.kg.fxn(context, new rb.fxn().fxn(new com.bytedance.sdk.component.rb.gff.fxn.fxn(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, AVLogger.LEVEL_LOG_FATAL), 10485760), 41943040L, new File(CacheDirFactory.getImageCacheDir("image")))).fxn(com.bytedance.sdk.openadsdk.multipro.kg.gff()).fxn(new dx() { // from class: com.bytedance.sdk.openadsdk.jq.hm.fxn.4
                @Override // com.bytedance.sdk.component.rb.dx
                public ExecutorService fxn() {
                    return yws.kg();
                }

                @Override // com.bytedance.sdk.component.rb.dx
                public ExecutorService kg() {
                    return null;
                }
            }).fxn(new ums() { // from class: com.bytedance.sdk.openadsdk.jq.hm.fxn.3
                @Override // com.bytedance.sdk.component.rb.ums
                public void fxn(int i, String str) {
                    com.bytedance.sdk.openadsdk.ckl.gff.fxn(str, false);
                }
            }).fxn(new C0220fxn()).fxn());
        }

        public static InputStream kg(String str, String str2) {
            return kg.fxn(str, str2);
        }

        public static boolean kg(String str, String str2, String str3) {
            return kg.fxn(str, str2, str3);
        }

        private static com.bytedance.sdk.component.rb.hie fxn(com.bytedance.sdk.component.rb.hie hieVar) {
            return ij.fxn() ? hieVar.fxn(new rb()) : hieVar;
        }
    }

    public static com.bytedance.sdk.component.rb.hie fxn(String str) {
        return fxn.kg(str);
    }

    public static boolean kg() {
        return fxn.fxn;
    }

    public static com.bytedance.sdk.component.rb.hie fxn(je jeVar) {
        return fxn.kg(jeVar);
    }

    public static InputStream fxn(String str, String str2) {
        return fxn.kg(str, str2);
    }

    public static boolean fxn(String str, String str2, String str3) {
        return fxn.kg(str, str2, str3);
    }

    public static ckl fxn() {
        return fxn.kg;
    }
}
