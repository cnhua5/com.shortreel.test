package com.thinkup.expressad.videocommon.m;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.videocommon.m.m0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class nn {
    private static final String n = "UnitCacheCtroller";
    private ExecutorService mn;
    private com.thinkup.expressad.videocommon.oo.o0 nm;
    private String no;
    private int o00;
    private com.thinkup.expressad.om.n o0o;
    private com.thinkup.expressad.videocommon.o0.n om;
    private ConcurrentHashMap<String, com.thinkup.expressad.videocommon.o0.n> on;
    private List<com.thinkup.expressad.foundation.o0.o0> o0 = new ArrayList();
    private boolean oo = true;
    private o0 m0 = new o0() { // from class: com.thinkup.expressad.videocommon.m.nn.1
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.videocommon.m.o0
        public final void o(long j, int i) {
            if (i == 5 || i == 4) {
                nn.o(nn.this);
                nn.this.o();
            }
            if (i == 2) {
                nn.o(nn.this);
            }
        }
    };
    private CopyOnWriteArrayList<Map<String, o>> mo = new CopyOnWriteArrayList<>();
    private long n0 = com.thinkup.expressad.om.o.m.mmm;
    private int nn = 2;
    com.thinkup.expressad.om.n o = null;
    com.thinkup.expressad.om.n m = null;
    private Context mm = o0n.m().on();

    /* renamed from: com.thinkup.expressad.videocommon.m.nn$1 */
    public class AnonymousClass1 implements o0 {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.videocommon.m.o0
        public final void o(long j, int i) {
            if (i == 5 || i == 4) {
                nn.o(nn.this);
                nn.this.o();
            }
            if (i == 2) {
                nn.o(nn.this);
            }
        }
    }

    public nn(List<com.thinkup.expressad.foundation.o0.o0> list, ExecutorService executorService, String str, int i) {
        this.o00 = 1;
        List<com.thinkup.expressad.foundation.o0.o0> list2 = this.o0;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        this.mn = executorService;
        this.no = str;
        this.o00 = i;
        n(this.o0);
    }

    private int m0() {
        try {
            com.thinkup.expressad.om.n nVar = this.o;
            if (nVar != null) {
                return nVar.om();
            }
            return 100;
        } catch (Exception unused) {
            return 100;
        }
    }

    public static /* synthetic */ boolean o(nn nnVar) {
        nnVar.oo = true;
        return true;
    }

    private void om() {
        CopyOnWriteArrayList<Map<String, o>> copyOnWriteArrayList = this.mo;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    int i = 0;
                    while (i < this.mo.size()) {
                        try {
                            Map<String, o> map = this.mo.get(i);
                            Iterator<Map.Entry<String, o>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                o value = it.next().getValue();
                                if (value != null && value.nm() != null && value.m() && value.o0()) {
                                    value.nn();
                                    this.mo.remove(map);
                                    i--;
                                }
                            }
                            i++;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static boolean on() {
        return true;
    }

    private void oo() {
        CopyOnWriteArrayList<Map<String, o>> copyOnWriteArrayList = this.mo;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i = 0;
                        while (i < this.mo.size()) {
                            Map<String, o> map = this.mo.get(i);
                            Iterator<Map.Entry<String, o>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                o value = it.next().getValue();
                                if (value != null) {
                                    if (jCurrentTimeMillis - value.n() > this.n0 * 1000 && value.mn() == 1) {
                                        value.mm();
                                        value.o(this.nn);
                                        this.mo.remove(map);
                                        i--;
                                    }
                                    if (value.mn() != 1 && value.mn() != 5 && value.mn() != 0) {
                                        this.mo.remove(map);
                                        i--;
                                    }
                                }
                            }
                            i++;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public final void o0() {
        CopyOnWriteArrayList<Map<String, o>> copyOnWriteArrayList = this.mo;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    try {
                        Iterator<Map<String, o>> it = this.mo.iterator();
                        while (it.hasNext()) {
                            Map<String, o> next = it.next();
                            if (next == null) {
                                return;
                            }
                            Iterator<Map.Entry<String, o>> it2 = next.entrySet().iterator();
                            while (it2.hasNext()) {
                                o value = it2.next().getValue();
                                if (value != null) {
                                    value.nn();
                                }
                            }
                        }
                        this.mo.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        List<com.thinkup.expressad.foundation.o0.o0> list = this.o0;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.o0.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m(java.util.List<com.thinkup.expressad.foundation.o0.o0> r11) {
        /*
            java.util.Iterator r11 = r11.iterator()
            r0 = 1
            r1 = r0
        L6:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto Lc1
            java.lang.Object r2 = r11.next()
            com.thinkup.expressad.foundation.o0.o0 r2 = (com.thinkup.expressad.foundation.o0.o0) r2
            java.lang.String r3 = r2.mo0()
            java.lang.String r4 = r2.mnm()
            java.lang.String r5 = r2.onoo()
            java.lang.String r6 = r2.ono0()
            com.thinkup.expressad.foundation.o0.o0$n r7 = r2.mm0()
            if (r7 == 0) goto L31
            com.thinkup.expressad.foundation.o0.o0$n r7 = r2.mm0()
            java.lang.String r7 = r7.oo()
            goto L33
        L31:
            java.lang.String r7 = ""
        L33:
            r2.mm0()
            r8 = 0
            if (r1 == 0) goto L4f
            boolean r9 = android.text.TextUtils.isEmpty(r7)
            if (r9 != 0) goto L4f
            java.lang.String r9 = "cmpt=1"
            boolean r9 = r7.contains(r9)
            if (r9 != 0) goto L4f
            boolean r7 = m(r2, r7)
            if (r7 != 0) goto L4f
        L4d:
            r1 = r8
            goto L6
        L4f:
            boolean r7 = r2.mm()
            boolean r9 = com.thinkup.expressad.foundation.m0.oom.om(r3)
            if (r7 == 0) goto L5e
            if (r9 == 0) goto L5c
            goto L5e
        L5c:
            r7 = r8
            goto L5f
        L5e:
            r7 = r0
        L5f:
            if (r1 == 0) goto L6a
            if (r7 == 0) goto L6a
            boolean r2 = m(r3, r2)
            if (r2 != 0) goto L6a
            goto L4d
        L6a:
            if (r1 == 0) goto L8f
            boolean r2 = com.thinkup.expressad.foundation.m0.omo.o(r4)
            if (r2 != 0) goto L8f
            com.thinkup.expressad.videocommon.m.no.o()
            java.lang.String r2 = com.thinkup.expressad.videocommon.m.no.o(r4)
            boolean r3 = com.thinkup.expressad.foundation.m0.omo.o(r2)
            if (r3 != 0) goto L4d
            java.io.File r3 = new java.io.File
            r3.<init>(r2)
            long r2 = r3.length()
            r9 = 0
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 > 0) goto L8f
            goto L4d
        L8f:
            if (r1 == 0) goto La8
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 != 0) goto La8
            java.lang.String r2 = com.thinkup.expressad.foundation.m0.ooo.o(r5)
            android.graphics.Bitmap r2 = com.thinkup.expressad.foundation.on.o0.o.o(r2)
            if (r2 == 0) goto La7
            boolean r2 = r2.isRecycled()
            if (r2 == 0) goto La8
        La7:
            r1 = r8
        La8:
            if (r1 == 0) goto L6
            boolean r2 = android.text.TextUtils.isEmpty(r6)
            if (r2 != 0) goto L6
            java.lang.String r2 = com.thinkup.expressad.foundation.m0.ooo.o(r6)
            android.graphics.Bitmap r2 = com.thinkup.expressad.foundation.on.o0.o.o(r2)
            if (r2 == 0) goto L4d
            boolean r2 = r2.isRecycled()
            if (r2 == 0) goto L6
            goto L4d
        Lc1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.videocommon.m.nn.m(java.util.List):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0094 A[Catch: Exception -> 0x01e8, TRY_ENTER, TryCatch #2 {Exception -> 0x01e8, blocks: (B:126:0x0027, B:128:0x002f, B:130:0x0042, B:132:0x004a, B:140:0x0094, B:142:0x009e, B:144:0x00a6, B:145:0x00ac, B:147:0x00b4, B:148:0x00c8, B:150:0x00cc, B:151:0x00d3, B:153:0x00db, B:155:0x00f0, B:156:0x00f8, B:158:0x00fc), top: B:207:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void n(java.util.List<com.thinkup.expressad.foundation.o0.o0> r12) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.videocommon.m.nn.n(java.util.List):void");
    }

    public final void o(com.thinkup.expressad.videocommon.o0.n nVar) {
        this.om = nVar;
    }

    public final void o(String str, com.thinkup.expressad.videocommon.o0.n nVar) {
        if (this.on == null) {
            this.on = new ConcurrentHashMap<>();
        }
        this.on.put(str, nVar);
    }

    /* renamed from: com.thinkup.expressad.videocommon.m.nn$2 */
    public class AnonymousClass2 implements com.thinkup.expressad.videocommon.o0.n {
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass2(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            o0Var = o0Var;
        }

        @Override // com.thinkup.expressad.videocommon.o0.n
        public final void o(String str) {
            com.thinkup.expressad.videocommon.o0.n nVar;
            if (nn.this.om != null) {
                nn.this.om.o(str);
            }
            if (nn.this.on == null || nn.this.on.size() <= 0 || o0Var == null || (nVar = (com.thinkup.expressad.videocommon.o0.n) nn.this.on.get(o0Var.noo())) == null) {
                return;
            }
            nVar.o(str);
        }

        @Override // com.thinkup.expressad.videocommon.o0.n
        public final void o(String str, String str2) {
            com.thinkup.expressad.videocommon.o0.n nVar;
            com.thinkup.expressad.foundation.o0.o0 o0Var = o0Var;
            if (o0Var == null || o0Var.oo0n() == null || o0Var.oo0n().size() <= 0 || !o0Var.oo0n().contains(0)) {
                if (nn.this.om != null) {
                    nn.this.om.o(str, str2);
                }
                if (nn.this.on == null || nn.this.on.size() <= 0 || o0Var == null || (nVar = (com.thinkup.expressad.videocommon.o0.n) nn.this.on.get(o0Var.noo())) == null) {
                    return;
                }
                nVar.o(str, str2);
            }
        }
    }

    public final void o(List<com.thinkup.expressad.foundation.o0.o0> list) {
        List<com.thinkup.expressad.foundation.o0.o0> list2 = this.o0;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        n(this.o0);
    }

    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        List<com.thinkup.expressad.foundation.o0.o0> list = this.o0;
        if (list != null && o0Var != null) {
            list.add(o0Var);
        }
        n(this.o0);
    }

    public final List<o> o(boolean z, List<com.thinkup.expressad.foundation.o0.o0> list) {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<Map<String, o>> copyOnWriteArrayList = this.mo;
        if (copyOnWriteArrayList != null) {
            synchronized (copyOnWriteArrayList) {
                try {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i = 0;
                        while (i < this.mo.size()) {
                            Map<String, o> map = this.mo.get(i);
                            Iterator<Map.Entry<String, o>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                o value = it.next().getValue();
                                if (value != null && value.nm() != null) {
                                    com.thinkup.expressad.foundation.o0.o0 o0VarNm = value.nm();
                                    boolean z2 = false;
                                    for (com.thinkup.expressad.foundation.o0.o0 o0Var : list) {
                                        if (o0VarNm != null && o0Var != null && !TextUtils.isEmpty(o0VarNm.noo()) && !TextUtils.isEmpty(o0Var.noo()) && o0VarNm.on00().equals(o0Var.on00()) && o0VarNm.noo().equals(o0Var.noo())) {
                                            z2 = true;
                                        }
                                    }
                                    if (!z2) {
                                        continue;
                                    } else if ((z && !o0VarNm.on0()) || (!z && o0VarNm.on0())) {
                                        o0VarNm.on0();
                                    } else {
                                        String strMo0 = o0VarNm.mo0();
                                        String strMnm = o0VarNm.mnm();
                                        String strOo = "";
                                        if (o0VarNm.mm0() != null) {
                                            strOo = o0VarNm.mm0().oo();
                                        }
                                        o0VarNm.mm0();
                                        if (TextUtils.isEmpty(strOo) || strOo.contains("cmpt=1") || m(o0VarNm, strOo)) {
                                            if (m(strMo0, o0VarNm)) {
                                                if (value.m()) {
                                                    value.nn();
                                                } else if (omo.o(strMnm)) {
                                                    arrayList.add(value);
                                                } else if (o(value, m(o0VarNm))) {
                                                    arrayList.add(value);
                                                }
                                            }
                                            boolean zIsEmpty = TextUtils.isEmpty(value.no());
                                            int iMn = value.mn();
                                            if (iMn == 5) {
                                                if (value.m()) {
                                                    value.nn();
                                                    this.mo.remove(map);
                                                    i--;
                                                } else if (!zIsEmpty) {
                                                    value.n0();
                                                } else {
                                                    if (!o(strMo0, o0VarNm)) {
                                                        return null;
                                                    }
                                                    arrayList.add(value);
                                                }
                                            } else {
                                                long jN = value.n();
                                                if (value.mn() == 1 && jCurrentTimeMillis - jN > this.n0 * 1000) {
                                                    value.mm();
                                                    this.mo.remove(map);
                                                } else {
                                                    if (iMn != 4 && iMn != 2) {
                                                        if (iMn == 1) {
                                                            if (!value.m()) {
                                                                if (!com.thinkup.expressad.m.o0o && o(value, m(o0VarNm)) && o(strMo0, o0VarNm)) {
                                                                    boolean z3 = com.thinkup.expressad.m.o;
                                                                    arrayList.add(value);
                                                                }
                                                            }
                                                        }
                                                        if (o(value, m(o0VarNm)) && o(strMo0, o0VarNm)) {
                                                            arrayList.add(value);
                                                        }
                                                    }
                                                    this.mo.remove(map);
                                                }
                                                i--;
                                            }
                                        }
                                    }
                                }
                            }
                            i++;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    private int o0(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        try {
            if (o0Var.om0() == 298) {
                if (this.m == null) {
                    com.thinkup.expressad.om.m.o();
                    this.m = com.thinkup.expressad.om.m.o(com.thinkup.expressad.foundation.m.m.n().om(), this.no);
                }
                return this.m.om();
            }
            if (o0Var.om0() == 42) {
                return m0();
            }
            if (this.nm == null) {
                this.nm = com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.no, false);
            }
            return this.nm.oom();
        } catch (Throwable th) {
            th.getMessage();
            return 100;
        }
    }

    public nn(com.thinkup.expressad.foundation.o0.o0 o0Var, ExecutorService executorService, String str, int i) {
        this.o00 = 1;
        List<com.thinkup.expressad.foundation.o0.o0> list = this.o0;
        if (list != null && o0Var != null) {
            list.add(o0Var);
        }
        this.mn = executorService;
        this.no = str;
        this.o00 = i;
        n(this.o0);
    }

    private int m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var == null) {
            return -1;
        }
        if (o0Var.o0oo() != -1) {
            return o0Var.o0oo();
        }
        return o0(o0Var);
    }

    private static boolean m(o oVar, int i) {
        return o(oVar, i);
    }

    private static boolean m(String str, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var.m0n() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (o0Var.o0n0() != 1 || n(o0Var)) {
            return (o0Var.oo0n() != null && o0Var.oo0n().size() > 0 && o0Var.oo0n().contains(2)) || omo.m(on.o().m(str)) || omo.m(m0.o.o.n(str));
        }
        return true;
    }

    private static boolean m(com.thinkup.expressad.foundation.o0.o0 o0Var, String str) {
        if (o0Var.mm()) {
            return true;
        }
        if ((o0Var.oo0n() == null || o0Var.oo0n().size() <= 0 || !o0Var.oo0n().contains(1)) && !TextUtils.isEmpty(str) && o0Var.o0n0() == 0) {
            on.o().m(str);
            if (on.o().m(str) == null) {
                return false;
            }
        }
        return true;
    }

    public final o m(int i, boolean z) {
        try {
            return o(i, z);
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    private static synchronized String m(o oVar) {
        return n(oVar);
    }

    public final void m() {
        int iMn;
        try {
            CopyOnWriteArrayList<Map<String, o>> copyOnWriteArrayList = this.mo;
            if (copyOnWriteArrayList != null) {
                synchronized (copyOnWriteArrayList) {
                    try {
                        Iterator<Map<String, o>> it = this.mo.iterator();
                        while (it.hasNext()) {
                            Map<String, o> next = it.next();
                            if (next != null) {
                                Iterator<Map.Entry<String, o>> it2 = next.entrySet().iterator();
                                while (it2.hasNext()) {
                                    o value = it2.next().getValue();
                                    if (value != null && (iMn = value.mn()) != 1 && iMn != 5) {
                                        if (com.thinkup.expressad.foundation.m0.nm.m() != 9 && this.nn == 2) {
                                            return;
                                        }
                                        if (iMn == 2 || iMn == 0) {
                                            value.m0();
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static synchronized String n(o oVar) {
        if (oVar == null) {
            return "";
        }
        String strMnm = oVar.nm().mnm();
        try {
            if (oVar.mn() == 5) {
                String strOo = oVar.oo();
                if (!omo.o(strOo)) {
                    if (new File(strOo).length() > 0) {
                        strMnm = strOo;
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return strMnm;
    }

    public final void m(String str) {
        CopyOnWriteArrayList<Map<String, o>> copyOnWriteArrayList;
        try {
            synchronized (this.mo) {
                try {
                    if (!TextUtils.isEmpty(str) && (copyOnWriteArrayList = this.mo) != null && copyOnWriteArrayList.size() > 0) {
                        Iterator<Map<String, o>> it = this.mo.iterator();
                        while (it.hasNext()) {
                            Map<String, o> next = it.next();
                            if (next != null) {
                                for (Map.Entry<String, o> entry : next.entrySet()) {
                                    if (entry != null && TextUtils.equals(entry.getKey(), str)) {
                                        this.mo.remove(next);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void n() {
        CopyOnWriteArrayList<Map<String, o>> copyOnWriteArrayList = this.mo;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    Iterator<Map<String, o>> it = this.mo.iterator();
                    while (it.hasNext()) {
                        Map<String, o> next = it.next();
                        if (next != null) {
                            Iterator<Map.Entry<String, o>> it2 = next.entrySet().iterator();
                            while (it2.hasNext()) {
                                o value = it2.next().getValue();
                                if (value != null && value.mn() == 1) {
                                    value.mm();
                                    this.mo.remove(next);
                                    return;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:368:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x00f5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.expressad.videocommon.m.o o(int r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.videocommon.m.nn.o(int, boolean):com.thinkup.expressad.videocommon.m.o");
    }

    private static boolean n(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var == null) {
            return false;
        }
        try {
            return o0Var.moo() == 2;
        } catch (Throwable th) {
            if (!com.thinkup.expressad.m.o) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private static boolean o(o oVar, int i) {
        long jO00 = oVar.o00();
        long jOm = oVar.om();
        if (TextUtils.isEmpty(oVar.o())) {
            return true;
        }
        if (i == 0) {
            if (oVar.nm() == null || TextUtils.isEmpty(oVar.nm().mnm())) {
                return false;
            }
            o(oVar);
            return true;
        }
        if (jOm <= 0 || jO00 * 100 < jOm * i) {
            return false;
        }
        o(oVar);
        return true;
    }

    private static synchronized void o(o oVar) {
        com.thinkup.expressad.foundation.o0.o0 o0VarNm = oVar != null ? oVar.nm() : null;
        if (o0VarNm == null) {
            return;
        }
        if (o0VarNm.om0() == 94 || o0VarNm.om0() == 287) {
            oVar.o(n(oVar));
        }
    }

    private static boolean o(String str, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        try {
            if (o0Var.oo0n() != null && o0Var.oo0n().size() > 0 && o0Var.oo0n().contains(2)) {
                return true;
            }
            if ((!o0Var.mm() || oom.om(str)) && !omo.o(str)) {
                return m(str, o0Var);
            }
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    private boolean o(com.thinkup.expressad.foundation.o0.o0 o0Var, String str) {
        if (!TextUtils.isEmpty(o0Var.o0m0()) || TextUtils.isEmpty(str)) {
            return true;
        }
        return mm.o().o0(this.no + "_" + o0Var.noo() + "_" + str);
    }

    public final o o(String str) {
        CopyOnWriteArrayList<Map<String, o>> copyOnWriteArrayList = this.mo;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                Iterator<Map<String, o>> it = this.mo.iterator();
                while (it.hasNext()) {
                    Map<String, o> next = it.next();
                    if (next != null && next.containsKey(str)) {
                        return next.get(str);
                    }
                }
            } catch (Throwable unused) {
            }
            return null;
        }
    }

    private static boolean o(CopyOnWriteArrayList<Map<String, o>> copyOnWriteArrayList) {
        try {
            Iterator<Map<String, o>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Map<String, o> next = it.next();
                if (next != null) {
                    Iterator<Map.Entry<String, o>> it2 = next.entrySet().iterator();
                    while (it2.hasNext()) {
                        if (it2.next().getValue().mn() == 1) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            if (!com.thinkup.expressad.m.o) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00b8 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:142:0x000a, B:144:0x0013, B:147:0x0019, B:148:0x001f, B:150:0x0025, B:152:0x002d, B:153:0x0035, B:155:0x003b, B:157:0x0049, B:159:0x004f, B:161:0x0055, B:162:0x0057, B:164:0x006f, B:166:0x0073, B:167:0x007b, B:168:0x007f, B:174:0x0093, B:176:0x0097, B:177:0x00aa, B:179:0x00ae, B:181:0x00b4, B:183:0x00b8, B:185:0x00bc, B:186:0x00cf, B:188:0x00d3, B:200:0x0101, B:202:0x0106, B:204:0x010c, B:206:0x0119, B:208:0x011d, B:211:0x0125, B:212:0x012c, B:214:0x0130, B:216:0x0136, B:218:0x0144, B:226:0x0156, B:228:0x015a, B:230:0x0165, B:233:0x016b, B:234:0x0170, B:240:0x017d, B:239:0x017a, B:189:0x00d8, B:191:0x00dc, B:195:0x00f1, B:196:0x00f7, B:198:0x00fb, B:241:0x0182), top: B:246:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o() {
        /*
            Method dump skipped, instructions count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.videocommon.m.nn.o():void");
    }
}
