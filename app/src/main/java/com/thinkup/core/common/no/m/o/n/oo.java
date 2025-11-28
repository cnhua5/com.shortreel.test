package com.thinkup.core.common.no.m.o.n;

import androidx.webkit.ProxyConfig;
import com.thinkup.core.common.no.m.m00;
import com.thinkup.core.common.no.m.nm;
import com.thinkup.core.common.no.m.no;
import com.thinkup.core.common.no.m.onm;
import com.thinkup.core.common.no.m.oom;
import com.thinkup.core.common.no.m.ooo;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: classes7.dex */
public final class oo {
    private static final com.thinkup.core.common.no.n.om o = com.thinkup.core.common.no.n.om.o("\"\\");
    private static final com.thinkup.core.common.no.n.om m = com.thinkup.core.common.no.n.om.o("\t ,=");

    private oo() {
    }

    public static boolean m(m00 m00Var) {
        return n(m00Var.om()).contains(ProxyConfig.MATCH_ALL_SCHEMES);
    }

    private static Set<String> n(ooo oooVar) {
        Set<String> treeSet = Collections.EMPTY_SET;
        int iO = oooVar.o();
        for (int i = 0; i < iO; i++) {
            if ("Vary".equalsIgnoreCase(oooVar.o(i))) {
                String strM = oooVar.m(i);
                if (treeSet.isEmpty()) {
                    treeSet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strM.split(",")) {
                    treeSet.add(str.trim());
                }
            }
        }
        return treeSet;
    }

    public static long o(m00 m00Var) {
        return o(m00Var.om().o("Content-Length"));
    }

    private static String o0(com.thinkup.core.common.no.n.n nVar) {
        try {
            long jN = nVar.n(m);
            if (jN == -1) {
                jN = nVar.m();
            }
            if (jN != 0) {
                return nVar.oo(jN);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    private static Set<String> oo(m00 m00Var) {
        return n(m00Var.om());
    }

    private static boolean m(ooo oooVar) {
        return n(oooVar).contains(ProxyConfig.MATCH_ALL_SCHEMES);
    }

    private static long o(ooo oooVar) {
        return o(oooVar.o("Content-Length"));
    }

    private static int m(com.thinkup.core.common.no.n.n nVar) {
        int i = 0;
        while (!nVar.on() && nVar.n(0L) == 61) {
            i++;
            nVar.mn();
        }
        return i;
    }

    private static long o(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    private static ooo o(ooo oooVar, ooo oooVar2) {
        Set<String> setN = n(oooVar2);
        if (setN.isEmpty()) {
            return com.thinkup.core.common.no.m.o.n.n;
        }
        ooo.o oVar = new ooo.o();
        int iO = oooVar.o();
        for (int i = 0; i < iO; i++) {
            String strO = oooVar.o(i);
            if (setN.contains(strO)) {
                oVar.o(strO, oooVar.m(i));
            }
        }
        return oVar.o();
    }

    public static boolean o0(m00 m00Var) {
        if (m00Var.o().m().equals("HEAD")) {
            return false;
        }
        int iN = m00Var.n();
        return (((iN >= 100 && iN < 200) || iN == 204 || iN == 304) && o(m00Var) == -1 && !"chunked".equalsIgnoreCase(m00Var.o("Transfer-Encoding"))) ? false : true;
    }

    public static int m(String str, int i) throws NumberFormatException {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static ooo n(m00 m00Var) {
        ooo oooVarN = m00Var.mo().o().n();
        Set<String> setN = n(m00Var.om());
        if (setN.isEmpty()) {
            return com.thinkup.core.common.no.m.o.n.n;
        }
        ooo.o oVar = new ooo.o();
        int iO = oooVarN.o();
        for (int i = 0; i < iO; i++) {
            String strO = oooVarN.o(i);
            if (setN.contains(strO)) {
                oVar.o(strO, oooVarN.m(i));
            }
        }
        return oVar.o();
    }

    public static List<com.thinkup.core.common.no.m.m0> o(ooo oooVar, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < oooVar.o(); i++) {
            if (str.equalsIgnoreCase(oooVar.o(i))) {
                o(arrayList, new com.thinkup.core.common.no.n.n().m(oooVar.m(i)));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c1, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c1, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void o(java.util.List<com.thinkup.core.common.no.m.m0> r7, com.thinkup.core.common.no.n.n r8) {
        /*
            r0 = 0
        L1:
            r1 = r0
        L2:
            if (r1 != 0) goto Lf
            o(r8)
            java.lang.String r1 = o0(r8)
            if (r1 != 0) goto Lf
            goto Lbe
        Lf:
            boolean r2 = o(r8)
            java.lang.String r3 = o0(r8)
            if (r3 != 0) goto L2c
            boolean r8 = r8.on()
            if (r8 != 0) goto L21
            goto Lbe
        L21:
            com.thinkup.core.common.no.m.m0 r8 = new com.thinkup.core.common.no.m.m0
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r8.<init>(r1, r0)
            r7.add(r8)
            return
        L2c:
            int r4 = m(r8)
            boolean r5 = o(r8)
            if (r2 != 0) goto L66
            if (r5 != 0) goto L3e
            boolean r2 = r8.on()
            if (r2 == 0) goto L66
        L3e:
            com.thinkup.core.common.no.m.m0 r2 = new com.thinkup.core.common.no.m.m0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            char[] r3 = new char[r4]
            r4 = 61
            java.util.Arrays.fill(r3, r4)
            java.lang.String r4 = new java.lang.String
            r4.<init>(r3)
            r5.append(r4)
            java.lang.String r3 = r5.toString()
            java.util.Map r3 = java.util.Collections.singletonMap(r0, r3)
            r2.<init>(r1, r3)
            r7.add(r2)
            goto L1
        L66:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r5 = m(r8)
            int r4 = r4 + r5
        L70:
            if (r3 != 0) goto L80
            java.lang.String r3 = o0(r8)
            boolean r4 = o(r8)
            if (r4 != 0) goto Lc1
            int r4 = m(r8)
        L80:
            if (r4 == 0) goto Lc1
            r5 = 1
            if (r4 <= r5) goto L86
            goto Lbe
        L86:
            boolean r5 = o(r8)
            if (r5 == 0) goto L8d
            goto Lbe
        L8d:
            boolean r5 = r8.on()
            if (r5 != 0) goto La2
            r5 = 0
            byte r5 = r8.n(r5)
            r6 = 34
            if (r5 != r6) goto La2
            java.lang.String r5 = n(r8)
            goto La6
        La2:
            java.lang.String r5 = o0(r8)
        La6:
            if (r5 != 0) goto La9
            goto Lbe
        La9:
            java.lang.Object r3 = r2.put(r3, r5)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lb2
            goto Lbe
        Lb2:
            boolean r3 = o(r8)
            if (r3 != 0) goto Lbf
            boolean r3 = r8.on()
            if (r3 != 0) goto Lbf
        Lbe:
            return
        Lbf:
            r3 = r0
            goto L70
        Lc1:
            com.thinkup.core.common.no.m.m0 r4 = new com.thinkup.core.common.no.m.m0
            r4.<init>(r1, r2)
            r7.add(r4)
            r1 = r3
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.n.oo.o(java.util.List, com.thinkup.core.common.no.n.n):void");
    }

    private static String n(com.thinkup.core.common.no.n.n nVar) {
        if (nVar.mn() == 34) {
            com.thinkup.core.common.no.n.n nVar2 = new com.thinkup.core.common.no.n.n();
            while (true) {
                long jN = nVar.n(o);
                if (jN == -1) {
                    return null;
                }
                if (nVar.n(jN) == 34) {
                    nVar2.o(nVar, jN);
                    nVar.mn();
                    return nVar2.ooo();
                }
                if (nVar.m() == jN + 1) {
                    return null;
                }
                nVar2.o(nVar, jN);
                nVar.mn();
                nVar2.o(nVar, 1L);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    private static boolean o(com.thinkup.core.common.no.n.n nVar) {
        boolean z = false;
        while (!nVar.on()) {
            byte bN = nVar.n(0L);
            if (bN != 44) {
                if (bN != 32 && bN != 9) {
                    break;
                }
                nVar.mn();
            } else {
                nVar.mn();
                z = true;
            }
        }
        return z;
    }

    private static String o(int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, '=');
        return new String(cArr);
    }

    public static void o(nm nmVar, oom oomVar, ooo oooVar) {
        if (nmVar == nm.o) {
            return;
        }
        no.o(oomVar, oooVar).isEmpty();
    }

    public static int o(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int o(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    public static boolean o(m00 m00Var, ooo oooVar, onm onmVar) {
        for (String str : n(m00Var.om())) {
            if (!Objects.equals(oooVar.m(str), onmVar.m(str))) {
                return false;
            }
        }
        return true;
    }
}
