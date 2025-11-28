package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.rlu.hm.fxn;

/* loaded from: classes4.dex */
public class ci implements Handler.Callback, fxn.InterfaceC0204fxn {
    private boolean bh;
    private int hie;
    private final com.bytedance.sdk.openadsdk.core.model.jz hm;
    private boolean jq;
    private int mvp;
    private final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn rb;

    /* renamed from: sg, reason: collision with root package name */
    private boolean f20209sg;
    private boolean tw;
    private float fxn = 1.0f;
    private int kg = 1000;
    private final Handler gff = new Handler(Looper.getMainLooper(), this);
    private int dgx = 0;

    public ci(@NonNull com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar, @NonNull com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        this.hie = 0;
        this.mvp = 0;
        this.rb = fxnVar;
        this.hm = jzVar;
        if (jzVar.xap()) {
            if (jzVar.rqh() >= 0) {
                this.mvp = jzVar.rqh();
            } else {
                this.mvp = com.bytedance.sdk.openadsdk.core.rmu.hm().jq(String.valueOf(jzVar.xs()));
            }
        } else if (jzVar.ab()) {
            if (jzVar.gjo() >= 0) {
                this.mvp = jzVar.gjo();
            } else {
                this.mvp = com.bytedance.sdk.openadsdk.core.rmu.hm().je(String.valueOf(jzVar.xs()));
            }
        }
        this.hie = (int) fxnVar.bx.yws();
        com.bytedance.sdk.component.utils.dx.fxn("TTAD.TopLayoutHelper", "totalTime: " + this.hie + ", skipTime=" + this.mvp);
    }

    public boolean fxn() {
        return this.bh;
    }

    public void gff() {
        if (this.bh) {
            this.gff.removeMessages(1024);
            this.gff.sendEmptyMessage(1024);
            this.f20209sg = false;
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) throws NumberFormatException {
        if (message.what == 1024) {
            int i = this.hie;
            int i2 = this.dgx;
            int i3 = i - i2;
            this.rb.bx.fxn(i2 * 1000);
            com.bytedance.sdk.component.utils.dx.fxn("TTAD.TopLayoutHelper", "handleMessage: currentTime= " + this.dgx + ", mRemainTimeInSeconds=" + i3);
            if (i3 > 0) {
                Activity activity = this.rb.zk;
                if (activity instanceof TTRewardVideoActivity) {
                    ((TTRewardVideoActivity) activity).gff(this.dgx * 1000, this.hie);
                }
                com.bytedance.sdk.openadsdk.component.reward.view.hie hieVar = this.rb.mve;
                boolean z = false;
                if (hieVar != null && hieVar.fxn() != null) {
                    this.rb.mve.fxn().setTime(String.valueOf(i3), this.dgx, 0, false);
                }
                if (this.hm.xap()) {
                    com.bytedance.sdk.openadsdk.component.reward.view.hie hieVar2 = this.rb.mve;
                    if (hieVar2 != null) {
                        if (hieVar2.jq() && this.mvp > 0) {
                            z = true;
                        }
                        this.jq = z;
                    }
                    if (!this.jq || this.dgx < this.mvp || this.rb.kg.fe() == 5 || this.rb.kg.fe() == 33) {
                        this.rb.yws.fxn(String.valueOf(i3), null);
                    } else {
                        this.rb.fxn(true);
                        this.rb.yws.fxn(String.valueOf(i3), TTAdDislikeToast.getSkipText());
                        this.rb.yws.rb(true);
                    }
                } else if (this.hm.ab() && (this.rb.mve.jq() || this.rb.kg.obr())) {
                    Activity activity2 = this.rb.zk;
                    if (activity2 instanceof TTFullScreenVideoActivity) {
                        ((TTFullScreenVideoActivity) activity2).gff(this.dgx);
                    }
                    this.rb.yws.hm(true);
                    this.rb.yws.fxn(String.valueOf(i3), null);
                }
                this.dgx++;
                if (this.rb.bx.gff()) {
                    com.bytedance.sdk.openadsdk.core.model.ax axVarMsi = this.rb.kg.msi();
                    if (axVarMsi != null) {
                        float fFxn = axVarMsi.fxn();
                        this.fxn = fFxn;
                        if (fFxn <= 0.0f) {
                            this.fxn = 1.0f;
                        }
                    }
                } else {
                    this.fxn = 1.0f;
                }
                int i4 = (int) (1000.0f / this.fxn);
                com.bytedance.sdk.component.utils.dx.fxn("TTAD.TopLayoutHelper", "handleMessage: next msg intervalInMillis = ".concat(String.valueOf(i4)));
                this.gff.sendEmptyMessageDelayed(message.what, i4);
            }
        }
        return true;
    }

    public void hm() {
        if (!this.bh || this.f20209sg) {
            return;
        }
        this.gff.removeMessages(1024);
        this.f20209sg = true;
    }

    public void kg() {
        this.gff.sendEmptyMessage(1024);
        this.f20209sg = false;
    }

    public void rb() {
        this.gff.removeMessages(1024);
        this.bh = false;
        this.tw = true;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.rb;
        if (fxnVar != null) {
            fxnVar.bx.ax();
        }
    }

    public void fxn(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0d);
        if (this.f20209sg && !this.tw) {
            this.dgx = iCeil;
            gff();
        } else {
            if (this.bh || this.tw) {
                return;
            }
            this.dgx = iCeil;
            this.bh = true;
            kg();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.InterfaceC0204fxn
    public void fxn(int i) {
        com.bytedance.sdk.component.utils.dx.fxn("TTAD.TopLayoutHelper", "onPlayerStateChanged: ".concat(String.valueOf(i)));
        if (i == 1) {
            gff();
            return;
        }
        if (i == 2) {
            hm();
        } else if (i == 3 || i == 4) {
            rb();
        }
    }
}
