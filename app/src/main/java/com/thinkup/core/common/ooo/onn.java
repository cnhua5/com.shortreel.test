package com.thinkup.core.common.ooo;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdFilter;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.common.on.mnn;
import com.thinkup.core.common.on.o00m;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0mn;
import com.thinkup.core.common.on.o0nn;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* loaded from: classes7.dex */
public final class onn {
    private static final String m = "PlacementPrepareUtils";
    static Random o = new Random();

    /* renamed from: com.thinkup.core.common.ooo.onn$1 */
    public class AnonymousClass1 implements com.thinkup.core.common.mm.om {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.mm.om
        public final void o(o0mm o0mmVar, int i, int i2) {
            o0mmVar.moo(i);
            if (i2 >= 0) {
                o0mmVar.mo0(i2);
                o0mn o0mnVarO = com.thinkup.core.common.o.o().o(o00mVar.n().oomm(), o0mmVar);
                if (o0mnVarO != null) {
                    o0mnVarO.m(o0mmVar.oo00());
                }
            }
        }
    }

    public static void m(o00m o00mVar, List<o0mm> list) {
        List<o0mm> listO0 = o00mVar.o0();
        List<o0mm> listOo = o00mVar.oo();
        List<o0mm> listOm = o00mVar.om();
        List<o0mm> listOn = o00mVar.on();
        o(listO0, listOo, o00mVar.n(), list);
        o(listO0, listOm, o00mVar.n(), list);
        o(listO0, listOn, o00mVar.n(), list);
    }

    @WorkerThread
    public static final o00m o(com.thinkup.core.o0.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2) {
        List<o0mm> listO;
        List<o0mm> listO2;
        List<o0mm> listN;
        List<o0mm> listO0;
        List<o0mm> listOo;
        if (n0Var == null) {
            return null;
        }
        TUAdRequest tUAdRequestO = n0Var2.o();
        if (tUAdRequestO != null) {
            n0Var.o(tUAdRequestO);
        }
        if (n0Var2.nn0()) {
            n0Var2.oomm();
            n0Var2.no0();
            listO = new ArrayList<>();
            listO2 = com.thinkup.core.o0.ooo.o(n0Var, n0Var.n0n());
            listN = new ArrayList<>();
            listO0 = new ArrayList<>();
            listOo = new ArrayList<>();
        } else {
            n0Var2.oomm();
            n0Var2.no0();
            listO = o(n0Var2, n0Var, com.thinkup.core.o0.ooo.m(n0Var));
            n0Var2.oomm();
            n0Var2.no0();
            listO2 = com.thinkup.core.o0.ooo.o(n0Var);
            listN = com.thinkup.core.o0.ooo.n(n0Var);
            com.thinkup.core.n.o.o().o(n0Var2, listO, n0Var);
            com.thinkup.core.n.o.o().o(n0Var2, listN, n0Var);
            listO0 = com.thinkup.core.o0.ooo.o0(n0Var);
            listOo = com.thinkup.core.o0.ooo.oo(n0Var);
        }
        o00m o00mVar = new o00m(n0Var, n0Var2, listO.size() + listO2.size() + listN.size() + listO0.size() + listOo.size());
        o00mVar.o(listO);
        o00mVar.m(listO2);
        o00mVar.oo(listN);
        o00mVar.n(listO0);
        o00mVar.o0(listOo);
        m(n0Var, o00mVar.n(), listO);
        m(n0Var, o00mVar.n(), listO2);
        m(n0Var, o00mVar.n(), listN);
        m(n0Var, o00mVar.n(), listO0);
        m(n0Var, o00mVar.n(), listOo);
        return o00mVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x02c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m(com.thinkup.core.o0.n0 r16, com.thinkup.core.common.on.n0 r17, java.util.List<com.thinkup.core.common.on.o0mm> r18) {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.ooo.onn.m(com.thinkup.core.o0.n0, com.thinkup.core.common.on.n0, java.util.List):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x012e, code lost:
    
        r16.oomm();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<com.thinkup.core.common.on.o0mm> o(com.thinkup.core.common.on.n0 r16, com.thinkup.core.o0.n0 r17, java.util.List<com.thinkup.core.common.on.o0mm> r18) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.ooo.onn.o(com.thinkup.core.common.on.n0, com.thinkup.core.o0.n0, java.util.List):java.util.List");
    }

    private static boolean o(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static List<o0mm> o(o00m o00mVar, List<o0mm> list) {
        return o00.o(list, new com.thinkup.core.common.mm.om() { // from class: com.thinkup.core.common.ooo.onn.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.core.common.mm.om
            public final void o(o0mm o0mmVar, int i, int i2) {
                o0mmVar.moo(i);
                if (i2 >= 0) {
                    o0mmVar.mo0(i2);
                    o0mn o0mnVarO = com.thinkup.core.common.o.o().o(o00mVar.n().oomm(), o0mmVar);
                    if (o0mnVarO != null) {
                        o0mnVarO.m(o0mmVar.oo00());
                    }
                }
            }
        });
    }

    private static void o(List<o0mm> list, List<o0mm> list2, com.thinkup.core.common.on.n0 n0Var, List<o0mm> list3) {
        String strOomm = n0Var.oomm();
        if (list == null || list2 == null) {
            return;
        }
        boolean z = false;
        for (int size = list2.size() - 1; size >= 0; size--) {
            o0mm o0mmVar = list2.get(size);
            if (o0mmVar.o0on()) {
                list3.add(o0mmVar);
            }
            if (!o(strOomm, o0mmVar)) {
                o0mn o0mnVarO = com.thinkup.core.common.o.o().o(strOomm, o0mmVar);
                o0mm o0mmVar2 = null;
                com.thinkup.core.common.on.o oVarO = o0mnVarO != null ? o0mnVarO.o((com.thinkup.core.common.on.on0) null).o() : null;
                if (oVarO != null) {
                    o0mmVar.o(oVarO.oo().getUnitGroupInfo(), 0, 3, 1);
                    o00.o(o0mmVar);
                    o0mmVar.toString();
                    o0mmVar2 = o0mmVar;
                }
                if (o0mmVar2 == null) {
                    try {
                        com.thinkup.core.common.on.on0 on0VarO = com.thinkup.core.m.n.o().o(strOomm, o0mmVar);
                        if (on0VarO != null && !on0VarO.o()) {
                            o0mmVar.o(on0VarO, 0, 2, 1);
                            o0mmVar2 = o0mmVar;
                        } else if (on0VarO != null) {
                            com.thinkup.core.m.o0.n.o(on0VarO, new mnn(1, o0mmVar, n0Var), true, 25);
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (o0mmVar2 != null) {
                    try {
                        if (o0mmVar.oom() == 7) {
                            z = true;
                        }
                        list2.remove(size);
                        o00.o(list, o0mmVar);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        if (z) {
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                if (list2.get(size2).oom() == 7) {
                    list2.remove(size2);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void o(com.thinkup.core.o0.n0 r10, com.thinkup.core.common.on.n0 r11, java.util.List<com.thinkup.core.common.on.o0mm> r12) {
        /*
            java.util.Iterator r12 = r12.iterator()
        L4:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Lb1
            java.lang.Object r0 = r12.next()
            r4 = r0
            com.thinkup.core.common.on.o0mm r4 = (com.thinkup.core.common.on.o0mm) r4
            com.thinkup.core.common.on.n0 r0 = r11.nmm()
            java.lang.String r1 = r11.oomm()
            r2 = 0
            com.thinkup.core.common.ooo.mo0.o(r0, r4, r2, r2)
            com.thinkup.core.common.n.o0n r3 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r3 = r3.on()
            com.thinkup.core.o.o r3 = com.thinkup.core.o.o.o(r3)
            java.lang.String r5 = r4.onn()
            int r6 = r10.o0oo()
            com.thinkup.core.common.on.o00o$o r3 = r3.o(r1, r5, r6)
            if (r3 == 0) goto L3a
            int r5 = r3.oo
            goto L3b
        L3a:
            r5 = r2
        L3b:
            if (r3 == 0) goto L41
            int r3 = r3.o0
            r6 = r3
            goto L42
        L41:
            r6 = r2
        L42:
            r3 = 0
            com.thinkup.core.api.AdError r7 = o(r2, r0, r4, r3)
            if (r7 == 0) goto L4
            java.lang.String r3 = r7.getCode()
            r3.getClass()
            int r8 = r3.hashCode()
            r9 = -1
            switch(r8) {
                case 1537309: goto L70;
                case 1537310: goto L65;
                case 1537311: goto L5a;
                default: goto L58;
            }
        L58:
            r2 = r9
            goto L79
        L5a:
            java.lang.String r2 = "2034"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L63
            goto L58
        L63:
            r2 = 2
            goto L79
        L65:
            java.lang.String r2 = "2033"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L6e
            goto L58
        L6e:
            r2 = 1
            goto L79
        L70:
            java.lang.String r8 = "2032"
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L79
            goto L58
        L79:
            switch(r2) {
                case 0: goto L86;
                case 1: goto L83;
                case 2: goto L80;
                default: goto L7c;
            }
        L7c:
            r2 = 9
        L7e:
            r8 = r2
            goto L89
        L80:
            r2 = 31
            goto L7e
        L83:
            r2 = 30
            goto L7e
        L86:
            r2 = 29
            goto L7e
        L89:
            java.lang.String r2 = r7.getPlatformMSG()
            r4.m0(r2)
            double r2 = r4.m0oo()
            r0.nn(r2)
            java.lang.String r2 = r4.m0om()
            r0.onm(r2)
            java.lang.String r3 = r7.getPlatformMSG()
            r2 = r11
            com.thinkup.core.common.ooo.on0.o(r1, r2, r3, r4, r5, r6)
            com.thinkup.core.common.oo0.oo.o(r0, r8, r7)
            r4.mn()
            r12.remove()
            goto L4
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.ooo.onn.o(com.thinkup.core.o0.n0, com.thinkup.core.common.on.n0, java.util.List):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean o(com.thinkup.core.o0.n0 r9, com.thinkup.core.common.on.n0 r10, com.thinkup.core.common.on.o0mm r11) {
        /*
            com.thinkup.core.common.on.n0 r0 = r10.nmm()
            java.lang.String r1 = r10.oomm()
            r2 = 0
            com.thinkup.core.common.ooo.mo0.o(r0, r11, r2, r2)
            com.thinkup.core.common.n.o0n r3 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r3 = r3.on()
            com.thinkup.core.o.o r3 = com.thinkup.core.o.o.o(r3)
            java.lang.String r4 = r11.onn()
            int r9 = r9.o0oo()
            com.thinkup.core.common.on.o00o$o r9 = r3.o(r1, r4, r9)
            if (r9 == 0) goto L2a
            int r3 = r9.oo
            r5 = r3
            goto L2b
        L2a:
            r5 = r2
        L2b:
            if (r9 == 0) goto L31
            int r9 = r9.o0
            r6 = r9
            goto L32
        L31:
            r6 = r2
        L32:
            r9 = 0
            com.thinkup.core.api.AdError r9 = o(r2, r0, r11, r9)
            if (r9 == 0) goto L9c
            java.lang.String r3 = r9.getCode()
            r3.getClass()
            int r4 = r3.hashCode()
            r7 = 1
            r8 = -1
            switch(r4) {
                case 1537309: goto L61;
                case 1537310: goto L56;
                case 1537311: goto L4b;
                default: goto L49;
            }
        L49:
            r2 = r8
            goto L6a
        L4b:
            java.lang.String r2 = "2034"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L54
            goto L49
        L54:
            r2 = 2
            goto L6a
        L56:
            java.lang.String r2 = "2033"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L5f
            goto L49
        L5f:
            r2 = r7
            goto L6a
        L61:
            java.lang.String r4 = "2032"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L6a
            goto L49
        L6a:
            switch(r2) {
                case 0: goto L77;
                case 1: goto L74;
                case 2: goto L71;
                default: goto L6d;
            }
        L6d:
            r2 = 9
        L6f:
            r8 = r2
            goto L7a
        L71:
            r2 = 31
            goto L6f
        L74:
            r2 = 30
            goto L6f
        L77:
            r2 = 29
            goto L6f
        L7a:
            java.lang.String r2 = r9.getPlatformMSG()
            r11.m0(r2)
            double r2 = r11.m0oo()
            r0.nn(r2)
            java.lang.String r2 = r11.m0om()
            r0.onm(r2)
            java.lang.String r3 = r9.getPlatformMSG()
            r2 = r10
            r4 = r11
            com.thinkup.core.common.ooo.on0.o(r1, r2, r3, r4, r5, r6)
            com.thinkup.core.common.oo0.oo.o(r0, r8, r9)
            return r7
        L9c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.ooo.onn.o(com.thinkup.core.o0.n0, com.thinkup.core.common.on.n0, com.thinkup.core.common.on.o0mm):boolean");
    }

    public static AdError o(int i, com.thinkup.core.common.on.n0 n0Var, o0mm o0mmVar, com.thinkup.core.common.on.om0 om0Var) {
        Map<String, TUAdFilter> mapNoo;
        TUAdFilter tUAdFilter;
        if (n0Var == null || o0mmVar == null || (mapNoo = com.thinkup.core.common.n.o0n.m().noo()) == null || mapNoo.isEmpty() || (tUAdFilter = mapNoo.get(n0Var.oomm())) == null) {
            return null;
        }
        int iOo = o00.oo(o0mmVar.mo());
        String strO = moo.o(o0mmVar, (TUBaseAdAdapter) null);
        double dO = o00.o(o0mmVar);
        if (om0Var != null) {
            dO = om0Var.getSortPrice();
        }
        return tUAdFilter.doFilter(new o0nn(i, String.valueOf(o0mmVar.n0()), String.valueOf(iOo), dO, strO, o0mmVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean o(int r18, com.thinkup.core.o0.n0 r19, com.thinkup.core.common.on.n0 r20, com.thinkup.core.common.on.o0mm r21) {
        /*
            Method dump skipped, instructions count: 984
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.ooo.onn.o(int, com.thinkup.core.o0.n0, com.thinkup.core.common.on.n0, com.thinkup.core.common.on.o0mm):boolean");
    }

    private static boolean o(String str, o0mm o0mmVar) {
        com.thinkup.core.common.on.o oVarO;
        if (moo.m(o0mmVar)) {
            com.thinkup.core.common.on.on0 on0VarO = com.thinkup.core.m.n.o().o(str, o0mmVar);
            if (on0VarO != null && !on0VarO.o() && on0VarO.o0n()) {
                return false;
            }
            o0mn o0mnVarO = com.thinkup.core.common.o.o().o(str, o0mmVar);
            if (o0mnVarO != null && (oVarO = o0mnVarO.o((com.thinkup.core.common.on.on0) null).o()) != null && oVarO.oo() != null && oVarO.oo().getUnitGroupInfo() != null && TextUtils.equals(oVarO.oo().getUnitGroupInfo().onn(), o0mmVar.onn()) && oVarO.oo().getUnitGroupInfo().onnn()) {
                return false;
            }
            Boolean boolO = com.thinkup.core.common.o.mo.o(com.thinkup.core.common.n.o0n.m().on()).o(o0mmVar);
            if (boolO != null) {
                return boolO.booleanValue();
            }
        }
        return o0mmVar.oon() == 2;
    }
}
