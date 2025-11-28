package com.thinkup.expressad.m;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.thinkup.expressad.foundation.on.m0.o;

/* loaded from: classes7.dex */
public final class n extends o0 {
    private static final boolean mo = true;
    private int mm;
    private String mn;
    private int n0;
    private boolean nm;
    private com.thinkup.expressad.foundation.on.m0.n nn;
    private oo no;
    com.thinkup.expressad.m.o.m o;
    private no o00;
    private Handler o0o;

    /* renamed from: com.thinkup.expressad.m.n$1, reason: invalid class name */
    public class AnonymousClass1 implements o.InterfaceC0571o {
        private AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.foundation.on.m0.o.InterfaceC0571o
        public final void o(o.m mVar) {
            if (mVar == o.m.FINISH && n.this.nm) {
                n.this.o0o.post(new Runnable() { // from class: com.thinkup.expressad.m.n.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (n.this.no != null) {
                            if (n.this.o.on()) {
                                oo unused = n.this.no;
                            } else {
                                oo unused2 = n.this.no;
                                n.this.o.m0();
                            }
                        }
                    }
                });
            }
        }
    }

    public class o extends com.thinkup.expressad.foundation.on.m0.o {
        private o() {
        }

        @Override // com.thinkup.expressad.foundation.on.m0.o
        public final void m() {
        }

        @Override // com.thinkup.expressad.foundation.on.m0.o
        public final void n() {
        }

        /* JADX WARN: Removed duplicated region for block: B:108:0x0099 A[EDGE_INSN: B:108:0x0099->B:35:0x0099 BREAK  A[LOOP:0: B:5:0x000b->B:71:0x0146], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:110:0x0103 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x00fd A[Catch: Exception -> 0x007d, TryCatch #2 {Exception -> 0x007d, blocks: (B:3:0x0001, B:7:0x0015, B:10:0x001f, B:16:0x0079, B:49:0x00c7, B:51:0x00cd, B:53:0x00d5, B:56:0x00de, B:58:0x00ed, B:57:0x00e6, B:59:0x00f5, B:60:0x00fd, B:62:0x0103, B:63:0x010b, B:65:0x0117, B:66:0x0124, B:68:0x0135, B:71:0x0146, B:37:0x00ad, B:39:0x00b4, B:73:0x014c, B:74:0x014f, B:75:0x0150, B:77:0x0162, B:80:0x0175, B:82:0x0185, B:90:0x01dd, B:83:0x019f, B:85:0x01a7, B:88:0x01b8, B:87:0x01b1, B:89:0x01c4), top: B:96:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x010b A[Catch: Exception -> 0x007d, TryCatch #2 {Exception -> 0x007d, blocks: (B:3:0x0001, B:7:0x0015, B:10:0x001f, B:16:0x0079, B:49:0x00c7, B:51:0x00cd, B:53:0x00d5, B:56:0x00de, B:58:0x00ed, B:57:0x00e6, B:59:0x00f5, B:60:0x00fd, B:62:0x0103, B:63:0x010b, B:65:0x0117, B:66:0x0124, B:68:0x0135, B:71:0x0146, B:37:0x00ad, B:39:0x00b4, B:73:0x014c, B:74:0x014f, B:75:0x0150, B:77:0x0162, B:80:0x0175, B:82:0x0185, B:90:0x01dd, B:83:0x019f, B:85:0x01a7, B:88:0x01b8, B:87:0x01b1, B:89:0x01c4), top: B:96:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x014c A[Catch: Exception -> 0x007d, TryCatch #2 {Exception -> 0x007d, blocks: (B:3:0x0001, B:7:0x0015, B:10:0x001f, B:16:0x0079, B:49:0x00c7, B:51:0x00cd, B:53:0x00d5, B:56:0x00de, B:58:0x00ed, B:57:0x00e6, B:59:0x00f5, B:60:0x00fd, B:62:0x0103, B:63:0x010b, B:65:0x0117, B:66:0x0124, B:68:0x0135, B:71:0x0146, B:37:0x00ad, B:39:0x00b4, B:73:0x014c, B:74:0x014f, B:75:0x0150, B:77:0x0162, B:80:0x0175, B:82:0x0185, B:90:0x01dd, B:83:0x019f, B:85:0x01a7, B:88:0x01b8, B:87:0x01b1, B:89:0x01c4), top: B:96:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:89:0x01c4 A[Catch: Exception -> 0x007d, TryCatch #2 {Exception -> 0x007d, blocks: (B:3:0x0001, B:7:0x0015, B:10:0x001f, B:16:0x0079, B:49:0x00c7, B:51:0x00cd, B:53:0x00d5, B:56:0x00de, B:58:0x00ed, B:57:0x00e6, B:59:0x00f5, B:60:0x00fd, B:62:0x0103, B:63:0x010b, B:65:0x0117, B:66:0x0124, B:68:0x0135, B:71:0x0146, B:37:0x00ad, B:39:0x00b4, B:73:0x014c, B:74:0x014f, B:75:0x0150, B:77:0x0162, B:80:0x0175, B:82:0x0185, B:90:0x01dd, B:83:0x019f, B:85:0x01a7, B:88:0x01b8, B:87:0x01b1, B:89:0x01c4), top: B:96:0x0001 }] */
        @Override // com.thinkup.expressad.foundation.on.m0.o
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void o() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 525
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.m.n.o.o():void");
        }

        private /* synthetic */ o(n nVar, byte b) {
            this();
        }
    }

    public n(Context context) {
        this(context, (byte) 0);
    }

    public static /* synthetic */ int o0(n nVar) {
        int i = nVar.mm;
        nVar.mm = i + 1;
        return i;
    }

    private n(Context context, byte b) {
        this.mm = 0;
        this.mn = null;
        this.o = null;
        this.no = null;
        this.nm = true;
        this.o0o = new Handler(Looper.getMainLooper());
        this.nn = new com.thinkup.expressad.foundation.on.m0.n(context);
        this.o00 = new no(context);
    }

    @Override // com.thinkup.expressad.m.o0
    public final void m() {
        this.nm = false;
    }

    public final boolean o() {
        return this.nm;
    }

    public final void o(String str, com.thinkup.expressad.foundation.o0.o0 o0Var, oo ooVar, String str2, boolean z, boolean z2, int i) {
        String strOn00;
        this.mn = str2;
        this.no = ooVar;
        this.o = null;
        this.n0 = i;
        if (o0Var != null) {
            z = "5".equals(o0Var.nm0()) || "6".equals(o0Var.nm0());
            strOn00 = o0Var.on00();
        } else {
            strOn00 = "";
        }
        this.o00.o(str2, ooVar, z, strOn00, str, o0Var, z, z2, i);
    }

    private void o(String str, com.thinkup.expressad.foundation.o0.o0 o0Var, oo ooVar) {
        this.mn = new String(o0Var.nmm());
        this.no = ooVar;
        this.o = null;
        this.o00.o(o0Var.nmm(), ooVar, "5".equals(o0Var.nm0()) || "6".equals(o0Var.nm0()), o0Var.on00(), str, o0Var, true, false, com.thinkup.expressad.m.m.o.n0);
    }
}
