package com.thinkup.expressad.o;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.om.n.n;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.nnm;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.expressad.foundation.m0.n0;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.o0.oo;
import com.thinkup.expressad.out.TemplateBannerView;
import com.thinkup.expressad.out.mm;
import com.thinkup.expressad.out.nn;
import com.thinkup.expressad.out.o0m;
import com.thinkup.expressad.out.o0o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class m extends com.thinkup.basead.om.n.m {
    private static volatile m n;
    private final String m = getClass().getSimpleName();
    ConcurrentHashMap<String, n> o = new ConcurrentHashMap<>(2);

    /* renamed from: com.thinkup.expressad.o.m$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ oom m;
        final /* synthetic */ oo n;
        final /* synthetic */ o00 o;
        final /* synthetic */ com.thinkup.basead.om.n.oo o0;

        public AnonymousClass1(o00 o00Var, oom oomVar, oo ooVar, com.thinkup.basead.om.n.oo ooVar2) {
            this.o = o00Var;
            this.m = oomVar;
            this.n = ooVar;
            this.o0 = ooVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.expressad.splash.o0.n nVar = new com.thinkup.expressad.splash.o0.n(o0n.m().on(), "", TextUtils.isEmpty(this.o.oo0o()) ? this.m.n : this.o.oo0o());
            nVar.m(this.m.nn.omm() == 0);
            int iOm0 = ((int) this.m.nn.om0()) / 1000;
            if (iOm0 <= 2) {
                nVar.m(2);
            } else if (iOm0 >= 10) {
                nVar.m(10);
            } else {
                nVar.m(iOm0);
            }
            nVar.n(this.m.nn.m0mm());
            nVar.o(this.m.nn.m0m() == 0);
            nVar.o(this.m.nn.omn());
            nVar.om();
            ArrayList<o0> arrayList = this.n.moo;
            if (arrayList != null && arrayList.size() > 0) {
                for (o0 o0Var : arrayList) {
                    if (o0Var != null) {
                        String strM = o0Var.m();
                        if (!TextUtils.isEmpty(strM)) {
                            boolean z = this.m.nn.m0m() == 0;
                            boolean zO = com.thinkup.basead.m.oo.o(this.m);
                            strM = m.m(m.n(strM, z), zO, this.m.nn.n00(), this.m.nn.n0o());
                            if (!zO && !z) {
                                strM = m.o0(strM, true);
                            } else if (zO) {
                                strM = m.o0(strM, false);
                            }
                        }
                        o0Var.o(strM);
                    }
                }
            }
            nVar.o(new o0m() { // from class: com.thinkup.expressad.o.m.1.1
                @Override // com.thinkup.expressad.out.o0m
                public final void m() {
                }

                @Override // com.thinkup.expressad.out.o0m
                public final void o() {
                    com.thinkup.expressad.splash.o0.n nVar2 = (com.thinkup.expressad.splash.o0.n) m.this.o.remove(AnonymousClass1.this.m.m + AnonymousClass1.this.m.o);
                    if (nVar2 != null) {
                        com.thinkup.basead.om.n.oo ooVar = AnonymousClass1.this.o0;
                        if (ooVar != null) {
                            ooVar.m(nVar2);
                            return;
                        }
                        return;
                    }
                    if (AnonymousClass1.this.o0 != null) {
                        AnonymousClass1.this.o0.o(on.o(on.no, "Resource download fail."));
                    }
                }

                @Override // com.thinkup.expressad.out.o0m
                public final void o(String str) {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    m.o(m.this, str, anonymousClass1.m, anonymousClass1.o0);
                }
            });
            com.thinkup.basead.om.n.oo ooVar = this.o0;
            if (ooVar != null) {
                ooVar.o(nVar);
            }
            m.this.o.put(this.m.m + this.m.o, nVar);
            nVar.o(this.n);
        }
    }

    /* renamed from: com.thinkup.expressad.o.m$2, reason: invalid class name */
    public class AnonymousClass2 implements com.thinkup.expressad.out.m {
        final /* synthetic */ com.thinkup.basead.om.n.oo m;
        final /* synthetic */ oom o;

        public AnonymousClass2(oom oomVar, com.thinkup.basead.om.n.oo ooVar) {
            this.o = oomVar;
            this.m = ooVar;
        }

        @Override // com.thinkup.expressad.out.m
        public final void m() {
        }

        @Override // com.thinkup.expressad.out.m
        public final void n() {
        }

        @Override // com.thinkup.expressad.out.m
        public final void o(o0 o0Var) {
        }

        @Override // com.thinkup.expressad.out.m
        public final void o0() {
        }

        @Override // com.thinkup.expressad.out.m
        public final void om() {
        }

        @Override // com.thinkup.expressad.out.m
        public final void oo() {
        }

        @Override // com.thinkup.expressad.out.m
        public final void o(String str) {
            m.o(m.this, str, this.o, this.m);
        }

        @Override // com.thinkup.expressad.out.m
        public final void o() {
            TemplateBannerView templateBannerView = (TemplateBannerView) m.this.o.remove(this.o.m + this.o.o);
            if (templateBannerView != null) {
                com.thinkup.basead.om.n.oo ooVar = this.m;
                if (ooVar != null) {
                    ooVar.m(templateBannerView);
                    return;
                }
                return;
            }
            if (this.m != null) {
                this.m.o(on.o(on.no, "Resource download fail."));
            }
        }
    }

    /* renamed from: com.thinkup.expressad.o.m$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ oom m;
        final /* synthetic */ com.thinkup.basead.om.n.oo n;
        final /* synthetic */ o00 o;
        final /* synthetic */ oo o0;

        public AnonymousClass4(o00 o00Var, oom oomVar, com.thinkup.basead.om.n.oo ooVar, oo ooVar2) {
            this.o = o00Var;
            this.m = oomVar;
            this.n = ooVar;
            this.o0 = ooVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.expressad.advanced.o0.n nVar = new com.thinkup.expressad.advanced.o0.n("", TextUtils.isEmpty(this.o.oo0o()) ? this.m.n : this.o.oo0o(), o0n.m().on());
            nVar.o(new mm() { // from class: com.thinkup.expressad.o.m.4.1
                @Override // com.thinkup.expressad.out.mm
                public final void m() {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void n() {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void o(o0 o0Var) {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void o0() {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void om() {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void oo() {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void o(String str) {
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    m.o(m.this, str, anonymousClass4.m, anonymousClass4.n);
                }

                @Override // com.thinkup.expressad.out.mm
                public final void o() {
                    com.thinkup.expressad.advanced.o0.n nVar2 = (com.thinkup.expressad.advanced.o0.n) m.this.o.remove(AnonymousClass4.this.m.m + AnonymousClass4.this.m.o);
                    if (nVar2 != null) {
                        com.thinkup.basead.om.n.oo ooVar = AnonymousClass4.this.n;
                        if (ooVar != null) {
                            ooVar.m(nVar2);
                            return;
                        }
                        return;
                    }
                    if (AnonymousClass4.this.n != null) {
                        AnonymousClass4.this.n.o(on.o(on.nm, on.mm0));
                    }
                }
            });
            com.thinkup.basead.om.n.oo ooVar = this.n;
            if (ooVar != null) {
                ooVar.o(nVar);
            }
            m.this.o.put(this.m.m + this.m.o, nVar);
            nVar.o(this.o0);
        }
    }

    private m() {
    }

    private void n(o00 o00Var, final oom oomVar, oo ooVar, final com.thinkup.basead.om.n.oo ooVar2) throws JSONException {
        com.thinkup.expressad.reward.m.o oVar = new com.thinkup.expressad.reward.m.o();
        String strOo0o = TextUtils.isEmpty(o00Var.oo0o()) ? oomVar.n : o00Var.oo0o();
        int i = oomVar.mm;
        int i2 = oomVar.mn;
        if (i2 >= 0) {
            i = i2;
        }
        if (i == 1) {
            com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), strOo0o, false);
            oVar.o(false);
        } else if (i == 3) {
            com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), strOo0o, true);
            oVar.o(true);
        }
        oVar.o(oomVar.nn.m0n() == 0 ? 1 : 2);
        oVar.o("", strOo0o);
        com.thinkup.expressad.videocommon.oo.o0 o0VarO = com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), strOo0o, false);
        if (oomVar.nn.mo0() >= 0) {
            o0VarO.o(oomVar.nn.mo0());
        }
        if (i == 1) {
            o0VarO.n0();
        }
        ArrayList<o0> arrayList = ooVar.moo;
        if (arrayList != null && arrayList.size() > 0) {
            for (o0 o0Var : arrayList) {
                if (o0Var != null) {
                    boolean zO = com.thinkup.basead.m.oo.o(oomVar);
                    boolean z = oomVar.nn.m0m() == 0;
                    String strMo0 = o0Var.mo0();
                    if (!TextUtils.isEmpty(strMo0)) {
                        o0Var.mn(m(n(strMo0, z), zO, oomVar.nn.n00(), oomVar.nn.n0o()));
                    }
                    String strMmn = o0Var.mmn();
                    if (!TextUtils.isEmpty(strMmn)) {
                        o0Var.nm(m(n(strMmn, z), zO, oomVar.nn.n00(), oomVar.nn.n0o()));
                    }
                    o0.n nVarMm0 = o0Var.mm0();
                    boolean z2 = oomVar.nn.onn() == 1;
                    if (nVarMm0 != null) {
                        String strOo = nVarMm0.oo();
                        if (!TextUtils.isEmpty(strOo)) {
                            nVarMm0.o(n(strOo, z2));
                        }
                    }
                }
            }
        }
        oVar.o(new com.thinkup.expressad.videocommon.o0.o() { // from class: com.thinkup.expressad.o.m.3
            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void m(String str) {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void n() {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void o() {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void o0() {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void om() {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void oo() {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void m() {
                com.thinkup.expressad.reward.m.o oVar2 = (com.thinkup.expressad.reward.m.o) m.this.o.remove(oomVar.m + oomVar.o);
                if (oVar2 == null || !oVar2.isReady()) {
                    if (ooVar2 != null) {
                        ooVar2.o(on.o(on.no, "Resource download fail."));
                        return;
                    }
                    return;
                }
                com.thinkup.basead.om.n.oo ooVar3 = ooVar2;
                if (ooVar3 != null) {
                    ooVar3.m(oVar2);
                }
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void o(o0 o0Var2) {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void o(boolean z3, String str, float f) {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void o(String str) {
                m.o(m.this, str, oomVar, ooVar2);
            }
        });
        if (ooVar2 != null) {
            ooVar2.o(oVar);
        }
        this.o.put(oomVar.m + oomVar.o, oVar);
        oVar.o(ooVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String o0(String str, boolean z) {
        HashMap map = new HashMap();
        if (z) {
            map.put("hdbtn", "0");
        } else {
            map.put("hdbtn", "1");
        }
        try {
            return n0.o(str, map);
        } catch (Throwable unused) {
            return str;
        }
    }

    private synchronized oo m(o00 o00Var, oom oomVar) {
        oon oonVar;
        try {
            if (TextUtils.isEmpty(o00Var.o0())) {
                return null;
            }
            oo ooVarO = oo.o(o00Var.o0());
            ArrayList<o0> arrayList = ooVarO.moo;
            o(o00Var, arrayList.get(0));
            if (arrayList.size() > 0) {
                Iterator<o0> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().ooo(o00Var.ono());
                }
            }
            int i = oomVar.mm;
            int i2 = oomVar.mn;
            if (i2 >= 0) {
                i = i2;
            }
            o0 o0Var = arrayList.get(0);
            if ((i == 1 || i == 3) && o0Var != null) {
                o0Var.n(oomVar.nn.mo0());
            }
            if (o0Var != null && (oonVar = oomVar.nn) != null) {
                o0Var.o0o(oonVar.onon());
            }
            return ooVarO;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static m o() {
        if (n == null) {
            synchronized (m.class) {
                try {
                    if (n == null) {
                        n = new m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    private void o0(o00 o00Var, oom oomVar, oo ooVar, com.thinkup.basead.om.n.oo ooVar2) {
        o0n.m().m(new AnonymousClass4(o00Var, oomVar, ooVar2, ooVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    @Override // com.thinkup.basead.om.n.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.thinkup.core.common.on.o00 r13, com.thinkup.core.common.on.oom r14, com.thinkup.basead.om.n.oo r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.o.m.o(com.thinkup.core.common.on.o00, com.thinkup.core.common.on.oom, com.thinkup.basead.om.n.oo):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m(com.thinkup.core.common.on.o00 r10, com.thinkup.core.common.on.oom r11, com.thinkup.expressad.foundation.o0.oo r12, com.thinkup.basead.om.n.oo r13) {
        /*
            r9 = this;
            com.thinkup.core.common.on.oon r0 = r11.nn
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r1 = r1.on()
            r2 = 1112014848(0x42480000, float:50.0)
            int r1 = com.thinkup.core.common.ooo.o0o.o(r1, r2)
            int r2 = r0.n0()
            r3 = 0
            r4 = -1
            r5 = 1
            if (r2 <= 0) goto L1f
            int r1 = r0.n0()
            r2 = 5
            goto L74
        L1f:
            java.lang.String r2 = r0.on0()
            r2.getClass()
            int r6 = r2.hashCode()
            r7 = 2
            switch(r6) {
                case -559799608: goto L46;
                case 1507809854: goto L3b;
                case 1622564786: goto L30;
                default: goto L2e;
            }
        L2e:
            r2 = r4
            goto L50
        L30:
            java.lang.String r6 = "728x90"
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L39
            goto L2e
        L39:
            r2 = r7
            goto L50
        L3b:
            java.lang.String r6 = "320x90"
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L44
            goto L2e
        L44:
            r2 = r5
            goto L50
        L46:
            java.lang.String r6 = "300x250"
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L4f
            goto L2e
        L4f:
            r2 = r3
        L50:
            switch(r2) {
                case 0: goto L65;
                case 1: goto L55;
                case 2: goto L55;
                default: goto L53;
            }
        L53:
            r2 = 4
            goto L74
        L55:
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r1 = r1.on()
            r2 = 1119092736(0x42b40000, float:90.0)
            int r1 = com.thinkup.core.common.ooo.o0o.o(r1, r2)
            r2 = r5
            goto L74
        L65:
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r1 = r1.on()
            r2 = 1132068864(0x437a0000, float:250.0)
            int r1 = com.thinkup.core.common.ooo.o0o.o(r1, r2)
            r2 = r7
        L74:
            com.thinkup.expressad.out.TemplateBannerView r6 = new com.thinkup.expressad.out.TemplateBannerView
            com.thinkup.core.common.n.o0n r7 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r7 = r7.on()
            r6.<init>(r7)
            com.thinkup.expressad.out.n r7 = new com.thinkup.expressad.out.n
            int r8 = r0.n0()
            r7.<init>(r2, r8)
            java.lang.String r2 = r10.oo0o()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L97
            java.lang.String r10 = r11.n
            goto L9b
        L97:
            java.lang.String r10 = r10.oo0o()
        L9b:
            java.lang.String r2 = ""
            r6.init(r7, r2, r10)
            int r10 = r0.ono()
            if (r10 != 0) goto La7
            r3 = r5
        La7:
            r6.setAllowShowCloseBtn(r3)
            if (r1 <= 0) goto Lb4
            android.view.ViewGroup$LayoutParams r10 = new android.view.ViewGroup$LayoutParams
            r10.<init>(r4, r1)
            r6.setLayoutParams(r10)
        Lb4:
            com.thinkup.expressad.o.m$2 r10 = new com.thinkup.expressad.o.m$2
            r10.<init>(r11, r13)
            r6.setBannerAdListener(r10)
            if (r13 == 0) goto Lc1
            r13.o(r6)
        Lc1:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.thinkup.basead.om.n.n> r10 = r9.o
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r0 = r11.m
            r13.append(r0)
            java.lang.String r11 = r11.o
            r13.append(r11)
            java.lang.String r11 = r13.toString()
            r10.put(r11, r6)
            r6.load(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.o.m.m(com.thinkup.core.common.on.o00, com.thinkup.core.common.on.oom, com.thinkup.expressad.foundation.o0.oo, com.thinkup.basead.om.n.oo):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m(String str, boolean z, int i, long j) {
        HashMap map = new HashMap();
        if (z) {
            map.put("shake_show", "1");
        } else {
            map.put("shake_show", "0");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(j / 1000);
        map.put("shake_time", sb.toString());
        map.put("shake_strength", String.valueOf(i));
        try {
            return n0.o(str, map);
        } catch (Throwable unused) {
            return str;
        }
    }

    @Override // com.thinkup.basead.om.n.m
    public final void o(o00 o00Var) {
        if (!TextUtils.isEmpty(o00Var.o0n())) {
            nn.o = o00Var.o0n();
        }
        if (com.thinkup.expressad.foundation.m.m.n().oo() == null) {
            com.thinkup.expressad.foundation.m.m.n().o(o0n.m().on());
            com.thinkup.expressad.foundation.m.m.n().o(o0n.m().mnn());
            com.thinkup.expressad.on.m mVarO = o0o.o();
            HashMap map = new HashMap(3);
            map.put(com.thinkup.expressad.m.o0, o00Var.o0nn());
            map.put(com.thinkup.expressad.m.oo, o00Var.oo00());
            mVarO.o(map, o0n.m().on());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String n(String str, boolean z) {
        HashMap map = new HashMap();
        if (z) {
            map.put("alecfc", "1");
        } else {
            map.put("alecfc", "0");
        }
        try {
            return n0.o(str, map);
        } catch (Throwable unused) {
            return str;
        }
    }

    @Override // com.thinkup.basead.om.n.m
    public final com.thinkup.basead.om.n.o0 o(Context context, oom oomVar, ooo oooVar, n nVar) {
        return new o(context, oomVar, oooVar, nVar);
    }

    @Override // com.thinkup.basead.om.n.m
    public final boolean o(o00 o00Var, oom oomVar) {
        ArrayList<o0> arrayList;
        ArrayList<o0> arrayList2;
        oo ooVarM = m(o00Var, oomVar);
        int i = oomVar.mm;
        int i2 = oomVar.mn;
        if (i2 >= 0) {
            i = i2;
        }
        if (String.valueOf(i).equals("0") || String.valueOf(i).equals("2")) {
            return true;
        }
        if (String.valueOf(i).equals("4")) {
            if (ooVarM != null && (arrayList2 = ooVarM.moo) != null && arrayList2.size() > 0) {
                return com.thinkup.expressad.splash.n.o0.o(ooVarM.moo.get(0));
            }
        } else if (ooVarM != null && (arrayList = ooVarM.moo) != null && arrayList.size() > 0) {
            return com.thinkup.expressad.videocommon.m.nn.m(ooVarM.moo);
        }
        return false;
    }

    private void o(o00 o00Var, oom oomVar, oo ooVar, com.thinkup.basead.om.n.oo ooVar2) {
        o0n.m().m(new AnonymousClass1(o00Var, oomVar, ooVar, ooVar2));
    }

    private void o(String str, oom oomVar, com.thinkup.basead.om.n.oo ooVar) {
        this.o.remove(oomVar.m + oomVar.o);
        if (ooVar != null) {
            ooVar.o(on.o(on.no, str));
        }
    }

    private static void o(o00 o00Var, o0 o0Var) {
        o00Var.om0(o0Var.on0o());
        o00Var.nn(o0Var.ono0());
        o00Var.no(o0Var.on0m());
        o00Var.nm(o0Var.on0n());
        o00Var.oon(o0Var.nmm());
        o00Var.oom(o0Var.nn0());
        nnm nnmVarOoom = o00Var.ooom();
        if (nnmVarOoom == null) {
            nnmVarOoom = new nnm();
            o00Var.o(nnmVarOoom);
        }
        com.thinkup.expressad.foundation.o0.o00 o00VarMon = o0Var.mon();
        if (o00VarMon != null) {
            nnmVarOoom.m(o00VarMon.o());
            nnmVarOoom.n(o00VarMon.m());
            nnmVarOoom.o0(o00VarMon.n());
        }
        o((ooo) o00Var, o0Var);
    }

    private static void o(o00 o00Var, List<o0> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<o0> it = list.iterator();
        while (it.hasNext()) {
            it.next().ooo(o00Var.ono());
        }
    }

    private static void o(oom oomVar, List<o0> list) {
        oon oonVar;
        int i = oomVar.mm;
        int i2 = oomVar.mn;
        if (i2 >= 0) {
            i = i2;
        }
        o0 o0Var = list.get(0);
        if ((i == 1 || i == 3) && o0Var != null) {
            o0Var.n(oomVar.nn.mo0());
        }
        if (o0Var == null || (oonVar = oomVar.nn) == null) {
            return;
        }
        o0Var.o0o(oonVar.onon());
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.thinkup.basead.m.n o(com.thinkup.basead.m.n r6, com.thinkup.expressad.foundation.o0.o0 r7) {
        /*
            com.thinkup.core.common.on.ooo r0 = r6.m()
            com.thinkup.core.common.on.oon r0 = r0.o0m()
            com.thinkup.core.common.on.ooo r1 = r6.m()
            java.lang.String r1 = r1.oom()
            java.lang.String r2 = r7.on00()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L22
            com.thinkup.core.common.on.ooo r0 = r6.m()
            o(r0, r7)
            return r6
        L22:
            com.thinkup.core.common.on.o00 r1 = new com.thinkup.core.common.on.o00
            r1.<init>()
            com.thinkup.core.common.on.ooo r2 = r6.m()
            boolean r2 = r2 instanceof com.thinkup.core.common.on.o00
            if (r2 == 0) goto L49
            com.thinkup.core.common.on.ooo r2 = r6.m()
            com.thinkup.core.common.on.o00 r2 = (com.thinkup.core.common.on.o00) r2
            long r2 = r2.o0nm()
            r1.o0(r2)
            com.thinkup.core.common.on.ooo r2 = r6.m()
            com.thinkup.core.common.on.o00 r2 = (com.thinkup.core.common.on.o00) r2
            com.thinkup.core.common.on.nnm r2 = r2.ooom()
            r1.o(r2)
        L49:
            o(r1, r7)
            java.lang.String r2 = r7.on00()
            r1.mn(r2)
            int r2 = r7.mn0()
            r3 = 2
            if (r2 == 0) goto L86
            r4 = 1
            if (r2 == r4) goto L82
            if (r2 == r3) goto L82
            r4 = 4
            r5 = 3
            if (r2 == r5) goto L7e
            if (r2 == r4) goto L7a
            r4 = 5
            if (r2 == r4) goto L86
            r4 = 8
            if (r2 == r4) goto L7a
            r4 = 9
            if (r2 == r4) goto L86
            r3 = 12
            if (r2 == r3) goto L75
            goto L89
        L75:
            r2 = 6
            r1.m0(r2)
            goto L89
        L7a:
            r1.m0(r5)
            goto L89
        L7e:
            r1.m0(r4)
            goto L89
        L82:
            r1.m0(r4)
            goto L89
        L86:
            r1.m0(r3)
        L89:
            com.thinkup.expressad.foundation.o0.m r7 = r7.oono()
            if (r7 == 0) goto Lb2
            java.lang.String r2 = r7.m()
            r1.nmn(r2)
            java.lang.String r2 = r7.om()
            r1.omm(r2)
            java.lang.String r2 = r7.oo()
            r1.omn(r2)
            java.lang.String r2 = r7.n()
            r1.on0(r2)
            java.lang.String r7 = r7.o()
            r1.ono(r7)
        Lb2:
            com.thinkup.core.common.on.oom r6 = r6.n()
            com.thinkup.basead.m.n r7 = new com.thinkup.basead.m.n
            com.thinkup.core.common.n.o0n r2 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r2 = r2.on()
            r3 = 0
            r7.<init>(r2, r6, r1, r3)
            r1.n(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.o.m.o(com.thinkup.basead.m.n, com.thinkup.expressad.foundation.o0.o0):com.thinkup.basead.m.n");
    }

    private static void o(ooo oooVar, o0 o0Var) {
        String[] strArrN0;
        o00 o00Var = oooVar instanceof o00 ? (o00) oooVar : null;
        if (oooVar == null || o0Var == null) {
            return;
        }
        oooVar.oom(o0Var.nn0());
        oooVar.oon(o0Var.nmm());
        oooVar.oo(o0Var.omoo());
        oooVar.o0(o0Var.omo0());
        ArrayList arrayList = new ArrayList();
        arrayList.add(o0Var.nnm() + "&opdptype={opdptype}&apk_ptype={apk_ptype}");
        com.thinkup.expressad.foundation.o0.o00 o00VarMon = o0Var.mon();
        if (o00VarMon != null && (strArrN0 = o00VarMon.n0()) != null) {
            for (String str : strArrN0) {
                arrayList.add(str);
            }
        }
        nnm nnmVarOoom = o00Var.ooom();
        if (nnmVarOoom == null) {
            nnmVarOoom = new nnm();
            o00Var.o(nnmVarOoom);
        }
        nnmVarOoom.o((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public static /* synthetic */ void o(m mVar, String str, oom oomVar, com.thinkup.basead.om.n.oo ooVar) {
        mVar.o.remove(oomVar.m + oomVar.o);
        if (ooVar != null) {
            ooVar.o(on.o(on.no, str));
        }
    }
}
