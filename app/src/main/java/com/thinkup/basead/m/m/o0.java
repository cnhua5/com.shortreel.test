package com.thinkup.basead.m.m;

import android.text.TextUtils;
import android.view.View;
import com.thinkup.basead.m.m.o;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class o0 extends o {
    WeakReference<View> m0;
    private long mm;
    private final long mn;
    private com.thinkup.core.common.ooo.o.n mo;
    private n n0;

    /* renamed from: com.thinkup.basead.m.m.o0$1 */
    public class AnonymousClass1 implements com.thinkup.basead.m.o.m {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.m.o.m
        public final void o(long j) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            o0 o0Var = o0.this;
            oom oomVar = o0Var.o0;
            com.thinkup.core.common.oo0.oo.o(oomVar, oomVar.mm, o0Var.n, j, jCurrentTimeMillis);
        }
    }

    /* renamed from: com.thinkup.basead.m.m.o0$2 */
    public class AnonymousClass2 implements com.thinkup.basead.m.o.n {
        final /* synthetic */ String m;
        final /* synthetic */ int n;
        final /* synthetic */ String o;

        /* renamed from: com.thinkup.basead.m.m.o0$2$1 */
        public class AnonymousClass1 extends com.thinkup.core.common.ooo.o.o {
            public AnonymousClass1() {
            }

            @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
            public final int getImpressionMinPercentageViewed() {
                return 50;
            }

            @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
            public final void recordImpression(View view) {
                if (!TextUtils.isEmpty(AnonymousClass2.this.o)) {
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    if (!anonymousClass2.m.equals(anonymousClass2.o)) {
                        int i = AnonymousClass2.this.n;
                        if (i != 2 && i != 3) {
                            AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                            int i2 = anonymousClass22.n;
                            o0 o0Var = o0.this;
                            com.thinkup.core.common.oo0.oo.m(o0Var.o0, o0Var.n, anonymousClass22.m, anonymousClass22.o, 2);
                            return;
                        }
                        if (System.currentTimeMillis() - o0.this.mm > 5000) {
                            return;
                        }
                        AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                        o0 o0Var2 = o0.this;
                        com.thinkup.core.common.oo0.oo.m(o0Var2.o0, o0Var2.n, anonymousClass23.m, anonymousClass23.o, 0);
                        if (o0.this.o0.nn.onoo() == 1 && o0.this.n0 != null) {
                            o0.this.n0.o(o0.this.n0.o0(), oo.HANDLE_DEEPLINK_REFUSE);
                            return;
                        }
                        return;
                    }
                }
                AnonymousClass2 anonymousClass24 = AnonymousClass2.this;
                o0 o0Var3 = o0.this;
                com.thinkup.core.common.oo0.oo.m(o0Var3.o0, o0Var3.n, anonymousClass24.m, anonymousClass24.o, 1);
            }
        }

        public AnonymousClass2(String str, String str2, int i) {
            this.o = str;
            this.m = str2;
            this.n = i;
        }

        @Override // com.thinkup.basead.m.o.n
        public final void o(boolean z) {
            if (!z) {
                o0 o0Var = o0.this;
                com.thinkup.core.common.oo0.oo.m(o0Var.o0, o0Var.n, this.m, this.o, 3);
                return;
            }
            WeakReference<View> weakReference = o0.this.m0;
            View view = weakReference != null ? weakReference.get() : null;
            if (view != null) {
                if (o0.this.mo != null) {
                    o0.this.mo.m();
                    o0.this.mo = null;
                }
                AnonymousClass1 anonymousClass1 = new com.thinkup.core.common.ooo.o.o() { // from class: com.thinkup.basead.m.m.o0.2.1
                    public AnonymousClass1() {
                    }

                    @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
                    public final int getImpressionMinPercentageViewed() {
                        return 50;
                    }

                    @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
                    public final void recordImpression(View view2) {
                        if (!TextUtils.isEmpty(AnonymousClass2.this.o)) {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            if (!anonymousClass2.m.equals(anonymousClass2.o)) {
                                int i = AnonymousClass2.this.n;
                                if (i != 2 && i != 3) {
                                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                    int i2 = anonymousClass22.n;
                                    o0 o0Var2 = o0.this;
                                    com.thinkup.core.common.oo0.oo.m(o0Var2.o0, o0Var2.n, anonymousClass22.m, anonymousClass22.o, 2);
                                    return;
                                }
                                if (System.currentTimeMillis() - o0.this.mm > 5000) {
                                    return;
                                }
                                AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                                o0 o0Var22 = o0.this;
                                com.thinkup.core.common.oo0.oo.m(o0Var22.o0, o0Var22.n, anonymousClass23.m, anonymousClass23.o, 0);
                                if (o0.this.o0.nn.onoo() == 1 && o0.this.n0 != null) {
                                    o0.this.n0.o(o0.this.n0.o0(), oo.HANDLE_DEEPLINK_REFUSE);
                                    return;
                                }
                                return;
                            }
                        }
                        AnonymousClass2 anonymousClass24 = AnonymousClass2.this;
                        o0 o0Var3 = o0.this;
                        com.thinkup.core.common.oo0.oo.m(o0Var3.o0, o0Var3.n, anonymousClass24.m, anonymousClass24.o, 1);
                    }
                };
                ooo oooVar = o0.this.n;
                int iM0nn = (oooVar == null || oooVar.o0m() == null) ? 1 : o0.this.n.o0m().m0nn();
                o0 o0Var2 = o0.this;
                view.getContext();
                o0Var2.mo = new com.thinkup.core.common.ooo.o.n(iM0nn, 0);
                o0.this.mo.o(view, anonymousClass1);
            }
        }
    }

    public o0(o.C0484o c0484o) {
        super(c0484o);
        this.mm = 0L;
        this.mn = 5000L;
    }

    @Override // com.thinkup.basead.m.m.o, com.thinkup.basead.m.m.no
    public final void n() {
        super.n();
        com.thinkup.core.common.ooo.o.n nVar = this.mo;
        if (nVar != null) {
            nVar.m();
            this.mo = null;
        }
    }

    public final void o(WeakReference<View> weakReference) {
        this.m0 = weakReference;
    }

    public final void o(n nVar) {
        this.n0 = nVar;
    }

    @Override // com.thinkup.basead.m.m.o, com.thinkup.basead.m.m.no
    public final nm o() {
        mn mnVar = this.oo;
        if (mnVar == null) {
            return nm.o(false, "DeeplinkClickAction empty mOfferClickReportNotify");
        }
        com.thinkup.basead.o0.mm mmVarO = mnVar.o();
        if (mmVarO == null) {
            return nm.o(false, "DeeplinkClickAction empty mOfferClickReportNotify");
        }
        mmVarO.mn = new com.thinkup.basead.o0.m();
        com.thinkup.basead.o0.oo ooVarM = m();
        mmVarO.mn.o = ooVarM != null ? ooVarM.n : "";
        com.thinkup.basead.m.m.o(23, this.n, mmVarO);
        if (!TextUtils.isEmpty(this.n.m0o())) {
            String strM0o = this.n.m0o();
            String str = this.o0.o0;
            String strReplaceAll = strM0o.replaceAll("\\{req_id\\}", str != null ? str : "");
            com.thinkup.core.common.nn.o().o(this.n);
            com.thinkup.core.basead.o.m mVarM = com.thinkup.core.basead.o.n.m(this.m, strReplaceAll, this.n, this.o0);
            int iO = mVarM.o();
            if (iO == 0) {
                mmVarO.mn.m = 1;
            } else if (iO != 1) {
                mmVarO.mn.m = 3;
            } else {
                mmVarO.mn.m = 2;
            }
            if (mVarM.o() == 0) {
                com.thinkup.basead.o0.o oVar = mmVarO.mo;
                if (oVar != null) {
                    oVar.mo = true;
                }
                mn mnVar2 = this.oo;
                if (mnVar2 != null) {
                    mnVar2.m();
                }
                new om(this.n, this.o0, strReplaceAll, mmVarO.mo).o();
                com.thinkup.core.common.oo0.oo.o(this.o0, this.n, strReplaceAll, "1", 0, 0, mVarM.m());
                m mVar = this.om;
                if (mVar != null) {
                    mVar.m();
                    this.om.o();
                    this.om.o(true);
                    this.om.n();
                }
                com.thinkup.basead.n.o().o(new com.thinkup.basead.m.o.m() { // from class: com.thinkup.basead.m.m.o0.1
                    public AnonymousClass1() {
                    }

                    @Override // com.thinkup.basead.m.o.m
                    public final void o(long j) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        o0 o0Var = o0.this;
                        oom oomVar = o0Var.o0;
                        com.thinkup.core.common.oo0.oo.o(oomVar, oomVar.mm, o0Var.n, j, jCurrentTimeMillis);
                    }
                });
                com.thinkup.basead.m.m.o(24, this.n, mmVarO);
                if (com.thinkup.basead.m.oo.om(this.n, this.o0) != 1) {
                    String strM0m = this.n.m0m();
                    int iMoo = this.n.moo();
                    this.mm = System.currentTimeMillis();
                    com.thinkup.basead.n.o().o(new AnonymousClass2(strM0m, strReplaceAll, iMoo));
                }
                return nm.o(true, "DeeplinkClickAction execute success");
            }
            com.thinkup.core.common.nn.o().m(this.n);
            if (com.thinkup.basead.m.m.o(this.m, this.n.m0n())) {
                com.thinkup.basead.m.m.o(28, this.n, mmVarO);
            } else {
                com.thinkup.basead.m.m.o(29, this.n, mmVarO);
            }
            com.thinkup.core.common.oo0.oo.o(this.o0, this.n, strReplaceAll, "0", 0, mVarM.o(), mVarM.m());
        }
        return nm.o(false, "DeeplinkClickAction execute fail");
    }

    private void o(String str) {
        String strM0m = this.n.m0m();
        int iMoo = this.n.moo();
        this.mm = System.currentTimeMillis();
        com.thinkup.basead.n.o().o(new AnonymousClass2(strM0m, str, iMoo));
    }
}
