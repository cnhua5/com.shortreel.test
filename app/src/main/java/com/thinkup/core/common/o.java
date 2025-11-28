package com.thinkup.core.common;

import android.content.Context;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.MediationBidManager;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0mn;
import com.thinkup.core.common.on.o0mo;
import com.thinkup.core.common.on.o0o0;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.on.ono;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.moo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o {
    private static volatile o o;
    private final String m = getClass().getSimpleName();
    private ConcurrentHashMap<String, List<com.thinkup.core.common.on.o>> n = new ConcurrentHashMap<>(2);
    private ConcurrentHashMap<String, o0mn> o0 = new ConcurrentHashMap<>(2);

    /* renamed from: com.thinkup.core.common.o$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ com.thinkup.core.common.on.n0 m;
        final /* synthetic */ com.thinkup.core.common.on.o n;
        final /* synthetic */ Context o;
        final /* synthetic */ TUBaseAdAdapter o0;

        public AnonymousClass1(Context context, com.thinkup.core.common.on.n0 n0Var, com.thinkup.core.common.on.o oVar, TUBaseAdAdapter tUBaseAdAdapter) {
            context = context;
            n0Var = n0Var;
            oVar = oVar;
            tUBaseAdAdapter = tUBaseAdAdapter;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.o.o.o(context);
            com.thinkup.core.common.on.n0 n0Var = n0Var;
            com.thinkup.core.o.o.o(n0Var, n0Var.oon0(), n0Var.oomm(), n0Var.mon());
            com.thinkup.core.o.o0.o();
            n0Var.oomm();
            com.thinkup.core.o.o0.o();
            n0Var.oomm();
            n0Var.mon();
            o.this.o(oVar);
            o.this.m(oVar);
            MediationBidManager mediationBidManagerM = com.thinkup.core.m.n.o().m();
            if (mediationBidManagerM != null) {
                mediationBidManagerM.notifyWinnerDisplay(n0Var.oomm(), tUBaseAdAdapter.getUnitGroupInfo());
            }
        }
    }

    private o() {
    }

    public static o o() {
        if (o == null) {
            synchronized (o.class) {
                try {
                    if (o == null) {
                        o = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    public final void m(String str) {
        synchronized (ooo.o().o(str)) {
            try {
                List<com.thinkup.core.common.on.o> list = this.n.get(str);
                if (list != null) {
                    Collections.sort(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(String str) {
        o(str, -1, true, 2);
    }

    public final void m(com.thinkup.core.common.on.o oVar) {
        if (oVar == null) {
            return;
        }
        String strOomm = oVar.mo().oomm();
        synchronized (ooo.o().o(strOomm)) {
            try {
                List<com.thinkup.core.common.on.o> list = this.n.get(strOomm);
                if (list != null) {
                    list.remove(oVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static com.thinkup.core.common.on.o o(TUBaseAdAdapter tUBaseAdAdapter, long j) {
        com.thinkup.core.common.on.o oVar = new com.thinkup.core.common.on.o();
        oVar.o(tUBaseAdAdapter);
        oVar.n(System.currentTimeMillis());
        oVar.m(j);
        oVar.o(tUBaseAdAdapter.getUnitGroupInfo().mom());
        return oVar;
    }

    private static boolean o(String str, int i, TUBaseAdAdapter tUBaseAdAdapter) {
        List<com.thinkup.core.common.on.o> listO;
        int size;
        if (i == -1 || (listO = o().o(str)) == null || listO.isEmpty() || (size = listO.size()) < i) {
            return true;
        }
        if (com.thinkup.core.common.ooo.n0.o(tUBaseAdAdapter.getUnitGroupInfo(), listO.get(size - 1).nn()) != -1) {
            return false;
        }
        int i2 = i - 2;
        Math.max(i2, -1);
        o().o(str, Math.max(i2, -1), false, 11);
        return true;
    }

    private static void m(String str, o0mm o0mmVar) {
        if (o0mmVar == null) {
            return;
        }
        o0mmVar.onn();
        o0mmVar.oom();
        o0mmVar.n0();
        int iOom = o0mmVar.oom();
        if (iOom != 3) {
            if (iOom == 4) {
                com.thinkup.core.basead.m.o();
                Context contextOn = com.thinkup.core.common.n.o0n.m().on();
                com.thinkup.core.basead.m.o();
                com.thinkup.core.basead.m.m(contextOn, com.thinkup.core.basead.m.o(str, o0mmVar.onn(), o0mmVar.n0()));
                return;
            }
            if (iOom != 7) {
                return;
            }
        }
        on0 on0VarN0o = o0mmVar.n0o();
        com.thinkup.core.common.o.n.o().o(str, o0mmVar.onn());
        if (on0VarN0o == null || TextUtils.isEmpty(on0VarN0o.token)) {
            return;
        }
        com.thinkup.core.common.o.o.o().m(com.thinkup.core.common.n.o0n.m().on(), on0VarN0o.token);
    }

    private List<com.thinkup.core.common.on.o> o(String str, TUBaseAdAdapter tUBaseAdAdapter, List<? extends BaseAd> list, long j) {
        o0mm unitGroupInfo = tUBaseAdAdapter.getUnitGroupInfo();
        com.thinkup.core.common.on.n0 trackingInfo = tUBaseAdAdapter.getTrackingInfo();
        String strO = o(str, tUBaseAdAdapter.getUnitGroupInfo().onn());
        o0mn o0mnVar = this.o0.get(strO);
        if (o0mnVar == null) {
            o0mnVar = new o0mn(str, unitGroupInfo.onn());
            this.o0.put(strO, o0mnVar);
        }
        o0mnVar.o(unitGroupInfo.oo0m());
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (BaseAd baseAd : list) {
                baseAd.setTrackingInfo(tUBaseAdAdapter.getTrackingInfo().nmm());
                com.thinkup.core.common.on.o oVarO = o(tUBaseAdAdapter, j);
                oVarO.o(baseAd);
                arrayList.add(oVarO);
            }
            o0mnVar.o(trackingInfo.oomn(), new o0o0(trackingInfo.oomn(), arrayList));
        } else {
            arrayList.add(o(tUBaseAdAdapter, j));
            o0mnVar.o(trackingInfo.oomn(), new o0o0(trackingInfo.oomn(), arrayList));
        }
        if (arrayList.size() == 0) {
            return arrayList;
        }
        o(str, arrayList);
        return arrayList;
    }

    private void o(String str, List<com.thinkup.core.common.on.o> list) {
        synchronized (ooo.o().o(str)) {
            try {
                List<com.thinkup.core.common.on.o> listSynchronizedList = this.n.get(str);
                if (listSynchronizedList == null) {
                    listSynchronizedList = Collections.synchronizedList(new ArrayList());
                    this.n.put(str, listSynchronizedList);
                }
                if (listSynchronizedList.size() == 0) {
                    listSynchronizedList.addAll(list);
                } else {
                    int i = 0;
                    o0mm unitGroupInfo = list.get(0).oo().getUnitGroupInfo();
                    while (true) {
                        if (i < listSynchronizedList.size()) {
                            o0mm unitGroupInfo2 = listSynchronizedList.get(i).oo().getUnitGroupInfo();
                            int iM = com.thinkup.core.common.ooo.n0.m(unitGroupInfo, unitGroupInfo2);
                            if (iM < 0) {
                                listSynchronizedList.addAll(i, list);
                                break;
                            }
                            if (iM == 0 && unitGroupInfo.oo00() < unitGroupInfo2.oo00()) {
                                listSynchronizedList.addAll(i, list);
                                break;
                            } else {
                                if (i == listSynchronizedList.size() - 1) {
                                    listSynchronizedList.addAll(list);
                                    break;
                                }
                                i++;
                            }
                        } else {
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List<com.thinkup.core.common.on.o> o(String str) {
        List<com.thinkup.core.common.on.o> list = this.n.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        Object objO = ooo.o().o(str);
        ArrayList arrayList = new ArrayList();
        synchronized (objO) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public final com.thinkup.core.common.on.o o(Context context, String str) {
        synchronized (ooo.o().o(str)) {
            List<com.thinkup.core.common.on.o> listO = o(context, str, false, false, false, (ono) null);
            if (listO == null || listO.size() <= 0) {
                return null;
            }
            return listO.get(0);
        }
    }

    public final com.thinkup.core.common.on.o o(Context context, String str, boolean z, boolean z2, ono onoVar) {
        synchronized (ooo.o().o(str)) {
            List<com.thinkup.core.common.on.o> listO = o(context, str, z, z2, false, onoVar);
            if (listO == null || listO.size() <= 0) {
                return null;
            }
            return listO.get(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:438:0x01be A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, all -> 0x03ba, blocks: (B:372:0x001b, B:377:0x0029, B:380:0x0034, B:382:0x003b, B:384:0x004d, B:386:0x004f, B:388:0x0076, B:390:0x007c, B:391:0x0089, B:393:0x008f, B:395:0x0097, B:484:0x0370, B:396:0x00a4, B:400:0x00c5, B:402:0x00ce, B:403:0x00e3, B:407:0x00f6, B:409:0x0101, B:411:0x0116, B:413:0x011c, B:415:0x012a, B:419:0x0142, B:421:0x0148, B:423:0x0156, B:425:0x016a, B:427:0x0174, B:429:0x017f, B:431:0x0185, B:433:0x018b, B:435:0x0199, B:436:0x01ab, B:438:0x01be, B:440:0x01d0, B:442:0x01d4, B:444:0x01dd, B:446:0x01ff, B:450:0x020d, B:452:0x025d, B:455:0x0287, B:457:0x029d, B:459:0x02b0, B:462:0x02bb, B:464:0x02c1, B:466:0x02cb, B:467:0x02ea, B:460:0x02b4, B:469:0x02ec, B:472:0x030d, B:474:0x0336, B:476:0x033f, B:477:0x0342, B:479:0x0348, B:480:0x0353, B:482:0x035a, B:483:0x0369, B:485:0x0384, B:499:0x03bf, B:503:0x03d8, B:511:0x040a, B:513:0x0412, B:506:0x03eb, B:508:0x03f3, B:514:0x0415, B:517:0x041a, B:519:0x042d, B:521:0x0432, B:522:0x045f, B:526:0x0470, B:533:0x0484, B:535:0x04a2, B:537:0x04a8, B:540:0x04b1, B:543:0x04b9, B:545:0x04c7, B:546:0x04cb, B:548:0x04d1, B:550:0x04dd, B:555:0x04eb, B:557:0x04f3, B:565:0x0529, B:567:0x052f, B:660:0x0707, B:662:0x070e, B:666:0x073b, B:672:0x0763, B:673:0x0771, B:650:0x06f0, B:559:0x0508, B:561:0x0510, B:529:0x0479, B:488:0x0398, B:490:0x039e, B:492:0x03ae, B:494:0x03b6), top: B:686:0x001b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:444:0x01dd A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, all -> 0x03ba, blocks: (B:372:0x001b, B:377:0x0029, B:380:0x0034, B:382:0x003b, B:384:0x004d, B:386:0x004f, B:388:0x0076, B:390:0x007c, B:391:0x0089, B:393:0x008f, B:395:0x0097, B:484:0x0370, B:396:0x00a4, B:400:0x00c5, B:402:0x00ce, B:403:0x00e3, B:407:0x00f6, B:409:0x0101, B:411:0x0116, B:413:0x011c, B:415:0x012a, B:419:0x0142, B:421:0x0148, B:423:0x0156, B:425:0x016a, B:427:0x0174, B:429:0x017f, B:431:0x0185, B:433:0x018b, B:435:0x0199, B:436:0x01ab, B:438:0x01be, B:440:0x01d0, B:442:0x01d4, B:444:0x01dd, B:446:0x01ff, B:450:0x020d, B:452:0x025d, B:455:0x0287, B:457:0x029d, B:459:0x02b0, B:462:0x02bb, B:464:0x02c1, B:466:0x02cb, B:467:0x02ea, B:460:0x02b4, B:469:0x02ec, B:472:0x030d, B:474:0x0336, B:476:0x033f, B:477:0x0342, B:479:0x0348, B:480:0x0353, B:482:0x035a, B:483:0x0369, B:485:0x0384, B:499:0x03bf, B:503:0x03d8, B:511:0x040a, B:513:0x0412, B:506:0x03eb, B:508:0x03f3, B:514:0x0415, B:517:0x041a, B:519:0x042d, B:521:0x0432, B:522:0x045f, B:526:0x0470, B:533:0x0484, B:535:0x04a2, B:537:0x04a8, B:540:0x04b1, B:543:0x04b9, B:545:0x04c7, B:546:0x04cb, B:548:0x04d1, B:550:0x04dd, B:555:0x04eb, B:557:0x04f3, B:565:0x0529, B:567:0x052f, B:660:0x0707, B:662:0x070e, B:666:0x073b, B:672:0x0763, B:673:0x0771, B:650:0x06f0, B:559:0x0508, B:561:0x0510, B:529:0x0479, B:488:0x0398, B:490:0x039e, B:492:0x03ae, B:494:0x03b6), top: B:686:0x001b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x01ff A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, all -> 0x03ba, blocks: (B:372:0x001b, B:377:0x0029, B:380:0x0034, B:382:0x003b, B:384:0x004d, B:386:0x004f, B:388:0x0076, B:390:0x007c, B:391:0x0089, B:393:0x008f, B:395:0x0097, B:484:0x0370, B:396:0x00a4, B:400:0x00c5, B:402:0x00ce, B:403:0x00e3, B:407:0x00f6, B:409:0x0101, B:411:0x0116, B:413:0x011c, B:415:0x012a, B:419:0x0142, B:421:0x0148, B:423:0x0156, B:425:0x016a, B:427:0x0174, B:429:0x017f, B:431:0x0185, B:433:0x018b, B:435:0x0199, B:436:0x01ab, B:438:0x01be, B:440:0x01d0, B:442:0x01d4, B:444:0x01dd, B:446:0x01ff, B:450:0x020d, B:452:0x025d, B:455:0x0287, B:457:0x029d, B:459:0x02b0, B:462:0x02bb, B:464:0x02c1, B:466:0x02cb, B:467:0x02ea, B:460:0x02b4, B:469:0x02ec, B:472:0x030d, B:474:0x0336, B:476:0x033f, B:477:0x0342, B:479:0x0348, B:480:0x0353, B:482:0x035a, B:483:0x0369, B:485:0x0384, B:499:0x03bf, B:503:0x03d8, B:511:0x040a, B:513:0x0412, B:506:0x03eb, B:508:0x03f3, B:514:0x0415, B:517:0x041a, B:519:0x042d, B:521:0x0432, B:522:0x045f, B:526:0x0470, B:533:0x0484, B:535:0x04a2, B:537:0x04a8, B:540:0x04b1, B:543:0x04b9, B:545:0x04c7, B:546:0x04cb, B:548:0x04d1, B:550:0x04dd, B:555:0x04eb, B:557:0x04f3, B:565:0x0529, B:567:0x052f, B:660:0x0707, B:662:0x070e, B:666:0x073b, B:672:0x0763, B:673:0x0771, B:650:0x06f0, B:559:0x0508, B:561:0x0510, B:529:0x0479, B:488:0x0398, B:490:0x039e, B:492:0x03ae, B:494:0x03b6), top: B:686:0x001b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:460:0x02b4 A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, all -> 0x03ba, blocks: (B:372:0x001b, B:377:0x0029, B:380:0x0034, B:382:0x003b, B:384:0x004d, B:386:0x004f, B:388:0x0076, B:390:0x007c, B:391:0x0089, B:393:0x008f, B:395:0x0097, B:484:0x0370, B:396:0x00a4, B:400:0x00c5, B:402:0x00ce, B:403:0x00e3, B:407:0x00f6, B:409:0x0101, B:411:0x0116, B:413:0x011c, B:415:0x012a, B:419:0x0142, B:421:0x0148, B:423:0x0156, B:425:0x016a, B:427:0x0174, B:429:0x017f, B:431:0x0185, B:433:0x018b, B:435:0x0199, B:436:0x01ab, B:438:0x01be, B:440:0x01d0, B:442:0x01d4, B:444:0x01dd, B:446:0x01ff, B:450:0x020d, B:452:0x025d, B:455:0x0287, B:457:0x029d, B:459:0x02b0, B:462:0x02bb, B:464:0x02c1, B:466:0x02cb, B:467:0x02ea, B:460:0x02b4, B:469:0x02ec, B:472:0x030d, B:474:0x0336, B:476:0x033f, B:477:0x0342, B:479:0x0348, B:480:0x0353, B:482:0x035a, B:483:0x0369, B:485:0x0384, B:499:0x03bf, B:503:0x03d8, B:511:0x040a, B:513:0x0412, B:506:0x03eb, B:508:0x03f3, B:514:0x0415, B:517:0x041a, B:519:0x042d, B:521:0x0432, B:522:0x045f, B:526:0x0470, B:533:0x0484, B:535:0x04a2, B:537:0x04a8, B:540:0x04b1, B:543:0x04b9, B:545:0x04c7, B:546:0x04cb, B:548:0x04d1, B:550:0x04dd, B:555:0x04eb, B:557:0x04f3, B:565:0x0529, B:567:0x052f, B:660:0x0707, B:662:0x070e, B:666:0x073b, B:672:0x0763, B:673:0x0771, B:650:0x06f0, B:559:0x0508, B:561:0x0510, B:529:0x0479, B:488:0x0398, B:490:0x039e, B:492:0x03ae, B:494:0x03b6), top: B:686:0x001b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:470:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x030d A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, all -> 0x03ba, blocks: (B:372:0x001b, B:377:0x0029, B:380:0x0034, B:382:0x003b, B:384:0x004d, B:386:0x004f, B:388:0x0076, B:390:0x007c, B:391:0x0089, B:393:0x008f, B:395:0x0097, B:484:0x0370, B:396:0x00a4, B:400:0x00c5, B:402:0x00ce, B:403:0x00e3, B:407:0x00f6, B:409:0x0101, B:411:0x0116, B:413:0x011c, B:415:0x012a, B:419:0x0142, B:421:0x0148, B:423:0x0156, B:425:0x016a, B:427:0x0174, B:429:0x017f, B:431:0x0185, B:433:0x018b, B:435:0x0199, B:436:0x01ab, B:438:0x01be, B:440:0x01d0, B:442:0x01d4, B:444:0x01dd, B:446:0x01ff, B:450:0x020d, B:452:0x025d, B:455:0x0287, B:457:0x029d, B:459:0x02b0, B:462:0x02bb, B:464:0x02c1, B:466:0x02cb, B:467:0x02ea, B:460:0x02b4, B:469:0x02ec, B:472:0x030d, B:474:0x0336, B:476:0x033f, B:477:0x0342, B:479:0x0348, B:480:0x0353, B:482:0x035a, B:483:0x0369, B:485:0x0384, B:499:0x03bf, B:503:0x03d8, B:511:0x040a, B:513:0x0412, B:506:0x03eb, B:508:0x03f3, B:514:0x0415, B:517:0x041a, B:519:0x042d, B:521:0x0432, B:522:0x045f, B:526:0x0470, B:533:0x0484, B:535:0x04a2, B:537:0x04a8, B:540:0x04b1, B:543:0x04b9, B:545:0x04c7, B:546:0x04cb, B:548:0x04d1, B:550:0x04dd, B:555:0x04eb, B:557:0x04f3, B:565:0x0529, B:567:0x052f, B:660:0x0707, B:662:0x070e, B:666:0x073b, B:672:0x0763, B:673:0x0771, B:650:0x06f0, B:559:0x0508, B:561:0x0510, B:529:0x0479, B:488:0x0398, B:490:0x039e, B:492:0x03ae, B:494:0x03b6), top: B:686:0x001b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x033f A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, all -> 0x03ba, blocks: (B:372:0x001b, B:377:0x0029, B:380:0x0034, B:382:0x003b, B:384:0x004d, B:386:0x004f, B:388:0x0076, B:390:0x007c, B:391:0x0089, B:393:0x008f, B:395:0x0097, B:484:0x0370, B:396:0x00a4, B:400:0x00c5, B:402:0x00ce, B:403:0x00e3, B:407:0x00f6, B:409:0x0101, B:411:0x0116, B:413:0x011c, B:415:0x012a, B:419:0x0142, B:421:0x0148, B:423:0x0156, B:425:0x016a, B:427:0x0174, B:429:0x017f, B:431:0x0185, B:433:0x018b, B:435:0x0199, B:436:0x01ab, B:438:0x01be, B:440:0x01d0, B:442:0x01d4, B:444:0x01dd, B:446:0x01ff, B:450:0x020d, B:452:0x025d, B:455:0x0287, B:457:0x029d, B:459:0x02b0, B:462:0x02bb, B:464:0x02c1, B:466:0x02cb, B:467:0x02ea, B:460:0x02b4, B:469:0x02ec, B:472:0x030d, B:474:0x0336, B:476:0x033f, B:477:0x0342, B:479:0x0348, B:480:0x0353, B:482:0x035a, B:483:0x0369, B:485:0x0384, B:499:0x03bf, B:503:0x03d8, B:511:0x040a, B:513:0x0412, B:506:0x03eb, B:508:0x03f3, B:514:0x0415, B:517:0x041a, B:519:0x042d, B:521:0x0432, B:522:0x045f, B:526:0x0470, B:533:0x0484, B:535:0x04a2, B:537:0x04a8, B:540:0x04b1, B:543:0x04b9, B:545:0x04c7, B:546:0x04cb, B:548:0x04d1, B:550:0x04dd, B:555:0x04eb, B:557:0x04f3, B:565:0x0529, B:567:0x052f, B:660:0x0707, B:662:0x070e, B:666:0x073b, B:672:0x0763, B:673:0x0771, B:650:0x06f0, B:559:0x0508, B:561:0x0510, B:529:0x0479, B:488:0x0398, B:490:0x039e, B:492:0x03ae, B:494:0x03b6), top: B:686:0x001b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0348 A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, all -> 0x03ba, blocks: (B:372:0x001b, B:377:0x0029, B:380:0x0034, B:382:0x003b, B:384:0x004d, B:386:0x004f, B:388:0x0076, B:390:0x007c, B:391:0x0089, B:393:0x008f, B:395:0x0097, B:484:0x0370, B:396:0x00a4, B:400:0x00c5, B:402:0x00ce, B:403:0x00e3, B:407:0x00f6, B:409:0x0101, B:411:0x0116, B:413:0x011c, B:415:0x012a, B:419:0x0142, B:421:0x0148, B:423:0x0156, B:425:0x016a, B:427:0x0174, B:429:0x017f, B:431:0x0185, B:433:0x018b, B:435:0x0199, B:436:0x01ab, B:438:0x01be, B:440:0x01d0, B:442:0x01d4, B:444:0x01dd, B:446:0x01ff, B:450:0x020d, B:452:0x025d, B:455:0x0287, B:457:0x029d, B:459:0x02b0, B:462:0x02bb, B:464:0x02c1, B:466:0x02cb, B:467:0x02ea, B:460:0x02b4, B:469:0x02ec, B:472:0x030d, B:474:0x0336, B:476:0x033f, B:477:0x0342, B:479:0x0348, B:480:0x0353, B:482:0x035a, B:483:0x0369, B:485:0x0384, B:499:0x03bf, B:503:0x03d8, B:511:0x040a, B:513:0x0412, B:506:0x03eb, B:508:0x03f3, B:514:0x0415, B:517:0x041a, B:519:0x042d, B:521:0x0432, B:522:0x045f, B:526:0x0470, B:533:0x0484, B:535:0x04a2, B:537:0x04a8, B:540:0x04b1, B:543:0x04b9, B:545:0x04c7, B:546:0x04cb, B:548:0x04d1, B:550:0x04dd, B:555:0x04eb, B:557:0x04f3, B:565:0x0529, B:567:0x052f, B:660:0x0707, B:662:0x070e, B:666:0x073b, B:672:0x0763, B:673:0x0771, B:650:0x06f0, B:559:0x0508, B:561:0x0510, B:529:0x0479, B:488:0x0398, B:490:0x039e, B:492:0x03ae, B:494:0x03b6), top: B:686:0x001b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:482:0x035a A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, all -> 0x03ba, blocks: (B:372:0x001b, B:377:0x0029, B:380:0x0034, B:382:0x003b, B:384:0x004d, B:386:0x004f, B:388:0x0076, B:390:0x007c, B:391:0x0089, B:393:0x008f, B:395:0x0097, B:484:0x0370, B:396:0x00a4, B:400:0x00c5, B:402:0x00ce, B:403:0x00e3, B:407:0x00f6, B:409:0x0101, B:411:0x0116, B:413:0x011c, B:415:0x012a, B:419:0x0142, B:421:0x0148, B:423:0x0156, B:425:0x016a, B:427:0x0174, B:429:0x017f, B:431:0x0185, B:433:0x018b, B:435:0x0199, B:436:0x01ab, B:438:0x01be, B:440:0x01d0, B:442:0x01d4, B:444:0x01dd, B:446:0x01ff, B:450:0x020d, B:452:0x025d, B:455:0x0287, B:457:0x029d, B:459:0x02b0, B:462:0x02bb, B:464:0x02c1, B:466:0x02cb, B:467:0x02ea, B:460:0x02b4, B:469:0x02ec, B:472:0x030d, B:474:0x0336, B:476:0x033f, B:477:0x0342, B:479:0x0348, B:480:0x0353, B:482:0x035a, B:483:0x0369, B:485:0x0384, B:499:0x03bf, B:503:0x03d8, B:511:0x040a, B:513:0x0412, B:506:0x03eb, B:508:0x03f3, B:514:0x0415, B:517:0x041a, B:519:0x042d, B:521:0x0432, B:522:0x045f, B:526:0x0470, B:533:0x0484, B:535:0x04a2, B:537:0x04a8, B:540:0x04b1, B:543:0x04b9, B:545:0x04c7, B:546:0x04cb, B:548:0x04d1, B:550:0x04dd, B:555:0x04eb, B:557:0x04f3, B:565:0x0529, B:567:0x052f, B:660:0x0707, B:662:0x070e, B:666:0x073b, B:672:0x0763, B:673:0x0771, B:650:0x06f0, B:559:0x0508, B:561:0x0510, B:529:0x0479, B:488:0x0398, B:490:0x039e, B:492:0x03ae, B:494:0x03b6), top: B:686:0x001b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:555:0x04eb A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, all -> 0x03ba, blocks: (B:372:0x001b, B:377:0x0029, B:380:0x0034, B:382:0x003b, B:384:0x004d, B:386:0x004f, B:388:0x0076, B:390:0x007c, B:391:0x0089, B:393:0x008f, B:395:0x0097, B:484:0x0370, B:396:0x00a4, B:400:0x00c5, B:402:0x00ce, B:403:0x00e3, B:407:0x00f6, B:409:0x0101, B:411:0x0116, B:413:0x011c, B:415:0x012a, B:419:0x0142, B:421:0x0148, B:423:0x0156, B:425:0x016a, B:427:0x0174, B:429:0x017f, B:431:0x0185, B:433:0x018b, B:435:0x0199, B:436:0x01ab, B:438:0x01be, B:440:0x01d0, B:442:0x01d4, B:444:0x01dd, B:446:0x01ff, B:450:0x020d, B:452:0x025d, B:455:0x0287, B:457:0x029d, B:459:0x02b0, B:462:0x02bb, B:464:0x02c1, B:466:0x02cb, B:467:0x02ea, B:460:0x02b4, B:469:0x02ec, B:472:0x030d, B:474:0x0336, B:476:0x033f, B:477:0x0342, B:479:0x0348, B:480:0x0353, B:482:0x035a, B:483:0x0369, B:485:0x0384, B:499:0x03bf, B:503:0x03d8, B:511:0x040a, B:513:0x0412, B:506:0x03eb, B:508:0x03f3, B:514:0x0415, B:517:0x041a, B:519:0x042d, B:521:0x0432, B:522:0x045f, B:526:0x0470, B:533:0x0484, B:535:0x04a2, B:537:0x04a8, B:540:0x04b1, B:543:0x04b9, B:545:0x04c7, B:546:0x04cb, B:548:0x04d1, B:550:0x04dd, B:555:0x04eb, B:557:0x04f3, B:565:0x0529, B:567:0x052f, B:660:0x0707, B:662:0x070e, B:666:0x073b, B:672:0x0763, B:673:0x0771, B:650:0x06f0, B:559:0x0508, B:561:0x0510, B:529:0x0479, B:488:0x0398, B:490:0x039e, B:492:0x03ae, B:494:0x03b6), top: B:686:0x001b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x06e2 A[Catch: all -> 0x0702, TRY_LEAVE, TryCatch #0 {all -> 0x0702, blocks: (B:636:0x069f, B:638:0x06a7, B:640:0x06ab, B:642:0x06b4, B:646:0x06e2, B:643:0x06d4), top: B:684:0x069f }] */
    /* JADX WARN: Removed duplicated region for block: B:653:0x06f5 A[PHI: r10 r11 r31 r48
  0x06f5: PHI (r10v9 java.util.Map<java.lang.String, java.lang.Object>) = (r10v11 java.util.Map<java.lang.String, java.lang.Object>), (r10v13 java.util.Map<java.lang.String, java.lang.Object>) binds: [B:682:0x06f5, B:612:0x0610] A[DONT_GENERATE, DONT_INLINE]
  0x06f5: PHI (r11v5 java.lang.String) = (r11v7 java.lang.String), (r11v9 java.lang.String) binds: [B:682:0x06f5, B:612:0x0610] A[DONT_GENERATE, DONT_INLINE]
  0x06f5: PHI (r31v9 com.thinkup.core.o0.n0) = (r31v11 com.thinkup.core.o0.n0), (r31v13 com.thinkup.core.o0.n0) binds: [B:682:0x06f5, B:612:0x0610] A[DONT_GENERATE, DONT_INLINE]
  0x06f5: PHI (r48v7 com.thinkup.core.common.om) = (r48v9 com.thinkup.core.common.om), (r48v11 com.thinkup.core.common.om) binds: [B:682:0x06f5, B:612:0x0610] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:655:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x075d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.thinkup.core.common.on.o> o(android.content.Context r44, java.lang.String r45, boolean r46, boolean r47, boolean r48, com.thinkup.core.common.on.ono r49) {
        /*
            Method dump skipped, instructions count: 1932
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o.o(android.content.Context, java.lang.String, boolean, boolean, boolean, com.thinkup.core.common.on.ono):java.util.List");
    }

    private static boolean o(JSONArray jSONArray, TUAdInfo tUAdInfo, com.thinkup.core.common.on.o oVar) {
        if (tUAdInfo != null && (tUAdInfo instanceof com.thinkup.core.common.n.mn)) {
            if (!o((com.thinkup.core.common.n.mn) tUAdInfo, oVar)) {
                o(jSONArray, -1, oVar.mo().mon(), oVar.mo().n0n(), "", false, 7);
                oVar.toString();
                return false;
            }
            oVar.mo().o00n();
            oVar.toString();
        }
        return true;
    }

    private static boolean o(com.thinkup.core.common.on.o oVar, JSONArray jSONArray, List<String> list, List<String> list2, com.thinkup.core.common.on.o oVar2, TUAdInfo tUAdInfo) {
        com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
        if (!com.thinkup.core.common.ooo.o00.o(list, "66")) {
            o(jSONArray, -1, n0VarMo.mon(), n0VarMo.n0n(), "", false, 5);
            return false;
        }
        if (com.thinkup.core.common.ooo.o00.m(list2, "66")) {
            o(jSONArray, -1, n0VarMo.mon(), n0VarMo.n0n(), "", false, 6);
            return false;
        }
        if (oVar2 != null) {
            if (TextUtils.equals(oVar2.mo().oomn(), n0VarMo.oomn()) && TextUtils.equals(oVar2.mo().mon(), n0VarMo.mon())) {
                n0VarMo.o00n();
                oVar.toString();
                return true;
            }
            o(jSONArray, -1, n0VarMo.mon(), n0VarMo.n0n(), "", false, 7);
            oVar.toString();
            oVar2.toString();
            return false;
        }
        if (oVar2 != null || tUAdInfo == null || !(tUAdInfo instanceof com.thinkup.core.common.n.mn)) {
            return true;
        }
        if (o((com.thinkup.core.common.n.mn) tUAdInfo, oVar)) {
            n0VarMo.o00n();
            tUAdInfo.toString();
            return true;
        }
        o(jSONArray, -1, n0VarMo.mon(), n0VarMo.n0n(), "", false, 7);
        oVar.toString();
        tUAdInfo.toString();
        return false;
    }

    private static boolean o(com.thinkup.core.common.n.mn mnVar, com.thinkup.core.common.on.o oVar) {
        if (mnVar != null && oVar != null) {
            String requestId = mnVar.getRequestId();
            String adsourceId = mnVar.getAdsourceId();
            com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
            if (TextUtils.equals(requestId, n0VarMo.oomn()) && TextUtils.equals(adsourceId, n0VarMo.mon())) {
                return true;
            }
        }
        return false;
    }

    private static void o(TUBaseAdAdapter tUBaseAdAdapter, String str, String str2, com.thinkup.core.o0.n0 n0Var, o0mm o0mmVar, Map<String, Object> map, ono onoVar) {
        Map<String, Object> mapM = ooo.o().m(str2);
        int[] iArr = {0};
        if (mapM.containsKey(o0mo.n0o)) {
            try {
                iArr[0] = ((Integer) mapM.get(o0mo.n0o)).intValue();
            } catch (Throwable unused) {
            }
        }
        com.thinkup.core.common.on.n0 n0VarO = mo0.o(str, str2, n0Var, 0, iArr[0], map, null, 0, onoVar != null ? onoVar.o0() : null);
        mo0.o(n0VarO, o0mmVar, 0, true);
        mo0.o(tUBaseAdAdapter, n0VarO, o0mmVar);
        n0VarO.oo0 = 3;
        n0VarO.no(moo.o(o0mmVar, (TUBaseAdAdapter) null));
        tUBaseAdAdapter.setRefresh(false);
    }

    private static void o(JSONArray jSONArray, int i, String str, int i2, String str2, boolean z, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, i);
            jSONObject.put("unit_id", str);
            jSONObject.put("nw_firm_id", i2);
            jSONObject.put("nw_ver", str2);
            jSONObject.put("result", z ? 1 : 0);
            if (i3 != -1) {
                jSONObject.put("reason", i3);
            }
        } catch (Throwable th) {
            o("checkCache failed in addCheckObjectInfo.", th);
        }
        jSONArray.put(jSONObject);
    }

    public final void o(com.thinkup.core.common.on.o oVar) {
        if (oVar == null) {
            return;
        }
        com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
        m(n0VarMo.oomm(), oVar.oo().getUnitGroupInfo());
        o0mn o0mnVar = this.o0.get(o(n0VarMo.oomm(), n0VarMo.mon()));
        if (o0mnVar == null) {
            return;
        }
        o0mnVar.o(oVar);
    }

    public final void o(String str, o0mm o0mmVar, String str2) {
        synchronized (ooo.o().o(str)) {
            List<com.thinkup.core.common.on.o> list = this.n.get(str);
            if (list != null) {
                for (com.thinkup.core.common.on.o oVar : list) {
                    if (TextUtils.equals(oVar.mo().mon(), o0mmVar.onn()) && TextUtils.equals(oVar.mo().oomn(), str2)) {
                        o(oVar);
                        m(oVar);
                        oVar.no();
                        return;
                    }
                }
            }
        }
    }

    private void o(String str, int i) {
        o(str, i, true, 7);
    }

    public final void o(String str, List<TUAdInfo> list, boolean z, int i) {
        if (TextUtils.isEmpty(str) || list == null || list.size() == 0) {
            return;
        }
        list.toString();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String sharedPlacementId = null;
        for (TUAdInfo tUAdInfo : list) {
            if (tUAdInfo != null) {
                if (tUAdInfo.getPlacementType() == 2) {
                    if (sharedPlacementId == null) {
                        sharedPlacementId = tUAdInfo.getSharedPlacementId();
                    }
                    if (z) {
                        arrayList.add(tUAdInfo);
                    }
                } else {
                    arrayList2.add(tUAdInfo);
                }
            }
        }
        if (arrayList2.size() > 0) {
            o(str, arrayList2, i);
        }
        if (arrayList.size() > 0) {
            o(sharedPlacementId, arrayList, i);
        }
    }

    private void o(String str, List<TUAdInfo> list, int i) {
        synchronized (ooo.o().o(str)) {
            try {
                List<com.thinkup.core.common.on.o> list2 = this.n.get(str);
                if (list2 == null) {
                    return;
                }
                com.thinkup.core.common.on.n0 n0Var = null;
                for (int size = list.size() - 1; size >= 0; size--) {
                    TUAdInfo tUAdInfo = list.get(size);
                    if (tUAdInfo instanceof com.thinkup.core.common.n.mn) {
                        com.thinkup.core.common.n.mn mnVar = (com.thinkup.core.common.n.mn) tUAdInfo;
                        String requestId = mnVar.getRequestId();
                        String adsourceId = mnVar.getAdsourceId();
                        if (!TextUtils.isEmpty(requestId) && !TextUtils.isEmpty(adsourceId)) {
                            int size2 = list2.size() - 1;
                            while (true) {
                                if (size2 >= 0) {
                                    com.thinkup.core.common.on.o oVar = list2.get(size2);
                                    com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
                                    if (n0Var == null) {
                                        n0Var = n0VarMo;
                                    }
                                    if (TextUtils.equals(adsourceId, n0VarMo.mon()) && TextUtils.equals(requestId, n0VarMo.oomn())) {
                                        oVar.toString();
                                        list2.remove(size2);
                                        com.thinkup.core.m.o0.n.o(oVar, i);
                                        o(oVar);
                                        oVar.no();
                                        break;
                                    }
                                    size2--;
                                }
                            }
                        }
                    }
                }
                com.thinkup.core.common.oo0.oo.o(n0Var, i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(Context context, com.thinkup.core.common.on.o oVar) {
        TUBaseAdAdapter tUBaseAdAdapterOo = oVar.oo();
        com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
        o0mm unitGroupInfo = tUBaseAdAdapterOo != null ? tUBaseAdAdapterOo.getUnitGroupInfo() : null;
        if (n0VarMo != null) {
            String strOomm = n0VarMo.oomm();
            String strOomn = n0VarMo.oomn();
            om omVarO = ooo.o().o(strOomm, n0VarMo.oon0());
            if (omVarO != null) {
                omVarO.o(strOomn, unitGroupInfo != null ? com.thinkup.core.common.ooo.o00.o(unitGroupInfo) : AudioStats.AUDIO_AMPLITUDE_NONE, unitGroupInfo);
            } else {
                com.thinkup.core.common.oo0.oo.m("AdManage is null--Show", "Id:" + strOomm + "--format:" + n0VarMo.oon0() + "--adsource:" + n0VarMo.mon(), com.thinkup.core.common.n.o0n.m().o0m());
            }
            ooo.o().o(strOomm, strOomn, o(strOomm));
            com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.o.1
                final /* synthetic */ com.thinkup.core.common.on.n0 m;
                final /* synthetic */ com.thinkup.core.common.on.o n;
                final /* synthetic */ Context o;
                final /* synthetic */ TUBaseAdAdapter o0;

                public AnonymousClass1(Context context2, com.thinkup.core.common.on.n0 n0VarMo2, com.thinkup.core.common.on.o oVar2, TUBaseAdAdapter tUBaseAdAdapterOo2) {
                    context = context2;
                    n0Var = n0VarMo2;
                    oVar = oVar2;
                    tUBaseAdAdapter = tUBaseAdAdapterOo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    com.thinkup.core.o.o.o(context);
                    com.thinkup.core.common.on.n0 n0Var = n0Var;
                    com.thinkup.core.o.o.o(n0Var, n0Var.oon0(), n0Var.oomm(), n0Var.mon());
                    com.thinkup.core.o.o0.o();
                    n0Var.oomm();
                    com.thinkup.core.o.o0.o();
                    n0Var.oomm();
                    n0Var.mon();
                    o.this.o(oVar);
                    o.this.m(oVar);
                    MediationBidManager mediationBidManagerM = com.thinkup.core.m.n.o().m();
                    if (mediationBidManagerM != null) {
                        mediationBidManagerM.notifyWinnerDisplay(n0Var.oomm(), tUBaseAdAdapter.getUnitGroupInfo());
                    }
                }
            }, 2);
        }
    }

    public final o0mn o(String str, o0mm o0mmVar) {
        return this.o0.get(o(str, o0mmVar.onn()));
    }

    private static String o(String str, String str2) {
        return str + str2;
    }

    private static void o(String str, Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        sb.append(th.getMessage());
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append(stackTraceElement.toString() + "\n");
            }
        }
        com.thinkup.core.common.oo0.oo.m(str, sb.toString(), com.thinkup.core.common.n.o0n.m().o0m());
    }

    public final void o(String str, int i, boolean z, int i2) {
        List<TUAdInfo> listO;
        if (TextUtils.isEmpty(str) || com.thinkup.core.common.n.o0n.m().on() == null) {
            return;
        }
        com.thinkup.core.o0.n0 n0VarO = com.thinkup.core.o0.nm.o(com.thinkup.core.common.n.o0n.m().on()).o(str);
        String strValueOf = n0VarO != null ? String.valueOf(n0VarO.o0oo()) : null;
        if (TextUtils.isEmpty(strValueOf)) {
            return;
        }
        synchronized (ooo.o().o(str)) {
            try {
                if (this.n.get(str) == null) {
                    return;
                }
                om omVarO = om.o(com.thinkup.core.common.n.o0n.m().on(), str, strValueOf);
                if (omVarO != null) {
                    if (z) {
                        listO = omVarO.o(com.thinkup.core.common.n.o0n.m().on());
                    } else {
                        listO = omVarO.o(com.thinkup.core.common.n.o0n.m().on(), (ono) null);
                    }
                    if (listO != null && listO.size() != 0) {
                        if (i >= listO.size() - 1) {
                            return;
                        }
                        List<TUAdInfo> arrayList = new ArrayList<>();
                        if (i >= 0) {
                            while (true) {
                                i++;
                                if (i >= listO.size()) {
                                    break;
                                } else {
                                    arrayList.add(listO.get(i));
                                }
                            }
                        } else {
                            arrayList.addAll(listO);
                        }
                        o(str, arrayList, z, i2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List<com.thinkup.core.common.on.o> o(String str, TUBaseAdAdapter tUBaseAdAdapter, List<? extends BaseAd> list, long j, int i) {
        List<com.thinkup.core.common.on.o> listO;
        int size;
        if (i != -1 && (listO = o().o(str)) != null && !listO.isEmpty() && (size = listO.size()) >= i) {
            if (com.thinkup.core.common.ooo.n0.o(tUBaseAdAdapter.getUnitGroupInfo(), listO.get(size - 1).nn()) == -1) {
                int i2 = i - 2;
                Math.max(i2, -1);
                o().o(str, Math.max(i2, -1), false, 11);
            } else {
                com.thinkup.core.common.on.o oVarO = o(tUBaseAdAdapter, j);
                oVarO.no();
                com.thinkup.core.m.o0.n.o(oVarO, 11);
                com.thinkup.core.common.oo0.oo.m(oVarO.mo(), "2");
                return new ArrayList();
            }
        }
        return o(str, tUBaseAdAdapter, list, j);
    }
}
