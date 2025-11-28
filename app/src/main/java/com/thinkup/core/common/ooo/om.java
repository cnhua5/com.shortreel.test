package com.thinkup.core.common.ooo;

import androidx.camera.video.AudioStats;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.o0mm;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class om {
    private static final String o = "om";

    public static void o(com.thinkup.core.o0.n0 n0Var, Map<String, Object> map, o0mm o0mmVar, com.thinkup.core.common.on.omn omnVar) {
        if (omnVar == null) {
            return;
        }
        double dMm = omnVar.mm();
        if (dMm < AudioStats.AUDIO_AMPLITUDE_NONE) {
            return;
        }
        int iMn = omnVar.mn();
        boolean zN0 = omnVar.n0();
        List<Integer> listNo = n0Var.no();
        if (listNo == null) {
            return;
        }
        boolean zOo0 = o0mmVar.oo0();
        int i = 2;
        boolean z = false;
        if (iMn == 22) {
            if ((zOo0 && listNo.contains(3)) || (!zOo0 && listNo.contains(1))) {
                z = true;
            }
        } else if (!(zOo0 && listNo.contains(4)) && (zOo0 || !listNo.contains(2))) {
            i = 5;
        } else {
            i = 5;
            z = true;
        }
        if (!z) {
            listNo.toString();
            return;
        }
        int iMom = (int) ((dMm / n0Var.mom()) * 100.0d);
        int i2 = zN0 ? 3 : 1;
        boolean zOm = omnVar.om();
        o0mmVar.toString();
        listNo.toString();
        map.put(mo.oon.ooo, Integer.valueOf(i));
        map.put(mo.oon.oom, Integer.valueOf(iMom));
        map.put(mo.oon.oon, Integer.valueOf(i2));
        map.put(mo.oon.om0, Integer.valueOf(zOm ? 1 : 0));
    }
}
