package com.bytedance.sdk.openadsdk.core.dgx.bh;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.hm.dgx;
import com.bytedance.adsdk.ugeno.hm.rlu;

/* loaded from: classes4.dex */
public class gff implements rlu {
    @Override // com.bytedance.adsdk.ugeno.hm.rlu
    public boolean fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, MotionEvent motionEvent, dgx dgxVar, com.bytedance.adsdk.ugeno.hm.hm.gff gffVar2) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            if (fxn(gffVar.dgx(), motionEvent.getX(), motionEvent.getY()) && dgxVar != null) {
                dgxVar.fxn(gffVar, gffVar2.hm(), gffVar2.bh().kg());
            }
        }
        return true;
    }

    private boolean fxn(View view, float f, float f2) {
        return f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
    }
}
