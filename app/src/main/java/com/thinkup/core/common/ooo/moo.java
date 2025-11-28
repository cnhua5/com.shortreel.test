package com.thinkup.core.common.ooo;

import android.text.TextUtils;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0mn;
import com.thinkup.core.common.on.o0nm;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class moo {
    public static boolean m(o0mm o0mmVar) {
        return o0mmVar.n0() == 66;
    }

    public static long n(o0mm o0mmVar) {
        if (o0mmVar == null) {
            return 0L;
        }
        return (o0mmVar.n0() == 39 && o0mmVar.on00()) ? o0mmVar.on0m() : o0mmVar.omn();
    }

    public static boolean o(List<o0mm> list) {
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                o0mm o0mmVar = list.get(i);
                if (o0mmVar != null && o0mmVar.o0on()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean o(o0mm o0mmVar) {
        return o0mmVar.n0() == 15 && !o0mmVar.oo0();
    }

    public static List<o0nm.o> o(String str, o0mm o0mmVar) {
        o0mn o0mnVarO;
        if (o0mmVar == null || (o0mnVarO = com.thinkup.core.common.o.o().o(str, o0mmVar)) == null) {
            return null;
        }
        List<o0nm.o> listOm = o0mnVarO.o((com.thinkup.core.common.on.on0) null).om();
        com.thinkup.core.common.on.on0 on0VarO = com.thinkup.core.m.n.o().o(str, o0mmVar);
        if (on0VarO != null && !on0VarO.o()) {
            if (listOm == null) {
                listOm = new ArrayList<>();
            }
            listOm.add(new o0nm.o(o0mmVar, on0VarO));
        }
        return listOm;
    }

    public static String o(o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter) {
        String internalNetworkPlacementId;
        String strNm0;
        if (tUBaseAdAdapter != null) {
            try {
                internalNetworkPlacementId = tUBaseAdAdapter.getInternalNetworkPlacementId();
            } catch (Throwable unused) {
            }
        } else {
            internalNetworkPlacementId = "";
        }
        if (!TextUtils.isEmpty(internalNetworkPlacementId)) {
            return internalNetworkPlacementId;
        }
        if (o0mmVar == null) {
            strNm0 = "";
        } else {
            strNm0 = o0mmVar.nm0();
        }
        return !TextUtils.isEmpty(strNm0) ? strNm0 : "";
    }
}
