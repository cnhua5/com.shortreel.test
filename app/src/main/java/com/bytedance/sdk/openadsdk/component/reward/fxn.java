package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.yws;
import com.bytedance.sdk.openadsdk.core.zn;

/* loaded from: classes4.dex */
public class fxn {

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn$1 */
    public static class AnonymousClass1 implements Runnable {
        final /* synthetic */ boolean gff;
        final /* synthetic */ boolean kg;

        public AnonymousClass1(boolean z, boolean z2) {
            z = z;
            z = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            jz jzVar = jzVar;
            if (jzVar == null || jzVar.xir()) {
                return;
            }
            try {
                Context contextFxn = rmu.fxn();
                AdSlot adSlotRrd = jzVar.rrd();
                if (adSlotRrd != null) {
                    int iKg = rb.kg();
                    if (iKg == 0 || iKg == 2) {
                        if (z) {
                            rlu.fxn(contextFxn).fxn(adSlotRrd.getCodeId(), jzVar);
                        } else {
                            rb.fxn(contextFxn).fxn(adSlotRrd.getCodeId(), jzVar);
                        }
                    }
                    if (z) {
                        if (z) {
                            rlu.fxn(contextFxn).fxn(adSlotRrd);
                        } else {
                            rb.fxn(contextFxn).fxn(adSlotRrd);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn$2 */
    public static class AnonymousClass2 implements zn.fxn {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.zn.fxn
        public void fxn() {
            com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar;
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = fxnVar;
            if (fxnVar == null || (kgVar = fxnVar.ei) == null) {
                return;
            }
            kgVar.zz();
        }
    }

    public static void fxn(jz jzVar, boolean z, boolean z2) {
        com.bytedance.sdk.openadsdk.core.zu.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.1
            final /* synthetic */ boolean gff;
            final /* synthetic */ boolean kg;

            public AnonymousClass1(boolean z22, boolean z3) {
                z = z22;
                z = z3;
            }

            @Override // java.lang.Runnable
            public void run() {
                jz jzVar2 = jzVar;
                if (jzVar2 == null || jzVar2.xir()) {
                    return;
                }
                try {
                    Context contextFxn = rmu.fxn();
                    AdSlot adSlotRrd = jzVar.rrd();
                    if (adSlotRrd != null) {
                        int iKg = rb.kg();
                        if (iKg == 0 || iKg == 2) {
                            if (z) {
                                rlu.fxn(contextFxn).fxn(adSlotRrd.getCodeId(), jzVar);
                            } else {
                                rb.fxn(contextFxn).fxn(adSlotRrd.getCodeId(), jzVar);
                            }
                        }
                        if (z) {
                            if (z) {
                                rlu.fxn(contextFxn).fxn(adSlotRrd);
                            } else {
                                rb.fxn(contextFxn).fxn(adSlotRrd);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static boolean fxn(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        com.bytedance.sdk.openadsdk.activity.kg kgVarPs;
        int iMve = 0;
        if (fxnVar == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.activity.tw twVar = fxnVar.gs;
        if (twVar == null || twVar.ps() == null) {
            kgVarPs = null;
        } else {
            kgVarPs = fxnVar.gs.ps();
            if (kgVarPs != null) {
                iMve = kgVarPs.mve();
            }
        }
        boolean zFxn = yws.fxn(fxnVar.zk, fxnVar.kg, fxnVar.rb, fxnVar.hm ? 7 : 5, iMve);
        if (zFxn) {
            if (fxnVar.kg != null) {
                zn.fxn().fxn(fxnVar.kg, new zn.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.2
                    public AnonymousClass2() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.zn.fxn
                    public void fxn() {
                        com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar;
                        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = fxnVar;
                        if (fxnVar2 == null || (kgVar = fxnVar2.ei) == null) {
                            return;
                        }
                        kgVar.zz();
                    }
                });
            }
            if (kgVarPs != null && kgVarPs.ums()) {
                kgVarPs.bx();
            }
        }
        return zFxn;
    }
}
