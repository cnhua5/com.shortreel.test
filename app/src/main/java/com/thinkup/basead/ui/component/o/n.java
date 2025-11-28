package com.thinkup.basead.ui.component.o;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.basead.ui.ScanningAnimButton;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public class n extends o {

    /* renamed from: com.thinkup.basead.ui.component.o.n$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ m.o m;
        final /* synthetic */ boolean o;

        public AnonymousClass1(boolean z, m.o oVar) {
            z = z;
            oVar = oVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (z) {
                oVar.o(1, 40);
            } else {
                oVar.o(1, 24);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.component.o.n$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ m.o m;
        final /* synthetic */ boolean o;

        public AnonymousClass2(boolean z, m.o oVar) {
            z = z;
            oVar = oVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (z) {
                oVar.o(1, 41);
            } else {
                oVar.o(1, 25);
            }
        }
    }

    private static boolean o(ooo oooVar, boolean z) {
        if (oooVar == null) {
            return false;
        }
        int iOon0 = oooVar.o0m().oon0();
        return iOon0 != 2 ? iOon0 != 3 ? iOon0 == 4 : !z : z;
    }

    @Override // com.thinkup.basead.ui.component.o.o0
    public void m(ViewGroup viewGroup) {
        LayoutInflater.from(viewGroup.getContext()).inflate(o0o.o(viewGroup.getContext(), "myoffer_cta_button_layout", "layout"), viewGroup);
        this.o = (ScanningAnimButton) viewGroup.findViewById(o0o.o(viewGroup.getContext(), "myoffer_cta_button_major", "id"));
        this.m = (ScanningAnimButton) viewGroup.findViewById(o0o.o(viewGroup.getContext(), "myoffer_cta_button_minor", "id"));
    }

    @Override // com.thinkup.basead.ui.component.o.o0
    public final void n(ViewGroup viewGroup) {
        ScanningAnimButton scanningAnimButton = this.m;
        if (scanningAnimButton != null) {
            scanningAnimButton.setTextColor(Color.parseColor("#FFFFFF"));
            this.m.setBackgroundResource(o0o.o(viewGroup.getContext(), "myoffer_splash_bg_rectangle_btn_cta_asseblem_minor_white", mn.n));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x001c  */
    @Override // com.thinkup.basead.ui.component.o.o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(android.view.ViewGroup r7, com.thinkup.core.common.on.ooo r8, com.thinkup.core.common.on.oom r9, boolean r10, com.thinkup.basead.ui.om.m.o r11) {
        /*
            r6 = this;
            r0 = 0
            if (r8 == 0) goto L1c
            com.thinkup.core.common.on.oon r1 = r8.o0m()
            int r1 = r1.oon0()
            r2 = 2
            if (r1 == r2) goto L1a
            r2 = 3
            if (r1 == r2) goto L17
            r2 = 4
            if (r1 == r2) goto L15
            goto L1c
        L15:
            r1 = 1
            goto L1d
        L17:
            r1 = r10 ^ 1
            goto L1d
        L1a:
            r1 = r10
            goto L1d
        L1c:
            r1 = r0
        L1d:
            com.thinkup.basead.ui.ScanningAnimButton r2 = r6.m
            if (r2 == 0) goto L74
            if (r1 == 0) goto L6f
            android.view.ViewGroup$LayoutParams r2 = r7.getLayoutParams()
            int r3 = r2.width
            if (r3 <= 0) goto L46
            android.content.Context r4 = r7.getContext()
            r5 = 1131413504(0x43700000, float:240.0)
            int r4 = com.thinkup.core.common.ooo.o0o.o(r4, r5)
            if (r3 >= r4) goto L46
            android.content.Context r3 = r7.getContext()
            r4 = 1133772800(0x43940000, float:296.0)
            int r3 = com.thinkup.core.common.ooo.o0o.o(r3, r4)
            r2.width = r3
            r7.setLayoutParams(r2)
        L46:
            com.thinkup.basead.ui.ScanningAnimButton r2 = r6.m
            r2.setVisibility(r0)
            com.thinkup.core.common.on.oon r2 = r9.nn
            java.lang.String r2 = r2.omom()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L62
            com.thinkup.basead.ui.ScanningAnimButton r2 = r6.m
            com.thinkup.core.common.on.oon r9 = r9.nn
            java.lang.String r9 = r9.omom()
            r2.setText(r9)
        L62:
            if (r11 == 0) goto L74
            com.thinkup.basead.ui.ScanningAnimButton r9 = r6.m
            com.thinkup.basead.ui.component.o.n$1 r2 = new com.thinkup.basead.ui.component.o.n$1
            r2.<init>()
            r9.setOnClickListener(r2)
            goto L74
        L6f:
            r9 = 8
            r2.setVisibility(r9)
        L74:
            com.thinkup.basead.ui.ScanningAnimButton r9 = r6.o
            if (r9 == 0) goto Ld1
            java.lang.String r9 = r8.onm()
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 != 0) goto L8c
            com.thinkup.basead.ui.ScanningAnimButton r9 = r6.o
            java.lang.String r2 = r8.onm()
            r9.setText(r2)
            goto L99
        L8c:
            com.thinkup.basead.ui.ScanningAnimButton r9 = r6.o
            android.content.Context r2 = r7.getContext()
            int r2 = com.thinkup.basead.m.oo.o(r2, r8)
            r9.setText(r2)
        L99:
            android.view.ViewParent r9 = r7.getParent()
            if (r9 == 0) goto Lb0
            android.view.ViewParent r9 = r7.getParent()
            boolean r9 = r9 instanceof android.view.ViewGroup
            if (r9 == 0) goto Lb0
            android.view.ViewParent r7 = r7.getParent()
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            r7.setClipChildren(r0)
        Lb0:
            com.thinkup.core.common.on.oon r7 = r8.o0m()
            if (r7 == 0) goto Lc3
            com.thinkup.basead.ui.ScanningAnimButton r7 = r6.o
            com.thinkup.core.common.on.oon r8 = r8.o0m()
            int r8 = r8.ooo0()
            r7.startAnimation(r8)
        Lc3:
            if (r11 == 0) goto Ld1
            if (r1 == 0) goto Ld1
            com.thinkup.basead.ui.ScanningAnimButton r7 = r6.o
            com.thinkup.basead.ui.component.o.n$2 r8 = new com.thinkup.basead.ui.component.o.n$2
            r8.<init>()
            r7.setOnClickListener(r8)
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.component.o.n.o(android.view.ViewGroup, com.thinkup.core.common.on.ooo, com.thinkup.core.common.on.oom, boolean, com.thinkup.basead.ui.om.m$o):void");
    }
}
