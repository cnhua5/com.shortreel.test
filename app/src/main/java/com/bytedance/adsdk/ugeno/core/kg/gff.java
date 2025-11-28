package com.bytedance.adsdk.ugeno.core.kg;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.adsdk.ugeno.core.ckl;
import com.bytedance.adsdk.ugeno.core.rlu;

/* loaded from: classes3.dex */
public class gff {
    private final int bh;
    private float fxn;
    private rlu gff;
    private Context hm;
    private float kg;
    private boolean rb;

    public gff(Context context, rlu rluVar) {
        this.hm = context;
        this.gff = rluVar;
        this.bh = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public boolean fxn(ckl cklVar, com.bytedance.adsdk.ugeno.kg.gff gffVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.fxn = motionEvent.getX();
            this.kg = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.fxn) >= this.bh || Math.abs(y - this.kg) >= this.bh) {
                    this.rb = true;
                }
            } else if (action == 3) {
                this.rb = false;
            }
        } else {
            if (this.rb) {
                this.rb = false;
                return false;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (Math.abs(x2 - this.fxn) >= this.bh || Math.abs(y2 - this.kg) >= this.bh) {
                this.rb = false;
            } else if (cklVar != null) {
                cklVar.fxn(this.gff, gffVar, gffVar);
                return true;
            }
        }
        return true;
    }
}
