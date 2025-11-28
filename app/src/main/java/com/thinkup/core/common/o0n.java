package com.thinkup.core.common;

import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.on.nom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class o0n {
    private static volatile o0n m = null;
    public static final String o = "o0n";
    private Map<String, nom> n;
    private List<nom> o0;
    private final int om = 5;
    private final int on = 500;
    private List<String> oo = Collections.synchronizedList(new ArrayList(8));

    private o0n() {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:11:0x002a, B:13:0x002e, B:16:0x0038, B:18:0x003c, B:10:0x0027, B:3:0x0001, B:5:0x0005, B:7:0x0009), top: B:23:0x0001, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:11:0x002a, B:13:0x002e, B:16:0x0038, B:18:0x003c, B:10:0x0027, B:3:0x0001, B:5:0x0005, B:7:0x0009), top: B:23:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void n() {
        /*
            r2 = this;
            monitor-enter(r2)
            java.util.Map<java.lang.String, com.thinkup.core.common.on.nom> r0 = r2.n     // Catch: java.lang.Throwable -> L26
            if (r0 != 0) goto L2a
            java.util.List<com.thinkup.core.common.on.nom> r0 = r2.o0     // Catch: java.lang.Throwable -> L26
            if (r0 != 0) goto L2a
            com.thinkup.core.common.n.o0n r0 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Throwable -> L26
            android.content.Context r0 = r0.on()     // Catch: java.lang.Throwable -> L26
            com.thinkup.core.common.o0.oo r0 = com.thinkup.core.common.o0.oo.o(r0)     // Catch: java.lang.Throwable -> L26
            com.thinkup.core.common.o0.nm r0 = com.thinkup.core.common.o0.nm.o(r0)     // Catch: java.lang.Throwable -> L26
            com.thinkup.core.common.o0.nm$o r0 = r0.o()     // Catch: java.lang.Throwable -> L26
            java.util.Map<java.lang.String, com.thinkup.core.common.on.nom> r1 = r0.m     // Catch: java.lang.Throwable -> L26
            r2.n = r1     // Catch: java.lang.Throwable -> L26
            java.util.List<com.thinkup.core.common.on.nom> r0 = r0.o     // Catch: java.lang.Throwable -> L26
            r2.o0 = r0     // Catch: java.lang.Throwable -> L26
            goto L2a
        L26:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L36
        L2a:
            java.util.Map<java.lang.String, com.thinkup.core.common.on.nom> r0 = r2.n     // Catch: java.lang.Throwable -> L36
            if (r0 != 0) goto L38
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap     // Catch: java.lang.Throwable -> L36
            r0.<init>()     // Catch: java.lang.Throwable -> L36
            r2.n = r0     // Catch: java.lang.Throwable -> L36
            goto L38
        L36:
            r0 = move-exception
            goto L49
        L38:
            java.util.List<com.thinkup.core.common.on.nom> r0 = r2.o0     // Catch: java.lang.Throwable -> L36
            if (r0 != 0) goto L47
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L36
            r0.<init>()     // Catch: java.lang.Throwable -> L36
            java.util.List r0 = java.util.Collections.synchronizedList(r0)     // Catch: java.lang.Throwable -> L36
            r2.o0 = r0     // Catch: java.lang.Throwable -> L36
        L47:
            monitor-exit(r2)
            return
        L49:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0n.n():void");
    }

    public static boolean o(int i) {
        boolean z;
        switch (i) {
            case -1003:
            case -1002:
            case -1001:
            case -1000:
                z = true;
                break;
            default:
                z = false;
                break;
        }
        if (z || ((i < -99 || i >= 200) && i < 400)) {
            return z;
        }
        return true;
    }

    public final synchronized void m() {
        try {
            n();
            List<nom> listSynchronizedList = this.o0 != null ? Collections.synchronizedList(new ArrayList(this.o0)) : null;
            if (listSynchronizedList != null && listSynchronizedList.size() > 0) {
                for (nom nomVar : listSynchronizedList) {
                    nomVar.o();
                    o(nomVar, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static o0n o() {
        if (m == null) {
            synchronized (o0n.class) {
                try {
                    if (m == null) {
                        m = new o0n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final synchronized void o(String str, String str2, long j) {
        nom nomVar = new nom();
        nomVar.m = 2;
        nomVar.o0 = str;
        nomVar.n = str2;
        nomVar.om = j;
        nomVar.o();
        o(nomVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void m(nom nomVar) {
        try {
            if (TextUtils.isEmpty(nomVar.o) && this.n != null && this.o0 != null) {
                nomVar.oo = System.currentTimeMillis();
                String strO = com.thinkup.core.common.ooo.nn.o(nomVar.o0 + nomVar.oo);
                nomVar.o = strO;
                this.n.put(strO, nomVar);
                this.o0.add(nomVar);
            }
            nomVar.o();
            com.thinkup.core.common.o0.nm.o(com.thinkup.core.common.o0.oo.o(com.thinkup.core.common.n.o0n.m().on())).o(nomVar);
            List<nom> list = this.o0;
            if (list != null && list.size() > 500) {
                nom nomVar2 = this.o0.get(0);
                nomVar.o();
                this.oo.remove(nomVar.o);
                o(nomVar2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void o(final nom nomVar, final boolean z) {
        if (System.currentTimeMillis() > nomVar.om) {
            nomVar.o();
            this.oo.remove(nomVar.o);
            if (z) {
                o(nomVar);
            }
            return;
        }
        if (this.oo.contains(nomVar.o)) {
            nomVar.o();
            return;
        }
        this.oo.add(nomVar.o);
        if (z) {
            int i = nomVar.on + 1;
            nomVar.on = i;
            if (i >= 5) {
                nomVar.o();
                o(nomVar);
            } else {
                m(nomVar);
            }
        } else {
            int i2 = nomVar.on + 1;
            nomVar.on = i2;
            if (i2 >= 5) {
                nomVar.o();
                this.oo.remove(nomVar.o);
                return;
            }
        }
        nomVar.o();
        new com.thinkup.core.common.n0.oo0(nomVar).o(0, new com.thinkup.core.common.n0.o0o() { // from class: com.thinkup.core.common.o0n.1
            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadCanceled(int i3) {
                synchronized (o0n.this) {
                    o0n.this.oo.remove(nomVar.o);
                }
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadError(int i3, String str, AdError adError) {
                String str2 = o0n.o;
                nomVar.o();
                synchronized (o0n.this) {
                    try {
                        o0n.this.oo.remove(nomVar.o);
                        if (!z) {
                            o0n.this.m(nomVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadFinish(int i3, Object obj) {
                String str = o0n.o;
                nomVar.o();
                synchronized (o0n.this) {
                    try {
                        o0n.this.oo.remove(nomVar.o);
                        if (z) {
                            o0n.this.o(nomVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadStart(int i3) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(nom nomVar) {
        try {
            nomVar.o();
            Map<String, nom> map = this.n;
            if (map != null) {
                map.remove(nomVar.o);
            }
            List<nom> list = this.o0;
            if (list != null) {
                list.remove(nomVar);
            }
            com.thinkup.core.common.o0.nm.o(com.thinkup.core.common.o0.oo.o(com.thinkup.core.common.n.o0n.m().on())).m(nomVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
