package com.thinkup.basead.ui.guidetoclickv2;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.util.Map;
import java.util.Queue;

/* loaded from: classes7.dex */
public final class o {
    Map<String, Object> m;
    private int m0;
    private m mm;
    private m.o mn;
    private View mo;
    BaseG2CV2View.m n = new BaseG2CV2View.m() { // from class: com.thinkup.basead.ui.guidetoclickv2.o.1
        @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View.m
        public final void m() {
            Object obj;
            Map<String, Object> map = o.this.m;
            if (map != null && (obj = map.get(om.o.n)) != null && (obj instanceof com.thinkup.basead.on.om)) {
                ((com.thinkup.basead.on.om) obj).onTUImproveClickViewRenderFail(2);
            }
            o.this.n();
        }

        @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View.m
        public final void o() {
            o.this.om();
        }
    };
    Queue<m> o;
    private Context o0;
    private oom om;
    private RelativeLayout on;
    private ooo oo;

    /* renamed from: com.thinkup.basead.ui.guidetoclickv2.o$o, reason: collision with other inner class name */
    public static class C0510o {
        public static int m = 50;
        public static int o = 180;
    }

    public o(Context context, ooo oooVar, oom oomVar, int i, RelativeLayout relativeLayout, View view, m.o oVar) {
        this.o0 = context;
        this.oo = oooVar;
        this.om = oomVar;
        this.m0 = i;
        this.on = relativeLayout;
        this.mo = view;
        this.mn = oVar;
        o0();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00af A[PHI: r9
  0x00af: PHI (r9v7 boolean) = (r9v6 boolean), (r9v11 boolean), (r9v11 boolean) binds: [B:27:0x0069, B:43:0x00a0, B:45:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o0() {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.guidetoclickv2.o.o0():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void om() {
        on();
        if (this.o.size() > 0) {
            this.mm = this.o.poll();
            oo();
        }
    }

    private void on() {
        m mVar = this.mm;
        if (mVar != null) {
            mVar.n();
            this.mm = null;
        }
    }

    private void oo() {
        m mVar = this.mm;
        if (mVar != null) {
            mVar.o();
        } else {
            om();
        }
    }

    public final void m() {
        m mVar = this.mm;
        if (mVar != null) {
            mVar.m();
        }
    }

    public final void n() {
        m mVar = this.mm;
        if (mVar != null) {
            mVar.m();
        }
        on();
        Queue<m> queue = this.o;
        if (queue != null) {
            queue.clear();
        }
    }

    public final void o() {
        oo();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008c A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean o(int r6, int r7) {
        /*
            r5 = this;
            r0 = 3
            r1 = 0
            r2 = 1
            switch(r6) {
                case 1: goto L8d;
                case 2: goto L7b;
                case 3: goto L74;
                case 4: goto L65;
                case 5: goto L65;
                case 6: goto L8d;
                case 7: goto L8d;
                case 8: goto L14;
                case 9: goto L14;
                case 10: goto L14;
                case 11: goto L8d;
                case 12: goto L8d;
                case 13: goto L8;
                default: goto L6;
            }
        L6:
            goto L8c
        L8:
            com.thinkup.core.common.on.oom r6 = r5.om
            int r6 = r6.mm
            r3 = 4
            if (r6 == r3) goto L11
            if (r6 != r0) goto L8c
        L11:
            if (r7 != r2) goto L8c
            return r1
        L14:
            com.thinkup.core.common.on.oom r0 = r5.om
            int r0 = r0.mm
            if (r0 != r2) goto L1d
            if (r7 != r2) goto L1d
            goto L1e
        L1d:
            r1 = r2
        L1e:
            if (r1 != 0) goto L64
            r7 = 9
            if (r6 != r7) goto L31
            com.thinkup.core.common.ooo.on r7 = com.thinkup.core.common.ooo.on.o()
            java.lang.String r0 = "g2c_chop"
            boolean r7 = r7.m(r0)
            if (r7 != 0) goto L31
            r1 = r2
        L31:
            r7 = 10
            r0 = 8
            if (r6 == r0) goto L39
            if (r6 != r7) goto L46
        L39:
            com.thinkup.core.common.ooo.on r3 = com.thinkup.core.common.ooo.on.o()
            java.lang.String r4 = "g2c_finger_icon_v2"
            boolean r3 = r3.m(r4)
            if (r3 != 0) goto L46
            r1 = r2
        L46:
            if (r6 != r7) goto L55
            com.thinkup.core.common.ooo.on r7 = com.thinkup.core.common.ooo.on.o()
            java.lang.String r3 = "g2c_lucky_bag"
            boolean r7 = r7.m(r3)
            if (r7 != 0) goto L55
            r1 = r2
        L55:
            if (r6 != r0) goto L64
            com.thinkup.core.common.ooo.on r6 = com.thinkup.core.common.ooo.on.o()
            java.lang.String r7 = "g2c_lucky_bag_v2"
            boolean r6 = r6.m(r7)
            if (r6 != 0) goto L64
            return r2
        L64:
            return r1
        L65:
            int r6 = r5.m0
            if (r6 == r2) goto L6e
            r7 = 2
            if (r6 == r7) goto L6e
            if (r6 != r0) goto L8c
        L6e:
            android.view.View r6 = r5.mo
            if (r6 != 0) goto L73
            return r2
        L73:
            return r1
        L74:
            int r6 = r5.m0
            if (r6 == r2) goto L7a
            if (r6 != r0) goto L8c
        L7a:
            return r1
        L7b:
            com.thinkup.core.common.on.ooo r6 = r5.oo
            com.thinkup.core.common.on.oom r7 = r5.om
            boolean r6 = com.thinkup.basead.m.oo.o(r6, r7)
            if (r6 != 0) goto L8c
            int r6 = r5.m0
            if (r6 == r2) goto L8b
            if (r6 != r0) goto L8c
        L8b:
            return r1
        L8c:
            return r2
        L8d:
            r7 = 6
            if (r6 != r7) goto L9d
            com.thinkup.core.common.ooo.on r6 = com.thinkup.core.common.ooo.on.o()
            java.lang.String r7 = "g2c_finger_icon"
            boolean r6 = r6.m(r7)
            if (r6 != 0) goto L9d
            return r2
        L9d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.guidetoclickv2.o.o(int, int):boolean");
    }

    public final void o(Map<String, Object> map) {
        this.m = map;
    }
}
