package com.thinkup.core.o;

import android.text.TextUtils;
import android.util.Pair;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.common.o0.o;
import com.thinkup.core.common.on.mm;
import com.thinkup.core.common.on.mo;
import com.thinkup.core.common.on.o0mm;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes7.dex */
public final class oo {
    private static final String o = "AdSourceFltRuleHandler";
    private final com.thinkup.core.common.o0.o m;
    private final Map<String, Long> n = new ConcurrentHashMap();
    private final Map<String, Pair<Integer, Long>> oo = new ConcurrentHashMap();
    private final Set<String> o0 = new CopyOnWriteArraySet();

    public oo(com.thinkup.core.common.o0.o oVar) {
        this.m = oVar;
    }

    public final mo m(o0mm o0mmVar) {
        String strOnn;
        int iO;
        com.thinkup.core.common.on.o0 o0VarO;
        try {
            strOnn = o0mmVar.onn();
            iO = o0mmVar.m0on().o();
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(strOnn)) {
            return null;
        }
        Long l = this.n.get(strOnn);
        boolean z = false;
        if (l == null ? !((o0VarO = o("4", strOnn, iO)) == null || o0VarO.nm() <= System.currentTimeMillis()) : l.longValue() > System.currentTimeMillis()) {
            z = true;
        }
        if (z) {
            if (iO == 1) {
                return new mo(32, ErrorCode.getErrorCode(ErrorCode.noFillNcError, "", ""));
            }
            if (iO == 2) {
                return new mo(33, ErrorCode.getErrorCode(ErrorCode.noFillSError, "", ""));
            }
            if (iO != 3) {
                return null;
            }
            return new mo(34, ErrorCode.getErrorCode(ErrorCode.noFillSrError, "", ""));
        }
        return null;
    }

    public final void n(o0mm o0mmVar) {
        try {
            mm mmVarM0on = o0mmVar.m0on();
            if (mmVarM0on == null) {
                return;
            }
            int iO = mmVarM0on.o();
            String strOnn = o0mmVar.onn();
            if (iO == 1 && !TextUtils.isEmpty(strOnn)) {
                List<Pair<String, String>> listM = m("4", strOnn, iO);
                if (this.o0.contains(strOnn)) {
                    return;
                }
                this.o0.add(strOnn);
                this.n.remove(strOnn);
                this.m.o(listM);
            }
        } catch (Throwable unused) {
        }
    }

    public final void o(o0mm o0mmVar) {
        try {
            mm mmVarM0on = o0mmVar.m0on();
            int iO = mmVarM0on.o();
            if (iO != 3) {
                return;
            }
            String strOnn = o0mmVar.onn();
            if (TextUtils.isEmpty(strOnn)) {
                return;
            }
            com.thinkup.core.common.on.o0 o0VarO = o("3", strOnn, iO);
            int i = 1;
            boolean z = o0VarO != null;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z) {
                long jMo = o0VarO.mo();
                if (jCurrentTimeMillis < mmVarM0on.o0() + jMo) {
                    i = 1 + o0VarO.o;
                    jCurrentTimeMillis = jMo;
                }
            } else {
                o0VarO = new com.thinkup.core.common.on.o0("3");
                o0VarO.o(strOnn);
                o0VarO.o(iO);
            }
            o0VarO.o(jCurrentTimeMillis);
            o0VarO.o = i;
            this.oo.put(strOnn, new Pair<>(Integer.valueOf(i), Long.valueOf(jCurrentTimeMillis)));
            this.m.o(o0VarO, z);
        } catch (Throwable unused) {
        }
    }

    public final void o0(o0mm o0mmVar) {
        com.thinkup.core.common.on.o0 o0VarO;
        long jOm;
        long j;
        try {
            mm mmVarM0on = o0mmVar.m0on();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iO = mmVarM0on.o();
            String strOnn = o0mmVar.onn();
            if (TextUtils.isEmpty(strOnn)) {
                return;
            }
            o0mmVar.onn();
            com.thinkup.core.common.on.o0 o0Var = new com.thinkup.core.common.on.o0("4");
            com.thinkup.core.common.on.o0 o0Var2 = null;
            if (iO == 3) {
                boolean zContainsKey = this.oo.containsKey(strOnn);
                Pair<Integer, Long> pair = this.oo.get(strOnn);
                if (!zContainsKey || pair == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new Pair(o(o.C0542o.m0, "="), strOnn));
                    arrayList.add(new Pair(o(o.C0542o.nn, "="), String.valueOf(iO)));
                    o0VarO = null;
                    for (com.thinkup.core.common.on.o0 o0Var3 : this.m.o(arrayList, 2)) {
                        if ("4".equals(o0Var3.o())) {
                            o0VarO = o0Var3;
                        } else if ("3".equals(o0Var3.o())) {
                            o0Var2 = o0Var3;
                        }
                    }
                } else {
                    int iIntValue = ((Integer) pair.first).intValue();
                    long jLongValue = ((Long) pair.second).longValue();
                    o0Var2 = new com.thinkup.core.common.on.o0("3");
                    o0Var2.o = iIntValue;
                    o0Var2.o(jLongValue);
                    o0Var2.o(3);
                    o0VarO = o("4", strOnn, iO);
                }
            } else {
                o0VarO = o("4", strOnn, iO);
            }
            boolean z = o0VarO != null;
            if (z) {
                o0VarO.oo();
                int iNo = o0VarO.no() + 1;
                long jMo = o0VarO.mo();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                int iO2 = mmVarM0on.o();
                if (iO2 == 1) {
                    if (iNo >= mmVarM0on.m()) {
                        jOm = mmVarM0on.om();
                        j = jCurrentTimeMillis2 + jOm;
                    }
                    j = 0;
                } else if (iO2 != 2) {
                    if (iO2 == 3) {
                        if (jCurrentTimeMillis2 >= jMo + mmVarM0on.o0()) {
                            o0VarO.o(jCurrentTimeMillis2);
                            iNo = 1;
                        } else {
                            int i = o0Var2 != null ? o0Var2.o : 0;
                            if (i > 0 && i >= mmVarM0on.on() && (iNo * 100) / i >= mmVarM0on.oo()) {
                                jOm = mmVarM0on.om();
                                j = jCurrentTimeMillis2 + jOm;
                            }
                        }
                    }
                    j = 0;
                } else if (jCurrentTimeMillis2 >= jMo + mmVarM0on.o0()) {
                    o0VarO.o(jCurrentTimeMillis2);
                    iNo = 1;
                    j = 0;
                } else {
                    if (iNo >= mmVarM0on.n()) {
                        jOm = mmVarM0on.om();
                        j = jCurrentTimeMillis2 + jOm;
                    }
                    j = 0;
                }
                if (j > 0) {
                    mmVarM0on.o();
                }
                o0VarO.m(j);
                o0VarO.m(iNo);
                o0Var = o0VarO;
            } else {
                o0Var.o(strOnn);
                o0Var.o(iO);
                o0Var.o(jCurrentTimeMillis);
                o0Var.m(1);
                o0Var.m(0L);
            }
            if (iO == 1) {
                this.o0.remove(strOnn);
            }
            if (iO == 3 && o0Var2 != null) {
                o0Var.o(o0Var2.mo());
            }
            this.n.put(strOnn, Long.valueOf(o0Var.nm()));
            this.m.o(o0Var, z);
        } catch (Throwable unused) {
        }
    }

    private static List<Pair<String, String>> m(String str, String str2, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(o("event_type", "="), str));
        arrayList.add(new Pair(o(o.C0542o.m0, "="), str2));
        arrayList.add(new Pair(o(o.C0542o.nn, "="), String.valueOf(i)));
        return arrayList;
    }

    private static com.thinkup.core.common.on.o0 o(mm mmVar, com.thinkup.core.common.on.o0 o0Var, com.thinkup.core.common.on.o0 o0Var2) {
        long jOm;
        long j;
        o0Var2.oo();
        int i = 1;
        int iNo = o0Var2.no() + 1;
        long jMo = o0Var2.mo();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iO = mmVar.o();
        if (iO == 1) {
            if (iNo >= mmVar.m()) {
                jOm = mmVar.om();
                j = jCurrentTimeMillis + jOm;
                i = iNo;
            }
            i = iNo;
            j = 0;
        } else if (iO != 2) {
            if (iO != 3) {
                i = iNo;
                j = 0;
            } else if (jCurrentTimeMillis >= jMo + mmVar.o0()) {
                o0Var2.o(jCurrentTimeMillis);
                j = 0;
            } else {
                int i2 = o0Var != null ? o0Var.o : 0;
                if (i2 > 0 && i2 >= mmVar.on() && (iNo * 100) / i2 >= mmVar.oo()) {
                    jOm = mmVar.om();
                    j = jCurrentTimeMillis + jOm;
                    i = iNo;
                }
                i = iNo;
                j = 0;
            }
        } else if (jCurrentTimeMillis >= jMo + mmVar.o0()) {
            o0Var2.o(jCurrentTimeMillis);
            j = 0;
        } else {
            if (iNo >= mmVar.n()) {
                jOm = mmVar.om();
                j = jCurrentTimeMillis + jOm;
                i = iNo;
            }
            i = iNo;
            j = 0;
        }
        if (j > 0) {
            mmVar.o();
        }
        o0Var2.m(j);
        o0Var2.m(i);
        return o0Var2;
    }

    private static mo o(int i) {
        if (i == 1) {
            return new mo(32, ErrorCode.getErrorCode(ErrorCode.noFillNcError, "", ""));
        }
        if (i == 2) {
            return new mo(33, ErrorCode.getErrorCode(ErrorCode.noFillSError, "", ""));
        }
        if (i != 3) {
            return null;
        }
        return new mo(34, ErrorCode.getErrorCode(ErrorCode.noFillSrError, "", ""));
    }

    private static String o(String str) {
        return o(str, "=");
    }

    private static String o(String str, String str2) {
        return String.format("%s %s ?", str, str2);
    }

    private com.thinkup.core.common.on.o0 o(String str, String str2, int i) {
        List<com.thinkup.core.common.on.o0> listO = this.m.o(m(str, str2, i), 1);
        if (listO.isEmpty()) {
            return null;
        }
        return listO.get(0);
    }

    private List<com.thinkup.core.common.on.o0> o(String str, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(o(o.C0542o.m0, "="), str));
        arrayList.add(new Pair(o(o.C0542o.nn, "="), String.valueOf(i)));
        return this.m.o(arrayList, 2);
    }
}
