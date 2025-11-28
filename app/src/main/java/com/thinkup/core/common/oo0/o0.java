package com.thinkup.core.common.oo0;

import android.content.Context;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.n0.o0.o0;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.on.o0n;
import com.thinkup.core.common.ooo.m00;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o0 {
    private static volatile o0 m;
    private Context m0;
    private AtomicInteger mm;
    private File mo;
    private final String o = "Agent";
    private int n = 5;
    private int o0 = 10;
    private long oo = 1800000;
    private String om = "";
    private String on = "";
    private boolean mn = false;
    private String n0 = "";
    private o0o no = new o0o() { // from class: com.thinkup.core.common.oo0.o0.1
        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadCanceled(int i) {
            o0.o(o0.this);
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadError(int i, String str, AdError adError) {
            o0.o(o0.this);
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadFinish(int i, Object obj) {
            try {
                o0.this.o(((Integer) obj).intValue());
                o0.o(o0.this);
                m00.o(o0.this.m0, oo0.m.o, "LOG_SEND_TIME", System.currentTimeMillis());
            } catch (Throwable unused) {
                o0.o(o0.this);
            }
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadStart(int i) {
        }
    };
    private o0.o nm = new o0.o() { // from class: com.thinkup.core.common.oo0.o0.2
        @Override // com.thinkup.core.common.n0.o0.o0.o
        public final void o(Object obj) {
            if (obj instanceof com.thinkup.core.common.n0.o0.o) {
                o0.this.o(((com.thinkup.core.common.n0.o0.o) obj).m());
                o0.o(o0.this);
                m00.o(o0.this.m0, oo0.m.o, "LOG_SEND_TIME", System.currentTimeMillis());
            }
        }

        @Override // com.thinkup.core.common.n0.o0.o0.o
        public final void o(Throwable th) {
            o0.o(o0.this);
        }
    };
    private Object nn = new Object();

    private o0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void n() {
        BufferedReader bufferedReader;
        String line;
        int iOptInt;
        long j;
        this.mn = true;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(this.mo));
            } catch (Error unused) {
            } catch (Exception unused2) {
            } catch (OutOfMemoryError | StackOverflowError unused3) {
            }
            try {
                try {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int i = 0;
                    while (i < this.o0 && (line = bufferedReader.readLine()) != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(line);
                            try {
                                iOptInt = jSONObject.optInt(o0n.o, 0);
                                try {
                                    j = Long.parseLong(jSONObject.optString("timestamp"));
                                } catch (Throwable unused4) {
                                }
                            } catch (Throwable unused5) {
                                iOptInt = 0;
                            }
                            boolean z = j > 0 && System.currentTimeMillis() - j > com.thinkup.core.o0.m0.om;
                            if (iOptInt > 5 || z) {
                                arrayList2.add(jSONObject.toString());
                            } else {
                                jSONObject.put(o0n.o, iOptInt + 1);
                                arrayList.add(jSONObject.toString());
                            }
                        } catch (Throwable unused6) {
                        }
                        i++;
                    }
                    bufferedReader.close();
                    if (i == 0) {
                        this.mn = false;
                        try {
                            bufferedReader.close();
                            return;
                        } catch (Exception unused7) {
                            return;
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        o(arrayList2.size());
                        n();
                        try {
                            bufferedReader.close();
                            return;
                        } catch (Exception unused8) {
                            return;
                        }
                    }
                    o(arrayList);
                    com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
                    if (mVarM == null) {
                        new com.thinkup.core.common.n0.o0(this.m0, 0, arrayList).o(0, this.no);
                    } else if (mVarM.m0o() != 1) {
                        new com.thinkup.core.common.n0.o0(this.m0, mVarM.m0o(), arrayList).o(0, this.no);
                    } else {
                        com.thinkup.core.common.n0.o0.o oVar = new com.thinkup.core.common.n0.o0.o(arrayList);
                        oVar.o(1, mVarM.m00());
                        oVar.o(this.nm);
                    }
                    try {
                        bufferedReader.close();
                    } catch (Exception unused9) {
                    }
                } catch (Error unused10) {
                    bufferedReader2 = bufferedReader;
                    this.mn = false;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (Exception unused11) {
                        }
                    }
                } catch (Exception unused12) {
                    bufferedReader2 = bufferedReader;
                    this.mn = false;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (Exception unused13) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (Exception unused14) {
                        }
                    }
                    throw th;
                }
            } catch (OutOfMemoryError | StackOverflowError unused15) {
                bufferedReader2 = bufferedReader;
                this.mn = false;
                System.gc();
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception unused16) {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static /* synthetic */ boolean o(o0 o0Var) {
        o0Var.mn = false;
        return false;
    }

    public final void m() {
        if (this.m0 != null && com.thinkup.core.common.n.o0n.m().o() && com.thinkup.core.common.ooo.o0o.o(this.m0)) {
            com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.common.oo0.o0.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (o0.this.m0 == null) {
                            return;
                        }
                        if ((System.currentTimeMillis() - m00.m(o0.this.m0, oo0.m.o, "LOG_SEND_TIME", 0L) > o0.this.oo || (o0.this.mm != null && o0.this.mm.get() >= o0.this.n)) && !o0.this.mn && o0.this.mm != null && o0.this.mm.get() > 0) {
                            o0.this.n();
                        }
                    } catch (Throwable unused) {
                    }
                }
            }, 13);
        }
    }

    public static o0 o() {
        if (m == null) {
            synchronized (o0.class) {
                try {
                    if (m == null) {
                        m = new o0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef A[Catch: all -> 0x0097, Error -> 0x0139, OutOfMemoryError | StackOverflowError -> 0x0143, OutOfMemoryError | StackOverflowError -> 0x0143, Exception -> 0x015c, TryCatch #0 {OutOfMemoryError | StackOverflowError -> 0x0143, blocks: (B:10:0x001c, B:12:0x007a, B:14:0x008d, B:17:0x009a, B:19:0x00a2, B:29:0x00d6, B:29:0x00d6, B:39:0x00eb, B:39:0x00eb, B:41:0x00ef, B:41:0x00ef, B:42:0x00f6, B:42:0x00f6, B:44:0x0108, B:44:0x0108, B:46:0x010f, B:46:0x010f, B:48:0x011f, B:48:0x011f, B:50:0x0126, B:50:0x0126, B:49:0x0124, B:49:0x0124, B:45:0x010d, B:45:0x010d, B:35:0x00e2, B:35:0x00e2, B:36:0x00e5, B:36:0x00e5, B:38:0x00e8, B:38:0x00e8), top: B:81:0x001c, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0108 A[Catch: all -> 0x0097, Error -> 0x0139, OutOfMemoryError | StackOverflowError -> 0x0143, OutOfMemoryError | StackOverflowError -> 0x0143, Exception -> 0x015c, TryCatch #0 {OutOfMemoryError | StackOverflowError -> 0x0143, blocks: (B:10:0x001c, B:12:0x007a, B:14:0x008d, B:17:0x009a, B:19:0x00a2, B:29:0x00d6, B:29:0x00d6, B:39:0x00eb, B:39:0x00eb, B:41:0x00ef, B:41:0x00ef, B:42:0x00f6, B:42:0x00f6, B:44:0x0108, B:44:0x0108, B:46:0x010f, B:46:0x010f, B:48:0x011f, B:48:0x011f, B:50:0x0126, B:50:0x0126, B:49:0x0124, B:49:0x0124, B:45:0x010d, B:45:0x010d, B:35:0x00e2, B:35:0x00e2, B:36:0x00e5, B:36:0x00e5, B:38:0x00e8, B:38:0x00e8), top: B:81:0x001c, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010d A[Catch: all -> 0x0097, Error -> 0x0139, OutOfMemoryError | StackOverflowError -> 0x0143, OutOfMemoryError | StackOverflowError -> 0x0143, Exception -> 0x015c, TryCatch #0 {OutOfMemoryError | StackOverflowError -> 0x0143, blocks: (B:10:0x001c, B:12:0x007a, B:14:0x008d, B:17:0x009a, B:19:0x00a2, B:29:0x00d6, B:29:0x00d6, B:39:0x00eb, B:39:0x00eb, B:41:0x00ef, B:41:0x00ef, B:42:0x00f6, B:42:0x00f6, B:44:0x0108, B:44:0x0108, B:46:0x010f, B:46:0x010f, B:48:0x011f, B:48:0x011f, B:50:0x0126, B:50:0x0126, B:49:0x0124, B:49:0x0124, B:45:0x010d, B:45:0x010d, B:35:0x00e2, B:35:0x00e2, B:36:0x00e5, B:36:0x00e5, B:38:0x00e8, B:38:0x00e8), top: B:81:0x001c, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011f A[Catch: all -> 0x0097, Error -> 0x0139, OutOfMemoryError | StackOverflowError -> 0x0143, OutOfMemoryError | StackOverflowError -> 0x0143, Exception -> 0x015c, TryCatch #0 {OutOfMemoryError | StackOverflowError -> 0x0143, blocks: (B:10:0x001c, B:12:0x007a, B:14:0x008d, B:17:0x009a, B:19:0x00a2, B:29:0x00d6, B:29:0x00d6, B:39:0x00eb, B:39:0x00eb, B:41:0x00ef, B:41:0x00ef, B:42:0x00f6, B:42:0x00f6, B:44:0x0108, B:44:0x0108, B:46:0x010f, B:46:0x010f, B:48:0x011f, B:48:0x011f, B:50:0x0126, B:50:0x0126, B:49:0x0124, B:49:0x0124, B:45:0x010d, B:45:0x010d, B:35:0x00e2, B:35:0x00e2, B:36:0x00e5, B:36:0x00e5, B:38:0x00e8, B:38:0x00e8), top: B:81:0x001c, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0124 A[Catch: all -> 0x0097, Error -> 0x0139, OutOfMemoryError | StackOverflowError -> 0x0143, OutOfMemoryError | StackOverflowError -> 0x0143, Exception -> 0x015c, TryCatch #0 {OutOfMemoryError | StackOverflowError -> 0x0143, blocks: (B:10:0x001c, B:12:0x007a, B:14:0x008d, B:17:0x009a, B:19:0x00a2, B:29:0x00d6, B:29:0x00d6, B:39:0x00eb, B:39:0x00eb, B:41:0x00ef, B:41:0x00ef, B:42:0x00f6, B:42:0x00f6, B:44:0x0108, B:44:0x0108, B:46:0x010f, B:46:0x010f, B:48:0x011f, B:48:0x011f, B:50:0x0126, B:50:0x0126, B:49:0x0124, B:49:0x0124, B:45:0x010d, B:45:0x010d, B:35:0x00e2, B:35:0x00e2, B:36:0x00e5, B:36:0x00e5, B:38:0x00e8, B:38:0x00e8), top: B:81:0x001c, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012f A[Catch: all -> 0x0137, TryCatch #5 {all -> 0x0137, blocks: (B:4:0x0003, B:8:0x000b, B:51:0x012b, B:53:0x012f, B:54:0x0134, B:72:0x0166, B:65:0x0150, B:67:0x0154, B:68:0x015b, B:57:0x0139, B:59:0x013d, B:62:0x0146, B:64:0x014a, B:69:0x015c, B:71:0x0160, B:74:0x0168, B:10:0x001c, B:12:0x007a, B:14:0x008d, B:17:0x009a, B:19:0x00a2, B:29:0x00d6, B:39:0x00eb, B:41:0x00ef, B:42:0x00f6, B:44:0x0108, B:46:0x010f, B:48:0x011f, B:50:0x0126, B:49:0x0124, B:45:0x010d, B:35:0x00e2, B:36:0x00e5, B:38:0x00e8, B:61:0x0143), top: B:85:0x0003, inners: #4, #11 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(android.content.Context r8) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oo0.o0.o(android.content.Context):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
    
        if (r0 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0085, code lost:
    
        if (r0 == null) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void o(com.thinkup.core.common.on.o0n r5, boolean r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.io.File r0 = r4.mo     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto Ld
            java.util.concurrent.atomic.AtomicInteger r0 = r4.mm     // Catch: java.lang.Throwable -> La
            if (r0 != 0) goto L18
            goto Ld
        La:
            r5 = move-exception
            goto L98
        Ld:
            com.thinkup.core.common.n.o0n r0 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Throwable -> La
            android.content.Context r0 = r0.on()     // Catch: java.lang.Throwable -> La
            r4.o(r0)     // Catch: java.lang.Throwable -> La
        L18:
            java.io.File r0 = r4.mo     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto L96
            java.util.concurrent.atomic.AtomicInteger r0 = r4.mm     // Catch: java.lang.Throwable -> La
            if (r0 != 0) goto L22
            goto L96
        L22:
            android.content.Context r0 = r4.m0     // Catch: java.lang.Throwable -> La
            com.thinkup.core.o0.o0 r0 = com.thinkup.core.o0.o0.o(r0)     // Catch: java.lang.Throwable -> La
            java.lang.String r1 = r4.n0     // Catch: java.lang.Throwable -> La
            com.thinkup.core.o0.m r0 = r0.m(r1)     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto L49
            int r1 = r0.o0on()     // Catch: java.lang.Throwable -> La
            if (r1 == 0) goto L3b
            int r1 = r0.o0on()     // Catch: java.lang.Throwable -> La
            goto L3d
        L3b:
            int r1 = r4.n     // Catch: java.lang.Throwable -> La
        L3d:
            r4.n = r1     // Catch: java.lang.Throwable -> La
            int r1 = r1 * 2
            r4.o0 = r1     // Catch: java.lang.Throwable -> La
            long r0 = r0.o0mo()     // Catch: java.lang.Throwable -> La
            r4.oo = r0     // Catch: java.lang.Throwable -> La
        L49:
            r0 = 0
            org.json.JSONObject r5 = r5.o()     // Catch: java.lang.Throwable -> L7a java.lang.Error -> L7c java.lang.Throwable -> L82 java.lang.Exception -> L8e
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L7a java.lang.Error -> L7c java.lang.Throwable -> L82 java.lang.Exception -> L8e
            java.io.FileWriter r1 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L7a java.lang.Error -> L7c java.lang.Throwable -> L82 java.lang.Exception -> L8e
            java.io.File r2 = r4.mo     // Catch: java.lang.Throwable -> L7a java.lang.Error -> L7c java.lang.Throwable -> L82 java.lang.Exception -> L8e
            r3 = 1
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L7a java.lang.Error -> L7c java.lang.Throwable -> L82 java.lang.Exception -> L8e
            r1.append(r5)     // Catch: java.lang.Throwable -> L71 java.lang.Error -> L74 java.lang.Throwable -> L76 java.lang.Exception -> L78
            java.lang.String r5 = "\n"
            r1.append(r5)     // Catch: java.lang.Throwable -> L71 java.lang.Error -> L74 java.lang.Throwable -> L76 java.lang.Exception -> L78
            r1.flush()     // Catch: java.lang.Throwable -> L71 java.lang.Error -> L74 java.lang.Throwable -> L76 java.lang.Exception -> L78
            r1.close()     // Catch: java.lang.Throwable -> L71 java.lang.Error -> L74 java.lang.Throwable -> L76 java.lang.Exception -> L78
            java.util.concurrent.atomic.AtomicInteger r5 = r4.mm     // Catch: java.lang.Throwable -> L71 java.lang.Error -> L74 java.lang.Throwable -> L76 java.lang.Exception -> L78
            r5.incrementAndGet()     // Catch: java.lang.Throwable -> L71 java.lang.Error -> L74 java.lang.Throwable -> L76 java.lang.Exception -> L78
            r1.close()     // Catch: java.lang.Throwable -> La java.io.IOException -> L91
            goto L91
        L71:
            r5 = move-exception
            r0 = r1
            goto L88
        L74:
            r0 = r1
            goto L7c
        L76:
            r0 = r1
            goto L82
        L78:
            r0 = r1
            goto L8e
        L7a:
            r5 = move-exception
            goto L88
        L7c:
            if (r0 == 0) goto L91
        L7e:
            r0.close()     // Catch: java.lang.Throwable -> La java.io.IOException -> L91
            goto L91
        L82:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L91
            goto L7e
        L88:
            if (r0 == 0) goto L8d
            r0.close()     // Catch: java.lang.Throwable -> La java.io.IOException -> L8d
        L8d:
            throw r5     // Catch: java.lang.Throwable -> La
        L8e:
            if (r0 == 0) goto L91
            goto L7e
        L91:
            r4.o(r6)     // Catch: java.lang.Throwable -> La
            monitor-exit(r4)
            return
        L96:
            monitor-exit(r4)
            return
        L98:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oo0.o0.o(com.thinkup.core.common.on.o0n, boolean):void");
    }

    private synchronized void o(boolean z) {
        BufferedReader bufferedReader;
        String line;
        AtomicInteger atomicInteger;
        try {
            if (this.m0 == null) {
                return;
            }
            if (com.thinkup.core.common.n.o0n.m().o()) {
                if (this.mn || (!z && ((atomicInteger = this.mm) == null || atomicInteger.get() < this.n))) {
                    return;
                }
                this.mn = true;
                BufferedReader bufferedReader2 = null;
                try {
                    try {
                        bufferedReader = new BufferedReader(new FileReader(this.mo));
                    } catch (Exception unused) {
                    } catch (OutOfMemoryError | StackOverflowError unused2) {
                    } catch (Throwable unused3) {
                    }
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < this.o0 && (line = bufferedReader.readLine()) != null; i++) {
                            arrayList.add(line);
                        }
                        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
                        if (mVarM != null) {
                            if (mVarM.m0o() != 1) {
                                new com.thinkup.core.common.n0.o0(this.m0, mVarM.m0o(), arrayList).o(0, this.no);
                            } else {
                                com.thinkup.core.common.n0.o0.o oVar = new com.thinkup.core.common.n0.o0.o(arrayList);
                                oVar.o(1, mVarM.m00());
                                oVar.o(this.nm);
                            }
                        } else {
                            new com.thinkup.core.common.n0.o0(this.m0, 0, arrayList).o(0, this.no);
                        }
                        try {
                            bufferedReader.close();
                        } catch (Exception unused4) {
                        }
                    } catch (Exception unused5) {
                        bufferedReader2 = bufferedReader;
                        this.mn = false;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (Exception unused6) {
                            }
                        }
                    } catch (OutOfMemoryError | StackOverflowError unused7) {
                        bufferedReader2 = bufferedReader;
                        this.mn = false;
                        System.gc();
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (Exception unused8) {
                            }
                        }
                    } catch (Throwable unused9) {
                        bufferedReader2 = bufferedReader;
                        this.mn = false;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (Exception unused10) {
                            }
                        }
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            bufferedReader2.close();
                        } catch (Exception unused11) {
                        }
                    }
                    throw th;
                }
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(int i) {
        File file;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            file = new File(this.on);
            if (!file.exists()) {
                file.createNewFile();
            }
            bufferedReader = new BufferedReader(new FileReader(this.mo));
        } catch (Exception unused) {
        } catch (OutOfMemoryError | StackOverflowError unused2) {
        } catch (Error unused3) {
        } catch (Throwable unused4) {
        }
        try {
            FileWriter fileWriter = new FileWriter(file);
            int i2 = 0;
            int i3 = 0;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                i3++;
                if (i3 > i) {
                    fileWriter.append((CharSequence) line);
                    fileWriter.append((CharSequence) "\n");
                }
            }
            fileWriter.flush();
            fileWriter.close();
            bufferedReader.close();
            AtomicInteger atomicInteger = this.mm;
            if (atomicInteger.get() - i >= 0) {
                i2 = this.mm.get() - i;
            }
            atomicInteger.set(i2);
            this.mo.delete();
            file.renameTo(this.mo);
            try {
                bufferedReader.close();
            } catch (IOException unused5) {
            }
        } catch (Error unused6) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused7) {
                }
            }
        } catch (Exception unused8) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused9) {
                }
            }
        } catch (OutOfMemoryError | StackOverflowError unused10) {
            bufferedReader2 = bufferedReader;
            try {
                System.gc();
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused11) {
                    }
                }
            } catch (Throwable th) {
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused12) {
                    }
                }
                throw th;
            }
        } catch (Throwable unused13) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused14) {
                }
            }
        }
    }

    private synchronized void o(List<String> list) {
        BufferedWriter bufferedWriter;
        if (this.mo != null && !list.isEmpty()) {
            int size = list.size();
            list.size();
            BufferedReader bufferedReader = null;
            try {
                File file = new File(this.on);
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.mo));
                try {
                    bufferedWriter = new BufferedWriter(new FileWriter(file));
                    for (int i = 0; i < size; i++) {
                        try {
                            if (bufferedReader2.readLine() == null) {
                                break;
                            }
                        } catch (Throwable unused) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable unused2) {
                                    return;
                                }
                            }
                            if (bufferedWriter != null) {
                                bufferedWriter.close();
                            }
                            return;
                        }
                    }
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        bufferedWriter.write(it.next());
                        bufferedWriter.newLine();
                    }
                    while (true) {
                        String line = bufferedReader2.readLine();
                        if (line != null) {
                            bufferedWriter.write(line);
                            bufferedWriter.newLine();
                        } else {
                            try {
                                break;
                            } catch (Throwable unused3) {
                            }
                        }
                    }
                    bufferedReader2.close();
                    bufferedWriter.close();
                    this.mo.delete();
                    file.renameTo(this.mo);
                    try {
                        bufferedReader2.close();
                        bufferedWriter.close();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    bufferedWriter = null;
                }
            } catch (Throwable unused6) {
                bufferedWriter = null;
            }
        }
    }
}
