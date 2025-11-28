package com.bytedance.sdk.openadsdk.rmu;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.tw;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.zu;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.thinkup.core.common.o0.o;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gff {
    private static volatile fxn fxn;
    private static volatile HandlerThread gff = tw.fxn("pag__bus_monitor", 0);
    private static volatile Handler hm;
    private static Boolean kg;

    /* renamed from: com.bytedance.sdk.openadsdk.rmu.gff$1 */
    public static class AnonymousClass1 implements kg {

        /* renamed from: com.bytedance.sdk.openadsdk.rmu.gff$1$1 */
        public class C02271 implements com.bytedance.sdk.openadsdk.ckl.kg {
            final /* synthetic */ com.bytedance.sdk.openadsdk.rmu.kg.fxn fxn;

            public C02271(com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar) {
                fxnVar = fxnVar;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("sdk_version", fxnVar.kg());
                    jSONObject.put("scene", fxnVar.gff());
                    jSONObject.put("start_count", fxnVar.hm());
                    jSONObject.put("success_count", fxnVar.rb());
                    jSONObject.put(o.C0542o.o00, fxnVar.bh());
                    jSONObject.put("rit", fxnVar.sg());
                    jSONObject.put(ITTVideoEngineEventSource.KEY_TAG, fxnVar.tw());
                    jSONObject.put("label", fxnVar.jq());
                    jSONObject.put("mediation", fxnVar.dgx());
                    jSONObject.put("is_init", fxnVar.mvp());
                    jSONObject.put("extra", fxnVar.rlu());
                    jSONObject.put("date_device", fxnVar.hie());
                    return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("bus_monitor").kg(jSONObject.toString());
                } catch (Exception e) {
                    dx.fxn("BusMonitorUtils", "onMonitorUpload: ", e);
                    return null;
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.kg
        public Context getContext() {
            return rmu.fxn();
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.kg
        public Handler getHandler() {
            return gff.rb();
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.kg
        public int getOnceLogCount() {
            int iFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("bus_monitor_config", "once_count", 10);
            if (iFxn > 100 || iFxn < 5) {
                return 10;
            }
            return iFxn;
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.kg
        public int getOnceLogInterval() {
            int iFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("bus_monitor_config", "once_interval", 10000);
            if (iFxn < 10000) {
                return 10000;
            }
            return iFxn;
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.kg
        public HandlerThread getSafeHandlerThread(String str, int i) {
            return tw.fxn(str, i);
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.kg
        public int getUploadIntervalTime() {
            int iFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("bus_monitor_config", "interval", 86400000);
            if (iFxn < 3600000) {
                return 86400000;
            }
            return iFxn;
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.kg
        public boolean isMonitorOpen() {
            if (gff.kg != null) {
                return gff.kg.booleanValue();
            }
            Boolean unused = gff.kg = Boolean.valueOf(com.bytedance.sdk.openadsdk.ums.fxn.fxn("bus_monitor_config", "enable", 1) == 1);
            return gff.kg.booleanValue();
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.kg
        public void onMonitorUpload(List<com.bytedance.sdk.openadsdk.rmu.kg.fxn> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            for (com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar : list) {
                com.bytedance.sdk.openadsdk.ckl.gff.fxn();
                com.bytedance.sdk.openadsdk.ckl.gff.fxn("bus_monitor", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.rmu.gff.1.1
                    final /* synthetic */ com.bytedance.sdk.openadsdk.rmu.kg.fxn fxn;

                    public C02271(com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2) {
                        fxnVar = fxnVar2;
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.kg
                    public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("sdk_version", fxnVar.kg());
                            jSONObject.put("scene", fxnVar.gff());
                            jSONObject.put("start_count", fxnVar.hm());
                            jSONObject.put("success_count", fxnVar.rb());
                            jSONObject.put(o.C0542o.o00, fxnVar.bh());
                            jSONObject.put("rit", fxnVar.sg());
                            jSONObject.put(ITTVideoEngineEventSource.KEY_TAG, fxnVar.tw());
                            jSONObject.put("label", fxnVar.jq());
                            jSONObject.put("mediation", fxnVar.dgx());
                            jSONObject.put("is_init", fxnVar.mvp());
                            jSONObject.put("extra", fxnVar.rlu());
                            jSONObject.put("date_device", fxnVar.hie());
                            return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("bus_monitor").kg(jSONObject.toString());
                        } catch (Exception e) {
                            dx.fxn("BusMonitorUtils", "onMonitorUpload: ", e);
                            return null;
                        }
                    }
                });
            }
        }
    }

    public static void kg(hm hmVar) {
        fxn().fxn(new rb(hmVar, 0, 1, 0));
    }

    public static Handler rb() {
        if (gff == null || !gff.isAlive()) {
            synchronized (zu.class) {
                try {
                    if (gff == null || !gff.isAlive()) {
                        gff = tw.fxn("csj_init_handle", -1);
                        hm = new Handler(gff.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (hm == null) {
            synchronized (zu.class) {
                try {
                    if (hm == null) {
                        hm = new Handler(gff.getLooper());
                    }
                } finally {
                }
            }
        }
        return hm;
    }

    public static fxn fxn() {
        if (fxn == null) {
            synchronized (gff.class) {
                try {
                    if (fxn == null) {
                        fxn = fxn.fxn(new kg() { // from class: com.bytedance.sdk.openadsdk.rmu.gff.1

                            /* renamed from: com.bytedance.sdk.openadsdk.rmu.gff$1$1 */
                            public class C02271 implements com.bytedance.sdk.openadsdk.ckl.kg {
                                final /* synthetic */ com.bytedance.sdk.openadsdk.rmu.kg.fxn fxn;

                                public C02271(com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2) {
                                    fxnVar = fxnVar2;
                                }

                                @Override // com.bytedance.sdk.openadsdk.ckl.kg
                                public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("sdk_version", fxnVar.kg());
                                        jSONObject.put("scene", fxnVar.gff());
                                        jSONObject.put("start_count", fxnVar.hm());
                                        jSONObject.put("success_count", fxnVar.rb());
                                        jSONObject.put(o.C0542o.o00, fxnVar.bh());
                                        jSONObject.put("rit", fxnVar.sg());
                                        jSONObject.put(ITTVideoEngineEventSource.KEY_TAG, fxnVar.tw());
                                        jSONObject.put("label", fxnVar.jq());
                                        jSONObject.put("mediation", fxnVar.dgx());
                                        jSONObject.put("is_init", fxnVar.mvp());
                                        jSONObject.put("extra", fxnVar.rlu());
                                        jSONObject.put("date_device", fxnVar.hie());
                                        return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("bus_monitor").kg(jSONObject.toString());
                                    } catch (Exception e) {
                                        dx.fxn("BusMonitorUtils", "onMonitorUpload: ", e);
                                        return null;
                                    }
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.kg
                            public Context getContext() {
                                return rmu.fxn();
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.kg
                            public Handler getHandler() {
                                return gff.rb();
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.kg
                            public int getOnceLogCount() {
                                int iFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("bus_monitor_config", "once_count", 10);
                                if (iFxn > 100 || iFxn < 5) {
                                    return 10;
                                }
                                return iFxn;
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.kg
                            public int getOnceLogInterval() {
                                int iFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("bus_monitor_config", "once_interval", 10000);
                                if (iFxn < 10000) {
                                    return 10000;
                                }
                                return iFxn;
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.kg
                            public HandlerThread getSafeHandlerThread(String str, int i) {
                                return tw.fxn(str, i);
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.kg
                            public int getUploadIntervalTime() {
                                int iFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("bus_monitor_config", "interval", 86400000);
                                if (iFxn < 3600000) {
                                    return 86400000;
                                }
                                return iFxn;
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.kg
                            public boolean isMonitorOpen() {
                                if (gff.kg != null) {
                                    return gff.kg.booleanValue();
                                }
                                Boolean unused = gff.kg = Boolean.valueOf(com.bytedance.sdk.openadsdk.ums.fxn.fxn("bus_monitor_config", "enable", 1) == 1);
                                return gff.kg.booleanValue();
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.kg
                            public void onMonitorUpload(List<com.bytedance.sdk.openadsdk.rmu.kg.fxn> list) {
                                if (list == null || list.isEmpty()) {
                                    return;
                                }
                                for (com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 : list) {
                                    com.bytedance.sdk.openadsdk.ckl.gff.fxn();
                                    com.bytedance.sdk.openadsdk.ckl.gff.fxn("bus_monitor", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.rmu.gff.1.1
                                        final /* synthetic */ com.bytedance.sdk.openadsdk.rmu.kg.fxn fxn;

                                        public C02271(com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar22) {
                                            fxnVar = fxnVar22;
                                        }

                                        @Override // com.bytedance.sdk.openadsdk.ckl.kg
                                        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put("sdk_version", fxnVar.kg());
                                                jSONObject.put("scene", fxnVar.gff());
                                                jSONObject.put("start_count", fxnVar.hm());
                                                jSONObject.put("success_count", fxnVar.rb());
                                                jSONObject.put(o.C0542o.o00, fxnVar.bh());
                                                jSONObject.put("rit", fxnVar.sg());
                                                jSONObject.put(ITTVideoEngineEventSource.KEY_TAG, fxnVar.tw());
                                                jSONObject.put("label", fxnVar.jq());
                                                jSONObject.put("mediation", fxnVar.dgx());
                                                jSONObject.put("is_init", fxnVar.mvp());
                                                jSONObject.put("extra", fxnVar.rlu());
                                                jSONObject.put("date_device", fxnVar.hie());
                                                return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("bus_monitor").kg(jSONObject.toString());
                                            } catch (Exception e) {
                                                dx.fxn("BusMonitorUtils", "onMonitorUpload: ", e);
                                                return null;
                                            }
                                        }
                                    });
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public static void gff(hm hmVar) {
        fxn().fxn(new rb(hmVar, 0, 0, 1));
    }

    public static void kg() {
        fxn().fxn(true);
    }

    public static void fxn(hm hmVar) {
        fxn().fxn(new rb(hmVar, 1, 0, 0));
    }
}
