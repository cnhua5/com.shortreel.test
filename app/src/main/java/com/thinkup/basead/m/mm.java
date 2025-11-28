package com.thinkup.basead.m;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.nnm;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o0o;
import java.util.Map;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class mm {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void o(int i, nn0 nn0Var, @NonNull com.thinkup.basead.o0.mm mmVar) {
        String strOnm;
        String[] strArr;
        String[] strArrM0;
        nnm nnmVarOoom = nn0Var.ooom();
        if (nnmVarOoom == null) {
            return;
        }
        Map<String, Object> mapN = o0o.n(nnmVarOoom.n());
        try {
            switch (i) {
                case 1:
                    strArrM0 = nnmVarOoom.m0();
                    strArr = strArrM0;
                    break;
                case 2:
                    strArrM0 = nnmVarOoom.mo();
                    strArr = strArrM0;
                    break;
                case 3:
                    strArrM0 = nnmVarOoom.mm();
                    strArr = strArrM0;
                    break;
                case 4:
                    strArrM0 = nnmVarOoom.mn();
                    strArr = strArrM0;
                    break;
                case 5:
                    strArrM0 = nnmVarOoom.n0();
                    strArr = strArrM0;
                    break;
                case 6:
                    strArrM0 = nnmVarOoom.o0o();
                    strArr = strArrM0;
                    break;
                case 7:
                    strArrM0 = nnmVarOoom.o0m();
                    strArr = strArrM0;
                    break;
                case 8:
                    strArrM0 = nnmVarOoom.om();
                    strArr = strArrM0;
                    break;
                case 9:
                    strArrM0 = nnmVarOoom.on();
                    strArr = strArrM0;
                    break;
                case 10:
                    strArrM0 = nnmVarOoom.o0();
                    strArr = strArrM0;
                    break;
                case 11:
                    strArrM0 = nnmVarOoom.no();
                    strArr = strArrM0;
                    break;
                case 12:
                    strArrM0 = nnmVarOoom.nn();
                    strArr = strArrM0;
                    break;
                case 13:
                    strArrM0 = nnmVarOoom.o00();
                    strArr = strArrM0;
                    break;
                case 14:
                    strArrM0 = nnmVarOoom.nm();
                    strArr = strArrM0;
                    break;
                case 15:
                    strArrM0 = nnmVarOoom.mn0();
                    strArr = strArrM0;
                    break;
                case 16:
                    strArrM0 = nnmVarOoom.mno();
                    strArr = strArrM0;
                    break;
                case 17:
                    strArrM0 = nnmVarOoom.mnm();
                    strArr = strArrM0;
                    break;
                case 18:
                    strArrM0 = nnmVarOoom.o0n();
                    strArr = strArrM0;
                    break;
                case 19:
                    strArrM0 = nnmVarOoom.oo0();
                    strArr = strArrM0;
                    break;
                case 20:
                    strArrM0 = nnmVarOoom.mnn();
                    strArr = strArrM0;
                    break;
                case 21:
                    strArrM0 = nnmVarOoom.ooo();
                    strArr = strArrM0;
                    break;
                case 22:
                default:
                    strArr = null;
                    break;
                case 23:
                    strArrM0 = nnmVarOoom.n00();
                    strArr = strArrM0;
                    break;
                case 24:
                    strArrM0 = nnmVarOoom.n0o();
                    strArr = strArrM0;
                    break;
                case 25:
                    strArrM0 = nnmVarOoom.n0m();
                    strArr = strArrM0;
                    break;
                case 26:
                    strArrM0 = nnmVarOoom.n0n();
                    strArr = strArrM0;
                    break;
                case 27:
                    strArrM0 = nnmVarOoom.no0();
                    strArr = strArrM0;
                    break;
                case 28:
                    strArrM0 = nnmVarOoom.oon();
                    strArr = strArrM0;
                    break;
                case 29:
                    strArrM0 = nnmVarOoom.oom();
                    strArr = strArrM0;
                    break;
                case 30:
                    strArrM0 = nnmVarOoom.om0();
                    strArr = strArrM0;
                    break;
                case 31:
                    strArrM0 = nnmVarOoom.omo();
                    strArr = strArrM0;
                    break;
                case 32:
                    com.thinkup.basead.o0.mn mnVar = mmVar.mm;
                    Map<Integer, String[]> mapOmm = nnmVarOoom.omm();
                    if (mnVar != null && mapOmm != null) {
                        strArrM0 = mapOmm.get(Integer.valueOf(mnVar.mo));
                        strArr = strArrM0;
                        break;
                    }
                    strArr = null;
                    break;
                case 33:
                    strArrM0 = nnmVarOoom.o();
                    strArr = strArrM0;
                    break;
                case 34:
                    strArrM0 = nnmVarOoom.m();
                    strArr = strArrM0;
                    break;
                case 35:
                    strArrM0 = nnmVarOoom.o0o0();
                    strArr = strArrM0;
                    break;
                case 36:
                    strArrM0 = nnmVarOoom.oo();
                    strArr = strArrM0;
                    break;
            }
            if (strArr != null) {
                boolean zNmo = (i == 8 || i == 9) ? nn0Var.o0m().nmo() : false;
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        com.thinkup.basead.mo.oo ooVar = new com.thinkup.basead.mo.oo(i, o(str, mmVar, jCurrentTimeMillis, (ooo) nn0Var, false), nn0Var, mapN);
                        ooVar.o(zNmo);
                        ooVar.o(0, (com.thinkup.core.common.n0.o0o) null);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        switch (i) {
            case 1:
                strOnm = nnmVarOoom.onm();
                break;
            case 2:
                strOnm = nnmVarOoom.onn();
                break;
            case 3:
                strOnm = nnmVarOoom.m00();
                break;
            case 4:
                strOnm = nnmVarOoom.m0o();
                break;
            case 5:
                strOnm = nnmVarOoom.m0m();
                break;
            case 6:
                strOnm = nnmVarOoom.mon();
                break;
            case 7:
                strOnm = nnmVarOoom.mm0();
                break;
            case 8:
                strOnm = nnmVarOoom.on0();
                break;
            case 9:
                strOnm = nnmVarOoom.ono();
                break;
            case 10:
                strOnm = nnmVarOoom.omn();
                break;
            case 11:
                strOnm = nnmVarOoom.m0n();
                break;
            case 12:
                strOnm = nnmVarOoom.moo();
                break;
            case 13:
                strOnm = nnmVarOoom.mom();
                break;
            case 14:
                strOnm = nnmVarOoom.mo0();
                break;
            case 15:
                strOnm = nnmVarOoom.noo();
                break;
            case 16:
                strOnm = nnmVarOoom.nom();
                break;
            case 17:
                strOnm = nnmVarOoom.non();
                break;
            case 18:
                strOnm = nnmVarOoom.mmo();
                break;
            case 19:
                strOnm = nnmVarOoom.mmm();
                break;
            case 20:
                strOnm = nnmVarOoom.nm0();
                break;
            case 21:
                strOnm = nnmVarOoom.mmn();
                break;
            case 22:
            case 32:
            default:
                strOnm = "";
                break;
            case 23:
                strOnm = nnmVarOoom.nmo();
                break;
            case 24:
                strOnm = nnmVarOoom.nmm();
                break;
            case 25:
                strOnm = nnmVarOoom.nmn();
                break;
            case 26:
                strOnm = nnmVarOoom.nn0();
                break;
            case 27:
                strOnm = nnmVarOoom.nno();
                break;
            case 28:
                strOnm = nnmVarOoom.nnn();
                break;
            case 29:
                strOnm = nnmVarOoom.nnm();
                break;
            case 30:
                strOnm = nnmVarOoom.o000();
                break;
            case 31:
                strOnm = nnmVarOoom.o00o();
                break;
            case 33:
                strOnm = nnmVarOoom.o00m();
                break;
            case 34:
                strOnm = nnmVarOoom.o00n();
                break;
            case 35:
                strOnm = nnmVarOoom.o0oo();
                break;
        }
        if (o(strOnm)) {
            return;
        }
        com.thinkup.basead.mo.om omVar = new com.thinkup.basead.mo.om(i, nn0Var, strOnm, mapN);
        omVar.o(mmVar.o0);
        omVar.o(0, (com.thinkup.core.common.n0.o0o) null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void o(int r11, com.thinkup.core.common.on.nn0 r12, com.thinkup.core.common.on.nnm r13, java.util.Map<java.lang.String, java.lang.Object> r14, @androidx.annotation.NonNull com.thinkup.basead.o0.mm r15) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.m.mm.o(int, com.thinkup.core.common.on.nn0, com.thinkup.core.common.on.nnm, java.util.Map, com.thinkup.basead.o0.mm):void");
    }

    private static void o(int i, @NonNull com.thinkup.basead.o0.mm mmVar, nn0 nn0Var, nnm nnmVar, Map<String, Object> map) throws JSONException {
        String strOnm;
        switch (i) {
            case 1:
                strOnm = nnmVar.onm();
                break;
            case 2:
                strOnm = nnmVar.onn();
                break;
            case 3:
                strOnm = nnmVar.m00();
                break;
            case 4:
                strOnm = nnmVar.m0o();
                break;
            case 5:
                strOnm = nnmVar.m0m();
                break;
            case 6:
                strOnm = nnmVar.mon();
                break;
            case 7:
                strOnm = nnmVar.mm0();
                break;
            case 8:
                strOnm = nnmVar.on0();
                break;
            case 9:
                strOnm = nnmVar.ono();
                break;
            case 10:
                strOnm = nnmVar.omn();
                break;
            case 11:
                strOnm = nnmVar.m0n();
                break;
            case 12:
                strOnm = nnmVar.moo();
                break;
            case 13:
                strOnm = nnmVar.mom();
                break;
            case 14:
                strOnm = nnmVar.mo0();
                break;
            case 15:
                strOnm = nnmVar.noo();
                break;
            case 16:
                strOnm = nnmVar.nom();
                break;
            case 17:
                strOnm = nnmVar.non();
                break;
            case 18:
                strOnm = nnmVar.mmo();
                break;
            case 19:
                strOnm = nnmVar.mmm();
                break;
            case 20:
                strOnm = nnmVar.nm0();
                break;
            case 21:
                strOnm = nnmVar.mmn();
                break;
            case 22:
            case 32:
            default:
                strOnm = "";
                break;
            case 23:
                strOnm = nnmVar.nmo();
                break;
            case 24:
                strOnm = nnmVar.nmm();
                break;
            case 25:
                strOnm = nnmVar.nmn();
                break;
            case 26:
                strOnm = nnmVar.nn0();
                break;
            case 27:
                strOnm = nnmVar.nno();
                break;
            case 28:
                strOnm = nnmVar.nnn();
                break;
            case 29:
                strOnm = nnmVar.nnm();
                break;
            case 30:
                strOnm = nnmVar.o000();
                break;
            case 31:
                strOnm = nnmVar.o00o();
                break;
            case 33:
                strOnm = nnmVar.o00m();
                break;
            case 34:
                strOnm = nnmVar.o00n();
                break;
            case 35:
                strOnm = nnmVar.o0oo();
                break;
        }
        if (o(strOnm)) {
            return;
        }
        com.thinkup.basead.mo.om omVar = new com.thinkup.basead.mo.om(i, nn0Var, strOnm, map);
        omVar.o(mmVar.o0);
        omVar.o(0, (com.thinkup.core.common.n0.o0o) null);
    }

    private static String o(String str, com.thinkup.basead.o0.mm mmVar, long j, ooo oooVar) {
        return o(str, mmVar, j, oooVar, false);
    }

    public static String o(String str, com.thinkup.basead.o0.mm mmVar, long j, ooo oooVar, boolean z) throws JSONException {
        String string;
        String string2;
        String string3;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (mmVar.mo != null) {
            str = o(str, mmVar, oooVar, z);
        }
        com.thinkup.basead.o0.mn mnVar = mmVar.mm;
        if (mnVar != null) {
            str = o(str, mnVar);
        }
        com.thinkup.basead.o0.m mVar = mmVar.mn;
        if (mVar != null) {
            str = o(str, mVar);
        }
        Map<String, Object> map = mmVar.o0m;
        if (map != null) {
            str = o(str, map);
        }
        long j2 = j / 1000;
        if (mmVar.oo == 0) {
            string = "__REQ_WIDTH__";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(mmVar.oo);
            string = sb.toString();
        }
        String strReplaceAll = str.replaceAll("\\{__REQ_WIDTH__\\}", string);
        if (mmVar.om == 0) {
            string2 = "__REQ_HEIGHT__";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(mmVar.om);
            string2 = sb2.toString();
        }
        String strReplaceAll2 = strReplaceAll.replaceAll("\\{__REQ_HEIGHT__\\}", string2);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(mmVar.on);
        String strReplaceAll3 = strReplaceAll2.replaceAll("__WIDTH__", sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append(mmVar.m0);
        String strReplaceAll4 = strReplaceAll3.replaceAll("__HEIGHT__", sb4.toString()).replaceAll("\\{__PLAY_SEC__\\}", "0");
        StringBuilder sb5 = new StringBuilder();
        sb5.append(mmVar.nm);
        String strReplaceAll5 = strReplaceAll4.replaceAll("__S_SCREEN_X__", sb5.toString());
        StringBuilder sb6 = new StringBuilder();
        sb6.append(mmVar.nn);
        String strReplaceAll6 = strReplaceAll5.replaceAll("__S_SCREEN_Y__", sb6.toString());
        Context contextOn = o0n.m().on();
        if (contextOn != null) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(o0o.m(contextOn, mmVar.on));
            String strReplaceAll7 = strReplaceAll6.replaceAll("__WIDTH_DT__", sb7.toString());
            StringBuilder sb8 = new StringBuilder();
            sb8.append(o0o.m(contextOn, mmVar.m0));
            String strReplaceAll8 = strReplaceAll7.replaceAll("__HEIGHT_DT__", sb8.toString());
            StringBuilder sb9 = new StringBuilder();
            sb9.append(o0o.m(contextOn, mmVar.nm));
            String strReplaceAll9 = strReplaceAll8.replaceAll("__S_SCREEN_X_DT__", sb9.toString());
            StringBuilder sb10 = new StringBuilder();
            sb10.append(o0o.m(contextOn, mmVar.nn));
            strReplaceAll6 = strReplaceAll9.replaceAll("__S_SCREEN_Y_DT__", sb10.toString());
        }
        if (mmVar.mo == null) {
            strReplaceAll6 = strReplaceAll6.replaceAll("__TS__", String.valueOf(j2)).replaceAll("__TS_MSEC__", String.valueOf(j)).replaceAll("__END_TS__", String.valueOf(j2)).replaceAll("__END_TS_MSEC__", String.valueOf(j));
        }
        long jCurrentTimeMillis = mmVar.o0o;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 < 500) {
            jCurrentTimeMillis2 = new Random().nextInt(500) + 500;
        }
        String strReplaceAll10 = strReplaceAll6.replaceAll("__SHOW_T__", String.valueOf(jCurrentTimeMillis2));
        int i = mmVar.o00;
        if (i <= 0 || i > 100) {
            string3 = "__M_SHOW_RATIO__";
        } else {
            StringBuilder sb11 = new StringBuilder();
            sb11.append(mmVar.o00);
            string3 = sb11.toString();
        }
        return strReplaceAll10.replaceAll("__M_SHOW_RATIO__", string3).replaceAll("__DENSITY__", no.o0o(o0n.m().on())).replaceAll("\\{", "").replaceAll("\\}", "");
    }

    private static String o(String str, Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            try {
                str = str.replace(entry.getKey(), entry.getValue().toString());
            } catch (Throwable th) {
                th.getMessage();
                th.printStackTrace();
            }
        }
        return str;
    }

    private static String o(String str, com.thinkup.basead.o0.mn mnVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(mnVar.o);
        String strReplaceAll = str.replaceAll("\\{__VIDEO_TIME__\\}", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mnVar.m);
        String strReplaceAll2 = strReplaceAll.replaceAll("\\{__BEGIN_TIME__\\}", sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(mnVar.n);
        String strReplaceAll3 = strReplaceAll2.replaceAll("\\{__END_TIME__\\}", sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append(mnVar.o0);
        String strReplaceAll4 = strReplaceAll3.replaceAll("\\{__PLAY_FIRST_FRAME__\\}", sb4.toString());
        StringBuilder sb5 = new StringBuilder();
        sb5.append(mnVar.oo);
        String strReplaceAll5 = strReplaceAll4.replaceAll("\\{__PLAY_LAST_FRAME__\\}", sb5.toString());
        StringBuilder sb6 = new StringBuilder();
        sb6.append(mnVar.n0);
        String strReplaceAll6 = strReplaceAll5.replaceAll("\\{__SCENE__\\}", sb6.toString());
        StringBuilder sb7 = new StringBuilder();
        sb7.append(mnVar.nn);
        String strReplaceAll7 = strReplaceAll6.replaceAll("\\{__TYPE__\\}", sb7.toString());
        StringBuilder sb8 = new StringBuilder();
        sb8.append(mnVar.o0m);
        String strReplaceAll8 = strReplaceAll7.replaceAll("\\{__BEHAVIOR__\\}", sb8.toString());
        StringBuilder sb9 = new StringBuilder();
        sb9.append(mnVar.ooo);
        String strReplaceAll9 = strReplaceAll8.replaceAll("\\{__STATUS__\\}", sb9.toString());
        StringBuilder sb10 = new StringBuilder();
        sb10.append(mnVar.om / 1000);
        String strReplaceAll10 = strReplaceAll9.replaceAll("__TS__", sb10.toString());
        StringBuilder sb11 = new StringBuilder();
        sb11.append(mnVar.om);
        String strReplaceAll11 = strReplaceAll10.replaceAll("__TS_MSEC__", sb11.toString());
        StringBuilder sb12 = new StringBuilder();
        sb12.append(mnVar.on / 1000);
        String strReplaceAll12 = strReplaceAll11.replaceAll("__END_TS__", sb12.toString());
        StringBuilder sb13 = new StringBuilder();
        sb13.append(mnVar.on);
        String strReplaceAll13 = strReplaceAll12.replaceAll("__END_TS_MSEC__", sb13.toString());
        StringBuilder sb14 = new StringBuilder();
        sb14.append(mnVar.m0 / 1000);
        String strReplaceAll14 = strReplaceAll13.replaceAll("\\{__PLAY_SEC__\\}", sb14.toString());
        StringBuilder sb15 = new StringBuilder();
        sb15.append(mnVar.m0);
        return strReplaceAll14.replaceAll("\\{__PLAY_MSEC__\\}", sb15.toString());
    }

    private static String o(String str, com.thinkup.basead.o0.m mVar) {
        String str2 = mVar.o;
        if (str2 == null) {
            str2 = "";
        }
        String strReplaceAll = str.replaceAll("\\{__CLICK_ID__\\}", str2);
        int i = mVar.m;
        return i > 0 ? str.replaceAll("__DP_APP_INSTALL__", String.valueOf(i)) : strReplaceAll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0a23  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0a2c  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0a3a  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0a3d  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0a5a  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0ac4  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0b69  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0b90  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0ba8  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0bb6  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0bcc  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String o(java.lang.String r35, com.thinkup.basead.o0.mm r36, com.thinkup.core.common.on.ooo r37, boolean r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3038
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.m.mm.o(java.lang.String, com.thinkup.basead.o0.mm, com.thinkup.core.common.on.ooo, boolean):java.lang.String");
    }

    private static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return new JSONObject(str).length() <= 0;
    }

    private static String o(com.thinkup.basead.m.oo.m mVar, String str, String str2) {
        return mVar != null ? mVar.o(str, str2) : str2;
    }
}
