package com.thinkup.core.common.on;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o0nm {
    static final String m0 = "bidResps";
    static final String mm = "price";
    static final String mn = "networkFirmId";
    static final String mo = "adSourceId";
    static final String n0 = "demandType";
    static final String nm = "deal_type";
    static final String nn = "deal_id";
    static final String no = "tp_bid_id";
    static final String o00 = "deal_pri";
    static final String om = "reqDatetime";
    static final String on = "fillOffers";
    static final String oo = "reqId";
    long m;
    String o;
    List<o> n = new ArrayList(3);
    List<o> o0 = new ArrayList(3);

    public static class o {
        public String m;
        public String m0;
        public on0 mm;
        public int mo;
        public int n;
        public int o;
        public double o0;
        public int om;
        public String on;
        public String oo;

        public o() {
        }

        public final synchronized JSONObject o() {
            JSONObject jSONObject;
            jSONObject = new JSONObject();
            try {
                jSONObject.put(o0nm.mo, this.m);
                jSONObject.put("price", this.o0);
                jSONObject.put(o0nm.mn, this.n);
                jSONObject.put(o0nm.n0, this.o);
                jSONObject.put(o0nm.no, this.oo);
                if (!TextUtils.isEmpty(this.on)) {
                    jSONObject.put(o0nm.nm, this.on);
                    jSONObject.put(o0nm.o00, this.mo);
                }
                if (!TextUtils.isEmpty(this.m0)) {
                    jSONObject.put(o0nm.nn, this.m0);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return jSONObject;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public o(com.thinkup.core.common.on.o0mm r6, com.thinkup.core.common.on.on0 r7) {
            /*
                r5 = this;
                r5.<init>()
                java.lang.String r0 = r6.onn()
                r5.m = r0
                if (r7 == 0) goto L12
                double r0 = r7.getPrice()
                r5.o0 = r0
                goto L18
            L12:
                double r0 = r6.m0n()
                r5.o0 = r0
            L18:
                int r0 = r6.n0()
                r5.n = r0
                int r0 = r6.oom()
                r1 = 1
                r2 = 2
                if (r0 == 0) goto L41
                if (r0 == r1) goto L3e
                r3 = 3
                if (r0 == r2) goto L3b
                r4 = 4
                if (r0 == r3) goto L38
                if (r0 == r4) goto L3e
                r3 = 7
                if (r0 == r3) goto L3e
                r3 = 8
                if (r0 == r3) goto L41
                goto L43
            L38:
                r5.o = r4
                goto L43
            L3b:
                r5.o = r3
                goto L43
            L3e:
                r5.o = r2
                goto L43
            L41:
                r5.o = r1
            L43:
                r0 = 35
                int r6 = r6.n0()
                if (r0 != r6) goto L4d
                r5.o = r2
            L4d:
                java.lang.String r6 = ""
                if (r7 == 0) goto L54
                java.lang.String r0 = r7.on
                goto L55
            L54:
                r0 = r6
            L55:
                r5.oo = r0
                r5.mm = r7
                if (r7 == 0) goto L60
                java.lang.String r0 = r7.ooo()
                goto L61
            L60:
                r0 = r6
            L61:
                r5.on = r0
                r0 = 0
                if (r7 == 0) goto L6b
                int r1 = r7.oo0()
                goto L6c
            L6b:
                r1 = r0
            L6c:
                r5.om = r1
                if (r7 == 0) goto L74
                java.lang.String r6 = r7.oom()
            L74:
                r5.m0 = r6
                if (r7 == 0) goto L7c
                int r0 = r7.oon()
            L7c:
                r5.mo = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.o0nm.o.<init>(com.thinkup.core.common.on.o0mm, com.thinkup.core.common.on.on0):void");
        }
    }

    private synchronized long n() {
        return this.m;
    }

    private synchronized JSONArray o0() {
        return n(this.n);
    }

    private synchronized JSONArray oo() {
        return n(this.o0);
    }

    public final synchronized void m(String str) {
        this.o = str;
    }

    public final synchronized JSONObject o() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put(oo, this.o);
            jSONObject.put(om, this.m);
            jSONObject.put(on, o0());
            jSONObject.put(m0, oo());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    private synchronized List<o> n(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    o oVar = new o();
                    JSONObject jSONObject = new JSONObject(jSONArray.optString(i));
                    oVar.m = jSONObject.getString(mo);
                    oVar.o0 = jSONObject.getDouble("price");
                    oVar.n = jSONObject.getInt(mn);
                    oVar.o = jSONObject.getInt(n0);
                    if (jSONObject.has(no)) {
                        oVar.oo = jSONObject.getString(no);
                    }
                    oVar.on = jSONObject.optString(nm);
                    oVar.m0 = jSONObject.optString(nn);
                    oVar.mo = jSONObject.optInt(o00);
                    arrayList.add(oVar);
                }
                Collections.sort(arrayList, new Comparator<o>() { // from class: com.thinkup.core.common.on.o0nm.1
                    private static int o(o oVar2, o oVar3) {
                        return com.thinkup.core.common.ooo.n0.o(oVar2, oVar3);
                    }

                    @Override // java.util.Comparator
                    public final /* synthetic */ int compare(o oVar2, o oVar3) {
                        return com.thinkup.core.common.ooo.n0.o(oVar2, oVar3);
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    private synchronized void m(List<o> list) {
        this.o0 = list;
    }

    public final synchronized String m() {
        return this.o;
    }

    public final synchronized void m(o oVar) {
        o(this.o0, oVar);
    }

    public static o0nm o(String str) {
        o0nm o0nmVar = new o0nm();
        try {
            JSONObject jSONObject = new JSONObject(str);
            o0nmVar.m(jSONObject.getString(oo));
            o0nmVar.o(jSONObject.getLong(om));
            o0nmVar.o(o0nmVar.n(jSONObject.getString(on)));
            o0nmVar.m(o0nmVar.n(jSONObject.getString(m0)));
            return o0nmVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return o0nmVar;
        }
    }

    public final synchronized void o(long j) {
        this.m = j;
    }

    private synchronized void o(List<o> list) {
        this.n = list;
    }

    public final synchronized void o(o oVar) {
        o(this.n, oVar);
    }

    private synchronized void o(List<o> list, o oVar) {
        if (oVar != null) {
            if (list.size() == 0) {
                list.add(oVar);
                return;
            }
            int i = 0;
            while (true) {
                if (i >= list.size()) {
                    i = -1;
                    break;
                } else if (com.thinkup.core.common.ooo.n0.o(oVar, list.get(i)) < 0) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                list.add(i, oVar);
                return;
            }
            list.add(oVar);
        }
    }

    private synchronized JSONArray n(List<o> list) {
        JSONArray jSONArray;
        jSONArray = new JSONArray();
        if (list != null) {
            Iterator<o> it = list.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(it.next().o());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return jSONArray;
    }
}
