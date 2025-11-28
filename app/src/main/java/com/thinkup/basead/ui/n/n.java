package com.thinkup.basead.ui.n;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.basead.ui.CountDownView;
import com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.n;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public final class n extends o {
    com.thinkup.basead.ui.om.o nn;
    int o00;
    private RedPacketPage o0m;
    int o0o;

    /* renamed from: com.thinkup.basead.ui.n.n$1 */
    public class AnonymousClass1 implements m.o {

        /* renamed from: com.thinkup.basead.ui.n.n$1$1 */
        public class ViewOnClickListenerC05151 implements View.OnClickListener {
            public ViewOnClickListenerC05151() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.o oVar = n.this.m0;
                if (oVar != null) {
                    oVar.m();
                }
            }
        }

        public AnonymousClass1() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0010  */
        @Override // com.thinkup.basead.ui.om.m.o
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void o(int r6, int r7) {
            /*
                r5 = this;
                r0 = 2
                r1 = 1
                r2 = 0
                switch(r7) {
                    case 27: goto L21;
                    case 28: goto L1a;
                    case 29: goto L13;
                    case 30: goto L11;
                    case 31: goto L9;
                    default: goto L6;
                }
            L6:
                r0 = r2
            L7:
                r1 = r0
                goto L3c
            L9:
                com.thinkup.basead.ui.n.n r0 = com.thinkup.basead.ui.n.n.this
                int r0 = r0.o0o
                if (r0 <= 0) goto L10
                goto L11
            L10:
                r1 = r2
            L11:
                r0 = r2
                goto L3c
            L13:
                com.thinkup.basead.ui.n.n r0 = com.thinkup.basead.ui.n.n.this
                int r0 = r0.o00
                if (r0 <= 0) goto L10
                goto L11
            L1a:
                com.thinkup.basead.ui.n.n r3 = com.thinkup.basead.ui.n.n.this
                int r3 = r3.o00
                if (r3 < r0) goto L10
                goto L11
            L21:
                com.thinkup.basead.ui.n.n r3 = com.thinkup.basead.ui.n.n.this
                com.thinkup.core.common.on.oom r3 = r3.n
                com.thinkup.core.common.on.oon r3 = r3.nn
                int r3 = r3.om0n()
                if (r3 != r0) goto L2f
                r0 = r1
                goto L30
            L2f:
                r0 = r2
            L30:
                if (r0 != 0) goto L7
                com.thinkup.basead.ui.n.n r3 = com.thinkup.basead.ui.n.n.this
                com.thinkup.basead.ui.CountDownView r4 = r3.nm
                com.thinkup.core.common.on.oom r3 = r3.n
                com.thinkup.basead.ui.om.m.o(r4, r1, r3, r2)
                goto L7
            L3c:
                if (r1 == 0) goto L47
                com.thinkup.basead.ui.n.n r1 = com.thinkup.basead.ui.n.n.this
                com.thinkup.basead.ui.improveclick.m$o r1 = r1.oo
                if (r1 == 0) goto L47
                r1.o(r6, r7)
            L47:
                if (r0 == 0) goto L76
                com.thinkup.basead.ui.n.n r6 = com.thinkup.basead.ui.n.n.this
                com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage r6 = com.thinkup.basead.ui.n.n.o(r6)
                if (r6 == 0) goto L63
                com.thinkup.basead.ui.n.n r6 = com.thinkup.basead.ui.n.n.this
                com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage r6 = com.thinkup.basead.ui.n.n.o(r6)
                com.thinkup.core.common.ooo.mon.o(r6)
                com.thinkup.basead.ui.n.n r6 = com.thinkup.basead.ui.n.n.this
                com.thinkup.basead.ui.improveclick.n$o r6 = r6.m0
                if (r6 == 0) goto L63
                r6.o(r2)
            L63:
                com.thinkup.basead.ui.n.n r6 = com.thinkup.basead.ui.n.n.this
                com.thinkup.basead.ui.CountDownView r6 = r6.nm
                r6.setVisibility(r2)
                com.thinkup.basead.ui.n.n r6 = com.thinkup.basead.ui.n.n.this
                com.thinkup.basead.ui.CountDownView r6 = r6.nm
                com.thinkup.basead.ui.n.n$1$1 r7 = new com.thinkup.basead.ui.n.n$1$1
                r7.<init>()
                r6.setOnClickListener(r7)
            L76:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.n.n.AnonymousClass1.o(int, int):void");
        }
    }

    /* renamed from: com.thinkup.basead.ui.n.n$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            n.o oVar = n.this.m0;
            if (oVar != null) {
                oVar.m();
            }
        }
    }

    public n(Context context, ooo oooVar, oom oomVar, m.o oVar, int i, ViewGroup viewGroup) {
        super(context, oooVar, oomVar, oVar, i, viewGroup);
    }

    @Override // com.thinkup.basead.ui.n.o
    public final void o(ViewGroup viewGroup) {
        super.o(viewGroup);
        this.o00 = this.n.nn.omo0() / 10;
        this.o0o = this.n.nn.omo0() % 10;
        this.o0m = new RedPacketPage(this.o);
        com.thinkup.basead.ui.om.o oVar = new com.thinkup.basead.ui.om.o(this.m, this.n);
        this.nn = oVar;
        oVar.m(this.o0m);
        this.o0m.setOpenIconClickClickAction(this.n.nn.om0n());
        this.o0m.setRedPacketClickListener(new m.o() { // from class: com.thinkup.basead.ui.n.n.1

            /* renamed from: com.thinkup.basead.ui.n.n$1$1 */
            public class ViewOnClickListenerC05151 implements View.OnClickListener {
                public ViewOnClickListenerC05151() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n.o oVar = n.this.m0;
                    if (oVar != null) {
                        oVar.m();
                    }
                }
            }

            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.ui.om.m.o
            public final void o(int v, int v2) {
                /*
                    this = this;
                    r0 = 2
                    r1 = 1
                    r2 = 0
                    switch(r7) {
                        case 27: goto L21;
                        case 28: goto L1a;
                        case 29: goto L13;
                        case 30: goto L11;
                        case 31: goto L9;
                        default: goto L6;
                    }
                L6:
                    r0 = r2
                L7:
                    r1 = r0
                    goto L3c
                L9:
                    com.thinkup.basead.ui.n.n r0 = com.thinkup.basead.ui.n.n.this
                    int r0 = r0.o0o
                    if (r0 <= 0) goto L10
                    goto L11
                L10:
                    r1 = r2
                L11:
                    r0 = r2
                    goto L3c
                L13:
                    com.thinkup.basead.ui.n.n r0 = com.thinkup.basead.ui.n.n.this
                    int r0 = r0.o00
                    if (r0 <= 0) goto L10
                    goto L11
                L1a:
                    com.thinkup.basead.ui.n.n r3 = com.thinkup.basead.ui.n.n.this
                    int r3 = r3.o00
                    if (r3 < r0) goto L10
                    goto L11
                L21:
                    com.thinkup.basead.ui.n.n r3 = com.thinkup.basead.ui.n.n.this
                    com.thinkup.core.common.on.oom r3 = r3.n
                    com.thinkup.core.common.on.oon r3 = r3.nn
                    int r3 = r3.om0n()
                    if (r3 != r0) goto L2f
                    r0 = r1
                    goto L30
                L2f:
                    r0 = r2
                L30:
                    if (r0 != 0) goto L7
                    com.thinkup.basead.ui.n.n r3 = com.thinkup.basead.ui.n.n.this
                    com.thinkup.basead.ui.CountDownView r4 = r3.nm
                    com.thinkup.core.common.on.oom r3 = r3.n
                    com.thinkup.basead.ui.om.m.o(r4, r1, r3, r2)
                    goto L7
                L3c:
                    if (r1 == 0) goto L47
                    com.thinkup.basead.ui.n.n r1 = com.thinkup.basead.ui.n.n.this
                    com.thinkup.basead.ui.improveclick.m$o r1 = r1.oo
                    if (r1 == 0) goto L47
                    r1.o(r6, r7)
                L47:
                    if (r0 == 0) goto L76
                    com.thinkup.basead.ui.n.n r6 = com.thinkup.basead.ui.n.n.this
                    com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage r6 = com.thinkup.basead.ui.n.n.o(r6)
                    if (r6 == 0) goto L63
                    com.thinkup.basead.ui.n.n r6 = com.thinkup.basead.ui.n.n.this
                    com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage r6 = com.thinkup.basead.ui.n.n.o(r6)
                    com.thinkup.core.common.ooo.mon.o(r6)
                    com.thinkup.basead.ui.n.n r6 = com.thinkup.basead.ui.n.n.this
                    com.thinkup.basead.ui.improveclick.n$o r6 = r6.m0
                    if (r6 == 0) goto L63
                    r6.o(r2)
                L63:
                    com.thinkup.basead.ui.n.n r6 = com.thinkup.basead.ui.n.n.this
                    com.thinkup.basead.ui.CountDownView r6 = r6.nm
                    r6.setVisibility(r2)
                    com.thinkup.basead.ui.n.n r6 = com.thinkup.basead.ui.n.n.this
                    com.thinkup.basead.ui.CountDownView r6 = r6.nm
                    com.thinkup.basead.ui.n.n$1$1 r7 = new com.thinkup.basead.ui.n.n$1$1
                    r7.<init>()
                    r6.setOnClickListener(r7)
                L76:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.n.n.AnonymousClass1.o(int, int):void");
            }
        });
        ooo oooVar = this.m;
        if (oooVar != null) {
            String strOm0 = oooVar.om0();
            ooo oooVar2 = this.m;
            if ((oooVar2 instanceof o00) && !TextUtils.isEmpty(((o00) oooVar2).oomm())) {
                strOm0 = ((o00) this.m).oomm();
            }
            this.o0m.setAdTitle(TextUtils.isEmpty(strOm0) ? "" : !TextUtils.isEmpty(this.n.nn.oonn()) ? this.n.nn.oonn().replace("{__sender__}", "") : this.o.getResources().getString(o0o.o(this.o, "myoffer_red_packet_title_text", "string"), strOm0));
            this.o0m.setAdBless(this.n.nn.om00());
            if (TextUtils.isEmpty(this.m.omm())) {
                this.o0m.setAdIconUrl(this.m.on0());
            } else {
                this.o0m.setAdIconUrl(this.m.omm());
            }
            this.o0m.setAdNotice(this.n.nn.om0m(), this.m.moo());
            this.o0m.setCTAText(this.n.nn.omnm());
        }
        viewGroup.addView(this.o0m, -1, -1);
        m(this.n.nn.oonm());
        CountDownView countDownView = this.nm;
        if (countDownView != null) {
            com.thinkup.basead.ui.om.m.o(countDownView, false, this.n, false);
        }
        n.o oVar2 = this.m0;
        if (oVar2 != null) {
            oVar2.o(true);
        }
    }

    @Override // com.thinkup.basead.ui.n.o
    public final void o() {
        super.o();
        n.o oVar = this.m0;
        if (oVar != null) {
            oVar.o0();
        }
    }

    @Override // com.thinkup.basead.ui.n.o
    public final void o(long j) {
        super.o(j);
        if (this.n0 >= this.no) {
            this.nm.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.n.n.2
                public AnonymousClass2() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n.o oVar = n.this.m0;
                    if (oVar != null) {
                        oVar.m();
                    }
                }
            });
        }
    }
}
