package com.thinkup.expressad.mbbanner.o.o0;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.thinkup.expressad.foundation.m0.n0;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.mbbanner.o.m.oo;
import com.thinkup.expressad.mbbanner.o.n.o0;
import com.thinkup.expressad.mbbanner.o.n.om;
import com.thinkup.expressad.videocommon.m.on;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes7.dex */
public class m {
    private static final String o = "m";
    private Context m;
    private oo o0;
    private com.thinkup.expressad.mbbanner.o.n.m om;
    private o0 on;
    private com.thinkup.expressad.mbbanner.o.oo.o oo;
    private int n = 0;
    private volatile boolean m0 = false;
    private Timer mo = new Timer();
    private volatile List<String> mm = new ArrayList();
    private volatile boolean mn = false;
    private volatile boolean n0 = false;
    private volatile boolean no = false;
    private String nm = "";

    /* renamed from: com.thinkup.expressad.mbbanner.o.o0.m$1, reason: invalid class name */
    public class AnonymousClass1 extends TimerTask {
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 m;
        final /* synthetic */ String o;

        public AnonymousClass1(String str, com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.o = str;
            this.m = o0Var;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            if (m.this.m0) {
                return;
            }
            m.m(m.this);
            m.this.o(this.o, -1, "", false, this.m);
        }
    }

    /* renamed from: com.thinkup.expressad.mbbanner.o.o0.m$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ com.thinkup.expressad.foundation.o0.oo o;

        public AnonymousClass2(com.thinkup.expressad.foundation.o0.oo ooVar) {
            this.o = ooVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList<com.thinkup.expressad.foundation.o0.o0> arrayList;
            String unused = m.o;
            com.thinkup.expressad.foundation.o0.oo ooVar = this.o;
            if (ooVar != null && (arrayList = ooVar.moo) != null && arrayList.size() > 0) {
                Context unused2 = m.this.m;
                com.thinkup.expressad.mbbanner.o.oo.m.o();
            }
            String unused3 = m.o;
        }
    }

    public m(Context context, oo ooVar, com.thinkup.expressad.mbbanner.o.n.m mVar, com.thinkup.expressad.mbbanner.o.oo.o oVar) {
        this.m = context.getApplicationContext();
        this.o0 = ooVar;
        this.om = mVar;
        this.oo = oVar;
    }

    public static /* synthetic */ boolean m(m mVar) {
        mVar.m0 = true;
        return true;
    }

    public static class o implements com.thinkup.expressad.foundation.on.o0.n {
        private String m;
        private com.thinkup.expressad.foundation.o0.o0 n;
        private m o;

        public o(m mVar, String str, com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.o = mVar;
            this.m = str;
            this.n = o0Var;
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            m mVar = this.o;
            if (mVar != null) {
                mVar.o(this.m, 1, str, true, this.n);
            }
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
            m mVar = this.o;
            if (mVar != null) {
                mVar.o(this.m, 1, str2, false, this.n);
            }
        }
    }

    private void m(String str, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.mo.schedule(new AnonymousClass1(str, o0Var), 60000L);
    }

    private int n() {
        try {
            int iM = this.o0.m();
            if (iM > this.o0.n()) {
                return 0;
            }
            return iM;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    private void o(String str) {
        if (this.no) {
            return;
        }
        if ((this.mn || this.n0) && this.mm.size() == 0) {
            this.m0 = true;
            this.no = true;
            this.mo.cancel();
            this.oo.o(this.om, str);
            this.on.o(str);
        }
    }

    private void m(String str, String str2, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        om omVar = new om(this, str, o0Var);
        new com.thinkup.expressad.foundation.on.on.o.oo().o(o0Var);
        on.o().o(str2, omVar);
    }

    private void m(com.thinkup.expressad.foundation.o0.oo ooVar) {
        new Thread(new AnonymousClass2(ooVar)).start();
    }

    private void o(String str, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.m0 = true;
        com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.omn);
        nVar.m(str);
        nVar.o(o0Var);
        this.oo.m(this.om, nVar);
        this.on.o(str);
    }

    private String m() {
        return this.o0.o();
    }

    private void m(String str) {
        this.o0.o(str);
    }

    private void m(String str, List<com.thinkup.expressad.foundation.o0.o0> list) {
        int size = this.n;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    size += list.size();
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (size > this.o0.n()) {
            size = 0;
        }
        if (omo.m(str)) {
            this.o0.o(size);
        }
    }

    public final void o(String str, int i, String str2, boolean z, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (!z) {
            this.mo.cancel();
            this.m0 = true;
            com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.omn);
            nVar.m(str);
            nVar.o(o0Var);
            this.oo.m(this.om, nVar);
            this.on.o(str);
            return;
        }
        if (i == 1) {
            synchronized (this) {
                try {
                    this.mm.remove(str2);
                    if (this.mm.size() == 0) {
                        o(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (i == 2) {
            this.n0 = true;
            o(str);
        } else if (i == 3) {
            this.mn = true;
            o(str);
        }
    }

    public final void o(String str, com.thinkup.expressad.foundation.o0.oo ooVar, o0 o0Var) throws Throwable {
        com.thinkup.expressad.foundation.oo.n nVar;
        com.thinkup.expressad.foundation.o0.o0 o0Var2;
        this.on = o0Var;
        if (ooVar == null) {
            com.thinkup.expressad.foundation.oo.n nVar2 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.o0);
            nVar2.m(str);
            this.oo.o(this.om, nVar2);
            this.on.o(str);
            return;
        }
        List<com.thinkup.expressad.foundation.o0.o0> listO = o(ooVar);
        new Thread(new AnonymousClass2(ooVar)).start();
        int i = 0;
        if (listO.size() == 0) {
            if (this.nm.contains("INSTALLED")) {
                nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.ooo, com.thinkup.expressad.reward.o.o0.o);
            } else {
                nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.o0);
            }
            nVar.m(str);
            ArrayList<com.thinkup.expressad.foundation.o0.o0> arrayList = ooVar.moo;
            if (arrayList != null && arrayList.size() > 0 && (o0Var2 = ooVar.moo.get(0)) != null) {
                nVar.o(o0Var2);
            }
            this.oo.o(this.om, nVar);
            this.on.o(str);
            return;
        }
        com.thinkup.expressad.foundation.o0.o0 o0Var3 = listO.get(0);
        this.mo.schedule(new AnonymousClass1(str, o0Var3), 60000L);
        this.o0.o(ooVar.n());
        int size = this.n;
        try {
            if (listO.size() > 0) {
                size += listO.size();
            }
            if (size > this.o0.n()) {
                size = 0;
            }
            if (omo.m(str)) {
                this.o0.o(size);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        String strTrim = o0Var3.o00().trim();
        if (!TextUtils.isEmpty(strTrim)) {
            if (!TextUtils.isEmpty(strTrim)) {
                om omVar = new om(this, str, o0Var3);
                new com.thinkup.expressad.foundation.on.on.o.oo().o(o0Var3);
                on.o().o(strTrim, omVar);
            }
            if (listO.size() > 0) {
                while (i < listO.size()) {
                    listO.get(i).o0(o0Var3.o00());
                    listO.get(i).o(true);
                    i++;
                }
            }
        } else {
            String strTrim2 = o0Var3.o0o().trim();
            if (!TextUtils.isEmpty(strTrim2)) {
                String strO = o(str, strTrim2, o0Var3);
                if (listO.size() > 0) {
                    while (i < listO.size()) {
                        listO.get(i).oo(strO);
                        listO.get(i).o(strTrim2.contains("<MBTPLMARK>"));
                        i++;
                    }
                }
            } else {
                this.n0 = true;
                this.mn = true;
            }
        }
        o(str, listO);
    }

    private List<com.thinkup.expressad.foundation.o0.o0> o(com.thinkup.expressad.foundation.o0.oo ooVar) {
        ArrayList arrayList = new ArrayList();
        if (ooVar != null) {
            try {
                ArrayList<com.thinkup.expressad.foundation.o0.o0> arrayList2 = ooVar.moo;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList<com.thinkup.expressad.foundation.o0.o0> arrayList3 = ooVar.moo;
                    arrayList3.size();
                    for (int i = 0; i < arrayList3.size(); i++) {
                        com.thinkup.expressad.foundation.o0.o0 o0Var = arrayList3.get(i);
                        if (o0Var != null && o0Var.mmm() != 99 && (!TextUtils.isEmpty(o0Var.o00()) || !TextUtils.isEmpty(o0Var.o0o()) || !TextUtils.isEmpty(o0Var.onoo()))) {
                            if (oom.o(o0Var)) {
                                o0Var.mn(oom.o(this.m, o0Var.on0o()) ? 1 : 2);
                            }
                            if (n0.o(this.m, o0Var)) {
                                arrayList.add(o0Var);
                            } else {
                                this.nm = com.thinkup.expressad.reward.o.o0.o;
                            }
                        }
                    }
                    arrayList.size();
                    return arrayList;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    private void o(String str, List<com.thinkup.expressad.foundation.o0.o0> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (com.thinkup.expressad.foundation.o0.o0 o0Var : list) {
            if (!TextUtils.isEmpty(o0Var.onoo())) {
                this.mm.add(o0Var.onoo());
                com.thinkup.expressad.foundation.on.o0.m.o(this.m).o(o0Var.onoo(), new o(this, str, o0Var));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String o(java.lang.String r14, java.lang.String r15, com.thinkup.expressad.foundation.o0.o0 r16) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            java.lang.String r1 = ""
            if (r0 != 0) goto La2
            r2 = 0
            com.thinkup.expressad.foundation.on.n.n r0 = com.thinkup.expressad.foundation.on.n.n.THINKUP_700_HTML     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.lang.String r0 = com.thinkup.expressad.foundation.on.n.om.m(r0)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.lang.String r3 = com.thinkup.expressad.foundation.m0.omm.m(r15)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.lang.String r3 = com.thinkup.expressad.foundation.m0.o0n.o(r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            if (r4 == 0) goto L2c
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            goto L2c
        L26:
            r0 = move-exception
            r14 = r0
            goto L96
        L2a:
            r0 = move-exception
            goto L60
        L2c:
            java.lang.String r4 = ".html"
            java.lang.String r3 = r3.concat(r4)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            android.net.Uri r0 = android.net.Uri.parse(r15)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            r0.getPath()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            byte[] r0 = r15.getBytes()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
            r3.write(r0)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
            r3.flush()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
            java.lang.String r1 = r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
            r3.close()     // Catch: java.lang.Exception -> L55
            goto L68
        L55:
            r0 = move-exception
            r0.printStackTrace()
            goto L68
        L5a:
            r0 = move-exception
            r14 = r0
            r2 = r3
            goto L96
        L5e:
            r0 = move-exception
            r2 = r3
        L60:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L68
            r2.close()     // Catch: java.lang.Exception -> L55
        L68:
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L8b
            boolean r2 = r0.isFile()
            if (r2 == 0) goto L8b
            boolean r0 = r0.canRead()
            if (r0 != 0) goto L80
            goto L8b
        L80:
            r4 = 2
            r6 = 1
            r2 = r13
            r3 = r14
            r5 = r15
            r7 = r16
            r2.o(r3, r4, r5, r6, r7)
            goto L95
        L8b:
            r9 = 2
            r11 = 0
            r7 = r13
            r8 = r14
            r10 = r15
            r12 = r16
            r7.o(r8, r9, r10, r11, r12)
        L95:
            return r1
        L96:
            if (r2 == 0) goto La1
            r2.close()     // Catch: java.lang.Exception -> L9c
            goto La1
        L9c:
            r0 = move-exception
            r15 = r0
            r15.printStackTrace()
        La1:
            throw r14
        La2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.mbbanner.o.o0.m.o(java.lang.String, java.lang.String, com.thinkup.expressad.foundation.o0.o0):java.lang.String");
    }
}
