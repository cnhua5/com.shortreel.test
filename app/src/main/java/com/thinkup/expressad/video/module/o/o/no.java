package com.thinkup.expressad.video.module.o.o;

import com.thinkup.expressad.video.module.TUContainerView;
import com.thinkup.expressad.video.module.TUVideoView;

/* loaded from: classes7.dex */
public final class no extends nn {
    public static final long nno = 3000;
    private TUVideoView nnn;
    private TUContainerView o000;
    private final com.thinkup.core.common.o0n.o o00m;
    private boolean o00n;
    private int o00o;
    private boolean o0o0;
    private int o0om;
    private final com.thinkup.core.common.o0n.m o0on;
    private int o0oo;

    /* renamed from: com.thinkup.expressad.video.module.o.o.no$1 */
    public class AnonymousClass1 implements com.thinkup.core.common.o0n.m {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            no.this.o000.showVideoClickView(-1);
            no.this.nnn.soundOperate(0, 2);
        }
    }

    public no(TUVideoView tUVideoView, TUContainerView tUContainerView, com.thinkup.expressad.foundation.o0.o0 o0Var, com.thinkup.expressad.videocommon.n.n nVar, com.thinkup.expressad.videocommon.m.o oVar, String str, String str2, int i, int i2, com.thinkup.expressad.video.module.o.o oVar2, int i3, boolean z, int i4) {
        super(o0Var, nVar, oVar, str, str2, oVar2, i3, z);
        this.o00m = com.thinkup.core.common.o0n.o0.o();
        this.o00n = false;
        this.o0o0 = false;
        this.o0oo = 1;
        this.o0on = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.expressad.video.module.o.o.no.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                no.this.o000.showVideoClickView(-1);
                no.this.nnn.soundOperate(0, 2);
            }
        };
        this.nnn = tUVideoView;
        this.o000 = tUContainerView;
        this.o0om = i;
        this.o00o = i2;
        this.o0oo = i4;
        if (tUVideoView != null) {
            this.o00n = tUVideoView.getVideoSkipTime() == 0;
        }
        if (tUVideoView == null || tUContainerView == null) {
            this.n0n = false;
        }
    }

    private void m0() {
        on();
        this.o00m.o(this.o0on);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void mo() {
        /*
            r4 = this;
            com.thinkup.expressad.foundation.o0.o0 r0 = r4.no0
            if (r0 == 0) goto L70
            int r0 = r0.mn()
            r1 = 5
            if (r0 != r1) goto L70
            com.thinkup.expressad.video.module.TUVideoView r0 = r4.nnn
            if (r0 == 0) goto L5c
            java.util.List<com.thinkup.expressad.foundation.o0.o0> r0 = r0.mCampOrderViewData
            if (r0 == 0) goto L5c
            r0 = 0
            r1 = r0
        L15:
            com.thinkup.expressad.video.module.TUVideoView r2 = r4.nnn
            java.util.List<com.thinkup.expressad.foundation.o0.o0> r2 = r2.mCampOrderViewData
            int r2 = r2.size()
            if (r1 >= r2) goto L45
            com.thinkup.expressad.video.module.TUVideoView r2 = r4.nnn
            java.util.List<com.thinkup.expressad.foundation.o0.o0> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            if (r2 == 0) goto L42
            com.thinkup.expressad.video.module.TUVideoView r2 = r4.nnn
            java.util.List<com.thinkup.expressad.foundation.o0.o0> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            com.thinkup.expressad.foundation.o0.o0 r2 = (com.thinkup.expressad.foundation.o0.o0) r2
            java.lang.String r2 = r2.on00()
            com.thinkup.expressad.foundation.o0.o0 r3 = r4.no0
            java.lang.String r3 = r3.on00()
            if (r2 != r3) goto L42
            int r0 = r1 + (-1)
            goto L45
        L42:
            int r1 = r1 + 1
            goto L15
        L45:
            if (r0 < 0) goto L5c
            com.thinkup.expressad.video.module.TUVideoView r1 = r4.nnn
            java.util.List<com.thinkup.expressad.foundation.o0.o0> r1 = r1.mCampOrderViewData
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L5c
            com.thinkup.expressad.video.module.TUVideoView r1 = r4.nnn
            java.util.List<com.thinkup.expressad.foundation.o0.o0> r1 = r1.mCampOrderViewData
            java.lang.Object r0 = r1.get(r0)
            com.thinkup.expressad.foundation.o0.o0 r0 = (com.thinkup.expressad.foundation.o0.o0) r0
            goto L5d
        L5c:
            r0 = 0
        L5d:
            if (r0 == 0) goto L70
            com.thinkup.expressad.video.module.TUVideoView r1 = r4.nnn
            if (r1 == 0) goto L66
            r1.setCampaign(r0)
        L66:
            com.thinkup.expressad.video.module.TUContainerView r1 = r4.o000
            if (r1 == 0) goto L6d
            r1.setCampaign(r0)
        L6d:
            r4.o(r0)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.module.o.o.no.mo():void");
    }

    private void on() {
        this.o00m.m(this.o0on);
    }

    /* JADX WARN: Removed duplicated region for block: B:321:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x02bb  */
    @Override // com.thinkup.expressad.video.module.o.o.nn, com.thinkup.expressad.video.module.o.o.mn, com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 828
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.module.o.o.no.o(int, java.lang.Object):void");
    }

    private void o(int i, int i2) {
        com.thinkup.expressad.foundation.o0.o0 o0Var;
        if (this.o00n || this.nnn == null || (o0Var = this.no0) == null) {
            return;
        }
        int i3 = this.o00o;
        char c = (i3 < 0 || i < i3) ? (char) 1 : (char) 2;
        if (c != 2 && (o0Var.mo() != 0 ? i > this.no0.mo() : this.nnn.mCurrPlayNum > 1)) {
            c = 2;
        }
        if (c != 2 && this.nnn.mCurrPlayNum > 1 && i == i2) {
            c = 2;
        }
        if (c == 2) {
            this.nnn.closeVideoOperate(0, 2);
            this.o00n = true;
        }
    }
}
