package com.bytedance.adsdk.ugeno.hm.hm;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bytedance.adsdk.ugeno.sg.jq;
import java.util.Map;

/* loaded from: classes3.dex */
public class hie extends gff implements jq.fxn {
    private int dgx;
    private int mvp;
    private Handler rlu;
    private int zu;

    public hie(Context context) {
        super(context);
        this.mvp = 0;
        this.rlu = new com.bytedance.adsdk.ugeno.sg.jq(Looper.getMainLooper(), this);
        this.zu = 0;
    }

    @Override // com.bytedance.adsdk.ugeno.hm.hm.gff
    public boolean fxn(Object... objArr) {
        Map<String, String> map = this.rb;
        if (map != null) {
            int iFxn = com.bytedance.adsdk.ugeno.sg.gff.fxn(map.get("loop"), 0);
            this.dgx = iFxn;
            if (iFxn <= 0) {
                this.zu = -1;
            } else {
                this.zu = iFxn;
            }
            this.mvp = com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("duration"), 0);
        }
        this.rlu.sendEmptyMessageDelayed(1001, this.mvp);
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.sg.jq.fxn
    public void fxn(Message message) {
        int i;
        int i2;
        if (message.what != 1001) {
            return;
        }
        Log.d("UGBaseEventMonitor", "handleMsg: execute timer event" + this.zu);
        this.fxn.fxn(this.kg, this.bh, this.gff.kg());
        int i3 = this.zu + (-1);
        this.zu = i3;
        if (i3 < 0 && (i2 = this.mvp) != 0) {
            this.rlu.sendEmptyMessageDelayed(1001, i2);
        } else if (i3 > 0 && (i = this.mvp) != 0) {
            this.rlu.sendEmptyMessageDelayed(1001, i);
        } else {
            this.rlu.removeMessages(1001);
        }
    }
}
