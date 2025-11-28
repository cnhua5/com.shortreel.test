package com.thinkup.core.common.m;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.thinkup.core.api.TUSDKGlobalSetting;
import com.thinkup.core.common.m.m0;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.o0.n0;
import com.thinkup.core.common.on.mn0;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.omo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public class m {
    private static m oo;
    private boolean n0;
    private o nn;
    Runnable o;
    private long o00;
    private long om;
    private final String o0 = getClass().getSimpleName();
    private final Set<String> mn = Collections.synchronizedSet(new HashSet());
    protected final long m = 3600000;
    private long no = 3600000;
    List<String> n = new CopyOnWriteArrayList();
    private Long nm = null;
    private final Object mm = new Object();
    private ConcurrentLinkedQueue<om> on = new ConcurrentLinkedQueue<>();
    private ConcurrentHashMap<String, n> m0 = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, n> mo = new ConcurrentHashMap<>();

    /* renamed from: com.thinkup.core.common.m.m$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            String unused = m.this.o0;
            synchronized (m.this.mm) {
                try {
                    if (m.this.n0) {
                        m.o0(m.this);
                    } else {
                        n0 n0VarO = n0.o(com.thinkup.core.common.o0.oo.o(o0n.m().on()));
                        String unused2 = m.this.o0;
                        n0VarO.o();
                        List<mn0> listM = n0VarO.m();
                        if (listM != null) {
                            for (mn0 mn0Var : listM) {
                                if (!m.this.mo.containsKey(mn0Var.o())) {
                                    ConcurrentHashMap concurrentHashMap = m.this.mo;
                                    String strO = mn0Var.o();
                                    String strO2 = mn0Var.o();
                                    long jN = mn0Var.n();
                                    boolean z = true;
                                    if (mn0Var.m() != 1) {
                                        z = false;
                                    }
                                    concurrentHashMap.put(strO, new n("", strO2, false, jN, z));
                                    String unused3 = m.this.o0;
                                    Thread.currentThread().getName();
                                    ((n) m.this.mo.get(mn0Var.o())).toString();
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: com.thinkup.core.common.m.m$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ List o;

        public AnonymousClass2(List list) {
            list = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context contextOn;
            String unused = m.this.o0;
            Thread.currentThread().getName();
            list.size();
            TUSDKGlobalSetting.SHAKE_TYPE shake_type = TUSDKGlobalSetting.shakeControlType;
            List list = list;
            if (list == null || list.size() <= 0 || (contextOn = o0n.m().on()) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                com.thinkup.core.common.m.o oVar = (com.thinkup.core.common.m.o) list.get(i);
                if (oVar != null) {
                    arrayList.add(new on(contextOn, oVar.o(), oVar.m(), m00.m(contextOn, oo0.m.o, "det_time_" + oVar.m(), 0L)));
                }
            }
            if (arrayList.size() > 0) {
                m.o(m.this, (List) arrayList, false);
            }
        }
    }

    /* renamed from: com.thinkup.core.common.m.m$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ boolean n;
        final /* synthetic */ long o;
        final /* synthetic */ int o0;
        final /* synthetic */ int oo;

        public AnonymousClass3(long j, String str, boolean z, int i, int i2) {
            j = j;
            str = str;
            z = z;
            i = i;
            i = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String strN;
            synchronized (m.this.mm) {
                try {
                    String unused = m.this.o0;
                    Thread.currentThread().getName();
                    try {
                        strN = mn.n(str);
                    } catch (Throwable unused2) {
                        com.thinkup.core.common.oo0.oo.m("handleUpdateInspectInfo error", "cur offset: " + m.m() + ", error string: " + str, o0n.m().o0m());
                        strN = null;
                    }
                    String unused3 = m.this.o0;
                    String unused4 = m.this.o0;
                    Map<String, Object> mapN = o0o.n(strN);
                    String unused5 = m.this.o0;
                    mapN.size();
                    if (!z) {
                        if (i == 1 || mapN.size() == 0) {
                            String unused6 = m.this.o0;
                            m00.o(o0n.m().on(), oo0.m.o, oo0.o.onm, 0);
                        } else {
                            m00.o(o0n.m().on(), oo0.m.o, oo0.o.onm, m.m() + mapN.size());
                            String unused7 = m.this.o0;
                        }
                    }
                    Iterator<Map.Entry<String, Object>> it = mapN.entrySet().iterator();
                    Context contextOn = o0n.m().on();
                    if (contextOn != null) {
                        if (m.this.n0) {
                            m.o0(m.this);
                            if (!m.this.mn.isEmpty()) {
                                while (it.hasNext()) {
                                    Map.Entry<String, Object> next = it.next();
                                    try {
                                        String key = next.getKey();
                                        String string = next.getValue().toString();
                                        boolean zContains = m.this.mn.contains(string);
                                        String unused8 = m.this.o0;
                                        Thread.currentThread().getName();
                                        m.this.mo.put(key, new n(string, key, true, System.currentTimeMillis(), zContains));
                                        n0.o(com.thinkup.core.common.o0.oo.o(contextOn)).o(key, zContains);
                                    } catch (Throwable unused9) {
                                    }
                                }
                            }
                        } else {
                            ArrayList arrayList = new ArrayList();
                            while (it.hasNext()) {
                                Map.Entry<String, Object> next2 = it.next();
                                try {
                                    String key2 = next2.getKey();
                                    String string2 = next2.getValue().toString();
                                    n nVar = (n) m.this.mo.get(key2);
                                    if (nVar != null) {
                                        arrayList.add(new o0(contextOn, string2, key2, nVar.m(), nVar.n()));
                                    } else {
                                        arrayList.add(new o0(contextOn, string2, key2, 0L));
                                    }
                                } catch (Throwable unused10) {
                                }
                            }
                            if (arrayList.size() > 0) {
                                m.o(m.this, (List) arrayList, true);
                            }
                        }
                        com.thinkup.core.common.oo0.oo.o(i, m.this.mn.size(), i, j);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: com.thinkup.core.common.m.m$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ m0.o n;
        final /* synthetic */ Context o;

        public AnonymousClass4(Context context, String str, m0.o oVar) {
            context = context;
            str = str;
            oVar = oVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new m0(context, str, oVar));
            m.o(m.this, (List) arrayList, false);
        }
    }

    /* renamed from: com.thinkup.core.common.m.m$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ om o;

        public AnonymousClass5(om omVar) {
            omVar = omVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j;
            n nVar = null;
            try {
                try {
                    om omVar = omVar;
                    if (omVar != null) {
                        n nVarO = omVar.o();
                        try {
                            synchronized (m.this.mm) {
                                if (nVarO != null) {
                                    try {
                                        int iM = omVar.m();
                                        if (iM == 1) {
                                            m.this.m0.put(nVarO.om(), nVarO);
                                        } else if (iM == 2) {
                                            m.this.mo.put(nVarO.om(), nVarO);
                                            String strO = nVarO.o();
                                            if (!TextUtils.isEmpty(strO)) {
                                                if (m.this.nm == null) {
                                                    m.this.nm = Long.valueOf(System.currentTimeMillis());
                                                }
                                                m.this.n.remove(strO);
                                                m mVar = m.this;
                                                mVar.nm = Long.valueOf(Math.min(mVar.nm.longValue(), nVarO.m()));
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            }
                            String unused = m.this.o0;
                            Thread.currentThread().getName();
                            long unused2 = m.this.om;
                            if (nVarO != null) {
                                nVarO.toString();
                            }
                            if (m.this.on.size() == 0 && m.this.nn != null) {
                                m.this.nn.o();
                                m.this.nn = null;
                            }
                            nVar = nVarO;
                        } catch (Throwable unused3) {
                            nVar = nVarO;
                            if ((nVar == null || nVar.oo()) && m.this.om > 0) {
                                j = m.this.om;
                                Thread.sleep(j);
                            }
                            m.n0(m.this);
                            m.this.on();
                        }
                    }
                } catch (Throwable unused4) {
                }
                if ((nVar == null || nVar.oo()) && m.this.om > 0) {
                    j = m.this.om;
                    Thread.sleep(j);
                }
            } catch (Throwable unused5) {
            }
            m.n0(m.this);
            m.this.on();
        }
    }

    /* renamed from: com.thinkup.core.common.m.m$6 */
    public class AnonymousClass6 implements Runnable {
        public AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (m.this.mm) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Context contextOn = o0n.m().on();
                    if (contextOn == null) {
                        return;
                    }
                    if (m.this.nm != null && jCurrentTimeMillis - m.this.nm.longValue() >= m.this.no) {
                        if (m.this.n.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = m.this.mo.entrySet().iterator();
                            while (it.hasNext()) {
                                n nVar = (n) ((Map.Entry) it.next()).getValue();
                                String strO = nVar.o();
                                if (!TextUtils.isEmpty(strO) && jCurrentTimeMillis - nVar.m() > m.this.no && !m.this.n.contains(strO)) {
                                    String unused = m.this.o0;
                                    try {
                                        arrayList.add(new o0(contextOn, strO, nVar.om(), nVar.m(), nVar.n()));
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            String unused3 = m.this.o0;
                            arrayList.size();
                            if (!arrayList.isEmpty()) {
                                m.o(m.this, (List) arrayList, true);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface o {
        void o();
    }

    public m() {
        com.thinkup.core.o0.m mVarM;
        this.om = 0L;
        this.om = Math.max(0L, TUSDKGlobalSetting.mInspectInterval);
        this.n0 = false;
        if (!TextUtils.isEmpty(o0n.m().o00()) && (mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00())) != null && !mVarM.mno()) {
            this.om = mVarM.oo0n();
            this.n0 = o(mVarM.oom0());
        }
        o(new Runnable() { // from class: com.thinkup.core.common.m.m.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                String unused = m.this.o0;
                synchronized (m.this.mm) {
                    try {
                        if (m.this.n0) {
                            m.o0(m.this);
                        } else {
                            n0 n0VarO = n0.o(com.thinkup.core.common.o0.oo.o(o0n.m().on()));
                            String unused2 = m.this.o0;
                            n0VarO.o();
                            List<mn0> listM = n0VarO.m();
                            if (listM != null) {
                                for (mn0 mn0Var : listM) {
                                    if (!m.this.mo.containsKey(mn0Var.o())) {
                                        ConcurrentHashMap concurrentHashMap = m.this.mo;
                                        String strO = mn0Var.o();
                                        String strO2 = mn0Var.o();
                                        long jN = mn0Var.n();
                                        boolean z = true;
                                        if (mn0Var.m() != 1) {
                                            z = false;
                                        }
                                        concurrentHashMap.put(strO, new n("", strO2, false, jN, z));
                                        String unused3 = m.this.o0;
                                        Thread.currentThread().getName();
                                        ((n) m.this.mo.get(mn0Var.o())).toString();
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public static /* synthetic */ void n0(m mVar) {
        synchronized (mVar.mm) {
            try {
                if (mVar.o != null) {
                    mVar.o = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List<n> o0() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.m0.keySet().iterator();
        while (it.hasNext()) {
            n nVar = this.m0.get(it.next());
            if (nVar != null && nVar.n()) {
                arrayList.add(nVar);
            }
        }
        return arrayList;
    }

    public static int m() {
        return m00.m(o0n.m().on(), oo0.m.o, oo0.o.onm, 0);
    }

    private void m0() {
        synchronized (this.mm) {
            try {
                if (this.o != null) {
                    this.o = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void mm() {
        if (this.n0) {
            if (this.mn.isEmpty() || System.currentTimeMillis() - this.o00 > this.no) {
                this.mn.clear();
                try {
                    Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                    intent.addCategory("android.intent.category.LAUNCHER");
                    List<ResolveInfo> listO = omo.o(o0n.m().on(), intent);
                    if (listO != null) {
                        Iterator<ResolveInfo> it = listO.iterator();
                        while (it.hasNext()) {
                            ActivityInfo activityInfo = it.next().activityInfo;
                            if (activityInfo != null) {
                                this.mn.add(activityInfo.packageName);
                            }
                        }
                    }
                    this.o00 = System.currentTimeMillis();
                } catch (Throwable unused) {
                }
            }
        }
    }

    private boolean mo() {
        if (this.n0) {
            return this.mn.isEmpty() || System.currentTimeMillis() - this.o00 > this.no;
        }
        return false;
    }

    public void on() {
        synchronized (this.mm) {
            try {
                if (this.om >= 0 && this.on.size() > 0 && this.o == null) {
                    om omVarPoll = this.on.poll();
                    if (omVarPoll != null) {
                        Runnable runnableO = o(omVarPoll);
                        this.o = runnableO;
                        o(runnableO);
                    } else {
                        on();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final JSONArray[] n() {
        JSONArray[] jSONArrayArr = new JSONArray[2];
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            Iterator<String> it = this.mo.keySet().iterator();
            while (it.hasNext()) {
                n nVar = this.mo.get(it.next());
                if (nVar != null && nVar.n()) {
                    jSONArray.put(Long.parseLong(nVar.om()));
                    jSONArray2.put(Math.floor(((System.currentTimeMillis() - nVar.m()) / 1000.0d) / 3600.0d));
                }
            }
            jSONArrayArr[0] = jSONArray;
            jSONArrayArr[1] = jSONArray2;
        } catch (Throwable unused) {
        }
        return jSONArrayArr;
    }

    public final long om() {
        return this.no;
    }

    public final void oo() {
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.m.m.6
            public AnonymousClass6() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (m.this.mm) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Context contextOn = o0n.m().on();
                        if (contextOn == null) {
                            return;
                        }
                        if (m.this.nm != null && jCurrentTimeMillis - m.this.nm.longValue() >= m.this.no) {
                            if (m.this.n.isEmpty()) {
                                ArrayList arrayList = new ArrayList();
                                Iterator it = m.this.mo.entrySet().iterator();
                                while (it.hasNext()) {
                                    n nVar = (n) ((Map.Entry) it.next()).getValue();
                                    String strO = nVar.o();
                                    if (!TextUtils.isEmpty(strO) && jCurrentTimeMillis - nVar.m() > m.this.no && !m.this.n.contains(strO)) {
                                        String unused = m.this.o0;
                                        try {
                                            arrayList.add(new o0(contextOn, strO, nVar.om(), nVar.m(), nVar.n()));
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                }
                                String unused3 = m.this.o0;
                                arrayList.size();
                                if (!arrayList.isEmpty()) {
                                    m.o(m.this, (List) arrayList, true);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, 17);
    }

    public static m o() {
        if (oo == null) {
            synchronized (m.class) {
                try {
                    if (oo == null) {
                        oo = new m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oo;
    }

    public static /* synthetic */ void o0(m mVar) {
        if (mVar.n0) {
            if (mVar.mn.isEmpty() || System.currentTimeMillis() - mVar.o00 > mVar.no) {
                mVar.mn.clear();
                try {
                    Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                    intent.addCategory("android.intent.category.LAUNCHER");
                    List<ResolveInfo> listO = omo.o(o0n.m().on(), intent);
                    if (listO != null) {
                        Iterator<ResolveInfo> it = listO.iterator();
                        while (it.hasNext()) {
                            ActivityInfo activityInfo = it.next().activityInfo;
                            if (activityInfo != null) {
                                mVar.mn.add(activityInfo.packageName);
                            }
                        }
                    }
                    mVar.o00 = System.currentTimeMillis();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public final void o(List<com.thinkup.core.common.m.o> list) {
        if (o0n.m().n(com.thinkup.core.common.n0.oo.onnn)) {
            return;
        }
        list.size();
        Math.max(0L, TUSDKGlobalSetting.mDelayInspectTime);
        if (list.size() > 0) {
            com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.common.m.m.2
                final /* synthetic */ List o;

                public AnonymousClass2(List list2) {
                    list = list2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Context contextOn;
                    String unused = m.this.o0;
                    Thread.currentThread().getName();
                    list.size();
                    TUSDKGlobalSetting.SHAKE_TYPE shake_type = TUSDKGlobalSetting.shakeControlType;
                    List list2 = list;
                    if (list2 == null || list2.size() <= 0 || (contextOn = o0n.m().on()) == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < list.size(); i++) {
                        com.thinkup.core.common.m.o oVar = (com.thinkup.core.common.m.o) list.get(i);
                        if (oVar != null) {
                            arrayList.add(new on(contextOn, oVar.o(), oVar.m(), m00.m(contextOn, oo0.m.o, "det_time_" + oVar.m(), 0L)));
                        }
                    }
                    if (arrayList.size() > 0) {
                        m.o(m.this, (List) arrayList, false);
                    }
                }
            }, Math.max(0L, TUSDKGlobalSetting.mDelayInspectTime));
        }
    }

    public final void o(String str, int i, long j, int i2) {
        o(str, i, j, i2, false);
    }

    public final void o(String str, int i, long j, int i2, boolean z) {
        this.om = j;
        this.n0 = o(i2);
        if (o0n.m().n(com.thinkup.core.common.n0.oo.onnn) || TextUtils.isEmpty(str)) {
            return;
        }
        com.thinkup.core.common.ooo.m.m.o().n(new Runnable() { // from class: com.thinkup.core.common.m.m.3
            final /* synthetic */ String m;
            final /* synthetic */ boolean n;
            final /* synthetic */ long o;
            final /* synthetic */ int o0;
            final /* synthetic */ int oo;

            public AnonymousClass3(long j2, String str2, boolean z2, int i3, int i22) {
                j = j2;
                str = str2;
                z = z2;
                i = i3;
                i = i22;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String strN;
                synchronized (m.this.mm) {
                    try {
                        String unused = m.this.o0;
                        Thread.currentThread().getName();
                        try {
                            strN = mn.n(str);
                        } catch (Throwable unused2) {
                            com.thinkup.core.common.oo0.oo.m("handleUpdateInspectInfo error", "cur offset: " + m.m() + ", error string: " + str, o0n.m().o0m());
                            strN = null;
                        }
                        String unused3 = m.this.o0;
                        String unused4 = m.this.o0;
                        Map<String, Object> mapN = o0o.n(strN);
                        String unused5 = m.this.o0;
                        mapN.size();
                        if (!z) {
                            if (i == 1 || mapN.size() == 0) {
                                String unused6 = m.this.o0;
                                m00.o(o0n.m().on(), oo0.m.o, oo0.o.onm, 0);
                            } else {
                                m00.o(o0n.m().on(), oo0.m.o, oo0.o.onm, m.m() + mapN.size());
                                String unused7 = m.this.o0;
                            }
                        }
                        Iterator<Map.Entry<String, Object>> it = mapN.entrySet().iterator();
                        Context contextOn = o0n.m().on();
                        if (contextOn != null) {
                            if (m.this.n0) {
                                m.o0(m.this);
                                if (!m.this.mn.isEmpty()) {
                                    while (it.hasNext()) {
                                        Map.Entry<String, Object> next = it.next();
                                        try {
                                            String key = next.getKey();
                                            String string = next.getValue().toString();
                                            boolean zContains = m.this.mn.contains(string);
                                            String unused8 = m.this.o0;
                                            Thread.currentThread().getName();
                                            m.this.mo.put(key, new n(string, key, true, System.currentTimeMillis(), zContains));
                                            n0.o(com.thinkup.core.common.o0.oo.o(contextOn)).o(key, zContains);
                                        } catch (Throwable unused9) {
                                        }
                                    }
                                }
                            } else {
                                ArrayList arrayList = new ArrayList();
                                while (it.hasNext()) {
                                    Map.Entry<String, Object> next2 = it.next();
                                    try {
                                        String key2 = next2.getKey();
                                        String string2 = next2.getValue().toString();
                                        n nVar = (n) m.this.mo.get(key2);
                                        if (nVar != null) {
                                            arrayList.add(new o0(contextOn, string2, key2, nVar.m(), nVar.n()));
                                        } else {
                                            arrayList.add(new o0(contextOn, string2, key2, 0L));
                                        }
                                    } catch (Throwable unused10) {
                                    }
                                }
                                if (arrayList.size() > 0) {
                                    m.o(m.this, (List) arrayList, true);
                                }
                            }
                            com.thinkup.core.common.oo0.oo.o(i, m.this.mn.size(), i, j);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    private void o(Context context, String str, m0.o oVar) {
        o(new Runnable() { // from class: com.thinkup.core.common.m.m.4
            final /* synthetic */ String m;
            final /* synthetic */ m0.o n;
            final /* synthetic */ Context o;

            public AnonymousClass4(Context context2, String str2, m0.o oVar2) {
                context = context2;
                str = str2;
                oVar = oVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new m0(context, str, oVar));
                m.o(m.this, (List) arrayList, false);
            }
        });
    }

    private void o(List<om> list, boolean z) {
        synchronized (this.mm) {
            if (list != null) {
                try {
                    if (list.size() > 0) {
                        if (z && list.size() > 0) {
                            for (int i = 0; i < list.size(); i++) {
                                this.n.add(list.get(i).n());
                            }
                        }
                        this.on.addAll(list);
                        on();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private Runnable o(om omVar) {
        return new Runnable() { // from class: com.thinkup.core.common.m.m.5
            final /* synthetic */ om o;

            public AnonymousClass5(om omVar2) {
                omVar = omVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                long j;
                n nVar = null;
                try {
                    try {
                        om omVar2 = omVar;
                        if (omVar2 != null) {
                            n nVarO = omVar2.o();
                            try {
                                synchronized (m.this.mm) {
                                    if (nVarO != null) {
                                        try {
                                            int iM = omVar.m();
                                            if (iM == 1) {
                                                m.this.m0.put(nVarO.om(), nVarO);
                                            } else if (iM == 2) {
                                                m.this.mo.put(nVarO.om(), nVarO);
                                                String strO = nVarO.o();
                                                if (!TextUtils.isEmpty(strO)) {
                                                    if (m.this.nm == null) {
                                                        m.this.nm = Long.valueOf(System.currentTimeMillis());
                                                    }
                                                    m.this.n.remove(strO);
                                                    m mVar = m.this;
                                                    mVar.nm = Long.valueOf(Math.min(mVar.nm.longValue(), nVarO.m()));
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                String unused = m.this.o0;
                                Thread.currentThread().getName();
                                long unused2 = m.this.om;
                                if (nVarO != null) {
                                    nVarO.toString();
                                }
                                if (m.this.on.size() == 0 && m.this.nn != null) {
                                    m.this.nn.o();
                                    m.this.nn = null;
                                }
                                nVar = nVarO;
                            } catch (Throwable unused3) {
                                nVar = nVarO;
                                if ((nVar == null || nVar.oo()) && m.this.om > 0) {
                                    j = m.this.om;
                                    Thread.sleep(j);
                                }
                                m.n0(m.this);
                                m.this.on();
                            }
                        }
                    } catch (Throwable unused4) {
                    }
                    if ((nVar == null || nVar.oo()) && m.this.om > 0) {
                        j = m.this.om;
                        Thread.sleep(j);
                    }
                } catch (Throwable unused5) {
                }
                m.n0(m.this);
                m.this.on();
            }
        };
    }

    private static void o(Runnable runnable) {
        com.thinkup.core.common.ooo.m.m.o().m(runnable, 17);
    }

    private static void o(Runnable runnable, long j) {
        com.thinkup.core.common.ooo.m.m.o().o(runnable, j, 17);
    }

    private static boolean o(int i) {
        return (i == 1 || o0n.m().n(com.thinkup.core.common.n0.oo.m000)) ? false : true;
    }

    public final void o(long j) {
        if (j > 0) {
            this.no = j;
        }
    }

    public final void o(o oVar) {
        synchronized (this.mm) {
            this.nn = oVar;
        }
    }

    public static /* synthetic */ void o(m mVar, List list, boolean z) {
        synchronized (mVar.mm) {
            try {
                if (list.size() > 0) {
                    if (z && list.size() > 0) {
                        for (int i = 0; i < list.size(); i++) {
                            mVar.n.add(((om) list.get(i)).n());
                        }
                    }
                    mVar.on.addAll(list);
                    mVar.on();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
