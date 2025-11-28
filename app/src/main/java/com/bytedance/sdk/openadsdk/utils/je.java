package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.kuaishou.weapon.p0.g;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class je {
    public static void fxn() {
        Context contextFxn = com.bytedance.sdk.openadsdk.core.rmu.fxn();
        if (contextFxn != null && com.bytedance.sdk.component.utils.ckl.hm()) {
            String packageName = contextFxn.getPackageName();
            int i = contextFxn.getApplicationInfo().targetSdkVersion;
            try {
                String[] strArr = contextFxn.getPackageManager().getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr == null || strArr.length <= 0) {
                    return;
                }
                List<String> listKg = kg();
                for (String str : strArr) {
                    if (str != null) {
                        listKg.remove(str);
                    }
                }
                if (listKg.isEmpty()) {
                    return;
                }
                for (String str2 : listKg) {
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static List<String> kg() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(g.a);
        arrayList.add(g.b);
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }
}
