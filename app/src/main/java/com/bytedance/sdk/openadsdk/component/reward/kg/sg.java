package com.bytedance.sdk.openadsdk.component.reward.kg;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.component.reward.view.jq;
import com.bytedance.sdk.openadsdk.core.model.je;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.xdg;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public class sg extends kg {
    private final int ckl;
    private String je;
    private com.bytedance.sdk.openadsdk.component.reward.view.sg rmu;
    private ViewGroup xdg;

    public sg(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        super(fxnVar);
        this.je = "fullscreen_interstitial_ad";
        this.ckl = this.kg.pfi();
    }

    private void ax() {
        if (this.xdg == null) {
            return;
        }
        fxn((View) this.rmu);
    }

    private void ci() {
        je jeVar;
        List<je> listMq = this.kg.mq();
        if (listMq == null || listMq.size() <= 0 || (jeVar = listMq.get(0)) == null) {
            return;
        }
        try {
            int iKg = jeVar.kg();
            int iGff = jeVar.gff();
            if (iKg != 0 && iGff != 0) {
                this.rmu.setRatio(iKg / iGff);
                return;
            }
            int i = this.ckl;
            if (i == 33) {
                this.rmu.setRatio(1.0f);
            } else if (i == 3) {
                this.rmu.setRatio(1.91f);
            } else {
                this.rmu.setRatio(0.56f);
            }
        } catch (Exception e) {
            dx.gff("TTAD.RFTI", e.getMessage());
        }
    }

    private void fxn(ImageView imageView) {
        List<je> listMq;
        je jeVar;
        jz jzVar = this.kg;
        if (jzVar == null || (listMq = jzVar.mq()) == null || listMq.size() <= 0 || (jeVar = listMq.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.jq.hm.fxn(listMq.get(0)).gff(1).fxn(com.bytedance.sdk.openadsdk.jq.gff.fxn(this.kg, jeVar.fxn(), imageView));
    }

    private com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh gff(jz jzVar) {
        if (jzVar.lu() == 4) {
            return new com.bytedance.sdk.openadsdk.ud.fxn.fxn.hm(rmu.fxn(), this.je);
        }
        return null;
    }

    private void ggo() {
        FrameLayout frameLayout = new FrameLayout(this.fxn.zk);
        this.xdg = frameLayout;
        frameLayout.setId(xdg.tyi);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.xdg.setLayoutParams(layoutParams);
        View viewDgx = this.fxn.qhf.dgx();
        if (viewDgx != null) {
            layoutParams.bottomMargin = viewDgx.getHeight();
        }
        com.bytedance.sdk.openadsdk.component.reward.view.sg sgVar = new com.bytedance.sdk.openadsdk.component.reward.view.sg(this.fxn.zk);
        this.rmu = sgVar;
        sgVar.setId(xdg.an);
        FrameLayout.LayoutParams layoutParams2 = this.fxn.kg.hyg() == 1 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        this.rmu.setLayoutParams(layoutParams2);
        this.xdg.addView(this.rmu);
        ax();
    }

    private void kg(jz jzVar) {
        if (jzVar == null || this.rmu == null) {
            return;
        }
        ci();
        fxn((ImageView) this.rmu);
    }

    private boolean rz() {
        jz jzVar = this.kg;
        return jzVar != null && jzVar.qn() == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public boolean bh() {
        return rz();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public boolean rb() {
        return rz();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void sg() {
        if (com.bytedance.sdk.openadsdk.core.model.dx.kg(this.kg)) {
            this.bh.kg(8);
        }
        this.tw.gff(false);
        this.tw.hm(false);
        if (this.kg.qn() == 2) {
            this.tw.fxn(false);
            this.bh.bh(8);
            return;
        }
        this.tw.fxn(this.kg.ly());
        if (this.fxn.rns) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
            int iYws = (int) (fxnVar.bx.yws() * 1000.0d);
            fxnVar.jq = iYws;
            messageObtain.arg1 = iYws;
            this.fxn.ps.sendMessage(messageObtain);
        }
    }

    public void fxn(View view) {
        if (view == null || this.fxn.zk == null || this.kg == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.gff.kg fxnVar = this.mvp;
        if (fxnVar == null) {
            Activity activity = this.fxn.zk;
            jz jzVar = this.kg;
            String str = this.je;
            fxnVar = new com.bytedance.sdk.openadsdk.core.gff.fxn(activity, jzVar, str, qhf.fxn(str));
            fxnVar.fxn(gff(this.kg));
            HashMap map = new HashMap();
            map.put("click_scence", 1);
            fxnVar.fxn(map);
        }
        Activity activity2 = this.fxn.zk;
        if (activity2 != null) {
            fxnVar.fxn(activity2);
        }
        view.setOnTouchListener(fxnVar);
        view.setOnClickListener(fxnVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void fxn(FrameLayout frameLayout) {
        try {
            ggo();
            kg(this.kg);
            frameLayout.addView(this.xdg);
        } catch (Exception e) {
            Log.e("TTAD.RFTI", "bindAd: ", e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void fxn(jq jqVar) {
        if (com.bytedance.sdk.openadsdk.core.model.dx.kg(this.kg)) {
            hm.fxn(jqVar, this.kg);
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
            fxnVar.ncz.fxn((long) (fxnVar.bx.yws() * 1000.0d));
        } else {
            if (!com.bytedance.sdk.openadsdk.core.model.dx.hm(this.kg) && !com.bytedance.sdk.openadsdk.core.model.dx.sg(this.kg)) {
                super.fxn(jqVar);
                return;
            }
            hm.kg(jqVar, this.kg);
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.fxn;
            if (fxnVar2.bfa) {
                return;
            }
            fxnVar2.ncz.fxn((long) (fxnVar2.bx.yws() * 1000.0d));
        }
    }

    public static boolean fxn(jz jzVar) {
        return !jz.rb(jzVar) && jzVar.tj() == 100.0f;
    }
}
