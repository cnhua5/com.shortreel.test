package com.thinkup.core.common.om;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUOsDmEntity;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.oo0.oo;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.core.common.ooo.o0o;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public class n {
    public static final long m = 3600000;
    private static final String n = "DomainManager";
    public static final long o = 86400000;
    private static final String o0 = "thinkup_sdk";
    private static volatile n o0n = null;
    private static final String om = "api.";
    private static final String on = mn.m(mo.on.m.oo);
    private static final String oo = "ru";
    private volatile boolean mn;
    private volatile boolean n0;
    private volatile long no;
    private volatile String o00;
    private ConcurrentHashMap<Long, String> o0m;
    private ArrayDeque<o> o0o;
    private final Object m0 = new Object();
    private final Object mo = new Object();
    private final List<String> mm = Collections.synchronizedList(new ArrayList());
    private volatile String nm = "";
    private volatile String nn = "";

    /* renamed from: com.thinkup.core.common.om.n$2 */
    public class AnonymousClass2 implements InterfaceC0546n {
        final /* synthetic */ boolean m;
        final /* synthetic */ o0 o;

        public AnonymousClass2(o0 o0Var, boolean z) {
            o0Var = o0Var;
            z = z;
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void m(String str) {
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void o(int i, String str, AdError adError, long j) {
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void o(String str) {
            o0 o0Var = o0Var;
            if (o0Var != null) {
                o0Var.o(str);
            }
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void o(int i, Object obj, long j) {
            if (!(obj instanceof String) || TextUtils.isEmpty(obj.toString())) {
                return;
            }
            Context contextOn = o0n.m().on();
            String string = obj.toString();
            n nVar = n.this;
            n.o(nVar, nVar.mm, string, contextOn);
            if (z) {
                n.this.n(string);
            }
        }
    }

    /* renamed from: com.thinkup.core.common.om.n$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ boolean m;
        final /* synthetic */ Context n;
        final /* synthetic */ m o;

        /* renamed from: com.thinkup.core.common.om.n$3$1 */
        public class AnonymousClass1 extends com.thinkup.core.common.n0.m {
            final /* synthetic */ int m;
            final /* synthetic */ long o;

            public AnonymousClass1(long j, int i) {
                j = j;
                i = i;
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadError(int i, String str, AdError adError) {
                n.this.n0 = false;
                n.o(n.this, false, str, System.currentTimeMillis() - j, i);
                mVar.o(-1, str, null, j);
                n.oo(n.this);
            }

            /* JADX WARN: Removed duplicated region for block: B:46:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
            @Override // com.thinkup.core.common.n0.o0o
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onLoadFinish(int r12, java.lang.Object r13) {
                /*
                    r11 = this;
                    com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                    com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                    r1 = 0
                    com.thinkup.core.common.om.n.o(r12, r1)
                    java.lang.String r12 = ""
                    boolean r0 = r13 instanceof java.lang.String     // Catch: java.lang.Throwable -> L32
                    if (r0 == 0) goto L40
                    java.lang.String r0 = r13.toString()     // Catch: java.lang.Throwable -> L32
                    boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L32
                    if (r0 != 0) goto L40
                    org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L32
                    java.lang.String r13 = r13.toString()     // Catch: java.lang.Throwable -> L32
                    r0.<init>(r13)     // Catch: java.lang.Throwable -> L32
                    java.lang.String r13 = "code"
                    int r13 = r0.optInt(r13, r1)     // Catch: java.lang.Throwable -> L32
                    if (r13 != 0) goto L35
                    java.lang.String r13 = "data"
                    java.lang.String r13 = r0.optString(r13)     // Catch: java.lang.Throwable -> L32
                    r7 = r12
                    r4 = r13
                    goto L57
                L32:
                    r0 = move-exception
                    r13 = r0
                    goto L44
                L35:
                    java.lang.String r0 = "request failed. error code: "
                    java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch: java.lang.Throwable -> L32
                    java.lang.String r13 = r0.concat(r13)     // Catch: java.lang.Throwable -> L32
                    goto L41
                L40:
                    r13 = r12
                L41:
                    r4 = r12
                    r7 = r13
                    goto L57
                L44:
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r2 = "parse cdn domain error: "
                    r0.<init>(r2)
                    java.lang.String r13 = r13.getMessage()
                    r0.append(r13)
                    java.lang.String r13 = r0.toString()
                    goto L41
                L57:
                    boolean r12 = android.text.TextUtils.isEmpty(r4)
                    if (r12 != 0) goto L66
                    com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                    com.thinkup.core.common.om.n r13 = com.thinkup.core.common.om.n.this
                    android.content.Context r12 = r4
                    com.thinkup.core.common.om.n.o(r13, r12, r4)
                L66:
                    long r12 = java.lang.System.currentTimeMillis()
                    long r2 = r2
                    long r5 = r12 - r2
                    com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                    com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                    com.thinkup.core.common.om.n.om(r12)
                    boolean r12 = android.text.TextUtils.isEmpty(r7)
                    if (r12 == 0) goto L8f
                    com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                    com.thinkup.core.common.om.n r2 = com.thinkup.core.common.om.n.this
                    r3 = 1
                    int r7 = r4
                    com.thinkup.core.common.om.n.o(r2, r3, r4, r5, r7)
                    com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                    com.thinkup.core.common.om.n$m r12 = r2
                    long r2 = r2
                    r12.o(r1, r4, r2)
                    goto La5
                L8f:
                    com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                    com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                    r8 = r5
                    r6 = 0
                    int r10 = r4
                    r5 = r12
                    com.thinkup.core.common.om.n.o(r5, r6, r7, r8, r10)
                    com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                    com.thinkup.core.common.om.n$m r5 = r2
                    r8 = 0
                    long r9 = r2
                    r5.o(r6, r7, r8, r9)
                La5:
                    com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                    com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                    com.thinkup.core.common.om.n.oo(r12)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.om.n.AnonymousClass3.AnonymousClass1.onLoadFinish(int, java.lang.Object):void");
            }
        }

        public AnonymousClass3(m mVar, boolean z, Context context) {
            mVar = mVar;
            z = z;
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (n.this.m0) {
                try {
                    if (n.this.n0) {
                        n.this.m(mVar, z);
                        return;
                    }
                    n.this.n0 = true;
                    n nVar = n.this;
                    nVar.no = nVar.m(context).longValue();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = jCurrentTimeMillis - n.this.no;
                    long jOo = n.oo();
                    if (n.this.no > 0 && j < jOo) {
                        String strN = n.this.n(context);
                        n.oo("requestDomain() >>> cache valid. cdnDomain: ".concat(String.valueOf(strN)));
                        if (!TextUtils.isEmpty(strN)) {
                            n.this.n0 = false;
                            mVar.m(strN);
                            n.oo(n.this);
                            return;
                        }
                    }
                    n.oo("requestDomain() >>> cache was expired. start request. currentDomain: " + n.this.nm);
                    com.thinkup.core.o0.o oVar = new com.thinkup.core.o0.o(com.thinkup.core.o0.o0.o());
                    oVar.o(new com.thinkup.core.common.n0.m() { // from class: com.thinkup.core.common.om.n.3.1
                        final /* synthetic */ int m;
                        final /* synthetic */ long o;

                        public AnonymousClass1(long jCurrentTimeMillis2, int i) {
                            j = jCurrentTimeMillis2;
                            i = i;
                        }

                        @Override // com.thinkup.core.common.n0.o0o
                        public final void onLoadError(int i, String str, AdError adError) {
                            n.this.n0 = false;
                            n.o(n.this, false, str, System.currentTimeMillis() - j, i);
                            mVar.o(-1, str, null, j);
                            n.oo(n.this);
                        }

                        @Override // com.thinkup.core.common.n0.o0o
                        public final void onLoadFinish(int v, Object v2) {
                            /*
                                this = this;
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                r1 = 0
                                com.thinkup.core.common.om.n.o(r12, r1)
                                java.lang.String r12 = ""
                                boolean r0 = r13 instanceof java.lang.String     // Catch: java.lang.Throwable -> L32
                                if (r0 == 0) goto L40
                                java.lang.String r0 = r13.toString()     // Catch: java.lang.Throwable -> L32
                                boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L32
                                if (r0 != 0) goto L40
                                org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L32
                                java.lang.String r13 = r13.toString()     // Catch: java.lang.Throwable -> L32
                                r0.<init>(r13)     // Catch: java.lang.Throwable -> L32
                                java.lang.String r13 = "code"
                                int r13 = r0.optInt(r13, r1)     // Catch: java.lang.Throwable -> L32
                                if (r13 != 0) goto L35
                                java.lang.String r13 = "data"
                                java.lang.String r13 = r0.optString(r13)     // Catch: java.lang.Throwable -> L32
                                r7 = r12
                                r4 = r13
                                goto L57
                            L32:
                                r0 = move-exception
                                r13 = r0
                                goto L44
                            L35:
                                java.lang.String r0 = "request failed. error code: "
                                java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch: java.lang.Throwable -> L32
                                java.lang.String r13 = r0.concat(r13)     // Catch: java.lang.Throwable -> L32
                                goto L41
                            L40:
                                r13 = r12
                            L41:
                                r4 = r12
                                r7 = r13
                                goto L57
                            L44:
                                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                                java.lang.String r2 = "parse cdn domain error: "
                                r0.<init>(r2)
                                java.lang.String r13 = r13.getMessage()
                                r0.append(r13)
                                java.lang.String r13 = r0.toString()
                                goto L41
                            L57:
                                boolean r12 = android.text.TextUtils.isEmpty(r4)
                                if (r12 != 0) goto L66
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r13 = com.thinkup.core.common.om.n.this
                                android.content.Context r12 = r4
                                com.thinkup.core.common.om.n.o(r13, r12, r4)
                            L66:
                                long r12 = java.lang.System.currentTimeMillis()
                                long r2 = r2
                                long r5 = r12 - r2
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                com.thinkup.core.common.om.n.om(r12)
                                boolean r12 = android.text.TextUtils.isEmpty(r7)
                                if (r12 == 0) goto L8f
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r2 = com.thinkup.core.common.om.n.this
                                r3 = 1
                                int r7 = r4
                                com.thinkup.core.common.om.n.o(r2, r3, r4, r5, r7)
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n$m r12 = r2
                                long r2 = r2
                                r12.o(r1, r4, r2)
                                goto La5
                            L8f:
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                r8 = r5
                                r6 = 0
                                int r10 = r4
                                r5 = r12
                                com.thinkup.core.common.om.n.o(r5, r6, r7, r8, r10)
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n$m r5 = r2
                                r8 = 0
                                long r9 = r2
                                r5.o(r6, r7, r8, r9)
                            La5:
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                com.thinkup.core.common.om.n.oo(r12)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.om.n.AnonymousClass3.AnonymousClass1.onLoadFinish(int, java.lang.Object):void");
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: com.thinkup.core.common.om.n$n */
    public interface InterfaceC0546n {
        void m(String str);

        void o(int i, Object obj, long j);

        void o(int i, String str, AdError adError, long j);

        void o(String str);
    }

    public static class o {
        private boolean m;
        private o0 o;

        public o(o0 o0Var, boolean z) {
            this.o = o0Var;
            this.m = z;
        }

        public final boolean m() {
            return this.m;
        }

        public final o0 o() {
            return this.o;
        }
    }

    private n() {
        String[] strArr;
        this.o00 = "";
        if (TUSDK.isCnSDK() || (strArr = com.thinkup.core.common.om.m.o) == null || strArr.length <= 0) {
            return;
        }
        List listAsList = Arrays.asList(strArr);
        String country = Locale.getDefault().getCountry();
        if (listAsList.contains(country)) {
            this.o00 = country;
        }
    }

    private static void m0() {
        com.thinkup.core.o0.o0.o(o0n.m().on()).n();
    }

    private o mm() {
        o oVarRemoveFirst;
        ArrayDeque<o> arrayDeque = this.o0o;
        if (arrayDeque == null || arrayDeque.isEmpty()) {
            return null;
        }
        synchronized (this.mo) {
            oVarRemoveFirst = this.o0o.removeFirst();
        }
        oo("getDomainRequest() >>> called");
        return oVarRemoveFirst;
    }

    private synchronized ConcurrentHashMap<Long, String> mn() {
        try {
            if (this.o0m == null) {
                this.o0m = new ConcurrentHashMap<>(1);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.o0m;
    }

    private static void mo() {
    }

    private static long n0() {
        return n() ? 3600000L : 86400000L;
    }

    private void no() {
        try {
            o oVarMm = mm();
            if (oVarMm != null) {
                o0 o0VarO = oVarMm.o();
                boolean zM = oVarMm.m();
                oo("requestDomainNext() >>> next domainRequest: " + o0VarO + " awaitResponse: " + zM);
                if (o0VarO != null) {
                    o(o0VarO, zM);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private static boolean on() {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00());
        return (mVarM == null || TextUtils.isEmpty(mVarM.ooom())) && o0o.o(o0n.m().on());
    }

    public static void oo(String str) {
        Thread.currentThread().getId();
    }

    /* renamed from: com.thinkup.core.common.om.n$1 */
    public class AnonymousClass1 implements InterfaceC0546n {
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ List o;
        final /* synthetic */ int o0;
        final /* synthetic */ o0 om;
        final /* synthetic */ AtomicBoolean on;
        final /* synthetic */ String oo;

        public AnonymousClass1(List list, String str, String str2, int i, String str3, o0 o0Var, AtomicBoolean atomicBoolean) {
            list = list;
            str = str;
            str = str2;
            i = i;
            str = str3;
            o0Var = o0Var;
            atomicBoolean = atomicBoolean;
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void m(String str) {
            n.oo("tryGetDomainFromCdn() >>> onCallbackCached::cacheDomain = ".concat(String.valueOf(str)));
            n.this.o(list, str, str, str, i, str, o0Var, atomicBoolean);
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void o(String str) {
            n.oo("tryGetDomainFromCdn() >>> onCallback::domain = ".concat(String.valueOf(str)));
            n.this.o(list, "", str, str, i, str, o0Var, atomicBoolean);
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void o(int i, String str, AdError adError, long j) {
            n.oo("tryGetDomainFromCdn() >>> onCallbackFailed::msg = ".concat(String.valueOf(str)));
            n.this.o(list, "", str, str, i, str, o0Var, atomicBoolean);
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void o(int i, Object obj, long j) {
            n.oo("tryGetDomainFromCdn() >>> onCallbackSucceed::result = ".concat(String.valueOf(obj)));
            if (!(obj instanceof String) || TextUtils.isEmpty(obj.toString())) {
                n.this.o(list, "", str, str, i, str, o0Var, atomicBoolean);
                return;
            }
            Context contextOn = o0n.m().on();
            String string = obj.toString();
            n.o(n.this, list, string, contextOn);
            n.this.o(list, string, str, str, i, str, o0Var, atomicBoolean);
        }
    }

    public void n(String str) {
        this.nm = str;
        Context contextOn = o0n.m().on();
        o0n.m();
        m00.m(contextOn, "thinkup_sdk", "tpn_cur_using_domain_key", str);
        oo("setCurrentDomain() >>> currentDomain = ".concat(String.valueOf(str)));
    }

    private String o0(String str) {
        TUOsDmEntity osDmEntity;
        if (TextUtils.isEmpty(str)) {
            return this.nm;
        }
        o0m o0mVarN = o0n.m().n();
        if (o0mVarN == null || o0mVarN.getOsDmEntity() == null) {
            return "";
        }
        osDmEntity = o0mVarN.getOsDmEntity();
        str.getClass();
        switch (str) {
            case "smart_wf":
                return osDmEntity.getSmartWFDm();
            case "bid":
                return osDmEntity.getBidDm();
            case "agent":
                return osDmEntity.getDaDm();
            case "tracking":
                return osDmEntity.getTkDm();
            default:
                return "";
        }
    }

    private static String om() {
        o0n.m();
        return "tpn_cur_using_domain_key";
    }

    public static /* synthetic */ long oo() {
        return n() ? 3600000L : 86400000L;
    }

    public static class m implements InterfaceC0546n, o0 {
        private final InterfaceC0546n m;
        private boolean o;

        public m(InterfaceC0546n interfaceC0546n) {
            this.m = interfaceC0546n;
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void m(String str) {
            InterfaceC0546n interfaceC0546n = this.m;
            if (interfaceC0546n != null) {
                interfaceC0546n.m(str);
            }
            o(str);
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void o(String str) {
            InterfaceC0546n interfaceC0546n;
            if (this.o || (interfaceC0546n = this.m) == null) {
                return;
            }
            this.o = true;
            interfaceC0546n.o(str);
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void o(int i, String str, AdError adError, long j) {
            InterfaceC0546n interfaceC0546n = this.m;
            if (interfaceC0546n != null) {
                interfaceC0546n.o(i, str, adError, j);
            }
            o("");
        }

        @Override // com.thinkup.core.common.om.n.InterfaceC0546n
        public final void o(int i, Object obj, long j) {
            InterfaceC0546n interfaceC0546n = this.m;
            if (interfaceC0546n != null) {
                interfaceC0546n.o(i, obj, j);
            }
            o(obj != null ? obj.toString() : "");
        }
    }

    public static /* synthetic */ void oo(n nVar) {
        try {
            o oVarMm = nVar.mm();
            if (oVarMm != null) {
                o0 o0VarO = oVarMm.o();
                boolean zM = oVarMm.m();
                oo("requestDomainNext() >>> next domainRequest: " + o0VarO + " awaitResponse: " + zM);
                if (o0VarO != null) {
                    nVar.o(o0VarO, zM);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final String m() {
        return this.nm;
    }

    public static String m(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            String host = new URL(str).getHost();
            if (str2.equals(host)) {
                return str;
            }
            oo("replaceUrlDomainWithTarget() >>> start replace url, targetDomain: " + str2 + " url: " + str);
            return str.replace(host, str2);
        } catch (Throwable unused) {
            return str;
        }
    }

    private static boolean n(String str, String str2) {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00());
        return ((mVarM != null && !TextUtils.isEmpty(mVarM.ooom())) || TextUtils.isEmpty(str) || str.equals(str2)) ? false : true;
    }

    public static n o() {
        if (o0n == null) {
            synchronized (n.class) {
                o0n = new n();
            }
        }
        return o0n;
    }

    private static void m(List<String> list, String str) {
        if (TextUtils.isEmpty(str) || list == null) {
            return;
        }
        try {
            int iIndexOf = list.indexOf(str);
            if (iIndexOf >= 0 && iIndexOf < list.size() - 1) {
                list.remove(str);
                list.add(str);
            } else if (iIndexOf < 0) {
                list.add(str);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean n() {
        String language;
        try {
            language = Locale.getDefault().getLanguage();
        } catch (Exception unused) {
            language = "";
        }
        return language.equalsIgnoreCase("ru");
    }

    public static String o0() {
        return on;
    }

    public final void o(Context context) {
        if (TUSDK.isCnSDK()) {
            return;
        }
        if (context instanceof Activity) {
            context = context.getApplicationContext();
        }
        if (this.mn) {
            return;
        }
        this.mn = true;
        List<String> list = this.mm;
        if (!n()) {
            list.add(mo.on.o.o);
        }
        list.add(on);
        o0n.m();
        String strN = m00.n(context, "thinkup_sdk", "tpn_cur_using_domain_key", "");
        if (!TextUtils.isEmpty(strN)) {
            o(list, strN);
        }
        o0m o0mVarN = o0n.m().n();
        if (o0mVarN != null && o0mVarN.getOsDmEntity() != null) {
            TUOsDmEntity osDmEntity = o0mVarN.getOsDmEntity();
            String mainDm = osDmEntity.getMainDm();
            if (!TextUtils.isEmpty(mainDm)) {
                list.clear();
                list.add(mainDm);
                String ruBpDm = osDmEntity.getRuBpDm();
                if (!TextUtils.isEmpty(ruBpDm)) {
                    list.add(ruBpDm);
                }
            }
        }
        oo("initDomain() >>> curUseDomain = ".concat(String.valueOf(strN)));
        if (list.isEmpty()) {
            return;
        }
        this.nn = list.get(0);
        if (TextUtils.isEmpty(this.nn)) {
            return;
        }
        n(this.nn);
    }

    public String n(Context context) {
        String str = this.no > 0 ? mn().get(Long.valueOf(this.no)) : "";
        return TextUtils.isEmpty(str) ? m00.n(context, "thinkup_sdk", oo0.o.mo0, "") : str;
    }

    public Long m(Context context) {
        long jM = this.no;
        if (jM == 0) {
            jM = m00.m(context, "thinkup_sdk", oo0.o.m0m, 0L);
        }
        return Long.valueOf(jM);
    }

    public void m(o0 o0Var, boolean z) {
        if (o0Var == null) {
            return;
        }
        synchronized (this.mo) {
            try {
                if (this.o0o == null) {
                    this.o0o = new ArrayDeque<>();
                }
                this.o0o.addLast(new o(o0Var, z));
            } catch (Throwable th) {
                throw th;
            }
        }
        oo("addDomainRequest() >>> called");
    }

    private static void o(List<String> list) {
        o0m o0mVarN = o0n.m().n();
        if (o0mVarN == null || o0mVarN.getOsDmEntity() == null) {
            return;
        }
        TUOsDmEntity osDmEntity = o0mVarN.getOsDmEntity();
        String mainDm = osDmEntity.getMainDm();
        if (TextUtils.isEmpty(mainDm)) {
            return;
        }
        list.clear();
        list.add(mainDm);
        String ruBpDm = osDmEntity.getRuBpDm();
        if (TextUtils.isEmpty(ruBpDm)) {
            return;
        }
        list.add(ruBpDm);
    }

    public final String o(String str) {
        return o(str, "");
    }

    public final String o(String str, String str2) {
        return TUSDK.isCnSDK() ? str : m(str, o0(str2));
    }

    public synchronized void o(List<String> list, String str, String str2, String str3, int i, String str4, o0 o0Var, AtomicBoolean atomicBoolean) {
        try {
            if (atomicBoolean.get()) {
                oo("handleSwitchDomain() >>> have switch domain.");
                return;
            }
            atomicBoolean.set(true);
            String strO = o(list, str, str2);
            oo("handleSwitchDomain() >>> targetDomain: " + strO + " currentDomain: " + this.nm);
            if (!TextUtils.isEmpty(strO) && str2.equals(this.nm)) {
                n(strO);
                com.thinkup.core.o0.o0.o(o0n.m().on()).n();
                oo.o(this.nn, strO, str3, String.valueOf(m(o0n.m().on())), String.valueOf(i), str4, str2);
                o(o0Var, strO, str2);
                return;
            }
            o(o0Var, this.nm, str2);
        } catch (Throwable unused) {
        }
    }

    private void o(String str, String str2, String str3, int i, String str4) {
        n(str);
        com.thinkup.core.o0.o0.o(o0n.m().on()).n();
        oo.o(this.nn, str, str3, String.valueOf(m(o0n.m().on())), String.valueOf(i), str4, str2);
    }

    private static void o(o0 o0Var, String str, String str2) {
        if (o0Var != null && n(str, str2)) {
            o0Var.o(str);
        }
    }

    private String o(List<String> list, String str, String str2) {
        String str3 = "";
        if (list == null) {
            return "";
        }
        try {
            o(list, str);
            Iterator<String> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (!TextUtils.isEmpty(next) && !next.equals(str2)) {
                    str3 = next;
                    break;
                }
            }
            o(list, str3);
            String strN = n(o0n.m().on());
            if (n() && !TextUtils.isEmpty(strN) && !strN.equals(str2)) {
                list.remove(str2);
            } else if (!TextUtils.isEmpty(str2)) {
                try {
                    int iIndexOf = list.indexOf(str2);
                    if (iIndexOf >= 0 && iIndexOf < list.size() - 1) {
                        list.remove(str2);
                        list.add(str2);
                    } else if (iIndexOf < 0) {
                        list.add(str2);
                    }
                } catch (Throwable unused) {
                }
            }
            oo("getNextDomain() >>> nextDomain = " + str3 + " failedDomain = " + str2);
        } catch (Throwable unused2) {
        }
        return str3;
    }

    private static void o(List<String> list, String str) {
        if (TextUtils.isEmpty(str) || list == null) {
            return;
        }
        try {
            int iIndexOf = list.indexOf(str);
            if (iIndexOf > 0) {
                list.remove(str);
                list.add(0, str);
            } else if (iIndexOf < 0) {
                list.add(0, str);
            }
        } catch (Throwable unused) {
        }
    }

    private void o(String str, String str2, int i, String str3, String str4) {
        oo.o(this.nn, str, str2, String.valueOf(m(o0n.m().on())), String.valueOf(i), str3, str4);
    }

    private void o(List<String> list, String str, Context context) {
        if (list == null) {
            return;
        }
        try {
            list.remove(on);
            String strN = n(context);
            if (!TextUtils.isEmpty(strN) && !strN.equals(str)) {
                list.remove(strN);
            }
            o(list, str);
            oo("replaceCdnDomainInList() >>>> cdnDomain: " + str + " lastCdnDomain: " + strN);
        } catch (Throwable unused) {
        }
    }

    private void o(boolean z, String str, long j, int i) {
        oo.o(this.nn, this.nm, "", String.valueOf(this.no), "", "", "", "1", z ? "1" : "0", str, String.valueOf(j), i);
    }

    private void o(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.no = jCurrentTimeMillis;
        m00.o(context, "thinkup_sdk", oo0.o.m0m, jCurrentTimeMillis);
        mn().put(Long.valueOf(jCurrentTimeMillis), str);
        m00.m(context, "thinkup_sdk", oo0.o.mo0, str);
    }

    public final void o(o0 o0Var) {
        o(o0Var, true);
    }

    public final void o(o0 o0Var, boolean z) {
        boolean z2 = n() && z;
        o(new InterfaceC0546n() { // from class: com.thinkup.core.common.om.n.2
            final /* synthetic */ boolean m;
            final /* synthetic */ o0 o;

            public AnonymousClass2(o0 o0Var2, boolean z22) {
                o0Var = o0Var2;
                z = z22;
            }

            @Override // com.thinkup.core.common.om.n.InterfaceC0546n
            public final void m(String str) {
            }

            @Override // com.thinkup.core.common.om.n.InterfaceC0546n
            public final void o(int i, String str, AdError adError, long j) {
            }

            @Override // com.thinkup.core.common.om.n.InterfaceC0546n
            public final void o(String str) {
                o0 o0Var2 = o0Var;
                if (o0Var2 != null) {
                    o0Var2.o(str);
                }
            }

            @Override // com.thinkup.core.common.om.n.InterfaceC0546n
            public final void o(int i, Object obj, long j) {
                if (!(obj instanceof String) || TextUtils.isEmpty(obj.toString())) {
                    return;
                }
                Context contextOn = o0n.m().on();
                String string = obj.toString();
                n nVar = n.this;
                n.o(nVar, nVar.mm, string, contextOn);
                if (z) {
                    n.this.n(string);
                }
            }
        }, z22);
    }

    private void o(InterfaceC0546n interfaceC0546n, boolean z) {
        String str = this.nm;
        Context contextOn = o0n.m().on();
        if (contextOn != null && !TUSDK.isCnSDK() && o0o.o(contextOn)) {
            m mVar = new m(interfaceC0546n);
            if (!z) {
                mVar.o(str);
            }
            if (this.n0) {
                m(mVar, z);
                return;
            } else {
                com.thinkup.core.common.ooo.m.m.o().n(new Runnable() { // from class: com.thinkup.core.common.om.n.3
                    final /* synthetic */ boolean m;
                    final /* synthetic */ Context n;
                    final /* synthetic */ m o;

                    /* renamed from: com.thinkup.core.common.om.n$3$1 */
                    public class AnonymousClass1 extends com.thinkup.core.common.n0.m {
                        final /* synthetic */ int m;
                        final /* synthetic */ long o;

                        public AnonymousClass1(long jCurrentTimeMillis2, int i) {
                            j = jCurrentTimeMillis2;
                            i = i;
                        }

                        @Override // com.thinkup.core.common.n0.o0o
                        public final void onLoadError(int i, String str, AdError adError) {
                            n.this.n0 = false;
                            n.o(n.this, false, str, System.currentTimeMillis() - j, i);
                            mVar.o(-1, str, null, j);
                            n.oo(n.this);
                        }

                        @Override // com.thinkup.core.common.n0.o0o
                        public final void onLoadFinish(int v, Object v2) {
                            /*
                                this = this;
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                r1 = 0
                                com.thinkup.core.common.om.n.o(r12, r1)
                                java.lang.String r12 = ""
                                boolean r0 = r13 instanceof java.lang.String     // Catch: java.lang.Throwable -> L32
                                if (r0 == 0) goto L40
                                java.lang.String r0 = r13.toString()     // Catch: java.lang.Throwable -> L32
                                boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L32
                                if (r0 != 0) goto L40
                                org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L32
                                java.lang.String r13 = r13.toString()     // Catch: java.lang.Throwable -> L32
                                r0.<init>(r13)     // Catch: java.lang.Throwable -> L32
                                java.lang.String r13 = "code"
                                int r13 = r0.optInt(r13, r1)     // Catch: java.lang.Throwable -> L32
                                if (r13 != 0) goto L35
                                java.lang.String r13 = "data"
                                java.lang.String r13 = r0.optString(r13)     // Catch: java.lang.Throwable -> L32
                                r7 = r12
                                r4 = r13
                                goto L57
                            L32:
                                r0 = move-exception
                                r13 = r0
                                goto L44
                            L35:
                                java.lang.String r0 = "request failed. error code: "
                                java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch: java.lang.Throwable -> L32
                                java.lang.String r13 = r0.concat(r13)     // Catch: java.lang.Throwable -> L32
                                goto L41
                            L40:
                                r13 = r12
                            L41:
                                r4 = r12
                                r7 = r13
                                goto L57
                            L44:
                                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                                java.lang.String r2 = "parse cdn domain error: "
                                r0.<init>(r2)
                                java.lang.String r13 = r13.getMessage()
                                r0.append(r13)
                                java.lang.String r13 = r0.toString()
                                goto L41
                            L57:
                                boolean r12 = android.text.TextUtils.isEmpty(r4)
                                if (r12 != 0) goto L66
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r13 = com.thinkup.core.common.om.n.this
                                android.content.Context r12 = r4
                                com.thinkup.core.common.om.n.o(r13, r12, r4)
                            L66:
                                long r12 = java.lang.System.currentTimeMillis()
                                long r2 = r2
                                long r5 = r12 - r2
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                com.thinkup.core.common.om.n.om(r12)
                                boolean r12 = android.text.TextUtils.isEmpty(r7)
                                if (r12 == 0) goto L8f
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r2 = com.thinkup.core.common.om.n.this
                                r3 = 1
                                int r7 = r4
                                com.thinkup.core.common.om.n.o(r2, r3, r4, r5, r7)
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n$m r12 = r2
                                long r2 = r2
                                r12.o(r1, r4, r2)
                                goto La5
                            L8f:
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                r8 = r5
                                r6 = 0
                                int r10 = r4
                                r5 = r12
                                com.thinkup.core.common.om.n.o(r5, r6, r7, r8, r10)
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n$m r5 = r2
                                r8 = 0
                                long r9 = r2
                                r5.o(r6, r7, r8, r9)
                            La5:
                                com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                com.thinkup.core.common.om.n.oo(r12)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.om.n.AnonymousClass3.AnonymousClass1.onLoadFinish(int, java.lang.Object):void");
                        }
                    }

                    public AnonymousClass3(m mVar2, boolean z2, Context contextOn2) {
                        mVar = mVar2;
                        z = z2;
                        context = contextOn2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        synchronized (n.this.m0) {
                            try {
                                if (n.this.n0) {
                                    n.this.m(mVar, z);
                                    return;
                                }
                                n.this.n0 = true;
                                n nVar = n.this;
                                nVar.no = nVar.m(context).longValue();
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                long j = jCurrentTimeMillis2 - n.this.no;
                                long jOo = n.oo();
                                if (n.this.no > 0 && j < jOo) {
                                    String strN = n.this.n(context);
                                    n.oo("requestDomain() >>> cache valid. cdnDomain: ".concat(String.valueOf(strN)));
                                    if (!TextUtils.isEmpty(strN)) {
                                        n.this.n0 = false;
                                        mVar.m(strN);
                                        n.oo(n.this);
                                        return;
                                    }
                                }
                                n.oo("requestDomain() >>> cache was expired. start request. currentDomain: " + n.this.nm);
                                com.thinkup.core.o0.o oVar = new com.thinkup.core.o0.o(com.thinkup.core.o0.o0.o());
                                oVar.o(new com.thinkup.core.common.n0.m() { // from class: com.thinkup.core.common.om.n.3.1
                                    final /* synthetic */ int m;
                                    final /* synthetic */ long o;

                                    public AnonymousClass1(long jCurrentTimeMillis22, int i) {
                                        j = jCurrentTimeMillis22;
                                        i = i;
                                    }

                                    @Override // com.thinkup.core.common.n0.o0o
                                    public final void onLoadError(int i, String str2, AdError adError) {
                                        n.this.n0 = false;
                                        n.o(n.this, false, str2, System.currentTimeMillis() - j, i);
                                        mVar.o(-1, str2, null, j);
                                        n.oo(n.this);
                                    }

                                    @Override // com.thinkup.core.common.n0.o0o
                                    public final void onLoadFinish(int v, Object v2) {
                                        /*
                                            this = this;
                                            com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                            com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                            r1 = 0
                                            com.thinkup.core.common.om.n.o(r12, r1)
                                            java.lang.String r12 = ""
                                            boolean r0 = r13 instanceof java.lang.String     // Catch: java.lang.Throwable -> L32
                                            if (r0 == 0) goto L40
                                            java.lang.String r0 = r13.toString()     // Catch: java.lang.Throwable -> L32
                                            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L32
                                            if (r0 != 0) goto L40
                                            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L32
                                            java.lang.String r13 = r13.toString()     // Catch: java.lang.Throwable -> L32
                                            r0.<init>(r13)     // Catch: java.lang.Throwable -> L32
                                            java.lang.String r13 = "code"
                                            int r13 = r0.optInt(r13, r1)     // Catch: java.lang.Throwable -> L32
                                            if (r13 != 0) goto L35
                                            java.lang.String r13 = "data"
                                            java.lang.String r13 = r0.optString(r13)     // Catch: java.lang.Throwable -> L32
                                            r7 = r12
                                            r4 = r13
                                            goto L57
                                        L32:
                                            r0 = move-exception
                                            r13 = r0
                                            goto L44
                                        L35:
                                            java.lang.String r0 = "request failed. error code: "
                                            java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch: java.lang.Throwable -> L32
                                            java.lang.String r13 = r0.concat(r13)     // Catch: java.lang.Throwable -> L32
                                            goto L41
                                        L40:
                                            r13 = r12
                                        L41:
                                            r4 = r12
                                            r7 = r13
                                            goto L57
                                        L44:
                                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                                            java.lang.String r2 = "parse cdn domain error: "
                                            r0.<init>(r2)
                                            java.lang.String r13 = r13.getMessage()
                                            r0.append(r13)
                                            java.lang.String r13 = r0.toString()
                                            goto L41
                                        L57:
                                            boolean r12 = android.text.TextUtils.isEmpty(r4)
                                            if (r12 != 0) goto L66
                                            com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                            com.thinkup.core.common.om.n r13 = com.thinkup.core.common.om.n.this
                                            android.content.Context r12 = r4
                                            com.thinkup.core.common.om.n.o(r13, r12, r4)
                                        L66:
                                            long r12 = java.lang.System.currentTimeMillis()
                                            long r2 = r2
                                            long r5 = r12 - r2
                                            com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                            com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                            com.thinkup.core.common.om.n.om(r12)
                                            boolean r12 = android.text.TextUtils.isEmpty(r7)
                                            if (r12 == 0) goto L8f
                                            com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                            com.thinkup.core.common.om.n r2 = com.thinkup.core.common.om.n.this
                                            r3 = 1
                                            int r7 = r4
                                            com.thinkup.core.common.om.n.o(r2, r3, r4, r5, r7)
                                            com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                            com.thinkup.core.common.om.n$m r12 = r2
                                            long r2 = r2
                                            r12.o(r1, r4, r2)
                                            goto La5
                                        L8f:
                                            com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                            com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                            r8 = r5
                                            r6 = 0
                                            int r10 = r4
                                            r5 = r12
                                            com.thinkup.core.common.om.n.o(r5, r6, r7, r8, r10)
                                            com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                            com.thinkup.core.common.om.n$m r5 = r2
                                            r8 = 0
                                            long r9 = r2
                                            r5.o(r6, r7, r8, r9)
                                        La5:
                                            com.thinkup.core.common.om.n$3 r12 = com.thinkup.core.common.om.n.AnonymousClass3.this
                                            com.thinkup.core.common.om.n r12 = com.thinkup.core.common.om.n.this
                                            com.thinkup.core.common.om.n.oo(r12)
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.om.n.AnonymousClass3.AnonymousClass1.onLoadFinish(int, java.lang.Object):void");
                                    }
                                });
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }, 13);
                return;
            }
        }
        interfaceC0546n.o(str);
    }

    public final void o(String str, int i, String str2, o0 o0Var) {
        String host;
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00());
        if ((mVarM == null || TextUtils.isEmpty(mVarM.ooom())) && o0o.o(o0n.m().on())) {
            try {
                host = new URL(str).getHost();
            } catch (Exception e) {
                oo("tryGetDomainFromCdn() >>> failed: " + e.getMessage());
                host = "";
            }
            String str3 = host;
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            List<String> list = this.mm;
            oo("tryGetDomainFromCdn() >>> start isTrying: " + this.n0 + " url: " + str + " failedDomain: " + str3);
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            o((InterfaceC0546n) new InterfaceC0546n() { // from class: com.thinkup.core.common.om.n.1
                final /* synthetic */ String m;
                final /* synthetic */ String n;
                final /* synthetic */ List o;
                final /* synthetic */ int o0;
                final /* synthetic */ o0 om;
                final /* synthetic */ AtomicBoolean on;
                final /* synthetic */ String oo;

                public AnonymousClass1(List list2, String str32, String str4, int i2, String str22, o0 o0Var2, AtomicBoolean atomicBoolean2) {
                    list = list2;
                    str = str32;
                    str = str4;
                    i = i2;
                    str = str22;
                    o0Var = o0Var2;
                    atomicBoolean = atomicBoolean2;
                }

                @Override // com.thinkup.core.common.om.n.InterfaceC0546n
                public final void m(String str4) {
                    n.oo("tryGetDomainFromCdn() >>> onCallbackCached::cacheDomain = ".concat(String.valueOf(str4)));
                    n.this.o(list, str4, str, str, i, str, o0Var, atomicBoolean);
                }

                @Override // com.thinkup.core.common.om.n.InterfaceC0546n
                public final void o(String str4) {
                    n.oo("tryGetDomainFromCdn() >>> onCallback::domain = ".concat(String.valueOf(str4)));
                    n.this.o(list, "", str, str, i, str, o0Var, atomicBoolean);
                }

                @Override // com.thinkup.core.common.om.n.InterfaceC0546n
                public final void o(int i2, String str4, AdError adError, long j) {
                    n.oo("tryGetDomainFromCdn() >>> onCallbackFailed::msg = ".concat(String.valueOf(str4)));
                    n.this.o(list, "", str, str, i, str, o0Var, atomicBoolean);
                }

                @Override // com.thinkup.core.common.om.n.InterfaceC0546n
                public final void o(int i2, Object obj, long j) {
                    n.oo("tryGetDomainFromCdn() >>> onCallbackSucceed::result = ".concat(String.valueOf(obj)));
                    if (!(obj instanceof String) || TextUtils.isEmpty(obj.toString())) {
                        n.this.o(list, "", str, str, i, str, o0Var, atomicBoolean);
                        return;
                    }
                    Context contextOn = o0n.m().on();
                    String string = obj.toString();
                    n.o(n.this, list, string, contextOn);
                    n.this.o(list, string, str, str, i, str, o0Var, atomicBoolean);
                }
            }, true);
            return;
        }
        oo("tryGetDomainFromCdn() >>> not allow switch domain.");
    }

    public static /* synthetic */ void o(n nVar, List list, String str, Context context) {
        if (list != null) {
            try {
                list.remove(on);
                String strN = nVar.n(context);
                if (!TextUtils.isEmpty(strN) && !strN.equals(str)) {
                    list.remove(strN);
                }
                o((List<String>) list, str);
                oo("replaceCdnDomainInList() >>>> cdnDomain: " + str + " lastCdnDomain: " + strN);
            } catch (Throwable unused) {
            }
        }
    }

    public static /* synthetic */ void o(n nVar, Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        nVar.no = jCurrentTimeMillis;
        m00.o(context, "thinkup_sdk", oo0.o.m0m, jCurrentTimeMillis);
        nVar.mn().put(Long.valueOf(jCurrentTimeMillis), str);
        m00.m(context, "thinkup_sdk", oo0.o.mo0, str);
    }

    public static /* synthetic */ void o(n nVar, boolean z, String str, long j, int i) {
        oo.o(nVar.nn, nVar.nm, "", String.valueOf(nVar.no), "", "", "", "1", z ? "1" : "0", str, String.valueOf(j), i);
    }
}
