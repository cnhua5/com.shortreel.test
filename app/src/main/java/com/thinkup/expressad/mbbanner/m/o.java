package com.thinkup.expressad.mbbanner.m;

import android.text.TextUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.expressad.foundation.m0.n0;
import com.thinkup.expressad.foundation.m0.omn;
import com.thinkup.expressad.foundation.o0.oo;
import com.thinkup.expressad.mbbanner.o.m.o0;
import com.thinkup.expressad.mbbanner.o.o0.n;
import com.thinkup.expressad.out.TemplateBannerView;
import com.thinkup.expressad.out.m;
import java.util.List;

/* loaded from: classes7.dex */
public final class o {
    private static String m = "BannerController";
    private int m0;
    private int mm;
    private int mo;
    private String n;
    private m n0;
    private n nm;
    private com.thinkup.expressad.om.n nn;
    private oo no;
    com.thinkup.expressad.out.n o;
    private String o0;
    private boolean o00;
    private boolean o0m;
    private boolean o0n;
    private boolean o0o;
    private int om;
    private TemplateBannerView on;
    private boolean oo;
    private boolean oo0;
    private int mn = -1;
    private com.thinkup.expressad.mbbanner.o.n.n ooo = new com.thinkup.expressad.mbbanner.o.n.n() { // from class: com.thinkup.expressad.mbbanner.m.o.1
        @Override // com.thinkup.expressad.mbbanner.o.n.n
        public final void m() {
            if (o.this.n0 != null) {
                m unused = o.this.n0;
                o.this.oo0 = true;
                com.thinkup.expressad.mbbanner.o.o0.o oVarO = com.thinkup.expressad.mbbanner.o.o0.o.o();
                String unused2 = o.this.o0;
                oVarO.o(2, o.this.n);
            }
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.n
        public final void n() {
            if (o.this.n0 != null) {
                m unused = o.this.n0;
                o.this.oo0 = false;
                com.thinkup.expressad.mbbanner.o.o0.o oVarO = com.thinkup.expressad.mbbanner.o.o0.o.o();
                String unused2 = o.this.o0;
                String str = o.this.n;
                new o0(o.this.mo + TextureRenderKeys.KEY_IS_X + o.this.m0, o.this.mm * 1000);
                com.thinkup.expressad.mbbanner.o.n.m unused3 = o.this.oom;
                oVarO.o(3, str);
            }
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.n
        public final void o(List<com.thinkup.expressad.foundation.o0.o0> list) {
            if (o.this.n0 != null) {
                o.this.n0.o();
            }
            String unused = o.m;
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.n
        public final void o0() {
            if (o.this.n0 != null) {
                o.this.n0.om();
            }
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.n
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z) {
            if (o.this.n0 == null || z) {
                return;
            }
            o.this.n0.m();
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.n
        public final void o(String str) {
            o.this.o(str);
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.n
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            if (o.this.n0 != null) {
                o.this.n0.o(o0Var);
            }
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.n
        public final void o() {
            if (o.this.n0 != null) {
                m unused = o.this.n0;
            }
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.n
        public final void o(boolean z) {
            if (!z) {
                com.thinkup.expressad.mbbanner.o.o0.o oVarO = com.thinkup.expressad.mbbanner.o.o0.o.o();
                String unused = o.this.o0;
                String str = o.this.n;
                new o0(o.this.mo + TextureRenderKeys.KEY_IS_X + o.this.m0, o.this.mm * 1000);
                com.thinkup.expressad.mbbanner.o.n.m unused2 = o.this.oom;
                oVarO.o(3, str);
                return;
            }
            com.thinkup.expressad.mbbanner.o.o0.o oVarO2 = com.thinkup.expressad.mbbanner.o.o0.o.o();
            String unused3 = o.this.o0;
            oVarO2.o(2, o.this.n);
        }
    };
    private com.thinkup.expressad.mbbanner.o.n.m oom = new com.thinkup.expressad.mbbanner.o.n.m() { // from class: com.thinkup.expressad.mbbanner.m.o.2
        @Override // com.thinkup.expressad.mbbanner.o.n.m
        public final void m() {
            if (o.this.n0 != null) {
                o.this.n0.o(com.thinkup.expressad.mbbanner.o.o.n);
            }
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.m
        public final void o(oo ooVar) {
            o.this.no = ooVar;
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.m
        public final void o(com.thinkup.expressad.foundation.oo.n nVar) {
            String str;
            str = "";
            if (nVar != null) {
                String strO = nVar.o();
                str = TextUtils.isEmpty(strO) ? "" : strO;
                nVar.m();
                nVar.n();
            }
            if (o.this.n0 != null) {
                o.this.n0.o(str);
            }
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.m
        public final void o() {
            oo unused = o.this.no;
            if (o.this.on != null) {
                try {
                    o.this.o0n = true;
                    o.this.mo();
                } catch (Throwable th) {
                    o.this.o0n = false;
                    if (o.this.n0 != null) {
                        o.this.n0.o("startShowBanner fail:" + th.getMessage());
                    }
                    String unused2 = o.m;
                    th.getMessage();
                }
            }
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f A[PHI: r4
  0x005f: PHI (r4v7 int) = (r4v5 int), (r4v6 int) binds: [B:16:0x005d, B:19:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public o(com.thinkup.expressad.out.TemplateBannerView r3, com.thinkup.expressad.out.n r4, java.lang.String r5, java.lang.String r6) {
        /*
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.mn = r0
            com.thinkup.expressad.mbbanner.m.o$1 r1 = new com.thinkup.expressad.mbbanner.m.o$1
            r1.<init>()
            r2.ooo = r1
            com.thinkup.expressad.mbbanner.m.o$2 r1 = new com.thinkup.expressad.mbbanner.m.o$2
            r1.<init>()
            r2.oom = r1
            r2.on = r3
            if (r4 == 0) goto L24
            int r3 = r4.o()
            r2.m0 = r3
            int r3 = r4.m()
            r2.mo = r3
        L24:
            r2.o = r4
            r2.n = r6
            boolean r3 = android.text.TextUtils.isEmpty(r5)
            if (r3 == 0) goto L30
            java.lang.String r5 = ""
        L30:
            r2.o0 = r5
            com.thinkup.expressad.om.m.o()
            com.thinkup.expressad.foundation.m.m r3 = com.thinkup.expressad.foundation.m.m.n()
            java.lang.String r3 = r3.om()
            java.lang.String r4 = r2.n
            com.thinkup.expressad.om.n r3 = com.thinkup.expressad.om.m.n(r3, r4)
            r2.nn = r3
            if (r3 != 0) goto L4f
            java.lang.String r3 = r2.n
            com.thinkup.expressad.om.n r3 = com.thinkup.expressad.om.n.n(r3)
            r2.nn = r3
        L4f:
            int r3 = r2.mn
            if (r3 != r0) goto L68
            com.thinkup.expressad.om.n r3 = r2.nn
            int r3 = r3.m()
            if (r3 <= 0) goto L66
            r4 = 10
            if (r3 >= r4) goto L61
        L5f:
            r3 = r4
            goto L66
        L61:
            r4 = 180(0xb4, float:2.52E-43)
            if (r3 <= r4) goto L66
            goto L5f
        L66:
            r2.mm = r3
        L68:
            int r3 = r2.om
            if (r3 != 0) goto L80
            com.thinkup.expressad.om.n r3 = r2.nn
            int r3 = r3.o0()
            r4 = 1
            if (r3 != r4) goto L76
            goto L77
        L76:
            r4 = 0
        L77:
            r2.oo = r4
            com.thinkup.expressad.mbbanner.o.o0.n r3 = r2.nm
            if (r3 == 0) goto L80
            r3.o(r4)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.mbbanner.m.o.<init>(com.thinkup.expressad.out.TemplateBannerView, com.thinkup.expressad.out.n, java.lang.String, java.lang.String):void");
    }

    private static boolean mm() {
        return true;
    }

    private static void mn() {
    }

    private void n0() {
        TemplateBannerView templateBannerView = this.on;
        if (templateBannerView != null) {
            if (!this.o00 || !this.o0o || this.oo0 || omn.o(templateBannerView, 1)) {
                com.thinkup.expressad.mbbanner.o.o0.o.o().o(2, this.n);
            } else {
                com.thinkup.expressad.mbbanner.o.o0.o oVarO = com.thinkup.expressad.mbbanner.o.o0.o.o();
                String str = this.n;
                new o0(this.mo + TextureRenderKeys.KEY_IS_X + this.m0, this.mm * 1000);
                oVarO.o(3, str);
            }
            if (this.o00) {
                return;
            }
            com.thinkup.expressad.mbbanner.o.o0.o.o().o(4, this.n);
            com.thinkup.expressad.mbbanner.o.o0.o.o().o(this.n);
        }
    }

    private void no() {
        n0();
        n nVar = this.nm;
        if (nVar != null) {
            nVar.m(this.o00);
            this.nm.n(this.o0o);
        }
    }

    private static int o(int i) {
        if (i > 0) {
            if (i < 10) {
                return 10;
            }
            if (i > 180) {
                return 180;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e A[PHI: r1
  0x002e: PHI (r1v7 int) = (r1v5 int), (r1v6 int) binds: [B:10:0x002c, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m0() {
        /*
            r2 = this;
            com.thinkup.expressad.om.m.o()
            com.thinkup.expressad.foundation.m.m r0 = com.thinkup.expressad.foundation.m.m.n()
            java.lang.String r0 = r0.om()
            java.lang.String r1 = r2.n
            com.thinkup.expressad.om.n r0 = com.thinkup.expressad.om.m.n(r0, r1)
            r2.nn = r0
            if (r0 != 0) goto L1d
            java.lang.String r0 = r2.n
            com.thinkup.expressad.om.n r0 = com.thinkup.expressad.om.n.n(r0)
            r2.nn = r0
        L1d:
            int r0 = r2.mn
            r1 = -1
            if (r0 != r1) goto L37
            com.thinkup.expressad.om.n r0 = r2.nn
            int r0 = r0.m()
            if (r0 <= 0) goto L35
            r1 = 10
            if (r0 >= r1) goto L30
        L2e:
            r0 = r1
            goto L35
        L30:
            r1 = 180(0xb4, float:2.52E-43)
            if (r0 <= r1) goto L35
            goto L2e
        L35:
            r2.mm = r0
        L37:
            int r0 = r2.om
            if (r0 != 0) goto L4f
            com.thinkup.expressad.om.n r0 = r2.nn
            int r0 = r0.o0()
            r1 = 1
            if (r0 != r1) goto L45
            goto L46
        L45:
            r1 = 0
        L46:
            r2.oo = r1
            com.thinkup.expressad.mbbanner.o.o0.n r0 = r2.nm
            if (r0 == 0) goto L4f
            r0.o(r1)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.mbbanner.m.o.m0():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mo() {
        if (this.o0m || !this.o0n) {
            return;
        }
        if (this.no != null) {
            if (this.nm == null) {
                this.nm = new n(this.on, this.ooo, this.o0, this.n, this.oo, this.nn);
            }
            this.nm.o(this.o);
            this.nm.m(this.o00);
            this.nm.n(this.o0o);
            this.nm.o(this.oo, this.om);
            this.nm.o(this.no);
        } else {
            o(com.thinkup.expressad.mbbanner.o.o.m0);
        }
        this.o0n = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e A[PHI: r1
  0x002e: PHI (r1v7 int) = (r1v5 int), (r1v6 int) binds: [B:10:0x002c, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void on() {
        /*
            r2 = this;
            com.thinkup.expressad.om.m.o()
            com.thinkup.expressad.foundation.m.m r0 = com.thinkup.expressad.foundation.m.m.n()
            java.lang.String r0 = r0.om()
            java.lang.String r1 = r2.n
            com.thinkup.expressad.om.n r0 = com.thinkup.expressad.om.m.n(r0, r1)
            r2.nn = r0
            if (r0 != 0) goto L1d
            java.lang.String r0 = r2.n
            com.thinkup.expressad.om.n r0 = com.thinkup.expressad.om.n.n(r0)
            r2.nn = r0
        L1d:
            int r0 = r2.mn
            r1 = -1
            if (r0 != r1) goto L37
            com.thinkup.expressad.om.n r0 = r2.nn
            int r0 = r0.m()
            if (r0 <= 0) goto L35
            r1 = 10
            if (r0 >= r1) goto L30
        L2e:
            r0 = r1
            goto L35
        L30:
            r1 = 180(0xb4, float:2.52E-43)
            if (r0 <= r1) goto L35
            goto L2e
        L35:
            r2.mm = r0
        L37:
            int r0 = r2.om
            if (r0 != 0) goto L4f
            com.thinkup.expressad.om.n r0 = r2.nn
            int r0 = r0.o0()
            r1 = 1
            if (r0 != r1) goto L45
            goto L46
        L45:
            r1 = 0
        L46:
            r2.oo = r1
            com.thinkup.expressad.mbbanner.o.o0.n r0 = r2.nm
            if (r0 == 0) goto L4f
            r0.o(r1)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.mbbanner.m.o.on():void");
    }

    public final void n() {
        this.o0m = true;
        if (this.n0 != null) {
            this.n0 = null;
        }
        if (this.oom != null) {
            this.oom = null;
        }
        if (this.ooo != null) {
            this.ooo = null;
        }
        if (this.on != null) {
            this.on = null;
        }
        com.thinkup.expressad.mbbanner.o.o0.o.o().o(4, this.n);
        com.thinkup.expressad.mbbanner.o.o0.o.o().o(this.n);
        com.thinkup.expressad.mbbanner.o.o0.o.o().m();
        n nVar = this.nm;
        if (nVar != null) {
            nVar.o();
        }
    }

    public final void o0() {
        com.thinkup.expressad.mbbanner.o.o0.o oVarO = com.thinkup.expressad.mbbanner.o.o0.o.o();
        String str = this.n;
        new o0(this.mo + TextureRenderKeys.KEY_IS_X + this.m0, this.mm * 1000);
        oVarO.o(4, str);
    }

    public final void oo() {
        com.thinkup.expressad.mbbanner.o.o0.o oVarO = com.thinkup.expressad.mbbanner.o.o0.o.o();
        String str = this.n;
        new o0(this.mo + TextureRenderKeys.KEY_IS_X + this.m0, this.mm * 1000);
        oVarO.o(3, str);
    }

    public final String m() {
        oo ooVar = this.no;
        if (ooVar != null) {
            return n0.o(ooVar.moo);
        }
        return "";
    }

    public final String o() {
        oo ooVar = this.no;
        if (ooVar != null && ooVar.om() != null) {
            return this.no.om();
        }
        return "";
    }

    public final void m(boolean z) {
        this.o00 = z;
        no();
        mo();
    }

    public final void o(com.thinkup.expressad.out.n nVar) {
        if (nVar != null) {
            this.m0 = nVar.o();
            this.mo = nVar.m();
        }
    }

    public final void o(boolean z) {
        this.oo = z;
        this.om = z ? 1 : 2;
    }

    public final void o(oo ooVar) {
        this.no = ooVar;
        com.thinkup.expressad.mbbanner.o.o0.o.o().o(this.o0, this.n, ooVar, this.oom);
    }

    public final void o(m mVar) {
        this.n0 = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str) {
        m mVar = this.n0;
        if (mVar != null) {
            mVar.o(str);
        }
    }

    public final void n(boolean z) {
        this.o0o = z;
        no();
    }

    public final void o(int i, int i2, int i3, int i4) {
        n nVar = this.nm;
        if (nVar != null) {
            nVar.o(i, i2, i3, i4);
        }
    }
}
