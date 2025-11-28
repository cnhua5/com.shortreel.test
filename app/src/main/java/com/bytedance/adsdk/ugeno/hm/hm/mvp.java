package com.bytedance.adsdk.ugeno.hm.hm;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.sg.jq;

/* loaded from: classes3.dex */
public class mvp extends gff implements jq.fxn {
    private int dgx;
    private Handler mvp;

    public mvp(Context context) {
        super(context);
        this.dgx = 500;
        this.mvp = new com.bytedance.adsdk.ugeno.sg.jq(Looper.getMainLooper(), this);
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
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mvp.sendEmptyMessageDelayed(1101, this.dgx);
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        this.mvp.removeMessages(1101);
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.sg.jq.fxn
    public void fxn(Message message) {
        if (message.what != 1101) {
            return;
        }
        com.bytedance.adsdk.ugeno.hm.dgx dgxVar = this.fxn;
        if (dgxVar != null) {
            dgxVar.fxn(this.kg, this.bh, this.gff.kg());
        }
        Handler handler = this.mvp;
        if (handler != null) {
            handler.removeMessages(1101);
        }
    }
}
