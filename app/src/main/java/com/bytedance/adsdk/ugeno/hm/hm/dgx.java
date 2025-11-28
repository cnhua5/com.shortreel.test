package com.bytedance.adsdk.ugeno.hm.hm;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.sg.jq;

/* loaded from: classes3.dex */
public class dgx extends gff implements jq.fxn {
    private int dgx;
    private boolean mvp;
    private Handler rlu;

    public dgx(Context context) {
        super(context);
        this.dgx = 500;
        this.rlu = new com.bytedance.adsdk.ugeno.sg.jq(Looper.getMainLooper(), this);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.hm.gff
    public boolean fxn(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        this.dgx = com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("delay"), 500);
        return fxn(this.kg, motionEvent);
    }

    private boolean fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.hm.dgx dgxVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.rlu.sendEmptyMessageDelayed(1102, this.dgx);
        } else {
            if (action == 1) {
                if (this.mvp && (dgxVar = this.fxn) != null) {
                    dgxVar.fxn(this.kg, this.bh, this.gff.kg());
                    this.mvp = false;
                    Handler handler = this.rlu;
                    if (handler != null) {
                        handler.removeMessages(1102);
                    }
                    return true;
                }
                Handler handler2 = this.rlu;
                if (handler2 != null) {
                    handler2.removeMessages(1102);
                }
                this.mvp = false;
                return false;
            }
            if (action == 3) {
                Handler handler3 = this.rlu;
                if (handler3 != null) {
                    handler3.removeMessages(1102);
                }
                this.mvp = false;
            }
        }
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.sg.jq.fxn
    public void fxn(Message message) {
        if (message.what != 1102) {
            return;
        }
        this.mvp = true;
        Handler handler = this.rlu;
        if (handler != null) {
            handler.removeMessages(1102);
        }
    }
}
