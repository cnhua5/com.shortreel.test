package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.k;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.tracker.network.g;
import com.thinkup.expressad.foundation.on.on.o.m;
import com.unity3d.services.core.fid.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class d extends com.mbridge.msdk.mbnative.controller.b {
    private static final String r = "d";
    private static Map<String, Map<Long, Object>> s = new HashMap();
    private static Map<String, Boolean> t = new HashMap();
    private static Map<String, k> u = new HashMap();
    private static Map<String, Integer> v = new HashMap();
    private static Map<String, Integer> w = new HashMap();
    private static d x = null;
    private static int y = -1;
    private static int z = -2;
    private j b;
    private com.mbridge.msdk.click.a c;
    private l d;
    private String e;
    private Map<String, Object> i;
    private List<Integer> j;
    protected List<Integer> k;
    private List<Integer> l;
    private boolean m;
    private boolean n;
    private int o;
    private int p;
    Queue<Integer> f = null;
    Queue<Long> g = null;
    private int h = 0;
    private com.mbridge.msdk.foundation.same.task.b q = new com.mbridge.msdk.foundation.same.task.b(com.mbridge.msdk.foundation.controller.c.m().d());

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
        }
    }

    public class b extends com.mbridge.msdk.mbnative.service.net.b implements com.mbridge.msdk.foundation.same.task.d {
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private Runnable j;
        private com.mbridge.msdk.preload.listenter.a l;
        private List<String> h = null;
        private boolean i = false;
        private boolean k = true;

        public class a implements Runnable {
            final /* synthetic */ CampaignUnit a;

            public a(CampaignUnit campaignUnit) {
                this.a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                boolean z;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z = true;
                } else {
                    z = false;
                }
                if (b.this.j != null) {
                    b bVar = b.this;
                    d.this.a.removeCallbacks(bVar.j);
                }
                if (com.mbridge.msdk.util.b.a()) {
                    d.this.a(this.a);
                }
                if (d.s.containsKey("0_" + b.this.unitId)) {
                    d.s.remove("0_" + b.this.unitId);
                }
                if (b.this.g > 0) {
                    if (this.a.ads.size() > b.this.g) {
                        b bVar2 = b.this;
                        bVar2.d = bVar2.g;
                    } else {
                        b.this.d = this.a.ads.size();
                    }
                } else if (b.this.g == -1) {
                    b.this.d = 0;
                } else if (b.this.g == -3) {
                    b.this.d = this.a.ads.size();
                } else if (b.this.g == -2) {
                    if (this.a.getTemplate() == 3) {
                        if (b.this.f != 0) {
                            b bVar3 = b.this;
                            bVar3.d = bVar3.f;
                        }
                    } else if (b.this.e != 0) {
                        b bVar4 = b.this;
                        bVar4.d = bVar4.e;
                    }
                    if (b.this.d <= 0) {
                        b.this.d = ((Integer) d.v.get(b.this.unitId)).intValue();
                    }
                }
                if (this.a.ads.size() < b.this.d) {
                    b.this.d = this.a.ads.size();
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(m.oo, 42);
                if (TextUtils.isEmpty(b.this.b())) {
                    eVar.a("hb", 0);
                } else {
                    eVar.a("hb", 1);
                }
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, b.this.b(), eVar, this.a.getAds().get(0), b.this.unitId);
                for (int i = 0; i < this.a.ads.size(); i++) {
                    CampaignEx campaignEx = this.a.ads.get(i);
                    campaignEx.setLocalRequestId(cVarA.o());
                    campaignEx.setCampaignUnitId(b.this.unitId);
                    boolean zC = u0.c(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx.getPackageName());
                    d.this.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
                    if (arrayList.size() < b.this.d && campaignEx.getOfferType() != 99) {
                        if (u0.c(campaignEx)) {
                            campaignEx.setRtinsType(zC ? 1 : 2);
                        }
                        if (com.mbridge.msdk.foundation.same.c.b(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx)) {
                            arrayList.add(campaignEx);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList2.add(campaignEx);
                            }
                        } else {
                            u0.a(b.this.unitId, campaignEx, com.mbridge.msdk.foundation.same.a.x);
                        }
                        b.this.a(campaignEx, null, null);
                    }
                    d dVar = d.this;
                    dVar.a(dVar.m, campaignEx);
                }
                b bVar5 = b.this;
                d.this.a(arrayList2, bVar5.unitId);
                com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA = com.mbridge.msdk.mbnative.cache.c.a(this.a.getAds().get(0) != null ? this.a.getAds().get(0).getType() : 1);
                if (bVarA != null) {
                    bVarA.a((com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>>) b.this.unitId, (String) arrayList);
                }
                d.a(b.this.c, b.this.unitId);
                if (Looper.myLooper() != null && z) {
                    Looper.loop();
                }
                if (this.a.getAds().get(0) != null) {
                    com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a.getAds().get(0).getMaitve(), this.a.getAds().get(0).getMaitve_src());
                }
            }
        }

        /* renamed from: com.mbridge.msdk.mbnative.controller.d$b$b */
        public class C0383b extends c.a {
            final /* synthetic */ CampaignEx a;
            final /* synthetic */ Context b;

            public C0383b(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
                this.a = campaignEx;
                this.b = context;
            }

            @Override // com.mbridge.msdk.foundation.same.c.a
            public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
                com.mbridge.msdk.mbnative.report.a.a(str, cVar, this.a, this.b, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
            }
        }

        public class c implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;

            public c(String str, int i) {
                this.a = str;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z = true;
                } else {
                    z = false;
                }
                if (!b.this.i) {
                    if (b.this.j != null) {
                        b bVar = b.this;
                        d.this.a.removeCallbacks(bVar.j);
                    }
                    if (b.this.a() == 1 || b.this.k) {
                        b bVar2 = b.this;
                        d dVar = d.this;
                        String str = this.a;
                        int iA = bVar2.a();
                        b bVar3 = b.this;
                        dVar.a(str, iA, bVar3.unitId, bVar3.placementId, bVar3.l);
                    }
                } else if (b.this.k) {
                    b bVar4 = b.this;
                    d dVar2 = d.this;
                    String str2 = this.a;
                    int iA2 = bVar4.a();
                    b bVar5 = b.this;
                    dVar2.a(str2, iA2, bVar5.unitId, bVar5.placementId, bVar5.l);
                }
                if (this.b == -1) {
                    d.b(b.this.c, b.this.unitId);
                }
                if (Looper.myLooper() == null || !z) {
                    return;
                }
                Looper.loop();
            }
        }

        /* renamed from: com.mbridge.msdk.mbnative.controller.d$b$d */
        public class RunnableC0384d implements Runnable {
            final /* synthetic */ List a;

            public RunnableC0384d(List list) {
                this.a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z = true;
                } else {
                    z = false;
                }
                if (!b.this.i && b.this.j != null) {
                    b bVar = b.this;
                    d.this.a.removeCallbacks(bVar.j);
                }
                List list = this.a;
                if (list != null && list.size() > 0) {
                    Iterator it = this.a.iterator();
                    while (it.hasNext()) {
                        for (CampaignEx campaignEx : ((Frame) it.next()).getCampaigns()) {
                            d dVar = d.this;
                            dVar.a(dVar.m, campaignEx);
                        }
                    }
                    HashMap map = new HashMap();
                    map.put(Long.valueOf(System.currentTimeMillis()), this.a);
                    if (d.s.containsKey("1_" + b.this.unitId)) {
                        d.s.remove("1_" + b.this.unitId);
                    }
                    d.s.put("1_" + b.this.unitId, map);
                }
                if (Looper.myLooper() == null || !z) {
                    return;
                }
                Looper.loop();
            }
        }

        public b(int i) {
            this.c = i;
        }

        public void b(List<String> list) {
            this.h = list;
        }

        public void c(int i) {
            this.e = i;
        }

        public void d(int i) {
            this.d = i;
        }

        public void e(int i) {
            this.f = i;
        }

        public void b(int i) {
            this.g = i;
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.l = aVar;
        }

        public void b(boolean z) {
            this.k = z;
        }

        @Override // com.mbridge.msdk.foundation.same.task.d
        public void a(boolean z) {
            this.i = z;
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(List<g> list, CampaignUnit campaignUnit) {
            d.this.n = true;
            d.this.a(true, this.l, (String) null);
            d.this.a(new Thread(new a(campaignUnit)));
        }

        public void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            try {
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                com.mbridge.msdk.foundation.same.c.a(campaignEx, contextD, cVar, new C0383b(campaignEx, contextD, aVar));
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(int i, String str) {
            d.this.a(new Thread(new c(str, i)));
        }

        public void a(Runnable runnable) {
            this.j = runnable;
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(List<Frame> list) {
            d.this.a(new Thread(new RunnableC0384d(list)));
        }
    }

    public class c implements Runnable {
        private int a;
        private com.mbridge.msdk.foundation.same.task.d b;
        private int c;
        private String d;
        private String e;
        private com.mbridge.msdk.preload.listenter.a f;
        private boolean g = false;

        public c(int i, com.mbridge.msdk.foundation.same.task.d dVar, int i2, String str, String str2) {
            this.a = i;
            this.b = dVar;
            this.c = i2;
            this.d = str;
            this.e = str2;
        }

        public void a(boolean z) {
            this.g = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.a(true);
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                d.this.a("REQUEST_TIMEOUT", this.c, this.d, this.e, this.f);
            } else {
                d.this.n = true;
                if (this.g || this.c == 1) {
                    d.this.a("REQUEST_TIMEOUT", this.c, this.d, this.e, this.f);
                }
            }
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.f = aVar;
        }

        public void a(String str) {
            this.d = str;
        }
    }

    public d() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.a = new a();
    }

    public static Map<String, Integer> c() {
        return v;
    }

    public static Map<String, Integer> d() {
        return w;
    }

    public static Map<String, k> e() {
        return u;
    }

    public static Map<String, Map<Long, Object>> f() {
        return s;
    }

    public static Map<String, Boolean> g() {
        return t;
    }

    public static void b(int i, String str) {
        if (u.containsKey(str)) {
            k kVar = u.get(str);
            if (i == 1) {
                kVar.a(0);
            } else if (i == 2) {
                kVar.b(0);
            }
            u.put(str, kVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:270:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x02d5 A[Catch: Exception -> 0x0072, TryCatch #5 {Exception -> 0x0072, blocks: (B:192:0x0021, B:195:0x002e, B:197:0x0056, B:202:0x0075, B:205:0x007d, B:207:0x0083, B:208:0x008f, B:210:0x0093, B:212:0x00a6, B:214:0x00ac, B:215:0x00b8, B:217:0x00be, B:218:0x00c6, B:220:0x00ce, B:222:0x00dc, B:224:0x010a, B:226:0x0110, B:228:0x0124, B:229:0x012c, B:231:0x013d, B:235:0x0146, B:246:0x0177, B:248:0x0189, B:250:0x018f, B:252:0x0198, B:254:0x01ae, B:256:0x01b4, B:258:0x01bc, B:259:0x01ca, B:261:0x01d9, B:262:0x01df, B:264:0x01e7, B:266:0x01ef, B:271:0x0203, B:273:0x021f, B:275:0x0225, B:276:0x0232, B:278:0x0238, B:279:0x0244, B:281:0x0248, B:283:0x024e, B:284:0x025b, B:286:0x0261, B:287:0x0278, B:309:0x02c7, B:311:0x02d5, B:313:0x02df, B:336:0x039f, B:339:0x03aa, B:245:0x0170, B:211:0x00a3, B:236:0x0150, B:238:0x0156, B:240:0x0165, B:241:0x0167, B:243:0x016d, B:314:0x02ea, B:316:0x0300, B:318:0x031b, B:320:0x0323, B:322:0x0329, B:323:0x032b, B:325:0x0331, B:326:0x0337, B:328:0x033d, B:330:0x034d, B:331:0x0350, B:332:0x0353, B:334:0x0359), top: B:357:0x0021, inners: #1, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0300 A[Catch: all -> 0x039f, TryCatch #6 {all -> 0x039f, blocks: (B:314:0x02ea, B:316:0x0300, B:318:0x031b, B:320:0x0323, B:322:0x0329, B:323:0x032b, B:325:0x0331, B:326:0x0337, B:328:0x033d, B:330:0x034d, B:331:0x0350, B:332:0x0353, B:334:0x0359), top: B:358:0x02ea, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:371:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.util.Map<java.lang.String, java.lang.Object> r21, int r22) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(java.util.Map, int):void");
    }

    private int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i);
                    if (2 == jSONObject.optInt("id", 0)) {
                        return jSONObject.optInt("ad_num");
                    }
                }
            }
            return 0;
        } catch (Exception e) {
            p0.b(r, com.mbridge.msdk.mbnative.common.a.a(e));
            return 0;
        }
    }

    public List<Campaign> a(String str, int i) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA;
        l lVarE = h.b().e("", str);
        this.d = lVarE;
        if (lVarE == null) {
            this.d = l.i(str);
        }
        List<Integer> listB = this.d.b();
        this.j = listB;
        if (listB == null || listB.size() <= 0 || !this.j.contains(1) || (bVarA = com.mbridge.msdk.mbnative.cache.c.a(1)) == null) {
            return null;
        }
        return bVarA.a((com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>>) str, i);
    }

    public void a(int i, l lVar, String str, String str2, com.mbridge.msdk.preload.listenter.a aVar) {
        Queue<Integer> queue = this.f;
        if (queue == null || queue.size() <= 0) {
            return;
        }
        try {
            int iIntValue = this.f.poll().intValue();
            long jLongValue = MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.g;
            if (queue2 != null && queue2.size() > 0) {
                jLongValue = this.g.poll().longValue();
            }
            p0.c(r, "preload start queue adsource = " + iIntValue);
            a(iIntValue, jLongValue, str, str2, this.i, i, lVar, aVar);
        } catch (Throwable unused) {
            p0.b(r, "queue poll exception");
        }
    }

    public void a(int i, long j, String str, String str2, Map<String, Object> map, int i2, l lVar, com.mbridge.msdk.preload.listenter.a aVar) throws JSONException {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA;
        List<Campaign> listA;
        if (i != 1 && (bVarA = com.mbridge.msdk.mbnative.cache.c.a(i)) != null && (listA = bVarA.a((com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>>) str, this.p)) != null && listA.size() > 0) {
            a(true, aVar, (String) null);
            return;
        }
        if (i == 1) {
            a(i, j, i2, lVar, str, str2, true, aVar);
        } else if (i != 2) {
            a(i, j, i2, lVar, str, str2, aVar, false);
        } else {
            a(2, j, i2, lVar, str, str2, aVar, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:308:0x0296 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:192:0x0016, B:195:0x005f, B:197:0x0065, B:199:0x006d, B:201:0x0075, B:203:0x007d, B:205:0x0087, B:208:0x0095, B:210:0x009f, B:211:0x00a9, B:213:0x00b3, B:215:0x00bd, B:217:0x00c3, B:218:0x00cc, B:220:0x00e5, B:221:0x00ec, B:223:0x00f2, B:224:0x00f7, B:226:0x011e, B:227:0x0123, B:234:0x013f, B:237:0x0147, B:239:0x014f, B:241:0x0155, B:243:0x015a, B:245:0x015e, B:250:0x016b, B:252:0x0173, B:254:0x0179, B:259:0x0185, B:260:0x0197, B:262:0x019b, B:264:0x01b6, B:266:0x01be, B:268:0x01cd, B:269:0x01e5, B:273:0x01f6, B:275:0x01fc, B:277:0x0210, B:279:0x0216, B:284:0x021f, B:286:0x0225, B:291:0x0235, B:298:0x0257, B:306:0x026d, B:308:0x0296, B:309:0x029d, B:311:0x02a5, B:313:0x02b7, B:314:0x02c0, B:316:0x02cb, B:322:0x02db, B:326:0x02eb, B:331:0x02f8, B:335:0x0324, B:337:0x035f, B:338:0x0364, B:340:0x036c, B:342:0x0376, B:343:0x0396, B:345:0x039e, B:347:0x03a8, B:348:0x03c8, B:352:0x03fc, B:354:0x0428, B:358:0x045c, B:357:0x0445, B:351:0x03f9, B:334:0x0310, B:323:0x02e0, B:324:0x02e5, B:297:0x024a, B:300:0x025e, B:359:0x0462), top: B:367:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x02a5 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:192:0x0016, B:195:0x005f, B:197:0x0065, B:199:0x006d, B:201:0x0075, B:203:0x007d, B:205:0x0087, B:208:0x0095, B:210:0x009f, B:211:0x00a9, B:213:0x00b3, B:215:0x00bd, B:217:0x00c3, B:218:0x00cc, B:220:0x00e5, B:221:0x00ec, B:223:0x00f2, B:224:0x00f7, B:226:0x011e, B:227:0x0123, B:234:0x013f, B:237:0x0147, B:239:0x014f, B:241:0x0155, B:243:0x015a, B:245:0x015e, B:250:0x016b, B:252:0x0173, B:254:0x0179, B:259:0x0185, B:260:0x0197, B:262:0x019b, B:264:0x01b6, B:266:0x01be, B:268:0x01cd, B:269:0x01e5, B:273:0x01f6, B:275:0x01fc, B:277:0x0210, B:279:0x0216, B:284:0x021f, B:286:0x0225, B:291:0x0235, B:298:0x0257, B:306:0x026d, B:308:0x0296, B:309:0x029d, B:311:0x02a5, B:313:0x02b7, B:314:0x02c0, B:316:0x02cb, B:322:0x02db, B:326:0x02eb, B:331:0x02f8, B:335:0x0324, B:337:0x035f, B:338:0x0364, B:340:0x036c, B:342:0x0376, B:343:0x0396, B:345:0x039e, B:347:0x03a8, B:348:0x03c8, B:352:0x03fc, B:354:0x0428, B:358:0x045c, B:357:0x0445, B:351:0x03f9, B:334:0x0310, B:323:0x02e0, B:324:0x02e5, B:297:0x024a, B:300:0x025e, B:359:0x0462), top: B:367:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x02cb A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:192:0x0016, B:195:0x005f, B:197:0x0065, B:199:0x006d, B:201:0x0075, B:203:0x007d, B:205:0x0087, B:208:0x0095, B:210:0x009f, B:211:0x00a9, B:213:0x00b3, B:215:0x00bd, B:217:0x00c3, B:218:0x00cc, B:220:0x00e5, B:221:0x00ec, B:223:0x00f2, B:224:0x00f7, B:226:0x011e, B:227:0x0123, B:234:0x013f, B:237:0x0147, B:239:0x014f, B:241:0x0155, B:243:0x015a, B:245:0x015e, B:250:0x016b, B:252:0x0173, B:254:0x0179, B:259:0x0185, B:260:0x0197, B:262:0x019b, B:264:0x01b6, B:266:0x01be, B:268:0x01cd, B:269:0x01e5, B:273:0x01f6, B:275:0x01fc, B:277:0x0210, B:279:0x0216, B:284:0x021f, B:286:0x0225, B:291:0x0235, B:298:0x0257, B:306:0x026d, B:308:0x0296, B:309:0x029d, B:311:0x02a5, B:313:0x02b7, B:314:0x02c0, B:316:0x02cb, B:322:0x02db, B:326:0x02eb, B:331:0x02f8, B:335:0x0324, B:337:0x035f, B:338:0x0364, B:340:0x036c, B:342:0x0376, B:343:0x0396, B:345:0x039e, B:347:0x03a8, B:348:0x03c8, B:352:0x03fc, B:354:0x0428, B:358:0x045c, B:357:0x0445, B:351:0x03f9, B:334:0x0310, B:323:0x02e0, B:324:0x02e5, B:297:0x024a, B:300:0x025e, B:359:0x0462), top: B:367:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0310 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:192:0x0016, B:195:0x005f, B:197:0x0065, B:199:0x006d, B:201:0x0075, B:203:0x007d, B:205:0x0087, B:208:0x0095, B:210:0x009f, B:211:0x00a9, B:213:0x00b3, B:215:0x00bd, B:217:0x00c3, B:218:0x00cc, B:220:0x00e5, B:221:0x00ec, B:223:0x00f2, B:224:0x00f7, B:226:0x011e, B:227:0x0123, B:234:0x013f, B:237:0x0147, B:239:0x014f, B:241:0x0155, B:243:0x015a, B:245:0x015e, B:250:0x016b, B:252:0x0173, B:254:0x0179, B:259:0x0185, B:260:0x0197, B:262:0x019b, B:264:0x01b6, B:266:0x01be, B:268:0x01cd, B:269:0x01e5, B:273:0x01f6, B:275:0x01fc, B:277:0x0210, B:279:0x0216, B:284:0x021f, B:286:0x0225, B:291:0x0235, B:298:0x0257, B:306:0x026d, B:308:0x0296, B:309:0x029d, B:311:0x02a5, B:313:0x02b7, B:314:0x02c0, B:316:0x02cb, B:322:0x02db, B:326:0x02eb, B:331:0x02f8, B:335:0x0324, B:337:0x035f, B:338:0x0364, B:340:0x036c, B:342:0x0376, B:343:0x0396, B:345:0x039e, B:347:0x03a8, B:348:0x03c8, B:352:0x03fc, B:354:0x0428, B:358:0x045c, B:357:0x0445, B:351:0x03f9, B:334:0x0310, B:323:0x02e0, B:324:0x02e5, B:297:0x024a, B:300:0x025e, B:359:0x0462), top: B:367:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:337:0x035f A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:192:0x0016, B:195:0x005f, B:197:0x0065, B:199:0x006d, B:201:0x0075, B:203:0x007d, B:205:0x0087, B:208:0x0095, B:210:0x009f, B:211:0x00a9, B:213:0x00b3, B:215:0x00bd, B:217:0x00c3, B:218:0x00cc, B:220:0x00e5, B:221:0x00ec, B:223:0x00f2, B:224:0x00f7, B:226:0x011e, B:227:0x0123, B:234:0x013f, B:237:0x0147, B:239:0x014f, B:241:0x0155, B:243:0x015a, B:245:0x015e, B:250:0x016b, B:252:0x0173, B:254:0x0179, B:259:0x0185, B:260:0x0197, B:262:0x019b, B:264:0x01b6, B:266:0x01be, B:268:0x01cd, B:269:0x01e5, B:273:0x01f6, B:275:0x01fc, B:277:0x0210, B:279:0x0216, B:284:0x021f, B:286:0x0225, B:291:0x0235, B:298:0x0257, B:306:0x026d, B:308:0x0296, B:309:0x029d, B:311:0x02a5, B:313:0x02b7, B:314:0x02c0, B:316:0x02cb, B:322:0x02db, B:326:0x02eb, B:331:0x02f8, B:335:0x0324, B:337:0x035f, B:338:0x0364, B:340:0x036c, B:342:0x0376, B:343:0x0396, B:345:0x039e, B:347:0x03a8, B:348:0x03c8, B:352:0x03fc, B:354:0x0428, B:358:0x045c, B:357:0x0445, B:351:0x03f9, B:334:0x0310, B:323:0x02e0, B:324:0x02e5, B:297:0x024a, B:300:0x025e, B:359:0x0462), top: B:367:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x036c A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:192:0x0016, B:195:0x005f, B:197:0x0065, B:199:0x006d, B:201:0x0075, B:203:0x007d, B:205:0x0087, B:208:0x0095, B:210:0x009f, B:211:0x00a9, B:213:0x00b3, B:215:0x00bd, B:217:0x00c3, B:218:0x00cc, B:220:0x00e5, B:221:0x00ec, B:223:0x00f2, B:224:0x00f7, B:226:0x011e, B:227:0x0123, B:234:0x013f, B:237:0x0147, B:239:0x014f, B:241:0x0155, B:243:0x015a, B:245:0x015e, B:250:0x016b, B:252:0x0173, B:254:0x0179, B:259:0x0185, B:260:0x0197, B:262:0x019b, B:264:0x01b6, B:266:0x01be, B:268:0x01cd, B:269:0x01e5, B:273:0x01f6, B:275:0x01fc, B:277:0x0210, B:279:0x0216, B:284:0x021f, B:286:0x0225, B:291:0x0235, B:298:0x0257, B:306:0x026d, B:308:0x0296, B:309:0x029d, B:311:0x02a5, B:313:0x02b7, B:314:0x02c0, B:316:0x02cb, B:322:0x02db, B:326:0x02eb, B:331:0x02f8, B:335:0x0324, B:337:0x035f, B:338:0x0364, B:340:0x036c, B:342:0x0376, B:343:0x0396, B:345:0x039e, B:347:0x03a8, B:348:0x03c8, B:352:0x03fc, B:354:0x0428, B:358:0x045c, B:357:0x0445, B:351:0x03f9, B:334:0x0310, B:323:0x02e0, B:324:0x02e5, B:297:0x024a, B:300:0x025e, B:359:0x0462), top: B:367:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x039e A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:192:0x0016, B:195:0x005f, B:197:0x0065, B:199:0x006d, B:201:0x0075, B:203:0x007d, B:205:0x0087, B:208:0x0095, B:210:0x009f, B:211:0x00a9, B:213:0x00b3, B:215:0x00bd, B:217:0x00c3, B:218:0x00cc, B:220:0x00e5, B:221:0x00ec, B:223:0x00f2, B:224:0x00f7, B:226:0x011e, B:227:0x0123, B:234:0x013f, B:237:0x0147, B:239:0x014f, B:241:0x0155, B:243:0x015a, B:245:0x015e, B:250:0x016b, B:252:0x0173, B:254:0x0179, B:259:0x0185, B:260:0x0197, B:262:0x019b, B:264:0x01b6, B:266:0x01be, B:268:0x01cd, B:269:0x01e5, B:273:0x01f6, B:275:0x01fc, B:277:0x0210, B:279:0x0216, B:284:0x021f, B:286:0x0225, B:291:0x0235, B:298:0x0257, B:306:0x026d, B:308:0x0296, B:309:0x029d, B:311:0x02a5, B:313:0x02b7, B:314:0x02c0, B:316:0x02cb, B:322:0x02db, B:326:0x02eb, B:331:0x02f8, B:335:0x0324, B:337:0x035f, B:338:0x0364, B:340:0x036c, B:342:0x0376, B:343:0x0396, B:345:0x039e, B:347:0x03a8, B:348:0x03c8, B:352:0x03fc, B:354:0x0428, B:358:0x045c, B:357:0x0445, B:351:0x03f9, B:334:0x0310, B:323:0x02e0, B:324:0x02e5, B:297:0x024a, B:300:0x025e, B:359:0x0462), top: B:367:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x03f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x03f9 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:192:0x0016, B:195:0x005f, B:197:0x0065, B:199:0x006d, B:201:0x0075, B:203:0x007d, B:205:0x0087, B:208:0x0095, B:210:0x009f, B:211:0x00a9, B:213:0x00b3, B:215:0x00bd, B:217:0x00c3, B:218:0x00cc, B:220:0x00e5, B:221:0x00ec, B:223:0x00f2, B:224:0x00f7, B:226:0x011e, B:227:0x0123, B:234:0x013f, B:237:0x0147, B:239:0x014f, B:241:0x0155, B:243:0x015a, B:245:0x015e, B:250:0x016b, B:252:0x0173, B:254:0x0179, B:259:0x0185, B:260:0x0197, B:262:0x019b, B:264:0x01b6, B:266:0x01be, B:268:0x01cd, B:269:0x01e5, B:273:0x01f6, B:275:0x01fc, B:277:0x0210, B:279:0x0216, B:284:0x021f, B:286:0x0225, B:291:0x0235, B:298:0x0257, B:306:0x026d, B:308:0x0296, B:309:0x029d, B:311:0x02a5, B:313:0x02b7, B:314:0x02c0, B:316:0x02cb, B:322:0x02db, B:326:0x02eb, B:331:0x02f8, B:335:0x0324, B:337:0x035f, B:338:0x0364, B:340:0x036c, B:342:0x0376, B:343:0x0396, B:345:0x039e, B:347:0x03a8, B:348:0x03c8, B:352:0x03fc, B:354:0x0428, B:358:0x045c, B:357:0x0445, B:351:0x03f9, B:334:0x0310, B:323:0x02e0, B:324:0x02e5, B:297:0x024a, B:300:0x025e, B:359:0x0462), top: B:367:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0428 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:192:0x0016, B:195:0x005f, B:197:0x0065, B:199:0x006d, B:201:0x0075, B:203:0x007d, B:205:0x0087, B:208:0x0095, B:210:0x009f, B:211:0x00a9, B:213:0x00b3, B:215:0x00bd, B:217:0x00c3, B:218:0x00cc, B:220:0x00e5, B:221:0x00ec, B:223:0x00f2, B:224:0x00f7, B:226:0x011e, B:227:0x0123, B:234:0x013f, B:237:0x0147, B:239:0x014f, B:241:0x0155, B:243:0x015a, B:245:0x015e, B:250:0x016b, B:252:0x0173, B:254:0x0179, B:259:0x0185, B:260:0x0197, B:262:0x019b, B:264:0x01b6, B:266:0x01be, B:268:0x01cd, B:269:0x01e5, B:273:0x01f6, B:275:0x01fc, B:277:0x0210, B:279:0x0216, B:284:0x021f, B:286:0x0225, B:291:0x0235, B:298:0x0257, B:306:0x026d, B:308:0x0296, B:309:0x029d, B:311:0x02a5, B:313:0x02b7, B:314:0x02c0, B:316:0x02cb, B:322:0x02db, B:326:0x02eb, B:331:0x02f8, B:335:0x0324, B:337:0x035f, B:338:0x0364, B:340:0x036c, B:342:0x0376, B:343:0x0396, B:345:0x039e, B:347:0x03a8, B:348:0x03c8, B:352:0x03fc, B:354:0x0428, B:358:0x045c, B:357:0x0445, B:351:0x03f9, B:334:0x0310, B:323:0x02e0, B:324:0x02e5, B:297:0x024a, B:300:0x025e, B:359:0x0462), top: B:367:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x043c  */
    @Override // com.mbridge.msdk.mbnative.controller.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r26, long r27, int r29, com.mbridge.msdk.setting.l r30, java.lang.String r31, java.lang.String r32, com.mbridge.msdk.preload.listenter.a r33, boolean r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1148
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(int, long, int, com.mbridge.msdk.setting.l, java.lang.String, java.lang.String, com.mbridge.msdk.preload.listenter.a, boolean):void");
    }

    public static void a(int i, String str) {
        k kVar;
        if (u.containsKey(str)) {
            kVar = u.get(str);
        } else {
            kVar = new k();
        }
        int iIntValue = v.get(str).intValue();
        int iIntValue2 = d().containsKey(str) ? d().get(str).intValue() : 1;
        if (i == 1) {
            int iA = iIntValue + kVar.a();
            kVar.a(iA <= iIntValue2 ? iA : 0);
        } else if (i == 2) {
            int iB = iIntValue + kVar.b();
            kVar.b(iB <= iIntValue2 ? iB : 0);
        }
        u.put(str, kVar);
    }

    public void a(String str, int i, String str2, String str3, com.mbridge.msdk.preload.listenter.a aVar) {
        Log.e(r, str);
        try {
            Queue<Integer> queue = this.f;
            if (queue == null || queue.size() > 0) {
                if (this.f != null) {
                    a(i, this.d, str2, str3, aVar);
                    return;
                }
            }
            a(false, aVar, str);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public void a(String str, String str2, String str3) {
        if (this.b == null) {
            this.b = new j();
        }
        this.b.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, str2, str3);
    }

    public void a(boolean z2, com.mbridge.msdk.preload.listenter.a aVar, String str) {
        if (z2) {
            if (aVar == null || aVar.a()) {
                return;
            }
            aVar.a(true);
            aVar.onPreloadSucceed();
            return;
        }
        if (aVar == null || aVar.a()) {
            return;
        }
        aVar.a(true);
        aVar.onPreloadFaild(str);
    }

    public void a(boolean z2, Campaign campaign) {
        if (campaign == null) {
            return;
        }
        if (z2 && campaign.getIconDrawable() == null) {
            campaign.loadIconUrlAsyncWithBlock(null);
        }
        if (z2 && campaign.getBigDrawable() == null) {
            campaign.loadImageUrlAsyncWithBlock(null);
        }
    }

    public void a(Thread thread) {
        if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD) {
            thread.run();
        } else {
            thread.start();
        }
    }

    public void a(List<CampaignEx> list, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    try {
                        int i = MBMediaView.p0;
                        Object objInvoke = com.mbridge.msdk.videocommon.download.b.class.getMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                        if (objInvoke != null) {
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, com.mbridge.msdk.videocommon.listener.a.class).invoke(objInvoke, com.mbridge.msdk.foundation.controller.c.m().d(), str, new CopyOnWriteArrayList(list), 1, null);
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("load", String.class).invoke(objInvoke, str);
                        }
                    } catch (Exception unused) {
                        p0.b(r, "please import the videocommon aar");
                    }
                }
            } catch (Exception e) {
                p0.b(r, com.mbridge.msdk.mbnative.common.a.a(e));
            }
        }
    }
}
