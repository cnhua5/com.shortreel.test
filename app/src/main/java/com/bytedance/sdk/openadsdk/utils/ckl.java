package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.mvp;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class ckl implements com.bytedance.sdk.openadsdk.oem.fxn {
    private static final ckl fxn = new ckl();
    private static boolean gff;
    private static com.bytedance.sdk.openadsdk.component.reward.fxn.fxn kg;

    public static void fxn(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        com.bytedance.sdk.openadsdk.core.model.zn znVarAe = fxnVar.kg.ae();
        if (znVarAe == null || !znVarAe.sg()) {
            return;
        }
        kg = fxnVar;
        IPMiBroadcastReceiver iPMiBroadcastReceiverFxn = IPMiBroadcastReceiver.fxn(fxnVar.kee);
        if (iPMiBroadcastReceiverFxn != null) {
            iPMiBroadcastReceiverFxn.fxn(fxn);
        }
    }

    public static void kg() {
        gff = true;
    }

    public static void fxn() {
        if (kg == null) {
            return;
        }
        kg = null;
        IPMiBroadcastReceiver iPMiBroadcastReceiverFxn = IPMiBroadcastReceiver.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn());
        if (iPMiBroadcastReceiverFxn != null) {
            iPMiBroadcastReceiverFxn.fxn();
        }
        gff = false;
    }

    @Override // com.bytedance.sdk.openadsdk.oem.fxn
    public void fxn(String str, final int i) {
        com.bytedance.sdk.openadsdk.core.model.bh bhVarBz;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = kg;
        if (fxnVar == null || (bhVarBz = fxnVar.kg.bz()) == null) {
            return;
        }
        String strGff = bhVarBz.gff();
        if (TextUtils.isEmpty(strGff) || !strGff.equals(str)) {
            return;
        }
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ckl.1
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                if (ckl.kg == null || (i2 = i) <= 0 || i2 > 5) {
                    return;
                }
                boolean z = true;
                boolean z2 = i2 == 1;
                if (ckl.gff) {
                    ckl.kg.ei.zz();
                    HashMap map = new HashMap();
                    map.put("click_scence", 4);
                    com.bytedance.sdk.openadsdk.hm.gff.fxn("click", ckl.kg.kg, new mvp.fxn().fxn(), ckl.kg.rb, true, (Map<String, Object>) map, 1);
                } else {
                    z = z2;
                }
                if (z) {
                    ckl.fxn();
                }
            }
        });
    }
}
