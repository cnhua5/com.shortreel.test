package com.thinkup.core.m;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUBidRequestInfo;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.on.mm0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.on.om0;
import com.thinkup.core.common.ooo.on0;
import com.thinkup.core.common.ooo.onn;
import com.thinkup.core.m.om;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class m extends com.thinkup.core.m.o {
    public static final double oo = 10000.0d;
    List<o0mm> m0;
    String mm;
    String mn;
    List<o0mm> mo;
    String n0;
    long nm;
    long nn;
    com.thinkup.core.m.m.m no;
    protected AtomicBoolean o00;
    ConcurrentHashMap<String, o0mm> o0m;
    ConcurrentHashMap<String, o0mm> o0n;
    protected AtomicBoolean o0o;
    final String om;
    protected final List<JSONObject> on;
    ConcurrentHashMap<String, o0mm> oo0;
    com.thinkup.core.common.o0n.m oom;
    ConcurrentHashMap<String, o0mm> ooo;

    public static class o {
        long m;
        long n = 0;
        long o;

        public o(long j, long j2) {
            this.o = j;
            this.m = j2;
        }

        private long m() {
            return this.m;
        }

        private long n() {
            return this.n;
        }

        private long o() {
            return this.o;
        }

        private void o(long j) {
            this.n = j;
        }
    }

    public m(o0om o0omVar) {
        super(o0omVar);
        this.om = getClass().getSimpleName() + ":";
        this.on = new ArrayList();
        this.m0 = new ArrayList();
        this.mo = new ArrayList();
        this.o00 = new AtomicBoolean(false);
        this.o0o = new AtomicBoolean(false);
        this.o0m = new ConcurrentHashMap<>();
        this.o0n = new ConcurrentHashMap<>();
        this.oo0 = new ConcurrentHashMap<>();
        this.ooo = new ConcurrentHashMap<>();
        this.oom = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.core.m.m.1
            @Override // java.lang.Runnable
            public final void run() {
                com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.m.m.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.this.on();
                    }
                });
            }
        };
        List<o0mm> list = o0omVar.mm;
        if (list != null && list.size() > 0) {
            for (o0mm o0mmVar : o0omVar.mm) {
                if (o0mmVar != null) {
                    this.o0m.put(o0mmVar.onn(), o0mmVar);
                    this.oo0.put(o0mmVar.onn(), o0mmVar);
                }
            }
        }
        List<o0mm> list2 = o0omVar.mn;
        if (list2 != null && list2.size() > 0) {
            for (o0mm o0mmVar2 : o0omVar.mn) {
                this.o0n.put(o0mmVar2.onn(), o0mmVar2);
                this.ooo.put(o0mmVar2.onn(), o0mmVar2);
            }
        }
        JSONObject jSONObject = o0omVar.o0m;
        if (jSONObject != null) {
            this.on.add(jSONObject);
        }
        this.mm = o0omVar.o0;
        this.mn = o0omVar.oo;
        this.n0 = oo();
    }

    private void m(long j) {
        com.thinkup.core.common.o0n.o0.o().o(this.oom, j, false);
    }

    private boolean m0() {
        return this.o00.get() && !this.o0o.get();
    }

    private void mm() {
        com.thinkup.core.m.m.m mVar;
        if ((this.mo.size() > 0 || this.m0.size() > 0) && (mVar = this.no) != null) {
            mVar.o(this.mo, this.m0);
        }
        this.mo.clear();
        this.m0.clear();
    }

    private synchronized void mn() {
        if (no()) {
            this.n.set(true);
        }
    }

    private synchronized void mo() throws Throwable {
        try {
            try {
                if (!this.n.get()) {
                    this.n.set(true);
                    om();
                    this.oo0.clear();
                    o(0L, -3, TUBidRequestInfo.BIDDING_REQUEST_TIMEOUT_TYPE, this.o0m);
                    o(0L, -3, TUBidRequestInfo.BIDDING_REQUEST_TIMEOUT_TYPE, this.o0n);
                    n0();
                    mn();
                    mm();
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    private void n0() throws JSONException {
        if (TUSDK.isNetworkLogDebug()) {
            if (this.mo.size() > 0 || this.m0.size() > 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("PlacementId", this.o.oo);
                    if (this.o.o0n.nn0()) {
                        jSONObject.put("isAdxNetworkMode", true);
                    }
                    jSONObject.put("S2S HeadBidding Success List", com.thinkup.core.m.o.o(this.mo));
                    jSONObject.put("S2S HeadBidding Fail List", com.thinkup.core.m.o.o(this.m0));
                } catch (Exception unused) {
                }
                on0.o(on0.o, jSONObject.toString(), false);
            }
        }
    }

    private boolean no() {
        return this.o0m.size() == 0 && this.o0n.size() == 0 && this.oo0.size() == 0;
    }

    private void om() {
        com.thinkup.core.common.o0n.o0.o().m(this.oom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void on() {
        if (this.n.get()) {
            return;
        }
        this.o00.set(true);
        if (this.on.size() > 0) {
            o(new o(SystemClock.elapsedRealtime(), System.currentTimeMillis()));
        }
    }

    public final synchronized void n() {
        if (o0()) {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.m.m.4
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (m.this) {
                        try {
                            if (m.this.o0()) {
                                m.this.o(new o(SystemClock.elapsedRealtime(), System.currentTimeMillis()));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }

    public abstract void o(List<JSONObject> list, o0o o0oVar);

    public final boolean o0() {
        return !this.o0o.get() && this.on.size() > 0;
    }

    public abstract String oo();

    private static List<com.thinkup.core.common.on.on0> m(Object obj) {
        ArrayList arrayList = new ArrayList();
        if (obj instanceof JSONObject) {
            JSONArray jSONArrayOptJSONArray = ((JSONObject) obj).optJSONArray("data");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(com.thinkup.core.common.on.on0.o(jSONArrayOptJSONArray.optJSONObject(i)));
            }
        }
        return arrayList;
    }

    @Override // com.thinkup.core.m.o
    public final void o(boolean z) {
        this.m = z;
    }

    @Override // com.thinkup.core.m.o
    public final void o(com.thinkup.core.m.m.m mVar) throws JSONException {
        List<o0mm> list;
        this.nm = SystemClock.elapsedRealtime();
        this.nn = System.currentTimeMillis();
        this.no = mVar;
        if (TUSDK.isNetworkLogDebug()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("PlacementId", this.o.oo);
                if (this.o.o0n.nn0()) {
                    jSONObject.put("isAdxNetworkMode", true);
                }
                jSONObject.put("S2S Start HeadBidding List", com.thinkup.core.m.o.o(this.o.mm));
                jSONObject.put("S2S Start HeadBidding List(Directly)", com.thinkup.core.m.o.m(this.on));
            } catch (Exception unused) {
            }
            on0.o(on0.o, jSONObject.toString(), false);
        }
        if (this.o.mm.size() == 0 && (list = this.o.mn) != null && list.size() > 0) {
            o(new o(this.nm, this.nn));
            return;
        }
        long jNm = this.o.nm.nm();
        if (jNm <= 0) {
            jNm = 500;
        }
        com.thinkup.core.common.o0n.o0.o().o(this.oom, jNm, false);
        Iterator<Map.Entry<String, o0mm>> it = this.o0m.entrySet().iterator();
        while (it.hasNext()) {
            o0mm value = it.next().getValue();
            if (value.n0() == 66) {
                com.thinkup.core.common.o.mo.o(this.o.m).o(value.onn(), System.currentTimeMillis());
            }
            new om(this.o).o(value, new om.o() { // from class: com.thinkup.core.m.m.2
                @Override // com.thinkup.core.m.om.o
                public final void onBidTokenObtainFail(String str, o0mm o0mmVar) throws Throwable {
                    if (m.this.n.get()) {
                        return;
                    }
                    o0mmVar.nn(SystemClock.elapsedRealtime() - m.this.nm);
                    if (str == null) {
                        str = "";
                    }
                    m.this.oo0.remove(o0mmVar.onn());
                    m.this.o0m.remove(o0mmVar.onn());
                    m.o(m.this, str, o0mmVar);
                    switch (str) {
                        case "This network don't support header bidding in current TopOn's version.":
                        case "Network init error.":
                        case "The parameter is abnormal.":
                        case "There is no Network Adapter.":
                            m.this.m(o0mmVar, str, 0L, -9);
                            break;
                        case "Request Token or Custom bid info Timeout.":
                        case "Network BidToken or Custom bid info is Empty.":
                            m.this.m(o0mmVar, str, 0L, -2);
                            break;
                        default:
                            m.this.m(o0mmVar, "Unknown error: ".concat(str), 0L, -9);
                            break;
                    }
                    m.o(m.this, (JSONObject) null, (o0mm) null);
                }

                @Override // com.thinkup.core.m.om.o
                public final void onBidTokenObtainStart(o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter) {
                    com.thinkup.core.m.m.m mVar2 = m.this.no;
                    if (mVar2 != null) {
                        mVar2.o(o0mmVar, tUBaseAdAdapter);
                    }
                }

                @Override // com.thinkup.core.m.om.o
                public final void onBidTokenObtainSuccess(o0mm o0mmVar, JSONObject jSONObject2) throws Throwable {
                    if (m.this.n.get()) {
                        return;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    o0mmVar.nn(jElapsedRealtime - m.this.nm);
                    o0mmVar.o(jElapsedRealtime);
                    o0mmVar.m(System.currentTimeMillis());
                    m.this.oo0.remove(o0mmVar.onn());
                    m.o(m.this, o0mmVar);
                    if (!m.this.o00.get() || m.this.o00.get()) {
                        m.o(m.this, jSONObject2, o0mmVar);
                    } else {
                        onBidTokenObtainFail(TUBidRequestInfo.BIDTOKEN_OBTAIN_TIMEOUT_TYPE, o0mmVar);
                    }
                }
            });
        }
    }

    private void m(o0mm o0mmVar) {
        int iN0 = o0mmVar.n0();
        com.thinkup.core.common.oo0.oo.o(o0mmVar, this.o, o0mmVar.non(), true, n.o().m(iN0));
        n.o().o(iN0);
    }

    @Override // com.thinkup.core.m.o
    public final void m() throws Throwable {
        mo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void m(o0mm o0mmVar, String str, long j, int i) {
        long jNon = 0;
        if (j > 0) {
            try {
                jNon = o0mmVar.non() + j;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.thinkup.core.m.o.o(o0mmVar, str, jNon, i);
        this.m0.add(o0mmVar);
    }

    private static void m(o0mm o0mmVar, com.thinkup.core.common.on.on0 on0Var) {
        mm0 mm0VarOmmm;
        if (o0mmVar == null || on0Var == null || (mm0VarOmmm = o0mmVar.ommm()) == null) {
            return;
        }
        mm0VarOmmm.m(on0Var.no());
        mm0VarOmmm.o0(on0Var.nm());
        mm0VarOmmm.o(on0Var.nn());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(org.json.JSONObject r8, com.thinkup.core.common.on.o0mm r9) throws java.lang.Throwable {
        /*
            r7 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.thinkup.core.common.on.o0mm> r0 = r7.oo0
            int r0 = r0.size()
            if (r0 != 0) goto L15
            r7.om()
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.o0o
            boolean r0 = r0.get()
            if (r0 != 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            monitor-enter(r7)
            if (r8 == 0) goto L2e
            if (r9 == 0) goto L2e
            java.util.List<org.json.JSONObject> r1 = r7.on     // Catch: java.lang.Throwable -> L2a
            r1.add(r8)     // Catch: java.lang.Throwable -> L2a
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.thinkup.core.common.on.o0mm> r8 = r7.ooo     // Catch: java.lang.Throwable -> L2a
            java.lang.String r1 = r9.onn()     // Catch: java.lang.Throwable -> L2a
            r8.put(r1, r9)     // Catch: java.lang.Throwable -> L2a
            goto L2e
        L2a:
            r0 = move-exception
            r8 = r0
            r1 = r7
            goto L7b
        L2e:
            java.util.List<org.json.JSONObject> r8 = r7.on     // Catch: java.lang.Throwable -> L78
            int r8 = r8.size()     // Catch: java.lang.Throwable -> L78
            if (r8 <= 0) goto L56
            if (r0 != 0) goto L48
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.o00     // Catch: java.lang.Throwable -> L2a
            boolean r8 = r8.get()     // Catch: java.lang.Throwable -> L2a
            if (r8 == 0) goto L56
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.o0o     // Catch: java.lang.Throwable -> L2a
            boolean r8 = r8.get()     // Catch: java.lang.Throwable -> L2a
            if (r8 != 0) goto L56
        L48:
            com.thinkup.core.m.m$o r8 = new com.thinkup.core.m.m$o     // Catch: java.lang.Throwable -> L2a
            long r0 = r7.nm     // Catch: java.lang.Throwable -> L2a
            long r2 = r7.nn     // Catch: java.lang.Throwable -> L2a
            r8.<init>(r0, r2)     // Catch: java.lang.Throwable -> L2a
            r7.o(r8)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L2a
            return
        L56:
            monitor-exit(r7)
            java.util.List<com.thinkup.core.common.on.o0mm> r8 = r7.m0
            int r8 = r8.size()
            if (r8 <= 0) goto L76
            boolean r8 = r7.no()
            if (r8 == 0) goto L76
            com.thinkup.core.m.m$o r3 = new com.thinkup.core.m.m$o
            r8 = 0
            r3.<init>(r8, r8)
            java.lang.String r4 = ""
            r5 = 0
            r6 = 0
            r2 = 0
            r1 = r7
            r1.o(r2, r3, r4, r5, r6)
            return
        L76:
            r1 = r7
            return
        L78:
            r0 = move-exception
            r1 = r7
            r8 = r0
        L7b:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.m.m.o(org.json.JSONObject, com.thinkup.core.common.on.o0mm):void");
    }

    public synchronized void o(List<JSONObject> list, Map<String, o0mm> map, Map<String, JSONObject> map2) {
        try {
            for (JSONObject jSONObject : this.on) {
                list.add(jSONObject);
                map2.put(jSONObject.optString("ad_source_id"), jSONObject);
            }
            this.on.clear();
            ConcurrentHashMap<String, o0mm> concurrentHashMap = this.ooo;
            if (concurrentHashMap != null) {
                Iterator<Map.Entry<String, o0mm>> it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    o0mm value = it.next().getValue();
                    if (value != null) {
                        value.n(SystemClock.elapsedRealtime());
                    }
                }
            }
            map.putAll(this.ooo);
            this.ooo.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(final o oVar) {
        if (this.o0o.get()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        final ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        o(arrayList, concurrentHashMap, concurrentHashMap2);
        this.o0o.set(true);
        o(arrayList, new o0o() { // from class: com.thinkup.core.m.m.3
            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadCanceled(int i) {
                synchronized (m.this) {
                    try {
                        if (m.this.n.get()) {
                            m mVar = m.this;
                            String str = mVar.om;
                            String str2 = mVar.o.oo;
                            return;
                        }
                        m.this.o0o.set(false);
                        m.this.n();
                        if (oVar != null) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            o oVar2 = oVar;
                            oVar2.n = jElapsedRealtime - oVar2.o;
                        }
                        m.this.o(null, oVar, "onLoadCanceled.", concurrentHashMap, concurrentHashMap2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadError(int i, String str, AdError adError) {
                synchronized (m.this) {
                    try {
                        if (m.this.n.get()) {
                            m mVar = m.this;
                            String str2 = mVar.om;
                            String str3 = mVar.o.oo;
                            return;
                        }
                        m.this.o0o.set(false);
                        m.this.n();
                        if (oVar != null) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            o oVar2 = oVar;
                            oVar2.n = jElapsedRealtime - oVar2.o;
                        }
                        m.this.o(null, oVar, adError != null ? adError.getPlatformMSG() : "", concurrentHashMap, concurrentHashMap2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadFinish(int i, Object obj) {
                synchronized (m.this) {
                    try {
                        if (m.this.n.get()) {
                            m mVar = m.this;
                            String str = mVar.om;
                            String str2 = mVar.o.oo;
                            return;
                        }
                        m.this.o0o.set(false);
                        if (oVar != null) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            o oVar2 = oVar;
                            oVar2.n = jElapsedRealtime - oVar2.o;
                        }
                        m.this.o(m.o(obj), oVar, null, concurrentHashMap, concurrentHashMap2);
                        m.this.n();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadStart(int i) {
            }
        });
    }

    private void o(long j, int i, String str, Map<String, o0mm> map) {
        for (o0mm o0mmVar : map.values()) {
            if (o(o0mmVar, str, i)) {
                this.mo.add(o0mmVar);
            } else {
                m(o0mmVar, str, j, i);
            }
        }
        map.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(List<com.thinkup.core.common.on.on0> list, o oVar, String str, Map<String, o0mm> map, Map<String, JSONObject> map2) {
        long j;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Collections.sort(list);
                    for (int i = 0; i < list.size(); i++) {
                        com.thinkup.core.common.on.on0 on0Var = list.get(i);
                        this.o0m.remove(on0Var.mn);
                        o0mm o0mmVarRemove = map.remove(on0Var.mn);
                        if (this.o0n.containsKey(on0Var.mn)) {
                            o0mmVarRemove = this.o0n.remove(on0Var.mn);
                            this.o0n.clear();
                        }
                        if (o0mmVarRemove != null) {
                            if (on0Var.isSuccessWithUseType()) {
                                int i2 = i + 1;
                                o(o0mmVarRemove.n0(), on0Var, i2 < list.size() ? list.get(i2).getSortPrice() : AudioStats.AUDIO_AMPLITUDE_NONE, on0Var.isSamePrice());
                                mm0 mm0VarOmmm = o0mmVarRemove.ommm();
                                if (mm0VarOmmm != null) {
                                    mm0VarOmmm.m(on0Var.no());
                                    mm0VarOmmm.o0(on0Var.nm());
                                    mm0VarOmmm.o(on0Var.nn());
                                }
                                JSONObject jSONObject = map2.get(o0mmVarRemove.onn());
                                if (jSONObject != null) {
                                    String strOptString = jSONObject.optString(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.BID_TOKEN);
                                    if (TextUtils.isEmpty(strOptString)) {
                                        strOptString = jSONObject.optString(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.BUYERUID);
                                    }
                                    o0mmVarRemove.toString();
                                    on0Var.n(strOptString);
                                }
                            }
                            if (oVar != null) {
                                j = oVar.n;
                                o0mmVarRemove.ooo(oVar.m);
                            } else {
                                j = 0;
                            }
                            o(o0mmVarRemove, on0Var, j);
                            if (o0mmVarRemove.n0() == 66) {
                                com.thinkup.core.common.o.mo.o(this.o.m).o(o0mmVarRemove.onn(), on0Var.oon);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (map != null) {
            for (String str2 : map.keySet()) {
                if (str2 != null) {
                    this.o0m.remove(str2);
                }
                if (this.o0n.containsKey(str2)) {
                    this.o0n.clear();
                }
            }
        }
        if (map != null) {
            o(oVar != null ? oVar.n : 0L, -4, TextUtils.isEmpty(str) ? "No Response error." : "No Response error." + str, map);
        }
        if (this.mo.size() >= 2) {
            Collections.sort(this.mo);
        }
        n0();
        mn();
        mm();
    }

    private static void o(Map<String, JSONObject> map, o0mm o0mmVar, com.thinkup.core.common.on.on0 on0Var) {
        JSONObject jSONObject = map.get(o0mmVar.onn());
        if (jSONObject != null) {
            String strOptString = jSONObject.optString(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.BID_TOKEN);
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONObject.optString(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.BUYERUID);
            }
            o0mmVar.toString();
            String str = on0Var.token;
            on0Var.n(strOptString);
        }
    }

    private void o(String str, o0mm o0mmVar) {
        if (TextUtils.equals(str, TUBidRequestInfo.NO_ADAPTER_ERROR_TYPE) || TextUtils.equals(str, TUBidRequestInfo.NO_SUPPORT_BIDDING_TYPE)) {
            return;
        }
        int iN0 = o0mmVar.n0();
        com.thinkup.core.common.oo0.oo.o(o0mmVar, this.o, o0mmVar.non(), false, n.o().m(iN0));
        n.o().o(iN0);
    }

    @Override // com.thinkup.core.m.o
    public void o(o0mm o0mmVar, om0 om0Var, long j) {
        String str;
        if (om0Var instanceof com.thinkup.core.common.on.on0) {
            com.thinkup.core.common.on.on0 on0Var = (com.thinkup.core.common.on.on0) om0Var;
            boolean zIsSuccessWithUseType = on0Var.isSuccessWithUseType();
            boolean zO = com.thinkup.core.m.o.o(zIsSuccessWithUseType, o0mmVar, om0Var);
            int i = 0;
            AdError adErrorO = onn.o(0, this.o.o0n, o0mmVar, om0Var);
            int i2 = 1;
            boolean z = adErrorO != null;
            if (zIsSuccessWithUseType && !zO && !z) {
                o0mmVar.oo(j > 0 ? o0mmVar.non() + j : 0L);
                this.mo.add(o0mmVar);
                if (o0mmVar.oom() != 3 && o0mmVar.oom() != 7) {
                    on0Var.om = o0mmVar.om0() + System.currentTimeMillis();
                } else {
                    on0Var.om = on0Var.oo + System.currentTimeMillis();
                }
                o(o0mmVar, on0Var);
                return;
            }
            if (zO) {
                m(o0mmVar, TUBidRequestInfo.LESS_THAN_BID_FLOOR_TYPE, j, -11);
                o0mmVar.m(om0Var.getPrice());
                o0mmVar.oo(om0Var.getSortPrice());
                o0mmVar.o(on0Var);
                return;
            }
            if (z) {
                m(o0mmVar, adErrorO.getPlatformMSG(), j, -13);
                o0mmVar.m(om0Var.getPrice());
                o0mmVar.oo(om0Var.getSortPrice());
                o0mmVar.o(on0Var);
                return;
            }
            if (on0Var.useType == 2) {
                o0mmVar.noo();
                str = "filter by s2s bid max count";
            } else {
                str = "errorCode:[" + on0Var.o + "],errorMsg:[" + on0Var.errorMsg + "]";
                i2 = 0;
                i = -1;
            }
            if (o(o0mmVar, str, i, i2)) {
                this.mo.add(o0mmVar);
            } else {
                m(o0mmVar, str, j, i);
            }
        }
    }

    public static /* synthetic */ void o(m mVar, o0mm o0mmVar) {
        int iN0 = o0mmVar.n0();
        com.thinkup.core.common.oo0.oo.o(o0mmVar, mVar.o, o0mmVar.non(), true, n.o().m(iN0));
        n.o().o(iN0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.core.m.m r7, org.json.JSONObject r8, com.thinkup.core.common.on.o0mm r9) throws java.lang.Throwable {
        /*
            java.lang.String r0 = r7.om
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.thinkup.core.common.on.o0mm> r0 = r7.oo0
            int r0 = r0.size()
            if (r0 != 0) goto L17
            r7.om()
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.o0o
            boolean r0 = r0.get()
            if (r0 != 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            monitor-enter(r7)
            if (r8 == 0) goto L30
            if (r9 == 0) goto L30
            java.util.List<org.json.JSONObject> r1 = r7.on     // Catch: java.lang.Throwable -> L2c
            r1.add(r8)     // Catch: java.lang.Throwable -> L2c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.thinkup.core.common.on.o0mm> r8 = r7.ooo     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = r9.onn()     // Catch: java.lang.Throwable -> L2c
            r8.put(r1, r9)     // Catch: java.lang.Throwable -> L2c
            goto L30
        L2c:
            r0 = move-exception
            r8 = r0
            r1 = r7
            goto L7b
        L30:
            java.util.List<org.json.JSONObject> r8 = r7.on     // Catch: java.lang.Throwable -> L78
            int r8 = r8.size()     // Catch: java.lang.Throwable -> L78
            if (r8 <= 0) goto L58
            if (r0 != 0) goto L4a
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.o00     // Catch: java.lang.Throwable -> L2c
            boolean r8 = r8.get()     // Catch: java.lang.Throwable -> L2c
            if (r8 == 0) goto L58
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.o0o     // Catch: java.lang.Throwable -> L2c
            boolean r8 = r8.get()     // Catch: java.lang.Throwable -> L2c
            if (r8 != 0) goto L58
        L4a:
            com.thinkup.core.m.m$o r8 = new com.thinkup.core.m.m$o     // Catch: java.lang.Throwable -> L2c
            long r0 = r7.nm     // Catch: java.lang.Throwable -> L2c
            long r2 = r7.nn     // Catch: java.lang.Throwable -> L2c
            r8.<init>(r0, r2)     // Catch: java.lang.Throwable -> L2c
            r7.o(r8)     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L2c
            return
        L58:
            monitor-exit(r7)
            java.util.List<com.thinkup.core.common.on.o0mm> r8 = r7.m0
            int r8 = r8.size()
            if (r8 <= 0) goto L77
            boolean r8 = r7.no()
            if (r8 == 0) goto L77
            com.thinkup.core.m.m$o r3 = new com.thinkup.core.m.m$o
            r8 = 0
            r3.<init>(r8, r8)
            java.lang.String r4 = ""
            r5 = 0
            r6 = 0
            r2 = 0
            r1 = r7
            r1.o(r2, r3, r4, r5, r6)
        L77:
            return
        L78:
            r0 = move-exception
            r1 = r7
            r8 = r0
        L7b:
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.m.m.o(com.thinkup.core.m.m, org.json.JSONObject, com.thinkup.core.common.on.o0mm):void");
    }

    public static /* synthetic */ void o(m mVar, String str, o0mm o0mmVar) {
        if (TextUtils.equals(str, TUBidRequestInfo.NO_ADAPTER_ERROR_TYPE) || TextUtils.equals(str, TUBidRequestInfo.NO_SUPPORT_BIDDING_TYPE)) {
            return;
        }
        int iN0 = o0mmVar.n0();
        com.thinkup.core.common.oo0.oo.o(o0mmVar, mVar.o, o0mmVar.non(), false, n.o().m(iN0));
        n.o().o(iN0);
    }

    public static /* synthetic */ List o(Object obj) {
        ArrayList arrayList = new ArrayList();
        if (obj instanceof JSONObject) {
            JSONArray jSONArrayOptJSONArray = ((JSONObject) obj).optJSONArray("data");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(com.thinkup.core.common.on.on0.o(jSONArrayOptJSONArray.optJSONObject(i)));
            }
        }
        return arrayList;
    }
}
