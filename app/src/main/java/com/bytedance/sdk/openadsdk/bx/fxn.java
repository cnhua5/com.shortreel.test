package com.bytedance.sdk.openadsdk.bx;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class fxn {
    private static int fxn(int i) {
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    i2 = 5;
                    if (i != 5 && i != 15) {
                        return -1;
                    }
                }
            }
        }
        return i2;
    }

    public static List<String> fxn(List<String> list, boolean z) {
        String strFxn = mvp.fxn(rmu.fxn());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strFxn)) {
                next = next.replace("{UID}", strFxn).replace("__UID__", strFxn);
            }
            if (z) {
                next = fxn(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    private static String fxn(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return str.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception e) {
                dx.gff("TrackAdUrlUtils", e.getMessage());
            }
        }
        return str;
    }

    public static List<String> fxn(List<String> list, boolean z, jz jzVar) {
        String strFxn = mvp.fxn(rmu.fxn());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strFxn)) {
                next = next.replace("{UID}", strFxn).replace("__UID__", strFxn);
            }
            if (next.contains("__CID__") && jzVar != null && !TextUtils.isEmpty(jzVar.gq())) {
                next = next.replace("__CID__", jzVar.gq());
            }
            if (next.contains("__CTYPE__") && jzVar != null) {
                next = next.replace("__CTYPE__", String.valueOf(fxn(jzVar.pfi())));
            }
            if (next.contains("__GAID__")) {
                next = next.replace("__GAID__", com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().kg());
            }
            if (next.contains("__OS__")) {
                next = next.replace("__OS__", "0");
            }
            if (next.contains("__UA1__")) {
                next = next.replace("__UA1__", URLEncoder.encode(qhf.hm()));
            }
            if (z) {
                next = fxn(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }
}
