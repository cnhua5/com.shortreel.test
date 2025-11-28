package com.bytedance.adsdk.ugeno.hm.hm;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class rb extends gff {
    private int ckl;
    private float dgx;
    private String je;
    private float mvp;
    private int rlu;
    private int rmu;
    private com.bytedance.adsdk.ugeno.core.kg.fxn ud;
    private AtomicBoolean xdg;
    private int zu;

    public rb(Context context) {
        super(context);
        this.rlu = 0;
        this.zu = Integer.MAX_VALUE;
        this.ckl = Integer.MAX_VALUE;
        this.xdg = new AtomicBoolean(true);
        this.rmu = 0;
        this.je = "up";
    }

    private void kg(com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        if (this.ud != null) {
            Log.d("GesThrough_UGSlideEvent", "need gesture through, replayGestureMotions");
            this.ud.fxn(gffVar);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.hm.hm.gff
    public boolean fxn(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, String> map = this.rb;
        if (map != null) {
            this.je = TextUtils.isEmpty(map.get("direction")) ? "all" : this.rb.get("direction");
            this.rlu = com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("distance"), 0);
            if (this.zu == Integer.MAX_VALUE) {
                this.zu = com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("frequency"), Integer.MAX_VALUE);
            }
            if (this.ckl == Integer.MAX_VALUE) {
                this.ckl = com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("effectiveDuration"), Integer.MAX_VALUE);
            }
            this.rmu = com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("inView"), 0);
            Log.d("GesThrough_UGSlideEvent", "mFrequency: " + this.zu + ", mEffectiveDuration: " + this.ckl + ", inEffectiveDuation: " + this.xdg.get());
        }
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.kg;
        if (gffVar != null && gffVar.kwc() && this.ud == null) {
            this.ud = new com.bytedance.adsdk.ugeno.core.kg.fxn();
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        fxn();
        return fxn(this.kg, motionEvent);
    }

    private void fxn() {
        if (this.ckl == Integer.MAX_VALUE || this.kg == null || System.currentTimeMillis() - this.kg.uhw() < this.ckl) {
            return;
        }
        this.xdg.set(false);
        Log.d("GesThrough_UGSlideEvent", "inEffectiveDuation -> false");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean fxn(com.bytedance.adsdk.ugeno.kg.gff r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            com.bytedance.adsdk.ugeno.core.kg.fxn r0 = r10.ud
            r1 = 0
            java.lang.String r2 = "GesThrough_UGSlideEvent"
            if (r0 == 0) goto L18
            boolean r0 = r0.fxn(r12)
            if (r0 == 0) goto L13
            java.lang.String r11 = "mockEvent，skip"
            android.util.Log.d(r2, r11)
            return r1
        L13:
            com.bytedance.adsdk.ugeno.core.kg.fxn r0 = r10.ud
            r0.fxn(r11, r12)
        L18:
            int r0 = r12.getAction()
            r3 = 1
            if (r0 == 0) goto Lbc
            if (r0 == r3) goto L26
            r4 = 3
            if (r0 == r4) goto L26
            goto Lc8
        L26:
            float r0 = r12.getX()
            float r12 = r12.getY()
            int r4 = r10.rlu
            if (r4 != 0) goto L3a
            com.bytedance.adsdk.ugeno.hm.dgx r4 = r10.fxn
            if (r4 == 0) goto L3a
            r10.fxn(r11, r0, r12)
            return r3
        L3a:
            android.content.Context r4 = r10.hie
            float r5 = r10.dgx
            float r5 = r0 - r5
            int r4 = com.bytedance.adsdk.ugeno.sg.tw.kg(r4, r5)
            android.content.Context r5 = r10.hie
            float r6 = r10.mvp
            float r6 = r12 - r6
            int r5 = com.bytedance.adsdk.ugeno.sg.tw.kg(r5, r6)
            java.lang.String r6 = r10.je
            int r7 = r6.hashCode()
            switch(r7) {
                case 3739: goto L7c;
                case 96673: goto L75;
                case 3089570: goto L6b;
                case 3317767: goto L61;
                case 108511772: goto L58;
                default: goto L57;
            }
        L57:
            goto L87
        L58:
            java.lang.String r7 = "right"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L87
            goto L9d
        L61:
            java.lang.String r7 = "left"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L87
            int r4 = -r4
            goto L9d
        L6b:
            java.lang.String r7 = "down"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L87
            r4 = r5
            goto L9d
        L75:
            java.lang.String r7 = "all"
            boolean r6 = r6.equals(r7)
            goto L87
        L7c:
            java.lang.String r7 = "up"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L87
            int r4 = -r5
            goto L9d
        L87:
            double r6 = (double) r4
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r6 = java.lang.Math.pow(r6, r8)
            double r4 = (double) r5
            double r4 = java.lang.Math.pow(r4, r8)
            double r6 = r6 + r4
            double r4 = java.lang.Math.sqrt(r6)
            double r4 = java.lang.Math.abs(r4)
            int r4 = (int) r4
        L9d:
            int r5 = r10.rlu
            if (r4 < r5) goto Lb3
            java.lang.String r1 = "Slide event, direct handling"
            android.util.Log.d(r2, r1)
            com.bytedance.adsdk.ugeno.hm.dgx r1 = r10.fxn
            if (r1 == 0) goto Lc8
            r1 = 0
            r10.dgx = r1
            r10.mvp = r1
            r10.fxn(r11, r0, r12)
            return r3
        Lb3:
            java.lang.String r12 = "Non-slide event"
            android.util.Log.d(r2, r12)
            r10.kg(r11)
            return r1
        Lbc:
            float r11 = r12.getX()
            r10.dgx = r11
            float r11 = r12.getY()
            r10.mvp = r11
        Lc8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.hm.hm.rb.fxn(com.bytedance.adsdk.ugeno.kg.gff, android.view.MotionEvent):boolean");
    }

    private void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, float f, float f2) {
        if (this.zu <= 0) {
            Log.d("GesThrough_UGSlideEvent", "frequency <= 0, no trigger slide");
            kg(gffVar);
            return;
        }
        if (!this.xdg.get()) {
            Log.d("GesThrough_UGSlideEvent", "not in effective duration, no trigger slide");
            kg(gffVar);
        } else {
            if (this.rmu == 1 && !fxn(gffVar.dgx(), f, f2)) {
                Log.d("GesThrough_UGSlideEvent", "not in view, no trigger slide");
                kg(gffVar);
                return;
            }
            this.fxn.fxn(gffVar, this.bh, this.gff.kg());
            int i = this.zu;
            if (i != Integer.MAX_VALUE) {
                this.zu = i - 1;
            }
        }
    }

    private boolean fxn(View view, float f, float f2) {
        return f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
    }
}
