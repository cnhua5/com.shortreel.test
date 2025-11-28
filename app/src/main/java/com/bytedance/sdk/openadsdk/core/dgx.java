package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.ke;
import com.mbridge.msdk.foundation.download.Command;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.ss.ttvideoengine.net.DNSParser;
import com.thinkup.expressad.foundation.o0.on;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class dgx {
    private static final AtomicInteger fxn = new AtomicInteger(0);
    private static final AtomicBoolean kg = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public static void gff() {
        fxn.set(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void hm() {
        if (fxn.getAndIncrement() <= 0) {
            com.bytedance.sdk.openadsdk.utils.yws.fxn().schedule(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgx.2
                @Override // java.lang.Runnable
                public void run() {
                    dgx.kg(mvp.fxn(rmu.fxn()));
                }
            }, 10000L, TimeUnit.MILLISECONDS);
        }
    }

    public static void kg(final String str) {
        com.bytedance.sdk.openadsdk.utils.yws.gff(new com.bytedance.sdk.component.tw.tw("ipv6") { // from class: com.bytedance.sdk.openadsdk.core.dgx.1
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectFxn;
                final String strUd = com.bytedance.sdk.openadsdk.utils.qhf.ud();
                com.bytedance.sdk.openadsdk.ckl.gff.fxn(0, strUd);
                com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.1.1
                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("ipv6");
                        return fxnVar;
                    }
                });
                if (TextUtils.isEmpty(strUd)) {
                    com.bytedance.sdk.openadsdk.ckl.gff.fxn(-1, strUd, -1, "url is null");
                    com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("ipv6", "", -2, "url is null");
                    com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.1.2
                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar.kg("ipv6");
                            return fxnVar;
                        }
                    });
                    return;
                }
                com.bytedance.sdk.component.sg.kg.hm hmVarKg = com.bytedance.sdk.openadsdk.je.kg.kg().gff().kg();
                try {
                    hmVarKg.kg(strUd);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("connect_type", com.bytedance.sdk.component.utils.ke.fxn(rmu.fxn(), 0L));
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put("device_id", Long.parseLong(str));
                    }
                    jSONObject.put(on.mm, com.bytedance.sdk.openadsdk.hm.fxn.gff.fxn().kg());
                    if (com.bytedance.sdk.openadsdk.core.settings.rlu.jt().fxn(PangleEncryptConstant.CryptDataScene.APP_LOG)) {
                        jSONObjectFxn = PangleEncryptManager.encryptType4(jSONObject, new bx(PangleEncryptConstant.CryptDataScene.DUAL_EVENT));
                        if (jSONObjectFxn == null || jSONObjectFxn.optInt("cypher") != 4) {
                            uhw.kg(false);
                        } else {
                            uhw.kg(true);
                            hmVarKg.kg("x-pgli18n", "4");
                            hmVarKg.kg("Content-Type", "application/json; charset=utf-8");
                        }
                    } else {
                        jSONObjectFxn = com.bytedance.sdk.component.utils.fxn.fxn(jSONObject);
                        if (dgx.kg(jSONObjectFxn)) {
                            hmVarKg.kg("Content-Encoding", "union_sdk_encode");
                        }
                    }
                    if (dgx.kg(jSONObjectFxn)) {
                        jSONObject = jSONObjectFxn;
                    }
                    hmVarKg.kg("Content-Type", "application/json; charset=utf-8");
                    hmVarKg.kg(Command.HTTP_HEADER_USER_AGENT, com.bytedance.sdk.openadsdk.utils.qhf.hm());
                    hmVarKg.fxn(jSONObject);
                    hmVarKg.fxn(6);
                    hmVarKg.fxn("send_i_p_v6");
                    hmVarKg.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.dgx.1.3
                        @Override // com.bytedance.sdk.component.sg.fxn.fxn
                        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                            if (kgVar.bh()) {
                                dgx.kg(kgVar.hm(), strUd);
                                return;
                            }
                            com.bytedance.sdk.openadsdk.ckl.gff.fxn(-1, strUd, kgVar.fxn(), kgVar.kg());
                            com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("ipv6", strUd, kgVar.fxn(), kgVar.kg());
                            com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.1.3.1
                                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                    fxnVar.kg("ipv6");
                                    return fxnVar;
                                }
                            });
                            dgx.hm();
                        }

                        @Override // com.bytedance.sdk.component.sg.fxn.fxn
                        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                            if (iOException != null) {
                                com.bytedance.sdk.openadsdk.ckl.gff.fxn(-1, strUd, 1, iOException.getMessage());
                                com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("ipv6", strUd, -1, iOException.getMessage());
                                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.1.3.2
                                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                        fxnVar.kg("ipv6");
                                        return fxnVar;
                                    }
                                });
                            }
                            dgx.hm();
                        }
                    });
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.ckl.gff.fxn(-1, strUd, -2, e.getMessage());
                    com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("ipv6", strUd, -3, e.getMessage());
                    com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.1.4
                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar.kg("ipv6");
                            return fxnVar;
                        }
                    });
                    com.bytedance.sdk.component.utils.dx.gff("build ipv6 request failed:" + e.getMessage(), new Object[0]);
                }
            }
        });
    }

    public static class fxn implements ke.fxn {
        private static final AtomicBoolean fxn = new AtomicBoolean(false);
        private static volatile long kg = -1;

        private fxn() {
        }

        public static void fxn() {
            if (fxn.compareAndSet(false, true)) {
                kg = System.currentTimeMillis();
                com.bytedance.sdk.component.utils.ke.fxn(new fxn(), rmu.fxn());
            }
        }

        public void kg() {
            com.bytedance.sdk.component.utils.ke.fxn(this);
        }

        @Override // com.bytedance.sdk.component.utils.ke.fxn
        public void fxn(Context context, Intent intent, boolean z, int i) {
            if (System.currentTimeMillis() - kg >= 2000 && i != 0) {
                dgx.gff();
                dgx.kg(mvp.fxn(rmu.fxn()));
                kg();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void kg(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("cypher") != 4) {
                com.bytedance.sdk.openadsdk.ckl.gff.fxn(-1, str2, 1, "cypher type error");
                com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("ipv6", str2, -4, "cypher type error");
                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.3
                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("ipv6");
                        return fxnVar;
                    }
                });
                return;
            }
            Pair<Integer, String> pairDecryptType4 = PangleEncryptManager.decryptType4(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
            if (pairDecryptType4.second != null) {
                JSONObject jSONObject2 = new JSONObject((String) pairDecryptType4.second);
                String strOptString = jSONObject2.optString("ip_type");
                int iHashCode = strOptString.hashCode();
                if (iHashCode != 3239397) {
                    if (iHashCode != 3239399) {
                        if (iHashCode == 1959784951 && strOptString.equals("invalid")) {
                            return;
                        }
                    } else if (strOptString.equals("ipv6")) {
                        if (jSONObject2.has(DNSParser.DNS_RESULT_IP)) {
                            String strOptString2 = jSONObject2.optString(DNSParser.DNS_RESULT_IP);
                            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, strOptString2);
                            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("ttopenadsdk", "key_ipv4");
                            HashMap map = new HashMap();
                            map.put(PglSSConfig.CUSTOMINFO_KEY_IPV6, strOptString2);
                            com.bytedance.sdk.openadsdk.core.hie.kg.kg().fxn(map);
                            com.bytedance.sdk.openadsdk.ckl.gff.fxn(1, str2);
                            com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.5
                                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                    fxnVar.kg("ipv6");
                                    return fxnVar;
                                }
                            });
                            return;
                        }
                        com.bytedance.sdk.openadsdk.ckl.gff.fxn(-1, str2, 4, "no ip");
                        com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("ipv6", str2, -6, "no ip");
                        com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.6
                            @Override // com.bytedance.sdk.openadsdk.rmu.hm
                            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                fxnVar.kg("ipv6");
                                return fxnVar;
                            }
                        });
                        return;
                    }
                } else if (strOptString.equals("ipv4")) {
                    if (jSONObject2.has(DNSParser.DNS_RESULT_IP)) {
                        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("ttopenadsdk", "key_ipv4", jSONObject2.optString(DNSParser.DNS_RESULT_IP));
                        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6);
                        com.bytedance.sdk.openadsdk.ckl.gff.fxn(1, str2);
                        com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.7
                            @Override // com.bytedance.sdk.openadsdk.rmu.hm
                            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                fxnVar.kg("ipv6");
                                return fxnVar;
                            }
                        });
                        return;
                    }
                    com.bytedance.sdk.openadsdk.ckl.gff.fxn(-1, str2, 4, "no ip");
                    com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("ipv6", str2, -6, "no ip");
                    com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.8
                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar.kg("ipv6");
                            return fxnVar;
                        }
                    });
                    return;
                }
                com.bytedance.sdk.openadsdk.ckl.gff.fxn(-1, str2, 3, "no ip type ");
                com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("ipv6", str2, -7, "no ip type ");
                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.9
                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("ipv6");
                        return fxnVar;
                    }
                });
                return;
            }
            int iIntValue = ((Integer) pairDecryptType4.first).intValue();
            com.bytedance.sdk.openadsdk.ckl.gff.fxn(-1, str2, 2, "decrypt failed ".concat(String.valueOf(iIntValue)));
            com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("ipv6", str2, -5, "decrypt failed ".concat(String.valueOf(iIntValue)));
            com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.4
                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("ipv6");
                    return fxnVar;
                }
            });
        } catch (JSONException unused) {
            com.bytedance.sdk.openadsdk.ckl.gff.fxn(-1, str2, 2, "decrypt failed, wrong data ");
            com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("ipv6", str2, -8, "decrypt failed, wrong data ");
            com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.10
                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("ipv6");
                    return fxnVar;
                }
            });
        }
    }

    public static void fxn(String str) {
        AtomicBoolean atomicBoolean = kg;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!com.bytedance.sdk.component.utils.je.tw(rmu.fxn())) {
                atomicBoolean.set(false);
            } else {
                fxn.fxn();
                kg(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean kg(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }
}
