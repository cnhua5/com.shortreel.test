package com.thinkup.core.common.o;

import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o0.o0m;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class nn {
    private static volatile nn m;
    private long om;
    final String o = nn.class.getSimpleName();
    private volatile boolean oo = false;
    private long on = 0;
    private o0m n = o0m.o(com.thinkup.core.common.o0.oo.o(o0n.m().on()));
    private Map<String, Integer> o0 = new HashMap();

    /* renamed from: com.thinkup.core.common.o.nn$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                nn.this.oo = true;
                new ArrayList();
                nn nnVar = nn.this;
                nnVar.on = nnVar.n.o();
                long unused = nn.this.on;
                long unused2 = nn.this.om;
                long unused3 = nn.this.on;
                long unused4 = nn.this.om;
                if (nn.this.on > nn.this.om) {
                    List<nm> listM = nn.this.n.m();
                    listM.size();
                    for (nm nmVar : listM) {
                        try {
                            File file = new File(nmVar.m());
                            if (file.exists()) {
                                file.delete();
                            }
                        } catch (Throwable unused5) {
                        }
                        try {
                            if (!TextUtils.isEmpty(nmVar.o())) {
                                String strO = nmVar.o();
                                nn.this.o0.remove(strO);
                                com.thinkup.core.common.res.m.n.o().m(strO);
                            }
                        } catch (Throwable unused6) {
                        }
                    }
                }
            } catch (Throwable unused7) {
            }
            nn.this.oo = false;
        }
    }

    /* renamed from: com.thinkup.core.common.o.nn$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ nm o;

        public AnonymousClass2(nm nmVar) {
            this.o = nmVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                File file = new File(this.o.m());
                if (file.exists()) {
                    file.delete();
                }
            } catch (Throwable unused) {
            }
            nn.this.n.n(this.o.o());
        }
    }

    /* renamed from: com.thinkup.core.common.o.nn$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ long n;
        final /* synthetic */ String o;
        final /* synthetic */ long o0;
        final /* synthetic */ int oo;

        public AnonymousClass3(String str, String str2, long j, long j2, int i) {
            str = str;
            str = str2;
            j = j;
            j = j2;
            i = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            nn.this.n.o(str, str, j, j, i);
        }
    }

    private nn() {
        this.om = 209715200L;
        this.om = o0n.m().o0(4);
    }

    public final void oo() {
        this.om = o0n.m().o0(4);
    }

    public final void m() {
        if (this.oo) {
            return;
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.o.nn.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    nn.this.oo = true;
                    new ArrayList();
                    nn nnVar = nn.this;
                    nnVar.on = nnVar.n.o();
                    long unused = nn.this.on;
                    long unused2 = nn.this.om;
                    long unused3 = nn.this.on;
                    long unused4 = nn.this.om;
                    if (nn.this.on > nn.this.om) {
                        List<nm> listM = nn.this.n.m();
                        listM.size();
                        for (nm nmVar : listM) {
                            try {
                                File file = new File(nmVar.m());
                                if (file.exists()) {
                                    file.delete();
                                }
                            } catch (Throwable unused5) {
                            }
                            try {
                                if (!TextUtils.isEmpty(nmVar.o())) {
                                    String strO = nmVar.o();
                                    nn.this.o0.remove(strO);
                                    com.thinkup.core.common.res.m.n.o().m(strO);
                                }
                            } catch (Throwable unused6) {
                            }
                        }
                    }
                } catch (Throwable unused7) {
                }
                nn.this.oo = false;
            }
        }, 13);
    }

    public final long n() {
        return this.om;
    }

    public final long o0() {
        return this.on;
    }

    private synchronized int m(String str) {
        if (this.o0.containsKey(str) && this.o0.get(str) != null) {
            return this.o0.get(str).intValue();
        }
        nm nmVarO = this.n.o(str);
        if (nmVarO == null || nmVarO.n() <= 0) {
            return 0;
        }
        File file = new File(nmVarO.m());
        if (file.exists() && file.length() >= nmVarO.oo()) {
            this.o0.put(str, Integer.valueOf(nmVarO.n()));
            this.n.m(str);
            return nmVarO.n();
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new AnonymousClass2(nmVarO), 2);
        return 0;
    }

    public static nn o() {
        if (m == null) {
            synchronized (nn.class) {
                try {
                    if (m == null) {
                        m = new nn();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private void o(nm nmVar) {
        if (nmVar == null) {
            return;
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new AnonymousClass2(nmVar), 2);
    }

    public final void o(String str, String str2, long j, long j2, int i, boolean z) {
        this.o0.put(str, Integer.valueOf(i));
        if (z) {
            o(str, str2, j, j2, i);
        }
    }

    public final void o(String str, String str2, long j, long j2, int i) {
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.o.nn.3
            final /* synthetic */ String m;
            final /* synthetic */ long n;
            final /* synthetic */ String o;
            final /* synthetic */ long o0;
            final /* synthetic */ int oo;

            public AnonymousClass3(String str3, String str22, long j3, long j22, int i2) {
                str = str3;
                str = str22;
                j = j3;
                j = j22;
                i = i2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                nn.this.n.o(str, str, j, j, i);
            }
        }, 13);
    }

    public final nm o(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.n.o(str);
    }

    public final synchronized boolean o(String str, int i) {
        return m(str) >= i;
    }
}
