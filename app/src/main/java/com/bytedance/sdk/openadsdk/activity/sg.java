package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.activity.kg;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.hie;
import com.bytedance.sdk.openadsdk.component.reward.view.mvp;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.kg;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class sg extends fxn {
    private static String bx;
    private static String dx;
    private static String iwp;
    private static String jz;
    private static String ums;
    private int uhw;

    public sg(kg kgVar, jz jzVar, int i, int i2, boolean z) {
        super(kgVar, jzVar, i, i2, z);
        this.uhw = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gaw() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r0 = r0.bx
            r0.ax()
            com.bytedance.sdk.openadsdk.hm.rb.kg.ckl$fxn r0 = new com.bytedance.sdk.openadsdk.hm.rb.kg.ckl$fxn
            r0.<init>()
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            long r1 = r1.mvp()
            r0.kg(r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            long r1 = r1.uhw()
            r0.hm(r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            long r1 = r1.xdg()
            r0.gff(r1)
            r1 = 3
            r0.gff(r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            int r1 = r1.bx()
            r0.hm(r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            long r1 = r1.kg()
            r0.fxn(r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn r1 = r1.tw()
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r2 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r2 = r2.bx
            com.bytedance.sdk.openadsdk.hm.sg r2 = r2.rb()
            com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(r1, r0, r2)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            int r0 = r0.bh
            com.bytedance.sdk.openadsdk.core.mve.gff(r0)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r0 = r0.bx
            java.lang.String r1 = "skip"
            r2 = 0
            r0.fxn(r1, r2)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            boolean r0 = r0.gff
            if (r0 == 0) goto L8a
            r0 = 1
            r1 = 4
            r3.fxn(r0, r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r0.kg
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.dx.fxn(r0)
            if (r0 == 0) goto L8d
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.xdg
            boolean r0 = r0.get()
            if (r0 != 0) goto L8d
        L8a:
            r3.np()
        L8d:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r0.kg
            com.bytedance.sdk.openadsdk.core.model.hm r0 = r0.tz()
            if (r0 == 0) goto Lab
            com.bytedance.sdk.openadsdk.core.mvp.hm r0 = r0.fxn()
            if (r0 == 0) goto Lab
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            long r1 = r1.mvp()
            r0.bh(r1)
            r0.rb(r1)
        Lab:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r0.kg
            r1 = 5
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.sg.gaw():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public boolean a_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public String b_() {
        return "rewarded_video";
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void c_() {
        this.jq.ci.fxn(((fxn) this).kg);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public boolean d_() {
        return this.jq.pjf;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.fxn, com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void je() {
        kwc();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.fxn
    public void kg() {
        this.jq.yws.fxn(null, TTAdDislikeToast.getSkipText());
        this.jq.yws.rb(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.fxn
    public void rb() {
        final View viewHie = this.jq.qhf.hie();
        if (viewHie != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.sg.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (sg.this.jq.ils.dx() && sg.this.jq.hie.get()) {
                        boolean zRlu = sg.this.jq.ij.rlu();
                        sg.this.jq.ils.bh(zRlu);
                        sg.this.jq.qhf.bh(8);
                        sg.this.jq.ps.sendEmptyMessageDelayed(600, 5000L);
                        if (!jz.gff(sg.this.jq.kg)) {
                            return;
                        }
                        if (jz.gff(sg.this.jq.kg) && zRlu) {
                            return;
                        }
                    }
                    sg.this.jq.ils.ums();
                    sg.this.jq.ij.dgx();
                    sg.this.jq.ggo.bh();
                    if (ggo.hm(sg.this.jq.kg)) {
                        sg.this.fxn(true, true, (Runnable) null);
                    } else {
                        sg.this.np();
                    }
                }
            };
            viewHie.setOnClickListener(onClickListener);
            viewHie.setTag(viewHie.getId(), onClickListener);
        }
        this.jq.yws.fxn(new com.bytedance.sdk.openadsdk.component.reward.top.kg() { // from class: com.bytedance.sdk.openadsdk.activity.sg.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view) {
                sg sgVar = sg.this;
                sgVar.fxn(ggo.gff(sgVar.jq.kg), false, (Runnable) null);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void gff(View view) {
                View view2 = viewHie;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void hm(View view) {
                sg sgVar = sg.this;
                sgVar.fxn(sgVar.jq);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void kg(View view) {
                sg.this.c_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view, String str) {
                sg.this.fxn(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.fxn
    public FrameLayout tw() {
        mvp mvpVar;
        hie hieVar;
        if (this.bh.bh()) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
            if (fxnVar == null || (hieVar = fxnVar.mve) == null) {
                return null;
            }
            return hieVar.kg();
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.jq;
        if (fxnVar2 == null || (mvpVar = fxnVar2.qhf) == null) {
            return null;
        }
        return mvpVar.bh();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void wc() {
        super.wc();
        this.rb = false;
        this.jq.mve.kg(false);
        this.jq.bx.ei();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw, com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void kg(int i) {
        if (i == 10000) {
            kwc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.fxn, com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(Activity activity, kg.rb rbVar) {
        kg kgVar;
        super.fxn(activity, rbVar);
        if (com.bytedance.sdk.component.utils.kg.fxn(activity)) {
            return;
        }
        Intent intent = activity.getIntent();
        this.ckl = intent.getStringExtra("media_extra");
        this.zu = intent.getStringExtra("user_id");
        try {
            if (jz == null) {
                jz = com.bytedance.sdk.component.utils.jz.fxn(this.jq.kee, "tt_reward_msg");
                dx = com.bytedance.sdk.component.utils.jz.fxn(this.jq.kee, "tt_msgPlayable");
                iwp = com.bytedance.sdk.component.utils.jz.fxn(this.jq.kee, "tt_negtiveBtnBtnText");
                bx = com.bytedance.sdk.component.utils.jz.fxn(this.jq.kee, "tt_postiveBtnText");
                ums = com.bytedance.sdk.component.utils.jz.fxn(this.jq.kee, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            dx.gff("TTAD.RewardAdScene", th.getMessage());
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar == null || (kgVar = this.f20056sg) == null) {
            return;
        }
        fxnVar.fa = kgVar.fxn;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(String str) {
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = ((fxn) this).kg;
        if (kgVar != null && kgVar.hm() != null) {
            ((fxn) this).kg.hm().fxn(this.jq.pjf);
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        fxnVar.pjf = !fxnVar.pjf;
        hie hieVar = fxnVar.mve;
        if (hieVar != null && hieVar.fxn() != null) {
            this.jq.mve.fxn().setSoundMute(this.jq.pjf);
        }
        StringBuilder sb = new StringBuilder("will set is Mute ");
        sb.append(this.jq.pjf);
        sb.append(" mLastVolume=");
        sb.append(this.jq.rz.fxn());
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.jq;
        fxnVar2.bx.fxn(fxnVar2.pjf, str);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.jq;
        fxnVar3.ils.rb(fxnVar3.pjf);
        jz jzVar = this.jq.kg;
        if (jzVar == null || (hmVarTz = jzVar.tz()) == null || (hmVarFxn = hmVarTz.fxn()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar4 = this.jq;
        if (fxnVar4.pjf) {
            hmVarFxn.tw(fxnVar4.bx.mvp());
        } else {
            hmVarFxn.jq(fxnVar4.bx.mvp());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fxn(final boolean z, boolean z2, final Runnable runnable) {
        if (!z2 && this.f20056sg.jq().getBoolean("user_has_give_up_reward", false) && runnable != null) {
            return false;
        }
        if (!rmu.hm().sg(String.valueOf(this.jq.bh))) {
            if (runnable == null) {
                if (z) {
                    np();
                    return false;
                }
                gaw();
            }
            return false;
        }
        if (this.f20056sg.jq().getBoolean("reward_verify", false)) {
            if (runnable == null) {
                if (z) {
                    np();
                    return false;
                }
                gaw();
            }
            return false;
        }
        this.jq.dx.set(true);
        this.jq.bx.ums();
        if (z) {
            this.jq.ke.rb();
        }
        final com.bytedance.sdk.openadsdk.core.widget.kg kgVar = new com.bytedance.sdk.openadsdk.core.widget.kg(deg());
        ((fxn) this).kg.rlu = kgVar;
        if (z) {
            kgVar.fxn(dx).kg(ums).gff(iwp);
        } else {
            kgVar.fxn(jz).kg(bx).gff(iwp);
        }
        ((fxn) this).kg.rlu.fxn(new kg.InterfaceC0209kg() { // from class: com.bytedance.sdk.openadsdk.activity.sg.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.kg.InterfaceC0209kg
            public void fxn() {
                sg.this.jq.bx.dx();
                if (z) {
                    sg.this.jq.ke.kg(1000);
                }
                kgVar.dismiss();
                sg.this.jq.dx.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kg.InterfaceC0209kg
            public void kg() {
                kgVar.dismiss();
                sg.this.f20056sg.jq().putBoolean("user_has_give_up_reward", true);
                sg.this.jq.dx.set(false);
                sg.this.jq.ke.gff(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                } else if (!z) {
                    sg.this.gaw();
                } else {
                    sg.this.jq.ggo.bh();
                    sg.this.np();
                }
            }
        }).show();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.fxn, com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(final String str, final JSONObject jSONObject) {
        if ("skipToNextAd".equals(str) && this.jq.gs != null && this.f20056sg.dx() == null && fxn(ggo.gff(this.jq.kg), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.sg.4
            @Override // java.lang.Runnable
            public void run() {
                sg.super.fxn(str, jSONObject);
            }
        })) {
            return;
        }
        super.fxn(str, jSONObject);
    }
}
