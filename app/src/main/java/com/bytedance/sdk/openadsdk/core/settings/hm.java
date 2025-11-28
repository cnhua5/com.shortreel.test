package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* loaded from: classes4.dex */
public class hm {
    private static volatile String fxn = "";
    private static String gff = null;
    private static volatile int hm = 0;
    private static volatile String kg = "";

    public static String gff() {
        if (hm != 0) {
            return kg;
        }
        fxn();
        return kg;
    }

    public static String hm() {
        if (TextUtils.isEmpty(gff)) {
            gff = rmu.fxn().getPackageManager().getInstallerPackageName(qhf.bh());
        }
        if (gff == null) {
            gff = "";
        }
        return gff;
    }

    public static String kg() {
        if (hm != 0) {
            return fxn;
        }
        fxn();
        return fxn;
    }

    public static void fxn() {
        try {
            AppSet.getClient(rmu.fxn()).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope$1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                @Keep
                public void onSuccess(AppSetIdInfo appSetIdInfo) {
                    String unused = hm.fxn = Integer.toString(appSetIdInfo.getScope());
                    String unused2 = hm.kg = appSetIdInfo.getId();
                    int unused3 = hm.hm = 1;
                }
            });
        } catch (Throwable unused) {
            hm = 2;
        }
    }
}
