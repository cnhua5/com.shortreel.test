package com.thinkup.basead.m;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.thinkup.basead.handler.OfferClickHandler;
import com.thinkup.basead.m.m.nm;
import com.thinkup.basead.m.m.nn;
import com.thinkup.basead.m.m.o;
import com.thinkup.core.api.IOfferClickHandler;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class n {
    public static final int m = 2;
    public static final int m0 = 1;
    public static final int n = 3;
    public static final int o = 1;
    public static final int o0 = 4;
    public static final int om = 7;
    public static final int on = 0;
    public static final int oo = 6;
    Context mn;
    ooo mo;
    oom n0;
    IOfferClickHandler no;
    private com.thinkup.basead.m.m.mn o00;
    private o.C0484o o0m;
    private com.thinkup.basead.m.m.m0 o0n;
    private com.thinkup.basead.m.m.m o0o;
    private com.thinkup.basead.m.m.on om0;
    private com.thinkup.basead.m.m.o0 oo0;
    private com.thinkup.basead.m.m.mo oom;
    private nn oon;
    private com.thinkup.basead.m.m.n ooo;
    private final String nm = n.class.getSimpleName();
    private final int nn = 10;
    boolean mm = false;

    /* renamed from: com.thinkup.basead.m.n$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ com.thinkup.basead.o0.mm o;

        /* renamed from: com.thinkup.basead.m.n$1$1 */
        public class C04851 implements com.thinkup.core.common.mm.o {
            final /* synthetic */ com.thinkup.basead.m.m.oo o;

            /* renamed from: com.thinkup.basead.m.n$1$1$1 */
            public class RunnableC04861 implements Runnable {
                public RunnableC04861() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C04851 c04851 = C04851.this;
                    n.this.o(ooVar);
                }
            }

            public C04851(com.thinkup.basead.m.m.oo ooVar) {
                ooVar = ooVar;
            }

            @Override // com.thinkup.core.common.mm.o
            public final void o(boolean z) {
                if (z) {
                    com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.basead.m.n.1.1.1
                        public RunnableC04861() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C04851 c04851 = C04851.this;
                            n.this.o(ooVar);
                        }
                    }, 2);
                } else if (n.this.o0o != null) {
                    n.this.o0o.n();
                }
            }
        }

        public AnonymousClass1(com.thinkup.basead.o0.mm mmVar) {
            this.o = mmVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (n.this.o0n.o().o()) {
                return;
            }
            n nVar = n.this;
            int iOm = oo.om(nVar.mo, nVar.n0);
            if (iOm == 1) {
                n.this.ooo.o(n.this.ooo.o0(), com.thinkup.basead.m.m.oo.HANDLE_SUCCESS_WITH_WEB_CLICK);
                nm nmVarO = n.this.oo0.o();
                n nVar2 = n.this;
                com.thinkup.core.common.oo0.oo.o(nVar2.mo, nVar2.n0, 1, nmVarO.o() ? 1 : 2);
                return;
            }
            boolean z = false;
            if (iOm > 1) {
                n nVar3 = n.this;
                com.thinkup.core.common.oo0.oo.o(nVar3.mo, nVar3.n0, iOm, 0);
            }
            com.thinkup.basead.m.m.oo ooVar = com.thinkup.basead.m.m.oo.NO_HANDLE;
            if (n.this.n0.nn.oom() != 2) {
                ooVar = n.this.oo0.o().o() ? com.thinkup.basead.m.m.oo.HANDLE_SUCCESS : com.thinkup.basead.m.m.oo.HANDLE_FAIL;
            }
            com.thinkup.basead.m.m.oo ooVar2 = com.thinkup.basead.m.m.oo.HANDLE_SUCCESS;
            if (ooVar == ooVar2 && n.this.n0.nn.oom() == 1) {
                return;
            }
            o0m o0mVarN = o0n.m().n();
            if (o0mVarN != null && o0mVarN.o()) {
                z = true;
            }
            if (this.o.no || n.this.mo.moo() != 4 || 1 != n.this.n0.nn.omo() || !z || ooVar == ooVar2) {
                n.this.o(ooVar);
            } else {
                n nVar4 = n.this;
                o0mVarN.openDataConfirmDialog(nVar4.mn, nVar4.mo, nVar4.n0, new com.thinkup.core.common.mm.o() { // from class: com.thinkup.basead.m.n.1.1
                    final /* synthetic */ com.thinkup.basead.m.m.oo o;

                    /* renamed from: com.thinkup.basead.m.n$1$1$1 */
                    public class RunnableC04861 implements Runnable {
                        public RunnableC04861() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C04851 c04851 = C04851.this;
                            n.this.o(ooVar);
                        }
                    }

                    public C04851(com.thinkup.basead.m.m.oo ooVar3) {
                        ooVar = ooVar3;
                    }

                    @Override // com.thinkup.core.common.mm.o
                    public final void o(boolean z2) {
                        if (z2) {
                            com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.basead.m.n.1.1.1
                                public RunnableC04861() {
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C04851 c04851 = C04851.this;
                                    n.this.o(ooVar);
                                }
                            }, 2);
                        } else if (n.this.o0o != null) {
                            n.this.o0o.n();
                        }
                    }
                });
            }
        }
    }

    /* renamed from: com.thinkup.basead.m.n$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context contextOn = o0n.m().on();
            if (contextOn != null) {
                Context applicationContext = contextOn.getApplicationContext();
                try {
                    Toast.makeText(applicationContext.getApplicationContext(), o0o.o(applicationContext, "myoffer_click_no_response", "string"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public interface o {
        void m();

        void n();

        void o();

        void o(boolean z);

        boolean o(String str, IOfferClickHandler iOfferClickHandler);
    }

    public n(Context context, oom oomVar, ooo oooVar, View view) {
        this.mo = oooVar;
        this.n0 = oomVar;
        this.mn = context.getApplicationContext();
        this.mo.m0(oomVar.o0);
        this.no = new OfferClickHandler();
        this.o00 = new com.thinkup.basead.m.m.mn(oooVar, oomVar);
        this.o0o = new com.thinkup.basead.m.m.m();
        o.C0484o c0484o = new o.C0484o();
        this.o0m = c0484o;
        c0484o.o = this.mn;
        c0484o.m = this.mo;
        c0484o.n = this.n0;
        c0484o.o0 = this.o00;
        c0484o.oo = this.o0o;
        c0484o.om = this.no;
        this.o0n = new com.thinkup.basead.m.m.m0(c0484o);
        this.oo0 = new com.thinkup.basead.m.m.o0(this.o0m);
        this.ooo = new com.thinkup.basead.m.m.n(this.o0m);
        this.oom = new com.thinkup.basead.m.m.mo(this.o0m);
        this.oon = new nn(this.o0m);
        this.om0 = new com.thinkup.basead.m.m.on(this.o0m);
        if (view != null) {
            this.oo0.o(new WeakReference<>(view));
        }
        this.oo0.o(this.ooo);
        this.ooo.o(this.oo0);
    }

    public final ooo m() {
        return this.mo;
    }

    public final oom n() {
        return this.n0;
    }

    public final void o(o oVar) {
        com.thinkup.basead.m.m.m mVar = this.o0o;
        if (mVar != null) {
            mVar.o(oVar);
        }
    }

    public final void o0() {
        this.mm = true;
        com.thinkup.basead.m.m.m mVar = this.o0o;
        if (mVar != null) {
            mVar.om();
            this.o0o = null;
        }
        com.thinkup.basead.m.m.o0 o0Var = this.oo0;
        if (o0Var != null) {
            o0Var.n();
        }
    }

    public final boolean o() {
        com.thinkup.basead.m.m.m mVar = this.o0o;
        if (mVar != null) {
            return mVar.oo();
        }
        return false;
    }

    public final void o(com.thinkup.basead.o0.mm mmVar) {
        if (this.mm || o()) {
            return;
        }
        com.thinkup.basead.m.m.mn mnVar = this.o00;
        if (mnVar != null) {
            mnVar.o(mmVar);
        }
        com.thinkup.basead.m.m.m mVar = this.o0o;
        if (mVar != null) {
            mVar.o0();
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new AnonymousClass1(mmVar), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x003a A[PHI: r3
  0x003a: PHI (r3v3 com.thinkup.basead.m.m.nm) = 
  (r3v1 com.thinkup.basead.m.m.nm)
  (r3v4 com.thinkup.basead.m.m.nm)
  (r3v6 com.thinkup.basead.m.m.nm)
  (r3v8 com.thinkup.basead.m.m.nm)
 binds: [B:99:0x0093, B:90:0x006c, B:83:0x0053, B:74:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.thinkup.basead.m.m.oo r5) {
        /*
            r4 = this;
            com.thinkup.core.common.on.ooo r0 = r4.mo
            int r0 = r0.moo()
            com.thinkup.basead.m.m.n r1 = r4.ooo
            java.lang.String r1 = r1.o0()
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L83
            r2 = 2
            if (r0 == r2) goto L7c
            r2 = 3
            if (r0 == r2) goto L75
            r2 = 4
            if (r0 == r2) goto L5c
            r2 = 6
            if (r0 == r2) goto L43
            r2 = 7
            if (r0 == r2) goto L27
            com.thinkup.basead.m.m.n r0 = r4.ooo
            com.thinkup.basead.m.m.nm r5 = r0.o(r1, r5)
            goto L9b
        L27:
            com.thinkup.basead.m.m.oo r0 = com.thinkup.basead.m.m.oo.HANDLE_SUCCESS
            if (r5 == r0) goto L31
            com.thinkup.basead.m.m.on r0 = r4.om0
            com.thinkup.basead.m.m.nm r3 = r0.o()
        L31:
            if (r3 == 0) goto L3c
            boolean r0 = r3.o()
            if (r0 != 0) goto L3a
            goto L3c
        L3a:
            r5 = r3
            goto L9b
        L3c:
            com.thinkup.basead.m.m.n r0 = r4.ooo
            com.thinkup.basead.m.m.nm r5 = r0.o(r1, r5)
            goto L9b
        L43:
            com.thinkup.basead.m.m.oo r0 = com.thinkup.basead.m.m.oo.HANDLE_SUCCESS
            if (r5 == r0) goto L4d
            com.thinkup.basead.m.m.nn r0 = r4.oon
            com.thinkup.basead.m.m.nm r3 = r0.o()
        L4d:
            if (r3 == 0) goto L55
            boolean r0 = r3.o()
            if (r0 != 0) goto L3a
        L55:
            com.thinkup.basead.m.m.n r0 = r4.ooo
            com.thinkup.basead.m.m.nm r5 = r0.o(r1, r5)
            goto L9b
        L5c:
            com.thinkup.basead.m.m.oo r0 = com.thinkup.basead.m.m.oo.HANDLE_SUCCESS
            if (r5 == r0) goto L66
            com.thinkup.basead.m.m.mo r0 = r4.oom
            com.thinkup.basead.m.m.nm r3 = r0.o()
        L66:
            if (r3 == 0) goto L6e
            boolean r0 = r3.o()
            if (r0 != 0) goto L3a
        L6e:
            com.thinkup.basead.m.m.n r0 = r4.ooo
            com.thinkup.basead.m.m.nm r5 = r0.o(r1, r5)
            goto L9b
        L75:
            com.thinkup.basead.m.m.n r0 = r4.ooo
            com.thinkup.basead.m.m.nm r5 = r0.o(r1, r5)
            goto L9b
        L7c:
            com.thinkup.basead.m.m.n r0 = r4.ooo
            com.thinkup.basead.m.m.nm r5 = r0.o(r1, r5)
            goto L9b
        L83:
            com.thinkup.basead.m.m.oo r0 = com.thinkup.basead.m.m.oo.HANDLE_SUCCESS
            if (r5 == r0) goto L8d
            com.thinkup.basead.m.m.mo r0 = r4.oom
            com.thinkup.basead.m.m.nm r3 = r0.o()
        L8d:
            if (r3 == 0) goto L95
            boolean r0 = r3.o()
            if (r0 != 0) goto L3a
        L95:
            com.thinkup.basead.m.m.n r0 = r4.ooo
            com.thinkup.basead.m.m.nm r5 = r0.o(r1, r5)
        L9b:
            if (r5 == 0) goto Laf
            boolean r5 = r5.o()
            if (r5 != 0) goto Laf
            com.thinkup.core.common.n.o0n r5 = com.thinkup.core.common.n.o0n.m()
            com.thinkup.basead.m.n$2 r0 = new com.thinkup.basead.m.n$2
            r0.<init>()
            r5.m(r0)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.m.n.o(com.thinkup.basead.m.m.oo):void");
    }
}
