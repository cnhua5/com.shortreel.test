package com.thinkup.basead.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.m00;
import com.thinkup.basead.exoplayer.m0.o0m;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.mo.m0;
import com.thinkup.basead.exoplayer.om0;
import com.thinkup.basead.exoplayer.onn;
import com.thinkup.basead.exoplayer.oo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes7.dex */
final class mn implements Handler.Callback, o0m.o, o0n.m, m0.o, om0.o, oo.o {
    public static final int m = 1;
    private static final int m0 = 3;
    private static final int mm = 5;
    private static final int mn = 6;
    private static final int mo = 4;
    public static final int n = 2;
    private static final int n0 = 7;
    private static final int nm = 9;
    private static final int nn = 10;
    private static final int no = 8;
    public static final int o = 0;
    private static final String o0 = "ExoPlayerImplInternal";
    private static final int o00 = 11;
    private static final int o0m = 13;
    private static final int o0n = 14;
    private static final int o0o = 12;
    private static final int om = 1;
    private static final long om0 = 500;
    private static final int on = 2;
    private static final int oo = 0;
    private static final int oo0 = 15;
    private static final int oom = 10;
    private static final int oon = 1000;
    private static final int ooo = 10;
    private final Handler m00;
    private final onn.m m0m;
    private final onn.o m0n;
    private final m0 m0o;
    private final ArrayList<m> mm0;
    private final com.thinkup.basead.exoplayer.mn.n mmo;
    private ooo mn0;
    private omo[] mnm;
    private boolean mnn;
    private com.thinkup.basead.exoplayer.m0.o0n mno;
    private final oo mom;
    private boolean n00;
    private int n0m;
    private boolean n0n;
    private boolean n0o;
    private int no0;
    private long nom;
    private int non;
    private o0 noo;
    private final omm[] omm;
    private final com.thinkup.basead.exoplayer.mo.m0 omn;
    private final omo[] omo;
    private final com.thinkup.basead.exoplayer.mo.mo on0;
    private final com.thinkup.basead.exoplayer.mn.mn onm;
    private final HandlerThread onn;
    private final o00 ono;
    private final o0n mmm = new o0n();
    private final long mo0 = 0;
    private final boolean moo = false;
    private ono mmn = ono.oo;
    private final n mon = new n((byte) 0);

    /* renamed from: com.thinkup.basead.exoplayer.mn$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ om0 o;

        public AnonymousClass1(om0 om0Var) {
            this.o = om0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                mn.om(this.o);
            } catch (on e) {
                Log.e(mn.o0, "Unexpected error delivering message on external thread.", e);
                throw new RuntimeException(e);
            }
        }
    }

    public static final class n {
        private int m;
        private boolean n;
        private ooo o;
        private int o0;

        private n() {
        }

        public /* synthetic */ n(byte b) {
            this();
        }

        public final void m(ooo oooVar) {
            this.o = oooVar;
            this.m = 0;
            this.n = false;
        }

        public final boolean o(ooo oooVar) {
            return oooVar != this.o || this.m > 0 || this.n;
        }

        public final void o(int i) {
            this.m += i;
        }

        public final void m(int i) {
            if (this.n && this.o0 != 4) {
                com.thinkup.basead.exoplayer.mn.o.o(i == 4);
            } else {
                this.n = true;
                this.o0 = i;
            }
        }
    }

    public static final class o {
        public final onn m;
        public final Object n;
        public final com.thinkup.basead.exoplayer.m0.o0n o;

        public o(com.thinkup.basead.exoplayer.m0.o0n o0nVar, onn onnVar, Object obj) {
            this.o = o0nVar;
            this.m = onnVar;
            this.n = obj;
        }
    }

    public static final class o0 {
        public final int m;
        public final long n;
        public final onn o;

        public o0(onn onnVar, int i, long j) {
            this.o = onnVar;
            this.m = i;
            this.n = j;
        }
    }

    public mn(omo[] omoVarArr, com.thinkup.basead.exoplayer.mo.m0 m0Var, com.thinkup.basead.exoplayer.mo.mo moVar, o00 o00Var, boolean z, int i, boolean z2, Handler handler, m0 m0Var2, com.thinkup.basead.exoplayer.mn.n nVar) {
        this.omo = omoVarArr;
        this.omn = m0Var;
        this.on0 = moVar;
        this.ono = o00Var;
        this.n00 = z;
        this.n0m = i;
        this.n0n = z2;
        this.m00 = handler;
        this.m0o = m0Var2;
        this.mmo = nVar;
        this.mn0 = new ooo(onn.o, -9223372036854775807L, m00.o, moVar);
        this.omm = new omm[omoVarArr.length];
        for (int i2 = 0; i2 < omoVarArr.length; i2++) {
            omoVarArr[i2].o(i2);
            this.omm[i2] = omoVarArr[i2].m();
        }
        this.mom = new oo(this, nVar);
        this.mm0 = new ArrayList<>();
        this.mnm = new omo[0];
        this.m0m = new onn.m();
        this.m0n = new onn.o();
        m0Var.o((m0.o) this);
        HandlerThread handlerThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.onn = handlerThread;
        handlerThread.start();
        this.onm = nVar.o(handlerThread.getLooper(), this);
    }

    /* JADX WARN: Removed duplicated region for block: B:295:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x02a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m0() throws com.thinkup.basead.exoplayer.on {
        /*
            Method dump skipped, instructions count: 776
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mn.m0():void");
    }

    private int mm() {
        onn onnVar = this.mn0.o;
        if (onnVar.o()) {
            return 0;
        }
        return onnVar.o(onnVar.m(this.n0n), this.m0m, false).om;
    }

    private void mn() {
        for (int size = this.mm0.size() - 1; size >= 0; size--) {
            if (!o(this.mm0.get(size))) {
                this.mm0.get(size).o.o(false);
                this.mm0.remove(size);
            }
        }
        Collections.sort(this.mm0);
    }

    private void mo() {
        o(true, true, true);
        this.ono.n();
        m(1);
        this.onn.quitSafely();
        synchronized (this) {
            this.mnn = true;
            notifyAll();
        }
    }

    private void n0() throws on {
        if (this.mmm.om()) {
            float f = this.mom.oo().m;
            o0o o0oVarO0 = this.mmm.o0();
            boolean z = true;
            for (o0o o0oVarN = this.mmm.n(); o0oVarN != null && o0oVarN.om; o0oVarN = o0oVarN.mo) {
                if (o0oVarN.o(f)) {
                    if (z) {
                        o0o o0oVarN2 = this.mmm.n();
                        boolean zO = this.mmm.o(o0oVarN2);
                        boolean[] zArr = new boolean[this.omo.length];
                        long jO = o0oVarN2.o(this.mn0.mm, zO, zArr);
                        o(o0oVarN2.mn);
                        ooo oooVar = this.mn0;
                        if (oooVar.om != 4 && jO != oooVar.mm) {
                            ooo oooVar2 = this.mn0;
                            this.mn0 = oooVar2.o(oooVar2.n, jO, oooVar2.oo);
                            this.mon.m(4);
                            o(jO);
                        }
                        boolean[] zArr2 = new boolean[this.omo.length];
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            omo[] omoVarArr = this.omo;
                            if (i >= omoVarArr.length) {
                                break;
                            }
                            omo omoVar = omoVarArr[i];
                            boolean z2 = omoVar.a_() != 0;
                            zArr2[i] = z2;
                            com.thinkup.basead.exoplayer.m0.omo omoVar2 = o0oVarN2.n[i];
                            if (omoVar2 != null) {
                                i2++;
                            }
                            if (z2) {
                                if (omoVar2 != omoVar.om()) {
                                    m(omoVar);
                                } else if (zArr[i]) {
                                    omoVar.o(this.nom);
                                }
                            }
                            i++;
                        }
                        this.mn0 = this.mn0.o(o0oVarN2.mm, o0oVarN2.mn);
                        o(zArr2, i2);
                    } else {
                        this.mmm.o(o0oVarN);
                        if (o0oVarN.om) {
                            o0oVarN.m(Math.max(o0oVarN.m0.m, this.nom - o0oVarN.oo));
                            o(o0oVarN.mn);
                        }
                    }
                    if (this.mn0.om != 4) {
                        o0m();
                        on();
                        this.onm.m(2);
                        return;
                    }
                    return;
                }
                if (o0oVarN == o0oVarO0) {
                    z = false;
                }
            }
        }
    }

    private void nm() {
        o0o o0oVarM = this.mmm.m();
        o0o o0oVarO0 = this.mmm.o0();
        if (o0oVarM == null || o0oVarM.om) {
            return;
        }
        if (o0oVarO0 == null || o0oVarO0.mo == o0oVarM) {
            for (omo omoVar : this.mnm) {
                if (!omoVar.on()) {
                    return;
                }
            }
            o0oVarM.o.o();
        }
    }

    private void nn() {
        m(4);
        o(false, true, false);
    }

    private boolean no() {
        o0o o0oVarN = this.mmm.n();
        long j = o0oVarN.m0.oo;
        if (j == -9223372036854775807L || this.mn0.mm < j) {
            return true;
        }
        o0o o0oVar = o0oVarN.mo;
        if (o0oVar != null) {
            return o0oVar.om || o0oVar.m0.o.o();
        }
        return false;
    }

    private void o0(boolean z) {
        ooo oooVar = this.mn0;
        if (oooVar.on != z) {
            this.mn0 = oooVar.o(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o00() throws com.thinkup.basead.exoplayer.on {
        /*
            Method dump skipped, instructions count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mn.o00():void");
    }

    private void o0m() {
        o0o o0oVarM = this.mmm.m();
        long jM = o0oVarM.m();
        if (jM == Long.MIN_VALUE) {
            o0(false);
            return;
        }
        boolean zO = this.ono.o(jM - (this.nom - o0oVarM.oo), this.mom.oo().m);
        o0(zO);
        if (zO) {
            o0oVarM.o(this.nom);
        }
    }

    private void o0o() {
        this.mmm.o(this.nom);
        if (this.mmm.o()) {
            o0m o0mVarO = this.mmm.o(this.nom, this.mn0);
            if (o0mVarO == null) {
                this.mno.m();
                return;
            }
            this.mmm.o(this.omm, this.omn, this.ono.o0(), this.mno, this.mn0.o.o(o0mVarO.o.o, this.m0n, true).m, o0mVarO).o(this, o0mVarO.m);
            o0(true);
        }
    }

    private void om(boolean z) throws on {
        this.n0n = z;
        if (this.mmm.o(z)) {
            return;
        }
        on(true);
    }

    private void on(boolean z) throws on {
        o0n.o oVar = this.mmm.n().m0.o;
        long jO = o(oVar, this.mn0.mm, true);
        if (jO != this.mn0.mm) {
            ooo oooVar = this.mn0;
            this.mn0 = oooVar.o(oVar, jO, oooVar.oo);
            if (z) {
                this.mon.m(4);
            }
        }
    }

    private void oo(boolean z) {
        this.n0o = false;
        this.n00 = z;
        if (!z) {
            om();
            on();
            return;
        }
        int i = this.mn0.om;
        if (i == 3) {
            oo();
            this.onm.m(2);
        } else if (i == 2) {
            this.onm.m(2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:676:0x0417 A[Catch: RuntimeException -> 0x002a, IOException -> 0x0217, on -> 0x021c, TryCatch #7 {RuntimeException -> 0x002a, blocks: (B:504:0x0009, B:505:0x0014, B:507:0x0018, B:945:0x08a3, B:514:0x0035, B:516:0x0041, B:517:0x0046, B:519:0x004a, B:522:0x004f, B:524:0x005a, B:525:0x0066, B:526:0x006b, B:527:0x0077, B:531:0x007e, B:533:0x0088, B:534:0x008d, B:536:0x0099, B:537:0x009e, B:539:0x00a6, B:541:0x00bd, B:544:0x00c3, B:548:0x00cc, B:550:0x00d1, B:552:0x00f5, B:554:0x00fb, B:555:0x0111, B:556:0x0118, B:558:0x011d, B:562:0x0128, B:564:0x0130, B:566:0x0134, B:568:0x013a, B:569:0x013e, B:571:0x0142, B:572:0x0147, B:573:0x014a, B:577:0x0178, B:579:0x017e, B:574:0x015a, B:576:0x0163, B:580:0x018b, B:582:0x0197, B:588:0x01e8, B:590:0x0206, B:595:0x0221, B:603:0x0237, B:605:0x0243, B:607:0x0262, B:609:0x0270, B:610:0x0283, B:611:0x0286, B:613:0x028f, B:615:0x029b, B:617:0x02a5, B:618:0x02aa, B:622:0x02cb, B:623:0x02d3, B:625:0x02db, B:627:0x02e1, B:628:0x02e6, B:632:0x0311, B:633:0x0319, B:635:0x0327, B:637:0x032d, B:641:0x0342, B:642:0x034a, B:644:0x0352, B:646:0x035e, B:648:0x0365, B:650:0x036b, B:651:0x0370, B:653:0x039b, B:654:0x03a7, B:656:0x03ab, B:658:0x03b3, B:659:0x03be, B:660:0x03c7, B:664:0x03cf, B:666:0x03e1, B:667:0x03e9, B:669:0x03f3, B:671:0x03ff, B:675:0x0407, B:676:0x0417, B:678:0x0421, B:645:0x035c, B:679:0x0427, B:681:0x042d, B:686:0x0436, B:687:0x043b, B:688:0x0443, B:689:0x044e, B:691:0x045e, B:735:0x0513, B:725:0x04fb, B:738:0x051e, B:723:0x04ef, B:739:0x0523, B:741:0x052f, B:742:0x0535, B:693:0x046d, B:696:0x048e, B:743:0x0536, B:745:0x0540, B:747:0x0544, B:749:0x054b, B:751:0x055a, B:753:0x0566, B:754:0x056c, B:755:0x05a2, B:757:0x05aa, B:760:0x05b2, B:762:0x05b8, B:764:0x05bf, B:766:0x05c7, B:767:0x05d4, B:770:0x05da, B:773:0x05e6, B:774:0x05e9, B:778:0x05f2, B:779:0x061e, B:782:0x0627, B:784:0x062c, B:786:0x0634, B:788:0x063a, B:790:0x0640, B:791:0x0643, B:831:0x06da, B:833:0x06e4, B:834:0x06ec, B:836:0x0717, B:838:0x0720, B:842:0x0729, B:844:0x072f, B:846:0x0735, B:848:0x073f, B:850:0x0743, B:856:0x074f, B:861:0x0759, B:863:0x0760, B:864:0x0763, B:868:0x076d, B:870:0x0775, B:872:0x077b, B:901:0x07fc, B:903:0x0803, B:905:0x0809, B:906:0x0811, B:908:0x0815, B:915:0x0828, B:921:0x083e, B:912:0x0820, B:916:0x082c, B:919:0x0833, B:920:0x0839, B:873:0x0783, B:875:0x078a, B:877:0x078f, B:889:0x07d0, B:891:0x07d8, B:879:0x0796, B:882:0x079c, B:884:0x07b4, B:892:0x07dc, B:894:0x07e3, B:896:0x07e8, B:900:0x07f1, B:792:0x0646, B:794:0x064a, B:798:0x0651, B:800:0x0656, B:803:0x0664, B:806:0x066c, B:807:0x066f, B:812:0x0687, B:814:0x068c, B:817:0x0696, B:819:0x069c, B:823:0x06b4, B:825:0x06be, B:828:0x06c6, B:829:0x06d4, B:830:0x06d7, B:763:0x05bc, B:922:0x0842, B:927:0x084b, B:929:0x0851, B:930:0x0858, B:932:0x085f, B:935:0x086c, B:936:0x0872, B:940:0x087d, B:944:0x0884), top: B:952:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:733:0x050f A[Catch: all -> 0x04b8, TRY_LEAVE, TryCatch #5 {all -> 0x04b8, blocks: (B:702:0x04a2, B:704:0x04a6, B:709:0x04af, B:712:0x04bb, B:714:0x04c5, B:718:0x04d1, B:720:0x04db, B:722:0x04eb, B:728:0x0500, B:732:0x050b, B:733:0x050f), top: B:951:0x04a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:737:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:829:0x06d4 A[Catch: RuntimeException -> 0x002a, IOException -> 0x0217, on -> 0x021c, TryCatch #7 {RuntimeException -> 0x002a, blocks: (B:504:0x0009, B:505:0x0014, B:507:0x0018, B:945:0x08a3, B:514:0x0035, B:516:0x0041, B:517:0x0046, B:519:0x004a, B:522:0x004f, B:524:0x005a, B:525:0x0066, B:526:0x006b, B:527:0x0077, B:531:0x007e, B:533:0x0088, B:534:0x008d, B:536:0x0099, B:537:0x009e, B:539:0x00a6, B:541:0x00bd, B:544:0x00c3, B:548:0x00cc, B:550:0x00d1, B:552:0x00f5, B:554:0x00fb, B:555:0x0111, B:556:0x0118, B:558:0x011d, B:562:0x0128, B:564:0x0130, B:566:0x0134, B:568:0x013a, B:569:0x013e, B:571:0x0142, B:572:0x0147, B:573:0x014a, B:577:0x0178, B:579:0x017e, B:574:0x015a, B:576:0x0163, B:580:0x018b, B:582:0x0197, B:588:0x01e8, B:590:0x0206, B:595:0x0221, B:603:0x0237, B:605:0x0243, B:607:0x0262, B:609:0x0270, B:610:0x0283, B:611:0x0286, B:613:0x028f, B:615:0x029b, B:617:0x02a5, B:618:0x02aa, B:622:0x02cb, B:623:0x02d3, B:625:0x02db, B:627:0x02e1, B:628:0x02e6, B:632:0x0311, B:633:0x0319, B:635:0x0327, B:637:0x032d, B:641:0x0342, B:642:0x034a, B:644:0x0352, B:646:0x035e, B:648:0x0365, B:650:0x036b, B:651:0x0370, B:653:0x039b, B:654:0x03a7, B:656:0x03ab, B:658:0x03b3, B:659:0x03be, B:660:0x03c7, B:664:0x03cf, B:666:0x03e1, B:667:0x03e9, B:669:0x03f3, B:671:0x03ff, B:675:0x0407, B:676:0x0417, B:678:0x0421, B:645:0x035c, B:679:0x0427, B:681:0x042d, B:686:0x0436, B:687:0x043b, B:688:0x0443, B:689:0x044e, B:691:0x045e, B:735:0x0513, B:725:0x04fb, B:738:0x051e, B:723:0x04ef, B:739:0x0523, B:741:0x052f, B:742:0x0535, B:693:0x046d, B:696:0x048e, B:743:0x0536, B:745:0x0540, B:747:0x0544, B:749:0x054b, B:751:0x055a, B:753:0x0566, B:754:0x056c, B:755:0x05a2, B:757:0x05aa, B:760:0x05b2, B:762:0x05b8, B:764:0x05bf, B:766:0x05c7, B:767:0x05d4, B:770:0x05da, B:773:0x05e6, B:774:0x05e9, B:778:0x05f2, B:779:0x061e, B:782:0x0627, B:784:0x062c, B:786:0x0634, B:788:0x063a, B:790:0x0640, B:791:0x0643, B:831:0x06da, B:833:0x06e4, B:834:0x06ec, B:836:0x0717, B:838:0x0720, B:842:0x0729, B:844:0x072f, B:846:0x0735, B:848:0x073f, B:850:0x0743, B:856:0x074f, B:861:0x0759, B:863:0x0760, B:864:0x0763, B:868:0x076d, B:870:0x0775, B:872:0x077b, B:901:0x07fc, B:903:0x0803, B:905:0x0809, B:906:0x0811, B:908:0x0815, B:915:0x0828, B:921:0x083e, B:912:0x0820, B:916:0x082c, B:919:0x0833, B:920:0x0839, B:873:0x0783, B:875:0x078a, B:877:0x078f, B:889:0x07d0, B:891:0x07d8, B:879:0x0796, B:882:0x079c, B:884:0x07b4, B:892:0x07dc, B:894:0x07e3, B:896:0x07e8, B:900:0x07f1, B:792:0x0646, B:794:0x064a, B:798:0x0651, B:800:0x0656, B:803:0x0664, B:806:0x066c, B:807:0x066f, B:812:0x0687, B:814:0x068c, B:817:0x0696, B:819:0x069c, B:823:0x06b4, B:825:0x06be, B:828:0x06c6, B:829:0x06d4, B:830:0x06d7, B:763:0x05bc, B:922:0x0842, B:927:0x084b, B:929:0x0851, B:930:0x0858, B:932:0x085f, B:935:0x086c, B:936:0x0872, B:940:0x087d, B:944:0x0884), top: B:952:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:833:0x06e4 A[Catch: RuntimeException -> 0x002a, IOException -> 0x0217, on -> 0x021c, TryCatch #7 {RuntimeException -> 0x002a, blocks: (B:504:0x0009, B:505:0x0014, B:507:0x0018, B:945:0x08a3, B:514:0x0035, B:516:0x0041, B:517:0x0046, B:519:0x004a, B:522:0x004f, B:524:0x005a, B:525:0x0066, B:526:0x006b, B:527:0x0077, B:531:0x007e, B:533:0x0088, B:534:0x008d, B:536:0x0099, B:537:0x009e, B:539:0x00a6, B:541:0x00bd, B:544:0x00c3, B:548:0x00cc, B:550:0x00d1, B:552:0x00f5, B:554:0x00fb, B:555:0x0111, B:556:0x0118, B:558:0x011d, B:562:0x0128, B:564:0x0130, B:566:0x0134, B:568:0x013a, B:569:0x013e, B:571:0x0142, B:572:0x0147, B:573:0x014a, B:577:0x0178, B:579:0x017e, B:574:0x015a, B:576:0x0163, B:580:0x018b, B:582:0x0197, B:588:0x01e8, B:590:0x0206, B:595:0x0221, B:603:0x0237, B:605:0x0243, B:607:0x0262, B:609:0x0270, B:610:0x0283, B:611:0x0286, B:613:0x028f, B:615:0x029b, B:617:0x02a5, B:618:0x02aa, B:622:0x02cb, B:623:0x02d3, B:625:0x02db, B:627:0x02e1, B:628:0x02e6, B:632:0x0311, B:633:0x0319, B:635:0x0327, B:637:0x032d, B:641:0x0342, B:642:0x034a, B:644:0x0352, B:646:0x035e, B:648:0x0365, B:650:0x036b, B:651:0x0370, B:653:0x039b, B:654:0x03a7, B:656:0x03ab, B:658:0x03b3, B:659:0x03be, B:660:0x03c7, B:664:0x03cf, B:666:0x03e1, B:667:0x03e9, B:669:0x03f3, B:671:0x03ff, B:675:0x0407, B:676:0x0417, B:678:0x0421, B:645:0x035c, B:679:0x0427, B:681:0x042d, B:686:0x0436, B:687:0x043b, B:688:0x0443, B:689:0x044e, B:691:0x045e, B:735:0x0513, B:725:0x04fb, B:738:0x051e, B:723:0x04ef, B:739:0x0523, B:741:0x052f, B:742:0x0535, B:693:0x046d, B:696:0x048e, B:743:0x0536, B:745:0x0540, B:747:0x0544, B:749:0x054b, B:751:0x055a, B:753:0x0566, B:754:0x056c, B:755:0x05a2, B:757:0x05aa, B:760:0x05b2, B:762:0x05b8, B:764:0x05bf, B:766:0x05c7, B:767:0x05d4, B:770:0x05da, B:773:0x05e6, B:774:0x05e9, B:778:0x05f2, B:779:0x061e, B:782:0x0627, B:784:0x062c, B:786:0x0634, B:788:0x063a, B:790:0x0640, B:791:0x0643, B:831:0x06da, B:833:0x06e4, B:834:0x06ec, B:836:0x0717, B:838:0x0720, B:842:0x0729, B:844:0x072f, B:846:0x0735, B:848:0x073f, B:850:0x0743, B:856:0x074f, B:861:0x0759, B:863:0x0760, B:864:0x0763, B:868:0x076d, B:870:0x0775, B:872:0x077b, B:901:0x07fc, B:903:0x0803, B:905:0x0809, B:906:0x0811, B:908:0x0815, B:915:0x0828, B:921:0x083e, B:912:0x0820, B:916:0x082c, B:919:0x0833, B:920:0x0839, B:873:0x0783, B:875:0x078a, B:877:0x078f, B:889:0x07d0, B:891:0x07d8, B:879:0x0796, B:882:0x079c, B:884:0x07b4, B:892:0x07dc, B:894:0x07e3, B:896:0x07e8, B:900:0x07f1, B:792:0x0646, B:794:0x064a, B:798:0x0651, B:800:0x0656, B:803:0x0664, B:806:0x066c, B:807:0x066f, B:812:0x0687, B:814:0x068c, B:817:0x0696, B:819:0x069c, B:823:0x06b4, B:825:0x06be, B:828:0x06c6, B:829:0x06d4, B:830:0x06d7, B:763:0x05bc, B:922:0x0842, B:927:0x084b, B:929:0x0851, B:930:0x0858, B:932:0x085f, B:935:0x086c, B:936:0x0872, B:940:0x087d, B:944:0x0884), top: B:952:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:834:0x06ec A[Catch: RuntimeException -> 0x002a, IOException -> 0x0217, on -> 0x021c, TryCatch #7 {RuntimeException -> 0x002a, blocks: (B:504:0x0009, B:505:0x0014, B:507:0x0018, B:945:0x08a3, B:514:0x0035, B:516:0x0041, B:517:0x0046, B:519:0x004a, B:522:0x004f, B:524:0x005a, B:525:0x0066, B:526:0x006b, B:527:0x0077, B:531:0x007e, B:533:0x0088, B:534:0x008d, B:536:0x0099, B:537:0x009e, B:539:0x00a6, B:541:0x00bd, B:544:0x00c3, B:548:0x00cc, B:550:0x00d1, B:552:0x00f5, B:554:0x00fb, B:555:0x0111, B:556:0x0118, B:558:0x011d, B:562:0x0128, B:564:0x0130, B:566:0x0134, B:568:0x013a, B:569:0x013e, B:571:0x0142, B:572:0x0147, B:573:0x014a, B:577:0x0178, B:579:0x017e, B:574:0x015a, B:576:0x0163, B:580:0x018b, B:582:0x0197, B:588:0x01e8, B:590:0x0206, B:595:0x0221, B:603:0x0237, B:605:0x0243, B:607:0x0262, B:609:0x0270, B:610:0x0283, B:611:0x0286, B:613:0x028f, B:615:0x029b, B:617:0x02a5, B:618:0x02aa, B:622:0x02cb, B:623:0x02d3, B:625:0x02db, B:627:0x02e1, B:628:0x02e6, B:632:0x0311, B:633:0x0319, B:635:0x0327, B:637:0x032d, B:641:0x0342, B:642:0x034a, B:644:0x0352, B:646:0x035e, B:648:0x0365, B:650:0x036b, B:651:0x0370, B:653:0x039b, B:654:0x03a7, B:656:0x03ab, B:658:0x03b3, B:659:0x03be, B:660:0x03c7, B:664:0x03cf, B:666:0x03e1, B:667:0x03e9, B:669:0x03f3, B:671:0x03ff, B:675:0x0407, B:676:0x0417, B:678:0x0421, B:645:0x035c, B:679:0x0427, B:681:0x042d, B:686:0x0436, B:687:0x043b, B:688:0x0443, B:689:0x044e, B:691:0x045e, B:735:0x0513, B:725:0x04fb, B:738:0x051e, B:723:0x04ef, B:739:0x0523, B:741:0x052f, B:742:0x0535, B:693:0x046d, B:696:0x048e, B:743:0x0536, B:745:0x0540, B:747:0x0544, B:749:0x054b, B:751:0x055a, B:753:0x0566, B:754:0x056c, B:755:0x05a2, B:757:0x05aa, B:760:0x05b2, B:762:0x05b8, B:764:0x05bf, B:766:0x05c7, B:767:0x05d4, B:770:0x05da, B:773:0x05e6, B:774:0x05e9, B:778:0x05f2, B:779:0x061e, B:782:0x0627, B:784:0x062c, B:786:0x0634, B:788:0x063a, B:790:0x0640, B:791:0x0643, B:831:0x06da, B:833:0x06e4, B:834:0x06ec, B:836:0x0717, B:838:0x0720, B:842:0x0729, B:844:0x072f, B:846:0x0735, B:848:0x073f, B:850:0x0743, B:856:0x074f, B:861:0x0759, B:863:0x0760, B:864:0x0763, B:868:0x076d, B:870:0x0775, B:872:0x077b, B:901:0x07fc, B:903:0x0803, B:905:0x0809, B:906:0x0811, B:908:0x0815, B:915:0x0828, B:921:0x083e, B:912:0x0820, B:916:0x082c, B:919:0x0833, B:920:0x0839, B:873:0x0783, B:875:0x078a, B:877:0x078f, B:889:0x07d0, B:891:0x07d8, B:879:0x0796, B:882:0x079c, B:884:0x07b4, B:892:0x07dc, B:894:0x07e3, B:896:0x07e8, B:900:0x07f1, B:792:0x0646, B:794:0x064a, B:798:0x0651, B:800:0x0656, B:803:0x0664, B:806:0x066c, B:807:0x066f, B:812:0x0687, B:814:0x068c, B:817:0x0696, B:819:0x069c, B:823:0x06b4, B:825:0x06be, B:828:0x06c6, B:829:0x06d4, B:830:0x06d7, B:763:0x05bc, B:922:0x0842, B:927:0x084b, B:929:0x0851, B:930:0x0858, B:932:0x085f, B:935:0x086c, B:936:0x0872, B:940:0x087d, B:944:0x0884), top: B:952:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:887:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:892:0x07dc A[Catch: RuntimeException -> 0x002a, IOException -> 0x0217, on -> 0x021c, TryCatch #7 {RuntimeException -> 0x002a, blocks: (B:504:0x0009, B:505:0x0014, B:507:0x0018, B:945:0x08a3, B:514:0x0035, B:516:0x0041, B:517:0x0046, B:519:0x004a, B:522:0x004f, B:524:0x005a, B:525:0x0066, B:526:0x006b, B:527:0x0077, B:531:0x007e, B:533:0x0088, B:534:0x008d, B:536:0x0099, B:537:0x009e, B:539:0x00a6, B:541:0x00bd, B:544:0x00c3, B:548:0x00cc, B:550:0x00d1, B:552:0x00f5, B:554:0x00fb, B:555:0x0111, B:556:0x0118, B:558:0x011d, B:562:0x0128, B:564:0x0130, B:566:0x0134, B:568:0x013a, B:569:0x013e, B:571:0x0142, B:572:0x0147, B:573:0x014a, B:577:0x0178, B:579:0x017e, B:574:0x015a, B:576:0x0163, B:580:0x018b, B:582:0x0197, B:588:0x01e8, B:590:0x0206, B:595:0x0221, B:603:0x0237, B:605:0x0243, B:607:0x0262, B:609:0x0270, B:610:0x0283, B:611:0x0286, B:613:0x028f, B:615:0x029b, B:617:0x02a5, B:618:0x02aa, B:622:0x02cb, B:623:0x02d3, B:625:0x02db, B:627:0x02e1, B:628:0x02e6, B:632:0x0311, B:633:0x0319, B:635:0x0327, B:637:0x032d, B:641:0x0342, B:642:0x034a, B:644:0x0352, B:646:0x035e, B:648:0x0365, B:650:0x036b, B:651:0x0370, B:653:0x039b, B:654:0x03a7, B:656:0x03ab, B:658:0x03b3, B:659:0x03be, B:660:0x03c7, B:664:0x03cf, B:666:0x03e1, B:667:0x03e9, B:669:0x03f3, B:671:0x03ff, B:675:0x0407, B:676:0x0417, B:678:0x0421, B:645:0x035c, B:679:0x0427, B:681:0x042d, B:686:0x0436, B:687:0x043b, B:688:0x0443, B:689:0x044e, B:691:0x045e, B:735:0x0513, B:725:0x04fb, B:738:0x051e, B:723:0x04ef, B:739:0x0523, B:741:0x052f, B:742:0x0535, B:693:0x046d, B:696:0x048e, B:743:0x0536, B:745:0x0540, B:747:0x0544, B:749:0x054b, B:751:0x055a, B:753:0x0566, B:754:0x056c, B:755:0x05a2, B:757:0x05aa, B:760:0x05b2, B:762:0x05b8, B:764:0x05bf, B:766:0x05c7, B:767:0x05d4, B:770:0x05da, B:773:0x05e6, B:774:0x05e9, B:778:0x05f2, B:779:0x061e, B:782:0x0627, B:784:0x062c, B:786:0x0634, B:788:0x063a, B:790:0x0640, B:791:0x0643, B:831:0x06da, B:833:0x06e4, B:834:0x06ec, B:836:0x0717, B:838:0x0720, B:842:0x0729, B:844:0x072f, B:846:0x0735, B:848:0x073f, B:850:0x0743, B:856:0x074f, B:861:0x0759, B:863:0x0760, B:864:0x0763, B:868:0x076d, B:870:0x0775, B:872:0x077b, B:901:0x07fc, B:903:0x0803, B:905:0x0809, B:906:0x0811, B:908:0x0815, B:915:0x0828, B:921:0x083e, B:912:0x0820, B:916:0x082c, B:919:0x0833, B:920:0x0839, B:873:0x0783, B:875:0x078a, B:877:0x078f, B:889:0x07d0, B:891:0x07d8, B:879:0x0796, B:882:0x079c, B:884:0x07b4, B:892:0x07dc, B:894:0x07e3, B:896:0x07e8, B:900:0x07f1, B:792:0x0646, B:794:0x064a, B:798:0x0651, B:800:0x0656, B:803:0x0664, B:806:0x066c, B:807:0x066f, B:812:0x0687, B:814:0x068c, B:817:0x0696, B:819:0x069c, B:823:0x06b4, B:825:0x06be, B:828:0x06c6, B:829:0x06d4, B:830:0x06d7, B:763:0x05bc, B:922:0x0842, B:927:0x084b, B:929:0x0851, B:930:0x0858, B:932:0x085f, B:935:0x086c, B:936:0x0872, B:940:0x087d, B:944:0x0884), top: B:952:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:900:0x07f1 A[Catch: RuntimeException -> 0x002a, IOException -> 0x0217, on -> 0x021c, TryCatch #7 {RuntimeException -> 0x002a, blocks: (B:504:0x0009, B:505:0x0014, B:507:0x0018, B:945:0x08a3, B:514:0x0035, B:516:0x0041, B:517:0x0046, B:519:0x004a, B:522:0x004f, B:524:0x005a, B:525:0x0066, B:526:0x006b, B:527:0x0077, B:531:0x007e, B:533:0x0088, B:534:0x008d, B:536:0x0099, B:537:0x009e, B:539:0x00a6, B:541:0x00bd, B:544:0x00c3, B:548:0x00cc, B:550:0x00d1, B:552:0x00f5, B:554:0x00fb, B:555:0x0111, B:556:0x0118, B:558:0x011d, B:562:0x0128, B:564:0x0130, B:566:0x0134, B:568:0x013a, B:569:0x013e, B:571:0x0142, B:572:0x0147, B:573:0x014a, B:577:0x0178, B:579:0x017e, B:574:0x015a, B:576:0x0163, B:580:0x018b, B:582:0x0197, B:588:0x01e8, B:590:0x0206, B:595:0x0221, B:603:0x0237, B:605:0x0243, B:607:0x0262, B:609:0x0270, B:610:0x0283, B:611:0x0286, B:613:0x028f, B:615:0x029b, B:617:0x02a5, B:618:0x02aa, B:622:0x02cb, B:623:0x02d3, B:625:0x02db, B:627:0x02e1, B:628:0x02e6, B:632:0x0311, B:633:0x0319, B:635:0x0327, B:637:0x032d, B:641:0x0342, B:642:0x034a, B:644:0x0352, B:646:0x035e, B:648:0x0365, B:650:0x036b, B:651:0x0370, B:653:0x039b, B:654:0x03a7, B:656:0x03ab, B:658:0x03b3, B:659:0x03be, B:660:0x03c7, B:664:0x03cf, B:666:0x03e1, B:667:0x03e9, B:669:0x03f3, B:671:0x03ff, B:675:0x0407, B:676:0x0417, B:678:0x0421, B:645:0x035c, B:679:0x0427, B:681:0x042d, B:686:0x0436, B:687:0x043b, B:688:0x0443, B:689:0x044e, B:691:0x045e, B:735:0x0513, B:725:0x04fb, B:738:0x051e, B:723:0x04ef, B:739:0x0523, B:741:0x052f, B:742:0x0535, B:693:0x046d, B:696:0x048e, B:743:0x0536, B:745:0x0540, B:747:0x0544, B:749:0x054b, B:751:0x055a, B:753:0x0566, B:754:0x056c, B:755:0x05a2, B:757:0x05aa, B:760:0x05b2, B:762:0x05b8, B:764:0x05bf, B:766:0x05c7, B:767:0x05d4, B:770:0x05da, B:773:0x05e6, B:774:0x05e9, B:778:0x05f2, B:779:0x061e, B:782:0x0627, B:784:0x062c, B:786:0x0634, B:788:0x063a, B:790:0x0640, B:791:0x0643, B:831:0x06da, B:833:0x06e4, B:834:0x06ec, B:836:0x0717, B:838:0x0720, B:842:0x0729, B:844:0x072f, B:846:0x0735, B:848:0x073f, B:850:0x0743, B:856:0x074f, B:861:0x0759, B:863:0x0760, B:864:0x0763, B:868:0x076d, B:870:0x0775, B:872:0x077b, B:901:0x07fc, B:903:0x0803, B:905:0x0809, B:906:0x0811, B:908:0x0815, B:915:0x0828, B:921:0x083e, B:912:0x0820, B:916:0x082c, B:919:0x0833, B:920:0x0839, B:873:0x0783, B:875:0x078a, B:877:0x078f, B:889:0x07d0, B:891:0x07d8, B:879:0x0796, B:882:0x079c, B:884:0x07b4, B:892:0x07dc, B:894:0x07e3, B:896:0x07e8, B:900:0x07f1, B:792:0x0646, B:794:0x064a, B:798:0x0651, B:800:0x0656, B:803:0x0664, B:806:0x066c, B:807:0x066f, B:812:0x0687, B:814:0x068c, B:817:0x0696, B:819:0x069c, B:823:0x06b4, B:825:0x06be, B:828:0x06c6, B:829:0x06d4, B:830:0x06d7, B:763:0x05bc, B:922:0x0842, B:927:0x084b, B:929:0x0851, B:930:0x0858, B:932:0x085f, B:935:0x086c, B:936:0x0872, B:940:0x087d, B:944:0x0884), top: B:952:0x0009 }] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean handleMessage(android.os.Message r24) {
        /*
            Method dump skipped, instructions count: 2328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mn.handleMessage(android.os.Message):boolean");
    }

    public final void n(boolean z) {
        this.onm.o(6, z ? 1 : 0).sendToTarget();
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm.o
    public final /* synthetic */ void o(com.thinkup.basead.exoplayer.m0.omm ommVar) {
        this.onm.o(10, (com.thinkup.basead.exoplayer.m0.o0m) ommVar).sendToTarget();
    }

    public final void m(boolean z) {
        this.onm.o(13, z ? 1 : 0).sendToTarget();
    }

    @Override // com.thinkup.basead.exoplayer.mo.m0.o
    public final void n() {
        this.onm.m(11);
    }

    public static final class m implements Comparable<m> {
        public int m;
        public long n;
        public final om0 o;

        @Nullable
        public Object o0;

        public m(om0 om0Var) {
            this.o = om0Var;
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(@NonNull m mVar) {
            m mVar2 = mVar;
            Object obj = this.o0;
            if ((obj == null) != (mVar2.o0 == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.m - mVar2.m;
            return i != 0 ? i : com.thinkup.basead.exoplayer.mn.m00.m(this.n, mVar2.n);
        }

        public final void o(int i, long j, Object obj) {
            this.m = i;
            this.n = j;
            this.o0 = obj;
        }

        private int o(@NonNull m mVar) {
            Object obj = this.o0;
            if ((obj == null) != (mVar.o0 == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.m - mVar.m;
            return i != 0 ? i : com.thinkup.basead.exoplayer.mn.m00.m(this.n, mVar.n);
        }
    }

    private void n(int i) throws on {
        this.n0m = i;
        if (this.mmm.o(i)) {
            return;
        }
        on(true);
    }

    private void o0() {
        if (this.mon.o(this.mn0)) {
            this.m00.obtainMessage(0, this.mon.m, this.mon.n ? this.mon.o0 : -1, this.mn0).sendToTarget();
            this.mon.m(this.mn0);
        }
    }

    public final void m(oom oomVar) {
        this.onm.o(4, oomVar).sendToTarget();
    }

    public final void o(com.thinkup.basead.exoplayer.m0.o0n o0nVar, boolean z, boolean z2) {
        this.onm.o(z ? 1 : 0, z2 ? 1 : 0, o0nVar).sendToTarget();
    }

    private void om() {
        this.mom.m();
        for (omo omoVar : this.mnm) {
            o(omoVar);
        }
    }

    public final Looper m() {
        return this.onn.getLooper();
    }

    private void m(com.thinkup.basead.exoplayer.m0.o0m o0mVar) {
        this.onm.o(10, o0mVar).sendToTarget();
    }

    private void m(int i) {
        ooo oooVar = this.mn0;
        if (oooVar.om != i) {
            this.mn0 = oooVar.m(i);
        }
    }

    private void n(oom oomVar) {
        this.mom.o(oomVar);
    }

    public final void o(boolean z) {
        this.onm.o(1, z ? 1 : 0).sendToTarget();
    }

    private void n(om0 om0Var) {
        if (om0Var.om() == -9223372036854775807L) {
            o0(om0Var);
            return;
        }
        if (this.mno != null && this.no0 <= 0) {
            m mVar = new m(om0Var);
            if (o(mVar)) {
                this.mm0.add(mVar);
                Collections.sort(this.mm0);
                return;
            } else {
                om0Var.o(false);
                return;
            }
        }
        this.mm0.add(new m(om0Var));
    }

    public static void om(om0 om0Var) {
        if (om0Var.mm()) {
            return;
        }
        try {
            om0Var.m().o(om0Var.n(), om0Var.o0());
        } finally {
            om0Var.o(true);
        }
    }

    public final void o(int i) {
        this.onm.o(12, i).sendToTarget();
    }

    private void m(com.thinkup.basead.exoplayer.m0.o0n o0nVar, boolean z, boolean z2) {
        this.no0++;
        o(true, z, z2);
        this.ono.o();
        this.mno = o0nVar;
        m(2);
        o0nVar.o(this.m0o, true, this);
        this.onm.m(2);
    }

    private void on() {
        long jO;
        if (this.mmm.om()) {
            o0o o0oVarN = this.mmm.n();
            long jN = o0oVarN.o.n();
            if (jN != -9223372036854775807L) {
                o(jN);
                if (jN != this.mn0.mm) {
                    ooo oooVar = this.mn0;
                    this.mn0 = oooVar.o(oooVar.n, jN, oooVar.oo);
                    this.mon.m(4);
                }
            } else {
                long jN2 = this.mom.n();
                this.nom = jN2;
                long j = jN2 - o0oVarN.oo;
                m(this.mn0.mm, j);
                this.mn0.mm = j;
            }
            ooo oooVar2 = this.mn0;
            if (this.mnm.length == 0) {
                jO = o0oVarN.m0.oo;
            } else {
                jO = o0oVarN.o(true);
            }
            oooVar2.mn = jO;
        }
    }

    public final void o(onn onnVar, int i, long j) {
        this.onm.o(3, new o0(onnVar, i, j)).sendToTarget();
    }

    private void oo() {
        this.n0o = false;
        this.mom.o();
        for (omo omoVar : this.mnm) {
            omoVar.b_();
        }
    }

    public final void o(ono onoVar) {
        this.onm.o(5, onoVar).sendToTarget();
    }

    @Override // com.thinkup.basead.exoplayer.om0.o
    public final synchronized void o(om0 om0Var) {
        if (this.mnn) {
            Log.w(o0, "Ignoring messages sent after release.");
            om0Var.o(false);
        } else {
            this.onm.o(14, om0Var).sendToTarget();
        }
    }

    private void o0(om0 om0Var) {
        if (om0Var.oo().getLooper() == this.onm.o()) {
            om(om0Var);
            int i = this.mn0.om;
            if (i == 3 || i == 2) {
                this.onm.m(2);
                return;
            }
            return;
        }
        this.onm.o(15, om0Var).sendToTarget();
    }

    private void oo(om0 om0Var) {
        om0Var.oo().post(new AnonymousClass1(om0Var));
    }

    private void m(ono onoVar) {
        this.mmn = onoVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x0034, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x006b, code lost:
    
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m(long r7, long r9) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mn.m(long, long):void");
    }

    private void n(com.thinkup.basead.exoplayer.m0.o0m o0mVar) throws on {
        if (this.mmm.o(o0mVar)) {
            o0o o0oVarM = this.mmm.m();
            float f = this.mom.oo().m;
            o0oVarM.om = true;
            o0oVarM.mm = o0oVarM.o.m();
            o0oVarM.o(f);
            long jM = o0oVarM.m(o0oVarM.m0.m);
            long j = o0oVarM.oo;
            o0m o0mVar2 = o0oVarM.m0;
            o0oVarM.oo = j + (o0mVar2.m - jM);
            o0oVarM.m0 = new o0m(o0mVar2.o, jM, o0mVar2.n, o0mVar2.o0, o0mVar2.oo, o0mVar2.om, o0mVar2.on);
            o(o0oVarM.mn);
            if (!this.mmm.om()) {
                o(this.mmm.m0().m0.m);
                o((o0o) null);
            }
            o0m();
        }
    }

    private void o0(com.thinkup.basead.exoplayer.m0.o0m o0mVar) {
        if (this.mmm.o(o0mVar)) {
            this.mmm.o(this.nom);
            o0m();
        }
    }

    public final synchronized void o() {
        if (!this.mnn && this.onn.isAlive()) {
            this.onm.m(7);
            long jO = 500;
            long jO2 = this.mmo.o() + 500;
            boolean z = false;
            while (!this.mnn && jO > 0) {
                try {
                    wait(jO);
                } catch (InterruptedException unused) {
                    z = true;
                }
                jO = jO2 - this.mmo.o();
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n.m
    public final void o(com.thinkup.basead.exoplayer.m0.o0n o0nVar, onn onnVar, Object obj) {
        this.onm.o(8, new o(o0nVar, onnVar, obj)).sendToTarget();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m.o
    public final void o(com.thinkup.basead.exoplayer.m0.o0m o0mVar) {
        this.onm.o(9, o0mVar).sendToTarget();
    }

    @Override // com.thinkup.basead.exoplayer.oo.o
    public final void o(oom oomVar) {
        this.m00.obtainMessage(1, oomVar).sendToTarget();
        float f = oomVar.m;
        for (o0o o0oVarOo = this.mmm.oo(); o0oVarOo != null; o0oVarOo = o0oVarOo.mo) {
            com.thinkup.basead.exoplayer.mo.mo moVar = o0oVarOo.mn;
            if (moVar != null) {
                for (com.thinkup.basead.exoplayer.mo.om omVar : moVar.n.o()) {
                    if (omVar != null) {
                        omVar.o(f);
                    }
                }
            }
        }
    }

    private boolean n(omo omoVar) {
        o0o o0oVar = this.mmm.o0().mo;
        return o0oVar != null && o0oVar.om && omoVar.on();
    }

    private void m(omo omoVar) {
        this.mom.m(omoVar);
        o(omoVar);
        omoVar.n0();
    }

    private void o(long j, long j2) {
        this.onm.m();
        this.onm.o(j + j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(com.thinkup.basead.exoplayer.mn.o0 r21) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mn.o(com.thinkup.basead.exoplayer.mn$o0):void");
    }

    private long o(o0n.o oVar, long j) {
        return o(oVar, j, this.mmm.n() != this.mmm.o0());
    }

    private long o(o0n.o oVar, long j, boolean z) throws on {
        om();
        this.n0o = false;
        m(2);
        o0o o0oVarN = this.mmm.n();
        o0o o0oVarM0 = o0oVarN;
        while (true) {
            if (o0oVarM0 == null) {
                break;
            }
            if (o(oVar, j, o0oVarM0)) {
                this.mmm.o(o0oVarM0);
                break;
            }
            o0oVarM0 = this.mmm.m0();
        }
        if (o0oVarN != o0oVarM0 || z) {
            for (omo omoVar : this.mnm) {
                m(omoVar);
            }
            this.mnm = new omo[0];
            o0oVarN = null;
        }
        if (o0oVarM0 != null) {
            o(o0oVarN);
            if (o0oVarM0.on) {
                j = o0oVarM0.o.m(j);
                o0oVarM0.o.o(j - this.mo0, this.moo);
            }
            o(j);
            o0m();
        } else {
            this.mmm.m(true);
            o(j);
        }
        this.onm.m(2);
        return j;
    }

    private boolean o(o0n.o oVar, long j, o0o o0oVar) {
        if (oVar.equals(o0oVar.m0.o) && o0oVar.om) {
            this.mn0.o.o(o0oVar.m0.o.o, this.m0n, false);
            int iM = this.m0n.m(j);
            if (iM == -1 || this.m0n.o(iM) == o0oVar.m0.n) {
                return true;
            }
        }
        return false;
    }

    private void o(long j) {
        if (this.mmm.om()) {
            j += this.mmm.n().oo;
        }
        this.nom = j;
        this.mom.o(j);
        for (omo omoVar : this.mnm) {
            omoVar.o(this.nom);
        }
    }

    private void o(boolean z, boolean z2) {
        o(true, z, z);
        this.mon.o(this.no0 + (z2 ? 1 : 0));
        this.no0 = 0;
        this.ono.m();
        m(1);
    }

    private void o(boolean z, boolean z2, boolean z3) {
        com.thinkup.basead.exoplayer.m0.o0n o0nVar;
        this.onm.m();
        this.n0o = false;
        this.mom.m();
        this.nom = 0L;
        for (omo omoVar : this.mnm) {
            try {
                m(omoVar);
            } catch (on | RuntimeException e) {
                Log.e(o0, "Stop failed.", e);
            }
        }
        this.mnm = new omo[0];
        this.mmm.m(!z2);
        o0(false);
        if (z2) {
            this.noo = null;
        }
        if (z3) {
            this.mmm.o(onn.o);
            Iterator<m> it = this.mm0.iterator();
            while (it.hasNext()) {
                it.next().o.o(false);
            }
            this.mm0.clear();
            this.non = 0;
        }
        onn onnVar = z3 ? onn.o : this.mn0.o;
        Object obj = z3 ? null : this.mn0.m;
        o0n.o oVar = z2 ? new o0n.o(mm()) : this.mn0.n;
        long j = z2 ? -9223372036854775807L : this.mn0.mm;
        long j2 = z2 ? -9223372036854775807L : this.mn0.oo;
        ooo oooVar = this.mn0;
        this.mn0 = new ooo(onnVar, obj, oVar, j, j2, oooVar.om, false, z3 ? m00.o : oooVar.m0, z3 ? this.on0 : oooVar.mo);
        if (!z || (o0nVar = this.mno) == null) {
            return;
        }
        o0nVar.o(this);
        this.mno = null;
    }

    private boolean m0(boolean z) {
        if (this.mnm.length == 0) {
            return no();
        }
        if (!z) {
            return false;
        }
        if (!this.mn0.on) {
            return true;
        }
        o0o o0oVarM = this.mmm.m();
        long jO = o0oVarM.o(!o0oVarM.m0.on);
        return jO == Long.MIN_VALUE || this.ono.o(jO - (this.nom - o0oVarM.oo), this.mom.oo().m, this.n0o);
    }

    private boolean o(m mVar) {
        Object obj = mVar.o0;
        if (obj == null) {
            Pair<Integer, Long> pairO = o(new o0(mVar.o.o(), mVar.o.on(), com.thinkup.basead.exoplayer.m.m(mVar.o.om())), false);
            if (pairO == null) {
                return false;
            }
            mVar.o(((Integer) pairO.first).intValue(), ((Long) pairO.second).longValue(), this.mn0.o.o(((Integer) pairO.first).intValue(), this.m0n, true).m);
        } else {
            int iO = this.mn0.o.o(obj);
            if (iO == -1) {
                return false;
            }
            mVar.m = iO;
        }
        return true;
    }

    private static void o(omo omoVar) {
        if (omoVar.a_() == 2) {
            omoVar.mn();
        }
    }

    private void o(com.thinkup.basead.exoplayer.mo.mo moVar) {
        this.ono.o(this.omo, moVar.n);
    }

    private void o(float f) {
        for (o0o o0oVarOo = this.mmm.oo(); o0oVarOo != null; o0oVarOo = o0oVarOo.mo) {
            com.thinkup.basead.exoplayer.mo.mo moVar = o0oVarOo.mn;
            if (moVar != null) {
                for (com.thinkup.basead.exoplayer.mo.om omVar : moVar.n.o()) {
                    if (omVar != null) {
                        omVar.o(f);
                    }
                }
            }
        }
    }

    private void o(o oVar) throws on {
        if (oVar.o != this.mno) {
            return;
        }
        onn onnVar = this.mn0.o;
        onn onnVar2 = oVar.m;
        Object obj = oVar.n;
        this.mmm.o(onnVar2);
        this.mn0 = this.mn0.o(onnVar2, obj);
        for (int size = this.mm0.size() - 1; size >= 0; size--) {
            if (!o(this.mm0.get(size))) {
                this.mm0.get(size).o.o(false);
                this.mm0.remove(size);
            }
        }
        Collections.sort(this.mm0);
        int i = this.no0;
        if (i > 0) {
            this.mon.o(i);
            this.no0 = 0;
            o0 o0Var = this.noo;
            if (o0Var != null) {
                Pair<Integer, Long> pairO = o(o0Var, true);
                this.noo = null;
                if (pairO == null) {
                    nn();
                    return;
                }
                int iIntValue = ((Integer) pairO.first).intValue();
                long jLongValue = ((Long) pairO.second).longValue();
                o0n.o oVarO = this.mmm.o(iIntValue, jLongValue);
                this.mn0 = this.mn0.o(oVarO, oVarO.o() ? 0L : jLongValue, jLongValue);
                return;
            }
            if (this.mn0.o0 == -9223372036854775807L) {
                if (onnVar2.o()) {
                    nn();
                    return;
                }
                Pair<Integer, Long> pairO2 = o(onnVar2, onnVar2.m(this.n0n));
                int iIntValue2 = ((Integer) pairO2.first).intValue();
                long jLongValue2 = ((Long) pairO2.second).longValue();
                o0n.o oVarO2 = this.mmm.o(iIntValue2, jLongValue2);
                this.mn0 = this.mn0.o(oVarO2, oVarO2.o() ? 0L : jLongValue2, jLongValue2);
                return;
            }
            return;
        }
        ooo oooVar = this.mn0;
        int i2 = oooVar.n.o;
        long j = oooVar.oo;
        if (onnVar.o()) {
            if (onnVar2.o()) {
                return;
            }
            o0n.o oVarO3 = this.mmm.o(i2, j);
            this.mn0 = this.mn0.o(oVarO3, oVarO3.o() ? 0L : j, j);
            return;
        }
        o0o o0oVarOo = this.mmm.oo();
        int iO = onnVar2.o(o0oVarOo == null ? onnVar.o(i2, this.m0n, true).m : o0oVarOo.m);
        if (iO == -1) {
            int iO2 = o(i2, onnVar, onnVar2);
            if (iO2 == -1) {
                nn();
                return;
            }
            Pair<Integer, Long> pairO3 = o(onnVar2, onnVar2.o(iO2, this.m0n, false).n);
            int iIntValue3 = ((Integer) pairO3.first).intValue();
            long jLongValue3 = ((Long) pairO3.second).longValue();
            o0n.o oVarO4 = this.mmm.o(iIntValue3, jLongValue3);
            onnVar2.o(iIntValue3, this.m0n, true);
            if (o0oVarOo != null) {
                Object obj2 = this.m0n.m;
                o0oVarOo.m0 = o0oVarOo.m0.o();
                while (true) {
                    o0oVarOo = o0oVarOo.mo;
                    if (o0oVarOo == null) {
                        break;
                    } else if (o0oVarOo.m.equals(obj2)) {
                        o0oVarOo.m0 = this.mmm.o(o0oVarOo.m0, iIntValue3);
                    } else {
                        o0oVarOo.m0 = o0oVarOo.m0.o();
                    }
                }
            }
            this.mn0 = this.mn0.o(oVarO4, o(oVarO4, oVarO4.o() ? 0L : jLongValue3), jLongValue3);
            return;
        }
        if (iO != i2) {
            this.mn0 = this.mn0.o(iO);
        }
        o0n.o oVar2 = this.mn0.n;
        if (oVar2.o()) {
            o0n.o oVarO5 = this.mmm.o(iO, j);
            if (!oVarO5.equals(oVar2)) {
                this.mn0 = this.mn0.o(oVarO5, o(oVarO5, oVarO5.o() ? 0L : j), j);
                return;
            }
        }
        if (this.mmm.o(oVar2, this.nom)) {
            return;
        }
        on(false);
    }

    private int o(int i, onn onnVar, onn onnVar2) {
        int iN = onnVar.n();
        int i2 = 0;
        int iO = i;
        int iO2 = -1;
        while (i2 < iN && iO2 == -1) {
            onn onnVar3 = onnVar;
            iO = onnVar3.o(iO, this.m0n, this.m0m, this.n0m, this.n0n);
            if (iO == -1) {
                break;
            }
            iO2 = onnVar2.o(onnVar3.o(iO, this.m0n, true).m);
            i2++;
            onnVar = onnVar3;
        }
        return iO2;
    }

    private Pair<Integer, Long> o(o0 o0Var, boolean z) {
        int iO;
        onn onnVar = this.mn0.o;
        onn onnVar2 = o0Var.o;
        if (onnVar.o()) {
            return null;
        }
        onn onnVar3 = onnVar2.o() ? onnVar : onnVar2;
        try {
            Pair<Integer, Long> pairO = onnVar3.o(this.m0m, this.m0n, o0Var.m, o0Var.n);
            if (onnVar == onnVar3) {
                return pairO;
            }
            int iO2 = onnVar.o(onnVar3.o(((Integer) pairO.first).intValue(), this.m0n, true).m);
            if (iO2 != -1) {
                return Pair.create(Integer.valueOf(iO2), (Long) pairO.second);
            }
            if (!z || (iO = o(((Integer) pairO.first).intValue(), onnVar3, onnVar)) == -1) {
                return null;
            }
            return o(onnVar, onnVar.o(iO, this.m0n, false).n);
        } catch (IndexOutOfBoundsException unused) {
            throw new nn(onnVar, o0Var.m, o0Var.n);
        }
    }

    private Pair<Integer, Long> o(onn onnVar, int i) {
        return onnVar.o(this.m0m, this.m0n, i, -9223372036854775807L);
    }

    private void o(@Nullable o0o o0oVar) throws on {
        o0o o0oVarN = this.mmm.n();
        if (o0oVarN == null || o0oVar == o0oVarN) {
            return;
        }
        boolean[] zArr = new boolean[this.omo.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            omo[] omoVarArr = this.omo;
            if (i < omoVarArr.length) {
                omo omoVar = omoVarArr[i];
                zArr[i] = omoVar.a_() != 0;
                if (o0oVarN.mn.o(i)) {
                    i2++;
                }
                if (zArr[i] && (!o0oVarN.mn.o(i) || (omoVar.mo() && omoVar.om() == o0oVar.n[i]))) {
                    m(omoVar);
                }
                i++;
            } else {
                this.mn0 = this.mn0.o(o0oVarN.mm, o0oVarN.mn);
                o(zArr, i2);
                return;
            }
        }
    }

    private void o(boolean[] zArr, int i) throws on {
        this.mnm = new omo[i];
        o0o o0oVarN = this.mmm.n();
        int i2 = 0;
        for (int i3 = 0; i3 < this.omo.length; i3++) {
            if (o0oVarN.mn.o(i3)) {
                o(i3, zArr[i3], i2);
                i2++;
            }
        }
    }

    private void o(int i, boolean z, int i2) throws on {
        o0o o0oVarN = this.mmm.n();
        omo omoVar = this.omo[i];
        this.mnm[i2] = omoVar;
        if (omoVar.a_() == 0) {
            com.thinkup.basead.exoplayer.mo.mo moVar = o0oVarN.mn;
            omn omnVar = moVar.m[i];
            no[] noVarArrO = o(moVar.n.o(i));
            boolean z2 = this.n00 && this.mn0.om == 3;
            omoVar.o(omnVar, noVarArrO, o0oVarN.n[i], this.nom, !z && z2, o0oVarN.oo);
            this.mom.o(omoVar);
            if (z2) {
                omoVar.b_();
            }
        }
    }

    @NonNull
    private static no[] o(com.thinkup.basead.exoplayer.mo.om omVar) {
        int iOn = omVar != null ? omVar.on() : 0;
        no[] noVarArr = new no[iOn];
        for (int i = 0; i < iOn; i++) {
            noVarArr[i] = omVar.o(i);
        }
        return noVarArr;
    }
}
