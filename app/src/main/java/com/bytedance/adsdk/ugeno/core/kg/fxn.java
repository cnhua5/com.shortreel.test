package com.bytedance.adsdk.ugeno.core.kg;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
public class fxn {
    public String fxn = "GesThrough_";
    private List<MotionEvent> kg = new ArrayList();
    private Set<String> gff = Collections.synchronizedSet(new HashSet());

    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, MotionEvent motionEvent) {
        if (gffVar == null || motionEvent == null || this.kg == null) {
            return;
        }
        this.fxn = "GesThrough_" + gffVar.ils();
        int[] iArr = new int[2];
        gffVar.dgx().getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        if (motionEvent.getAction() == 0) {
            this.kg.clear();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(i, i2);
        this.kg.add(motionEventObtain);
    }

    public boolean fxn(MotionEvent motionEvent) {
        if (motionEvent == null || this.gff == null) {
            return false;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        return this.gff.contains(motionEvent.getDownTime() + "_" + pointerId);
    }

    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        if (this.kg.isEmpty() || this.gff == null || gffVar == null || gffVar.dgx() == null || gffVar.dgx().getRootView() == null) {
            return;
        }
        final View rootView = gffVar.dgx().getRootView();
        Log.d(this.fxn, "Re-dispatch motionEvents.size(): " + this.kg.size());
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.kg.fxn.1
            @Override // java.lang.Runnable
            public void run() {
                for (MotionEvent motionEvent : fxn.this.kg) {
                    if (motionEvent != null) {
                        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                        fxn.this.gff.add(motionEvent.getDownTime() + "_" + pointerId);
                        rootView.dispatchTouchEvent(motionEvent);
                        motionEvent.recycle();
                    }
                }
                fxn.this.kg.clear();
            }
        }, 300L);
    }
}
